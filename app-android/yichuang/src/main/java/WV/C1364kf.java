package WV;

import org.chromium.base.Callback;
import org.chromium.components.embedder_support.delegate.ColorPickerBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1364kf implements Callback {
    public final /* synthetic */ ColorPickerBridge a;

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        int intValue = ((Integer) obj).intValue();
        ColorPickerBridge colorPickerBridge = this.a;
        J.N.VIJO(5, intValue, colorPickerBridge.a, colorPickerBridge);
    }
}
