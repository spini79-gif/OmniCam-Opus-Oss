package local.jiege.settings;

/** Adobe Camera Matching Sony Creative Look presets (native style "adobe"; looks/adobe_sony_<id>.bin). */
final class AdobeSonyStyle extends MasterStyle {
    static final String[] ADOBE_SONY_IDS = {
        "st", "vv", "vv2", "fl", "in", "sh", "nt", "pt", "bw",
    };
    static final String[] ADOBE_SONY_LABELS = {
        "ST (Standardowy)", "VV (Żywy)", "VV2 (Żywy 2)", "FL (Filmowy)", "IN (Natychmiastowy)",
        "SH (Miękki)", "NT (Neutralny)", "PT (Portret)", "BW (Czerń i biel)",
    };
    private static final Choice STYLE = new Choice("Wygląd twórczy Sony", "master_look_adobe_sony", ADOBE_SONY_IDS, ADOBE_SONY_LABELS, null, ALWAYS);

    AdobeSonyStyle() {
        super(15, "Sony", "Profile Sony Creative Look z Adobe Camera Raw");
    }

    @Override public Choice[] choices() {
        return new Choice[] {STYLE};
    }

    @Override public String lookId(IntLookup selections) {
        return "adobe_sony_" + STYLE.id(selections);
    }
}
``` [0.1.10]

<FollowUp>
Wrzuć ostatnie dwa pliki: **`AdobeNikonStyle.java`** i **`DarktableStyle.java`**.
</FollowUp>
