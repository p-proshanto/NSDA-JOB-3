package com.example.nsdajob32.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsdajob32.Model.AppUsers
import com.example.nsdajob32.Repo.UserRepository

class FriendListViewModel(private val repo: UserRepository) : ViewModel() {

    val usersList = MutableLiveData<List<AppUsers>>()

    fun fetchUsers() {
        repo.getAllUsers { list ->
            usersList.value = list
        }
    }

    fun logout() {
        repo.logout()
    }
}