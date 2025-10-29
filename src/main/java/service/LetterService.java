package service;

import dto.LetterViewDto;
import entity.HistoryFigure;
import entity.Letter;
import exception.PathVariableException;
import repository.LetterRepository;

import java.util.Comparator;
import java.util.List;

public class LetterService {

    private final LetterRepository repository;

    public LetterService(LetterRepository repository) {
        this.repository = repository;
    }

    public void save(Letter letter) {
        repository.save(letter);
    }

    public List<LetterViewDto> getAllLetterViews() {
        return repository.getAllLetterViewChecked();
    }

    public List<LetterViewDto> getAllLetterViewsFilter(String query) {
        if (query != null && !query.isBlank()) {
            return repository.getAllLettersCheckedTitleContains(query);
        }
        return repository.getAllLetterViewChecked();
    }

    public void resultOrderBy(List<LetterViewDto> result, String property, boolean asc) {
        if (property.equals("year")) {
            if (asc) result.sort(Comparator.comparing(LetterViewDto::year));
            else result.sort(Comparator.comparing(LetterViewDto::year).reversed());
        }
    }

    public LetterViewDto getByPath(String pathInfo) throws PathVariableException {
        if (pathInfo == null || pathInfo.length() <= 1) {
            throw new PathVariableException("Path info is null");
        }
        int pathVariable;
        try {
            pathVariable = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new PathVariableException(e);
        }
        LetterViewDto letter = repository.getCheckedById(pathVariable);
        if (letter == null) {
            throw new PathVariableException("Id not Found");
        }
        return repository.getCheckedById(pathVariable);
    }

    public List<LetterViewDto> getAllLetterViewCheckedWhereHistoryFigureIs(HistoryFigure historyFigure) {
        return repository.getAllLetterViewCheckedWhereHistoryFigureIdIs(historyFigure.getId());
    }
}
