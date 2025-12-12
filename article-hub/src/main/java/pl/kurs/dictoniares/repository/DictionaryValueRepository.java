package pl.kurs.dictoniares.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.kurs.dictoniares.model.DictionaryValue;

import java.util.List;

public interface DictionaryValueRepository extends JpaRepository<DictionaryValue, Long> {

    @Query("select dv.value from DictionaryValue dv where dv.dictionary.name = :name")
    List<String> findAllByDictionaryName(String name);
}
