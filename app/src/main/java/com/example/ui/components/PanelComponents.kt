package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PanelBorderCrimson
import com.example.ui.theme.PanelBorderSubtle
import com.example.ui.theme.PanelCardActiveBottom
import com.example.ui.theme.PanelCardActiveTop
import com.example.ui.theme.PanelCardBottom
import com.example.ui.theme.PanelCardTop
import com.example.ui.theme.PanelCrimson
import com.example.ui.theme.PanelCrimsonGlow
import com.example.ui.theme.PanelEmblemBg
import com.example.ui.theme.PanelEmerald
import com.example.ui.theme.PanelIconTint
import com.example.ui.theme.PanelIconWell
import com.example.ui.theme.PanelIconWellActive
import com.example.ui.theme.PanelRoseAccent
import com.example.ui.theme.PanelStatusSurface
import com.example.ui.theme.PanelSwitchOffTrack
import com.example.ui.theme.PanelTextMuted
import com.example.ui.theme.PanelTextPrimary
import com.example.ui.theme.PanelTextSecondary
import kotlin.math.roundToInt

@Composable
fun PanelHeader(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "emblem_glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.28f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_alpha"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(74.dp)
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                PanelCrimson.copy(alpha = glowAlpha),
                                Color.Transparent
                            ),
                            center = center,
                            radius = size.maxDimension * 0.85f
                        )
                    )
                }
                .clip(RoundedCornerShape(22.dp))
                .background(PanelEmblemBg)
                .border(2.dp, PanelCrimson, RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Bolt,
                contentDescription = stringResource(R.string.cd_brand_emblem),
                tint = PanelRoseAccent,
                modifier = Modifier.size(38.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = stringResource(R.string.panel_eyebrow),
            style = MaterialTheme.typography.labelMedium,
            color = PanelRoseAccent,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = stringResource(R.string.panel_title),
            style = MaterialTheme.typography.headlineMedium,
            color = PanelTextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = stringResource(R.string.panel_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = PanelTextMuted,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun PanelStatusBar(
    isDemoApplied: Boolean,
    activeOptionCount: Int,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "status_pulse")
    val dotScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot_scale"
    )

    val statusLabel = if (isDemoApplied) {
        stringResource(R.string.status_applied)
    } else {
        stringResource(R.string.status_ready)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(PanelStatusSurface)
            .border(1.dp, PanelBorderSubtle, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier.size(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size((10 * dotScale).dp)
                        .clip(CircleShape)
                        .background(PanelEmerald.copy(alpha = 0.25f))
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(PanelEmerald)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "$statusLabel • $activeOptionCount/5",
                style = MaterialTheme.typography.bodyMedium,
                color = PanelTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(PanelEmerald.copy(alpha = 0.12f))
                .border(1.dp, PanelEmerald.copy(alpha = 0.35f), RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = stringResource(R.string.badge_safe_mode),
                style = MaterialTheme.typography.labelSmall,
                color = PanelEmerald,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PanelOptionCard(
    title: String,
    description: String,
    icon: ImageVector,
    iconContentDescription: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    cardTestTag: String,
    switchTestTag: String,
    modifier: Modifier = Modifier,
    extraContent: (@Composable ColumnScope.() -> Unit)? = null
) {
    val topColor by animateColorAsState(
        targetValue = if (checked) PanelCardActiveTop else PanelCardTop,
        animationSpec = tween(220),
        label = "card_top"
    )
    val bottomColor by animateColorAsState(
        targetValue = if (checked) PanelCardActiveBottom else PanelCardBottom,
        animationSpec = tween(220),
        label = "card_bottom"
    )
    val borderColor by animateColorAsState(
        targetValue = if (checked) PanelBorderCrimson else PanelBorderSubtle,
        animationSpec = tween(220),
        label = "card_border"
    )
    val iconWellColor by animateColorAsState(
        targetValue = if (checked) PanelIconWellActive else PanelIconWell,
        animationSpec = tween(220),
        label = "icon_well"
    )

    val cardShape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag(cardTestTag)
            .clip(cardShape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(topColor, bottomColor)
                )
            )
            .border(1.dp, borderColor, cardShape)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    role = Role.Switch,
                    onClick = { onCheckedChange(!checked) }
                )
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(iconWellColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = iconContentDescription,
                        tint = if (checked) PanelCrimson else PanelIconTint,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = PanelTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = PanelTextMuted,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            PanelToggleSwitch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                contentDescription = title,
                testTag = switchTestTag
            )
        }

        if (extraContent != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 15.dp, end = 15.dp, bottom = 15.dp)
            ) {
                extraContent()
            }
        }
    }
}

