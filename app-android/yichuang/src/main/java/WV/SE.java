package WV;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Trace;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SE extends ConnectivityManager.NetworkCallback {
    public Network a;
    public final /* synthetic */ WE b;

    public SE(WE we) {
        this.b = we;
    }

    public final void a() {
        GE c;
        WE we = this.b;
        AbstractC1410lN.a("NetworkChangeNotifierAutoDetect.initializeVpnInPlace");
        try {
            Network[] d = WE.d(we.g, null);
            this.a = null;
            if (d.length == 1 && (c = we.g.c(d[0])) != null && c.b(4)) {
                this.a = d[0];
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x002e, code lost:
    
        if (WV.LE.g(r9) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #1 {all -> 0x004d, blocks: (B:3:0x0009, B:5:0x0016, B:15:0x003c, B:17:0x0042, B:19:0x0046, B:24:0x0055, B:25:0x0057, B:33:0x001f, B:35:0x0025), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:3:0x0009, B:5:0x0016, B:15:0x003c, B:17:0x0042, B:19:0x0046, B:24:0x0055, B:25:0x0057, B:33:0x001f, B:35:0x0025), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAvailable(android.net.Network r9) {
        /*
            r8 = this;
            WV.WE r0 = r8.b
            r1 = 0
            java.lang.String r2 = "NetworkChangeNotifierCallback::onAvailable"
            org.chromium.base.TraceEvent r1 = org.chromium.base.TraceEvent.i(r2, r1)
            WV.LE r2 = r0.g     // Catch: java.lang.Throwable -> L4d
            WV.GE r2 = r2.c(r9)     // Catch: java.lang.Throwable -> L4d
            android.net.Network r3 = r8.a     // Catch: java.lang.Throwable -> L4d
            r4 = 1
            r5 = 0
            r6 = 4
            if (r3 == 0) goto L1d
            boolean r3 = r3.equals(r9)     // Catch: java.lang.Throwable -> L4d
            if (r3 != 0) goto L1d
            goto L33
        L1d:
            if (r2 == 0) goto L33
            boolean r3 = r2.b(r6)     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L31
            WV.LE r3 = r0.g     // Catch: java.lang.Throwable -> L4d
            r3.getClass()     // Catch: java.lang.Throwable -> L4d
            boolean r3 = WV.LE.g(r9)     // Catch: java.lang.Throwable -> L4d
            if (r3 != 0) goto L31
            goto L33
        L31:
            r3 = r5
            goto L34
        L33:
            r3 = r4
        L34:
            if (r3 == 0) goto L3c
            if (r1 == 0) goto L6f
            r1.close()
            return
        L3c:
            boolean r2 = r2.b(r6)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L52
            android.net.Network r2 = r8.a     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L50
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L4d
            if (r2 != 0) goto L52
            goto L50
        L4d:
            r0 = move-exception
            r8 = r0
            goto L70
        L50:
            r7 = r4
            goto L53
        L52:
            r7 = r5
        L53:
            if (r7 == 0) goto L57
            r8.a = r9     // Catch: java.lang.Throwable -> L4d
        L57:
            long r4 = r9.getNetworkHandle()     // Catch: java.lang.Throwable -> L4d
            WV.LE r2 = r0.g     // Catch: java.lang.Throwable -> L4d
            int r6 = r2.a(r9)     // Catch: java.lang.Throwable -> L4d
            WV.NE r2 = new WV.NE     // Catch: java.lang.Throwable -> L4d
            r3 = r8
            r2.<init>(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L4d
            r0.g(r2)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L6f
            r1.close()
        L6f:
            return
        L70:
            if (r1 == 0) goto L75
            r1.close()     // Catch: java.lang.Throwable -> L75
        L75:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.SE.onAvailable(android.net.Network):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (WV.LE.g(r10) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[Catch: all -> 0x005c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x005c, blocks: (B:3:0x0007, B:5:0x000d, B:12:0x001d, B:14:0x0030, B:22:0x0044, B:28:0x0022), top: B:2:0x0007 }] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCapabilitiesChanged(android.net.Network r10, android.net.NetworkCapabilities r11) {
        /*
            r9 = this;
            r0 = 0
            java.lang.String r1 = "NetworkChangeNotifierCallback::onCapabilitiesChanged"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            android.net.Network r1 = r9.a     // Catch: java.lang.Throwable -> L5c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L15
            boolean r1 = r1.equals(r10)     // Catch: java.lang.Throwable -> L5c
            if (r1 != 0) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r2
        L16:
            WV.WE r4 = r9.b
            if (r1 != 0) goto L3b
            if (r11 == 0) goto L22
            r1 = 4
            boolean r11 = r11.hasTransport(r1)     // Catch: java.lang.Throwable -> L5c
            goto L2e
        L22:
            r11 = 16
            long r5 = (long) r11     // Catch: java.lang.Throwable -> L5c
            r7 = 0
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 == 0) goto L2d
            r11 = r3
            goto L2e
        L2d:
            r11 = r2
        L2e:
            if (r11 == 0) goto L3c
            WV.LE r11 = r4.g     // Catch: java.lang.Throwable -> L5c
            r11.getClass()     // Catch: java.lang.Throwable -> L5c
            boolean r11 = WV.LE.g(r10)     // Catch: java.lang.Throwable -> L5c
            if (r11 != 0) goto L3c
        L3b:
            r2 = r3
        L3c:
            if (r2 == 0) goto L44
            if (r0 == 0) goto L5b
            r0.close()
            return
        L44:
            long r1 = r10.getNetworkHandle()     // Catch: java.lang.Throwable -> L5c
            WV.LE r11 = r4.g     // Catch: java.lang.Throwable -> L5c
            int r10 = r11.a(r10)     // Catch: java.lang.Throwable -> L5c
            WV.OE r11 = new WV.OE     // Catch: java.lang.Throwable -> L5c
            r11.<init>(r9, r1, r10)     // Catch: java.lang.Throwable -> L5c
            r4.g(r11)     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L5b
            r0.close()
        L5b:
            return
        L5c:
            r9 = move-exception
            if (r0 == 0) goto L62
            r0.close()     // Catch: java.lang.Throwable -> L62
        L62:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.SE.onCapabilitiesChanged(android.net.Network, android.net.NetworkCapabilities):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x002c, code lost:
    
        if (WV.LE.g(r4) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:3:0x0009, B:5:0x0013, B:15:0x003a, B:22:0x001c, B:24:0x0023), top: B:2:0x0009 }] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLosing(android.net.Network r4, int r5) {
        /*
            r3 = this;
            WV.WE r5 = r3.b
            r0 = 0
            java.lang.String r1 = "NetworkChangeNotifierCallback::onLosing"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            WV.LE r1 = r5.g     // Catch: java.lang.Throwable -> L4c
            WV.GE r1 = r1.c(r4)     // Catch: java.lang.Throwable -> L4c
            android.net.Network r2 = r3.a     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L1a
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L4c
            if (r2 != 0) goto L1a
            goto L31
        L1a:
            if (r1 == 0) goto L31
            r2 = 4
            boolean r1 = r1.b(r2)     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L2f
            WV.LE r1 = r5.g     // Catch: java.lang.Throwable -> L4c
            r1.getClass()     // Catch: java.lang.Throwable -> L4c
            boolean r1 = WV.LE.g(r4)     // Catch: java.lang.Throwable -> L4c
            if (r1 != 0) goto L2f
            goto L31
        L2f:
            r1 = 0
            goto L32
        L31:
            r1 = 1
        L32:
            if (r1 == 0) goto L3a
            if (r0 == 0) goto L4b
            r0.close()
            return
        L3a:
            long r1 = r4.getNetworkHandle()     // Catch: java.lang.Throwable -> L4c
            WV.PE r4 = new WV.PE     // Catch: java.lang.Throwable -> L4c
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L4c
            r5.g(r4)     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L4b
            r0.close()
        L4b:
            return
        L4c:
            r3 = move-exception
            if (r0 == 0) goto L52
            r0.close()     // Catch: java.lang.Throwable -> L52
        L52:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.SE.onLosing(android.net.Network, int):void");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        boolean z;
        WE we = this.b;
        TraceEvent i = TraceEvent.i("NetworkChangeNotifierCallback::onLost", null);
        try {
            Network network2 = this.a;
            if (network2 != null && !network2.equals(network)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            we.g(new QE(this, network));
            if (this.a != null) {
                this.a = null;
                for (Network network3 : WE.d(we.g, network)) {
                    onAvailable(network3);
                }
                we.i();
                we.g(new RE(this, we.e().b()));
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
