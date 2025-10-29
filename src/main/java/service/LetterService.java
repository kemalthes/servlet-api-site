package service;

import dto.LetterViewDto;
import entity.HistoryFigure;
import entity.Letter;
import exception.PathVariableException;
import repository.LetterRepository;

import java.util.List;

public class LetterService {

    private final LetterRepository repository;

    public LetterService(LetterRepository repository) {
        this.repository = repository;
    }

    public void save(Letter letter) {
        if (letter == null) {
            throw new IllegalArgumentException();
        }
        repository.save(letter);
    }

    public List<LetterViewDto> getAllLetterViews(int page, int pageSize) {
        return repository.getAllLetterChecked(page, pageSize);
    }

    public List<LetterViewDto> getAllLetterViewsFilter(String query, String filterProperty, boolean asc, int page, int pageSize) {
        if ("year".equals(filterProperty)) {
            if (asc) {
                return repository.getAllLettersCheckedFilterByYearAscWhere(query, page, pageSize);
            } else {
                return repository.getAllLettersCheckedFilterByYearDescWhere(query, page, pageSize);
            }
        } else {
            return repository.getAllLettersCheckedWhere(query, page, pageSize);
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
