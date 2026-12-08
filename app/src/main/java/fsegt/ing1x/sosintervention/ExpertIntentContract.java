package fsegt.ing1x.sosintervention;

/**
 * Shared keys used to pass expert information from MainActivity to DetailActivity.
 * Keep these names stable so the two screens can be developed on separate branches.
 */
public final class ExpertIntentContract {
    public static final String EXTRA_NOM = "RM_EXPERT_NOM";
    public static final String EXTRA_SPECIALITE = "RM_EXPERT_SPECIALITE";
    public static final String EXTRA_TARIF = "RM_EXPERT_TARIF";
    public static final String EXTRA_TELEPHONE = "RM_EXPERT_TELEPHONE";
    public static final String EXTRA_EMAIL = "RM_EXPERT_EMAIL";
    public static final String EXTRA_LATITUDE = "RM_EXPERT_LATITUDE";
    public static final String EXTRA_LONGITUDE = "RM_EXPERT_LONGITUDE";
    public static final String EXTRA_DISPONIBLE = "RM_EXPERT_DISPONIBLE";
    public static final String EXTRA_ICONE = "RM_EXPERT_ICONE";
    public static final String EXTRA_POSITION = "RM_EXPERT_POSITION";
    public static final String EXTRA_TOTAL = "RM_EXPERT_TOTAL";

    private ExpertIntentContract() {
        // Utility class.
    }
}
