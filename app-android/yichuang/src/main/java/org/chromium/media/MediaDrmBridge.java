package org.chromium.media;

import J.N;
import WV.AbstractC0247Jn;
import WV.C0755bC;
import WV.C0819cC;
import WV.C0884dC;
import WV.C0948eC;
import WV.C1078gC;
import WV.C1143hC;
import WV.C1208iC;
import WV.C1271jC;
import WV.C1335kC;
import WV.C1399lC;
import WV.C1670pR;
import WV.TB;
import WV.UB;
import WV.VB;
import WV.WB;
import WV.XB;
import WV.ZB;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaDrmBridge {
    public static final UUID l = UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed");
    public static final byte[] m = {0};
    public static final byte[] n = "unprovision".getBytes(StandardCharsets.UTF_8);
    public static final C0884dC o = new C0884dC();
    public MediaDrm a;
    public MediaCrypto b;
    public long c;
    public final UUID d;
    public final boolean e;
    public C1208iC f;
    public C1335kC g;
    public final C1399lC h;
    public String i;
    public boolean j;
    public C0948eC k;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class KeyStatus {
        public final byte[] a;
        public final int b;

        public KeyStatus(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        public final byte[] getKeyId() {
            return this.a;
        }

        public final int getStatusCode() {
            return this.b;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.lC, java.lang.Object] */
    public MediaDrmBridge(UUID uuid, boolean z, long j, long j2) {
        this.d = uuid;
        this.a = new MediaDrm(uuid);
        this.e = z;
        this.c = j;
        ?? obj = new Object();
        obj.a = j2;
        this.h = obj;
        this.g = new C1335kC(obj);
        this.a.setOnEventListener(new XB(this));
        this.a.setOnExpirationUpdateListener(new ZB(this), (Handler) null);
        this.a.setOnKeyStatusChangeListener(new C0755bC(this), (Handler) null);
        this.a.setOnSessionLostStateListener(new C1078gC(this), (Handler) null);
        if (k()) {
            this.a.setPropertyString("privacyMode", "enable");
            this.a.setPropertyString("sessionSharing", "enable");
        }
    }

    public static void a(MediaDrmBridge mediaDrmBridge, C1208iC c1208iC, Runnable runnable) {
        C0948eC c0948eC = mediaDrmBridge.k;
        if (c0948eC != null) {
            C1208iC c1208iC2 = c0948eC.a;
            c1208iC2.getClass();
            if (Arrays.equals(c1208iC2.a, c1208iC.a)) {
                mediaDrmBridge.k.b.add(runnable);
                return;
            }
        }
        runnable.run();
    }

    public static C1208iC b(MediaDrmBridge mediaDrmBridge, byte[] bArr) {
        C1208iC c1208iC;
        if (mediaDrmBridge.f == null) {
            Log.e("cr_media", "Session doesn't exist because media crypto session is not created.");
            return null;
        }
        C1271jC c1271jC = (C1271jC) mediaDrmBridge.g.b.get(ByteBuffer.wrap(bArr));
        if (c1271jC == null) {
            c1208iC = null;
        } else {
            c1208iC = c1271jC.a;
        }
        if (c1208iC == null) {
            return null;
        }
        return c1208iC;
    }

    public static MediaDrmBridge create(byte[] bArr, String str, String str2, String str3, boolean z, long j, long j2) {
        C1670pR c;
        UUID i;
        Log.i("cr_media", "Create MediaDrmBridge with level " + str2 + " and origin " + str + " for " + str3);
        try {
            try {
                c = C1670pR.c();
                try {
                    i = i(bArr);
                    try {
                    } catch (Throwable th) {
                        th = th;
                        try {
                            c.close();
                        } catch (Throwable unused) {
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (UnsupportedSchemeException e) {
                e = e;
                Log.e("cr_media", "Unsupported DRM scheme", e);
                N.VIJ(29, 1, j);
                return null;
            } catch (IllegalArgumentException e2) {
                e = e2;
                Log.e("cr_media", "Failed to create MediaDrmBridge", e);
                N.VIJ(29, 2, j);
                return null;
            } catch (IllegalStateException e3) {
                e = e3;
                Log.e("cr_media", "Failed to create MediaDrmBridge", e);
                N.VIJ(29, 3, j);
                return null;
            }
        } catch (UnsupportedSchemeException e4) {
            e = e4;
            Log.e("cr_media", "Unsupported DRM scheme", e);
            N.VIJ(29, 1, j);
            return null;
        } catch (IllegalArgumentException e5) {
            e = e5;
            Log.e("cr_media", "Failed to create MediaDrmBridge", e);
            N.VIJ(29, 2, j);
            return null;
        } catch (IllegalStateException e6) {
            e = e6;
            Log.e("cr_media", "Failed to create MediaDrmBridge", e);
            N.VIJ(29, 3, j);
            return null;
        }
        if (i != null && MediaDrm.isCryptoSchemeSupported(i)) {
            MediaDrmBridge mediaDrmBridge = new MediaDrmBridge(i, z, j, j2);
            c.close();
            if (!str2.isEmpty() && mediaDrmBridge.k()) {
                String g = mediaDrmBridge.g("securityLevel");
                if (!g.equals("")) {
                    if (!str2.equals(g)) {
                        try {
                            mediaDrmBridge.a.setPropertyString("securityLevel", str2);
                        } catch (IllegalArgumentException e7) {
                            Log.e("cr_media", "Failed to set security level ".concat(str2), e7);
                            Log.e("cr_media", "Security level " + str2 + " not supported!");
                            N.VIJ(29, 4, j);
                            mediaDrmBridge.s();
                            return null;
                        } catch (IllegalStateException e8) {
                            Log.e("cr_media", "Failed to set security level ".concat(str2), e8);
                            Log.e("cr_media", "Security level " + str2 + " not supported!");
                            N.VIJ(29, 4, j);
                            mediaDrmBridge.s();
                            return null;
                        }
                    }
                }
                N.VIJ(29, 4, j);
                mediaDrmBridge.s();
                return null;
            }
            if (!str.isEmpty() && mediaDrmBridge.k()) {
                try {
                    mediaDrmBridge.a.setPropertyString("origin", str);
                    mediaDrmBridge.i = str;
                    mediaDrmBridge.j = true;
                } catch (MediaDrm.MediaDrmStateException e9) {
                    Log.e("cr_media", "Failed to set security origin ".concat(str), e9);
                    e9.getDiagnosticInfo();
                    Log.e("cr_media", "getDiagnosticInfo:");
                    mediaDrmBridge.e();
                    Log.e("cr_media", "Security origin " + str + " not supported!");
                    N.VIJ(29, 5, j);
                    mediaDrmBridge.s();
                    return null;
                } catch (IllegalArgumentException e10) {
                    Log.e("cr_media", "Failed to set security origin ".concat(str), e10);
                    Log.e("cr_media", "Security origin " + str + " not supported!");
                    N.VIJ(29, 5, j);
                    mediaDrmBridge.s();
                    return null;
                } catch (IllegalStateException e11) {
                    Log.e("cr_media", "Failed to set security origin ".concat(str), e11);
                    Log.e("cr_media", "Security origin " + str + " not supported!");
                    N.VIJ(29, 5, j);
                    mediaDrmBridge.s();
                    return null;
                }
            }
            if (z && !mediaDrmBridge.d()) {
                return null;
            }
            return mediaDrmBridge;
        }
        N.VIJ(29, 1, j);
        c.close();
        return null;
    }

    public static int getFirstApiLevel() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "ro.product.first_api_level", 0)).intValue();
        } catch (Exception e) {
            Log.e("cr_media", "Exception while getting system property ro.product.first_api_level. Using default.", e);
            return 0;
        }
    }

    public static UUID i(byte[] bArr) {
        if (bArr.length != 16) {
            return null;
        }
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < 8; i++) {
            j2 = (j2 << 8) | (bArr[i] & 255);
        }
        for (int i2 = 8; i2 < 16; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return new UUID(j2, j);
    }

    public static boolean isCryptoSchemeSupported(byte[] bArr, String str) {
        boolean isCryptoSchemeSupported;
        UUID i = i(bArr);
        if (i != null) {
            try {
                C1670pR c = C1670pR.c();
                try {
                    if (str.isEmpty()) {
                        isCryptoSchemeSupported = MediaDrm.isCryptoSchemeSupported(i);
                    } else {
                        isCryptoSchemeSupported = MediaDrm.isCryptoSchemeSupported(i, str);
                    }
                    c.close();
                    return isCryptoSchemeSupported;
                } catch (Throwable th) {
                    try {
                        c.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (IllegalArgumentException e) {
                Log.e("cr_media", "Exception in isCryptoSchemeSupported", e);
                return false;
            }
        }
        return false;
    }

    public final void c(C1208iC c1208iC) {
        Log.i("cr_media", "Closing session " + c1208iC);
        try {
            this.a.closeSession(c1208iC.b);
        } catch (Exception e) {
            Log.e("cr_media", "closeSession failed: ", e);
        }
    }

    public final void closeSession(byte[] bArr, long j) {
        if (this.a == null) {
            n(j, "closeSession() called when MediaDrm is null.", 1100001L);
            return;
        }
        C1208iC h = h(bArr);
        if (h == null) {
            n(j, AbstractC0247Jn.a("Invalid sessionId in closeSession(): ", C1208iC.a(bArr)), 1100002L);
            return;
        }
        Log.i("cr_media", "closeSession(" + h + ")");
        try {
            this.a.removeKeys(h.b);
        } catch (Exception e) {
            Log.e("cr_media", "removeKeys failed: ", e);
        }
        c(h);
        C1335kC c1335kC = this.g;
        c1335kC.a(h);
        HashMap hashMap = c1335kC.a;
        byte[] bArr2 = h.a;
        hashMap.remove(ByteBuffer.wrap(bArr2));
        byte[] bArr3 = h.b;
        if (bArr3 != null) {
            c1335kC.b.remove(ByteBuffer.wrap(bArr3));
        }
        if (j()) {
            N.VJOO(27, this.c, this, bArr2);
        }
        if (j()) {
            N.VJJO(12, this.c, j, this);
        }
        Log.i("cr_media", "Session " + h + " closed");
    }

    public final void createSessionFromNative(byte[] bArr, String str, int i, String[] strArr, long j) {
        C1208iC c1208iC;
        HashMap hashMap = new HashMap();
        if (strArr != null) {
            if (strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    hashMap.put(strArr[i2], strArr[i2 + 1]);
                }
            } else {
                throw new IllegalArgumentException("Additional data array doesn't have equal keys/values");
            }
        }
        if (this.a == null) {
            Log.e("cr_media", "createSession() called when MediaDrm is null.");
            n(j, "MediaDrm released previously.", 1100001L);
            return;
        }
        try {
            byte[] q = q();
            if (q == null) {
                n(j, "Open session failed.", 1100005L);
                return;
            }
            if (i == 2) {
                char[] cArr = C1208iC.d;
                c1208iC = new C1208iC(UUID.randomUUID().toString().replace('-', '0').getBytes(StandardCharsets.UTF_8), q, null);
            } else {
                c1208iC = new C1208iC(q, q, null);
            }
            C1208iC c1208iC2 = c1208iC;
            MediaDrm.KeyRequest f = f(c1208iC2, bArr, str, i, hashMap);
            if (f == null) {
                c(c1208iC2);
                n(j, "Generate request failed.", 1100009L);
                return;
            }
            Log.i("cr_media", "createSession(): Session (" + c1208iC2 + ") created for origin " + this.i + ".");
            o(j, c1208iC2);
            p(c1208iC2, f);
            C1335kC c1335kC = this.g;
            c1335kC.getClass();
            C1271jC c1271jC = new C1271jC(c1208iC2, str, i);
            c1335kC.a.put(ByteBuffer.wrap(c1208iC2.a), c1271jC);
            byte[] bArr2 = c1208iC2.b;
            if (bArr2 != null) {
                c1335kC.b.put(ByteBuffer.wrap(bArr2), c1271jC);
            }
        } catch (NotProvisionedException e) {
            Log.e("cr_media", "Device not provisioned", e);
            n(j, "Device not provisioned during createSession().", 1100003L);
        }
    }

    public final boolean d() {
        C1670pR c;
        UUID uuid = this.d;
        boolean z = false;
        try {
            byte[] q = q();
            if (q == null) {
                Log.e("cr_media", "Cannot create MediaCrypto Session.");
                l(6);
                return false;
            }
            this.f = new C1208iC(q, q, null);
            try {
                c = C1670pR.c();
                try {
                } catch (Throwable th) {
                    try {
                        c.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (MediaCryptoException e) {
                Log.e("cr_media", "Cannot create MediaCrypto", e);
                l(8);
            }
            if (MediaCrypto.isCryptoSchemeSupported(uuid)) {
                MediaCrypto mediaCrypto = new MediaCrypto(uuid, this.f.b);
                this.b = mediaCrypto;
                if (j()) {
                    N.VJOO(26, this.c, this, mediaCrypto);
                }
                c.close();
                return true;
            }
            Log.e("cr_media", "Cannot create MediaCrypto for unsupported scheme.");
            l(9);
            c.close();
            s();
            return false;
        } catch (NotProvisionedException unused2) {
            Log.i("cr_media", "Not provisioned during openSession()");
            C0884dC c0884dC = o;
            if (!c0884dC.a) {
                if (j()) {
                    if (this.e) {
                        c0884dC.a = true;
                    }
                    z = t(true);
                }
                if (!z) {
                    l(7);
                }
                return z;
            }
            c0884dC.b.add(new TB(this));
            return true;
        }
    }

    public final void destroy() {
        Log.i("cr_media", "Destroying MediaDrmBridge for origin " + this.i);
        this.c = 0L;
        if (this.a != null) {
            s();
        }
    }

    public final void e() {
        if (k()) {
            try {
                byte[] propertyByteArray = this.a.getPropertyByteArray("metrics");
                if (propertyByteArray != null) {
                    C1208iC.a(propertyByteArray);
                    Log.e("cr_media", "metrics: ");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.media.MediaDrm.KeyRequest f(WV.C1208iC r8, byte[] r9, java.lang.String r10, int r11, java.util.HashMap r12) {
        /*
            r7 = this;
            if (r12 != 0) goto L7
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
        L7:
            r5 = r12
            r12 = 3
            java.lang.String r6 = "cr_media"
            if (r11 != r12) goto L11
            byte[] r12 = r8.c     // Catch: java.lang.IllegalStateException -> L1e android.media.NotProvisionedException -> L21
        Lf:
            r1 = r12
            goto L14
        L11:
            byte[] r12 = r8.b     // Catch: java.lang.IllegalStateException -> L1e android.media.NotProvisionedException -> L21
            goto Lf
        L14:
            android.media.MediaDrm r0 = r7.a     // Catch: java.lang.IllegalStateException -> L1e android.media.NotProvisionedException -> L21
            r2 = r9
            r3 = r10
            r4 = r11
            android.media.MediaDrm$KeyRequest r7 = r0.getKeyRequest(r1, r2, r3, r4, r5)     // Catch: java.lang.IllegalStateException -> L1e android.media.NotProvisionedException -> L21
            goto L33
        L1e:
            r0 = move-exception
            r7 = r0
            goto L24
        L21:
            r0 = move-exception
            r9 = r0
            goto L2a
        L24:
            java.lang.String r9 = "Failed to getKeyRequest()."
            android.util.Log.e(r6, r9, r7)
            goto L32
        L2a:
            java.lang.String r10 = "The origin needs re-provision. Unprovision the origin so that the next MediaDrmBridge creation can trigger the provision flow."
            android.util.Log.e(r6, r10, r9)
            r7.unprovision()
        L32:
            r7 = 0
        L33:
            if (r7 != 0) goto L4b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "getKeyRequest("
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = ") failed"
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.e(r6, r8)
        L4b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.MediaDrmBridge.f(WV.iC, byte[], java.lang.String, int, java.util.HashMap):android.media.MediaDrm$KeyRequest");
    }

    public final String g(String str) {
        MediaDrm mediaDrm = this.a;
        if (mediaDrm == null) {
            Log.e("cr_media", "getPropertyString(" + str + "): MediaDrm is null.");
            return "";
        }
        try {
            return mediaDrm.getPropertyString(str);
        } catch (Exception e) {
            Log.e("cr_media", "Failed to get property ".concat(str), e);
            return "";
        }
    }

    public final String getCurrentHdcpLevel() {
        return g("hdcpLevel");
    }

    public final String getSecurityLevel() {
        return g("securityLevel");
    }

    public final String getVersion() {
        String g = g("version");
        Log.i("cr_media", "Version: " + g);
        if (k()) {
            Log.i("cr_media", "oemCryptoBuildInformation: " + g("oemCryptoBuildInformation"));
        }
        return g;
    }

    public final C1208iC h(byte[] bArr) {
        C1208iC c1208iC;
        if (this.f == null) {
            Log.e("cr_media", "Session doesn't exist because media crypto session is not created.");
            return null;
        }
        C1271jC c1271jC = (C1271jC) this.g.a.get(ByteBuffer.wrap(bArr));
        if (c1271jC == null) {
            c1208iC = null;
        } else {
            c1208iC = c1271jC.a;
        }
        if (c1208iC == null) {
            return null;
        }
        return c1208iC;
    }

    public final boolean j() {
        if (this.c != 0) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        return this.d.equals(l);
    }

    public final void l(int i) {
        if (j()) {
            N.VIJ(29, i, this.c);
        }
    }

    public final void loadSession(byte[] bArr, long j) {
        C1335kC c1335kC = this.g;
        UB ub = new UB(this, j, 0);
        c1335kC.getClass();
        C1143hC c1143hC = new C1143hC(c1335kC, ub);
        C1399lC c1399lC = c1335kC.c;
        long j2 = c1399lC.a;
        if (j2 != -1) {
            N.VJOOO(11, j2, c1399lC, bArr, c1143hC);
        } else {
            c1143hC.a(null);
        }
    }

    public final void m(C1208iC c1208iC, long j, Exception exc) {
        Log.w("cr_media", "Persistent license load failed for session " + c1208iC, exc);
        c(c1208iC);
        C1335kC c1335kC = this.g;
        UB ub = new UB(this, j, 1);
        c1335kC.getClass();
        c1208iC.c = null;
        C1399lC c1399lC = c1335kC.c;
        long j2 = c1399lC.a;
        if (j2 != -1) {
            N.VJOOO(10, j2, c1399lC, c1208iC.a, ub);
        } else {
            ub.a(Boolean.TRUE);
        }
    }

    public final void n(long j, String str, long j2) {
        Log.e("cr_media", "onPromiseRejected: " + str);
        if (j()) {
            N.VJJJOO(0, this.c, j, j2, this, str);
        }
    }

    public final void o(long j, C1208iC c1208iC) {
        if (j()) {
            N.VJJOO(1, this.c, j, this, c1208iC.a);
        }
    }

    public final void p(C1208iC c1208iC, MediaDrm.KeyRequest keyRequest) {
        if (!j()) {
            return;
        }
        N.VIJOOO(5, keyRequest.getRequestType(), this.c, this, c1208iC.a, keyRequest.getData());
    }

    public final void processProvisionResponse(boolean z, byte[] bArr) {
        boolean z2;
        if (this.a != null && z) {
            z2 = r(bArr);
        } else {
            z2 = false;
        }
        boolean z3 = this.e;
        if (!z3) {
            N.VJOZ(21, this.c, this, z2);
            if (!z2) {
                s();
            }
        } else if (!z2) {
            s();
        } else if (!this.j) {
            d();
        } else {
            WB wb = new WB(this);
            C1399lC c1399lC = this.h;
            long j = c1399lC.a;
            if (j != -1) {
                N.VJOO(28, j, c1399lC, wb);
            } else {
                wb.a(Boolean.TRUE);
            }
        }
        if (z3) {
            C0884dC c0884dC = o;
            c0884dC.a = false;
            do {
                ArrayDeque arrayDeque = c0884dC.b;
                if (!arrayDeque.isEmpty()) {
                    Runnable runnable = (Runnable) arrayDeque.element();
                    arrayDeque.remove();
                    runnable.run();
                } else {
                    return;
                }
            } while (!c0884dC.a);
        }
    }

    public final void provision() {
        boolean t;
        if (!this.j) {
            Log.e("cr_media", "Calling provision() without an origin.");
            N.VJOZ(21, this.c, this, false);
            return;
        }
        try {
            byte[] q = q();
            if (q != null) {
                c(new C1208iC(q, q, null));
            }
            N.VJOZ(21, this.c, this, true);
        } catch (NotProvisionedException unused) {
            if (!j()) {
                t = false;
            } else {
                if (this.e) {
                    o.a = true;
                }
                t = t(true);
            }
            if (!t) {
                N.VJOZ(21, this.c, this, false);
            }
        }
    }

    public final byte[] q() {
        try {
            return (byte[]) this.a.openSession().clone();
        } catch (NotProvisionedException e) {
            throw e;
        } catch (MediaDrmException e2) {
            Log.e("cr_media", "Cannot open a new session", e2);
            s();
            return null;
        } catch (RuntimeException e3) {
            Log.e("cr_media", "Cannot open a new session", e3);
            s();
            return null;
        }
    }

    public final boolean r(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                this.a.provideProvisionResponse(bArr);
                return true;
            } catch (DeniedByServerException e) {
                Log.e("cr_media", "failed to provide provision response", e);
                return false;
            } catch (IllegalStateException e2) {
                Log.e("cr_media", "failed to provide provision response", e2);
                return false;
            }
        }
        Log.e("cr_media", "Invalid provision response.");
        return false;
    }

    public final void removeSession(byte[] bArr, long j) {
        C1208iC h = h(bArr);
        if (h == null) {
            n(j, "Session doesn't exist", 1100002L);
            return;
        }
        Log.i("cr_media", "removeSession(" + h + ")");
        C1271jC a = this.g.a(h);
        if (a == null) {
            n(j, "Internal error: No info for session: ".concat(String.valueOf(h)), 1100002L);
            return;
        }
        if (a.c == 1) {
            n(j, "Removing temporary session isn't implemented", 1100007L);
            return;
        }
        C1335kC c1335kC = this.g;
        VB vb = new VB(this, j, h, a);
        C1271jC a2 = c1335kC.a(h);
        a2.c = 3;
        C1208iC c1208iC = a2.a;
        MediaDrmStorageBridge$PersistentInfo mediaDrmStorageBridge$PersistentInfo = new MediaDrmStorageBridge$PersistentInfo(c1208iC.a, c1208iC.c, a2.b, 3);
        C1399lC c1399lC = c1335kC.c;
        long j2 = c1399lC.a;
        if (j2 != -1) {
            N.VJOOO(12, j2, c1399lC, mediaDrmStorageBridge$PersistentInfo, vb);
        } else {
            vb.a(Boolean.FALSE);
        }
    }

    public final void s() {
        C1335kC c1335kC = this.g;
        c1335kC.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = c1335kC.a.values().iterator();
        while (it.hasNext()) {
            arrayList.add(((C1271jC) it.next()).a);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C1208iC c1208iC = (C1208iC) obj;
            Log.i("cr_media", "Force closing session " + c1208iC);
            try {
                this.a.removeKeys(c1208iC.b);
            } catch (Exception e) {
                Log.e("cr_media", "removeKeys failed: ", e);
            }
            c(c1208iC);
            if (j()) {
                N.VJOO(27, this.c, this, c1208iC.a);
            }
        }
        this.g = new C1335kC(this.h);
        C1208iC c1208iC2 = this.f;
        if (c1208iC2 != null) {
            c(c1208iC2);
            this.f = null;
        }
        MediaDrm mediaDrm = this.a;
        if (mediaDrm != null) {
            mediaDrm.release();
            this.a = null;
        }
        MediaCrypto mediaCrypto = this.b;
        if (mediaCrypto != null) {
            mediaCrypto.release();
            this.b = null;
        } else if (j()) {
            N.VJOO(26, this.c, this, null);
        }
    }

    public final boolean setServerCertificate(byte[] bArr) {
        if (!k()) {
            return true;
        }
        try {
            this.a.setPropertyByteArray("serviceCertificate", bArr);
            return true;
        } catch (IllegalArgumentException e) {
            Log.e("cr_media", "Failed to set server certificate", e);
            return false;
        } catch (IllegalStateException e2) {
            Log.e("cr_media", "Failed to set server certificate", e2);
            return false;
        }
    }

    public final boolean t(boolean z) {
        boolean isTransient;
        String str;
        try {
            MediaDrm.ProvisionRequest provisionRequest = this.a.getProvisionRequest();
            if (this.j) {
                str = this.i;
            } else {
                str = "<none>";
            }
            Log.i("cr_media", "Provisioning origin ID " + str);
            N.VJOOO(9, this.c, this, provisionRequest.getDefaultUrl(), provisionRequest.getData());
            return true;
        } catch (MediaDrm.MediaDrmStateException e) {
            Log.e("cr_media", "Failed to get provisioning request", e);
            e.getDiagnosticInfo();
            Log.e("cr_media", "getDiagnosticInfo:");
            e();
            return false;
        } catch (MediaDrm.SessionException e2) {
            if (z && Build.VERSION.SDK_INT >= 31) {
                isTransient = e2.isTransient();
                if (isTransient) {
                    return t(false);
                }
            }
            Log.e("cr_media", "Failed to get provisioning request", e2);
            e();
            return false;
        } catch (IllegalStateException e3) {
            Log.e("cr_media", "Failed to get provisioning request", e3);
            e();
            return false;
        }
    }

    public final void unprovision() {
        if (this.a == null || !this.j) {
            return;
        }
        r(n);
    }

    public final void updateSession(byte[] bArr, byte[] bArr2, long j) {
        MediaDrmBridge mediaDrmBridge;
        int i;
        boolean z;
        byte[] provideKeyResponse;
        if (this.a == null) {
            n(j, "updateSession() called when MediaDrm is null.", 1100001L);
            return;
        }
        C1208iC h = h(bArr);
        if (h == null) {
            n(j, AbstractC0247Jn.a("Invalid session in updateSession: ", C1208iC.a(bArr)), 1100002L);
            return;
        }
        Log.i("cr_media", "updateSession(" + h + ")");
        try {
            C1271jC a = this.g.a(h);
            if (a == null) {
                String concat = "Internal error: No info for session: ".concat(String.valueOf(h));
                mediaDrmBridge = this;
                try {
                    mediaDrmBridge.n(j, concat, 1100002L);
                    return;
                } catch (DeniedByServerException e) {
                    e = e;
                    Log.e("cr_media", "failed to provide key response", e);
                    i = 1100012;
                    mediaDrmBridge.n(j, "Update session failed.", i);
                    s();
                } catch (NotProvisionedException e2) {
                    e = e2;
                    Log.e("cr_media", "failed to provide key response", e);
                    mediaDrmBridge.unprovision();
                    i = 1100003;
                    mediaDrmBridge.n(j, "Update session failed.", i);
                    s();
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    Log.e("cr_media", "failed to provide key response", e);
                    i = 1100006;
                    mediaDrmBridge.n(j, "Update session failed.", i);
                    s();
                } catch (IllegalStateException e4) {
                    e = e4;
                    Log.e("cr_media", "failed to provide key response", e);
                    i = 1100013;
                    mediaDrmBridge.n(j, "Update session failed.", i);
                    s();
                }
            }
            if (a.c == 3) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                this.a.provideKeyResponse(h.c, bArr2);
                provideKeyResponse = null;
            } else {
                provideKeyResponse = this.a.provideKeyResponse(h.b, bArr2);
            }
            mediaDrmBridge = this;
            try {
                C0819cC c0819cC = new C0819cC(mediaDrmBridge, h, j, z2);
                if (z2) {
                    C1335kC c1335kC = mediaDrmBridge.g;
                    c1335kC.getClass();
                    h.c = null;
                    C1399lC c1399lC = c1335kC.c;
                    long j2 = c1399lC.a;
                    if (j2 != -1) {
                        N.VJOOO(10, j2, c1399lC, h.a, c0819cC);
                        return;
                    } else {
                        c0819cC.a(Boolean.TRUE);
                        return;
                    }
                }
                if (a.c == 2 && provideKeyResponse != null && provideKeyResponse.length > 0) {
                    mediaDrmBridge.g.b(h, provideKeyResponse, c0819cC);
                } else {
                    c0819cC.a(Boolean.TRUE);
                }
            } catch (DeniedByServerException e5) {
                e = e5;
                Log.e("cr_media", "failed to provide key response", e);
                i = 1100012;
                mediaDrmBridge.n(j, "Update session failed.", i);
                s();
            } catch (NotProvisionedException e6) {
                e = e6;
                Log.e("cr_media", "failed to provide key response", e);
                mediaDrmBridge.unprovision();
                i = 1100003;
                mediaDrmBridge.n(j, "Update session failed.", i);
                s();
            } catch (IllegalArgumentException e7) {
                e = e7;
                Log.e("cr_media", "failed to provide key response", e);
                i = 1100006;
                mediaDrmBridge.n(j, "Update session failed.", i);
                s();
            } catch (IllegalStateException e8) {
                e = e8;
                Log.e("cr_media", "failed to provide key response", e);
                i = 1100013;
                mediaDrmBridge.n(j, "Update session failed.", i);
                s();
            }
        } catch (DeniedByServerException e9) {
            e = e9;
            mediaDrmBridge = this;
        } catch (NotProvisionedException e10) {
            e = e10;
            mediaDrmBridge = this;
        } catch (IllegalArgumentException e11) {
            e = e11;
            mediaDrmBridge = this;
        } catch (IllegalStateException e12) {
            e = e12;
            mediaDrmBridge = this;
        }
    }
}
