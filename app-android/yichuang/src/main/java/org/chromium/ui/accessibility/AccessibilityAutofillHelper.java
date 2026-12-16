package org.chromium.ui.accessibility;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AccessibilityAutofillHelper {
    public static boolean shouldExposePasswordText() {
        boolean z;
        if (!AccessibilityState.k) {
            z = AccessibilityState.a().isEnabled();
        } else {
            z = AccessibilityState.j.d;
        }
        if (!z) {
            return true;
        }
        if (!AccessibilityState.k) {
            AccessibilityState.e();
        }
        return AccessibilityState.j.g;
    }

    public static boolean shouldRespectDisplayedPasswordText() {
        boolean z;
        if (!AccessibilityState.k) {
            z = AccessibilityState.a().isEnabled();
        } else {
            z = AccessibilityState.j.d;
        }
        if (!z) {
            return false;
        }
        return true;
    }
}
