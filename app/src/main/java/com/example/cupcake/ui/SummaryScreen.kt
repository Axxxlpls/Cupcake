package com.example.cupcake.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.cupcake.R
import com.example.cupcake.data.OrderUiState

@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onSendButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column {
            SummaryItem(
                label = stringResource(R.string.quantity),
                value = "${orderUiState.quantity} cupcakes"
            )

            Divider()

            SummaryItem(
                label = stringResource(R.string.flavor),
                value = orderUiState.flavor
            )

            Divider()

            SummaryItem(
                label = stringResource(R.string.pickup_date),
                value = orderUiState.date
            )

            Divider()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Subtotal ${orderUiState.price}",
                modifier = Modifier.align(Alignment.End)
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Button(
                onClick = onSendButtonClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.send))
            }

            Button(
                onClick = onCancelButtonClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(R.string.cancel))
            }
        }
    }
}

@Composable
fun SummaryItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(vertical = 8.dp)
    ) {
        Text(text = label)
        Text(text = value)
    }
}