package local.jiege.settings;

/** Leica M10-R in-camera JPEG look from firmware 40.26.35.51 (native style "m10r"; looks/leica_m10r_<mode>.bin). */
final class LeicaM10rStyle extends MasterStyle {
    static final String[] LEICA_M10R_IDS = {"color", "monochrome"};
    private static final String[] LABELS = {"Kolor", "Czerń i biel"};
    private static final String[] SUMMARIES = {
        "Domyślny; trzy stopnie kontrastu i nasycenia",
        "Czysta czerń i biel; trzy stopnie kontrastu",
    };
    private static final Choice MODE = new Choice("Tryb barw", "master_look_leica_m10r", LEICA_M10R_IDS, LABELS, SUMMARIES, ALWAYS);
    private static final Choice WB = new Choice(
        "Balans bieli",
        "master_m10r_wb",
        new String[] {"frame", "preset", "auto", "kelvin"},
        new String[] {"Pomiar telefonu", "Preset WB", "Pomiar M10-R", "Ręczny WB"},
        new String[] {
            "Zachowuje punkt bieli zmierzony przez telefon",
            "Światło dzienne, pochmurno, cień, żarówka, świetlówka, lampa błyskowa",
            "Używa algorytmu AWB aparatu Leica M10-R",
            "2000–13100 K",
        },
        ALWAYS);
    private static final Choice WB_PRESET = new Choice(
        "Preset balansu bieli",
        "master_m10r_wb_preset",
        new String[] {"daylight", "cloudy", "shade", "tungsten", "fluorescent_warm", "fluorescent_cool", "flash"},
        new String[] {"Światło dzienne", "Pochmurno", "Cień", "Żarówka", "Ciepła świetlówka", "Zimna świetlówka", "Lampa błyskowa"},
        new String[] {
            "Około 5500 K",
            "Około 6300 K",
            "Około 7300 K",
            "Około 3200 K",
            "Usuwa zielone zabarwienie",
            "Usuwa zielone zabarwienie",
            "Około 7200 K",
        },
        selections -> "preset".equals(WB.id(selections)));
    // Firmware B2Y tables [134/136/138] and [156/157/158]: low (-1), medium (0, default), high (1).
    private static final Param WB_KELVIN = LeicaWb.kelvinParam("master_m10r_wb_kelvin");
    private static final Param CONTRAST = new Param(
        "contrast", "master_m10r_contrast", "Kontrast", "", 1, -1, 1, 0, "", 1);
    private static final Param SATURATION = new Param(
        "saturation", "master_m10r_saturation", "Nasycenie barw", "", 1, -1, 1, 0, "", 1);
    private static final Param[] COLOR_PARAMS = {CONTRAST, SATURATION};
    private static final Param[] MONO_PARAMS = {CONTRAST};
    private static final Param[] ALL_PARAMS = LeicaWb.concat(COLOR_PARAMS, WB_KELVIN);

    LeicaM10rStyle() {
        super(18, "M10-R", "Kolor i tonalność Leica M10-R");
    }

    @Override public Choice[] choices() {
        return new Choice[] {MODE, WB, WB_PRESET};
    }

    @Override public java.util.Map<String, Float> settings(IntLookup selections) {
        java.util.Map<String, Float> out = new java.util.HashMap<>();
        LeicaWb.putSettings(out, selections, WB, WB_PRESET, WB_KELVIN);
        return out;
    }

    @Override public Param[] allParams() {
        return ALL_PARAMS;
    }

    @Override public Param[] params(IntLookup selections) {
        Param[] base = MODE.id(selections).equals("monochrome") ? MONO_PARAMS : COLOR_PARAMS;
        return LeicaWb.withKelvin(base, selections, WB, WB_KELVIN);
    }

    @Override public String lookId(IntLookup selections) {
        return "leica_m10r_" + MODE.id(selections);
    }
}
