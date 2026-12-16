package android.text;

import android.app.AppGlobals;
import com.android.text.flags.Flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class TextFlags {
    public static final String ENABLE_NEW_CONTEXT_MENU = "TextEditing__enable_new_context_menu";
    public static final boolean ENABLE_NEW_CONTEXT_MENU_DEFAULT = true;
    public static final String KEY_ENABLE_NEW_CONTEXT_MENU = "text__enable_new_context_menu";
    public static final String NAMESPACE = "text";
    public static final String[] TEXT_ACONFIGS_FLAGS = {"com.android.text.flags.no_break_no_hyphenation_span", "com.android.text.flags.phrase_strict_fallback", "com.android.text.flags.use_bounds_for_width", "com.android.text.flags.fix_line_height_for_locale", "com.android.text.flags.icu_bidi_migration", "com.android.text.flags.fix_misaligned_context_menu"};
    public static final boolean[] TEXT_ACONFIG_DEFAULT_VALUE = {Flags.noBreakNoHyphenationSpan(), Flags.phraseStrictFallback(), Flags.useBoundsForWidth(), Flags.fixLineHeightForLocale(), Flags.icuBidiMigration(), Flags.fixMisalignedContextMenu()};

    public static String getKeyForFlag(String flag) {
        return "text__" + flag;
    }

    public static boolean isFeatureEnabled(String flag) {
        return AppGlobals.getIntCoreSetting(getKeyForFlag(flag), 0) != 0;
    }
}
