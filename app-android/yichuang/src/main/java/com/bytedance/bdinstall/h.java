package com.bytedance.bdinstall;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppVersionCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h {
    private final String a;
    private final String b;
    private final long c;
    private final long d;
    private final long e;
    private final Context f;
    private final com.bytedance.bdinstall.l.r<PackageInfo> g = new com.bytedance.bdinstall.l.r<PackageInfo>() { // from class: com.bytedance.bdinstall.h.1
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PackageInfo create(Object... objArr) {
            try {
                return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.this.f, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getPackageInfo(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h.this.f, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName(), 0);
            } catch (Throwable th) {
                q.b("AppVersionCompat#getPackageInfo error", th);
                return null;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(k kVar) {
        this.f = ZeusTransformUtils.wrapperContext(kVar.n, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = kVar.q;
        this.b = TextUtils.isEmpty(kVar.r) ? "" : kVar.r;
        this.c = kVar.s;
        this.d = kVar.t;
        this.e = kVar.u;
    }

    public String a() {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(this.a) && (packageInfo = (PackageInfo) ZeusTransformUtils.preCheckCast(this.g.get(new Object[0]), PackageInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return packageInfo.versionName;
        }
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public long c() {
        PackageInfo packageInfo;
        if (this.c == 0 && (packageInfo = (PackageInfo) ZeusTransformUtils.preCheckCast(this.g.get(new Object[0]), PackageInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return packageInfo.versionCode;
        }
        return this.c;
    }

    public long d() {
        PackageInfo packageInfo;
        if (this.d == 0 && (packageInfo = (PackageInfo) ZeusTransformUtils.preCheckCast(this.g.get(new Object[0]), PackageInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return packageInfo.versionCode;
        }
        return this.d;
    }

    public long e() {
        PackageInfo packageInfo;
        if (this.e == 0 && (packageInfo = (PackageInfo) ZeusTransformUtils.preCheckCast(this.g.get(new Object[0]), PackageInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return packageInfo.versionCode;
        }
        return this.e;
    }
}
