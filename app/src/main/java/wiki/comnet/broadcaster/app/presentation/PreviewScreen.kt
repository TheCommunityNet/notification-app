package wiki.comnet.broadcaster.app.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import wiki.comnet.broadcaster.R
import wiki.comnet.broadcaster.app.presentation.component.CustomText
import wiki.comnet.broadcaster.app.presentation.home.BaseCard
import wiki.comnet.broadcaster.ui.theme.Amber950

@Preview()
@Composable
fun PreviewScreen(
    paddingValues: PaddingValues = PaddingValues.Zero,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
//            .background(Color.White.copy(alpha = 0.3f))
    ) {
        BaseCard(
            modifier = Modifier,
            shape = RoundedCornerShape(
                topStart = 0.dp,
                topEnd = 0.dp,
                bottomStart = 18.dp,
                bottomEnd = 18.dp
            )
        ) {
            Row(
                modifier = Modifier.padding(
                    top = paddingValues.calculateTopPadding(),
                    bottom = 0.dp,
                    start = 20.dp,
                    end = 20.dp,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    CustomText(
                        text = "SITHU",
                        fontSize = 14.sp,
                        color = Amber950,
                        fontWeight = FontWeight.Bold
                    )
                    CustomText(
                        text = "d884f10ea60737a9",
                        fontSize = 10.sp,
                        color = Amber950.copy(alpha = 0.6f)
                    )
                }

                Spacer(
                    modifier = Modifier.weight(1f)
                )

                Row(
                    modifier = Modifier
                        .offset(8.dp)
                ) {
                    IconButton(
                        onClick = { },
                        modifier = Modifier,
                        colors = IconButtonDefaults.iconButtonColors()
                            .copy(
                                contentColor = Amber950.copy(alpha = 0.6f),
                            )
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.qr),
                            contentDescription = null,

                            )
                    }

                    IconButton(
                        onClick = { },
                        colors = IconButtonDefaults.iconButtonColors()
                            .copy(
                                contentColor = Amber950.copy(alpha = 0.6f),
                            )
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.bell),
                            contentDescription = null
                        )
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 120.dp, max = 140.dp)
                .offset(y = -(68).dp)
                .padding(
                    top = 8.dp,
                    bottom = 8.dp,
                    start = 20.dp,
                    end = 20.dp,
                )
                .dropShadow(
                    shape = RoundedCornerShape(12.dp),
                    shadow = Shadow(
                        radius = 8.dp,       // Reduced blur for a crisper look
                        spread = (-2).dp,     // Slightly less aggressive spread
                        offset = DpOffset(x = 0.dp, y = 2.dp), // Lower Y offset moves it closer to the object
                        color = Color(0x1A000000) // 12% Alpha Black (Natural) or 0x1AF9B541 for Tinted
                    )
                )
                .clip(
                    shape = RoundedCornerShape(
                        18.dp
                    )
                )
                .background(Color(0xFFF5F5F5))
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp,
                ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                CustomText(
                    text = stringResource(R.string.package_title),
                    fontSize = 10.sp,
                )
                CustomText(
                    text = "၁ရက်/၂,၅၀၀",
                    fontSize = 14.sp,
                )

                Spacer(
                    modifier = Modifier.weight(1f)
                )

                CustomText(
                    text = "၁၃ရက်၂၁နာရီ၅၁မိနစ်",
                    fontSize = 20.sp,
                )
            }
        }
    }
}