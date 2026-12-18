package local.jiege.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import local.jiege.settings.DiagnosticsContract

/** UI-only distribution extension points; overridden via file overlay in release builds. */
internal object DistributionUi {
    const val BRAND_TITLE: String = "OmniCam Opus"
    const val LOG_FILE_PREFIX: String = "OmniCam-Opus"

    fun statusBannerOverride(health: Health?): String? = null

    @Composable
    fun HomeVerificationSlot(cardModifier: Modifier) {
        UiGroup(title = "Weryfikacja", modifier = cardModifier) {
            UiInfoRow(title = "Weryfikacja zakończona", summary = "Tryb deweloperski")
        }
    }

    @Composable
    fun logExportFileName(): String = LogExport.fileName()
}
