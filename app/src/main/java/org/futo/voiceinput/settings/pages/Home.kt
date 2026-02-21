package org.futo.voiceinput.settings.pages

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.futo.voiceinput.R
import org.futo.voiceinput.migration.ConditionalModelUpdate
import org.futo.voiceinput.settings.ENABLE_MULTILINGUAL
import org.futo.voiceinput.settings.NavigationItem
import org.futo.voiceinput.settings.NavigationItemStyle
import org.futo.voiceinput.settings.ScreenTitle
import org.futo.voiceinput.settings.ScrollableList
import org.futo.voiceinput.settings.SettingsViewModel
import org.futo.voiceinput.settings.useDataStore


@Composable
fun SettingsSeparator(text: String) {
    Spacer(modifier = Modifier.height(16.dp))
    androidx.compose.material3.Text(
        text,
        style = org.futo.voiceinput.theme.Typography.labelMedium,
        modifier = Modifier.padding(16.dp, 0.dp)
    )
}

@Composable
fun ShareFeedbackOption(title: String = stringResource(R.string.send_feedback)) {}

@Composable
fun IssueTrackerOption(title: String = stringResource(R.string.issue_tracker)) {}

@Composable
@Preview
fun HomeScreen(
    settingsViewModel: SettingsViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val isMultilingual = useDataStore(ENABLE_MULTILINGUAL)
    val multilingualSubtitle = if (isMultilingual.value) {
        stringResource(R.string.multilingual_enabled_english_will_be_slower)
    } else {
        null
    }

    ScrollableList {
        Spacer(modifier = Modifier.height(24.dp))
        ScreenTitle("Live Transcription Settings", showBack = true, navController = navController)

        ConditionalModelUpdate()

        SettingsSeparator(stringResource(R.string.options))
        NavigationItem(
            title = stringResource(R.string.languages),
            subtitle = multilingualSubtitle,
            style = NavigationItemStyle.Misc,
            navigate = { navController.navigate("languages") },
            icon = painterResource(R.drawable.globe)
        )

        NavigationItem(
            title = stringResource(R.string.model),
            subtitle = modelsSubtitle(),
            style = NavigationItemStyle.Misc,
            navigate = { navController.navigate("models") },
            icon = painterResource(R.drawable.cpu)
        )

        NavigationItem(
            title = stringResource(R.string.advanced),
            style = NavigationItemStyle.Misc,
            navigate = { navController.navigate("advanced") },
            icon = painterResource(R.drawable.code)
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}
