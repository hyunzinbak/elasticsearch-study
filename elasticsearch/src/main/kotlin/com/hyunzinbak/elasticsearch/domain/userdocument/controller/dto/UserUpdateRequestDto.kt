package com.hyunzinbak.elasticsearch.domain.userdocument.controller.dto

class UserUpdateRequestDto (
    val name: String? = null,
    val age: Long? = null,
    val isActive: Boolean? = null
) {
}