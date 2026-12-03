package com.example.profile.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profile.user.User
import com.example.profile.user.UserViewModel

@Composable
fun RegisterScreen(
    viewModel: UserViewModel,
    onRegistered: () -> Unit
) {
    // Personal
    var fullName by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var github by remember { mutableStateOf("") }

    // PG
    var pgInstitute by remember { mutableStateOf("") }
    var pgDuration by remember { mutableStateOf("") }
    var pgCourse by remember { mutableStateOf("") }
    var pgDegree by remember { mutableStateOf("") }

    // UG
    var ugInstitute by remember { mutableStateOf("") }
    var ugDuration by remember { mutableStateOf("") }
    var ugCourse by remember { mutableStateOf("") }
    var ugDegree by remember { mutableStateOf("") }

    // Skills
    var languages by remember { mutableStateOf("") }
    var databases by remember { mutableStateOf("") }
    var frameworks by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Create Your Resume Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold)

        // Personal Section
        Text("Personal Details", fontWeight = FontWeight.SemiBold)
        OutlinedTextField(value = fullName, onValueChange = { fullName = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("Date Of Birth (DD/MM/YYYY)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = github, onValueChange = { github = it }, label = { Text("Github Profile") }, modifier = Modifier.fillMaxWidth())

        // PG Section
        Text("Post Graduation Details", fontWeight = FontWeight.SemiBold)
        OutlinedTextField(value = pgInstitute, onValueChange = { pgInstitute = it }, label = { Text("PG Institute Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = pgDuration, onValueChange = { pgDuration = it }, label = { Text("PG Duration (e.g. 2024 - 2027)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = pgCourse, onValueChange = { pgCourse = it }, label = { Text("PG Course") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = pgDegree, onValueChange = { pgDegree = it }, label = { Text("PG Degree") }, modifier = Modifier.fillMaxWidth())

        // UG Section
        Text("Under Graduation Details", fontWeight = FontWeight.SemiBold)
        OutlinedTextField(value = ugInstitute, onValueChange = { ugInstitute = it }, label = { Text("UG Institute Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = ugDuration, onValueChange = { ugDuration = it }, label = { Text("UG Duration (e.g. 2020 - 2023)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = ugCourse, onValueChange = { ugCourse = it }, label = { Text("UG Course") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = ugDegree, onValueChange = { ugDegree = it }, label = { Text("UG Degree") }, modifier = Modifier.fillMaxWidth())

        // Skills Section
        Text("Skills", fontWeight = FontWeight.SemiBold)
        OutlinedTextField(value = languages, onValueChange = { languages = it }, label = { Text("Languages") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = databases, onValueChange = { databases = it }, label = { Text("Databases") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = frameworks, onValueChange = { frameworks = it }, label = { Text("Frameworks") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (fullName.isNotBlank()) {
                    val newUser = User(
                        fullName = fullName,
                        dob = dob,
                        email = email,
                        github = github,
                        pgInstitute = pgInstitute,
                        pgDuration = pgDuration,
                        pgCourse = pgCourse,
                        pgDegree = pgDegree,
                        ugInstitute = ugInstitute,
                        ugDuration = ugDuration,
                        ugCourse = ugCourse,
                        ugDegree = ugDegree,
                        languages = languages,
                        databases = databases,
                        frameworks = frameworks
                    )
                    viewModel.registerUser(newUser, onRegistered)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Profile & Go to Resume")
        }
    }
}
