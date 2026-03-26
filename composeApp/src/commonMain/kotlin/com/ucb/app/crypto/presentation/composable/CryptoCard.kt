package com.ucb.app.crypto.presentation.composable

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.ucb.app.crypto.domain.model.CryptoModel

@Composable
fun CryptoCard(crypto: CryptoModel) {
    Card(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AsyncImage(
                    model = crypto.image,
                    contentDescription = crypto.name,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = crypto.name,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = crypto.symbol.uppercase(),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }


            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "$${formatPrice(crypto.price)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                val color = if (crypto.priceChange24h >= 0) Color(0xFF4CAF50) else Color(0xFFF44336)
                Text(
                    text = "${if (crypto.priceChange24h >= 0) "+" else ""}${formatPercentage(crypto.priceChange24h)}%",
                    color = color,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), thickness = 0.5.dp)


            Column {
                Text(
                    text = "Rank #${crypto.marketCapRank}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("High", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        Text("$${formatPrice(crypto.high24h)}", style = MaterialTheme.typography.labelSmall, fontSize = 9.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Low", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        Text("$${formatPrice(crypto.low24h)}", style = MaterialTheme.typography.labelSmall, fontSize = 9.sp)
                    }
                }
            }
        }
    }
}

private fun formatPrice(price: Double): String {
    return if (price < 1) {
        price.toString().take(7)
    } else {

        val parts = price.toString().split(".")
        if (parts.size > 1) {
            "${parts[0]}.${parts[1].take(2)}"
        } else {
            parts[0]
        }
    }
}

private fun formatPercentage(percent: Double): String {
    val parts = percent.toString().split(".")
    return if (parts.size > 1) {
        "${parts[0]}.${parts[1].take(2)}"
    } else {
        parts[0]
    }
}
