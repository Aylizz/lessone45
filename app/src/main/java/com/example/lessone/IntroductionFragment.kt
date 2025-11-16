package com.example.lessone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavController
import androidx.navigation.NavOptions


class IntroductionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentIntroductionbinding inflate (inflater, container, false)
        return binding.root
    }
                override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = IntroductionAdapter ( getList(), ::onClickStart,::onCLickStop)
        binding.vpIntro.adapter = adapter
        bindjng.dotsIndicator.attachTo(Binding. vpIntro)
                    fun getList(): List<IntroductionModel> {
                        1 Usage
                                return listof()
                        IntroductionModel(
                            titie = "Convenience",
                            "Create notes in just two clicks! Capture your thoughts,..."
                                    image = "board_design_strategy.json"
                        )


                        fun onClickStart() {
                            NavController().navigate(
                                R.id.action_introductionFragment_to_mainFragment
                            )
                            fun onClickStop(position: Int) {
                                binding.vpIntro.currentItem = position + 1
                            }
                        }
