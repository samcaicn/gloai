package com.bytedance.bdinstall.h;

import android.content.Context;
import android.os.SystemProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OaidVivoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class p implements k {
    private static final com.bytedance.bdinstall.l.r<Boolean> a = new com.bytedance.bdinstall.l.r<Boolean>() { // from class: com.bytedance.bdinstall.h.p.1
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean create(Object... objArr) {
            return Boolean.valueOf("1".equals(p.b("persist.sys.identifierid.supported", Room.USER_FROM_TIMELINE)));
        }
    };

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Vivo";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(a.get(new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        return a();
    }

    @Override // com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k.a aVar = new k.a();
        aVar.b = query(context2, 0, null);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, String str2) {
        try {
            return SystemProperties.get(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String query(android.content.Context r9, int r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "OaidVivo#query close cursor exception."
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r1, r2)
            android.content.Context r9 = (android.content.Context) r9
            r1 = 0
            if (r10 == 0) goto L43
            r2 = 1
            if (r10 == r2) goto L2d
            r2 = 2
            if (r10 == r2) goto L17
            r3 = r1
            goto L4a
        L17:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r2 = "content://com.vivo.vms.IdProvider/IdentifierId/AAID_"
            r10.append(r2)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.net.Uri r10 = android.net.Uri.parse(r10)
            goto L49
        L2d:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r2 = "content://com.vivo.vms.IdProvider/IdentifierId/VAID_"
            r10.append(r2)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.net.Uri r10 = android.net.Uri.parse(r10)
            goto L49
        L43:
            java.lang.String r10 = "content://com.vivo.vms.IdProvider/IdentifierId/OAID"
            android.net.Uri r10 = android.net.Uri.parse(r10)
        L49:
            r3 = r10
        L4a:
            if (r3 == 0) goto Ld6
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r8 = "com.byted.broadcast.lite"
            android.database.Cursor r9 = com.volcengine.zeus.transform.ZeusProviderTransform.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L8e
            if (r9 == 0) goto L6f
            boolean r10 = r9.moveToNext()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lb7
            if (r10 == 0) goto L6f
            java.lang.String r10 = "value"
            int r10 = r9.getColumnIndex(r10)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lb7
            java.lang.String r1 = r9.getString(r10)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lb7
            goto L6f
        L6d:
            r10 = move-exception
            goto L90
        L6f:
            if (r9 == 0) goto Ld6
            r9.close()     // Catch: java.lang.Exception -> L75
            goto Ld6
        L75:
            r9 = move-exception
            r9.printStackTrace()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
        L7e:
            r10.append(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.bytedance.bdinstall.q.a(r9)
            goto Ld6
        L8c:
            r10 = move-exception
            goto Lb9
        L8e:
            r10 = move-exception
            r9 = r1
        L90:
            r10.printStackTrace()     // Catch: java.lang.Throwable -> Lb7
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb7
            r11.<init>()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r2 = "OaidVivo#query"
            r11.append(r2)     // Catch: java.lang.Throwable -> Lb7
            r11.append(r10)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.bdinstall.q.a(r10)     // Catch: java.lang.Throwable -> Lb7
            if (r9 == 0) goto Ld6
            r9.close()     // Catch: java.lang.Exception -> Lad
            goto Ld6
        Lad:
            r9 = move-exception
            r9.printStackTrace()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            goto L7e
        Lb7:
            r10 = move-exception
            r1 = r9
        Lb9:
            if (r1 == 0) goto Ld5
            r1.close()     // Catch: java.lang.Exception -> Lbf
            goto Ld5
        Lbf:
            r9 = move-exception
            r9.printStackTrace()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r0)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            com.bytedance.bdinstall.q.a(r9)
        Ld5:
            throw r10
        Ld6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.h.p.query(android.content.Context, int, java.lang.String):java.lang.String");
    }
}
