package com.example.profile.user

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    // Personal Details
    val fullName: String,
    val dob: String,
    val email: String,
    val github: String,

    // PG Education
    val pgInstitute: String,
    val pgDuration: String,
    val pgCourse: String,
    val pgDegree: String,

    // UG Education
    val ugInstitute: String,
    val ugDuration: String,
    val ugCourse: String,
    val ugDegree: String,

    // Skills
    val languages: String,
    val databases: String,
    val frameworks: String
)