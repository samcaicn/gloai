package com.bytedance.bdinstall.h;

import android.content.Context;
import com.bytedance.bdinstall.h.k;

/* compiled from: PicoOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r implements k {
    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Pico";
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    @Override // com.bytedance.bdinstall.h.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdinstall.h.k.a c(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            com.bytedance.bdinstall.h.r$a r0 = new com.bytedance.bdinstall.h.r$a
            r0.<init>()
            r1 = 0
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.lang.Throwable -> L34 android.os.RemoteException -> L36
            java.lang.String r2 = "content://com.pico.idprovider"
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L34 android.os.RemoteException -> L36
            android.content.ContentProviderClient r5 = r5.acquireUnstableContentProviderClient(r2)     // Catch: java.lang.Throwable -> L34 android.os.RemoteException -> L36
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: android.os.RemoteException -> L32 java.lang.Throwable -> L55
            r3 = 17
            if (r2 < r3) goto L2b
            java.lang.String r2 = "request_oaid"
            android.os.Bundle r2 = r5.call(r2, r1, r1)     // Catch: android.os.RemoteException -> L32 java.lang.Throwable -> L55
            goto L2c
        L2b:
            r2 = r1
        L2c:
            if (r5 == 0) goto L41
            r5.close()
            goto L41
        L32:
            r2 = move-exception
            goto L38
        L34:
            r0 = move-exception
            goto L57
        L36:
            r2 = move-exception
            r5 = r1
        L38:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L40
            r5.close()
        L40:
            r2 = r1
        L41:
            if (r2 == 0) goto L54
            java.lang.String r5 = "oaid"
            java.lang.String r5 = r2.getString(r5, r1)
            r0.b = r5
            r5 = 0
            java.lang.String r1 = "forbidden"
            boolean r5 = r2.getBoolean(r1, r5)
            r0.c = r5
        L54:
            return r0
        L55:
            r0 = move-exception
            r1 = r5
        L57:
            if (r1 == 0) goto L5c
            r1.close()
        L5c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.h.r.c(android.content.Context):com.bytedance.bdinstall.h.k$a");
    }

    /* compiled from: PicoOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class a extends k.a {
        a() {
        }
    }
}
