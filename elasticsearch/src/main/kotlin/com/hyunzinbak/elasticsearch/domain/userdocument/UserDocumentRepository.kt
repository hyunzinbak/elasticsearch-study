package com.hyunzinbak.elasticsearch.domain.userdocument

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository

interface UserDocumentRepository : ElasticsearchRepository<UserDocument, String> {
}