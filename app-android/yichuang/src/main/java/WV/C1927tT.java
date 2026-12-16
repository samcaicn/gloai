package WV;

import com.google.android.gms.common.Feature;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1927tT {
    public boolean a;
    public Feature[] b;
    public int c;
    public Object d;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.tT] */
    public static C1927tT b() {
        ?? obj = new Object();
        obj.a = true;
        obj.c = 0;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.tT] */
    public C1927tT a() {
        boolean z;
        Feature[] featureArr = this.b;
        boolean z2 = this.a;
        int i = this.c;
        ?? obj = new Object();
        obj.d = this;
        obj.b = featureArr;
        if (featureArr != null && z2) {
            z = true;
        } else {
            z = false;
        }
        obj.a = z;
        obj.c = i;
        return obj;
    }
}
