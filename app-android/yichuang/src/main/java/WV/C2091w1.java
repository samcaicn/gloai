package WV;

import android.content.Context;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.chromium.base.task.PostTask;
import org.chromium.mojo.system.MojoException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2091w1 implements InterfaceC1637ow {
    public final Context a;
    public final C0559Vo b;
    public final HashMap c;
    public final HashSet d;
    public final HashMap e;
    public final InterfaceC1025fO f;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Vo, java.lang.Object] */
    public C2091w1(Context context) {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        hashMap.put("google sans regular", b(400, "Google Sans"));
        hashMap.put("google sans medium", b(500, "Google Sans"));
        hashMap.put("google sans bold", b(700, "Google Sans"));
        hashMap.put("noto color emoji compat", b(400, "Noto Color Emoji Compat"));
        hashMap.put("google sans flex regular", b(400, "Google Sans Flex"));
        this.e = new HashMap();
        this.f = PostTask.a(5);
        this.a = context;
        this.b = obj;
        this.c = hashMap;
        this.d = new HashSet(hashMap.keySet());
    }

    public static String b(int i, String str) {
        return "name=" + str + "&weight=" + i + "&besteffort=false";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x008b  */
    /* JADX WARN: Type inference failed for: r12v5, types: [WV.aX, WV.Es] */
    /* JADX WARN: Type inference failed for: r13v1, types: [WV.tR, WV.kK] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.C1343kK c(java.lang.String r13, org.chromium.mojo.system.impl.CoreImpl r14) {
        /*
            r12 = this;
            android.content.Context r0 = r12.a
            java.util.HashMap r1 = r12.e
            java.lang.Object r2 = r1.get(r13)
            android.os.ParcelFileDescriptor r2 = (android.os.ParcelFileDescriptor) r2
            java.util.HashSet r3 = r12.d
            r4 = 0
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L1d
            android.os.ParcelFileDescriptor r12 = r2.dup()     // Catch: java.io.IOException -> L17
            goto L89
        L17:
            WV.AbstractC1606oR.a(r2)
            r1.remove(r13)
        L1d:
            java.util.HashMap r2 = r12.c
            java.lang.Object r2 = r2.get(r13)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L29
        L27:
            r12 = r6
            goto L89
        L29:
            boolean r7 = r3.contains(r13)
            if (r7 != 0) goto L30
            goto L27
        L30:
            WV.Jo r7 = new WV.Jo
            int r8 = WV.RJ.a
            r7.<init>(r8, r2)
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L84
            WV.Vo r12 = r12.b     // Catch: java.lang.Throwable -> L84
            r12.getClass()     // Catch: java.lang.Throwable -> L84
            WV.To r12 = WV.C0559Vo.a(r0, r7)     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = "Android.FontLookup.GmsFontRequest.Time"
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L84
            long r10 = r10 - r8
            WV.AbstractC1663pK.k(r10, r2)     // Catch: java.lang.Throwable -> L84
            int r2 = r12.a     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L53
            goto L27
        L53:
            java.util.List r12 = r12.b     // Catch: java.lang.Throwable -> L84
            java.lang.Object r12 = r12.get(r4)     // Catch: java.lang.Throwable -> L84
            WV.Uo[] r12 = (WV.C0533Uo[]) r12     // Catch: java.lang.Throwable -> L84
            int r2 = r12.length     // Catch: java.lang.Throwable -> L84
            if (r2 == r5) goto L5f
            goto L27
        L5f:
            r12 = r12[r4]     // Catch: java.lang.Throwable -> L84
            int r2 = r12.e     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L66
            goto L27
        L66:
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L84
            android.net.Uri r12 = r12.a     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = "r"
            android.os.ParcelFileDescriptor r12 = r0.openFileDescriptor(r12, r2)     // Catch: java.lang.Throwable -> L84
            if (r12 != 0) goto L75
            goto L27
        L75:
            android.os.ParcelFileDescriptor r0 = r12.dup()     // Catch: java.lang.Throwable -> L84
            WV.AbstractC1606oR.a(r12)     // Catch: java.lang.Throwable -> L84
            r1.put(r13, r0)     // Catch: java.lang.Throwable -> L84
            android.os.ParcelFileDescriptor r12 = r0.dup()     // Catch: java.lang.Throwable -> L84
            goto L89
        L84:
            r12 = move-exception
            r12.toString()
            goto L27
        L89:
            if (r12 != 0) goto L8f
            r3.remove(r13)
            return r6
        L8f:
            WV.kK r13 = new WV.kK
            r0 = 16
            r13.<init>(r0)
            WV.jx r0 = WV.C1318jx.a
            r13.b = r0
            r14.getClass()
            int r12 = r12.detachFd()
            long r0 = J.N.JI(r5, r12)
            WV.bX r12 = new WV.bX
            r12.<init>(r14, r0)
            r13.b = r12
            r13.c = r4
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C2091w1.c(java.lang.String, org.chromium.mojo.system.impl.CoreImpl):WV.kK");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.D1] */
    public final void e(B1 b1) {
        HashSet hashSet = this.d;
        String[] strArr = (String[]) hashSet.toArray(new String[hashSet.size()]);
        Arrays.sort(strArr);
        b1.getClass();
        ?? abstractC1925tR = new AbstractC1925tR(16);
        abstractC1925tR.b = strArr;
        b1.b.R(abstractC1925tR.c(b1.a, new PC(0, 6, b1.c)));
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
    }
}
