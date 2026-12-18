package com.bytedance.sdk.open.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a_;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.b.a;
import com.bytedance.sdk.open.douyin.ui.DouYinWebAuthorizeActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    protected final String a;
    protected final WeakReference<Activity> b;
    protected final com.bytedance.sdk.open.aweme.authorize.a c;
    protected final com.bytedance.sdk.open.aweme.e.c d;
    protected final com.bytedance.sdk.open.douyin.f e;
    protected final com.bytedance.sdk.open.douyin.e f;
    protected final com.bytedance.sdk.open.aweme.b.c g;
    private Map<Integer, com.bytedance.sdk.open.aweme.a_.a.b> h;

    public d(Activity activity, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = new HashMap(4);
        this.b = new WeakReference<>(activity2);
        this.a = str;
        this.c = new com.bytedance.sdk.open.aweme.authorize.a(str);
        this.d = new com.bytedance.sdk.open.aweme.e.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activity2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        this.e = new com.bytedance.sdk.open.douyin.f(str);
        this.f = new com.bytedance.sdk.open.douyin.e(str);
        this.g = new com.bytedance.sdk.open.aweme.b.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(activity2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        this.h.put(1, new com.bytedance.sdk.open.aweme.authorize.a_.a());
        this.h.put(2, new com.bytedance.sdk.open.aweme.e.b());
        this.h.put(3, new com.bytedance.sdk.open.aweme.b.b());
    }

    public boolean a(int i, int i2, a.EnumC0095a enumC0095a) {
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            return false;
        }
        Iterator<f> it = glide.a((Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), enumC0095a).iterator();
        while (it.hasNext()) {
            if (((f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(Intent intent, com.bytedance.sdk.open.aweme.a_.a.a aVar) {
        com.bytedance.sdk.open.aweme.a_.a.a aVar2 = (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a_.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return false;
        }
        if (intent == null) {
            aVar2.a(intent);
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            aVar2.a(intent);
            return false;
        }
        int i = extras.getInt("_bytedance_params_type");
        if (i == 0) {
            i = extras.getInt("_aweme_open_sdk_params_type");
        }
        switch (i) {
            case 1:
            case 2:
                return ((com.bytedance.sdk.open.aweme.a_.a.b) ZeusTransformUtils.preCheckCast(this.h.get(1), com.bytedance.sdk.open.aweme.a_.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, extras, aVar2);
            case 3:
            case 4:
                return ((com.bytedance.sdk.open.aweme.a_.a.b) ZeusTransformUtils.preCheckCast(this.h.get(2), com.bytedance.sdk.open.aweme.a_.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, extras, aVar2);
            case 5:
            case 6:
                return new c().a(i, extras, aVar2);
            case 7:
            case 8:
                return new b().a(i, extras, aVar2);
            case 9:
            case 10:
                return ((com.bytedance.sdk.open.aweme.a_.a.b) ZeusTransformUtils.preCheckCast(this.h.get(3), com.bytedance.sdk.open.aweme.a_.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, extras, aVar2);
            default:
                com.bytedance.sdk.open.aweme.f.d_.c("DouYinOpenBaseApiImpl", "handleIntent: unknown type " + i);
                return ((com.bytedance.sdk.open.aweme.a_.a.b) ZeusTransformUtils.preCheckCast(this.h.get(1), com.bytedance.sdk.open.aweme.a_.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, extras, aVar2);
        }
    }

    public boolean a(Authorization.Request request, a.EnumC0095a enumC0095a) {
        com.bytedance.sdk.open.aweme.d.a_.a("auth");
        if (request == null) {
            return false;
        }
        com.bytedance.sdk.open.aweme.c.b bVar = new com.bytedance.sdk.open.aweme.c.b(this.a, "opensdk-china-external", "0.2.0.10", "douyinapi.DouYinEntryActivity");
        com.bytedance.sdk.open.aweme.c.a_.b.a(bVar.a(), "auth");
        if (a(bVar, request, enumC0095a)) {
            return true;
        }
        bVar.a().a("call_host_name", HotsoonAd.AdType.TYPE_SDK);
        if (a(request, bVar)) {
            return true;
        }
        return b(request, bVar);
    }

    public boolean a(Authorization.Request request, com.bytedance.sdk.open.aweme.c.b bVar) {
        return false;
    }

    public boolean a(a.C0097a c0097a, a.EnumC0095a enumC0095a) {
        com.bytedance.sdk.open.aweme.d.a_.a("common");
        if (c0097a == null) {
            return false;
        }
        com.bytedance.sdk.open.aweme.c.b bVar = new com.bytedance.sdk.open.aweme.c.b(this.a, "opensdk-china-external", "0.2.0.10", "douyinapi.DouYinEntryActivity");
        com.bytedance.sdk.open.aweme.c.a_.b.a(bVar.a(), "common");
        int i = c0097a.b;
        Iterator<f> it = glide.a((Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), enumC0095a).iterator();
        while (it.hasNext()) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (fVar.a(5, Math.max(com.bytedance.sdk.open.aweme.b.a.a(i), c0097a.d))) {
                bVar.b = fVar.c(5);
                bVar.a = fVar.c();
                bVar.a().a("call_host_name", fVar.b());
                return this.g.a((Activity) ZeusTransformUtils.preCheckCast(this.b.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), c0097a, bVar);
            }
        }
        return false;
    }

    public boolean a(com.bytedance.sdk.open.aweme.c.b bVar, Authorization.Request request, a.EnumC0095a enumC0095a) {
        Iterator<f> it = glide.a((Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), enumC0095a).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            boolean a = fVar.a(1, 1);
            if ((!TextUtils.equals(fVar.b(), "douyinLite") || request.isSupportLite) && a) {
                bVar.b = fVar.c(1);
                bVar.a = fVar.c();
                bVar.a().a("call_host_name", fVar.b());
                return this.c.a((Activity) ZeusTransformUtils.preCheckCast(this.b.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), request, bVar);
            }
        }
    }

    public boolean b(Authorization.Request request, com.bytedance.sdk.open.aweme.c.b bVar) {
        request.openExtraData = bVar.a();
        return this.c.a((Activity) ZeusTransformUtils.preCheckCast(this.b.get(), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), DouYinWebAuthorizeActivity.class, request);
    }
}
