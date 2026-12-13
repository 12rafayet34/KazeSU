package com.acme.nimbus.ui.screen.susfs.content.miuix

import androidx.compose.runtime.Composable
import com.acme.nimbus.ui.screen.susfs.content.EnabledFeaturesContent
import com.acme.nimbus.ui.screen.susfs.util.EnabledFeature

@Composable
fun EnabledFeaturesContentMiuix(
    enabledFeatures: List<EnabledFeature>,
    onRefresh: () -> Unit,
) = EnabledFeaturesContent(enabledFeatures, onRefresh)
