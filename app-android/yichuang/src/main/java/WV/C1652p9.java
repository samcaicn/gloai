package WV;

import org.chromium.base.Callback;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1652p9 implements Callback {
    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        final Boolean bool = (Boolean) obj;
        ThreadUtils.d(new Runnable() { // from class: WV.q9
            @Override // java.lang.Runnable
            public final void run() {
                J.N.VZ(2, bool.booleanValue());
            }
        });
    }
}
