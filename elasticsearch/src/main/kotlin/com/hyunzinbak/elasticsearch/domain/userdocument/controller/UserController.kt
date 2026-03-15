package com.hyunzinbak.elasticsearch.domain.userdocument.controller

import com.hyunzinbak.elasticsearch.domain.userdocument.UserDocument
import com.hyunzinbak.elasticsearch.domain.userdocument.UserDocumentRepository
import com.hyunzinbak.elasticsearch.domain.userdocument.controller.dto.UserCreateRequestDto
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("users")
class UserController(
    private val userDocumentRepository: UserDocumentRepository
) {

    @PostMapping
    fun createUser(@RequestBody requestDto: UserCreateRequestDto): UserDocument {
        val userDocument = UserDocument().apply {
            this.id = requestDto.id
            this.name = requestDto.name
            this.age = requestDto.age
            this.isActive = requestDto.isActive
        }
        return userDocumentRepository.save(userDocument)

    }
}