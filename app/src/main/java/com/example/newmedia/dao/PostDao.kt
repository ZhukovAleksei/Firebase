package com.example.newmedia.dao

import com.example.newmedia.dto.Post

interface PostDao {
    fun getAll(): List<Post>
    fun save(post: Post): Post
    fun like(id: Int)
    fun removeById(id: Int)
    fun share(id: Int)
}