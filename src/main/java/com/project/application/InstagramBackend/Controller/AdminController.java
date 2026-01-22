package com.project.application.InstagramBackend.Controller;

import com.project.application.InstagramBackend.Model.*;
import com.project.application.InstagramBackend.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private LikeService likeService;

    @Autowired
    private FollowService followService;

    @Autowired
    private AuthenticationService authenticationService;

    private void logAdminAction(String adminEmail, String action, String details) {
        System.out.printf("[ADMIN-AUDIT] %s | %s | %s | %s%n", 
            LocalDateTime.now(), adminEmail, action, details);
    }

    private boolean validateAdmin(String email, String token) {
        boolean isAdmin = authenticationService.authenticateAdmin(email, token);
        if (!isAdmin) {
            logAdminAction(email, "UNAUTHORIZED_ACCESS", "Attempted admin action without privileges");
        }
        return isAdmin;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getSystemStats(
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body(Map.of("error", "Admin access required"));
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userService.getTotalUserCount());
        stats.put("totalPosts", postService.getTotalPostCount());
        stats.put("totalComments", commentService.getTotalCommentCount());
        stats.put("totalLikes", likeService.getTotalLikeCount());
        stats.put("totalFollows", followService.getTotalFollowCount());
        stats.put("timestamp", LocalDateTime.now());

        logAdminAction(email, "VIEW_STATS", "System statistics accessed");
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).build();
        }

        List<User> users = userService.getAllUsers();
        logAdminAction(email, "VIEW_ALL_USERS", "Retrieved all users list");
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Integer userId,
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body("Admin access required");
        }

        String result = userService.deleteUserById(userId);
        logAdminAction(email, "DELETE_USER", "Deleted user ID: " + userId + " - " + result);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/post/{postId}")
    public ResponseEntity<String> deleteAnyPost(
            @PathVariable Integer postId,
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body("Admin access required");
        }

        String result = postService.deletePostById(postId);
        logAdminAction(email, "DELETE_POST", "Deleted post ID: " + postId + " - " + result);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/comment/{commentId}")
    public ResponseEntity<String> deleteAnyComment(
            @PathVariable Integer commentId,
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body("Admin access required");
        }

        String result = commentService.deleteCommentById(commentId);
        logAdminAction(email, "DELETE_COMMENT", "Deleted comment ID: " + commentId + " - " + result);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/user/{userId}/role")
    public ResponseEntity<String> updateUserRole(
            @PathVariable Integer userId,
            @RequestParam User.Role newRole,
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body("Admin access required");
        }

        String result = userService.updateUserRole(userId, newRole);
        logAdminAction(email, "UPDATE_ROLE", "Updated user ID: " + userId + " to role: " + newRole + " - " + result);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/content/recent")
    public ResponseEntity<Map<String, Object>> getRecentContent(
            @RequestParam String email, @RequestParam String token) {
        
        if (!validateAdmin(email, token)) {
            return ResponseEntity.status(403).body(Map.of("error", "Admin access required"));
        }

        Map<String, Object> content = new HashMap<>();
        content.put("recentPosts", postService.getRecentPosts(10));
        content.put("recentComments", commentService.getRecentComments(10));
        content.put("timestamp", LocalDateTime.now());

        logAdminAction(email, "VIEW_RECENT_CONTENT", "Accessed recent content overview");
        return ResponseEntity.ok(content);
    }
}
