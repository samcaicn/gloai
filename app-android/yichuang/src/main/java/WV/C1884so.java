package WV;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.so, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1884so {
    public final HashMap a = new HashMap();

    public C1884so(C1693po[] c1693poArr) {
        for (C1693po c1693po : c1693poArr) {
            this.a.put(c1693po.a, c1693po);
        }
    }

    public final void a(Map map) {
        List arrayList;
        List arrayList2;
        String str;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        if (C0109Ef.d.c("enable-features")) {
            arrayList = Arrays.asList(C0109Ef.d.b("enable-features").split(","));
        } else {
            arrayList = new ArrayList();
        }
        hashSet.addAll(arrayList);
        if (C0109Ef.d.c("disable-features")) {
            arrayList2 = Arrays.asList(C0109Ef.d.b("disable-features").split(","));
        } else {
            arrayList2 = new ArrayList();
        }
        hashSet2.addAll(arrayList2);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            HashMap hashMap = this.a;
            if (hashMap.containsKey(str2)) {
                C1693po c1693po = (C1693po) hashMap.get(str2);
                boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
                boolean z = c1693po.d;
                String str3 = c1693po.a;
                if (z) {
                    if (booleanValue) {
                        hashSet.add(str3);
                        hashSet2.remove(str3);
                    } else {
                        hashSet.remove(str3);
                        hashSet2.add(str3);
                    }
                } else if (booleanValue && (str = c1693po.c) != null) {
                    C0109Ef.d.a(str3, str);
                } else if (booleanValue) {
                    C0109Ef.d.a(str3, null);
                } else {
                    C0109Ef.d.e(str3);
                }
            } else {
                throw new RuntimeException(AbstractC1915tH.a("Unable to find flag '", str2, "' in the list."));
            }
        }
        ArrayList arrayList3 = new ArrayList(hashSet);
        if (arrayList3.isEmpty()) {
            C0109Ef.d.e("enable-features");
        } else {
            C0109Ef.d.a("enable-features", TextUtils.join(",", arrayList3));
        }
        ArrayList arrayList4 = new ArrayList(hashSet2);
        if (arrayList4.isEmpty()) {
            C0109Ef.d.e("disable-features");
        } else {
            C0109Ef.d.a("disable-features", TextUtils.join(",", arrayList4));
        }
    }
}
