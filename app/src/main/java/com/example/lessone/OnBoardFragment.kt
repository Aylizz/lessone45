package com.example.lessone.iu.detail.main.on_boardd

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.lessone.R

class OnBoardFragment : Fragment() {
    private lateinit var binding: FragmentOnBoardBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = fragmentOnBoardBinding.inflate(inflater,container,false)
        return binding.root

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)
            adapter = OnBoardAdapter(getOnBoardList(),::onClickStart, ::onSkip) {

            })
            binding.vpNotes.adapter = adapter
            }

        private fun onClickStart() : Unit{
            findNavController().navigate(R.id.mainFragment)

        }
        private fun onSkip(position : Int){
            binding.vpNotes.currentItem = position + 1
        }

            fun getOnBoardList() : List<OnBoardModel> {
                return listOf(
                    OnBoardModel(
                        title = "convenience",
                        desc = "Create notes in two clicks! Make notes of your thoughts, ideas and important tasks instantly."),

                    OnBoardModel(
                        title = "organization",
                        desc = "Create notes in two clicks! Make notes of your thoughts, ideas and important tasks instantly."),
                    OnBoardModel(
                        title = "Synchronization",
                        desc = "Create notes in two clicks! Make notes of your thoughts, ideas and important tasks instantly.")
            }
        }
    }
}