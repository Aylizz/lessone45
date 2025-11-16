package com.example.lessone

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //  supportFragmentManager.beginTransaction().replace(R.id.fragment_container, MainFragment())
        //       .commit()

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.item_on_board)

        val lottieView = findViewById<LottieAnimationView>(R.id.lottie_view)


        lottieView.setAnimation(R.raw.https://app.lottiefiles.com/share/a60ef788-c45c-454b-9da1-e88ebef6789e)

        lottieView.playAnimation()

        setContentView(R.layout.item_on_board)

        val lottieView = findViewById<LottieAnimationView>(R.id.lottie_view2)


        lottieView.setAnimation(R.raw.https://app.lottiefiles.com/share/fce21ed4-3251-4719-a46c-9949791ccbaf)
        lottieView.playAnimation()

        setContentView(R.layout.item_on_board)

        val lottieView = findViewById<LottieAnimationView>(R.id.lottie_view2)


        lottieView.setAnimation(R.raw.https://app.lottiefiles.com/share/41fcb75a-1fac-41d3-b8b9-65e7f239c767)
        lottieView.playAnimation()


}