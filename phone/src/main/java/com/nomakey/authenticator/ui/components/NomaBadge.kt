package com.nomakey.authenticator.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nomakey.authenticator.ui.theme.NomaKeyError
import com.nomakey.authenticator.ui.theme.NomaOtpUrgent

enum class NomaBadgeVariant { Success, Warning, Error, Neutral }

@Composable
fun NomaBadge(
    text: String,
    variant: NomaBadgeVariant,
    modifier: Modifier = Modifier
) {
    val (bg, fg) = when (variant) {
        NomaBadgeVariant.Success -> Color(0xFF2E7D32) to Color.White
        NomaBadgeVariant.Warning -> NomaOtpUrgent to Color.White
        NomaBadgeVariant.Error -> NomaKeyError to Color.White
        NomaBadgeVariant.Neutral -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = bg
    ) {
        Text(
            text = text,
            color = fg,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
