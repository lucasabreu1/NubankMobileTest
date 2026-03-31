package com.example.nubankmobiletest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nubankmobiletest.ui.theme.NubankMobileTestTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nubankmobiletest.domain.links.model.LinkModel
import com.example.nubankmobiletest.domain.links.model.OperationResult
import com.example.nubankmobiletest.feature.links.factory.LinksViewModelFactory
import com.example.nubankmobiletest.feature.links.viewmodel.LinksViewModel

@Composable
fun LinksScreen(viewModel: LinksViewModel) {

    val context = LocalContext.current

    val history by viewModel.historyLinks.collectAsStateWithLifecycle()
    val loading by viewModel.isLoading.collectAsStateWithLifecycle()

    var inputUrl by remember { mutableStateOf("") }

    LaunchedEffect(viewModel.errorEvent) {
        viewModel.errorEvent.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ){

        Column(
            modifier = Modifier
                        .padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TextField(
                    value = inputUrl,
                    onValueChange = { inputUrl = it },
                    placeholder = { Text("https://sou.nu") },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .weight(0.8f)
                        .height(50.dp)

                )

                Button(
                    onClick = {
                        viewModel.onShortenClicked(inputUrl)
                        inputUrl = ""
                    },
                    modifier = Modifier
                        .weight(0.2f)
                        .height(50.dp),
                    enabled = !loading,
                    shape = RoundedCornerShape(50),
                ) {

                    if (loading){
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.Black,
                            strokeWidth = 2.dp
                        )
                    }
                    else{
                        Icon(
                            modifier = Modifier,
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = stringResource(id = R.string.app_name)
                        )
                    }
                }
            }

            Text(
                text = "Recently shortened URLs",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 20.dp)
            )


            LazyColumn(modifier = Modifier.padding(top = 20.dp)) {
                items(history) { item ->
                    LinkCard(item)
                }
            }
        }
    }
}


@Composable
fun LinkCard(link: LinkModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.LightGray),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = link.alias,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = link.shortUrl,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1A73E8) // Link Blue
            )

            Text(
                text = link.originalURL,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val container = (application as NubankTestApplication).appContainer

        val useCase = container.shortenLinkUseCase

        val factory = LinksViewModelFactory(useCase)

        val viewModel: LinksViewModel by viewModels { factory }

        setContent {
                LinksScreen(viewModel)
            }
        }
}