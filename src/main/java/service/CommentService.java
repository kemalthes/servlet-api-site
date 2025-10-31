package service;

import dto.CommentViewDto;
import dto.UserViewDto;
import entity.Comment;
import exception.PathVariableException;
import exception.QueryFailedException;
import repository.CommentRepository;

import java.util.List;
import java.util.Optional;

public class CommentService {

    private final CommentRepository repository;

    public CommentService(CommentRepository repository) {
        this.repository = repository;
    }

    public List<CommentViewDto> getByLetterId(String pathInfo, int page, int pageSize) throws PathVariableException {
        if (pathInfo == null || pathInfo.length() <= 1) {
            throw new PathVariableException("Path info is null");
        }
        int pathVariable;
        try {
            pathVariable = Integer.parseInt(pathInfo.substring(1));
        } catch (NumberFormatException e) {
            throw new PathVariableException(e);
        }
        return repository.getCommentsByLetterId(pathVariable, page, pageSize);
    }

    public int save(Comment comment) throws QueryFailedException {
        if (comment == null) {
            throw new QueryFailedException();
        }
        Integer id = repository.save(comment);
        if (id == null) {
            throw new QueryFailedException();
        }
        return id;
    }

    public void delete(int id) {
        if (!repository.delete(id)) {
            throw new QueryFailedException();
        }
    }

    public boolean deleteCommentByIdAndUserUuid(Integer commentId, UserViewDto user) {
        Optional<Comment> commentOpt = repository.findById(commentId);
        if (commentOpt.isPresent()) {
            Comment comment = commentOpt.get();
            if (comment.getSender().equals(user.getUuid()) || "moderator".equals(user.getRole())) {
                repository.delete(comment.getId());
                return true;
            }
        }
        return false;
    }
}
