package local.jiege.ui

import android.content.Context
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.itos.coui.chip.CouiChipTabItem
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.CouiDialogActionStyle
import com.itos.coui.dialog.CouiDialogDefaults
import com.itos.coui.dialog.Dialog
import com.itos.coui.dialog.InputDialog
import com.itos.coui.dialog.LoadingDialog
import com.itos.coui.icons.CouiIcons
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.menu.CouiMenuDefaults
import com.itos.coui.menu.CouiMenuItem
import com.itos.coui.menu.Menu
import com.itos.coui.menu.couiMenuAnchor
import com.itos.coui.menu.rememberCouiMenuAnchor
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.theme.CouiColor
import com.itos.coui.theme.CouiTheme
import com.itos.coui.topappbar.TopAppBarButtonGroup
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import local.jiege.settings.MasterFilterStore
import local.jiege.settings.ModuleSettings

private enum class FilterChip(val label: String) {
    ALL("Wszystkie"),
    PRESET("Moje presety"),
    IMPORTED("Importowane"),
    HIDDEN("Ukryte"),
}

private enum class MoreAction { BACKUP, RESTORE, RESET }

/** Top-bar actions for Tab 3 (滤镜): Import LUT (+) and More (⋯ -> Backup / Restore / Reset Order). */
internal class FilterScreenActions {
    var importTrigger by mutableIntStateOf(0)
    var backupTrigger by mutableIntStateOf(0)
    var restoreTrigger by mutableIntStateOf(0)
    var resetTrigger by mutableIntStateOf(0)
}

@Composable
internal fun FilterTopBarActions(actions: FilterScreenActions) {
    val moreAnchor = rememberCouiMenuAnchor()
    var menuExpanded by remember { mutableStateOf(false) }
    val dark = CouiTheme.isDark

    val buttons: @Composable RowScope.() -> Unit = {
        CouiTopIconAction(
            onClick = { actions.importTrigger++ },
            contentDescription = "Importuj LUT",
        ) {
            UiIcon(imageVector = CouiIcons.Filled.Add, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(8.dp))
        Box(modifier = Modifier.couiMenuAnchor(moreAnchor)) {
            CouiTopIconAction(
                onClick = { moreAnchor.open { menuExpanded = true } },
                contentDescription = "Więcej opcji",
            ) {
                UiIcon(
                    imageVector = CouiIcons.Outlined.More,
                    modifier = Modifier.size(20.dp),
                )
            }
            Menu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                anchor = moreAnchor,
                style = CouiMenuDefaults.style(dark),
                items = listOf(
                    CouiMenuItem(MoreAction.BACKUP, "Kopia zapasowa konfiguracji"),
                    CouiMenuItem(MoreAction.RESTORE, "Przywróć z kopii"),
                    CouiMenuItem(MoreAction.RESET, "Przywróć domyślną kolejność", dividerBefore = true),
                ),
                onItemClick = { item ->
                    menuExpanded = false
                    when (item.value) {
                        MoreAction.BACKUP -> actions.backupTrigger++
                        MoreAction.RESTORE -> actions.restoreTrigger++
                        MoreAction.RESET -> actions.resetTrigger++
                    }
                },
            )
        }
    }

    if (Build.VERSION.SDK_INT >= 34) {
        TopAppBarButtonGroup { buttons() }
    } else {
        Row(verticalAlignment = Alignment.CenterVertically) { buttons() }
    }
}

