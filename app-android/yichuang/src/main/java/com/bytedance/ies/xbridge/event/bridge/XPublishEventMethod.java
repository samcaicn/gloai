package com.bytedance.ies.xbridge.event.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.bridge.IXPublishEventMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: XPublishEventMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XPublishEventMethod;", "Lcom/bytedance/ies/xbridge/event/bridge/IXPublishEventMethod;", "()V", "handle", "", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/event/bridge/XPublishEventMethodParamModel;", "callback", "Lcom/bytedance/ies/xbridge/event/bridge/IXPublishEventMethod$XPublishEventCallback;", "type", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XPublishEventMethod extends IXPublishEventMethod {
    @Override // com.bytedance.ies.xbridge.event.bridge.IXPublishEventMethod
    public void a(XPublishEventMethodParamModel xPublishEventMethodParamModel, IXPublishEventMethod.a aVar, XBridgePlatformType xBridgePlatformType) {
        IXPublishEventMethod.a aVar2 = (IXPublishEventMethod.a) ZeusTransformUtils.wrapperContextForParams(aVar, IXPublishEventMethod.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(xPublishEventMethodParamModel, Api.COL_PARAM);
        l.d(aVar2, "callback");
        l.d(xBridgePlatformType, "type");
        EventCenter.a(new Event(xPublishEventMethodParamModel.getD(), xPublishEventMethodParamModel.getE(), xPublishEventMethodParamModel.getC()));
        IXPublishEventMethod.a.C0071a.a(aVar2, new XPublishEventMethodResultModel(), null, 2, null);
    }
}
