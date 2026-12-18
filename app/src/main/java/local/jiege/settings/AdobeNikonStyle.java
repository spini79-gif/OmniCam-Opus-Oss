package local.jiege.settings;

/** Adobe Camera Matching Nikon Z 8 Picture Controls and Creative Picture Controls (native style "adobe"; looks/adobe_nikon_<id>.bin). */
final class AdobeNikonStyle extends MasterStyle {
    static final String[] ADOBE_NIKON_IDS = {
        "standard", "neutral", "vivid", "portrait", "rich_tone_portrait", "landscape", "flat",
        "bleach", "blue", "denim", "dramatic", "dream", "melancholic", "morning", "pink", "pop", "pure", "red",
        "sepia", "silence", "somber", "sunday", "toy",
    };
    static final String[] ADOBE_NIKON_LABELS = {
        "Standard (Standardowy)", "Neutral (Neutralny)", "Vivid (Żywy)", "Portrait (Portret)", "Rich Tone Portrait (Bogaty portret)",
        "Landscape (Krajobraz)", "Flat (Płaski)",
        "Bleach (Wybielony)", "Blue (Niebieski)", "Denim (Dżinsowy)", "Dramatic (Dramatyczny)", "Dream (Marzycielski)", "Melancholic (Melancholijny)",
        "Morning (Poranny)", "Pink (Różowy)", "Pop (Pop)", "Pure (Czysty)", "Red (Czerwony)",
        "Sepia (Sepia)", "Silence (Cisza)", "Somber (Posępny)", "Sunday (Niedziela)", "Toy (Zabawkowy)",
    };
    private static final Choice STYLE = new Choice("Nikon Picture Control", "master_look_adobe_nikon", ADOBE_NIKON_IDS, ADOBE_NIKON_LABELS, null, ALWAYS);

    AdobeNikonStyle() {
        super(16, "Nikon", "Profile Nikon Z 8 Picture Control oraz Creative Picture Control z Adobe Camera Raw");
    }

    @Override public Choice[] choices() {
        return new Choice[] {STYLE};
    }

    @Override public String lookId(IntLookup selections) {
        return "adobe_nikon_" + STYLE.id(selections);
    }
}
