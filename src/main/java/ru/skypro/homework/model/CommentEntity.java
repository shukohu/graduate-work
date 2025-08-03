package ru.skypro.homework.model;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name = "comments")
public class CommentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk;
    private Integer author;
    private Integer adId;
    private String authorFirstName;
    private String authorImage;
    private Long createdAt;
    private String text;

    public static Object builder() {
            return null;
    }
}
