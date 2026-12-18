package local.jiege.settings;

/** Fujifilm X100VI film simulations, tables from the X-T5 v4.31 / X100VI v1.31 firmware (native style "x100vi"; looks/x100vi_<id>.bin). */
public final class X100viStyle extends MasterStyle {
    static final String[] X100VI_IDS = {
        "provia", "velvia", "astia", "classic_chrome", "reala_ace", "pro_neg_hi", "pro_neg_std",
        "classic_neg", "nostalgic_neg", "eterna", "bleach_bypass",
        "acros", "acros_ye", "acros_r", "acros_g",
        "monochrome", "monochrome_ye", "monochrome_r", "monochrome_g", "sepia",
    };
    static final String[] X100VI_LABELS = {
        "PROVIA / Standardowy", "Velvia / Żywy", "ASTIA / Miękki", "Classic Chrome", "REALA ACE",
        "PRO Neg. Hi", "PRO Neg. Std", "Classic Neg.", "Nostalgic Neg.",
        "ETERNA / Kinowy", "ETERNA Bleach Bypass",
        "ACROS", "ACROS + filtr Ye", "ACROS + filtr R", "ACROS + filtr G",
        "Czerń i biel", "Czerń i biel + filtr Ye", "Czerń i biel + filtr R", "Czerń i biel + filtr G", "Sepia",
    };
    private static final Choice STYLE = new Choice("Symulacja filmu", "master_look_x100vi", X100VI_IDS, X100VI_LABELS, null, ALWAYS);

    public static final String GRAIN_STRENGTH_KEY = "master_x100vi_grain_strength";
    public static final String GRAIN_SIZE_KEY = "master_x100vi_grain_size";
    public static final int GRAIN_OFF = 0;

    public static final Choice GRAIN_STRENGTH = new Choice(
        "Efekt ziarna",
        GRAIN_STRENGTH_KEY,
        new String[] {"off", "weak", "strong"},
        new String[] {"Wył.", "Słaby", "Mocny"},
        new String[] {"Brak ziarna", "Delikatne ziarno", "Wyraźne ziarno"},
        ALWAYS);
    public static final Choice GRAIN_SIZE = new Choice(
        "Rozmiar ziarna",
        GRAIN_SIZE_KEY,
        new String[] {"small", "large"},
        new String[] {"Mały", "Duży"},
        new String[] {"Drobne", "Grube"},
        ALWAYS);
    private static final Param[] PARAMS = {
        new Param("highlight", "master_x100vi_highlight", "Ton świateł", "", 10, -20, 40, 0, "", 5),
        new Param("shadow", "master_x100vi_shadow", "Ton cieni", "", 10, -20, 40, 0, "", 5),
        new Param("wb_r", "master_x100vi_wb_r", "Przesunięcie WB R", "", 1, -9, 9, 0, "", 1),
        new Param("wb_b", "master_x100vi_wb_b", "Przesunięcie WB B", "", 1, -9, 9, 0, "", 1),
        new Param("color", "master_x100vi_color", "Kolor", "", 1, -4, 4, 0, "", 1),
        new Param("color_chrome", "master_x100vi_color_chrome", "Efekt Color Chrome", "", 1, 0, 2, 0,
            "Przyciemnia mocno nasycone barwy i dodaje głębi (0 wył. · 1 słaby · 2 mocny)", 1),
        new Param("color_chrome_blue", "master_x100vi_color_chrome_blue", "Color Chrome FX Blue", "", 1, 0, 2, 0,
            "Pogłębia odcienie nasyconego błękitu i cyjanu (0 wył. · 1 słaby · 2 mocny)", 1),
        new Param("dr", "master_x100vi_dr", "Zakres dynamiczny", "", 1, 0, 1, 0,
            "0 = DR100, 1 = DR200 (ochrona świateł)", 1),
    };
    private static final Param[] MONO_PARAMS = {PARAMS[0], PARAMS[1], PARAMS[2], PARAMS[3], PARAMS[7]};

    X100viStyle() {
        super(11, "X100VI", "Oryginalny silnik symulacji filmu Fujifilm X100VI");
    }

    @Override public Choice[] choices() {
        return new Choice[] {STYLE, GRAIN_STRENGTH, GRAIN_SIZE};
    }

    @Override public Param[] allParams() {
        return PARAMS;
    }

    /** Chroma is a colour-film setting: the black-and-white and sepia simulations have none. */
    @Override public Param[] params(IntLookup selections) {
        String id = STYLE.id(selections);
        return id.startsWith("acros") || id.startsWith("monochrome") || id.equals("sepia") ? MONO_PARAMS : PARAMS;
    }

    @Override public String lookId(IntLookup selections) {
        return "x100vi_" + STYLE.id(selections);
    }

    /** Resolves active X100VI grain parameters: {strength (0=off,1=weak,2=strong), size (0=small,1=large), isAcros (0/1)}. */
    public static int[] resolveGrain(IntLookup s) {
        int strength = clamp(s.get(GRAIN_STRENGTH_KEY), 0, 2);
        int size = clamp(s.get(GRAIN_SIZE_KEY), 0, 1);
        int isAcros = STYLE.id(s).startsWith("acros") ? 1 : 0;
        return new int[] {strength, size, isAcros};
    }

    /** True only when the active style is X100VI (and blend hasn't dropped both weights to 0) with grain enabled. */
    public static boolean isGrainActive(MasterStyle style, boolean blend, int tonePercent, int colourPercent, IntLookup s) {
        if (!(style instanceof X100viStyle)) return false;
        if (blend && tonePercent <= 0 && colourPercent <= 0) return false;
        return resolveGrain(s)[0] != GRAIN_OFF;
    }

    private static int clamp(int v, int min, int max) {
        return v < min ? min : (v > max ? max : v);
    }
}
