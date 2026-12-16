package WV;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2028v2 {
    public static C2028v2 d;
    public final String a;
    public final String b;
    public final Boolean c;

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2028v2(java.util.Map r7) {
        /*
            r6 = this;
            r6.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        Lb:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r2.getClass()
            java.lang.String r3 = "AndroidXProcessGlobalConfig map does not have right type of value for key: "
            r4 = -1
            int r5 = r2.hashCode()
            switch(r5) {
                case -1180172936: goto L50;
                case -1120003764: goto L45;
                case -631251708: goto L3a;
                case 1915616800: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L5a
        L2f:
            java.lang.String r5 = "CONFIGURE_PARTITIONED_COOKIES"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L38
            goto L5a
        L38:
            r4 = 3
            goto L5a
        L3a:
            java.lang.String r5 = "CACHE_DIRECTORY_BASE_PATH"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L43
            goto L5a
        L43:
            r4 = 2
            goto L5a
        L45:
            java.lang.String r5 = "DATA_DIRECTORY_BASE_PATH"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L4e
            goto L5a
        L4e:
            r4 = 1
            goto L5a
        L50:
            java.lang.String r5 = "DATA_DIRECTORY_SUFFIX"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L59
            goto L5a
        L59:
            r4 = 0
        L5a:
            switch(r4) {
                case 0: goto Lbc;
                case 1: goto La2;
                case 2: goto L88;
                case 3: goto L6f;
                default: goto L5d;
            }
        L5d:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Object r7 = r0.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "AndroidXProcessGlobalConfig map contains unknown key: "
            java.lang.String r7 = WV.AbstractC0247Jn.a(r0, r7)
            r6.<init>(r7)
            throw r6
        L6f:
            boolean r2 = r1 instanceof java.lang.Boolean
            if (r2 == 0) goto L78
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r6.c = r1
            goto Lb
        L78:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Object r7 = r0.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = WV.AbstractC0247Jn.a(r3, r7)
            r6.<init>(r7)
            throw r6
        L88:
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L92
            java.lang.String r1 = (java.lang.String) r1
            r6.b = r1
            goto Lb
        L92:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Object r7 = r0.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = WV.AbstractC0247Jn.a(r3, r7)
            r6.<init>(r7)
            throw r6
        La2:
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto Lac
            java.lang.String r1 = (java.lang.String) r1
            r6.a = r1
            goto Lb
        Lac:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Object r7 = r0.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = WV.AbstractC0247Jn.a(r3, r7)
            r6.<init>(r7)
            throw r6
        Lbc:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.Object r7 = r0.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "AndroidXProcessGlobalConfig map should not have value set for key: "
            java.lang.String r1 = " in SDK version >= 28"
            java.lang.String r7 = WV.AbstractC1915tH.a(r0, r7, r1)
            r6.<init>(r7)
            throw r6
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C2028v2.<init>(java.util.Map):void");
    }

    public static void a(ClassLoader classLoader) {
        HashMap hashMap = null;
        try {
            Field declaredField = Class.forName("androidx.webkit.ProcessGlobalConfig", true, classLoader).getDeclaredField("sProcessGlobalConfig");
            declaredField.setAccessible(true);
            hashMap = (HashMap) ((AtomicReference) declaredField.get(null)).get();
        } catch (Exception unused) {
        }
        if (hashMap == null) {
            d = new C2028v2(Collections.EMPTY_MAP);
        } else {
            d = new C2028v2(hashMap);
        }
    }
}
