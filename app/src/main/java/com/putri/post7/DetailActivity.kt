package com.putri.post7

import android.os.Bundle
import com.putri.post7.databinding.ActivityDetailBinding
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val original = intent.getStringExtra("original")
        val release = intent.getStringExtra("release")
        val desc = intent.getStringExtra("desc")
        val cover = intent.getStringExtra("cover")
        val pages = intent.getIntExtra("pages", 0)


        binding.txtDetailTitle.text = title
        binding.txtDetailOriginal.text = original
        binding.txtDetailRelease.text = release
        binding.txtDetailDesc.text = desc
        binding.txtDetailPages.text = "Pages : $pages"
        Glide.with(this)
            .load(intent.getStringExtra("cover"))
            .into(binding.imgDetailCover)

    }
}
