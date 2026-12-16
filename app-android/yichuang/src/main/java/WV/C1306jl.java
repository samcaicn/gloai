package WV;

import android.text.Editable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1306jl extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile C1306jl b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new C1605oQ(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
