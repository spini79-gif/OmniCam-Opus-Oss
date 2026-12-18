package local.jiege.ui

import android.graphics.BlendMode as AndroidBlendMode
import android.os.Build
import android.view.HapticFeedbackConstants
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.tappableElement
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.BasicText
import com.itos.coui.backdrop.CouiBackdrop
import com.itos.coui.backdrop.couiBackdrop
import com.itos.coui.backdrop.rememberCouiBackdrop
import com.itos.coui.chip.ChipTabRow
import com.itos.coui.chip.CouiChipTabItem
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.CouiDialogActionStyle
import com.itos.coui.dialog.CouiDialogDefaults
import com.itos.coui.dialog.CouiDialogMaterial
import com.itos.coui.dialog.Dialog
import com.itos.coui.effect.CouiFloatingMaterial
import com.itos.coui.effect.CouiFloatingRenderer
import com.itos.coui.effect.CouiFloatingShadow
import com.itos.coui.effect.CouiFloatingSurface
import com.itos.coui.effect.LocalCouiContourGlowEnabled
import com.itos.coui.effect.SpotlightPreset
import com.itos.coui.effect.couiButtonFeedback
import com.itos.coui.effect.couiFloatingPair
import com.itos.coui.effect.couiFloatingSurface
import com.itos.coui.effect.couiNavigationFeedback
import com.itos.coui.effect.rememberCouiSpotlight
import com.itos.coui.icons.CouiIcons
import androidx.compose.ui.input.pointer.PointerEvent
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Divider
import com.itos.coui.layout.Footer
import com.itos.coui.layout.Item
import com.itos.coui.menu.CouiMenuDefaults
import com.itos.coui.menu.rememberCouiWindowBackdrop
import com.itos.coui.motion.CouiPressMotion
import com.itos.coui.motion.CouiTouchMotion
import com.itos.coui.motion.couiPressMotion
import com.itos.coui.motion.couiTouchMotion
import com.itos.coui.motion.rememberCouiPressMotion
import com.itos.coui.motion.rememberCouiTouchMotion
import com.itos.coui.radiobutton.RadioButton
import com.itos.coui.scroll.couiVerticalScroll
import com.itos.coui.scroll.rememberCouiOverscrollEffect
import com.itos.coui.segmentbutton.SegmentedControl
import com.itos.coui.shape.CouiCapsuleShape
import com.itos.coui.shape.CouiShape
import com.itos.coui.slider.Slider
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.theme.CouiTheme
import com.itos.coui.theme.LocalCouiContentColor
import com.itos.coui.theme.LocalCouiTextStyle
import com.itos.coui.topappbar.CouiTopAppBarButtonDefaults
import com.itos.coui.topappbar.TopAppBarButton
import com.itos.coui.topappbar.TopAppBarSurface
import local.jiege.settings.MasterStyle
import local.jiege.settings.ModuleSettings
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

/** Tab descriptor for [OmniFloatingBar]. */
internal data class OmniTabItem(
    val title: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
)

@Composable
internal fun UiAppBarTitle(
    text: String,
    modifier: Modifier = Modifier,
) {
    val color = LocalCouiContentColor.current.takeOrElse { CouiTheme.colorScheme.onSurface }
    BasicText(
        text = text,
        modifier = modifier,
        style = LocalCouiTextStyle.current.copy(color = color),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/** Colour-by-luminance swatch matrix shown inside [CouiInfoDialog]. */
internal data class FilmSwatchCardData(
    val topText: String,
    val bottomText: String,
    val refColors: List<Color>,
    val filmColors: List<Color>,
    val cols: Int = 11,
    val rows: Int = 9,
)

/** Structured explanation shown in [CouiInfoDialog]. */
internal data class InfoGuideEntry(
    val title: String,
    val badge: String? = null,
    val sections: List<Pair<String, String>>,
    val moreSections: List<Pair<String, String>> = emptyList(),
    val swatchCard: FilmSwatchCardData? = null,
)

@Composable
internal fun CouiInfoIconButton(
    contentDescription: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val scheme = CouiTheme.colorScheme
    val source = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .size(30.dp)
            .clip(CircleShape)
            .clickable(
                interactionSource = source,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        UiIcon(
            imageVector = InfoIcon,
            tint = scheme.onSurfaceVariant.copy(alpha = 0.78f),
            modifier = Modifier.size(17.dp),
            contentDescription = contentDescription,
        )
    }
}

@Composable
internal fun rememberOmniDialogMaterial(
    dark: Boolean = CouiTheme.isDark,
): Pair<CouiDialogMaterial?, CouiBackdrop?> {
    val backdrop = rememberCouiWindowBackdrop()
    val material = if (CouiDialogDefaults.isMaterialSupported() && backdrop != null) {
        CouiDialogDefaults.material(dark)
    } else {
        null
    }
    return material to backdrop
}

@Composable
private fun FilmSwatchCard(card: FilmSwatchCardData) {
    val scheme = CouiTheme.colorScheme
    val dark = CouiTheme.isDark
    val shape = CouiShape(21.dp)
    val cardBg = if (dark) Color(0xFF28282C) else Color(0xFFF3F4F6)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(cardBg, shape),
    ) {
        UiText(
            text = card.topText,
            kind = CouiTextKind.ItemSummary,
            color = scheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
        )
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(card.cols.toFloat() / card.rows.toFloat())
                .clipToBounds(),
        ) {
            val triPath = Path()
            val total = minOf(card.refColors.size, card.filmColors.size, card.cols * card.rows)
            for (i in 0 until total) {
                val r = i / card.cols
                val c = i % card.cols
                val x0 = c * size.width / card.cols
                val y0 = r * size.height / card.rows
                val x1 = (c + 1) * size.width / card.cols
                val y1 = (r + 1) * size.height / card.rows
                drawRect(
                    color = card.refColors[i],
                    topLeft = Offset(x0, y0),
                    size = Size((x1 - x0) + 0.5f, (y1 - y0) + 0.5f),
                )
                triPath.reset()
                triPath.moveTo(x1, y0)
                triPath.lineTo(x1, y1)
                triPath.lineTo(x0, y1)
                triPath.close()
                drawPath(path = triPath, color = card.filmColors[i])
            }
        }
        UiText(
            text = card.bottomText,
            kind = CouiTextKind.GroupFooter,
            color = scheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
        )
    }
}

