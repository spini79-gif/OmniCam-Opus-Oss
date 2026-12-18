package local.jiege.settings;

/** Hasselblad natural colour: official Phocus presets, Old Standard film curve, Reproduction, and Phocus CFilmGrainFilter capture grain. */
public final class HncsStyle extends MasterStyle {
    static final String[] HNCS_IDS = {
        "standard", "saturated", "extra_contrast", "lighten", "old_standard", "reproduction",
    };
    static final String[] HNCS_LABELS = {
        "Standardowy", "Wysokie nasycenie", "Wysoki kontrast", "Rozjaśniony", "Klasyczny standard", "Reprodukcja",
    };
    static final String[] HNCS_SUMMARIES = {
        "Domyślny kolor standardowy Phocus i tonalność HDR",
        "Łagodne podbicie ogólnego nasycenia barw (Saturated)",
        "Wzmocnione światła i głębia kontrastu (Extra contrast)",
        "Rozjaśnia tony średnie przy zachowaniu detali w światłach (Lighten)",
        "Pierwotna krzywa odpowiedzi filmu Hasselblad (Old Standard)",
        "Liniowa tonalność i wierne odwzorowanie barw (Reproduction)",
    };
    private static final Choice LOOK = new Choice(
        "Styl barw", "master_hncs_look", HNCS_IDS, HNCS_LABELS, HNCS_SUMMARIES, ALWAYS);

    public static final String GRAIN_PRESET_KEY = "master_hncs_grain_preset";
    public static final String GRAIN_TYPE_KEY = "master_hncs_grain_type";
    public static final String GRAIN_AMOUNT_KEY = "master_hncs_grain_amount";
    public static final String GRAIN_SIZE_KEY = "master_hncs_grain_size";
    public static final String GRAIN_ROUGHNESS_KEY = "master_hncs_grain_roughness";
    public static final String GRAIN_COLOR_KEY = "master_hncs_grain_color";

    public static final int GRAIN_PRESET_OFF = 0;
    public static final int GRAIN_PRESET_CUSTOM = 9;

    private static final String[] GRAIN_PRESET_IDS = {
        "off", "medium_iso", "high_iso", "slide_medium_iso", "slide_high_iso",
        "fine_texture", "rough_color", "tabular_grain", "artistic", "custom",
    };
    private static final String[] GRAIN_PRESET_LABELS = {
        "Wyłączone", "Medium ISO", "High ISO", "Slide Medium ISO", "Slide High ISO",
        "Fine Texture", "Rough Color", "Tabular Grain", "Artistic", "Własne",
    };
    private static final String[] GRAIN_PRESET_SUMMARIES = {
        "Bez ziarna filmowego (domyślnie)",
        "Standardowe ziarno średniej czułości · siła 60 · rozmiar 40 · szorstkość 15",
        "Mocne ziarno srebrowe wysokiej czułości · siła 100 · rozmiar 50 · szorstkość 30",
        "Subtelne kolorowe ziarno średnioczułego slajdu · siła 70 · rozmiar 60 · kolor 15",
        "Wyraźne kolorowe ziarno szybkiego slajdu · siła 100 · rozmiar 75 · szorstkość 50 · kolor 15",
        "Drobna, gładka tekstura w światłach · siła 40 · rozmiar 10 · szorstkość 5",
        "Grube, mocne ziarno kolorowe · siła 100 · rozmiar 75 · szorstkość 100 · kolor 25",
        "Struktura płaskiego ziarna T-Grain · siła 39 · rozmiar 77 · szorstkość 29",
        "Miękkie, artystyczne duże ziarno · siła 80 · rozmiar 80 · szorstkość 80 · kolor 15",
        "Użyj własnych parametrów ziarna poniżej",
    };

    private static final String[] GRAIN_TYPE_IDS = {"standard", "fine", "soft"};
    private static final String[] GRAIN_TYPE_LABELS = {"Standardowy (Type 1)", "Światła (Type 0)", "Artystyczny miękki (Type 2)"};
    private static final String[] GRAIN_TYPE_SUMMARIES = {
        "Cztery harmoniczne i miękka odpowiedź w cieniach (domyślne dla Medium / High ISO / Slide)",
        "Liniowa amplituda i mocne tłumienie w światłach (Fine Texture / Rough Color / Tabular)",
        "Trzy harmoniczne o równomiernej skali dużego ziarna (Artistic)",
    };
    // Maps UI choice index (default 0 first) to Phocus CFilmGrainFilter internal FilmGrainType integer.
    private static final int[] GRAIN_TYPE_CPP = {1, 0, 2};

