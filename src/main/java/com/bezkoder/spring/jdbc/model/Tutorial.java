package com.bezkoder.spring.jdbc.model;

public record Tutorial(long id, String title, String description, boolean published) {

  public Tutorial(String title, String description, boolean published) {
    this(0L, title, description, published);
  }
}
