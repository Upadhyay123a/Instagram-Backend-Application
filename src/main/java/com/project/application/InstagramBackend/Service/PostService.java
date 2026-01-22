package com.project.application.InstagramBackend.Service;



import com.project.application.InstagramBackend.Model.Post;
import com.project.application.InstagramBackend.Model.User;
import com.project.application.InstagramBackend.Repository.IPostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {

    @Autowired
    IPostRepo postRepo;

    public String createInstaPost(Post post) {
        post.setPostCreatedTimeStamp(LocalDateTime.now());
        postRepo.save(post);
        return "Post uploaded!!!!";
    }

    public String removeInstaPost(Integer postId, User user) {

        Post post  = postRepo.findById(postId).orElse(null);
        if(post != null && post.getPostOwner().equals(user))
        {
            postRepo.deleteById(postId);
            return "Removed successfully";
        }
        else if (post == null)
        {
            return "Post to be deleted does not exist";
        }
        else{
            return "Un-Authorized delete detected....Not allowed";
        }
    }

    public boolean validatePost(Post instaPost) {
        return (instaPost!=null && postRepo.existsById(instaPost.getPostId()));
    }


    public Post getPostById(Integer id) {
        return postRepo.findById(id).orElse(null);
    }

    public long getTotalPostCount() {
        return postRepo.count();
    }

    public String deletePostById(Integer postId) {
        try {
            if (postRepo.existsById(postId)) {
                postRepo.deleteById(postId);
                return "Post deleted successfully";
            } else {
                return "Post not found";
            }
        } catch (Exception e) {
            // Handle foreign key constraint violations
            if (e.getMessage().contains("foreign key constraint")) {
                return "Cannot delete post: It has related comments or likes. Delete those first.";
            }
            return "Error deleting post: " + e.getMessage();
        }
    }

    public List<Post> getRecentPosts(int limit) {
        return postRepo.findAll().stream()
                .sorted((a, b) -> b.getPostCreatedTimeStamp().compareTo(a.getPostCreatedTimeStamp()))
                .limit(limit)
                .toList();
    }
}
