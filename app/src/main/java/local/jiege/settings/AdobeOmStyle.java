package local.jiege.settings;

/** Adobe Camera Matching OM System OM-1 Mark II presets (native style "adobe"; looks/adobe_om_<id>.bin). */
final class AdobeOmStyle extends MasterStyle {
    static final String[] ADOBE_OM_IDS = {
        "natural", "vivid", "muted", "portrait",
        "monotone", "monotone_or", "monotone_r", "monotone_g",
    };
    static final String[] ADOBE_OM_LABELS = {
        "Natural (Naturalny)", "Vivid (Żywy)", "Muted (Stonowany)", "Portrait (Portret)",
        "Monotone (Monochrom)", "Monochrom + filtr Or", "Monochrom + filtr R", "Monochrom + filtr G",
    };
    private static final Choice STYLE = new Choice("Kolory OM System", "master_look_adobe_om", ADOBE_OM_IDS, ADOBE_OM_LABELS, null, ALWAYS);

    AdobeOmStyle() {
        super(14, "OM System", "Profile barwne OM System OM-1 II z Adobe Camera Raw");
    }

    @Override public Choice[] choices() {
        return new Choice[] {STYLE};
    }

    @Override public String lookId(IntLookup selections) {
        return "adobe_om_" + STYLE.id(selections);
    }
}
