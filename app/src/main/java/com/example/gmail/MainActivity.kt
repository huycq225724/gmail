package com.example.gmail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

data class Email(
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val avatarColor: String,
    val isStarred: Boolean = false
)

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EmailAdapter
    private val emails = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ActionBar
        supportActionBar?.title = "Inbox"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)

        emails.addAll(listOf(
            Email(
                "Edurila.com",
                "$19 Only (First 10 spots) - Bestselling...",
                "Are you looking to Learn Web Designin...",
                "12:34 PM",
                "#F5A623"
            ),
            Email(
                "Chris Abad",
                "Help make Campaign Monitor better",
                "Let us know your thoughts! No Images...",
                "11:22 AM",
                "#E85D4E"
            ),
            Email(
                "Tuto.com",
                "8h de formation gratuite et les nouvea...",
                "Photoshop, SEO, Blender, CSS, WordPre...",
                "11:04 AM",
                "#A3C639"
            ),
            Email(
                "support",
                "Société Ovh : suivi de vos services - hp...",
                "SAS OVH - http://www.ovh.com 2 rue K...",
                "10:26 AM",
                "#8899A6"
            ),
            Email(
                "Matt from Ionic",
                "The New Ionic Creator Is Here!",
                "Announcing the all-new Creator, build...",
                "9:45 AM",
                "#A3C639"
            )
        ))

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        adapter = EmailAdapter(emails)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Edit button
        val fab: FloatingActionButton = findViewById(R.id.fab)
        fab.setOnClickListener {
        }
    }
}