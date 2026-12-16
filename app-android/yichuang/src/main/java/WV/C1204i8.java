package WV;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1204i8 {
    public static final int[] e = {0, 1, 2};
    public final Map b;
    public final B7 a = new B7();
    public int c = 2;
    public Map d = Collections.EMPTY_MAP;

    public C1204i8() {
        HashMap hashMap = new HashMap();
        int[] iArr = e;
        for (int i = 0; i < 3; i++) {
            hashMap.put(Integer.valueOf(iArr[i]), new B7());
        }
        this.b = Collections.unmodifiableMap(hashMap);
    }

    public final int a(Uri uri) {
        boolean ZJO;
        int[] iArr = e;
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            B7 b7 = (B7) this.b.get(Integer.valueOf(i2));
            synchronized (b7.a) {
                try {
                    long j = b7.b;
                    if (j != 0) {
                        ZJO = J.N.ZJO(1, j, uri.toString());
                    } else {
                        throw new IllegalStateException("AwContentsOriginMatcher did not have access to native implementation. Ensure you don't call this method after cleanup.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (ZJO) {
                return i2;
            }
        }
        return this.c;
    }

    public final void b(int i, HashMap hashMap) {
        this.c = i;
        String[] a = this.a.a(new ArrayList(hashMap.keySet()));
        if (a.length <= 0) {
            this.d = hashMap;
            HashMap hashMap2 = new HashMap();
            int[] iArr = e;
            for (int i2 = 0; i2 < 3; i2++) {
                hashMap2.put(Integer.valueOf(iArr[i2]), new ArrayList());
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ((List) hashMap2.get(entry.getValue())).add((String) entry.getKey());
            }
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = iArr[i3];
                ((B7) this.b.get(Integer.valueOf(i4))).a((List) hashMap2.get(Integer.valueOf(i4)));
            }
            return;
        }
        throw new IllegalArgumentException(AbstractC0247Jn.a("Badly formed rules: ", Arrays.toString(a)));
    }
}
