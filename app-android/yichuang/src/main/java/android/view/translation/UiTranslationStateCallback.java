package android.view.translation;

import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface UiTranslationStateCallback {
    void onFinished();

    void onPaused();

    @Deprecated
    default void onStarted(String sourceLocale, String targetLocale) {
    }

    default void onStarted(ULocale sourceLocale, ULocale targetLocale) {
        onStarted(sourceLocale.getLanguage(), targetLocale.getLanguage());
    }

    default void onStarted(ULocale sourceLocale, ULocale targetLocale, String packageName) {
        onStarted(sourceLocale, targetLocale);
    }

    default void onPaused(String packageName) {
        onPaused();
    }

    default void onResumed(ULocale sourceLocale, ULocale targetLocale) {
    }

    default void onResumed(ULocale sourceLocale, ULocale targetLocale, String packageName) {
        onResumed(sourceLocale, targetLocale);
    }

    default void onFinished(String packageName) {
        onFinished();
    }
}
