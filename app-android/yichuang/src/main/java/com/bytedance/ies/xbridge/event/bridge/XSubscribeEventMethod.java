package com.bytedance.ies.xbridge.event.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.a.a;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.event.bridge.IXSubscribeEventMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: XSubscribeEventMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XSubscribeEventMethod;", "Lcom/bytedance/ies/xbridge/event/bridge/IXSubscribeEventMethod;", "()V", "getContainerId", "", "getHostContainerID", "Lcom/bytedance/ies/xbridge/api/IContainerIDProvider;", "handle", "", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/event/bridge/XSubscribeEventMethodParamModel;", "callback", "Lcom/bytedance/ies/xbridge/event/bridge/IXSubscribeEventMethod$XSubscribeEventCallback;", "type", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "release", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XSubscribeEventMethod extends IXSubscribeEventMethod {
    private final IContainerIDProvider a() {
        return (IContainerIDProvider) ZeusTransformUtils.preCheckCast(provideContext(IContainerIDProvider.class), IContainerIDProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final String b() {
        String a;
        IContainerIDProvider a2 = a();
        return (a2 == null || (a = a2.a()) == null) ? "" : a;
    }

    @Override // com.bytedance.ies.xbridge.event.bridge.IXSubscribeEventMethod
    public void a(XSubscribeEventMethodParamModel xSubscribeEventMethodParamModel, IXSubscribeEventMethod.a aVar, XBridgePlatformType xBridgePlatformType) {
        IXSubscribeEventMethod.a aVar2 = (IXSubscribeEventMethod.a) ZeusTransformUtils.wrapperContextForParams(aVar, IXSubscribeEventMethod.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(xSubscribeEventMethodParamModel, Api.COL_PARAM);
        l.d(aVar2, "callback");
        l.d(xBridgePlatformType, "type");
        String b = b();
        String c = xSubscribeEventMethodParamModel.getC();
        long d = xSubscribeEventMethodParamModel.getD();
        XBridgeMethod.e eVar = (XBridgeMethod.e) ZeusTransformUtils.preCheckCast(provideContext(XBridgeMethod.e.class), XBridgeMethod.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar3 = (a) ZeusTransformUtils.preCheckCast(provideContext(a.class), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        EventCenter.a(new Subscriber(b, d, eVar, aVar3 != null ? aVar3.b() : null), c);
        IXSubscribeEventMethod.a.C0072a.a(aVar2, new XSubscribeEventMethodResultModel(), null, 2, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public void release() {
        super.release();
        EventCenter.a(b());
    }
}
