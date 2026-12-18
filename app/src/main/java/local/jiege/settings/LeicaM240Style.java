package local.jiege.settings;

/** Leica M (Typ 240) film modes from the camera firmware 2.1.0.0 (native style "m240"; looks/leica_m240_<mode>.bin). */
final class LeicaM240Style extends MasterStyle {
    static final String[] LEICA_M240_IDS = {"standard", "vivid", "smooth"};
    private static final String[] LABELS = {"Standardowy", "Żywy", "Miękki"};
    private static final String[] SUMMARIES = {
        "Domyślny; pięć stopni kontrastu i nasycenia",
        "Głębokie cienie i mocne kolory; bez regulacji",
        "Mocniejsze cienie i umiarkowane kolory; bez regulacji",
    };
    private static final Choice MODE = new Choice("Tryb filmu", "master_look_leica_m240", LEICA_M240_IDS, LABELS, SUMMARIES, ALWAYS);
    private static final Choice WB = new Choice(
        "Balans bieli",
        "master_m240_wb",
        new String[] {"frame", "preset", "auto", "kelvin"},
        new String[] {"Pomiar telefonu", "Preset WB", "Pomiar M240", "Ręczny WB"},
        new String[] {
            "Zachowuje punkt bieli zmierzony przez telefon",
            "Światło dzienne, pochmurno, cień, żarówka, świetlówka, lampa błyskowa",
            "Używa algorytmu AWB aparatu Leica M240",
            "2000–13100 K",
        },
        ALWAYS);
    private static final Choice WB_PRESET = new Choice(
        "Preset balansu bieli",
        "master_m240_wb_preset",
        new String[] {"daylight", "cloudy", "shade", "tungsten", "fluorescent_warm", "fluorescent_cool", "flash"},
        new String[] {"Światło dzienne", "Pochmurno", "Cień", "Żarówka", "Ciepła świetlówka", "Zimna świetlówka", "Lampa błyskowa"},
        new String[] {
            "Około 5020 K",
            "Około 5550 K",
            "Około 6300 K",
            "Około 3040 K",
            "Usuwa zielone zabarwienie",
            "Mocno usuwa zielone zabarwienie",
            "Około 6110 K",
        },
        selections -> "preset".equals(WB.id(selections)));
    private static final Choice ENHANCE = new Choice(
        "Wzmocnienie",
        "master_m240_enhance",
        new String[] {"off", "soft", "gamut"},
        new String[] {"Wyłączone", "Miękkie ograniczenie świateł", "Szerszy gamut"},
        new String[] {"Przepełnione kolory i światła są odcinane", "Płynnie wygasza przepełnione kolory i światła bez zmiany reszty",
            "Zachowuje kolory spoza sRGB w przestrzeni P3"},
        ALWAYS);
    // The camera's menu steps, low .. high, stored -2 .. 2 (0 = the middle). Only Standard has them: Vivid and Smooth use one fixed
    // tone and saturation curve in the firmware.
    private static final Param WB_KELVIN = LeicaWb.kelvinParam("master_m240_wb_kelvin");
    private static final Param[] PARAMS = {
        new Param("contrast", "master_m240_contrast", "Kontrast", "", 1, -2, 2, 0, "", 1),
        new Param("saturation", "master_m240_saturation", "Nasycenie barw", "", 1, -2, 2, 0, "", 1),
    };
    private static final Param[] ALL_PARAMS = LeicaWb.concat(PARAMS, WB_KELVIN);

    LeicaM240Style() {
        super(17, "M240-P", "Tryb filmu Leica M (Typ 240)");
    }

    @Override public Choice[] choices() {
        return new Choice[] {MODE, WB, WB_PRESET, ENHANCE};
    }

    @Override public java.util.Map<String, Float> settings(IntLookup selections) {
        java.util.Map<String, Float> out = new java.util.HashMap<>();
        LeicaWb.putSettings(out, selections, WB, WB_PRESET, WB_KELVIN);
        int enhance = ENHANCE.indexOf(selections);
        if (enhance > 0) out.put("enhance", (float) enhance);
        return out;
    }

    @Override public Param[] allParams() {
        return ALL_PARAMS;
    }

    @Override public Param[] params(IntLookup selections) {
        Param[] base = MODE.id(selections).equals("standard") ? PARAMS : NO_PARAMS;
        return LeicaWb.withKelvin(base, selections, WB, WB_KELVIN);
    }

    @Override public String lookId(IntLookup selections) {
        return "leica_m240_" + MODE.id(selections);
    }
}
