package com.bytedance.bdinstall.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.bdinstall.h.a.g;
import com.bytedance.bdinstall.h.k;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OnePlusOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q implements k {
    private final k a;
    private com.bytedance.bdinstall.l.r<Boolean> b;

    static /* synthetic */ String a(q qVar, Context context) {
        return qVar.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new com.bytedance.bdinstall.l.r<Boolean>() { // from class: com.bytedance.bdinstall.h.q.1
            @Override // com.bytedance.bdinstall.l.r
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean create(Object... objArr) {
                long j;
                try {
                    PackageInfo packageInfo = ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getPackageInfo("com.heytap.openid", 0);
                    if (packageInfo == null) {
                        return false;
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        j = packageInfo.getLongVersionCode();
                    } else {
                        j = packageInfo.versionCode;
                    }
                    return Boolean.valueOf(j >= 1);
                } catch (Exception unused) {
                    return false;
                }
            }
        };
        this.a = kVar2;
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.b.get(context2), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a != null && !bool.booleanValue()) {
            return a(this.a, context2);
        }
        return bool.booleanValue();
    }

    @Override // com.bytedance.bdinstall.h.k
    public k.a c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a != null && !((Boolean) ZeusTransformUtils.preCheckCast(this.b.get(new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return this.a.c(context2);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String str = (String) ZeusTransformUtils.preCheckCast(new t(context2, intent, new t.b<com.bytedance.bdinstall.h.a.g, String>(this, context2) { // from class: com.bytedance.bdinstall.h.q.2
            final /* synthetic */ Context a;
            final /* synthetic */ q b;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ String a(com.bytedance.bdinstall.h.a.g gVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.a.g) ZeusTransformUtils.preCheckCast(gVar, com.bytedance.bdinstall.h.a.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.a.g b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.a.g a(IBinder iBinder) {
                return g.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public String a2(com.bytedance.bdinstall.h.a.g gVar) throws Exception {
                com.bytedance.bdinstall.h.a.g gVar2 = (com.bytedance.bdinstall.h.a.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.bdinstall.h.a.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (gVar2 == null) {
                    return null;
                }
                String a = q.a(this.b, this.a);
                if (TextUtils.isEmpty(a)) {
                    return null;
                }
                return gVar2.a(this.a.getPackageName(), a, "OUID");
            }
        }).a(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k.a aVar = new k.a();
        aVar.b = str;
        return aVar;
    }

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return (this.a == null || ((Boolean) ZeusTransformUtils.preCheckCast(this.b.get(new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? "OnePlus/Oppo" : this.a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:11:0x002f, B:13:0x0037, B:15:0x0043, B:17:0x0059), top: B:10:0x002f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            android.content.Context r8 = (android.content.Context) r8
            r0 = 0
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: java.lang.Exception -> L1e
            java.lang.String r8 = r8.getPackageName()     // Catch: java.lang.Exception -> L1e
            r2 = 64
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r8, r2)     // Catch: java.lang.Exception -> L1e
            if (r8 == 0) goto L22
            android.content.pm.Signature[] r8 = r8.signatures     // Catch: java.lang.Exception -> L1e
            goto L23
        L1e:
            r8 = move-exception
            r8.printStackTrace()
        L22:
            r8 = r0
        L23:
            if (r8 == 0) goto L62
            int r1 = r8.length
            if (r1 <= 0) goto L62
            r1 = 0
            r8 = r8[r1]
            byte[] r8 = r8.toByteArray()
            java.lang.String r2 = "SHA1"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Exception -> L5e
            if (r2 == 0) goto L62
            byte[] r8 = r2.digest(r8)     // Catch: java.lang.Exception -> L5e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5e
            r2.<init>()     // Catch: java.lang.Exception -> L5e
            int r3 = r8.length     // Catch: java.lang.Exception -> L5e
        L41:
            if (r1 >= r3) goto L59
            r4 = r8[r1]     // Catch: java.lang.Exception -> L5e
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | 256(0x100, float:3.59E-43)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)     // Catch: java.lang.Exception -> L5e
            r5 = 3
            r6 = 1
            java.lang.String r4 = r4.substring(r6, r5)     // Catch: java.lang.Exception -> L5e
            r2.append(r4)     // Catch: java.lang.Exception -> L5e
            int r1 = r1 + 1
            goto L41
        L59:
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Exception -> L5e
            return r8
        L5e:
            r8 = move-exception
            r8.printStackTrace()
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.h.q.a(android.content.Context):java.lang.String");
    }

    @Proxy("support")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"com.bytedance.bdinstall.oaid.OaidApi"})
    public static boolean a(k kVar, Context context) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(kVar2.b(context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
