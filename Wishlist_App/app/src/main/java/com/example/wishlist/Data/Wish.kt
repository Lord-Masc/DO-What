package com.example.wishlist.Data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "wish_table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "wish-title")
    val title: String = "",
    @ColumnInfo(name = "wish-desc")
    val content: String = ""
)
//object DummyWish{
//    val WishList = arrayOf(
//        Wish(title = "Google Watch 2", content = "An Android Watch"),
//        Wish(title = "Watch movie", content = "Rajmahal"),
//        Wish(title = "Android", content = "Android Studio"),
//        Wish(title = "python", content = "Django")
//    )
//}