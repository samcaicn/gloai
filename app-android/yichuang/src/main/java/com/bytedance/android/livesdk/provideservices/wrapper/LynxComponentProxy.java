package com.bytedance.android.livesdk.provideservices.wrapper;

import android.view.View;
import com.bytedance.android.live.lynx.a.a;
import com.bytedance.android.livesdkapi.service.IExternalLynxComponent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxComponentProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J0\u0010\u0011\u001a\u00020\b\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r2\u0006\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r0\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J(\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0016J'\u0010\u0019\u001a\u00020\b\"\b\b\u0000\u0010\u001a*\u00020\u00182\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u0002H\u001aH\u0016¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\b2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0016J0\u0010\u001e\u001a\u00020\b2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/wrapper/LynxComponentProxy;", "Lcom/bytedance/android/livesdkapi/service/IExternalLynxComponent;", "liveLynx", "Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;", "(Lcom/bytedance/android/live/lynx/api/ILiveLynxComponent;)V", "getHybridView", "Landroid/view/View;", "loadUrl", "", "url", "", "registerStatefulMethod", "P", "R", "name", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "registerStatelessMethod", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "renderTemplate", "args", "", "", "sendJsEvent", "T", Api.KEY_V1, Api.COL_PARAM, "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "toTemplate", "", "templateAlias", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provideservices.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxComponentProxy implements IExternalLynxComponent {
    private final a a;

    public LynxComponentProxy(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "liveLynx");
        this.a = aVar2;
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public <P, R> void registerStatelessMethod(String str, f<P, R> fVar) {
        l.d(str, "name");
        l.d(fVar, "method");
        this.a.a(str, fVar);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public <P, R> void registerStatefulMethod(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "name");
        l.d(bVar2, "method");
        this.a.a(str, bVar2);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public View getHybridView() {
        return this.a.a();
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void loadUrl(String url) {
        l.d(url, "url");
        this.a.a(url);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void reload() {
        this.a.f();
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void release() {
        this.a.e();
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void renderTemplate(String url, Map<String, ? extends Object> args) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(args, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(url, "url");
        this.a.a(url, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void updateData(Map<String, ? extends Object> args) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(args, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map, "args");
        this.a.a(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public void updateData(Map<String, ? extends Object> args, boolean toTemplate, String templateAlias) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(args, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map, "args");
        this.a.a(map, toTemplate, templateAlias);
    }

    @Override // com.bytedance.android.livesdkapi.service.IExternalLynxComponent
    public <T> void sendJsEvent(String event, T params) {
        l.d(event, Api.KEY_V1);
        l.d(params, Api.COL_PARAM);
        this.a.a(event, params);
    }
}
