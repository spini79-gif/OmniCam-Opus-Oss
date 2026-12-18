package local.jiege.settings;

/** Adobe Camera Matching Sigma fp presets (native style "adobe"; looks/adobe_sigma_<id>.bin). */
final class AdobeSigmaStyle extends MasterStyle {
    static final String[] ADOBE_SIGMA_IDS = {
        "teal_orange", "cinema", "powder_blue", "fov_blue", "fov_yellow",
        "forest_green", "sunset_red", "warm_gold",
        "standard", "vivid", "neutral", "monochrome",
    };
    static final String[] ADOBE_SIGMA_LABELS = {
        "Teal and Orange (Cyjan–pomarańcz)", "Cinema (Kinowy)", "Powder Blue (Pudrowy błękit)", "FOV Classic Blue", "FOV Classic Yellow",
        "Forest Green (Leśna zieleń)", "Sunset Red (Czerwień zachodu)", "Warm Gold (Ciepłe złoto)",
        "Standard (Standardowy)", "Vivid (Żywy)", "Neutral (Neutralny)", "Monochrome (Czerń i biel)",
    };
    private static final Choice STYLE = new Choice("Kolory Sigma", "master_look_adobe_sigma", ADOBE_SIGMA_IDS, ADOBE_SIGMA_LABELS, null, ALWAYS);

    AdobeSigmaStyle() {
        super(13, "Sigma", "Profile filmowe i Foveon dla Sigma fp z Adobe Camera Raw");
    }

    @Override public Choice[] choices() {
        return new Choice[] {STYLE};
    }

    @Override public String lookId(IntLookup selections) {
        return "adobe_sigma_" + STYLE.id(selections);
    }
}
