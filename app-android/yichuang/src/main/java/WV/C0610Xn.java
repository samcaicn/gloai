package WV;

import android.text.TextUtils;
import java.time.Instant;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0610Xn {
    public static final AbstractC0229Iv k = AbstractC0229Iv.j(2, EnumC2157x3.c, EnumC2157x3.d);
    public final String a;
    public final EnumC0454Rn b;
    public final ZG c;
    public final AbstractC0480Sn d;
    public final AbstractC0229Iv e;
    public final boolean f;
    public final double g;
    public final Random h;
    public String i;
    public final C0901dT j = new Object();

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.dT] */
    public C0610Xn(String str, EnumC0454Rn enumC0454Rn, YT yt, AbstractC0480Sn abstractC0480Sn, AbstractC0229Iv abstractC0229Iv) {
        ZG mi;
        this.f = true;
        TextUtils.isEmpty(str);
        this.a = str;
        this.b = enumC0454Rn;
        if (yt == null) {
            mi = C0740b.a;
        } else {
            mi = new MI(yt);
        }
        this.c = mi;
        this.d = abstractC0480Sn;
        this.e = abstractC0229Iv;
        this.f = false;
        this.g = 1.0d;
        this.h = new Random();
    }

    public final C0584Wn a(C0662Zn c0662Zn, final C1245io c1245io) {
        InterfaceFutureC1704pz b;
        C0636Yn c0636Yn = new C0636Yn(c0662Zn);
        c0636Yn.g = this;
        C0662Zn a = c0636Yn.a();
        if (!b(a)) {
            return new C0584Wn(false, AbstractC0587Wq.b(C0558Vn.c));
        }
        C0636Yn c0636Yn2 = new C0636Yn(a);
        AbstractC0480Sn abstractC0480Sn = this.d;
        abstractC0480Sn.getClass();
        EnumC0454Rn enumC0454Rn = EnumC0454Rn.h;
        c0636Yn2.f.put(enumC0454Rn, new C0506Tn(enumC0454Rn, 2));
        final C0662Zn a2 = c0636Yn2.a();
        c(abstractC0480Sn, a2, c1245io);
        if (this.f) {
            b = AbstractC0843ca.a(new Callable() { // from class: WV.Un
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C0610Xn c0610Xn = C0610Xn.this;
                    return c0610Xn.d(c0610Xn.d, a2, c1245io);
                }
            });
        } else {
            b = AbstractC0587Wq.b(d(abstractC0480Sn, a2, c1245io));
        }
        return new C0584Wn(true, b);
    }

    public final boolean b(C0662Zn c0662Zn) {
        C0793bo c0793bo;
        long j;
        C0636Yn c0636Yn = new C0636Yn(c0662Zn);
        c0636Yn.g = this;
        C0662Zn a = c0636Yn.a();
        if (this.e.contains(a.a)) {
            String str = this.a;
            int i = 0;
            while (true) {
                if (i < a.b().size()) {
                    c0793bo = (C0793bo) a.b().get(i);
                    if (c0793bo.g.equals(str)) {
                        break;
                    }
                    i++;
                } else {
                    c0793bo = null;
                    break;
                }
            }
            if (c0793bo == null) {
                j = 0;
            } else {
                C0857co c0857co = c0793bo.h;
                if (c0857co == null) {
                    c0857co = C0857co.i;
                }
                j = c0857co.g;
            }
            this.d.getClass();
            this.j.getClass();
            if (j <= Instant.now().toEpochMilli()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C0662Zn c(AbstractC0480Sn abstractC0480Sn, C0662Zn c0662Zn, C1245io c1245io) {
        long j;
        this.j.getClass();
        long epochMilli = Instant.now().toEpochMilli();
        abstractC0480Sn.getClass();
        EnumC0454Rn enumC0454Rn = EnumC0454Rn.h;
        int i = c0662Zn.a(enumC0454Rn).b;
        if (i == 4) {
            j = TimeUnit.SECONDS.toMillis(10L) + epochMilli;
        } else {
            j = 3600000 + epochMilli;
        }
        C1376kr c1376kr = new C1376kr(C0793bo.i);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C0793bo c0793bo = (C0793bo) c1376kr.b;
        c0793bo.getClass();
        String str = this.a;
        str.getClass();
        c0793bo.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C0793bo c0793bo2 = (C0793bo) c1376kr.b;
        c0793bo2.getClass();
        c0793bo2.f = enumC0454Rn.a();
        C1376kr c1376kr2 = new C1376kr(C0857co.i);
        if (!c1376kr2.b.k()) {
            c1376kr2.f();
        }
        C0857co c0857co = (C0857co) c1376kr2.b;
        c0857co.getClass();
        c0857co.h = AbstractC0986eo.a(i);
        c0857co.e |= 4;
        if (!c1376kr2.b.k()) {
            c1376kr2.f();
        }
        AbstractC1823rr abstractC1823rr = c1376kr2.b;
        C0857co c0857co2 = (C0857co) abstractC1823rr;
        c0857co2.e |= 1;
        c0857co2.f = epochMilli;
        if (!abstractC1823rr.k()) {
            c1376kr2.f();
        }
        C0857co c0857co3 = (C0857co) c1376kr2.b;
        c0857co3.e |= 2;
        c0857co3.g = j;
        C0857co c0857co4 = (C0857co) c1376kr2.c();
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C0793bo c0793bo3 = (C0793bo) c1376kr.b;
        c0793bo3.getClass();
        c0793bo3.h = c0857co4;
        c0793bo3.e |= 1;
        C0793bo c0793bo4 = (C0793bo) c1376kr.c();
        try {
            c1245io.b(c0793bo4).get();
            C0636Yn c0636Yn = new C0636Yn(c0662Zn);
            C0021Av j2 = AbstractC0125Ev.j();
            LK lk = c0636Yn.e;
            j2.getClass();
            if (lk != null) {
                j2.c(lk.size());
                j2.b = lk.c(j2.b, j2.a);
            } else {
                Iterator<E> it = lk.iterator();
                while (it.hasNext()) {
                    j2.b(it.next());
                }
            }
            j2.a(c0793bo4);
            c0636Yn.e = j2.e();
            return c0636Yn.a();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalArgumentException("Update of recent fix data failed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0203 A[Catch: all -> 0x01cf, TryCatch #8 {all -> 0x01cf, blocks: (B:60:0x0152, B:74:0x017b, B:76:0x0181, B:78:0x0189, B:79:0x018c, B:101:0x01d5, B:115:0x01fd, B:117:0x0203, B:119:0x020b, B:120:0x020e, B:121:0x0221), top: B:30:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115 A[Catch: all -> 0x014e, TryCatch #7 {all -> 0x014e, blocks: (B:40:0x010f, B:42:0x0115, B:44:0x012b), top: B:39:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181 A[Catch: all -> 0x01cf, TryCatch #8 {all -> 0x01cf, blocks: (B:60:0x0152, B:74:0x017b, B:76:0x0181, B:78:0x0189, B:79:0x018c, B:101:0x01d5, B:115:0x01fd, B:117:0x0203, B:119:0x020b, B:120:0x020e, B:121:0x0221), top: B:30:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.C0558Vn d(WV.AbstractC0480Sn r18, WV.C0662Zn r19, WV.C1245io r20) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0610Xn.d(WV.Sn, WV.Zn, WV.io):WV.Vn");
    }
}
