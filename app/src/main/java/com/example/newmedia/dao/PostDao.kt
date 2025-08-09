package com.example.newmedia.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.newmedia.entity.PostEntity

@Dao
interface PostDao {
    @Query("SELECT * FROM PostEntity ORDER BY id DESC")
    fun getAll(): LiveData<List<PostEntity>>

    @Insert
    fun insert(post: PostEntity)

    @Query("UPDATE PostEntity SET content = :text WHERE id= :postId")
    fun updateContentById(postId: Int, text: String)

    fun save(post: PostEntity) = if(post.id == 0) insert(post) else updateContentById(post.id, post.content)

    @Query("""
        UPDATE PostEntity SET
               countLikes = countLikes + CASE WHEN likedByMe THEN -1 ELSE 1 END,
               likedByMe = CASE WHEN likedByMe THEN 0 ELSE 1 END
           WHERE id = :id;
    """)
    fun like(id: Int)

    @Query("DELETE FROM PostEntity WHERE id=:id")
    fun removeById(id: Int)

    @Query("""
        UPDATE PostEntity SET
               countShare = countShare + CASE WHEN repostByMe THEN -1 ELSE 1 END,
               repostByMe = CASE WHEN repostByMe THEN 0 ELSE 1 END
           WHERE id = :id;
    """)
    fun share(id: Int)
}