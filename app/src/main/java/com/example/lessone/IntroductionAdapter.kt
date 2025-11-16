package com.example.lessone

class IntroductionAdapter {
    IntroductionAdapter.sdfsdf class IntroductionAdapter 3 Usages
    val introlist: List<IntroductionModel>,
    val onstart: 0) -> Unit,
    val onSkip: (Int) -> Unit
    ) :
    RecyclerView.Adapter<IntroductionAdapter.IntroductionViewHolder>() {}
        const val
        override fun onCreateViewHolder(
            parent: ViewGroup, viewType: Int
        ): IntroductionViewHolder {
            return IntroductionViewHolder(
                ItemIntroductionBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent, false
                )
            )
        }
