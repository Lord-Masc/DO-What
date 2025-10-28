package com.example.wishlist

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wishlist.Data.Wish
import com.example.wishlist.Data.WishRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class wishViewModel(
    private val wishRepository: WishRepository = Graph.wishRepository
): ViewModel() {
    var wishTitleState by mutableStateOf("")
    var wishDescriptionState by mutableStateOf("")

    fun onWishTitleChanged(title: String){
        wishTitleState = title
    }

    fun onWishDescriptionChanged(description: String){
        wishDescriptionState = description
    }

    lateinit var getAllWishes: Flow<List<Wish>>

    init {
        viewModelScope.launch{
            getAllWishes = wishRepository.getWishes()
        }
    }
    fun addWish(wish: Wish){
        viewModelScope.launch(Dispatchers.IO){
            wishRepository.addWish(wish = wish)
        }
    }
    fun getWishById(id: Long): Flow<Wish>{
        return wishRepository.getWishesById(id)
    }

    fun updateWish(wish: Wish){
        viewModelScope.launch{
            wishRepository.updateWishes(wish = wish)
        }
    }
    fun deleteWishes(wish: Wish){
        viewModelScope.launch{
            wishRepository.deleteWish(wish = wish)
        }
    }

}