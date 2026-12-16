package com.bytedance.ies.xbridge.event.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IXUnsubscribeEventMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H&R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/IXUnsubscribeEventMethod;", "Lcom/bytedance/ies/xbridge/bridgeInterfaces/XCoreBridgeMethod;", "()V", "access", "Lcom/bytedance/ies/xbridge/XBridgeMethod$Access;", "getAccess", "()Lcom/bytedance/ies/xbridge/XBridgeMethod$Access;", "name", "", "getName", "()Ljava/lang/String;", "handle", "", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/XReadableMap;", "callback", "Lcom/bytedance/ies/xbridge/XBridgeMethod$Callback;", "type", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "Lcom/bytedance/ies/xbridge/event/bridge/XUnsubscribeEventMethodParamModel;", "Lcom/bytedance/ies/xbridge/event/bridge/IXUnsubscribeEventMethod$XUnsubscribeEventCallback;", "XUnsubscribeEventCallback", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class IXUnsubscribeEventMethod extends XCoreBridgeMethod {
    private final XBridgeMethod.a b = XBridgeMethod.a.PUBLIC;
    private final String c = "x.unsubscribeEvent";

    public abstract void a(XUnsubscribeEventMethodParamModel xUnsubscribeEventMethodParamModel, a aVar, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    /* renamed from: getAccess, reason: from getter */
    public XBridgeMethod.a getB() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /* renamed from: getName, reason: from getter */
    public String getC() {
        return this.c;
    }

    /* compiled from: IXUnsubscribeEventMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/IXUnsubscribeEventMethod$XUnsubscribeEventCallback;", "", "onFailure", "", "code", "", "msg", "", "onSuccess", "result", "Lcom/bytedance/ies/xbridge/event/bridge/XUnsubscribeEventMethodResultModel;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(XUnsubscribeEventMethodResultModel xUnsubscribeEventMethodResultModel, String str);

        /* compiled from: IXUnsubscribeEventMethod.kt */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.ies.xbridge.c.a.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class C0073a {
            public static /* synthetic */ void a(a aVar, XUnsubscribeEventMethodResultModel xUnsubscribeEventMethodResultModel, String str, int i, Object obj) {
                a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
                }
                if ((i & 2) != 0) {
                    str = "";
                }
                aVar2.a(xUnsubscribeEventMethodResultModel, str);
            }
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void handle(XReadableMap xReadableMap, XBridgeMethod.b bVar, XBridgePlatformType xBridgePlatformType) {
        XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(xReadableMap2, Api.COL_PARAM);
        l.d(bVar2, "callback");
        l.d(xBridgePlatformType, "type");
        XUnsubscribeEventMethodParamModel a2 = XUnsubscribeEventMethodParamModel.a.a(xReadableMap2);
        if (a2 == null) {
            XCoreBridgeMethod.onFailure$default(this, bVar2, -3, null, null, 12, null);
        } else {
            a(a2, (a) ZeusTransformUtils.preCheckCast(new b(this, bVar2), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), xBridgePlatformType);
        }
    }

    /* compiled from: IXUnsubscribeEventMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/ies/xbridge/event/bridge/IXUnsubscribeEventMethod$handle$1", "Lcom/bytedance/ies/xbridge/event/bridge/IXUnsubscribeEventMethod$XUnsubscribeEventCallback;", "onFailure", "", "code", "", "msg", "", "onSuccess", "result", "Lcom/bytedance/ies/xbridge/event/bridge/XUnsubscribeEventMethodResultModel;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements a {
        final /* synthetic */ IXUnsubscribeEventMethod a;
        final /* synthetic */ XBridgeMethod.b b;

        b(IXUnsubscribeEventMethod iXUnsubscribeEventMethod, XBridgeMethod.b bVar) {
            XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = iXUnsubscribeEventMethod;
            this.b = bVar2;
        }

        @Override // com.bytedance.ies.xbridge.event.bridge.IXUnsubscribeEventMethod.a
        public void a(XUnsubscribeEventMethodResultModel xUnsubscribeEventMethodResultModel, String str) {
            l.d(xUnsubscribeEventMethodResultModel, "result");
            l.d(str, "msg");
            Map<String, Object> a = XUnsubscribeEventMethodResultModel.a.a(xUnsubscribeEventMethodResultModel);
            if (a == null) {
                XCoreBridgeMethod.onFailure$default(this.a, this.b, -5, null, null, 12, null);
            } else {
                this.a.onSuccess(this.b, a, str);
            }
        }
    }
}
