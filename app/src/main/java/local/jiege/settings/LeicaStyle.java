package local.jiege.settings;

/** Leica M9 colour engine from the camera firmware 1.216 (native style "m9"; looks/leica_m9.bin). */
final class LeicaStyle extends MasterStyle {
    private static final String WB_KEY = "master_m9_wb";
    private static final String[] NAMES = {"Pomiar telefonu", "Preset WB", "Pomiar M9", "Ręczny WB"};
    private static final Choice WB = new Choice(
        "Balans bieli",
        WB_KEY,
        new String[] {"frame", "preset", "auto", "kelvin"},
        NAMES,
        new String[] {
            "Zachowuje punkt bieli zmierzony przez telefon",
            "Światło dzienne, pochmurno, cień, żarówka, świetlówka, lampa błyskowa",
            "Używa algorytmu AWB aparatu Leica M9",
            "2000–13100 K",
        },
        ALWAYS);
    private static final Choice WB_PRESET = new Choice(
        "Preset balansu bieli",
        "master_m9_wb_preset",
        new String[] {"daylight", "cloudy", "shade", "tungsten", "fluorescent", "flash"},
        new String[] {"Światło dzienne", "Pochmurno", "Cień", "Żarówka", "Świetlówka", "Lampa błyskowa"},
        new String[] {
            "Zachowuje ciepłe światło",
            "Lekko ociepla obraz",
            "Usuwa niebieskie zabarwienie",
            "Tłumi żółte zabarwienie",
            "Usuwa zielone zabarwienie",
            "Lampa błyskowa",
        },
        selections -> "preset".equals(WB.id(selections)));
    private static final Choice COLOUR = new Choice(
        "Kolor",
        "master_m9_colour",
        new String[] {"colour", "mono"},
        new String[] {"Kolor", "Czerń i biel"},
        new String[] {"Domyślny", "Czysta czerń i biel; pięć stopni kontrastu"},
        ALWAYS);
    private static final Choice ENHANCE = new Choice(
        "Wzmocnienie",
        "master_m9_enhance",
        new String[] {"off", "soft", "range"},
        new String[] {"Wyłączone", "Miękkie ograniczenie świateł", "Rozszerzenie dynamiki"},
        new String[] {"Przepalone światła są odcinane na szczycie", "Płynnie wygasza światła zbliżające się do bieli",
            "Odzyskuje odcięte światła na ekranie HDR"},
        ALWAYS);
    // The camera's menu steps, low .. high, stored -2 .. 2 (0 = the middle). B&W has no saturation steps.
    private static final Param CONTRAST =
        new Param("contrast", "master_m9_contrast", "Kontrast", "", 1, -2, 2, 0, "", 1);
    private static final Param WB_KELVIN = LeicaWb.kelvinParam("master_m9_wb_kelvin");
    private static final Param[] PARAMS = {
        CONTRAST,
        new Param("saturation", "master_m9_saturation", "Nasycenie barw", "", 1, -2, 2, 0, "", 1),
    };
    private static final Param[] MONO_PARAMS = {CONTRAST};
    private static final Param[] ALL_PARAMS = LeicaWb.concat(PARAMS, WB_KELVIN);

    LeicaStyle() {
        super(8, "M9", "Kolor i tonalność Leica M9");
    }

    @Override public Choice[] choices() {
        return new Choice[] {WB, COLOUR, WB_PRESET, ENHANCE};
    }

    @Override public java.util.Map<String, Float> settings(IntLookup selections) {
        java.util.Map<String, Float> out = new java.util.HashMap<>();
        LeicaWb.putSettings(out, selections, WB, WB_PRESET, WB_KELVIN);
        out.put("mono", COLOUR.id(selections).equals("mono") ? 1f : 0f);
        int enhance = ENHANCE.indexOf(selections);
        if (enhance > 0) out.put("enhance", (float) enhance);
        return out;
    }

    @Override public Param[] allParams() {
        return ALL_PARAMS;
    }

    @Override public Param[] params(IntLookup selections) {
        Param[] base = COLOUR.id(selections).equals("mono") ? MONO_PARAMS : PARAMS;
        return LeicaWb.withKelvin(base, selections, WB, WB_KELVIN);
    }

    @Override public String lookId(IntLookup selections) {
        return "leica_m9";
    }
}
