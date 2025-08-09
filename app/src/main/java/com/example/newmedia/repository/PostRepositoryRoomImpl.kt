package com.example.newmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.newmedia.dao.PostDao
import com.example.newmedia.dto.Post
import com.example.newmedia.entity.PostEntity

class PostRepositoryRoomImpl(
    private val dao: PostDao
) : PostRepository {


    override fun getAll(): LiveData<List<Post>> = dao.getAll().map { list ->
        list.map {it.toDto()}
    }

    override fun save(post: Post) = dao.save(PostEntity.fromDto(post))

    override fun share(id: Int) = dao.share(id)

    override fun like(id: Int) = dao.like(id)

    override fun removeById(id: Int) = dao.removeById(id)

}