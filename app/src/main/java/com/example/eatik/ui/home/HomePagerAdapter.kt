package com.example.eatik.ui.home

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class HomePagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> MenuListFragment.newInstance("TERSEDIA")
            else -> MenuListFragment.newInstance("HABIS")
        }
    }

    override fun getItemCount(): Int = 2

    }