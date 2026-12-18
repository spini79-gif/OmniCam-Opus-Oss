package local.jiege.ui

import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import java.util.Locale
import kotlin.math.roundToInt
import local.jiege.settings.ModuleSettings

internal val SOFT_LIGHT_LEVELS = listOf(
    Triple(ModuleSettings.SOFT_LIGHT_WEAK_HDF, "Słaby", "HDF"),
    Triple(ModuleSettings.SOFT_LIGHT_MEDIUM_BLACK_MIST, "Średni", "1/4 Black Mist"),
    Triple(ModuleSettings.SOFT_LIGHT_STRONG_WHITE_MIST, "Mocny", "White Mist"),
)

internal fun softLightSummary(store: SettingsStore): String =
    SOFT_LIGHT_LEVELS
        .filter { store.get(it.first) }
        .joinToString(", ") { "${it.second}: ${it.third}" }
        .ifEmpty { "Wyłączone" }

/** Sub-page for physical soft-light lens filter simulation. */
@Composable
internal fun SoftLightScreen(
    contentPadding: PaddingValues,
    nestedScroll: NestedScrollConnection,
    overscrollEffect: OverscrollEffect,
    store: SettingsStore,
    listState: LazyListState = rememberLazyListState(),
) {
    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScroll),
        contentPadding = contentPadding,
        overscrollEffect = overscrollEffect,
    ) {
        item(key = "levels") {
            UiGroup(title = "Zamiana poziomów") {
                SOFT_LIGHT_LEVELS.forEachIndexed { idx, (key, level, filter) ->
                    CouiSettingSwitch(
                        store = store,
                        key = key,
                        title = "Poziom „$level” → symulacja $filter",
                    )
                    if (idx < SOFT_LIGHT_LEVELS.lastIndex) UiDivider()
                }
            }
        }
        item(key = "gallery_and_fusion") {
            UiGroup(title = "Galeria i łączenie") {
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.SOFT_LIGHT_GALLERY,
                    title = "Aktywne w edytorze galerii",
                    summary = "Przy ponownej edycji zdjęć Master stosuje powyższe poziomy według ogniskowej",
                )
                UiDivider()
                CouiSettingSwitch(
                    store = store,
                    key = ModuleSettings.SOFT_LIGHT_NO_LOCAL_CONTRAST,
                    title = "Wyłącz wzmacnianie kontrastu",
                    summary = "Efekt bliższy fizycznemu filtrowi optycznemu, lekko łagodniejsza przejrzystość",
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

internal fun opticalVignetteSummary(store: SettingsStore): String {
    return when (store.getInt(ModuleSettings.MASTER_FILM_VIGNETTE)) {
        ModuleSettings.VIGNETTE_ON -> {
            val isCustomLook = store.getInt(ModuleSettings.MASTER_LOOK) != 0
            val comp = store.getInt(ModuleSettings.MASTER_VIGNETTE_LUMA_COMP)
            if (isCustomLook && comp > 0) {
                String.format(Locale.US, "Wł. · kompensacja jasności %.2f", comp / 100f)
            } else {
                "Wł."
            }
        }
        ModuleSettings.VIGNETTE_FOLLOW_ENGINE -> "Według silnika"
        else -> "Wył."
    }
}

@Composable
internal fun OpticalVignetteCompSlider(
    store: SettingsStore,
    compKey: String,
    enabled: Boolean = true,
) {
    var rawComp by remember(compKey) {
        mutableFloatStateOf(store.getInt(compKey).coerceIn(0, 100) / 100f)
    }
    val compInt = (rawComp * 100f).roundToInt().coerceIn(0, 100)
    CouiSliderRow(
        title = "Globalna kompensacja jasności",
        summary = "Równomiernie kompensuje w przestrzeni liniowej spadek jasności od winiety dla bieżącej ogniskowej i kadru bez zmiany proporcji środek–rogi ani wskazania EV",
        valueLabel = String.format(Locale.US, "%.2f", compInt / 100f),
        value = rawComp,
        valueRange = 0f..1f,
        enabled = enabled,
        resetLabel = if (compInt != 0) "0.00" else null,
        onReset = {
            rawComp = 0f
            store.setInt(compKey, 0)
        },
        onValueChange = { next ->
            rawComp = next.coerceIn(0f, 1f)
        },
        onValueChangeFinished = {
            store.setInt(compKey, (rawComp * 100f).roundToInt().coerceIn(0, 100))
        },
    )
}

/** Sub-page for the optical vignette: on / off / per engine, physical or flavour style, luminance compensation. */
@Composable
internal fun OpticalVignetteScreen(
    contentPadding: PaddingValues,
    nestedScroll: NestedScrollConnection,
    overscrollEffect: OverscrollEffect,
    store: SettingsStore,
    listState: LazyListState = rememberLazyListState(),
) {
    var mode by remember {
        mutableIntStateOf(store.getInt(ModuleSettings.MASTER_FILM_VIGNETTE).coerceIn(0, 2))
    }
    val showComp = mode == ModuleSettings.VIGNETTE_ON && store.getInt(ModuleSettings.MASTER_LOOK) != 0

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScroll),
        contentPadding = contentPadding,
        overscrollEffect = overscrollEffect,
    ) {
        item(key = "optical_vignette") {
            val summary = when (mode) {
                ModuleSettings.VIGNETTE_ON -> "Dodaje winietę optyczną do wszystkich stylów Master i wyłącza winietę natywną"
                ModuleSettings.VIGNETTE_FOLLOW_ENGINE -> "Włącznik i kompensacja jasności winiety ustawiane są osobno w każdym silniku barw"
                else -> "Wyłącza fizyczną symulację winiety i zachowuje natywną winietę trybu Master"
            }
            UiGroup(title = "Winieta optyczna") {
                CouiMenuRow(
                    title = "Symulacja winiety optycznej",
                    summary = summary,
                    items = listOf("Wył.", "Wł.", "Według silnika"),
                    selectedIndex = mode,
                    onSelect = { next ->
                        mode = next
                        store.setInt(ModuleSettings.MASTER_FILM_VIGNETTE, next)
                    },
                )
                if (showComp) {
                    UiDivider()
                    OpticalVignetteCompSlider(
                        store = store,
                        compKey = ModuleSettings.MASTER_VIGNETTE_LUMA_COMP,
                        enabled = true,
                    )
                }
            }
            if (mode != ModuleSettings.VIGNETTE_OFF) {
                UiGroup(title = "Styl winiety") { VignetteStyleRows(store) }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

/** The optical vignette's style (global): physical, or a flavour of fixed strength and shape. Shown wherever the vignette is switched on. */
@Composable
internal fun VignetteStyleRows(store: SettingsStore, onInteract: () -> Unit = {}) {
    var style by remember { mutableIntStateOf(store.getInt(ModuleSettings.MASTER_VIGNETTE_STYLE).coerceIn(0, 1)) }
    var strength by remember { mutableIntStateOf(store.getInt(ModuleSettings.MASTER_VIGNETTE_STRENGTH).coerceIn(0, 2)) }
    var shape by remember { mutableIntStateOf(store.getInt(ModuleSettings.MASTER_VIGNETTE_SHAPE).coerceIn(0, 2)) }
    CouiMenuRow(
        title = "Styl winiety",
        summary = if (style == ModuleSettings.VIGNETTE_STYLE_FLAVOUR) {
            "Stały kształt i siła niezależnie od obiektywu, jak stylizowana winieta po korekcji"
        } else {
            "Obliczana według ogniskowej bieżącego obiektywu i zmieniająca się przy jego przełączaniu"
        },
        items = listOf("Fizyczna", "Stylizowana"),
        selectedIndex = style,
        onSelect = { next ->
            onInteract()
            style = next
            store.setInt(ModuleSettings.MASTER_VIGNETTE_STYLE, next)
        },
    )
    if (style == ModuleSettings.VIGNETTE_STYLE_FLAVOUR) {
        UiDivider()
        CouiMenuRow(
            title = "Siła",
            summary = "Stopień przyciemnienia narożników",
            items = listOf("Lekka", "Średnia", "Mocna"),
            selectedIndex = strength,
            onSelect = { next ->
                onInteract()
                strength = next
                store.setInt(ModuleSettings.MASTER_VIGNETTE_STRENGTH, next)
            },
        )
        UiDivider()
        CouiMenuRow(
            title = "Kształt",
            summary = "Szeroki kąt ściemnia już od środka kadru, średnie tele przyciemnia głównie rogi",
            items = listOf("Szeroki kąt", "Standard", "Średnie tele"),
            selectedIndex = shape,
            onSelect = { next ->
                onInteract()
                shape = next
                store.setInt(ModuleSettings.MASTER_VIGNETTE_SHAPE, next)
            },
        )
    }
}
