package com.hyunzinbak.elasticsearch.domain.userdocument.controller

import com.hyunzinbak.elasticsearch.domain.userdocument.UserDocument
import com.hyunzinbak.elasticsearch.domain.userdocument.UserDocumentRepository
import com.hyunzinbak.elasticsearch.domain.userdocument.controller.dto.UserCreateRequestDto
import com.hyunzinbak.elasticsearch.domain.userdocument.controller.dto.UserUpdateRequestDto
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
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

    @GetMapping
    fun getAllUsers(): Page<UserDocument> {
        return userDocumentRepository.findAll(PageRequest.of(0, 10))
    }

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: String): UserDocument? {
        return userDocumentRepository.findById(id)
            .orElseThrow { NoSuchElementException("User with id $id not found") }
    }

    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id: String,
        @RequestBody requestDto: UserUpdateRequestDto
    ): UserDocument {
        val existingUser = userDocumentRepository.findById(id)
            .orElseThrow { NoSuchElementException("User with id $id not found") }
        val updatedUser = existingUser.apply {
            this.name = requestDto.name ?: this.name
            this.age = requestDto.age ?: this.age
            this.isActive = requestDto.isActive ?: this.isActive
        }
        return userDocumentRepository.save(updatedUser)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: String) {
        if (!userDocumentRepository.existsById(id)) {
            throw NoSuchElementException("User with id $id not found")
        }
        userDocumentRepository.deleteById(id)
    }
}