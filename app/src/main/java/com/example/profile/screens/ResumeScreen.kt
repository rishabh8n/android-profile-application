package com.example.profile.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profile.R
import com.example.profile.ui.theme.CardBackground
import com.example.profile.ui.theme.DividerColor
import androidx.compose.foundation.layout.statusBarsPadding
import com.example.profile.user.User
import com.example.profile.user.UserViewModel
import kotlinx.coroutines.delay

@Composable
fun DynamicResumeScreen(
    viewModel: UserViewModel,
    onDeleted: () -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val userState by viewModel.currentUser.collectAsState()
    val user = userState

    if (user == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No user data available.")
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(color = MaterialTheme.colorScheme.background)
            .verticalScroll(state = rememberScrollState())
            .padding(horizontal = 18.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, bottom = 28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "My Profile",
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Photo Section
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = MaterialTheme.colorScheme.tertiary, CircleShape)
                    .padding(4.dp)
                    .clip(CircleShape)
            ) {
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = "Profile picture",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = user.fullName,
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = user.email,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(color = MaterialTheme.colorScheme.tertiary)
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                AutoTimer()
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Personal Details
        SectionHeading("Personal Details")
        PersonalCard(user)

        Spacer(modifier = Modifier.height(28.dp))

        // Education Details
        SectionHeading("Education Details")
        EducationCard(user)

        Spacer(modifier = Modifier.height(28.dp))

        // Skills
        SectionHeading("Skills")
        SkillCard(user)

        Spacer(modifier = Modifier.height(28.dp))

        // Delete Account Action
        Button(
            onClick = { viewModel.deleteCurrentUser(onDeleted) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete My Data", color = MaterialTheme.colorScheme.onError)
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SectionHeading(title: String) {
    Text(text= title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
}

@Composable
fun PersonalCard(user: User) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(20.dp))
            .background(CardBackground, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        DataRow("FullName", user.fullName)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Date Of Birth", user.dob)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Email", user.email)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Github Profile", user.github)
    }
}

@Composable
fun EducationCard(user: User) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(20.dp))
            .background(CardBackground, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Column {
            Text(
                text = user.pgInstitute,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = user.pgDuration,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Course", user.pgCourse)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Degree", user.pgDegree)
    }

    Spacer(modifier = Modifier.height(18.dp))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(20.dp))
            .background(CardBackground, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Column {
            Text(
                text = user.ugInstitute,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = user.ugDuration,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Course", user.ugCourse)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Degree", user.ugDegree)
    }
}

@Composable
fun AutoTimer(modifier: Modifier = Modifier) {
    var elapsedSeconds by remember { mutableLongStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            elapsedSeconds++
        }
    }

    val hours = elapsedSeconds / 3600
    val minutes = (elapsedSeconds % 3600) / 60
    val seconds = elapsedSeconds % 60

    val formattedTime = "%02d:%02d:%02d".format(
        hours, minutes, seconds
    )

    Text(
        text = formattedTime,
        modifier = modifier,
        fontSize = 22.sp,
        fontWeight = FontWeight.SemiBold,
        color = CardBackground
    )
}

@Composable
fun DataRow(label: String, value: String){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            text = label,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1.35f)
        )
    }
}

@Composable
fun SkillCard(user: User) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(20.dp))
            .background(CardBackground, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        DataRow("Languages", user.languages)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Databases", user.databases)
        HorizontalDivider(thickness = 1.dp, color = DividerColor)
        DataRow("Frameworks", user.frameworks)
    }
}