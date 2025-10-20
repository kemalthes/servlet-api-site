package service;

import dto.CommentViewDto;
import exception.PathVariableException;
import repository.CommentRepository;

import java.util.List;

public class CommentService {

    private final CommentRepository repository;

    public CommentService(CommentRepository repository) {
        this.repository = repository;
    }

    public List<CommentViewDto> getByLetterId(String pathInfo) throws PathVariableException {
        if (pathInfo == null || pathInfo.length() <= 1) {
            throw new PathVariableException("Path info is null");
        }
        int pathVariable;
        try {
            pathVariable = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
        return repository.getCommentsById(pathVariable);
    }
}
