package com.hendisantika.hendisantikaapi.repository;

import com.hendisantika.hendisantikaapi.model.Audition;
import com.hendisantika.hendisantikaapi.model.enums.Instrument;
import com.hendisantika.hendisantikaapi.model.enums.Level;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-rest-api-example
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 2019-03-22
 * Time: 06:11
 */
@DataJpaTest
public class AuditionRepositoryTest {

    @Autowired
    private AuditionRepository auditionRepository;

    @Test
    public void retrievesAllAuditions() {
        Page<Audition> auditions = auditionRepository.findAll(PageRequest.of(0, 10));

        assertEquals(2, auditions.getTotalElements());
    }

    @Test
    public void retrievesAuditionById() {
        Optional<Audition> result = auditionRepository.findById(1L);

        assertEquals(Instrument.GUITAR, result.get().getInstrument());
        assertEquals(Level.ADVANCED, result.get().getLevel());
        assertEquals(1L, result.get().getEvent().getId());
        assertEquals(1L, result.get().getOwner().getId());
    }

}
