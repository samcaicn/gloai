package WV;

import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0910dc {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f = new ArrayList(1);

    public C0910dc(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final synchronized boolean a(int i) {
        if (this.f.size() >= 256) {
            return false;
        }
        this.f.add(Integer.valueOf(i));
        return true;
    }
}
