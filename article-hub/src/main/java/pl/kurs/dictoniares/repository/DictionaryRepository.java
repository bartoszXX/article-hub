package pl.kurs.dictoniares.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kurs.dictoniares.model.Dictionary;

public interface DictionaryRepository extends JpaRepository<Dictionary, Long> {
}
