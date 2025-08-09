package com.example.newmedia.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.newmedia.dto.Post

@Entity
data class PostEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val author: String,
    val published: String,
    val content: String,
    val likedByMe: Boolean,

    val countLikes: Int,
    val countShare: Int,
    val countViews: Int,
    val repostByMe: Boolean
) {
    fun toDto() = Post(
        id,
        author,
        published,
        content,
        likedByMe,
        countLikes,
        countShare,
        countViews,
        repostByMe
    )

    companion object {
        fun fromDto(post: Post) = PostEntity(
            post.id,
            post.author,
            post.published,
            post.content,
            post.likedByMe,
            post.countLikes,
            post.countShare,
            post.countViews,
            post.repostByMe,
        )
    }
}
