package com.hyunzinbak.elasticsearch.domain.userdocument

import org.springframework.data.annotation.Id
import org.springframework.data.elasticsearch.annotations.Document
import org.springframework.data.elasticsearch.annotations.Field
import org.springframework.data.elasticsearch.annotations.FieldType

@Document(indexName = "users")
class UserDocument {

    @Id
    var id: String? = null

    @Field(type = FieldType.Keyword)
    var name: String? = null

    @Field(type = FieldType.Long)
    var age: Long? = null

    @Field(type = FieldType.Boolean)
    var isActive: Boolean? = null
}