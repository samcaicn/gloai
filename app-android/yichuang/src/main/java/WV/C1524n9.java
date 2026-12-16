package WV;

import org.chromium.base.Callback;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.n9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1524n9 implements Callback {
    public final /* synthetic */ long a;

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        final Boolean bool = (Boolean) obj;
        final long j = this.a;
        ThreadUtils.d(new Runnable() { // from class: WV.o9
            @Override // java.lang.Runnable
            public final void run() {
                J.N.VJZ(7, j, bool.booleanValue());
            }
        });
    }
}
