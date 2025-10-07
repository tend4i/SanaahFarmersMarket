package com.example.sanaah.ui.screens.home

import android.R.attr.onClick
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.sanaah.R
import com.example.sanaah.navigation.*
import com.example.sanaah.ui.screens.contact.Button
import com.example.sanaah.ui.screens.contact.ContactScreen

//import com.example.sanaah.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    //authViewModel: AuthViewModel
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Hero Section with Background Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.farm), // Add a hero image
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Overlay with text
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Welcome to Sanaah",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Your Online Farmers Market",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )
                }
            }
        }

        // Features Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                "Why Choose Sanaah?",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FeatureCard(
                    drawableId = R.drawable.ecofriendly,
                    title = "All natural",
                    description = "Eco-friendly farming products"
                )
                FeatureCard(
                    drawableId = R.drawable.delivery,
                    title = "Fast Delivery",
                    description = "Quick and reliable shipping to all parts of the country"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FeatureCard(
                    drawableId = R.drawable.quality,
                    title = "Quality",
                    description = "Verified sellers and products"
                )
                FeatureCard(
                    drawableId = R.drawable.support,
                    title = "Support",
                    description = "24/7 customer service"
                )
            }
        }

        // Get Started Button
        //Button(
            //onClick = { authViewModel.checkCurrentUser() },
            //modifier = Modifier
                //.fillMaxWidth()
                //.padding(16.dp),
            //colors = ButtonDefaults.buttonColors(
                //containerColor = MaterialTheme.colorScheme.primary
            //)
        //) {
            //Text(
               // "Get Started",
                //style = MaterialTheme.typography.titleMedium,
                //modifier = Modifier.padding(vertical = 8.dp)
            //)



        TextButton(
            onClick = { navController.navigate(ROUT_USER_PRODUCTS) }
        ) {
            Text("Press Here to Start")
        }



        }


    }


@Composable
private fun FeatureCard(
    @DrawableRes drawableId: Int,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = drawableId),
                contentDescription = null,
                modifier = Modifier.size(32.dp),
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(navController = rememberNavController())
}

