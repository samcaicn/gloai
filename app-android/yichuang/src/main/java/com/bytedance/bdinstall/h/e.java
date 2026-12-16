package com.bytedance.bdinstall.h;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.h.b.a;
import com.bytedance.bdinstall.h.k;
import com.bytedance.bdinstall.h.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HWOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e implements k {
    private static final com.bytedance.bdinstall.l.r<Boolean> a = new com.bytedance.bdinstall.l.r<Boolean>() { // from class: com.bytedance.bdinstall.h.e.1
        @Override // com.bytedance.bdinstall.l.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean create(Object... objArr) {
            return Boolean.valueOf(j.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "com.huawei.hwid"));
        }
    };

    @Override // com.bytedance.bdinstall.h.k
    public String b() {
        return "Huawei";
    }

    @Override // com.bytedance.bdinstall.h.k
    public /* synthetic */ k.a c(Context context) {
        return d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(a.get(context2), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    @Override // com.bytedance.bdinstall.h.k
    public boolean b(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public a d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = new a();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String string = Settings.Global.getString(context2.getContentResolver(), "pps_oaid");
                String string2 = Settings.Global.getString(context2.getContentResolver(), "pps_track_limit");
                if (!TextUtils.isEmpty(string)) {
                    aVar.b = string;
                    aVar.c = Boolean.parseBoolean(string2);
                    aVar.a = 202003021704L;
                    return aVar;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        Pair<String, Boolean> f = f(context2);
        if (f != null) {
            aVar.b = (String) ZeusTransformUtils.preCheckCast(f.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            aVar.c = ((Boolean) ZeusTransformUtils.preCheckCast(f.second, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
            aVar.a = e(context2);
        }
        return aVar;
    }

    private static int e(Context context) {
        try {
            PackageInfo packageInfo = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getPackageInfo("com.huawei.hwid", 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static Pair<String, Boolean> f(Context context) {
        return (Pair) ZeusTransformUtils.preCheckCast(new t((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid"), new t.b<com.bytedance.bdinstall.h.b.a, Pair<String, Boolean>>() { // from class: com.bytedance.bdinstall.h.e.2
            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ Pair<String, Boolean> a(com.bytedance.bdinstall.h.b.a aVar) throws Exception {
                return a2((com.bytedance.bdinstall.h.b.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.h.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.bdinstall.h.t.b
            public /* synthetic */ com.bytedance.bdinstall.h.b.a b(IBinder iBinder) {
                return a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public com.bytedance.bdinstall.h.b.a a(IBinder iBinder) {
                return a.AbstractBinderC0050a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public Pair<String, Boolean> a2(com.bytedance.bdinstall.h.b.a aVar) throws Exception {
                com.bytedance.bdinstall.h.b.a aVar2 = (com.bytedance.bdinstall.h.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.h.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar2 == null) {
                    return null;
                }
                return new Pair<>(aVar2.a(), Boolean.valueOf(aVar2.b()));
            }
        }).a(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HWOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends k.a {
        long a = 0;

        a() {
        }
    }
}
