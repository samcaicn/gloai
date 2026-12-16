package WV;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0604Xh extends AbstractC1455m4 {
    public final /* synthetic */ C0630Yh g;

    public C0604Xh(C0630Yh c0630Yh) {
        this.g = c0630Yh;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x00f3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [WV.n00, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [WV.dX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [WV.cX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, java.util.Comparator] */
    @Override // WV.AbstractC1455m4
    public final Object b() {
        char c;
        File b = AbstractC1416lT.b();
        if (!b.mkdir() && !b.isDirectory()) {
            b = null;
        }
        C0267Kh c0267Kh = new C0267Kh(b);
        File file = new File(c0267Kh.c(), "uploads.log");
        ?? obj = new Object();
        obj.a = file;
        ?? obj2 = new Object();
        obj2.a = c0267Kh;
        File file2 = new File(AbstractC1416lT.b(), "crash_logs");
        ?? obj3 = new Object();
        obj3.a = file2;
        AbstractC0318Mh[] abstractC0318MhArr = {obj, obj2, obj3};
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 3; i++) {
            arrayList2.addAll(abstractC0318MhArr[i].a());
        }
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj4 = arrayList2.get(i2);
            i2++;
            C0293Lh c0293Lh = (C0293Lh) obj4;
            boolean z = c0293Lh.f;
            String str = c0293Lh.b;
            if (z) {
                hashSet.add(str);
            } else {
                C0293Lh c0293Lh2 = (C0293Lh) hashMap.get(str);
                if (c0293Lh2 != null) {
                    c0293Lh = new C0293Lh(c0293Lh2, c0293Lh);
                }
                hashMap.put(c0293Lh.b, c0293Lh);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (!hashSet.contains(entry.getKey())) {
                arrayList3.add((C0293Lh) entry.getValue());
            }
        }
        Collections.sort(arrayList3, new Object());
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj5 = arrayList3.get(i3);
            i3++;
            C0293Lh c0293Lh3 = (C0293Lh) obj5;
            String str2 = (String) c0293Lh3.g.get("channel");
            if (str2 == null) {
                str2 = "default";
            }
            char c2 = 65535;
            switch (str2.hashCode()) {
                case -1367725928:
                    if (str2.equals("canary")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -892499141:
                    if (str2.equals("stable")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 99349:
                    if (str2.equals("dev")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 3020272:
                    if (str2.equals("beta")) {
                        c2 = 3;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    c = 1;
                    break;
                case 1:
                    c = 4;
                    break;
                case 2:
                    c = 2;
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    c = 3;
                    break;
                default:
                    c = 0;
                    break;
            }
            if (c == 0 || c == 4) {
                arrayList.add(c0293Lh3);
            }
        }
        if (arrayList.size() > 20) {
            return arrayList.subList(0, 20);
        }
        return arrayList;
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        C0630Yh c0630Yh = this.g;
        c0630Yh.a = (List) obj;
        c0630Yh.notifyDataSetChanged();
    }
}
