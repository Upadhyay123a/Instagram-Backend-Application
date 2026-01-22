package com.project.application.InstagramBackend.Service;


import com.project.application.InstagramBackend.Model.Comment;
import com.project.application.InstagramBackend.Repository.ICommentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    ICommentRepo commentRepo;

    public String addComment(Comment comment) {
        comment.setCommentCreationTimeStamp(LocalDateTime.now());
        commentRepo.save(comment);
        return "Comment has been added!!!";
    }

    public Comment findComment(@NonNull Integer commentId) {
        return  commentRepo.findById(commentId).orElse(null);
    }

    public void removeComment(Comment comment) {
        commentRepo.delete(comment);
    }

    public long getTotalCommentCount() {
        return commentRepo.count();
    }

    public String deleteCommentById(@NonNull Integer commentId) {
        if (commentRepo.existsById(commentId)) {
            commentRepo.deleteById(commentId);
            return "Comment deleted successfully";
        } else {
            return "Comment not found";
        }
    }

    public List<Comment> getRecentComments(int limit) {
        return commentRepo.findAll().stream()
                .sorted((a, b) -> b.getCommentCreationTimeStamp().compareTo(a.getCommentCreationTimeStamp()))
                .limit(limit)
                .toList();
    }
}