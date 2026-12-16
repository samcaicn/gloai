package WV;

import org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0907dZ implements AccessibilityDelegate$AccessibilityCoordinates {
    public final /* synthetic */ C0971eZ a;

    public C0907dZ(C0971eZ c0971eZ) {
        this.a = c0971eZ;
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final int a() {
        WK g = g();
        return (int) Math.ceil(g.a(g.f));
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final float b() {
        return g().a;
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final int c() {
        WK g = g();
        return (int) Math.ceil(g.a(g.e));
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final float d() {
        return g().k;
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final float e(float f) {
        return g().a(f);
    }

    @Override // org.chromium.content.browser.accessibility.AccessibilityDelegate$AccessibilityCoordinates
    public final float f() {
        return g().b;
    }

    public final WK g() {
        return this.a.a.h;
    }
}
