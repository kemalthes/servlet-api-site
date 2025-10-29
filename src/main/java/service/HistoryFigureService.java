package service;

import dto.HistoryFigureOptionDto;
import entity.HistoryFigure;
import exception.PathVariableException;
import repository.HistoryFigureRepository;

import java.util.List;

public class HistoryFigureService {

    private final HistoryFigureRepository repository;

    public HistoryFigureService(HistoryFigureRepository repository) {
        this.repository = repository;
    }

    public HistoryFigure getByPath(String pathInfo) throws PathVariableException {
        if (pathInfo == null || pathInfo.equals("/")) {
            throw new PathVariableException("Пустой путь");
        }
        int id;
        try {
            id = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new PathVariableException(e);
        }
        return repository.getById(id);
    }

    public List<HistoryFigureOptionDto> getAllNames() {
        return repository.getAll();
    }
}
