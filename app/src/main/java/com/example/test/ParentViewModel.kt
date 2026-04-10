package com.example.test

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ParentViewModel : ViewModel() {
    private val _msg = MutableLiveData("init")
    val msg: LiveData<String> = _msg

    fun setMsg(v: String) {
        _msg.value = v
    }
}

