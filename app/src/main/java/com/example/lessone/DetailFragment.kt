
package com.example.lessone

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.lessone.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
}
private lateinit var binding: FragmentDetailBinding
private val args: DetailFragmentArgs by navArgs()

override fun onCreateView(
    inflater: LayoutInflater, container: ViewGroup?,
    savedInstanceState: Bundle?
): View? {

    return inflater.inflate(R.layout.fragment_detail, container, false)
}

override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
    super.onViewCreated(view, savedInstanceState)
    val model = args.model

    with(binding) {
        imgSerial.loadImg(model.img)
        tvTitle.text = model.name
        tvEpisode.text = model.episode
        tvDate.text = model.date
    }
}
}
fun ImageView.loadImg(img: String) {
    Glide.with(this).load(img).into(this)
}