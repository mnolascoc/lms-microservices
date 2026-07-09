package com.tecsup.lms.courses.domain.model;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Course {

    private Long id;
    private String title;
    private String description;
    private boolean published;
    private LocalDateTime createdAt;

    public void publish() {
        this.published = true;
    }
}
