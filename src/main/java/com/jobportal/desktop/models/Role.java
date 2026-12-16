package com.jobportal.desktop.models;

public class Role extends BaseEntity {
    public static final Role ROLE_ADMIN = new Role(1L, "ADMIN");
    public static final Role ROLE_EMPLOYER = new Role(2L, "EMPLOYER");
    public static final Role ROLE_JOB_SEEKER = new Role(3L, "JOB_SEEKER");
    private Long id;
    private String name;

    private Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public Role(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
