package com.hyunzinbak.elasticsearch.domain.userdocument.controller.dto

class UserCreateRequestDto (
    val id: String?,
    val name: String,
    val age: Long,
    val isActive: Boolean
) {
}