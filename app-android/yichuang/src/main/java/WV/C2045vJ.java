package WV;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2045vJ {
    public final HashMap a;
    public final HashMap b;
    public final ExecutorService c;
    public final C0772bT d;
    public final NF e;
    public final InterfaceC0940e4 f;
    public final HashMap g;

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, WV.e4] */
    public C2045vJ(ExecutorService executorService, C0772bT c0772bT, HashMap hashMap) {
        NF nf = NF.a;
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = executorService;
        this.d = c0772bT;
        this.e = nf;
        this.g = hashMap;
        hashMap.isEmpty();
        this.f = new Object();
    }

    public static void a(C2159x5 c2159x5, C2159x5 c2159x52) {
        if (c2159x5.equals(c2159x52)) {
            return;
        }
        C1051fo c1051fo = c2159x5.b;
        String simpleName = c1051fo.getClass().getSimpleName();
        Uri uri = c2159x5.a;
        String a = AbstractC1861sR.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", simpleName, uri);
        uri.equals(c2159x52.a);
        c1051fo.equals(c2159x52.b);
        c2159x5.c.equals(c2159x52.c);
        throw new IllegalArgumentException(AbstractC1861sR.a(a, "unknown"));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, WV.My] */
    public final C1917tJ b(C2159x5 c2159x5) {
        Uri uri = c2159x5.a;
        uri.isHierarchical();
        String lastPathSegment = uri.getLastPathSegment();
        String str = "";
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        int lastIndexOf = lastPathSegment.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = lastPathSegment.substring(lastIndexOf + 1);
        }
        str.equals("pb");
        FP fp = (FP) this.g.get("singleproc");
        String lastPathSegment2 = c2159x5.a.getLastPathSegment();
        if (lastPathSegment2 == null) {
            lastPathSegment2 = "";
        }
        int lastIndexOf2 = lastPathSegment2.lastIndexOf(46);
        if (lastIndexOf2 != -1) {
            lastPathSegment2 = lastPathSegment2.substring(0, lastIndexOf2);
        }
        String str2 = lastPathSegment2;
        F d = AbstractC0587Wq.d(AbstractC0587Wq.b(c2159x5.a), this.f, EnumC0295Lj.a);
        ExecutorService executorService = this.c;
        C0772bT c0772bT = this.d;
        fp.getClass();
        C0984em c0984em = C0984em.b;
        if (c0984em == null) {
            synchronized (C0984em.class) {
                try {
                    c0984em = C0984em.b;
                    if (c0984em == null) {
                        C2109wJ c2109wJ = C2109wJ.c;
                        c0984em = C0984em.b();
                        C0984em.b = c0984em;
                    }
                } finally {
                }
            }
        }
        C1917tJ c1917tJ = new C1917tJ(new GP(str2, AbstractC0587Wq.b(c2159x5.a), new C2223y5(c2159x5.b, c0984em), executorService, c0772bT, new Object()), this.e, d);
        LK lk = c2159x5.c;
        if (!lk.isEmpty()) {
            C1853sJ c1853sJ = new C1853sJ(lk, this.c);
            synchronized (c1917tJ.h) {
                c1917tJ.j.add(c1853sJ);
            }
            return c1917tJ;
        }
        return c1917tJ;
    }
}
