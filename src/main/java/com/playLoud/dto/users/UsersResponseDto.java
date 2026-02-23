package com.playLoud.dto.users;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UsersResponseDto(@JsonProperty("id") Integer id,
                               @JsonProperty("name") String name,
                               @JsonProperty("email") String email)

// records - vse peremenie send to constrictor
//from Swagger
//  "id": 0,
//  "createdAt": "2026-02-23T10:04:56.816Z",
//  "updatedAt": "2026-02-23T10:04:56.816Z",
//  "name": "string",
//  "email": "string"
//}

{
    public static UsersResponseDto of(Integer id, String name, String email) {
        return new UsersResponseDto(id,name,email);
    }
}

