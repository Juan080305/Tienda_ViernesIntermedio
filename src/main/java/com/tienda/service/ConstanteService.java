package com.tienda.service;

import com.tienda.domain.Constante;
import com.tienda.repository.ConstanteRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author jjtijerino
 */
@Service
@RequiredArgsConstructor
public class ConstanteService {

    private final ConstanteRepository constanteRepository;

    @Transactional(readOnly = true)
    public List<Constante> getConstantes() {
        return constanteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Constante> getConstante(Integer idConstante) {
        return constanteRepository.findById(idConstante);
    }

    @Transactional(readOnly = true)
    public Optional<Constante> getConstantePorAtributo(String atributo) {
        return constanteRepository.findByAtributo(atributo);
    }

    @Transactional
    public void save(Constante constante) {
        constanteRepository.save(constante);
    }

    @Transactional
    public void delete(Integer idConstante) {
        if (!constanteRepository.existsById(idConstante)) {
            throw new IllegalArgumentException("La constante con ID " + idConstante + " no existe.");
        }
        try {
            constanteRepository.deleteById(idConstante);
            constanteRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la constante.", e);
        }
    }

    //Devuelve el valor de una constante o "" si no existe
    @Transactional(readOnly = true)
    public String demeValor(String atributo) {
        var constante = constanteRepository.findByAtributo(atributo);
        if (constante.isPresent()) {
            return constante.get().getValor();
        }
        return "";
    }

    //Convierte colones a dólares con la constante "dolar" (si no está definida se usa 460)
    @Transactional(readOnly = true)
    public double demeDolares(BigDecimal montoColones) {
        String valor = demeValor("dolar");
        BigDecimal tipoCambio = valor.isBlank() ? new BigDecimal("460") : new BigDecimal(valor);
        return montoColones.divide(tipoCambio, 2, RoundingMode.HALF_UP).doubleValue();
    }
}
