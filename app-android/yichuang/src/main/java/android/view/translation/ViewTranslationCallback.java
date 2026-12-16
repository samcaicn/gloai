package android.view.translation;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ViewTranslationCallback {
    boolean onClearTranslation(View view);

    boolean onHideTranslation(View view);

    boolean onShowTranslation(View view);

    default void enableContentPadding() {
    }

    default void setAnimationDurationMillis(int durationMillis) {
    }
}
