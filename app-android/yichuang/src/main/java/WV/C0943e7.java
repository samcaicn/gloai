package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.e7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0943e7 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public final String e;
    public final HashMap f;

    public C0943e7(String str, boolean z, boolean z2, String str2, HashMap hashMap) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.e = str2;
        this.f = hashMap;
    }

    public C0943e7(String str, boolean z, boolean z2, String str2, String[] strArr, String[] strArr2) {
        this(str, z, z2, str2, new HashMap(strArr2.length));
        for (int i = 0; i < strArr.length; i++) {
            this.f.put(strArr[i], strArr2[i]);
        }
    }
}
