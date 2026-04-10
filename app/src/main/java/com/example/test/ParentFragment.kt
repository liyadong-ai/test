package com.example.test

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.viewModels

class ParentFragment : Fragment(R.layout.fragment_parent) {

    // Fragment1 自己的 VM（作用域：ParentFragment）
    private val parentVm: ParentViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        if (savedInstanceState == null) {
            childFragmentManager.commit {
                setReorderingAllowed(true)
                replace(R.id.container_a, ChildAFragment())
                replace(R.id.container_b, ChildBFragment())
            }
        }

        // parentVm 在这里不用也没关系；主要给子 fragment 共享用
        parentVm.setMsg("来自 Parent: init")
    }
}

