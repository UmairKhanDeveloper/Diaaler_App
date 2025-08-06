package com.example.diaaler_app.screen
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.diaaler_app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CallLogsScreen(navController: NavController) {
    val selectedTab = remember { mutableStateOf("Call Logs") }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Dial pad action */ },
                containerColor = Color(0xFF00C853)
            ) {
                Icon(Icons.Default.Dialpad, contentDescription = "Dialpad", tint = Color.White)
            }
        },
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Image(
                            painter = painterResource(id =R.drawable.logo),
                            contentDescription = "Profile",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE3F2FD)),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Hardik Pandya",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "+91 762256445",
                                color = Color.Gray,
                                fontSize = 13.sp
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = { /* Edit action */ }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color(0xFF673AB7))
                        }
                        IconButton(onClick = { /* Menu */ }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()) {

            // Tabs
            Row(modifier = Modifier.fillMaxWidth()) {
                TabItem("Call Logs", selectedTab.value == "Call Logs") {
                    selectedTab.value = "Call Logs"
                }
                TabItem("Call Recordings", selectedTab.value == "Call Recordings") {
                    selectedTab.value = "Call Recordings"
                }
            }

            Divider()

            LazyColumn(modifier = Modifier.padding(horizontal = 16.dp)) {
                item {
                    Text("Today", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
                    CallLogItem("Hardik Pandya", "Outgoing call, 1 m 12 s", "12:30 PM", true, true)
                }

                item {
                    Text("Yesterday", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
                    CallLogItem("Hardik Pandya", "Outgoing call, 1 m 11 s", "12:32 PM", true, true)
                    CallLogItem("Hardik Pandya", "Outgoing call, Not Received", "12:30 PM", false, false)
                    CallLogItem("Hardik Pandya", "Outgoing call, Not Received", "12:30 PM", false, false)
                    CallLogItem("Hardik Pandya", "Outgoing call, Not Received", "10:30 PM", false, false)
                }
            }
        }
    }
}

@Composable
fun CallLogItem(
    name: String,
    subText: String,
    time: String,
    isOutgoing: Boolean,
    isFollowUp: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Icon(
                imageVector = when {
                    isOutgoing -> Icons.Default.CallMade
                    else -> Icons.Default.CallMissed
                },
                contentDescription = null,
                tint = if (isOutgoing) Color(0xFF4CAF50) else Color.Red,
                modifier = Modifier.padding(end = 8.dp)
            )
            Column {
                Text(text = name, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                Text(text = subText, color = Color.Gray, fontSize = 12.sp)
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(text = time, fontSize = 12.sp)
            if (isFollowUp) {
                Text(
                    text = "Follow-Up Added",
                    color = Color(0xFF757575),
                    fontSize = 11.sp
                )
            }
        }
    }
    Divider()
}


@Composable
fun TabItem(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val background = if (isSelected) Color(0xFFE3F2FD) else Color.Transparent
    val textColor = if (isSelected) Color(0xFF3F51B5) else Color.Gray

    Box(
        modifier = Modifier
            .height(48.dp)
            .background(background)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = textColor, fontWeight = FontWeight.Medium)
    }
}
