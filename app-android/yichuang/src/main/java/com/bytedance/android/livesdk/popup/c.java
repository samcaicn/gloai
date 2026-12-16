package com.bytedance.android.livesdk.popup;

import android.content.Context;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LivePopup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends b<c> {
    private a a;

    /* compiled from: LivePopup.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void initViews(View view, c cVar);
    }

    @Override // com.bytedance.android.livesdk.popup.b
    public void f() {
    }

    @Override // com.bytedance.android.livesdk.popup.b
    public /* synthetic */ void a(View view, c cVar) {
        a2(view, (c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static c b(Context context) {
        return new c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public c() {
    }

    public c(Context context) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(View view, c cVar) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.initViews(view, cVar);
        }
    }

    public c a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }
}
