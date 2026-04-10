package com.example.test

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels

class ChildBFragment : Fragment(R.layout.fragment_child_b) {

    private val activityVm: ActivityViewModel by activityViewModels()

    private val parentVm: ParentViewModel by viewModels(
        ownerProducer = { requireParentFragment() }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tvActivityCount = view.findViewById<TextView>(R.id.tv_activity_count)
        val tvParentMsg = view.findViewById<TextView>(R.id.tv_parent_msg)
        val btnUpdate = view.findViewById<Button>(R.id.btn_update)

        activityVm.count.observe(viewLifecycleOwner) { v ->
            tvActivityCount.text = "Activity count: ${v ?: 0}"
        }

        parentVm.msg.observe(viewLifecycleOwner) { v ->
            tvParentMsg.text = "Parent msg: ${v ?: "-"}"
        }

        btnUpdate.setOnClickListener {
            activityVm.inc()
            parentVm.setMsg("来自 B: ${System.currentTimeMillis()}")
        }
    }
}

