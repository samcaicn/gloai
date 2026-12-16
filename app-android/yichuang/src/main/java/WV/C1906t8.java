package WV;

import android.net.ConnectivityManager;
import java.util.Random;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.t8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1906t8 {
    public final ConnectivityManager a;
    public boolean b;
    public final C1842s8 c;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.s8, java.lang.Object] */
    public C1906t8() {
        ?? obj = new Object();
        obj.a = new Random();
        this.a = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
        this.c = obj;
    }
}
