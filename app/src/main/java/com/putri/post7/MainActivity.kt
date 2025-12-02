package com.putri.post7

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.putri.post7.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var api: ApiService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // WAJIB! tanpa ini RecyclerView tidak tampil
        binding.rvBooks.layoutManager = LinearLayoutManager(this)

        api = Retrofit.Builder()
            .baseUrl("https://potterapi-fedeperin.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)

        loadBooks()
    }

    private fun loadBooks() {
        api.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(
                call: Call<List<Book>>,
                response: Response<List<Book>>
            ) {
                val books = response.body() ?: return

                val adapter = BookAdapter(books) { book ->
                    val intent = Intent(this@MainActivity, DetailActivity::class.java)
                    intent.putExtra("title", book.title)
                    intent.putExtra("original", book.originalTitle)
                    intent.putExtra("release", book.releaseDate)
                    intent.putExtra("desc", book.description)
                    intent.putExtra("cover", book.cover)
                    intent.putExtra("pages", book.pages)
                    startActivity(intent)
                }

                binding.rvBooks.adapter = adapter
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Failed: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
