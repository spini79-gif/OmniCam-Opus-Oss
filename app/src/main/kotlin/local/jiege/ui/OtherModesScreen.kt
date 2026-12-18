package local.jiege.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import local.jiege.settings.ModuleSettings

private val XPAN_CLEAN_OPTIONS = listOf(
    ModuleSettings.XPAN_CLEAN_SMALL_MASK to "Wyłącz maskę małego wizjera",
    ModuleSettings.XPAN_CLEAN_LARGE_MASK to "Wyłącz maskę dużego wizjera",
    ModuleSettings.XPAN_CLEAN_ANIMATION to "Wyłącz animację wywoływania",
)

/** Tab 4 (其他模式): Photo / High-Pixel / POP / XPAN / Video settings isolated from Master/Ricoh Pro-Auto. */
@Composable
internal fun OtherModesScreen(
    contentPadding: PaddingValues,
    nestedScroll: NestedScrollConnection,
    overscrollEffect: OverscrollEffect,
    listState: LazyListState = rememberLazyListState(),
    store: SettingsStore,
) {
    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScroll),
        contentPadding = contentPadding,
        overscrollEffect = overscrollEffect,
    ) {
        item(key = "photo") {
            var natural by remember { mutableStateOf(store.get(ModuleSettings.NATURAL_MODE)) }
            UiGroup(title = "Zdjęcie") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.UNLOCK_25MP,
                    title = "Złagodź warunki automatycznego przełączania na 25 MP",
                    summary = "Rozluźnia limity światła, ISO, temperatury i stabilizacji (wymaga włączenia priorytetu wysokiej rozdzielczości w aparacie)",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.NATURAL_MODE,
                    title = "Naturalny wygląd trybu Zdjęcie",
                    onChange = { natural = it },
                )
                AnimatedVisibility(visible = natural) {
                    Column {
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.NATURAL_NO_AI_DETAIL,
                            title = "Wyłącz wzmacnianie detali AI",
                            summary = "Ogranicza sztuczne wygładzanie, dorysowywanie i przeostrzanie włosów",
                        )
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.NATURAL_NO_LCE,
                            title = "Wyłącz lokalne wzmacnianie kontrastu (LCE)",
                        )
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.NATURAL_NO_SUNSET,
                            title = "Wyłącz specjalną obróbkę zachodu słońca",
                            summary = "Zapobiega płaskim przepaleniom słońca i sztucznym obwódkom",
                        )
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.NATURAL_NO_TELE_CONTRAST,
                            title = "Wyłącz podbijanie kontrastu teleobiektywu",
                            summary = "Powyżej 10× wyłącza lokalny kontrast, usuwając jasne obwódki i przeostrzenie",
                        )
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.NATURAL_NO_TELE_SR,
                            title = "Wyłącz superrozdzielczość AI dla dużego zoomu",
                            summary = "Powyżej 20× wyłącza generatywne uzupełnianie detali i zostawia zwykłe powiększenie",
                        )
                        UiDivider()
                        CouiSettingPercent(
                            store = store,
                            key = ModuleSettings.NATURAL_SOFTEN,
                            title = "Dodatkowe zmiękczenie",
                            summary = "Działa wyłącznie w zwykłym trybie Zdjęcie",
                        )
                    }
                }
            }
        }
        item(key = "high_pixel") {
            UiGroup(title = "Hasselblad Hi-Res") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.HIGH_PIXEL_EFFECTS,
                    title = "Filtry i paleta barw w Hasselblad Hi-Res",
                    summary = "Włącza filtry, paletę kolorów i zmiękczenie w rogu wizjera",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.HIGH_PIXEL_200M_NO_FACE,
                    title = "Usuń wymóg wykrycia twarzy dla 200 MP",
                    summary = "Włącza pełny odczyt 200 MP także bez twarzy w kadrze (tylko 1×, dobre światło, bez HDR)",
                )
            }
        }
        item(key = "pop") {
            UiGroup(title = "POP") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.POP_SDR_STYLE,
                    title = "Styl SDR w trybie POP",
                    summary = "Jaśniejszy wygląd w stylu CCD; po wyłączeniu zapisuje Ultra HDR",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.POP_HIGH_PIXEL,
                    title = "Wysoka rozdzielczość w POP (25 MP)",
                    summary = "Zapisuje 25 MP przy dobrym świetle i braku twarzy w kadrze",
                )
            }
        }
        item(key = "xpan") {
            var xpanCleanExpanded by remember {
                mutableStateOf(XPAN_CLEAN_OPTIONS.any { store.get(it.first) })
            }
            var xpanCleanRev by remember { mutableStateOf(0) }
            val cleanedSummary = remember(xpanCleanRev) {
                XPAN_CLEAN_OPTIONS
                    .filter { store.get(it.first) }
                    .joinToString(", ") { it.second.removePrefix("Wyłącz ") }
                    .let { if (it.isEmpty()) "Domyślny wizjer" else "Wyłączono: $it" }
            }
            UiGroup(title = "XPAN") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.XPAN_DEVELOPING_LIVE,
                    title = "Animowane wywoływanie Live w XPAN",
                    summary = "Zapisuje jako dynamiczne zdjęcie Live z wywoływaniem negatywu",
                )
                UiDivider()
                UiInfoRow(
                    title = "Oczyszczenie wizjera XPAN",
                    summary = cleanedSummary,
                    value = if (xpanCleanExpanded) "Zwiń" else "Rozwiń",
                    onClick = { xpanCleanExpanded = !xpanCleanExpanded },
                )
                AnimatedVisibility(visible = xpanCleanExpanded) {
                    Column {
                        XPAN_CLEAN_OPTIONS.forEach { (key, title) ->
                            UiDivider()
                            CouiSettingSwitch(
                                store = store,
                                key = key,
                                title = title,
                                onChange = { xpanCleanRev++ },
                            )
                        }
                    }
                }
            }
        }
        item(key = "video") {
            UiGroup(title = "Wideo") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.VIDEO_FILTER_HIGH_SPEC,
                    title = "Filtry wideo 4K / 60 kl./s",
                    summary = "Nie obniża jakości do 1080p 30 kl./s po włączeniu filtru",
                )
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.VIDEO_BEAUTY_HIGH_SPEC,
                    title = "Upiększanie wideo 4K / 60 kl./s",
                    summary = "Nie obniża jakości do 1080p 30 kl./s po włączeniu upiększania",
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

