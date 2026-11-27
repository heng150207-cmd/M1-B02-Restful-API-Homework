package kh.edu.istad.m1b02restfulapi.dto;

public record CategoryCreateRequest(
        String name,
        String product,
        String icon
) {
}
