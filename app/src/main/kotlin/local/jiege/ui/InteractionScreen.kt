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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import local.jiege.settings.LaunchModes
import local.jiege.settings.ModelPresets
import local.jiege.settings.ModuleSettings

/** Tab 5 (交互): Viewfinder controls, per-mode memory, quick-launch key, shutter sound, watermark & spoof. */
@Composable
internal fun InteractionScreen(
    contentPadding: PaddingValues,
    nestedScroll: NestedScrollConnection,
    overscrollEffect: OverscrollEffect,
    listState: LazyListState = rememberLazyListState(),
    store: SettingsStore,
    onOpenKeyModes: () -> Unit,
    onOpenWatermarkModes: () -> Unit,
    onOpenPresets: () -> Unit,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    var resumeTick by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScroll),
        contentPadding = contentPadding,
        overscrollEffect = overscrollEffect,
    ) {
        item(key = "viewfinder_controls") {
            var trigger by remember { mutableIntStateOf(store.getInt(ModuleSettings.FILTER_PANEL_TRIGGER)) }
            UiGroup(title = "Wizjer i sterowanie") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.VIEWFINDER_HDR,
                    title = "Optymalizacja jasności wizjera",
                    summary = "Podnosi jasność świateł HDR na podglądzie w wizjerze",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.PRO_PEAKING_AF,
                    title = "Focus peaking również w AF",
                    summary = "Po włączeniu peakingu w Master Pro obrys działa także w trybie AF",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.QUICK_EV_RULER,
                    title = "Szybki suwak EV",
                    summary = "Skala ekspozycji na pełnym ekranie w trybach Master i Ricoh (2× dotknięcie zeruje, przytrzymanie zmienia stronę)",
                )
                UiDivider()
                CouiMenuRow(
                    title = "Gest szybkiego panelu filtrów",
                    items = listOf("Brak", "Przesunięcie w górę", "Przytrzymanie"),
                    selectedIndex = trigger,
                    onSelect = { next ->
                        trigger = next
                        store.setInt(ModuleSettings.FILTER_PANEL_TRIGGER, next)
                    },
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.AI_COMPOSITION_CLOUD,
                    title = "Inteligentna kompozycja AI",
                    summary = "Włącza systemowe podpowiedzi kadrowania z chmury i prowadzenie żyroskopem",
                )
            }
        }
        item(key = "memory_and_keylaunch") {
            var keyLaunchOn by remember { mutableStateOf(store.get(ModuleSettings.KEY_LAUNCH_MODE_ON)) }
            UiGroup(title = "Pamięć trybów i przycisk szybkiego startu") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.FLASH_PER_MODE,
                    title = "Osobna lampa błyskowa dla każdego trybu",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.LIVE_PHOTO_PER_MODE,
                    title = "Osobne Live Photo dla każdego trybu",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.KEY_LAUNCH_MODE_ON,
                    title = "Wybrany tryb dla przycisku szybkiego startu",
                    summary = "Uruchamia wskazany tryb zamiast ostatnio używanego",
                    onChange = { keyLaunchOn = it },
                )
                AnimatedVisibility(visible = keyLaunchOn) {
                    Column {
                        UiDivider()
                        val launchLabel = remember(resumeTick) {
                            LaunchModes.label(store.getString(ModuleSettings.KEY_LAUNCH_MODE))
                        }
                        CouiNavRow(
                            title = "Tryb startowy",
                            summary = launchLabel,
                            onClick = onOpenKeyModes,
                        )
                    }
                }
            }
        }
        item(key = "shutter_sound") {
            var sound by remember { mutableIntStateOf(store.getInt(ModuleSettings.SHUTTER_SOUND)) }
            var always by remember { mutableStateOf(store.get(ModuleSettings.SHUTTER_ALWAYS)) }
            var customVolume by remember { mutableStateOf(store.get(ModuleSettings.SHUTTER_VOLUME_CUSTOM)) }
            UiGroup(title = "Dźwięk migawki") {
                CouiMenuRow(
                    title = "Efekt migawki",
                    items = listOf("Nowoczesny", "Retro", "XPAN", "GR"),
                    selectedIndex = sound,
                    onSelect = { next ->
                        sound = next
                        store.setInt(ModuleSettings.SHUTTER_SOUND, next)
                    },
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.SHUTTER_ALWAYS,
                    title = "Odtwarzaj migawkę w trybie cichym i wibracji",
                    summary = "Wymaga zaznaczenia „Framework systemu” w LSPosed",
                    onChange = { always = it },
                )
                AnimatedVisibility(visible = always) {
                    Column {
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.SHUTTER_IN_SILENT,
                            title = "Odtwarzaj w trybie cichym",
                        )
                        UiDivider()
                        CouiSettingSwitch(
                            store = store,
                            key = ModuleSettings.SHUTTER_IN_VIBRATE,
                            title = "Odtwarzaj w trybie wibracji",
                        )
                    }
                }
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.SHUTTER_KEEP_MEDIA,
                    title = "Nie przerywaj odtwarzania multimediów",
                    summary = "Na słuchawkach dźwięk migawki idzie tylko na słuchawki i nie zatrzymuje muzyki",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.SHUTTER_VOLUME_CUSTOM,
                    title = "Niezależna głośność migawki",
                    onChange = { customVolume = it },
                )
                AnimatedVisibility(visible = customVolume) {
                    Column {
                        UiDivider()
                        CouiSettingPercent(
                            store = store,
                            key = ModuleSettings.SHUTTER_VOLUME,
                            title = "Głośność migawki",
                        )
                    }
                }
            }
        }
        item(key = "watermark_and_spoof") {
            val count = remember(resumeTick) {
                LaunchModes.watermarkModes(store.getString(ModuleSettings.WATERMARK_MODES)).size
            }
            var spoofWatermark by remember { mutableStateOf(store.get(ModuleSettings.MODEL_SPOOF_WATERMARK)) }
            val presetName = remember(resumeTick) {
                ModelPresets.nameFor(
                    store.getString(ModuleSettings.MODEL_PRESET_ID),
                    store.getString(ModuleSettings.MODEL_CUSTOM_PRESETS),
                )
            }
            UiGroup(title = "Znak wodny i podmiana modelu") {
                CouiNavRow(
                    title = "Osobny zapis znaku wodnego",
                    summary = if (count == 0) "Wspólny dla wszystkich trybów" else "Niezależny dla trybów: $count",
                    onClick = onOpenWatermarkModes,
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.XPAN_WATERMARK_ISOLATION,
                    title = "Izolacja znaku wodnego XPAN",
                    summary = "Używa dedykowanego znaku wodnego wyłącznie w trybie XPAN",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.LEICA_WATERMARK_HASSELBLAD_BADGE,
                    title = "Logo Hasselblad na znaku wodnym Leica",
                    summary = "Zastępuje czerwone logo i napis LEICA emblematem H oraz napisem HASSELBLAD",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.MODEL_SPOOF_WATERMARK,
                    title = "Podmiana modelu na znaku wodnym",
                    summary = "Zastępuje nazwę urządzenia wybranym poniżej profilem",
                    onChange = { spoofWatermark = it },
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.MODEL_SPOOF_EXIF,
                    title = "Podmiana danych EXIF",
                    summary = "Zapisuje wybrany model również w metadanych EXIF zdjęcia",
                    enabled = spoofWatermark,
                )
                UiDivider()
                CouiNavRow(
                    title = "Profil urządzenia",
                    summary = presetName,
                    onClick = onOpenPresets,
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
