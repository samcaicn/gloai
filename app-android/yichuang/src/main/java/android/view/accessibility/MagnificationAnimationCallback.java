package android.view.accessibility;

import android.view.MagnificationSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface MagnificationAnimationCallback {
    public static final MagnificationAnimationCallback STUB_ANIMATION_CALLBACK = new MagnificationAnimationCallback() { // from class: android.view.accessibility.MagnificationAnimationCallback$$ExternalSyntheticLambda0
        @Override // android.view.accessibility.MagnificationAnimationCallback
        public final void onResult(boolean z) {
            MagnificationAnimationCallback.lambda$static$0(z);
        }
    };

    void onResult(boolean z);

    static /* synthetic */ void lambda$static$0(boolean success) {
    }

    default void onResult(boolean success, MagnificationSpec lastSpecSent) {
        onResult(success);
    }
}