/** Tab 3 (滤镜): Segment 0 (Filter List + Drag Reorder + Chip Tabs), Segment 1 (Optics & Presets). */
@Composable
internal fun MasterFilterScreen(
    contentPadding: PaddingValues,
    nestedScroll: NestedScrollConnection,
    overscrollEffect: OverscrollEffect,
    listState: LazyListState = rememberLazyListState(),
    segment: Int = 0,
    onSegmentChange: (Int) -> Unit = {},
    chipOrdinal: Int = 0,
    onChipOrdinalChange: (Int) -> Unit = {},
    settings: SettingsStore,
    actions: FilterScreenActions,
    onOpenSoftLight: () -> Unit,
    onOpenOpticalVignette: () -> Unit,
) {
    val context = LocalContext.current
    val store = remember(context) { MasterFilters.store(context) }
    val scope = rememberCoroutineScope()
    val rows = remember(store) {
        mutableStateListOf<MasterFilterStore.Row>().apply { addAll(store.rows()) }
    }
    var hasCamera by remember(store) { mutableStateOf(store.hasCameraList()) }
    var safBusyMessage by remember { mutableStateOf<String?>(null) }
    var lastSafMessage by remember { mutableStateOf("Przetwarzanie…") }
    safBusyMessage?.let { lastSafMessage = it }

    var pendingRename by remember { mutableStateOf<MasterFilterStore.Row?>(null) }
    var renameVisible by remember { mutableStateOf(false) }
    var renameSession by remember { mutableIntStateOf(0) }
    var renameValue by remember { mutableStateOf(TextFieldValue("")) }
    var pendingDelete by remember { mutableStateOf<MasterFilterStore.Row?>(null) }
    var deleteVisible by remember { mutableStateOf(false) }
    var confirmReset by remember { mutableStateOf(false) }
    var resetEverOpened by remember { mutableStateOf(false) }
    if (confirmReset) resetEverOpened = true

    var resumeTick by remember { mutableIntStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    fun openRename(row: MasterFilterStore.Row) {
        pendingRename = row
        renameValue = TextFieldValue(row.title, TextRange(row.title.length))
        renameSession++
        renameVisible = true
    }

    val chip = FilterChip.entries.getOrElse(chipOrdinal) { FilterChip.ALL }
    val busy = safBusyMessage != null

    suspend fun reloadLocal() {
        val fresh = withContext(Dispatchers.IO) {
            store.rows() to store.hasCameraList()
        }
        rows.clear()
        rows.addAll(fresh.first)
        hasCamera = fresh.second
    }

    fun mutateLocal(work: () -> Unit) {
        scope.launch {
            runCatching {
                withContext(Dispatchers.IO) {
                    work()
                    AppRestart.stopCamera()
                }
            }.onFailure { error ->
                Toast.makeText(
                    context,
                    "Błąd operacji: ${error.message ?: error.javaClass.simpleName}",
                    Toast.LENGTH_SHORT,
                ).show()
            }
            reloadLocal()
        }
    }

    fun runSaf(message: String, restartCamera: Boolean, work: () -> String) {
        if (safBusyMessage != null) return
        safBusyMessage = message
        scope.launch {
            val result = runCatching {
                withContext(Dispatchers.IO) {
                    val outcome = work()
                    if (restartCamera) AppRestart.stopCamera()
                    outcome
                }
            }
            safBusyMessage = null
            val text = result.getOrElse { error ->
                "Błąd operacji: ${error.message ?: error.javaClass.simpleName}"
            }
            Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
            if (restartCamera) reloadLocal()
        }
    }

    LaunchedEffect(Unit) {
        val fresh = withContext(Dispatchers.IO) {
            runCatching { CameraReport.fetch(context) }
            store.rows() to store.hasCameraList()
        }
        rows.clear()
        rows.addAll(fresh.first)
        hasCamera = fresh.second
    }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
        if (uris.isEmpty()) return@rememberLauncherForActivityResult
        runSaf("Importowanie LUT…", restartCamera = true) {
            val header = MasterFilters.header(context)
            val failed = mutableListOf<String>()
            var done = 0
            for (uri in uris) {
                val name = displayName(context, uri)
                try {
                    context.contentResolver.openInputStream(uri)!!.use { store.importCube(name, it, header) }
                    done++
                } catch (error: Throwable) {
                    failed += "$name (${error.message ?: error.javaClass.simpleName})"
                }
            }
            buildString {
                append("Zaimportowano LUT: $done")
                if (failed.isNotEmpty()) append("; błędy (${failed.size}): ${failed.joinToString(", ")}")
            }
        }
    }
    val backupLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        runSaf("Tworzenie kopii zapasowej…", restartCamera = false) {
            context.contentResolver.openOutputStream(uri)!!.use { store.backup(it) }
            "Zapisano kopię konfiguracji wraz z zaimportowanymi LUT"
        }
    }
    val restoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        runSaf("Przywracanie z kopii…", restartCamera = true) {
            context.contentResolver.openInputStream(uri)!!.use { store.restore(it) }
            "Przywrócono z kopii zapasowej"
        }
    }

    LaunchedEffect(actions.importTrigger) {
        if (actions.importTrigger > 0) {
            actions.importTrigger = 0
            if (!busy) importLauncher.launch(arrayOf("*/*"))
        }
    }
    LaunchedEffect(actions.backupTrigger) {
        if (actions.backupTrigger > 0) {
            actions.backupTrigger = 0
            if (!busy) backupLauncher.launch("filtry-master-kopia.zip")
        }
    }
    LaunchedEffect(actions.restoreTrigger) {
        if (actions.restoreTrigger > 0) {
            actions.restoreTrigger = 0
            if (!busy) restoreLauncher.launch(arrayOf("application/zip", "application/octet-stream", "*/*"))
        }
    }
    LaunchedEffect(actions.resetTrigger) {
        if (actions.resetTrigger > 0) {
            actions.resetTrigger = 0
            if (!busy) confirmReset = true
        }
    }

    var draggingId by remember { mutableStateOf<String?>(null) }
    var dragStart by remember { mutableIntStateOf(-1) }
    var dragOffset by remember { mutableFloatStateOf(0f) }

    val shown = rows.filter { it.visible }
    val hidden = rows.filter { !it.visible }
    val filteredRows = when (chip) {
        FilterChip.ALL -> emptyList()
        FilterChip.PRESET -> rows.filter { it.preset }
        FilterChip.IMPORTED -> rows.filter { it.imported }
        FilterChip.HIDDEN -> hidden
    }

    LazyColumn(
        state = listState,
        userScrollEnabled = draggingId == null,
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScroll),
        contentPadding = contentPadding,
        overscrollEffect = overscrollEffect,
    ) {
        item(key = "segment_header") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiPageDefaults.horizontalMargin)
                    .padding(top = 12.dp, bottom = 4.dp),
            ) {
                CouiSegmentedBar(
                    labels = listOf("Lista filtrów", "Efekty i presety"),
                    selectedIndex = segment,
                    onSelected = {
                        draggingId = null
                        dragOffset = 0f
                        onSegmentChange(it)
                    },
                )
            }
        }

        if (segment == 0) {
            if (!hasCamera) {
                item(key = "no_camera_hint") {
                    UiGroup {
                        UiInfoRow(
                            title = "Nie odczytano jeszcze listy filtrów aparatu",
                            summary = "Uruchom raz aplikację aparatu, aby zsynchronizować listę",
                        )
                    }
                }
            }
            item(key = "filter_chips") {
                Spacer(Modifier.height(10.dp))
                CouiChipFilterBar(
                    items = FilterChip.entries.map { CouiChipTabItem(key = it, label = it.label) },
                    selectedKey = chip,
                    onSelectedKeyChange = {
                        draggingId = null
                        dragOffset = 0f
                        onChipOrdinalChange((it as FilterChip).ordinal)
                    },
                )
            }

            if (chip == FilterChip.ALL) {
                item(key = "shown_title") {
                    UiText(
                        text = "Widoczne (${shown.size}) · przytrzymaj uchwyt po prawej, aby przesunąć",
                        kind = CouiTextKind.GroupTitle,
                        color = CouiTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp),
                    )
                }
                itemsIndexed(shown, key = { _, r -> r.id }) { idx, row ->
                    FilterRow(
                        row = row,
                        shape = groupShape(shown, row),
                        showDivider = idx < shown.lastIndex,
                        dragging = draggingId == row.id,
                        dragOffset = dragOffset,
                        busy = busy,
                        draggable = true,
                        dragModifier = dragModifier(
                            row = row,
                            busy = busy,
                            onStart = {
                                draggingId = row.id
                                dragStart = rows.indexOfFirst { it.id == row.id }
                                dragOffset = 0f
                            },
                            onDrag = { deltaY ->
                                dragOffset += deltaY
                                dragOffset -= swapUnderDrag(listState, rows, row, dragOffset)
                            },
                            onEnd = {
                                val from = dragStart
                                val to = rows.indexOfFirst { it.id == row.id }
                                draggingId = null
                                dragOffset = 0f
                                if (from >= 0 && to >= 0 && from != to) {
                                    mutateLocal { store.move(from, to) }
                                }
                            },
                            onCancel = {
                                draggingId = null
                                dragOffset = 0f
                                scope.launch { reloadLocal() }
                            },
                        ),
                        onToggle = { checked -> mutateLocal { store.setVisible(row.id, checked) } },
                        onRename = { openRename(row) },
                        onDelete = {
                            pendingDelete = row
                            deleteVisible = true
                        },
                    )
                }
                if (hidden.isNotEmpty()) {
                    item(key = "hidden_title") {
                        Spacer(Modifier.height(8.dp))
                        UiText(
                            text = "Ukryte (${hidden.size})",
                            kind = CouiTextKind.GroupTitle,
                            color = CouiTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp),
                        )
                    }
                    itemsIndexed(hidden, key = { _, r -> r.id }) { idx, row ->
                        FilterRow(
                            row = row,
                            shape = groupShape(hidden, row),
                            showDivider = idx < hidden.lastIndex,
                            dragging = false,
                            dragOffset = 0f,
                            busy = busy,
                            draggable = false,
                            dragModifier = Modifier,
                            onToggle = { checked -> mutateLocal { store.setVisible(row.id, checked) } },
                            onRename = { openRename(row) },
                            onDelete = {
                                pendingDelete = row
                                deleteVisible = true
                            },
                        )
                    }
                    item(key = "hidden_footer") {
                        UiText(
                            text = "Nie wpływa na presety zapisane na bazie tego filtru — presety można ukrywać osobno.",
                            kind = CouiTextKind.GroupFooter,
                            color = CouiTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 32.dp, vertical = 8.dp),
                        )
                    }
                }
            } else {
                if (filteredRows.isEmpty()) {
                    item(key = "empty_filter") {
                        UiGroup {
                            UiInfoRow(
                                title = "Brak pozycji: ${chip.label}",
                                summary = when (chip) {
                                    FilterChip.IMPORTED -> "Dotknij + w prawym górnym rogu, aby zaimportować plik Rec.709 .cube"
                                    FilterChip.PRESET -> "Presety zapisane w aparacie zsynchronizują się automatycznie"
                                    else -> "Brak ukrytych filtrów"
                                },
                            )
                        }
                    }
                } else {
                    item(key = "filtered_header") {
                        Spacer(Modifier.height(6.dp))
                    }
                    itemsIndexed(filteredRows, key = { _, r -> r.id }) { idx, row ->
                        FilterRow(
                            row = row,
                            shape = groupShape(filteredRows, row),
                            showDivider = idx < filteredRows.lastIndex,
                            dragging = false,
                            dragOffset = 0f,
                            busy = busy,
                            draggable = false,
                            dragModifier = Modifier,
                            onToggle = { checked -> mutateLocal { store.setVisible(row.id, checked) } },
                            onRename = { openRename(row) },
                            onDelete = {
                                pendingDelete = row
                                deleteVisible = true
                            },
                        )
                    }
                }
            }
            item(key = "bottom_space_0") {
                Spacer(Modifier.height(16.dp))
            }
        } else {
            item(key = "optics_and_presets") {
                var portraOn by remember { mutableStateOf(settings.get(ModuleSettings.MASTER_EFFECT_PORTRA)) }
                var portraPhysicalOn by remember { mutableStateOf(settings.get(ModuleSettings.MASTER_PORTRA_PHYSICAL)) }
                val softLightText = remember(settings, resumeTick) { softLightSummary(settings) }
                val opticalVignetteText = remember(settings, resumeTick) { opticalVignetteSummary(settings) }
                UiGroup(title = "Efekty optyczne i filmowe") {
                    CouiNavRow(
                        title = "Symulacja optycznego zmiękczenia",
                        summary = softLightText,
                        onClick = onOpenSoftLight,
                    )
                    UiDivider()
                    CouiNavRow(
                        title = "Symulacja winiety optycznej",
                        summary = opticalVignetteText,
                        onClick = onOpenOpticalVignette,
                    )
                    UiDivider()
                    CouiSettingSwitch(
                        store = settings,
                        key = ModuleSettings.MASTER_EFFECT_NEON,
                        title = "Neon",
                        summary = "Nakłada halację i ziarno 800T",
                    )
                    UiDivider()
                    CouiSettingSwitch(
                        store = settings,
                        key = ModuleSettings.MASTER_EFFECT_PORTRA,
                        title = "Miękkie światło (Portra)",
                        summary = "Dodaje rozświetlenie świateł Portra z zachowaniem ziarna Master",
                        onChange = { portraOn = it },
                    )
                    AnimatedVisibility(visible = portraOn || portraPhysicalOn) {
                        Column {
                            UiDivider()
                            CouiSettingSwitch(
                                store = settings,
                                key = ModuleSettings.MASTER_PORTRA_PHYSICAL,
                                title = "Fizyczna symulacja Portra",
                                summary = "Symuluje rozproszenie i halację według pomiarów Portra 400 (tylko na gotowym zdjęciu)",
                                onChange = { portraPhysicalOn = it },
                            )
                        }
                    }
                }
                UiGroup(title = "Presety i pozostałe tryby") {
                    CouiSettingSwitch(
                        store = settings,
                        key = ModuleSettings.MASTER_PRO_EXPAND,
                        title = "Rozwijaj panel Pro dla presetów Pro",
                        summary = "Automatycznie przełącza na tryb Pro po wyborze presetu z parametrami",
                    )
                    UiDivider()
                    CouiSettingSwitch(
                        store = settings,
                        key = ModuleSettings.MASTER_PRO_LABEL,
                        title = "Oznaczenie na karcie nazwy filtru",
                        summary = "Wyświetla dopisek Pro Preset przy filtrach i presetach z zapisanymi parametrami",
                    )
                    UiDivider()
                    CouiSettingSwitch(
                        store = settings,
                        key = ModuleSettings.NORMAL_FOLLOWS_MASTER,
                        title = "Synchronizuj listę filtrów Master w trybie Zdjęcie",
                        summary = "Tryby Zdjęcie, Portret i Hasselblad Hi-Res współdzielą kolejność, widoczność i dodatkowe filtry",
                    )
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }

    val dark = CouiTheme.isDark
    val scheme = CouiTheme.colorScheme
    val (material, backdrop) = rememberOmniDialogMaterial(dark)

    if (resetEverOpened) {
        Dialog(
            onDismissRequest = { confirmReset = false },
            title = "Przywróć domyślną kolejność",
            message = "Presety trafią na początek listy; widoczność pozostanie bez zmian.",
            dark = dark,
            material = material,
            backdrop = backdrop,
            visible = confirmReset,
            confirmAction = CouiDialogAction(
                text = "Przywróć",
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(scheme.accent),
                onClick = {
                    confirmReset = false
                    mutateLocal { store.resetOrder() }
                },
            ),
            dismissAction = CouiDialogAction(
                text = "Anuluj",
                onClick = { confirmReset = false },
            ),
        )
    }

    pendingRename?.let { row ->
        key(renameSession) {
            val maxLen = 32
            val sanitized = renameValue.text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ').trim()
            val tooLong = renameValue.text.length > maxLen
            val canSave = sanitized.isNotEmpty() && !tooLong
            InputDialog(
                value = renameValue,
                onValueChange = { renameValue = it },
                onDismissRequest = { renameVisible = false },
                title = "Zmień nazwę filtru",
                placeholder = "Wpisz nazwę filtru",
                clearContentDescription = "Wyczyść",
                counter = "${renameValue.text.length}/$maxLen",
                counterIsError = tooLong,
                dark = dark,
                accent = scheme.accent,
                material = material,
                backdrop = backdrop,
                visible = renameVisible,
                confirmAction = CouiDialogAction(
                    text = "Zapisz",
                    enabled = canSave,
                    style = CouiDialogActionStyle.Primary,
                    colors = CouiDialogDefaults.primaryActionColors(scheme.accent),
                    onClick = {
                        renameVisible = false
                        if (sanitized != row.title) {
                            mutateLocal { store.renameImported(row.id, sanitized) }
                        }
                    },
                ),
                dismissAction = CouiDialogAction(
                    text = "Anuluj",
                    onClick = { renameVisible = false },
                ),
            )
        }
    }

    pendingDelete?.let { row ->
        Dialog(
            onDismissRequest = { deleteVisible = false },
            title = "Usuń zaimportowany filtr",
            message = "Usunąć „${row.title}”? Powiązane presety aparatu również zostaną usunięte.",
            dark = dark,
            material = material,
            backdrop = backdrop,
            visible = deleteVisible,
            dismissAction = CouiDialogAction(
                text = "Anuluj",
                onClick = { deleteVisible = false },
            ),
            confirmAction = CouiDialogAction(
                text = "Usuń",
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(CouiDialogDefaults.colors(dark).destructive),
                onClick = {
                    deleteVisible = false
                    mutateLocal { store.deleteImported(row.id) }
                },
            ),
        )
    }

    LoadingDialog(
        visible = safBusyMessage != null,
        message = lastSafMessage,
        dark = dark,
        material = material,
        backdrop = backdrop,
    )
}

@Composable
private fun FilterRow(
    row: MasterFilterStore.Row,
    shape: RoundedCornerShape,
    showDivider: Boolean,
    dragging: Boolean,
    dragOffset: Float,
    busy: Boolean,
    draggable: Boolean,
    dragModifier: Modifier,
    onToggle: (Boolean) -> Unit,
    onRename: () -> Unit = {},
    onDelete: () -> Unit,
) {
    val scheme = CouiTheme.colorScheme
    val dark = CouiTheme.isDark
    val bgColor = if (dragging) {
        if (dark) Color(0x33FFFFFF) else Color(0xFFF5F6F8)
    } else {
        scheme.card
    }
    Column(
        modifier = Modifier
            .zIndex(if (dragging) 1f else 0f)
            .graphicsLayer { translationY = if (dragging) dragOffset else 0f }
            .padding(horizontal = CouiPageDefaults.horizontalMargin)
            .fillMaxWidth()
            .clip(shape)
            .background(bgColor),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 58.dp)
                .padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                UiText(
                    text = row.title,
                    kind = CouiTextKind.ItemTitle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                UiText(
                    text = row.category,
                    kind = CouiTextKind.ItemSummary,
                    color = scheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (row.imported) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .clickable(enabled = !busy, role = Role.Button, onClick = onRename),
                    contentAlignment = Alignment.Center,
                ) {
                    UiIcon(
                        imageVector = EditIcon,
                        tint = scheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                        contentDescription = "Zmień nazwę",
                    )
                }
                Spacer(Modifier.width(2.dp))
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .clickable(enabled = !busy, role = Role.Button, onClick = onDelete),
                    contentAlignment = Alignment.Center,
                ) {
                    UiIcon(
                        imageVector = DeleteIcon,
                        tint = if (dark) CouiColor.Night.RED else CouiColor.Day.RED,
                        modifier = Modifier.size(18.dp),
                        contentDescription = "Usuń",
                    )
                }
                Spacer(Modifier.width(4.dp))
            }
            if (row.fixed) {
                UiText(
                    text = "Stały",
                    kind = CouiTextKind.ItemValue,
                    color = scheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 6.dp),
                )
            } else {
                Switch(
                    checked = row.visible,
                    enabled = !busy,
                    onCheckedChange = onToggle,
                )
            }
            if (draggable) {
                Spacer(Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .then(dragModifier),
                    contentAlignment = Alignment.Center,
                ) {
                    UiIcon(
                        imageVector = DragHandleIcon,
                        tint = scheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp),
                        contentDescription = "Przytrzymaj i przeciągnij, aby zmienić kolejność",
                    )
                }
            }
        }
        if (showDivider && !dragging) {
            UiDivider()
        }
    }
}

