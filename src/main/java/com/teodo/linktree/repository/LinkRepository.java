package com.teodo.linktree.repository;

import com.teodo.linktree.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<Link, Long> {
}
