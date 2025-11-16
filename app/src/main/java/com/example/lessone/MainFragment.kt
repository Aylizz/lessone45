package com.example.lessone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup


class MainFragment : Fragment() {
    private lateinit var binding: FragmentMainBinding
    private lateinit var adapter: SerialAdapter
    private var listSerial = arrayListOf<SerialModel>()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return inflater.inflate(R.layout.fragment_main, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
        adapter = SerialAdapter(listSerial, onCLick = { model ->
            findNavController().navigate(R.id.action_mainFragment_to_detailFragment(model))
        })
        binding.rvSerials.adapter = adapter
    }

    fun loadData() {
        listSerial.add(
            SerialModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSaY3rm8ipW30X60FjYZI7m5gXEn_a_UVjGNus5pEccJAE19THpU5Kww8gBmQ8KVg_DfoI&usqp=CAU",
                name = "Chainsaw Man",
                episode = "S1.E5",
                date = "Thur,Oct 23, 2025"
            )
        )

        listSerial.add(
            SerialModel(
                img = "https://m.media-amazon.com/images/M/MV5BMTMxNzYwMjc1Ml5BMl5BanBnXkFtZTcwNDI3MDE3Mg@@._V1_.jpg",
                name = "Jennifer's body",
                episode = "S2.E10",
                date = "Fr,Sep 18, 2009"
            )
        )
        listSerial.add(
            SerialModel(
                img = "https://i.redd.it/rxjt8utss6ke1.jpeg",
                name = "500 days of summer",
                episode = "S1.E9",
                date = "Tue,Jan 17, 2009"
            )
        )
        listSerial.add(
            SerialModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSaY3rm8ipW30X60FjYZI7m5gXEn_a_UVjGNus5pEccJAE19THpU5Kww8gBmQ8KVg_DfoI&usqp=CAU",
                name = "Chainsaw Man",
                episode = "S1.E5",
                date = "Thur,Oct 23, 2025"
            )
        )

        listSerial.add(
            SerialModel(
                img = "https://m.media-amazon.com/images/M/MV5BMTMxNzYwMjc1Ml5BMl5BanBnXkFtZTcwNDI3MDE3Mg@@._V1_.jpg",
                name = "Jennifer's body",
                episode = "S2.E10",
                date = "Fr,Sep 18, 2009"
            )
        )
        listSerial.add(
            SerialModel(
                img = "https://i.redd.it/rxjt8utss6ke1.jpeg",
                name = "500 days of summer",
                episode = "S1.E9",
                date = "Tue,Jan 17, 2009"
            )
        )
    }
}