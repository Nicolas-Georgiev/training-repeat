package com.example.traningrepeat.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.traningrepeat.R

class EmptyDetailFragment : Fragment() {

    companion object {
        fun newInstance(): EmptyDetailFragment {
            return EmptyDetailFragment()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_empty_detail, container, false)
    }
}
