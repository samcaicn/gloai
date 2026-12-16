package com.ss.android.a.a.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* compiled from: BasicHeaderValueParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements g {
    public static final c a = new c();
    private static final char[] b = {';', ','};

    public static final com.ss.android.a.a.c[] a(String str, g gVar) throws com.ss.android.a.a.e {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        if (str == null) {
            throw new IllegalArgumentException("Value to parse may not be null");
        }
        if (gVar2 == null) {
            gVar2 = a;
        }
        com.ss.android.a.a.e.b bVar = new com.ss.android.a.a.e.b(str.length());
        bVar.a(str);
        return gVar2.a(bVar, new h(0, str.length()));
    }

    @Override // com.ss.android.a.a.b.g
    public com.ss.android.a.a.c[] a(com.ss.android.a.a.e.b bVar, h hVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (hVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        ArrayList arrayList = new ArrayList();
        while (!hVar.c()) {
            com.ss.android.a.a.c b2 = b(bVar, hVar);
            if (b2.a().length() != 0 || b2.b() != null) {
                arrayList.add(b2);
            }
        }
        return (com.ss.android.a.a.c[]) arrayList.toArray(new com.ss.android.a.a.c[arrayList.size()]);
    }

    public com.ss.android.a.a.c b(com.ss.android.a.a.e.b bVar, h hVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (hVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        com.ss.android.a.a.d d2 = d(bVar, hVar);
        com.ss.android.a.a.d[] dVarArr = null;
        if (!hVar.c() && bVar.a(hVar.b() - 1) != ',') {
            dVarArr = c(bVar, hVar);
        }
        return a(d2.a(), d2.b(), dVarArr);
    }

    public com.ss.android.a.a.c a(String str, String str2, com.ss.android.a.a.d[] dVarArr) {
        return new b(str, str2, dVarArr);
    }

    public com.ss.android.a.a.d[] c(com.ss.android.a.a.e.b bVar, h hVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (hVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        int b2 = hVar.b();
        int a2 = hVar.a();
        while (b2 < a2 && com.ss.android.a.a.d.a.a(bVar.a(b2))) {
            b2++;
        }
        hVar.a(b2);
        if (hVar.c()) {
            return new com.ss.android.a.a.d[0];
        }
        ArrayList arrayList = new ArrayList();
        while (!hVar.c()) {
            arrayList.add(d(bVar, hVar));
            if (bVar.a(hVar.b() - 1) == ',') {
                break;
            }
        }
        return (com.ss.android.a.a.d[]) arrayList.toArray(new com.ss.android.a.a.d[arrayList.size()]);
    }

    public com.ss.android.a.a.d d(com.ss.android.a.a.e.b bVar, h hVar) {
        return a(bVar, hVar, b);
    }

    private static boolean a(char c, char[] cArr) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c == c2) {
                    return true;
                }
            }
        }
        return false;
    }

    public com.ss.android.a.a.d a(com.ss.android.a.a.e.b bVar, h hVar, char[] cArr) {
        boolean z;
        boolean z2;
        String b2;
        char a2;
        if (bVar == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        if (hVar == null) {
            throw new IllegalArgumentException("Parser cursor may not be null");
        }
        int b3 = hVar.b();
        int b4 = hVar.b();
        int a3 = hVar.a();
        while (true) {
            z = true;
            if (b3 >= a3 || (a2 = bVar.a(b3)) == '=') {
                break;
            }
            if (a(a2, cArr)) {
                z2 = true;
                break;
            }
            b3++;
        }
        z2 = false;
        if (b3 == a3) {
            b2 = bVar.b(b4, a3);
            z2 = true;
        } else {
            b2 = bVar.b(b4, b3);
            b3++;
        }
        if (z2) {
            hVar.a(b3);
            return a(b2, (String) null);
        }
        int i = b3;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i >= a3) {
                z = z2;
                break;
            }
            char a4 = bVar.a(i);
            if (a4 == '\"' && !z3) {
                z4 = !z4;
            }
            if (!z4 && !z3 && a(a4, cArr)) {
                break;
            }
            z3 = !z3 && z4 && a4 == '\\';
            i++;
        }
        while (b3 < i && com.ss.android.a.a.d.a.a(bVar.a(b3))) {
            b3++;
        }
        int i2 = i;
        while (i2 > b3 && com.ss.android.a.a.d.a.a(bVar.a(i2 - 1))) {
            i2--;
        }
        if (i2 - b3 >= 2 && bVar.a(b3) == '\"' && bVar.a(i2 - 1) == '\"') {
            b3++;
            i2--;
        }
        String a5 = bVar.a(b3, i2);
        if (z) {
            i++;
        }
        hVar.a(i);
        return a(b2, a5);
    }

    public com.ss.android.a.a.d a(String str, String str2) {
        return new e(str, str2);
    }
}
