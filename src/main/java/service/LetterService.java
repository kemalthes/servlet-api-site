package service;

import dto.LetterViewDto;
import entity.HistoryFigure;
import entity.Letter;
import exception.PathVariableException;
import exception.QueryFailedException;
import repository.LetterRepository;

import java.util.List;

public class LetterService {

    private final LetterRepository repository;

    public LetterService(LetterRepository repository) {
        this.repository = repository;
    }

    public void save(Letter letter) throws QueryFailedException{
        if (letter == null) {
            throw new IllegalArgumentException();
        }
        if (!repository.save(letter)) {
            throw new QueryFailedException();
        }
    }

    public List<LetterViewDto> getAllCheckedLetterViews(int page, int pageSize) {
        return repository.getAllLetterChecked(page, pageSize, true);
    }

    public List<LetterViewDto> getAllUncheckedLetterViews(int page, int pageSize) {
        return repository.getAllLetterChecked(page, pageSize, false);
    }

    public List<LetterViewDto> getAllCheckedLetterViewsFilter(String query, String filterProperty, boolean asc, int page, int pageSize) {
        return getAllLetterViewsFilter(query, filterProperty, asc, page, pageSize, true);
    }

    public List<LetterViewDto> getAllUncheckedLetterViewsFilter(String query, String filterProperty, boolean asc, int page, int pageSize) {
        return getAllLetterViewsFilter(query, filterProperty, asc, page, pageSize, false);
    }

    public LetterViewDto getCheckedByPath(String pathInfo) throws PathVariableException {
        return getByPath(pathInfo, true);
    }

    public LetterViewDto getUncheckedByPath(String pathInfo) throws PathVariableException {
        return getByPath(pathInfo, false);
    }

    public List<LetterViewDto> getAllLetterViewCheckedWhereHistoryFigureIs(HistoryFigure historyFigure) {
        if (historyFigure == null) {
            return List.of();
        }
        return repository.getAllLetterViewCheckedWhereHistoryFigureIdIs(historyFigure.getId());
    }

    public void updateLetterToChecked(String pathInfo, Letter letter) throws QueryFailedException, PathVariableException {
        if (pathInfo == null || pathInfo.length() <= 1 || letter == null) {
            throw new PathVariableException("Path info is null");
        }
        int pathVariable;
        try {
            pathVariable = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new PathVariableException(e);
        }
        letter.setId(pathVariable);
        if (!repository.updateLetterToChecked(letter)) {
            throw new QueryFailedException();
        }
    }

    public void deleteById(Integer id) throws QueryFailedException {
        if (!repository.deleteById(id)) {
            throw new QueryFailedException();
        }
    }

    private List<LetterViewDto> getAllLetterViewsFilter(String query, String filterProperty, boolean asc, int page, int pageSize, boolean isChecked) {
        if ("year".equals(filterProperty)) {
            if (asc) {
                return repository.getAllLettersCheckedFilterByYearAscWhere(query, page, pageSize, isChecked);
            } else {
                return repository.getAllLettersCheckedFilterByYearDescWhere(query, page, pageSize, isChecked);
            }
        } else {
            return repository.getAllLettersCheckedWhere(query, page, pageSize, isChecked);
        }
    }

    private LetterViewDto getByPath(String pathInfo, boolean isChecked) {
        if (pathInfo == null || pathInfo.length() <= 1) {
            throw new PathVariableException("Path info is null");
        }
        int pathVariable;
        try {
            pathVariable = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new PathVariableException(e);
        }
        LetterViewDto letter = repository.getCheckedById(pathVariable, isChecked);
        if (letter == null) {
            throw new PathVariableException("Id not Found");
        }
        return repository.getCheckedById(pathVariable, isChecked);
    }
}
