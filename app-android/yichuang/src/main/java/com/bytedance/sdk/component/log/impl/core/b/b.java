package com.bytedance.sdk.component.log.impl.core.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.a.a.f;
import com.bytedance.sdk.component.log.impl.b.c;
import com.bytedance.sdk.component.log.impl.g;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OverSeasEventProviderImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static g a;

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public static g a(Context context) {
        try {
            c.a("getResolver");
            if (a == null) {
                a = i.d().l().getOverSeaListener();
            }
        } catch (Exception unused) {
        }
        return a;
    }

    public static void a(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        try {
            c.a("dispatch event getResolver before");
            g a2 = a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            c.a("dispatch event getResolver end");
            if (a2 != null) {
                Uri parse = Uri.parse(a() + "adLogDispatch?event=" + f.a(aVar2.f()));
                c.a("dispatch event getType:");
                a2.getType(parse);
                c.a("dispatch event getType end ");
            }
        } catch (Throwable th) {
            c.b("dispatch event Throwable:" + th.toString());
        }
    }

    private static String a() {
        return com.bytedance.sdk.component.log.impl.a.a.g.b + "/ad_log_event/";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003c, code lost:
    
        if (r0.equals("adLogStop") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getType(android.net.Uri r8) {
        /*
            r7 = this;
            java.lang.String r0 = "OverSeasEventProviderImpl#gettype()"
            com.bytedance.sdk.component.log.impl.b.c.a(r0)
            java.lang.String r0 = r8.getPath()
            java.lang.String r1 = "/"
            java.lang.String[] r0 = r0.split(r1)
            r1 = 2
            r0 = r0[r1]
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = 0
            r4 = -1
            switch(r2) {
                case -482705237: goto L4a;
                case -171493183: goto L3f;
                case 964299715: goto L36;
                case 1025736635: goto L2b;
                case 1131732929: goto L20;
                default: goto L1e;
            }
        L1e:
            r1 = -1
            goto L54
        L20:
            java.lang.String r1 = "trackAdUrl"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L29
            goto L1e
        L29:
            r1 = 4
            goto L54
        L2b:
            java.lang.String r1 = "adLogDispatch"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            goto L1e
        L34:
            r1 = 3
            goto L54
        L36:
            java.lang.String r2 = "adLogStop"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L54
            goto L1e
        L3f:
            java.lang.String r1 = "adLogStart"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L1e
        L48:
            r1 = 1
            goto L54
        L4a:
            java.lang.String r1 = "trackAdFailed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L53
            goto L1e
        L53:
            r1 = 0
        L54:
            java.lang.String r0 = "did"
            java.lang.String r2 = "EventProviderImpl"
            switch(r1) {
                case 0: goto Le4;
                case 1: goto Ld7;
                case 2: goto Lca;
                case 3: goto La9;
                case 4: goto L5d;
                default: goto L5b;
            }
        L5b:
            goto Lef
        L5d:
            java.lang.String r1 = "dispatch FUN_TRACK_URL"
            com.bytedance.sdk.component.log.impl.b.c.a(r2, r1)
            java.lang.String r0 = r8.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r1 = "replace"
            java.lang.String r1 = r8.getQueryParameter(r1)     // Catch: java.lang.Throwable -> Lef
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> Lef
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> Lef
            java.lang.String r2 = "track"
            java.lang.String r8 = r8.getQueryParameter(r2)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r8 = com.bytedance.sdk.component.log.impl.a.a.f.b(r8)     // Catch: java.lang.Throwable -> Lef
            java.lang.String r2 = ","
            java.lang.String[] r8 = r8.split(r2)     // Catch: java.lang.Throwable -> Lef
            int r2 = r8.length     // Catch: java.lang.Throwable -> Lef
            if (r2 <= 0) goto Lef
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lef
            r2.<init>()     // Catch: java.lang.Throwable -> Lef
            int r4 = r8.length     // Catch: java.lang.Throwable -> Lef
        L8d:
            if (r3 >= r4) goto La1
            r5 = r8[r3]     // Catch: java.lang.Throwable -> Lef
            java.lang.String r5 = com.bytedance.sdk.component.log.impl.a.a.f.b(r5)     // Catch: java.lang.Throwable -> Lef
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> Lef
            if (r6 != 0) goto L9e
            r2.add(r5)     // Catch: java.lang.Throwable -> Lef
        L9e:
            int r3 = r3 + 1
            goto L8d
        La1:
            com.bytedance.sdk.component.log.impl.e.b r8 = com.bytedance.sdk.component.log.impl.e.a.a()     // Catch: java.lang.Throwable -> Lef
            r8.a(r0, r2, r1)     // Catch: java.lang.Throwable -> Lef
            goto Lef
        La9:
            java.lang.String r0 = "dispatch FUN_AD_EVENT_DISPATCH"
            com.bytedance.sdk.component.log.impl.b.c.a(r2, r0)
            java.lang.String r0 = "event"
            java.lang.String r8 = r8.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto Lef
            java.lang.String r8 = com.bytedance.sdk.component.log.impl.a.a.f.b(r8)
            com.bytedance.sdk.component.log.impl.c.a r8 = com.bytedance.sdk.component.log.impl.c.a.a.c(r8)
            if (r8 == 0) goto Lef
            com.bytedance.sdk.component.log.impl.d r0 = com.bytedance.sdk.component.log.impl.d.a
            r0.a(r8)
            goto Lef
        Lca:
            java.lang.String r8 = "====ad event function will be stop===="
            com.bytedance.sdk.component.log.impl.b.c.a(r2, r8)
            com.bytedance.sdk.component.log.impl.i r8 = com.bytedance.sdk.component.log.impl.i.d()
            r8.g()
            goto Lef
        Ld7:
            java.lang.String r8 = "EventProviderImpl====ad event function will be start===="
            com.bytedance.sdk.component.log.impl.b.c.a(r8)
            com.bytedance.sdk.component.log.impl.i r8 = com.bytedance.sdk.component.log.impl.i.d()
            r8.f()
            goto Lef
        Le4:
            java.lang.String r8 = r8.getQueryParameter(r0)
            com.bytedance.sdk.component.log.impl.e.b r0 = com.bytedance.sdk.component.log.impl.e.a.a()
            r0.a(r8)
        Lef:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.log.impl.core.b.b.getType(android.net.Uri):java.lang.String");
    }
}
