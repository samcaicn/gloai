package WV;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ef, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0109Ef {
    public static C0109Ef d;
    public HashMap a;
    public ArrayList b;
    public int c;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Ef, java.lang.Object] */
    public static void d(String[] strArr) {
        String str;
        String str2;
        ?? obj = new Object();
        obj.a = new HashMap();
        ArrayList arrayList = new ArrayList();
        obj.b = arrayList;
        obj.c = 1;
        if (strArr != null && strArr.length != 0 && (str = strArr[0]) != null) {
            arrayList.add(str);
            int i = 1;
            boolean z = true;
            for (String str3 : strArr) {
                if (i > 0) {
                    i--;
                } else {
                    if (str3.equals("--")) {
                        z = false;
                    }
                    if (z && str3.startsWith("--")) {
                        String[] split = str3.split("=", 2);
                        if (split.length > 1) {
                            str2 = split[1];
                        } else {
                            str2 = null;
                        }
                        obj.a(split[0].substring(2), str2);
                    } else {
                        obj.b.add(str3);
                    }
                }
            }
        } else {
            arrayList.add("");
        }
        d = obj;
    }

    public final void a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            J.N.VOO(3, str, str2);
            return;
        }
        this.a.put(str, str2);
        String str3 = "--" + str;
        if (!str2.isEmpty()) {
            str3 = AbstractC1960u.b(str3, "=", str2);
        }
        int i = this.c;
        this.c = i + 1;
        arrayList.add(i, str3);
    }

    public final String b(String str) {
        String str2;
        HashMap hashMap = this.a;
        if (hashMap == null) {
            str2 = (String) J.N.OO(3, str);
        } else {
            str2 = (String) hashMap.get(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    public final boolean c(String str) {
        HashMap hashMap = this.a;
        if (hashMap == null) {
            return J.N.ZO(4, str);
        }
        return hashMap.containsKey(str);
    }

    public final void e(String str) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            J.N.VO(4, str);
            return;
        }
        this.a.remove(str);
        String str2 = "--" + str;
        for (int i = this.c - 1; i > 0; i--) {
            if (!((String) arrayList.get(i)).equals(str2)) {
                if (!((String) arrayList.get(i)).startsWith(str2 + "=")) {
                }
            }
            this.c--;
            arrayList.remove(i);
        }
    }
}
