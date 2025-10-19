package service;

import dto.LetterViewDto;
import repository.LetterRepository;

import java.util.List;

public class LetterService {

    private final LetterRepository repository;

    public LetterService(LetterRepository repository) {
        this.repository = repository;
    }

    public List<LetterViewDto> getAllLetterViews() {
        return repository.getAllLetterView();
    }
}
