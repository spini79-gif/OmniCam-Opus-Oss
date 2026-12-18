package local.jiege.settings;

/** The scene front stage followed by a plain transfer curve (native style "basic"). */
final class BasicStyle extends MasterStyle {
    static final String[] BASIC_IDS = {"standard", "passthrough", "rec709", "gamma"};
    private static final Choice CURVE = new Choice("Krzywa przenoszenia", "master_look_basic", BASIC_IDS,
        new String[] {"Standardowa", "Bezpośrednia", "Rec.709", "Gamma"},
        new String[] {
            "Domyślna tonalność Adobe ACR3 z zachowaniem proporcji barw",
            "Tylko konwersja liniowa do ekranu, bez kompresji tonów",
            "Gamma wideo Rec.709, głębsze cienie",
            "Czysta krzywa potęgowa, domyślnie 2,4",
        }, ALWAYS);
    private static final Param[] GAMMA = {new Param("gamma", "master_basic_gamma", "Wartość Gamma", "", 100, 100, 400, 240)};

    BasicStyle() {
        super(10, "Podstawowy", "Po kalibracji Adobe Standard nakłada wyłącznie krzywą przenoszenia");
    }

    @Override public Choice[] choices() {
        return new Choice[] {CURVE};
    }

    @Override public Param[] allParams() {
        return GAMMA;
    }

    @Override public String lookId(IntLookup selections) {
        return "basic_" + CURVE.id(selections);
    }

    @Override public Param[] params(IntLookup selections) {
        return "basic_gamma".equals(lookId(selections)) ? GAMMA : NO_PARAMS;
    }
}
