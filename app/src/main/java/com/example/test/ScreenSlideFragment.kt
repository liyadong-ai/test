package com.example.test

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.test.databinding.FragmentScreenSlideHostBinding

/**
 * 父 Fragment：托管 ViewPager2，每一页为 [ScreenSlidePageFragment]。
 * 通过 [newInstance] 创建，可指定初始页码。
 */
class ScreenSlideFragment : Fragment() {

    private var _binding: FragmentScreenSlideHostBinding? = null
    private val binding get() = _binding!!

    private lateinit var backCallback: OnBackPressedCallback
    private lateinit var pageChangeCallback: ViewPager2.OnPageChangeCallback

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScreenSlideHostBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.pager.adapter = ScreenSlidePagerAdapter(this)
        binding.pager.setPageTransformer(CardPageTransformer())

        binding.pager.setCurrentItem(3, false)

        backCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                binding.pager.currentItem = binding.pager.currentItem - 1
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, backCallback)

        pageChangeCallback = object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                backCallback.isEnabled = position > 0
            }
        }
        binding.pager.registerOnPageChangeCallback(pageChangeCallback)
    }

    override fun onDestroyView() {
        binding.pager.unregisterOnPageChangeCallback(pageChangeCallback)
        super.onDestroyView()
        _binding = null
    }

    private class ScreenSlidePagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
        override fun getItemCount(): Int = 5
        override fun createFragment(position: Int): Fragment = ScreenSlidePageFragment()
    }
}
