package com.example.mobileapp.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.mobileapp.data.Listing
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
//screen displays the details of a selected marketplace listing
@Composable
fun ItemDetailsScreen(listing: Listing?) {
    //checks whether the selected listing exits
    if (listing == null) {
        Text("Listing not found")
    } else {
        //main layout for the item details screen
        Column(
            modifier = Modifier.fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        )
        {
            //displays the screen heading using the app theme
            Text(
                text = "Item Details",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        //card containing the selected listing information
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {

                //arranges the listing details vertically inside the card
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    //displays the title of selected listing
                    Text(
                        text = listing.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    //display the listing price in euros
                    Text(
                        text = "€${listing.price}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    //displays the description section heading
                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    //displays the full description of the selected item
                    Text(
                        text = listing.description,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

}