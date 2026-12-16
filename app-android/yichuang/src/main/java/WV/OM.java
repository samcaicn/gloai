package WV;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class OM implements WM {
    public final /* synthetic */ PM a;

    public /* synthetic */ OM(PM pm) {
        this.a = pm;
    }

    @Override // WV.WM
    public final Bundle a() {
        Map map;
        C1532nH[] c1532nHArr;
        PM pm = this.a;
        LinkedHashMap linkedHashMap = pm.d;
        int size = linkedHashMap.size();
        Map map2 = C0063Cl.a;
        if (size != 0) {
            if (size != 1) {
                map = new LinkedHashMap(linkedHashMap);
            } else {
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                map = Collections.singletonMap(entry.getKey(), entry.getValue());
            }
        } else {
            map = map2;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            String str = (String) entry2.getKey();
            C1223iR c1223iR = (C1223iR) ((InterfaceC1210iE) entry2.getValue());
            c1223iR.getClass();
            VS vs = AbstractC0888dG.a;
            Object obj = C1223iR.b.get(c1223iR);
            if (obj == vs) {
                obj = null;
            }
            pm.a(obj, str);
        }
        LinkedHashMap linkedHashMap2 = pm.b;
        int size2 = linkedHashMap2.size();
        if (size2 != 0) {
            if (size2 != 1) {
                map2 = new LinkedHashMap(linkedHashMap2);
            } else {
                Map.Entry entry3 = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                map2 = Collections.singletonMap(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : map2.entrySet()) {
            pm.a(((WM) entry4.getValue()).a(), (String) entry4.getKey());
        }
        LinkedHashMap linkedHashMap3 = pm.a;
        if (linkedHashMap3.isEmpty()) {
            c1532nHArr = new C1532nH[0];
        } else {
            ArrayList arrayList = new ArrayList(linkedHashMap3.size());
            for (Map.Entry entry5 : linkedHashMap3.entrySet()) {
                arrayList.add(new C1532nH((String) entry5.getKey(), entry5.getValue()));
            }
            c1532nHArr = (C1532nH[]) arrayList.toArray(new C1532nH[0]);
        }
        return AbstractC0572Wb.a((C1532nH[]) Arrays.copyOf(c1532nHArr, c1532nHArr.length));
    }
}
