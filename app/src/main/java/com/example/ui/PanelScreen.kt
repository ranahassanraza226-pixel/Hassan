package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Adjust
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.components.FovControlSection
import com.example.ui.components.PanelHeader
import com.example.ui.components.PanelOptionCard
import com.example.ui.components.PanelStatusBar
import com.example.ui.theme.PanelBgDeep
import com.example.ui.theme.PanelBgMid
import com.example.ui.theme.PanelCrimson
import com.example.ui.theme.PanelCrimsonDark
import com.example.ui.theme.PanelCrimsonGlow
import com.example.ui.theme.PanelGlowCrimson
import com.example.ui.theme.PanelRoseAccent
import com.example.ui.theme.PanelSecondaryBtnBg
import com.example.ui.theme.PanelSecondaryBtnBorder
import com.example.ui.theme.PanelSecondaryBtnText
import com.example.ui.theme.PanelTextDim
import com.example.ui.theme.PanelTextNote
import com.example.ui.theme.PanelToastGreen

@Composable
fun PanelScreen(
    modifier: Modifier = Modifier,
    viewModel: PanelViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(color = PanelBgDeep)
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            PanelGlowCrimson,
                            PanelBgMid,
                            PanelBgDeep
                        ),
                        center = Offset(size.width * 0.5f, -size.height * 0.05f),
                        radius = size.maxDimension * 0.72f
                    )
                )
            }
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp)
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    PanelHeader()

                    PanelStatusBar(
                        isDemoApplied = uiState.isDemoApplied,
                        activeOptionCount = uiState.activeOptionCount
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = stringResource(R.string.section_visual_options),
                        style = MaterialTheme.typography.labelMedium,
                        color = PanelRoseAccent,
                        modifier = Modifier.padding(start = 4.dp, bottom = 10.dp)
                    )

                    PanelOptionCard(
                        title = stringResource(R.string.option_aimbot_title),
                        description = stringResource(R.string.option_aimbot_desc),
                        icon = Icons.Rounded.GpsFixed,
                        iconContentDescription = stringResource(R.string.cd_aimbot_icon),
                        checked = uiState.aimbotEnabled,
                        onCheckedChange = viewModel::setAimbotEnabled,
                        cardTestTag = "card_aimbot",
                        switchTestTag = "switch_aimbot"
                    )

                    Spacer(modifier = Modifier.height(11.dp))

                    PanelOptionCard(
                        title = stringResource(R.string.option_aim_fov_title),
                        description = stringResource(R.string.option_aim_fov_desc),
                        icon = Icons.Rounded.CenterFocusStrong,
                        iconContentDescription = stringResource(R.string.cd_aim_fov_icon),
                        checked = uiState.aimFovEnabled,
                        onCheckedChange = viewModel::setAimFovEnabled,
                        cardTestTag = "card_aim_fov",
                        switchTestTag = "switch_aim_fov"
                    ) {
                        FovControlSection(
                            fovSize = uiState.fovSize,
                            enabled = uiState.aimFovEnabled,
                            onFovChange = viewModel::updateFovSize
                        )
                    }

                    Spacer(modifier = Modifier.height(11.dp))

                    PanelOptionCard(
                        title = stringResource(R.string.option_enemy_location_title),
                        description = stringResource(R.string.option_enemy_location_desc),
                        icon = Icons.Rounded.LocationOn,
                        iconContentDescription = stringResource(R.string.cd_enemy_location_icon),
                        checked = uiState.enemyLocationEnabled,
                        onCheckedChange = viewModel::setEnemyLocationEnabled,
                        cardTestTag = "card_enemy_location",
                        switchTestTag = "switch_enemy_location"
                    )

                    Spacer(modifier = Modifier.height(11.dp))

                    PanelOptionCard(
                        title = stringResource(R.string.option_silent_aim_title),
                        description = stringResource(R.string.option_silent_aim_desc),
                        icon = Icons.Rounded.VisibilityOff,
                        iconContentDescription = stringResource(R.string.cd_silent_aim_icon),
                        checked = uiState.silentAimEnabled,
                        onCheckedChange = viewModel::setSilentAimEnabled,
                        cardTestTag = "card_silent_aim",
                        switchTestTag = "switch_silent_aim"
                    )

                    Spacer(modifier = Modifier.height(11.dp))

                    PanelOptionCard(
                        title = stringResource(R.string.option_red_number_title),
                        description = stringResource(R.string.option_red_number_desc),
                        icon = Icons.Rounded.Adjust,
                        iconContentDescription = stringResource(R.string.cd_red_number_icon),
                        checked = uiState.redNumberEnabled,
                        onCheckedChange = viewModel::setRedNumberEnabled,
                        cardTestTag = "card_red_number",
                        switchTestTag = "switch_red_number"
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val buttonShape = RoundedCornerShape(12.dp)

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("apply_demo_button")
                                .drawBehind {
                                    drawRoundRect(
                                        color = PanelCrimsonGlow,
                                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(12.dp.toPx())
                                    )
                                }
                                .clip(buttonShape)
                                .background(
                                    brush = Brush.horizontalGradient(
                                        colors = listOf(PanelCrimson, PanelCrimsonDark)
                                    )
                                )
                                .clickable(
                                    role = Role.Button,
                                    onClick = viewModel::applyDemo
                                )
                                .padding(vertical = 14.dp, horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.action_apply_demo),
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White,
                                maxLines = 1
                            )
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("reset_panel_button")
                                .clip(buttonShape)
                                .background(PanelSecondaryBtnBg)
                                .border(1.dp, PanelSecondaryBtnBorder, buttonShape)
                                .clickable(
                                    role = Role.Button,
                                    onClick = viewModel::resetPanel
                                )
                                .padding(vertical = 14.dp, horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.action_reset_panel),
                                style = MaterialTheme.typography.labelLarge,
                                color = PanelSecondaryBtnText,
                                maxLines = 1
                            )
                        }
                    }

                    AnimatedVisibility(
                        visible = uiState.feedbackMessage != null,
                        enter = fadeIn() + slideInVertically { it / 2 },
                        exit = fadeOut() + slideOutVertically { it / 2 }
                    ) {
                        val text = when (uiState.feedbackMessage) {
                            PanelFeedback.SETTINGS_UPDATED -> stringResource(R.string.toast_settings_updated)
                            PanelFeedback.PANEL_RESET -> stringResource(R.string.toast_panel_reset)
                            null -> ""
                        }
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = PanelToastGreen,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                                .testTag("feedback_toast")
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = stringResource(R.string.disclaimer_note),
                        style = MaterialTheme.typography.bodySmall,
                        color = PanelTextNote,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Text(
                        text = stringResource(R.string.footer_brand),
                        style = MaterialTheme.typography.labelSmall,
                        color = PanelTextDim,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    )
                }
            }
        }
    }
}
