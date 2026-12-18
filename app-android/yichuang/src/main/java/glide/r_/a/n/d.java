package glide.r_.a.n;

import android.text.TextUtils;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PendantSelConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static int A;
    public static int B;
    public static boolean C;
    public static String b;
    public static String c;
    public static boolean d;
    public static boolean e;

    /* renamed from: f, reason: collision with root package name */
    public static String f375f;
    public static boolean g;
    public static boolean h;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;
    public static List<PendantCustomEntity> a = new ArrayList();
    public static List<PendantCustomEntity> i = new ArrayList();
    public static Map<Long, String> j = new HashMap();
    public static int q = 0;
    public static boolean r = false;

    public static synchronized boolean a(PendantCustomEntity pendantCustomEntity) {
        synchronized (d.class) {
            if (!i.contains(pendantCustomEntity)) {
                if (!TextUtils.isEmpty(pendantCustomEntity.getTier())) {
                    return true;
                }
            }
            return false;
        }
    }

    public static synchronized boolean b(PendantCustomEntity pendantCustomEntity) {
        synchronized (d.class) {
            if (a.contains(pendantCustomEntity) || TextUtils.isEmpty(pendantCustomEntity.getTier())) {
                return false;
            }
            a.add(pendantCustomEntity);
            return true;
        }
    }

    public static void c() {
        i.clear();
        j.clear();
    }

    public static void d() {
        a.clear();
        c();
        d = false;
        f375f = "";
        m();
    }

    public static void e() {
        for (PendantCustomEntity pendantCustomEntity : g()) {
            if (!TextUtils.equals("T1", pendantCustomEntity.getTier())) {
                a.remove(pendantCustomEntity);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002c. Please report as an issue. */
    public static List<PendantCustomEntity> f() {
        ArrayList arrayList = new ArrayList();
        for (PendantCustomEntity pendantCustomEntity : g()) {
            if (!pendantCustomEntity.getIsFullScreen()) {
                String tier = pendantCustomEntity.getTier();
                tier.hashCode();
                char c2 = 65535;
                switch (tier.hashCode()) {
                    case 65:
                        if (tier.equals("A")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 66:
                        if (tier.equals("B")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 67:
                        if (tier.equals("C")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 85:
                        if (tier.equals("U")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 86:
                        if (tier.equals("V")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 87:
                        if (tier.equals("W")) {
                            c2 = 5;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        if (k) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (l) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (n) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (o) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (p) {
                            arrayList.add(pendantCustomEntity);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return arrayList;
    }

    public static List<PendantCustomEntity> g() {
        return new ArrayList(a);
    }

    public static PendantCustomEntity h(long j2) {
        for (PendantCustomEntity pendantCustomEntity : a) {
            if (pendantCustomEntity.getId().longValue() == j2) {
                return pendantCustomEntity;
            }
        }
        return null;
    }

    public static PendantCustomEntity i(String str) {
        for (PendantCustomEntity pendantCustomEntity : g()) {
            if (TextUtils.equals(str, pendantCustomEntity.getTier())) {
                return pendantCustomEntity;
            }
        }
        return null;
    }

    public static PendantCustomEntity j(String str) {
        for (PendantCustomEntity pendantCustomEntity : g()) {
            if (TextUtils.equals(str, pendantCustomEntity.getTier())) {
                return pendantCustomEntity;
            }
        }
        return null;
    }

    public static boolean k(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("_");
        if (split.length < 6) {
            return false;
        }
        for (String str3 : split) {
            String valueOf = String.valueOf(str3.charAt(0));
            String valueOf2 = String.valueOf(str3.charAt(1));
            if (TextUtils.equals(valueOf, str2)) {
                return TextUtils.equals("1", valueOf2);
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int l(String str) {
        char c2;
        str.hashCode();
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return w;
            case 1:
                return x;
            case 2:
                return y;
            case 3:
                return z;
            case 4:
                return A;
            case 5:
                return B;
            default:
                return -1;
        }
    }

    public static void m() {
        k = false;
        l = false;
        m = false;
        n = false;
        o = false;
        p = false;
    }

    public static void n() {
        w = -1;
        x = -1;
        y = -1;
        z = -1;
        A = -1;
        B = -1;
    }

    public static synchronized void o(PendantCustomEntity pendantCustomEntity) {
        synchronized (d.class) {
            i.remove(pendantCustomEntity);
            j.remove(pendantCustomEntity.getId());
        }
    }

    public static synchronized void p(PendantCustomEntity pendantCustomEntity) {
        synchronized (d.class) {
            a.remove(pendantCustomEntity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r3.equals("B") == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void q(java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.String r0 = "_"
            java.lang.String[] r7 = r7.split(r0)
            int r0 = r7.length
            r1 = 6
            if (r0 < r1) goto Lc6
            r0 = 0
            r1 = 0
        L13:
            int r2 = r7.length
            if (r1 >= r2) goto Lc6
            r2 = r7[r1]
            char r3 = r2.charAt(r0)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r4 = 1
            char r2 = r2.charAt(r4)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "tier:"
            r5.append(r6)
            r5.append(r3)
            java.lang.String r6 = ",follow:"
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "aaae"
            glide.w_.a.m.a.b(r6, r5)
            r3.hashCode()
            r5 = -1
            int r6 = r3.hashCode()
            switch(r6) {
                case 65: goto L89;
                case 66: goto L80;
                case 67: goto L75;
                case 85: goto L6a;
                case 86: goto L5f;
                case 87: goto L54;
                default: goto L52;
            }
        L52:
            r4 = -1
            goto L93
        L54:
            java.lang.String r4 = "W"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L5d
            goto L52
        L5d:
            r4 = 5
            goto L93
        L5f:
            java.lang.String r4 = "V"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L68
            goto L52
        L68:
            r4 = 4
            goto L93
        L6a:
            java.lang.String r4 = "U"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L73
            goto L52
        L73:
            r4 = 3
            goto L93
        L75:
            java.lang.String r4 = "C"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L7e
            goto L52
        L7e:
            r4 = 2
            goto L93
        L80:
            java.lang.String r6 = "B"
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L93
            goto L52
        L89:
            java.lang.String r4 = "A"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L92
            goto L52
        L92:
            r4 = 0
        L93:
            java.lang.String r3 = "1"
            switch(r4) {
                case 0: goto Lbc;
                case 1: goto Lb5;
                case 2: goto Lae;
                case 3: goto La7;
                case 4: goto La0;
                case 5: goto L99;
                default: goto L98;
            }
        L98:
            goto Lc2
        L99:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.p = r2
            goto Lc2
        La0:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.o = r2
            goto Lc2
        La7:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.n = r2
            goto Lc2
        Lae:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.m = r2
            goto Lc2
        Lb5:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.l = r2
            goto Lc2
        Lbc:
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            glide.r_.a.n.d.k = r2
        Lc2:
            int r1 = r1 + 1
            goto L13
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.n.d.q(java.lang.String):void");
    }

    public static String r(String str, String str2, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("_");
        StringBuilder sb = new StringBuilder();
        if (split.length >= 6) {
            for (int i2 = 0; i2 < split.length; i2++) {
                String str3 = split[i2];
                String valueOf = String.valueOf(str3.charAt(0));
                String valueOf2 = String.valueOf(str3.charAt(1));
                if (TextUtils.equals(valueOf, str2)) {
                    valueOf2 = z2 ? "1" : "0";
                }
                if (i2 == split.length - 1) {
                    sb.append(valueOf);
                    sb.append(valueOf2);
                } else {
                    sb.append(valueOf);
                    sb.append(valueOf2);
                    sb.append("_");
                }
            }
        }
        return sb.toString();
    }

    public static String s(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("_");
        StringBuilder sb = new StringBuilder();
        if (split.length >= 6) {
            for (int i2 = 0; i2 < split.length; i2++) {
                String str2 = split[i2];
                String valueOf = String.valueOf(str2.charAt(0));
                String valueOf2 = String.valueOf(str2.charAt(1));
                int l2 = l(valueOf);
                if (l2 != -1) {
                    valueOf2 = String.valueOf(l2);
                }
                if (i2 == split.length - 1) {
                    sb.append(valueOf);
                    sb.append(valueOf2);
                } else {
                    sb.append(valueOf);
                    sb.append(valueOf2);
                    sb.append("_");
                }
            }
        }
        return sb.toString();
    }

    public static void t(String str, int i2) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 3;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 4;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                w = i2;
                return;
            case 1:
                x = i2;
                return;
            case 2:
                y = i2;
                return;
            case 3:
                z = i2;
                return;
            case 4:
                A = i2;
                return;
            case 5:
                B = i2;
                return;
            default:
                return;
        }
    }

    public static boolean u(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 3;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 4;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return k;
            case 1:
                return l;
            case 2:
                return m;
            case 3:
                return n;
            case 4:
                return o;
            case 5:
                return p;
            default:
                return false;
        }
    }

    public static BgBean v(BgBean bgBean) {
        BgBean.RelevancePendantBean relevancePendantBean;
        BgBean.RelevancePendantBean relevancePendantBean2;
        BgBean.RelevancePendantBean relevancePendantBean3;
        BgBean.RelevancePendantBean relevancePendantBean4;
        BgBean.RelevancePendantBean relevancePendantBean5;
        BgBean.RelevancePendantBean relevancePendantBean6;
        glide.w_.a.m.a.b("aaxx", "updGjAutoShow:" + bgBean.getUpdGjAutoShow());
        if (bgBean.getRelevancePendantBeanList().size() > 0) {
            List<BgBean.RelevancePendantBean> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
            while (it.hasNext()) {
                BgBean.RelevancePendantBean next = it.next();
                Iterator<BgBean.RelevancePendantBean> it2 = it;
                if (TextUtils.equals("A", next.getTier())) {
                    arrayList2.add(next);
                }
                if (TextUtils.equals("B", next.getTier())) {
                    arrayList3.add(next);
                }
                if (TextUtils.equals("C", next.getTier())) {
                    arrayList4.add(next);
                }
                if (TextUtils.equals("U", next.getTier())) {
                    arrayList5.add(next);
                }
                if (TextUtils.equals("V", next.getTier())) {
                    arrayList6.add(next);
                }
                if (TextUtils.equals("W", next.getTier())) {
                    arrayList7.add(next);
                }
                it = it2;
            }
            if (arrayList2.size() > 0) {
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        relevancePendantBean6 = null;
                        break;
                    }
                    BgBean.RelevancePendantBean relevancePendantBean7 = (BgBean.RelevancePendantBean) it3.next();
                    if (relevancePendantBean7.isAutoShow()) {
                        relevancePendantBean6 = relevancePendantBean7;
                        break;
                    }
                }
                if (relevancePendantBean6 != null) {
                    arrayList2.remove(relevancePendantBean6);
                    arrayList2.add(0, relevancePendantBean6);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "A", false));
                }
                arrayList.addAll(arrayList2);
            }
            if (arrayList3.size() > 0) {
                Iterator it4 = arrayList3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        relevancePendantBean5 = null;
                        break;
                    }
                    relevancePendantBean5 = (BgBean.RelevancePendantBean) it4.next();
                    if (relevancePendantBean5.isAutoShow()) {
                        break;
                    }
                }
                if (relevancePendantBean5 != null) {
                    arrayList3.remove(relevancePendantBean5);
                    arrayList3.add(0, relevancePendantBean5);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "B", false));
                }
                arrayList.addAll(arrayList3);
            }
            if (arrayList4.size() > 0) {
                Iterator it5 = arrayList4.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        relevancePendantBean4 = null;
                        break;
                    }
                    relevancePendantBean4 = (BgBean.RelevancePendantBean) it5.next();
                    if (relevancePendantBean4.isAutoShow()) {
                        break;
                    }
                }
                if (relevancePendantBean4 != null) {
                    arrayList4.remove(relevancePendantBean4);
                    arrayList4.add(0, relevancePendantBean4);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "C", false));
                }
                arrayList.addAll(arrayList4);
            }
            if (arrayList5.size() > 0) {
                Iterator it6 = arrayList5.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        relevancePendantBean3 = null;
                        break;
                    }
                    relevancePendantBean3 = (BgBean.RelevancePendantBean) it6.next();
                    if (relevancePendantBean3.isAutoShow()) {
                        break;
                    }
                }
                if (relevancePendantBean3 != null) {
                    arrayList5.remove(relevancePendantBean3);
                    arrayList5.add(0, relevancePendantBean3);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "U", false));
                }
                arrayList.addAll(arrayList5);
            }
            if (arrayList6.size() > 0) {
                Iterator it7 = arrayList6.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        relevancePendantBean2 = null;
                        break;
                    }
                    relevancePendantBean2 = (BgBean.RelevancePendantBean) it7.next();
                    if (relevancePendantBean2.isAutoShow()) {
                        break;
                    }
                }
                if (relevancePendantBean2 != null) {
                    arrayList6.remove(relevancePendantBean2);
                    arrayList6.add(0, relevancePendantBean2);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "V", false));
                }
                arrayList.addAll(arrayList6);
            }
            if (arrayList7.size() > 0) {
                Iterator it8 = arrayList7.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        relevancePendantBean = null;
                        break;
                    }
                    relevancePendantBean = (BgBean.RelevancePendantBean) it8.next();
                    if (relevancePendantBean.isAutoShow()) {
                        break;
                    }
                }
                if (relevancePendantBean != null) {
                    arrayList7.remove(relevancePendantBean);
                    arrayList7.add(0, relevancePendantBean);
                } else {
                    bgBean.setPendantTierShowHideInfo(r(bgBean.getPendantTierShowHideInfo(), "W", false));
                }
                arrayList.addAll(arrayList7);
            }
            bgBean.setRelevancePendantBeanList(arrayList);
        }
        bgBean.setUpdGjAutoShow(2);
        return bgBean;
    }

    public static String w(String str, String str2, int i2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.equals("all", str2)) {
            return i2 == 1 ? "A1_B1_C1_U1_V1_W1" : "A0_B0_C0_U0_V0_W0";
        }
        StringBuilder sb = new StringBuilder(str);
        int indexOf = str.indexOf(str2) + 1;
        int i3 = indexOf + 1;
        glide.w_.a.m.a.b("aaae", "followInfo:" + str);
        glide.w_.a.m.a.b("aaae", "tier:" + str2 + ",follow:" + i2);
        glide.w_.a.m.a.b("aaae", "startIndex:" + indexOf + ",endIndex:" + i3);
        sb.replace(indexOf, i3, String.valueOf(i2));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("stringBuilder.toString():");
        sb2.append((Object) sb);
        glide.w_.a.m.a.b("aaae", sb2.toString());
        return sb.toString();
    }
}
