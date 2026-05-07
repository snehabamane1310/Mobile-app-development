package com.example.smartcampusapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat

class DashboardActivity : AppCompatActivity() {

    lateinit var spinner: Spinner
    lateinit var submitBtn: Button
    lateinit var emailBtn: Button
    lateinit var profileBtn: Button
    lateinit var popupBtn: Button
    lateinit var notifyBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        spinner = findViewById(R.id.spinner)
        submitBtn = findViewById(R.id.submitBtn)
        emailBtn = findViewById(R.id.emailBtn)
        profileBtn = findViewById(R.id.profileBtn)
        popupBtn = findViewById(R.id.popupBtn)
        notifyBtn = findViewById(R.id.notifyBtn)

        // Spinner
        val dept = arrayOf("CSE", "IT", "Mechanical", "Civil")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            dept
        )
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                Toast.makeText(
                    this@DashboardActivity,
                    "Selected: ${dept[position]}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // Submit button
        submitBtn.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Submit")
                .setMessage("Are you sure?")
                .setPositiveButton("Yes") { _, _ ->
                    Toast.makeText(this, "Submitted", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }

        // Open Website
        emailBtn.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            )
            startActivity(intent)
        }

        // Explicit Intent
        profileBtn.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Popup Menu
        popupBtn.setOnClickListener { v ->
            val popup = PopupMenu(this, v)
            popup.menu.add("Settings")
            popup.menu.add("Help")
            popup.menu.add("Logout")

            popup.setOnMenuItemClickListener {
                Toast.makeText(this, it.title, Toast.LENGTH_SHORT).show()
                true
            }

            popup.show()
        }

        // Notification
        notifyBtn.setOnClickListener {
            showNotification()
        }
    }

    private fun showNotification() {
        val channelId = "101"
        val manager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Default",
                NotificationManager.IMPORTANCE_HIGH
            )
            channel.enableVibration(true)
            manager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("Smart Campus")
            .setContentText("New Notification Received!")
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setDefaults(android.app.Notification.DEFAULT_ALL)
            .setAutoCancel(true)

        manager.notify(100, builder.build())
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add("Home")
        menu.add("Profile")
        menu.add("Exit")
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        Toast.makeText(this, item.title, Toast.LENGTH_SHORT).show()
        return true
    }
}