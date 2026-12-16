package com.bytedance.sdk.component.log.impl;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LogInternalManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static volatile com.bytedance.sdk.component.log.impl.d.b i;
    private static i k;
    private Context a;
    private com.bytedance.sdk.component.log.impl.c.b.a b;
    private com.bytedance.sdk.component.log.impl.c.b.a c;
    private com.bytedance.sdk.component.log.impl.c.b.a d;
    private com.bytedance.sdk.component.log.impl.c.b.a e;
    private com.bytedance.sdk.component.log.impl.a.e f;
    private boolean g;
    private f h;
    private com.bytedance.sdk.component.log.impl.core.c j;

    public boolean a() {
        return this.g;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public com.bytedance.sdk.component.log.impl.a.e b() {
        return this.f;
    }

    public static com.bytedance.sdk.component.log.impl.d.b c() {
        if (i == null) {
            synchronized (i.class) {
                if (i == null) {
                    i = new com.bytedance.sdk.component.log.impl.d.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        return i;
    }

    public void a(com.bytedance.sdk.component.log.impl.a.e eVar) {
        this.f = (com.bytedance.sdk.component.log.impl.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.log.impl.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Context getContext() {
        return this.a;
    }

    public void a(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private i() {
    }

    public static synchronized i d() {
        i iVar;
        synchronized (i.class) {
            if (k == null) {
                k = new i();
            }
            iVar = k;
        }
        return iVar;
    }

    public void a(com.bytedance.sdk.component.log.impl.core.c cVar) {
        this.j = (com.bytedance.sdk.component.log.impl.core.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.sdk.component.log.impl.core.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.sdk.component.log.impl.core.c e() {
        return this.j;
    }

    public void f() {
        com.bytedance.sdk.component.log.impl.core.d.a.b();
    }

    public void g() {
        com.bytedance.sdk.component.log.impl.core.d.a.c();
    }

    public void a(com.bytedance.sdk.component.log.impl.c.a aVar) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        aVar2.a(System.currentTimeMillis());
        com.bytedance.sdk.component.log.impl.core.d.a.a(aVar2, aVar2.d());
    }

    public void a(String str) {
        com.bytedance.sdk.component.log.impl.e.a.a().a(str);
    }

    public void a(String str, List<String> list, boolean z) {
        com.bytedance.sdk.component.log.impl.e.a.a().a(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    public void a(com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        this.b = aVar;
    }

    public com.bytedance.sdk.component.log.impl.c.b.a h() {
        return this.b;
    }

    public void b(com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        this.c = aVar;
    }

    public com.bytedance.sdk.component.log.impl.c.b.a i() {
        return this.c;
    }

    public void c(com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        this.d = aVar;
    }

    public com.bytedance.sdk.component.log.impl.c.b.a j() {
        return this.d;
    }

    public com.bytedance.sdk.component.log.impl.c.b.a k() {
        return this.e;
    }

    public void d(com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        this.e = aVar;
    }

    public void a(f fVar) {
        this.h = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public f l() {
        return this.h;
    }
}
