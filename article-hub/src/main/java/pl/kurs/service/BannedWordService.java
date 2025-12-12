package pl.kurs.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.kurs.dictoniares.repository.DictionaryValueRepository;
import pl.kurs.exception.BannedWordException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BannedWordService {
//    banned words: dupa, kurde, idiota

    private static final String BANNED_DICTIONARY_NAME = "BANNED_WORDS";
    private final DictionaryValueRepository dictionaryValueRepository;

    public void validateContent(String content) {
        List<String> bannedWords = dictionaryValueRepository.findAllByDictionaryName(BANNED_DICTIONARY_NAME);

        for (String word : bannedWords) {
            if (content.toLowerCase().contains(word.toLowerCase())) {
                throw new BannedWordException("Content contains banned word: %s".formatted(word));
            }
        }
    }
}
