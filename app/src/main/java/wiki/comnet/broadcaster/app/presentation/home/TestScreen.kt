package wiki.comnet.broadcaster.app.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import wiki.comnet.broadcaster.core.common.Result
import wiki.comnet.broadcaster.features.comnet.domain.model.Voucher


@Composable
fun TestScreen(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .fillMaxSize(),

        ) {
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        Row {
            Box(
                modifier = Modifier
                    .height(48.dp)
                    .width(150.dp)
                    .dropShadow(
                        shape = RoundedCornerShape(18.dp),
                        shadow = Shadow(
                            radius = 30.dp,
                            spread = (-10).dp,
                            offset = DpOffset(x = 0.dp, y = 10.dp),
                            color = Color(0x66F9B541)
                        )
                    )
                    .clip(
                        RoundedCornerShape(
                            topEnd = 24.dp,
                            bottomEnd = 24.dp
                        )
                    )
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFf9a825),                         // from-primary-container
                                Color(0xFFF9B541),                         // via-amber-400
                                Color(0xFFFFB300)                          // to-amber-500
                            ),
                            start = Offset(0f, 0f),               // Top Left
                            end = Offset(
                                Float.POSITIVE_INFINITY,
                                Float.POSITIVE_INFINITY
                            ) // Bottom Right
                        )
                    )

                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        "SITHUSITHUSITHU",
                        color = Color(0xFF451a03),
                        fontSize = 12.sp,
                        fontWeight = FontWeight(600),
                        lineHeight = 12.sp,
                    )
                    Text(
                        "123435345",
                        color = Color(0x99451a03),
                        fontSize = 10.sp,
                        lineHeight = 10.sp,
                    )
                }
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Box {
                IconButton(
                    onClick = {},
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "",
                        tint = Color.Black,
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Box(
            modifier = Modifier.padding(
                horizontal = 16.dp
            )
        ) {

            PackageCard(
                modifier = Modifier,
                activeVoucherState = Result.Success(
                    Voucher(
                        id = "s",
                        name = "test",
                        totalDataQuotaBytes = 10_000_000_000L,
                        usedDataQuotaBytes = 2_500_000_000L,
                        expiredIn = 10000,
                        expiredAt = "2026-04-26",
                    )
                ),
                refreshActiveVoucher = {},
                redeemVoucherState = Result.Initial,
                redeemVoucher = {},
                onActiveVoucherExpired = {}
            )
        }
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//        ) {
//            Box(
//                modifier = Modifier
//                    .size(48.dp, 48.dp)
//                    .clip(RoundedCornerShape(24.dp))
//                    .background(Color.Yellow)
//            ) { }
//            Box(
//                modifier = Modifier
//                    .width(100.dp)
//                    .height(32.dp)
//                    .background(Color.Red)
//            ) { }
//        }
    }
}
