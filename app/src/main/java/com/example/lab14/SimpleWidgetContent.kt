package com.example.lab14

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.ButtonDefaults
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

class SimpleWidgetContent : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                MatrixWidgetContent()
            }
        }
    }

    @Composable
    private fun MatrixWidgetContent() {
        val whiteColor = ColorProvider(Color.White, Color.White)
        val blueColor = ColorProvider(Color(0xFF0015FF), Color(0xFF0015FF))
        val redColor = ColorProvider(Color(0xFFFF0000), Color(0xFFFF0000))
        val grayColor = ColorProvider(Color(0xFF333333), Color(0xFF333333))

        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "¿Qué pastilla elegirías?",
                style = TextStyle(
                    color = whiteColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = GlanceModifier.height(4.dp))

            Image(
                provider = ImageProvider(R.drawable.matrix_choice),
                contentDescription = "Píldoras Matrix",
                modifier = GlanceModifier
                    .fillMaxWidth()
                    .defaultWeight(),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = GlanceModifier.height(4.dp))

            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = GlanceModifier.width(8.dp))

                Button(
                    text = "Azul",
                    onClick = actionStartActivity<BluePillActivity>(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = blueColor,
                        contentColor = whiteColor
                    )
                )

                Spacer(modifier = GlanceModifier.width(8.dp))

                Button(
                    text = "Roja",
                    onClick = actionStartActivity<RedPillActivity>(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = redColor,
                        contentColor = whiteColor
                    )
                )
            }
        }
    }
}
