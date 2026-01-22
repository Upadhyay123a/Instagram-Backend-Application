package com.project.application.InstagramBackend.Repository;

import com.project.application.InstagramBackend.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPostRepo extends JpaRepository<Post,Integer> {
}