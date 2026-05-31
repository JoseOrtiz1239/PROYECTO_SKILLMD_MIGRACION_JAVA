package com.bezkoder.spring.jdbc.repository;

import java.util.List;

import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bezkoder.spring.jdbc.model.Tutorial;

@Repository
public class JdbcTutorialRepository implements TutorialRepository {

  private final JdbcTemplate jdbcTemplate;

  public JdbcTutorialRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public int save(Tutorial tutorial) {
    return jdbcTemplate.update("INSERT INTO tutorials (title, description, published) VALUES(?,?,?)",
        new Object[] { tutorial.title(), tutorial.description(), tutorial.published() });
  }

  @Override
  public int update(Tutorial tutorial) {
    return jdbcTemplate.update("UPDATE tutorials SET title=?, description=?, published=? WHERE id=?",
        new Object[] { tutorial.title(), tutorial.description(), tutorial.published(), tutorial.id() });
  }

  @Override
  public Tutorial findById(Long id) {
    try {
      return jdbcTemplate.queryForObject("SELECT * FROM tutorials WHERE id=?",
          DataClassRowMapper.newInstance(Tutorial.class), id);
    } catch (IncorrectResultSizeDataAccessException e) {
      return null;
    }
  }

  @Override
  public int deleteById(Long id) {
    return jdbcTemplate.update("DELETE FROM tutorials WHERE id=?", id);
  }

  @Override
  public List<Tutorial> findAll() {
    return jdbcTemplate.query("SELECT * from tutorials", DataClassRowMapper.newInstance(Tutorial.class));
  }

  @Override
  public List<Tutorial> findByPublished(boolean published) {
    return jdbcTemplate.query("SELECT * from tutorials WHERE published=?",
        DataClassRowMapper.newInstance(Tutorial.class), published);
  }

  @Override
  public List<Tutorial> findByTitleContaining(String title) {
    return jdbcTemplate.query(
        "SELECT * FROM tutorials WHERE LOWER(title) LIKE LOWER(?)",
        DataClassRowMapper.newInstance(Tutorial.class),
        "%" + title + "%");
  }

  @Override
  public int deleteAll() {
    return jdbcTemplate.update("DELETE from tutorials");
  }
}
