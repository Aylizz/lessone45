package com.example.lessone

import androidx.recyclerview.widget.RecyclerView
import android.view.ViewGroup
import com.ika.com.example.lessone.databinding.ItemSerialBinding

class SerialAdapter( val  serialList: ArrayList<SerialModel>, val onCLick: (SerialModel) -> Unit):
    RecyclerView.Adapter<SerialAdapter.SerialViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SerialViewHolder {
        return SerialViewHolder(
            ItemSerialBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
        override fun onBindViewHolder(
            holder: SerialViewHolder,
            position: Int
        ) {
            holder.onBInd(serialList[position])
        }
    }
    override fun getItemCount() = serialLIst.size

    inner class SerialViewHolder(private val binding:ItemSerialBinding):
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(serialMOdel:SerialModel) {
            binding.tvName.text = serialMOdel.name
            binding.tvEpisode.text = serialModel.episode
            binding.tvDate.text = serialModel.date
            Glide.with(binding.imgSerial).load(serialModel.img).into(binding.imgSerial);
            binding.root.setOnCLickListener { }
            onCLick(serialMOdel)
        }

    }
}