private val Corner = 24.dp

private fun groupShape(group: List<MasterFilterStore.Row>, row: MasterFilterStore.Row): RoundedCornerShape {
    val first = group.firstOrNull()?.id == row.id
    val last = group.lastOrNull()?.id == row.id
    return RoundedCornerShape(
        topStart = if (first) Corner else 0.dp,
        topEnd = if (first) Corner else 0.dp,
        bottomStart = if (last) Corner else 0.dp,
        bottomEnd = if (last) Corner else 0.dp,
    )
}

private fun dragModifier(
    row: MasterFilterStore.Row,
    busy: Boolean,
    onStart: () -> Unit,
    onDrag: (Float) -> Unit,
    onEnd: () -> Unit,
    onCancel: () -> Unit,
): Modifier {
    if (busy) return Modifier
    return Modifier.pointerInput(row.id, row.visible) {
        detectDragGesturesAfterLongPress(
            onDragStart = { onStart() },
            onDrag = { change, amount -> change.consume(); onDrag(amount.y) },
            onDragEnd = { onEnd() },
            onDragCancel = { onCancel() },
        )
    }
}

private fun swapUnderDrag(
    state: LazyListState,
    rows: MutableList<MasterFilterStore.Row>,
    dragged: MasterFilterStore.Row,
    offset: Float,
): Float {
    val items = state.layoutInfo.visibleItemsInfo
    val current = items.firstOrNull { it.key == dragged.id } ?: return 0f
    val centre = current.offset + current.size / 2f + offset
    val target = items.firstOrNull { item ->
        item.key != dragged.id && rows.any { it.id == item.key && it.visible == dragged.visible } &&
            centre >= item.offset && centre <= item.offset + item.size
    } ?: return 0f
    val from = rows.indexOfFirst { it.id == dragged.id }
    val to = rows.indexOfFirst { it.id == target.key }
    if (from < 0 || to < 0) return 0f
    rows.add(to, rows.removeAt(from))
    return (target.offset - current.offset).toFloat()
}

internal fun displayName(context: Context, uri: Uri): String {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) cursor.getString(0)?.let { return it }
    }
    return uri.lastPathSegment ?: "LUT"
}
