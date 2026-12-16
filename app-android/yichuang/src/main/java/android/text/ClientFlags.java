package android.text;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ClientFlags {
    public static boolean noBreakNoHyphenationSpan() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.no_break_no_hyphenation_span");
    }

    public static boolean phraseStrictFallback() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.phrase_strict_fallback");
    }

    public static boolean useBoundsForWidth() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.use_bounds_for_width");
    }

    public static boolean fixLineHeightForLocale() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.fix_line_height_for_locale");
    }

    public static boolean icuBidiMigration() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.icu_bidi_migration");
    }

    public static boolean fixMisalignedContextMenu() {
        return TextFlags.isFeatureEnabled("com.android.text.flags.fix_misaligned_context_menu");
    }
}