@Composable
fun PanelToggleSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    contentDescription: String,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val trackColor by animateColorAsState(
        targetValue = if (checked) PanelCrimson else PanelSwitchOffTrack,
        animationSpec = tween(200),
        label = "switch_track"
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 21.dp else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "switch_thumb"
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag(testTag)
            .semantics { this.contentDescription = contentDescription }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Switch,
                onClick = { onCheckedChange(!checked) }
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(48.dp)
                .height(27.dp)
                .drawBehind {
                    if (checked) {
                        drawRoundRect(
                            color = PanelCrimsonGlow,
                            cornerRadius = androidx.compose.ui.geometry.CornerRadius(30.dp.toPx())
                        )
                    }
                }
                .clip(RoundedCornerShape(30.dp))
                .background(trackColor)
                .padding(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .offset(x = thumbOffset)
                    .size(19.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}

@Composable
fun FovControlSection(
    fovSize: Int,
    enabled: Boolean,
    onFovChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val contentAlpha = if (enabled) 1f else 0.45f

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 2.dp)
            .alpha(contentAlpha)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.label_fov_size),
                    style = MaterialTheme.typography.titleSmall,
                    color = PanelTextPrimary
                )
                Spacer(modifier = Modifier.width(10.dp))
                FovReticleMiniPreview(
                    fovSize = fovSize,
                    enabled = enabled
                )
            }

            Text(
                text = fovSize.toString(),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontFeatureSettings = "tnum",
                    fontSize = 15.sp
                ),
                color = PanelRoseAccent,
                modifier = Modifier.testTag("fov_value_text")
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Slider(
            value = fovSize.toFloat(),
            onValueChange = { onFovChange(it.roundToInt()) },
            valueRange = 10f..180f,
            enabled = enabled,
            colors = SliderDefaults.colors(
                thumbColor = PanelCrimson,
                activeTrackColor = PanelCrimson,
                inactiveTrackColor = PanelSwitchOffTrack,
                disabledThumbColor = PanelCrimson.copy(alpha = 0.5f),
                disabledActiveTrackColor = PanelCrimson.copy(alpha = 0.4f),
                disabledInactiveTrackColor = PanelSwitchOffTrack.copy(alpha = 0.5f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("slider_fov")
        )
    }
}

@Composable
private fun FovReticleMiniPreview(
    fovSize: Int,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    val fraction = ((fovSize - 10f) / 170f).coerceIn(0f, 1f)
    Canvas(modifier = modifier.size(22.dp)) {
        val radius = (size.minDimension / 2f) * (0.35f + fraction * 0.55f)
        val ringColor = if (enabled) PanelRoseAccent else PanelTextMuted
        drawCircle(
            color = ringColor.copy(alpha = 0.2f),
            radius = size.minDimension / 2f,
            style = Stroke(width = 1.dp.toPx())
        )
        drawCircle(
            color = ringColor,
            radius = radius,
            style = Stroke(width = 1.5.dp.toPx())
        )
        drawCircle(
            color = PanelCrimson,
            radius = 1.8.dp.toPx(),
            center = Offset(size.width / 2f, size.height / 2f)
        )
    }
}
