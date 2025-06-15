package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.CommentDto;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;

import java.util.List;

public interface CommentService {
    /**
     * Creates a new comment in the system and associates it with the specified issue.
     *
     * @param comment the Comment entity to be persisted, containing the comment text and references to the associated customer and issue
     * @return the persisted Comment entity with its generated ID
     * @throws NullPointerException if the provided comment is null
     * @throws NotFoundException    if the associated customer does not exist
     */
    Comment createComment(Comment comment);

    /**
     * Updates the given comment in the database. Ensures the associated caches are evicted
     * to keep the data consistent. Throw an exception if the comment's associated customer
     * does not exist.
     *
     * @param comment the Comment entity to be updated, must contain the ID of an existing comment and the updated content
     * @throws NotFoundException    if the associated customer does not exist
     * @throws NullPointerException if the provided comment is null
     */
    void updateComment(Comment comment);

    /**
     * Retrieves a comment by its ID and returns it as a CommentDto.
     * If the comment with the given ID does not exist, a NotFoundException is thrown.
     *
     * @param id the unique identifier of the comment to retrieve
     * @return a CommentDto containing the details of the requested comment
     * @throws NotFoundException if no comment is found with the given ID
     */
    CommentDto getComment(Long id);

    /**
     * Removes a comment identified by its unique ID. The method ensures that the
     * corresponding cache entries are evicted to keep the cache consistent.
     *
     * @param commentId the unique identifier of the comment to be removed
     *                  must not be null.
     * @throws NotFoundException if no comment with the given ID exists.
     */
    void removeComment(Long commentId);

    /**
     * Retrieves all comments and maps them to their corresponding DTO representations.
     * The result is cached for optimized performance.
     *
     * @return a list of CommentDto objects representing all comments.
     */
    List<CommentDto> getAllComments();


}
