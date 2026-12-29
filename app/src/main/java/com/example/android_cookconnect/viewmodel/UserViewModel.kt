package com.example.android_cookconnect.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.android_cookconnect.model.UserModel
import com.example.android_cookconnect.repository.UserRepo

class UserViewModel(val repo: UserRepo) : ViewModel() {

    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _user = MutableLiveData<UserModel?>()
    val user: MutableLiveData<UserModel?> get() = _user

    private val _allUser = MutableLiveData<List<UserModel>?>()
    val allUser: MutableLiveData<List<UserModel>?> get() = _allUser

    private val _userId = MutableLiveData<String>()
    val userId: MutableLiveData<String> get() = _userId

    fun getCurrentUser() {
        val response = repo.getCurrentUser()
        if (response != null) {
            _userId.value = response
        }
    }

    // Authentication
    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        repo.login(email, password) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        _loading.postValue(true)
        repo.register(email, password) { success, msg, userId ->
            _loading.postValue(false)
            callback(success, msg, userId)
        }
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        repo.logout { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        repo.forgetPassword(email) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    // Database
    fun addUserToDatabase(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        repo.addUserToDatabase(id, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun editProfile(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        repo.editProfile(id, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun deleteUser(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        repo.deleteUser(id) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun getUserById(id: String) {
        _loading.postValue(true)
        repo.getUserById(id) { success, _, data ->
            _loading.postValue(false)
            if (success) {
                _user.postValue(data)
            } else {
                _user.postValue(null)
            }
        }
    }

    fun getAllUser() {
        _loading.postValue(true)
        repo.getAllUser { success, _, data ->
            _loading.postValue(false)
            if (success) {
                _allUser.postValue(data)
            } else {
                _allUser.postValue(null)
            }
        }
    }
}