@Composable
internal fun CouiInfoDialog(
    entry: InfoGuideEntry?,
    onDismiss: () -> Unit,
) {
    var retained by remember { mutableStateOf(entry) }
    var expanded by remember { mutableStateOf(false) }
    var showSwatch by remember { mutableStateOf(false) }
    var wasVisible by remember { mutableStateOf(false) }
    if (entry != null) {
        if (!wasVisible || entry != retained) {
            expanded = false
            showSwatch = false
        }
        retained = entry
        wasVisible = true
    } else {
        wasVisible = false
    }
    val shown = retained ?: return
    val scheme = CouiTheme.colorScheme
    val dark = CouiTheme.isDark
    val dialogColors = CouiDialogDefaults.themeColors(dark)
    val hasMore = shown.moreSections.isNotEmpty()
    val hasSwatch = shown.swatchCard != null
    val activeSections = if (hasMore && expanded) shown.moreSections else shown.sections
    val scrollState = androidx.compose.runtime.key(shown, expanded, showSwatch) { rememberScrollState() }
    Dialog(
        onDismissRequest = onDismiss,
        title = null,
        dark = dark,
        colors = dialogColors,
        visible = entry != null,
        dismissAction = when {
            hasSwatch -> CouiDialogAction(
                text = if (showSwatch) "Opis" else "Wzornik",
                onClick = { showSwatch = !showSwatch },
            )
            hasMore && !expanded -> CouiDialogAction(
                text = "Więcej informacji",
                onClick = { expanded = true },
            )
            else -> null
        },
        confirmAction = CouiDialogAction(
            text = "Rozumiem",
            style = CouiDialogActionStyle.Primary,
            colors = CouiDialogDefaults.primaryActionColors(scheme.accent),
            onClick = onDismiss,
        ),
    ) {
        val compact = LocalConfiguration.current.fontScale > 1.15f
        val density = LocalDensity.current
        val defaultHeaderPx = with(density) { (CouiDialogDefaults.titleTop + 26.dp + CouiDialogDefaults.titleBottom).toPx().roundToInt() }
        var headerHeightPx by remember(shown.title) { mutableIntStateOf(defaultHeaderPx) }
        val headerHeightDp = with(density) { headerHeightPx.toDp() }
        val scrollBackdrop = rememberCouiBackdrop()

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 440.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .couiBackdrop(scrollBackdrop)
                    .background(dialogColors.surface),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(scrollState)
                        .padding(
                            start = CouiDialogDefaults.contentPadding,
                            top = headerHeightDp,
                            end = CouiDialogDefaults.contentPadding,
                            bottom = if (compact) 10.dp else CouiDialogDefaults.messageBottom,
                        ),
                    verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 12.dp),
                ) {
                    if (!showSwatch && !shown.badge.isNullOrBlank()) {
                        UiCaptionText(
                            text = shown.badge,
                            color = scheme.onSurfaceVariant,
                            fontSizeSp = 12f,
                            fontWeight = FontWeight.Normal,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    if (showSwatch && shown.swatchCard != null) {
                        FilmSwatchCard(shown.swatchCard)
                    } else {
                        activeSections.forEach { (heading, body) ->
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(if (compact) 2.dp else 4.dp),
                            ) {
                                if (heading.isNotBlank()) {
                                    UiCaptionText(
                                        text = heading,
                                        color = scheme.onSurface,
                                        fontSizeSp = 13f,
                                        fontWeight = FontWeight.SemiBold,
                                        textAlign = TextAlign.Start,
                                        maxLines = 2,
                                    )
                                }
                                UiText(
                                    text = body,
                                    kind = CouiTextKind.ItemSummary,
                                    color = scheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }
            TopAppBarSurface(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .onSizeChanged { headerHeightPx = it.height },
                backdrop = scrollBackdrop,
                gradientColor = dialogColors.surface,
                dark = dark,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = CouiDialogDefaults.contentPadding,
                            top = CouiDialogDefaults.titleTop,
                            end = CouiDialogDefaults.contentPadding,
                            bottom = CouiDialogDefaults.titleBottom,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    UiText(
                        text = shown.title,
                        kind = CouiTextKind.TopBar,
                        color = dialogColors.title,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
internal fun UiInfoActionPill(
    text: String,
    onClick: () -> Unit,
) {
    val scheme = CouiTheme.colorScheme
    val dark = CouiTheme.isDark
    val source = remember { MutableInteractionSource() }
    Box(
        modifier = Modifier
            .clip(CouiCapsuleShape)
            .background(scheme.accent.copy(alpha = if (dark) 0.22f else 0.12f))
            .clickable(interactionSource = source, indication = null, role = Role.Button, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 3.dp),
    ) {
        UiCaptionText(
            text = text,
            color = scheme.accentOnSurface,
            fontSizeSp = 11f,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
internal fun UiText(
    text: String,
    kind: CouiTextKind,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    val resolved = color.takeOrElse {
        LocalCouiContentColor.current.takeOrElse { CouiTheme.colorScheme.onSurface }
    }
    Text(
        modifier = modifier,
        text = text,
        kind = kind,
        color = resolved,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
    )
}

@Composable
internal fun UiCaptionText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = CouiTheme.colorScheme.onSurfaceVariant,
    fontSizeSp: Float = 10f,
    fontWeight: FontWeight = FontWeight.Medium,
    textAlign: TextAlign = TextAlign.Center,
    maxLines: Int = 1,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    BasicText(
        text = text,
        modifier = modifier,
        style = LocalCouiTextStyle.current.copy(
            color = color,
            fontSize = fontSizeSp.sp,
            lineHeight = (fontSizeSp + 2f).sp,
            fontWeight = fontWeight,
            textAlign = textAlign,
        ),
        maxLines = maxLines,
        overflow = overflow,
    )
}

@Composable
internal fun UiIcon(
    imageVector: ImageVector,
    modifier: Modifier = Modifier,
    tint: Color = Color.Unspecified,
    contentDescription: String? = null,
) {
    val resolved = tint.takeOrElse {
        LocalCouiContentColor.current.takeOrElse { CouiTheme.colorScheme.onSurface }
    }
    Image(
        painter = rememberVectorPainter(imageVector),
        contentDescription = contentDescription,
        modifier = modifier,
        colorFilter = if (resolved == Color.Unspecified) null else ColorFilter.tint(resolved),
    )
}

internal val UiCardShape = CouiShape(24.dp, 2.5f)

@Composable
internal fun UiGroup(
    modifier: Modifier = Modifier,
    title: String? = null,
    footer: String? = null,
    headerActions: @Composable RowScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = CouiPageDefaults.themeColors()
    val topSpacing = if (title.isNullOrEmpty()) CouiPageDefaults.groupSpacing else CouiPageDefaults.categoryTopSpacing
    Column(modifier.fillMaxWidth().padding(top = topSpacing)) {
        if (!title.isNullOrEmpty()) UiGroupTitle(title, headerActions)
        Column(
            Modifier.padding(horizontal = CouiPageDefaults.horizontalMargin).fillMaxWidth()
                .clip(UiCardShape).background(colors.card),
            content = content,
        )
        if (!footer.isNullOrEmpty()) Footer(text = footer, color = colors.summary)
    }
}

@Composable
private fun UiGroupTitle(title: String, headerActions: @Composable RowScope.() -> Unit = {}) {
    val colors = CouiPageDefaults.themeColors()
    Row(
        Modifier.padding(horizontal = 32.dp, vertical = 8.dp).heightIn(min = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            kind = CouiTextKind.GroupTitle,
            color = colors.summary,
            modifier = Modifier.weight(1f).semantics { heading() },
            textAlign = TextAlign.Start,
        )
        headerActions()
    }
}

/**
 * A UiGroup whose rows are separate lazy items: the card is drawn row by row (the first rounds its top, the last its bottom).
 * A group of many rows (the imported LUTs) as one clipped Column is one layer taller than the GPU's texture limit (8192 px on
 * the PMA110), and the rows past that limit stop taking touches.
 */
internal fun androidx.compose.foundation.lazy.LazyListScope.uiGroupRows(
    key: String,
    title: String? = null,
    footer: String? = null,
    count: Int,
    row: @Composable ColumnScope.(Int) -> Unit,
) {
    item(key = "${key}_head") {
        val topSpacing = if (title.isNullOrEmpty()) CouiPageDefaults.groupSpacing else CouiPageDefaults.categoryTopSpacing
        Column(Modifier.fillMaxWidth().padding(top = topSpacing)) {
            if (!title.isNullOrEmpty()) UiGroupTitle(title)
        }
    }
    for (index in 0 until count) {
        item(key = "${key}_row_$index") {
            val colors = CouiPageDefaults.themeColors()
            val shape = remember(index == 0, index == count - 1) { UiCardSegmentShape(index == 0, index == count - 1) }
            Column(
                Modifier.padding(horizontal = CouiPageDefaults.horizontalMargin).fillMaxWidth()
                    .clip(shape).background(colors.card),
            ) {
                row(index)
                if (index < count - 1) UiDivider()
            }
        }
    }
    if (!footer.isNullOrEmpty()) {
        item(key = "${key}_foot") { Footer(text = footer, color = CouiPageDefaults.themeColors().summary) }
    }
}

/** UiCardShape cut to one row of a card: the corners of the rows in between are square. */
private class UiCardSegmentShape(private val roundTop: Boolean, private val roundBottom: Boolean) : androidx.compose.ui.graphics.Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: androidx.compose.ui.unit.Density,
    ): androidx.compose.ui.graphics.Outline {
        if (roundTop && roundBottom) return UiCardShape.createOutline(size, layoutDirection, density)
        val bounds = Rect(Offset.Zero, size)
        if (!roundTop && !roundBottom) return androidx.compose.ui.graphics.Outline.Rectangle(bounds)
        // The full card shape on a box taller than the row, moved so that only the wanted pair of corners falls inside it.
        val extra = 4f * UiCardShape.radius.value * density.density
        val tall = (UiCardShape.createOutline(Size(size.width, size.height + extra), layoutDirection, density)
            as androidx.compose.ui.graphics.Outline.Generic).path
        if (!roundTop) tall.translate(Offset(0f, -extra))
        val row = Path().apply { addRect(bounds) }
        val cut = Path.combine(androidx.compose.ui.graphics.PathOperation.Intersect, tall, row)
        return androidx.compose.ui.graphics.Outline.Generic(cut)
    }
}

@Composable
internal fun UiDivider(modifier: Modifier = Modifier) {
    Divider(modifier = modifier)
}

/** Row metrics of the system settings lists: a single-line row is 52dp tall. */
internal val UiRowPadding = PaddingValues(horizontal = CouiPageDefaults.rowPadding, vertical = 12.dp)
internal val UiRowMinHeight = 52.dp

@Composable
internal fun UiInfoRow(
    title: String,
    summary: String? = null,
    value: String? = null,
    valueColor: Color = CouiTheme.colorScheme.onSurfaceVariant,
    summaryColor: Color = CouiTheme.colorScheme.onSurfaceVariant,
    icon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
) {
    Item(
        icon = icon?.let { vec -> { UiIcon(vec, modifier = Modifier.size(22.dp)) } },
        title = { UiText(title, CouiTextKind.ItemTitle) },
        summary = summary?.let { s ->
            { UiText(s, CouiTextKind.ItemSummary, color = summaryColor) }
        },
        trailing = {
            if (value != null) {
                Spacer(Modifier.width(8.dp))
                UiText(value, CouiTextKind.ItemValue, color = valueColor)
            }
        },
        onClick = onClick,
        modifier = Modifier.heightIn(min = UiRowMinHeight),
        contentPadding = UiRowPadding,
    )
}

@Composable
internal fun CouiSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    summary: String? = null,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val scheme = CouiTheme.colorScheme
    val titleColor = if (enabled) scheme.onSurface else scheme.onSurface.copy(alpha = 0.35f)
    val summaryColor = if (enabled) scheme.onSurfaceVariant else scheme.onSurfaceVariant.copy(alpha = 0.45f)
    Item(
        enabled = enabled && !loading,
        onClick = if (enabled && !loading) { { onCheckedChange(!checked) } } else null,
        title = { UiText(title, CouiTextKind.ItemTitle, color = titleColor) },
        summary = summary?.let { s ->
            { UiText(s, CouiTextKind.ItemSummary, color = summaryColor) }
        },
        trailing = {
            Spacer(Modifier.width(12.dp))
            Switch(
                checked = checked,
                onCheckedChange = if (enabled && !loading) onCheckedChange else null,
                enabled = enabled,
                loading = loading,
                loadingDescription = if (loading) "Ładowanie" else null,
            )
        },
    )
}

@Composable
internal fun CouiSettingSwitch(
    store: SettingsStore,
    key: String,
    title: String,
    summary: String? = null,
    enabled: Boolean = true,
    onChange: (Boolean) -> Unit = {},
) {
    var checked by remember(key) { mutableStateOf(store.get(key)) }
    CouiSwitchRow(
        title = title,
        summary = summary,
        checked = checked,
        enabled = enabled,
        onCheckedChange = { next ->
            checked = next
            store.set(key, next)
            onChange(next)
        },
    )
}

@Composable
internal fun CouiRadioRow(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    summary: String? = null,
    enabled: Boolean = true,
    trailingExtra: (@Composable RowScope.() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val scheme = CouiTheme.colorScheme
    val titleColor = if (enabled) scheme.onSurface else scheme.onSurface.copy(alpha = 0.35f)
    val summaryColor = if (enabled) scheme.onSurfaceVariant else scheme.onSurfaceVariant.copy(alpha = 0.45f)
    Item(
        modifier = modifier,
        enabled = enabled,
        onClick = if (enabled) onClick else null,
        title = { UiText(title, CouiTextKind.ItemTitle, color = titleColor) },
        summary = summary?.let { s ->
            { UiText(s, CouiTextKind.ItemSummary, color = summaryColor) }
        },
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                trailingExtra?.invoke(this)
                RadioButton(selected = selected, enabled = enabled)
            }
        },
    )
}

@Composable
internal fun CouiCategoryEntryRow(
    title: String,
    summary: String,
    selected: Boolean,
    onSelectRadio: () -> Unit,
    onOpen: () -> Unit,
) {
    val scheme = CouiTheme.colorScheme
    val radioSource = remember { MutableInteractionSource() }
    Item(
        onClick = onOpen,
        iconSize = 36.dp,
        icon = {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable(
                        interactionSource = radioSource,
                        indication = null,
                        role = Role.RadioButton,
                        onClick = onSelectRadio,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                RadioButton(selected = selected, enabled = true)
            }
        },
        title = { UiText(title, CouiTextKind.ItemTitle) },
        summary = {
            UiText(
                text = summary,
                kind = CouiTextKind.ItemSummary,
                color = if (selected) scheme.accentOnSurface else scheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        },
        trailing = {
            val dark = CouiTheme.isDark
            Spacer(Modifier.width(8.dp))
            UiIcon(
                imageVector = CouiIcons.Filled.Next,
                tint = Color(if (dark) 0x4DFFFFFF else 0x42000000),
                modifier = Modifier.size(width = 12.dp, height = 24.dp),
            )
        },
    )
}

@Composable
internal fun CouiNavRow(
    title: String,
    summary: String? = null,
    value: String? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    val scheme = CouiTheme.colorScheme
    val dark = CouiTheme.isDark
    val titleColor = if (enabled) scheme.onSurface else scheme.onSurface.copy(alpha = 0.35f)
    val summaryColor = if (enabled) scheme.onSurfaceVariant else scheme.onSurfaceVariant.copy(alpha = 0.45f)
    Item(
        enabled = enabled,
        onClick = if (enabled) onClick else null,
        title = { UiText(title, CouiTextKind.ItemTitle, color = titleColor) },
        summary = summary?.let { s ->
            { UiText(s, CouiTextKind.ItemSummary, color = summaryColor) }
        },
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (value != null) {
                    UiText(
                        text = value,
                        kind = CouiTextKind.ItemValue,
                        color = scheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 188.dp),
                    )
                }
                UiIcon(
                    imageVector = CouiIcons.Filled.Next,
                    tint = Color(
                        if (dark) {
                            if (enabled) 0x4DFFFFFF else 0x26FFFFFF
                        } else {
                            if (enabled) 0x42000000 else 0x21000000
                        },
                    ),
                    modifier = Modifier.size(width = 12.dp, height = 24.dp),
                )
            }
        },
        modifier = Modifier.heightIn(min = UiRowMinHeight),
        contentPadding = UiRowPadding,
    )
}

private val MenuItemHeight = 40.dp
private val MenuOuterShape = CouiShape(28.dp, 2.5f)
private val MenuHighlightShape = CouiShape(20.dp, 2.5f)
private val MenuMinWidth = 168.dp
private val MenuMaxWidth = 280.dp

internal data class CouiChoiceMenuRequest(
    val id: Any,
    val items: List<String>,
    val selectedIndex: Int,
    val anchorBounds: Rect,
    val anchorTapInRoot: Offset? = null,
    val onSelect: (Int) -> Unit,
)

@Stable
internal class CouiChoiceMenuState {
    var request by mutableStateOf<CouiChoiceMenuRequest?>(null)
        private set

    fun open(
        id: Any,
        items: List<String>,
        selectedIndex: Int,
        anchorBounds: Rect,
        anchorTapInRoot: Offset? = null,
        onSelect: (Int) -> Unit,
    ) {
        if (items.isEmpty()) return
        request = CouiChoiceMenuRequest(
            id = id,
            items = items,
            selectedIndex = selectedIndex,
            anchorBounds = anchorBounds,
            anchorTapInRoot = anchorTapInRoot,
            onSelect = onSelect,
        )
    }

    fun dismiss() {
        request = null
    }
}

private val LocalCouiChoiceMenuHost = compositionLocalOf<CouiChoiceMenuState?> { null }

@Composable
internal fun ProvideCouiChoiceMenuHost(content: @Composable () -> Unit) {
    val state = remember { CouiChoiceMenuState() }
    CompositionLocalProvider(LocalCouiChoiceMenuHost provides state, content = content)
}

@Composable
internal fun CouiChoiceMenuOverlay(backdrop: CouiBackdrop?) {
    val state = LocalCouiChoiceMenuHost.current ?: return
    val currentRequest = state.request
    var retained by remember { mutableStateOf<CouiChoiceMenuRequest?>(null) }
    if (currentRequest != null) {
        retained = currentRequest
    }
    val visible = currentRequest != null
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.82f,
        animationSpec = if (visible) {
            spring(dampingRatio = 0.8f, stiffness = 360f)
        } else {
            spring(dampingRatio = 1f, stiffness = 890f)
        },
        label = "choiceMenuScale",
    )
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = if (visible) 120 else 110),
        label = "choiceMenuAlpha",
    )
    LaunchedEffect(visible, alpha) {
        if (!visible && alpha <= 0.01f) {
            retained = null
        }
    }
    val req = retained ?: return

    BackHandler(enabled = visible) { state.dismiss() }

    val dark = CouiTheme.isDark
    val scheme = CouiTheme.colorScheme
    val density = LocalDensity.current
    val view = LocalView.current
    val haptic = LocalHapticFeedback.current
    val viewConfig = LocalViewConfiguration.current

    var rootSize by remember { mutableStateOf(IntSize.Zero) }
    var popupSize by remember { mutableStateOf(IntSize.Zero) }
    var pressedIndex by remember(req.id) { mutableStateOf<Int?>(null) }
    val pillTopAnim = remember(req.id) { Animatable(0.dp, Dp.VectorConverter) }
    var hadActivePress by remember(req.id) { mutableStateOf(false) }
    LaunchedEffect(req.id, pressedIndex) {
        val idx = pressedIndex
        if (idx == null) {
            hadActivePress = false
        } else {
            val targetTop = MenuItemHeight * idx
            if (!hadActivePress) {
                hadActivePress = true
                pillTopAnim.snapTo(targetTop)
            } else {
                pillTopAnim.animateTo(
                    targetValue = targetTop,
                    animationSpec = spring(dampingRatio = 1f, stiffness = 1754.6f),
                )
            }
        }
    }

    val layoutDirection = LocalLayoutDirection.current
    val rtl = layoutDirection == LayoutDirection.Rtl
    val topSafePx = WindowInsets.tappableElement.getTop(density)
    val bottomSafePx = WindowInsets.tappableElement.getBottom(density)
    val hMarginPx = with(density) { 8.dp.roundToPx() }
    val vMarginTopPx = maxOf(with(density) { 48.dp.roundToPx() }, topSafePx + with(density) { 8.dp.roundToPx() })
    val vMarginBottomPx = maxOf(with(density) { 48.dp.roundToPx() }, bottomSafePx + with(density) { 8.dp.roundToPx() })

    val anchor = req.anchorBounds
    val tap = req.anchorTapInRoot
    val maxPopupHeightDp = with(density) {
        val availPx = (rootSize.height - vMarginTopPx - vMarginBottomPx).coerceAtLeast(with(density) { 160.dp.roundToPx() })
        availPx.toDp()
    }

    fun pickPosition(candidates: IntArray, size: Int, window: Int, margin: Int): Int {
        for (c in candidates) {
            if (c >= margin && c + size <= window - margin) return c
        }
        return if (size >= window - 2 * margin) {
            ((window - size) / 2).coerceAtLeast(0)
        } else {
            candidates.last().coerceIn(margin, (window - margin - size).coerceAtLeast(margin))
        }
    }

    val aLeft = tap?.x?.roundToInt() ?: anchor.left.roundToInt()
    val aRight = tap?.x?.roundToInt() ?: anchor.right.roundToInt()
    val aTop = tap?.y?.roundToInt() ?: anchor.top.roundToInt()
    val aBottom = tap?.y?.roundToInt() ?: anchor.bottom.roundToInt()
    val aCenterX = (aLeft + aRight) / 2

    val posX = if (popupSize.width > 0 && rootSize.width > 0) {
        val w = popupSize.width
        val winW = rootSize.width
        val xCandidates = intArrayOf(
            if (rtl) aRight - w else aLeft,
            if (rtl) aLeft else aRight - w,
            if (aCenterX < winW / 2) 0 else winW - w,
        )
        pickPosition(xCandidates, w, winW, hMarginPx)
    } else {
        hMarginPx
    }
    val posY = if (popupSize.height > 0 && rootSize.height > 0) {
        val h = popupSize.height
        val winH = rootSize.height
        if (tap != null) {
            val below = aTop
            val above = below - h
            val maxTop = (winH - vMarginBottomPx - h).coerceAtLeast(vMarginTopPx)
            when {
                below >= vMarginTopPx && below + h <= winH - vMarginBottomPx -> below
                above >= vMarginTopPx && above + h <= winH - vMarginBottomPx -> above
                else -> below.coerceIn(vMarginTopPx, maxTop)
            }
        } else {
            val aCenterY = (aTop + aBottom) / 2
            val yCandidates = intArrayOf(
                aBottom,
                aTop - h,
                aTop - h / 2,
                if (aCenterY < winH / 2) 0 else winH - h,
            )
            // Enforce asymmetric safe insets when falling back without a tap point.
            val maxTop = (winH - vMarginBottomPx - h).coerceAtLeast(vMarginTopPx)
            yCandidates.firstOrNull { it >= vMarginTopPx && it + h <= winH - vMarginBottomPx }
                ?: if (h >= winH - vMarginTopPx - vMarginBottomPx) {
                    vMarginTopPx
                } else {
                    yCandidates.last().coerceIn(vMarginTopPx, maxTop)
                }
        }
    } else {
        vMarginTopPx
    }
    val pivotAnchor = tap ?: anchor.center
    val pivotX = if (popupSize.width > 0) {
        ((pivotAnchor.x - posX) / popupSize.width.toFloat()).coerceIn(0f, 1f)
    } else {
        0.5f
    }
    val pivotY = if (popupSize.height > 0) {
        ((pivotAnchor.y - posY) / popupSize.height.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }

    val renderer = remember {
        if (Build.VERSION.SDK_INT >= 34) runCatching { CouiFloatingRenderer.standalone() }.getOrNull() else null
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { rootSize = it },
    ) {
        if (visible) {
            // Earlier sibling behind popup bounds so touches inside the menu never dismiss it.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(req.id) {
                        awaitEachGesture {
                            val down = awaitFirstDown(requireUnconsumed = true)
                            down.consume()
                            state.dismiss()
                        }
                    },
            )
        }
        val scrollState = rememberScrollState()
        LaunchedEffect(req.id) { scrollState.scrollTo(0) }
        val isScrollableMenu by remember {
            derivedStateOf { scrollState.maxValue in 1 until Int.MAX_VALUE }
        }
        val menuOverscroll = rememberCouiOverscrollEffect(hapticFeedbackEnabled = true)
        val itemHeightPx = with(density) { MenuItemHeight.roundToPx() }
        val listContent: @Composable () -> Unit = {
            val pillAlpha by animateFloatAsState(
                targetValue = if (pressedIndex != null) 1f else 0f,
                animationSpec = tween(durationMillis = if (pressedIndex != null) 45 else 150),
                label = "choiceMenuPillAlpha",
            )
            val pillTop = pillTopAnim.value
            val menuTextStyle = CouiMenuDefaults.style(dark).itemTextStyle
            val checkPainter = painterResource(local.jiege.camera.R.drawable.coui_menu_ic_checkbox_selected_new)

            Column(
                modifier = Modifier
                    .couiVerticalScroll(
                        state = scrollState,
                        enabled = isScrollableMenu,
                        overscrollEffect = menuOverscroll,
                    )
                    .padding(vertical = 8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (!isScrollableMenu) {
                                Modifier.pointerInput(req.id, req.items.size, visible) {
                                    if (!visible) return@pointerInput
                                    awaitEachGesture {
                                        val down = awaitFirstDown(requireUnconsumed = false)
                                        val downIdx = (down.position.y.toInt() / itemHeightPx)
                                            .takeIf { it in req.items.indices } ?: return@awaitEachGesture
                                        pressedIndex = downIdx
                                        down.consume()
                                        var latestIdx: Int? = downIdx
                                        while (true) {
                                            val event = awaitPointerEvent(PointerEventPass.Main)
                                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                                            if (change.changedToUpIgnoreConsumed()) {
                                                pressedIndex = null
                                                if (latestIdx != null) {
                                                    change.consume()
                                                    state.dismiss()
                                                    req.onSelect(latestIdx)
                                                }
                                                break
                                            }
                                            val insideX = change.position.x in 0f..size.width.toFloat()
                                            val insideY = change.position.y in 0f..size.height.toFloat()
                                            val hovered = if (insideX && insideY) {
                                                (change.position.y.toInt() / itemHeightPx).takeIf { it in req.items.indices }
                                            } else {
                                                null
                                            }
                                            if (hovered != latestIdx && hovered != null) {
                                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            }
                                            latestIdx = hovered
                                            pressedIndex = hovered
                                            change.consume()
                                        }
                                    }
                                }
                            } else {
                                Modifier
                            },
                        ),
                ) {
                    if (pillAlpha > 0.01f) {
                        Box(
                            modifier = Modifier
                                .offset(y = pillTop)
                                .fillMaxWidth()
                                .height(MenuItemHeight)
                                .padding(horizontal = 8.dp, vertical = 1.5.dp)
                                .clip(MenuHighlightShape)
                                .background(
                                    scheme.accentOnSurface.copy(
                                        alpha = (if (dark) 0.24f else 0.16f) * pillAlpha,
                                    ),
                                ),
                        )
                    }
                    Column(modifier = Modifier.fillMaxWidth()) {
                        req.items.forEachIndexed { index, label ->
                            val isSelected = index == req.selectedIndex
                            val rowInteraction = if (isScrollableMenu) {
                                val src = remember(req.id, index) { MutableInteractionSource() }
                                val isRowPressed by src.collectIsPressedAsState()
                                LaunchedEffect(req.id, index, isRowPressed) {
                                    if (isRowPressed) {
                                        pressedIndex = index
                                    } else if (pressedIndex == index) {
                                        pressedIndex = null
                                    }
                                }
                                Modifier.clickable(
                                    interactionSource = src,
                                    indication = null,
                                    enabled = visible,
                                    role = Role.RadioButton,
                                ) {
                                    pressedIndex = index
                                    state.dismiss()
                                    req.onSelect(index)
                                }
                            } else {
                                Modifier
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(MenuItemHeight)
                                    .then(rowInteraction)
                                    .padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                BasicText(
                                    text = label,
                                    style = menuTextStyle.copy(color = scheme.onSurface),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false),
                                )
                                Spacer(Modifier.width(12.dp))
                                Box(
                                    modifier = Modifier.size(24.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    if (isSelected) {
                                        Image(
                                            painter = checkPainter,
                                            contentDescription = null,
                                            modifier = Modifier.size(24.dp),
                                            colorFilter = ColorFilter.tint(scheme.onSurface),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        val containerBase = Modifier
            .offset { IntOffset(posX, posY) }
            .width(IntrinsicSize.Max)
            .widthIn(min = MenuMinWidth, max = MenuMaxWidth)
            .heightIn(max = maxPopupHeightDp)
            .onSizeChanged { popupSize = it }
            .pointerInput(req.id) {}

        if (Build.VERSION.SDK_INT >= 34 && backdrop != null && renderer != null) {
            val activeBackdrop = backdrop
            val activeRenderer = renderer
            val lightColor = Color.White
            val contour = LocalCouiContourGlowEnabled.current
            val themeTint = CouiTheme.materialTintFor(dark)
            val cornerRadiusPx = with(density) { 28.dp.toPx() }
            val material = remember(dark, themeTint, density) {
                val ext = with(density) { 4.dp.roundToPx() }
                CouiFloatingMaterial(
                    firstColor = if (dark) Color(0x80666666) else Color(0xA3666666),
                    firstBlendMode = if (dark) AndroidBlendMode.OVERLAY else AndroidBlendMode.COLOR_DODGE,
                    secondColor = if (dark) Color(0xC6202024) else Color(0xCCF5F5F7),
                    edgeAlpha = if (dark) 0.72f else 0.25f,
                    innerGlowAlpha = if (dark) 0.03f else 0.1f,
                    index = 1,
                    extension = ext,
                    lightColor = lightColor,
                    themeTint = themeTint,
                )
            }
            val shadow = remember(density, lightColor, dark, contour) {
                fun pixelOffset(dp: Float): Float = (dp * density.density).toInt().toFloat()
                fun pixelSize(dp: Float): Float {
                    val px = dp * density.density
                    return (if (px >= 0f) px + 0.5f else px - 0.5f).toInt().toFloat()
                }
                val projectionColor = when {
                    contour -> Color(0x2D000000)
                    dark -> Color(0x88000000)
                    else -> Color(0x2E000000)
                }
                CouiFloatingShadow(
                    elevation = pixelSize(if (contour) 24f else 320f),
                    color = projectionColor,
                    lightY = pixelSize(if (contour) -320f else -140f),
                    lightZ = if (contour) 0f else pixelSize(10000f),
                    lightRadius = pixelSize(if (contour) 1600f else 2000f),
                    causticColor = lightColor.copy(alpha = 0x3A / 255f),
                    layout = Rect(0f, 0f, 0f, pixelOffset(4.5f)),
                    sdf = pixelOffset(10.0f),
                    smoothCorner = true,
                )
            }
            val contentLayer: GraphicsLayer = rememberGraphicsLayer()
            val motion = rememberCouiTouchMotion(visible)
            val (lightInput, drawLight) = rememberCouiSpotlight(
                interactive = visible,
                preset = SpotlightPreset.OpaqueSmall2,
                dark = dark,
                color = lightColor,
            )
            Box(
                modifier = containerBase
                    .couiFloatingSurface(
                        backdrop = activeBackdrop,
                        renderer = activeRenderer,
                        material = material,
                        shadow = shadow,
                        shape = MenuOuterShape,
                        contentLayer = contentLayer,
                        contourGlowEnabled = contour,
                        foregroundComposition = true,
                        beforeContent = { path ->
                            if (drawLight != null) {
                                clipPath(path) { drawLight(this) }
                            }
                        },
                        surface = {
                            val w = popupSize.width.toFloat().coerceAtLeast(1f)
                            val h = popupSize.height.toFloat().coerceAtLeast(1f)
                            CouiFloatingSurface(
                                bounds = Rect(0f, 0f, w, h).translate(
                                    Offset(motion.translationX.value, motion.translationY.value),
                                ),
                                scaleX = scale * motion.scaleX.value,
                                scaleY = scale * motion.scaleY.value,
                                cornerWeight = 2.5f,
                                alpha = alpha,
                                cornerRadius = cornerRadiusPx,
                            )
                        },
                    ),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            translationX = motion.translationX.value
                            translationY = motion.translationY.value
                            scaleX = scale * motion.scaleX.value
                            scaleY = scale * motion.scaleY.value
                            this.alpha = alpha
                            transformOrigin = TransformOrigin(pivotX, pivotY)
                        }
                        .couiTouchMotion(motion, visible)
                        .then(lightInput)
                        .drawWithContent {
                            contentLayer.record { this@drawWithContent.drawContent() }
                        }
                        .clip(MenuOuterShape),
                ) {
                    listContent()
                }
            }
        } else {
            val fallbackBg = if (dark) Color(0xEE222226) else Color(0xF6F6F7FA)
            Box(
                modifier = containerBase
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.alpha = alpha
                        transformOrigin = TransformOrigin(pivotX, pivotY)
                    }
                    .clip(MenuOuterShape)
                    .background(fallbackBg, MenuOuterShape),
            ) {
                listContent()
            }
        }
    }
}

@Composable
internal fun CouiMenuRow(
    title: String,
    items: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    summary: String? = null,
    enabled: Boolean = true,
) {
    val dark = CouiTheme.isDark
    val pageColors = CouiPageDefaults.themeColors(dark)
    val host = LocalCouiChoiceMenuHost.current
    val menuId = remember { Any() }
    val source = remember { MutableInteractionSource() }
    var rowCoords by remember { mutableStateOf<LayoutCoordinates?>(null) }
    var rowBounds by remember { mutableStateOf(Rect.Zero) }
    var lastTapRoot by remember { mutableStateOf<Offset?>(null) }
    val expanded = host?.request?.id === menuId
    val currentLabel = items.getOrNull(selectedIndex) ?: items.firstOrNull().orEmpty()
    val latestItems by rememberUpdatedState(items)
    val latestSelected by rememberUpdatedState(selectedIndex)
    val latestOnSelect by rememberUpdatedState(onSelect)

    Item(
        modifier = Modifier
            .onGloballyPositioned { coords ->
                rowCoords = coords
                if (coords.isAttached) rowBounds = coords.boundsInRoot()
            }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val ev = awaitPointerEvent(PointerEventPass.Initial)
                        val down = ev.changes.firstOrNull { it.pressed && !it.previousPressed }
                        if (down != null) {
                            lastTapRoot = rowCoords?.takeIf { it.isAttached }?.localToRoot(down.position)
                        }
                    }
                }
            }
            .couiButtonFeedback(dark, source, enabled, list = true, hoverLocked = expanded)
            .clickable(
                interactionSource = source,
                indication = null,
                enabled = enabled && items.isNotEmpty(),
                role = Role.Button,
            ) {
                host?.open(
                    id = menuId,
                    items = latestItems,
                    selectedIndex = latestSelected,
                    anchorBounds = rowBounds,
                    anchorTapInRoot = lastTapRoot,
                    onSelect = { idx -> latestOnSelect(idx) },
                )
            },
        enabled = enabled,
        dark = dark,
        onClick = null,
        title = {
            UiText(
                title,
                CouiTextKind.ItemTitle,
                color = if (enabled) pageColors.title else pageColors.disabled,
            )
        },
        summary = summary?.let { s ->
            {
                UiText(
                    s,
                    CouiTextKind.ItemSummary,
                    color = if (enabled) pageColors.summary else pageColors.disabled,
                )
            }
        },
        trailing = {
            Row(
                modifier = Modifier.padding(start = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UiText(
                    text = currentLabel,
                    kind = CouiTextKind.ItemValue,
                    color = if (enabled) pageColors.summary else pageColors.disabled,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.widthIn(max = 160.dp),
                )
                Image(
                    painter = painterResource(com.itos.coui.R.drawable.coui_pop_up_next),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(width = 14.dp, height = 24.dp),
                    colorFilter = ColorFilter.tint(Color(if (dark) 0x4DFFFFFF else 0x42000000)),
                )
            }
        },
    )
}

@Composable
internal fun CouiSliderRow(
    title: String,
    valueLabel: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit,
    steps: Int = 0,
    showTickMarks: Boolean = false,
    summary: String? = null,
    enabled: Boolean = true,
    resetLabel: String? = null,
    onReset: (() -> Unit)? = null,
    onInfoClick: (() -> Unit)? = null,
) {
    val scheme = CouiTheme.colorScheme
    val titleColor = if (enabled) scheme.onSurface else scheme.onSurface.copy(alpha = 0.35f)
    val summaryColor = if (enabled) scheme.onSurfaceVariant else scheme.onSurfaceVariant.copy(alpha = 0.45f)
    Item(
        enabled = enabled,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    UiText(
                        text = title,
                        kind = CouiTextKind.ItemTitle,
                        color = titleColor,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    if (onInfoClick != null) {
                        CouiInfoIconButton(
                            contentDescription = "Informacje: $title",
                            onClick = onInfoClick,
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (resetLabel != null && onReset != null) {
                        val dark = CouiTheme.isDark
                        val resetSource = remember { MutableInteractionSource() }
                        Box(
                            modifier = Modifier
                                .clip(CouiCapsuleShape)
                                .background(scheme.accent.copy(alpha = if (dark) 0.22f else 0.12f))
                                .clickable(
                                    interactionSource = resetSource,
                                    indication = null,
                                    enabled = enabled,
                                    role = Role.Button,
                                    onClick = onReset,
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp),
                        ) {
                            UiCaptionText(
                                text = resetLabel,
                                color = scheme.accentOnSurface,
                                fontSizeSp = 11f,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                    }
                    UiText(valueLabel, CouiTextKind.ItemValue, color = if (enabled) scheme.accentOnSurface else summaryColor)
                }
            }
        },
        summary = {
            Column(modifier = Modifier.fillMaxWidth()) {
                if (!summary.isNullOrEmpty()) {
                    UiText(summary, CouiTextKind.ItemSummary, color = summaryColor)
                }
                Spacer(Modifier.height(8.dp))
                Slider(
                    value = value.coerceIn(valueRange.start, valueRange.endInclusive),
                    onValueChange = onValueChange,
                    onValueChangeFinished = onValueChangeFinished,
                    valueRange = valueRange,
                    steps = steps,
                    showTickMarks = showTickMarks,
                    enabled = enabled,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
    )
}

/** The label of the capsule that puts a slider back to its default. COUI has no such control of its own. */
private const val RESTORE_LABEL = "Przywróć"
