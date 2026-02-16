package com.example.kotlincapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnLife).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LifeFragment())
                .addToBackStack(null)
                .commit()
        }

        view.findViewById<View>(R.id.btnLove).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoveFragment())
                .addToBackStack(null)
                .commit()
        }

        view.findViewById<View>(R.id.btnSuccess).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SuccessFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}