    /** Official Phocus 4.1.1 Film Grain preset tuples: {typeChoiceIdx, amount, size, roughness, color}. */
    public static final int[][] GRAIN_PRESET_VALUES = {
        {0, 40, 40, 15, 0},    // off (Default.xml)
        {0, 60, 40, 15, 0},    // Medium ISO.xml (Type 1)
        {0, 100, 50, 30, 0},   // High ISO.xml (Type 1)
        {0, 70, 60, 15, 15},   // Slide Medium ISO.xml (Type 1)
        {0, 100, 75, 50, 15},  // Slide High ISO.xml (Type 1)
        {1, 40, 10, 5, 0},     // Fine Texture.xml (Type 0)
        {1, 100, 75, 100, 25}, // Rough Color.xml (Type 0)
        {1, 39, 77, 29, 0},    // Tabular Grain.xml (Type 0)
        {2, 80, 80, 80, 15},   // Artistic.xml (Type 2)
    };

    public static final Choice GRAIN_PRESET = new Choice(
        "Preset ziarna", GRAIN_PRESET_KEY, GRAIN_PRESET_IDS, GRAIN_PRESET_LABELS, GRAIN_PRESET_SUMMARIES, ALWAYS);
    public static final Choice GRAIN_TYPE = new Choice(
        "Typ ziarna", GRAIN_TYPE_KEY, GRAIN_TYPE_IDS, GRAIN_TYPE_LABELS, GRAIN_TYPE_SUMMARIES, ALWAYS);

    public static final Param GRAIN_AMOUNT = new Param(
        "grain_amount", GRAIN_AMOUNT_KEY, "Siła ziarna", "", 1, 0, 100, 40, "Phocus Amount (0–100)");
    public static final Param GRAIN_SIZE = new Param(
        "grain_size", GRAIN_SIZE_KEY, "Rozmiar ziarna", "", 1, 1, 100, 40, "Phocus Size — rozkład skali harmonicznych i zasięg w światłach (1–100)");
    public static final Param GRAIN_ROUGHNESS = new Param(
        "grain_roughness", GRAIN_ROUGHNESS_KEY, "Szorstkość", "", 1, 0, 100, 15, "Phocus Roughness — wyostrzenie krawędzi ziarna USM (0–100)");
    public static final Param GRAIN_COLOR = new Param(
        "grain_color", GRAIN_COLOR_KEY, "Ziarno kolorowe", "", 1, 0, 100, 0, "Phocus Color — 0 to czyste ziarno luminancji, powyżej 0 dodaje ziarno barwne YCoCg");

    public static final Param[] GRAIN_PARAMS = {GRAIN_AMOUNT, GRAIN_SIZE, GRAIN_ROUGHNESS, GRAIN_COLOR};

    HncsStyle() {
        super(1, "X2D", "Hasselblad Natural Colour Solution");
    }

    @Override public Choice[] choices() {
        return new Choice[] {LOOK, GRAIN_PRESET, GRAIN_TYPE};
    }

    @Override public Param[] allParams() {
        return GRAIN_PARAMS;
    }

    @Override public String lookId(IntLookup selections) {
        String id = LOOK.id(selections);
        return id.equals(HNCS_IDS[0]) ? "hncs" : "hncs_" + id;
    }

    /**
     * Resolves active HNCS capture grain parameters:
     * {enabled (0/1), cppType (0/1/2), amount (0..100), size (1..100), roughness (0..100), color (0..100)}.
     */
    public static int[] resolveGrain(IntLookup s) {
        int preset = clamp(s.get(GRAIN_PRESET_KEY), 0, GRAIN_PRESET_CUSTOM);
        if (preset == GRAIN_PRESET_OFF) {
            return new int[] {0, GRAIN_TYPE_CPP[0], 0, 40, 15, 0};
        }
        int typeIdx;
        int amount;
        int size;
        int roughness;
        int color;
        if (preset < GRAIN_PRESET_CUSTOM && preset < GRAIN_PRESET_VALUES.length) {
            int[] p = GRAIN_PRESET_VALUES[preset];
            typeIdx = p[0];
            amount = p[1];
            size = p[2];
            roughness = p[3];
            color = p[4];
        } else {
            typeIdx = clamp(s.get(GRAIN_TYPE_KEY), 0, GRAIN_TYPE_CPP.length - 1);
            amount = clamp(s.get(GRAIN_AMOUNT_KEY), 0, 100);
            size = clamp(s.get(GRAIN_SIZE_KEY), 1, 100);
            roughness = clamp(s.get(GRAIN_ROUGHNESS_KEY), 0, 100);
            color = clamp(s.get(GRAIN_COLOR_KEY), 0, 100);
        }
        int enabled = amount > 0 ? 1 : 0;
        return new int[] {enabled, GRAIN_TYPE_CPP[typeIdx], amount, size, roughness, color};
    }

    /** True only when the active style is HNCS (and blend hasn't dropped both weights to 0) with grain enabled. */
    public static boolean isGrainActive(MasterStyle style, boolean blend, int tonePercent, int colourPercent, IntLookup s) {
        if (!(style instanceof HncsStyle)) return false;
        if (blend && tonePercent <= 0 && colourPercent <= 0) return false;
        return resolveGrain(s)[0] != 0;
    }

    private static int clamp(int v, int min, int max) {
        return v < min ? min : (v > max ? max : v);
    }
}
