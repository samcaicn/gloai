package com.bytedance.sdk.component.log.impl;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EventMultiUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static final d a = new d();

    public void a(a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b(aVar, context2);
        i.d().a(context2);
        i.d().a(aVar.g());
        i.d().a(aVar.d());
        i.d().b(aVar.e());
        i.d().c(aVar.f());
        i.d().d(aVar.c());
        i.d().a(aVar.a() == null ? com.bytedance.sdk.component.log.impl.a_.a.e.a : aVar.a());
        i.d().a(aVar.h());
        i.d().a(aVar.b());
    }

    private void b(a aVar, Context context) {
        c.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context == null");
        c.a(aVar, "AdLogConfig == null");
        c.a(aVar.b(), "AdLogDepend ==null");
    }

    public void a(com.bytedance.sdk.component.log.impl.c_.a aVar) {
        b((com.bytedance.sdk.component.log.impl.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void b(com.bytedance.sdk.component.log.impl.c_.a aVar) {
        com.bytedance.sdk.component.log.impl.c_.a aVar2 = (com.bytedance.sdk.component.log.impl.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.log.impl.b.c.a("dispatchEvent 1");
        if (aVar2 == null) {
            return;
        }
        if (i.d().a()) {
            boolean a2 = j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            com.bytedance.sdk.component.log.impl.b.c.a("dispatchEvent 2 mainProcess:" + a2);
            if (a2) {
                i.d().a(aVar2);
                return;
            } else {
                i.d().l().providerLogExecutor().execute(new com.bytedance.sdk.component.log.impl.d_.i(this, "dispatchEvent", aVar2) { // from class: com.bytedance.sdk.component.log.impl.d_.1
                    final /* synthetic */ com.bytedance.sdk.component.log.impl.c_.a a;
                    final /* synthetic */ d b;

                    {
                        com.bytedance.sdk.component.log.impl.c_.a aVar3 = (com.bytedance.sdk.component.log.impl.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.sdk.component.log.impl.c_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b = this;
                        this.a = aVar3;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.log.impl.b.c.a("sub thread dispatch");
                        if (i.d().l().sdkType() == 0) {
                            com.bytedance.sdk.component.log.impl.core.b.a.a(this.a);
                        } else if (i.d().l().sdkType() == 1) {
                            com.bytedance.sdk.component.log.impl.core.b.b.a(this.a);
                        }
                    }
                });
                return;
            }
        }
        i.d().a(aVar2);
    }
}
