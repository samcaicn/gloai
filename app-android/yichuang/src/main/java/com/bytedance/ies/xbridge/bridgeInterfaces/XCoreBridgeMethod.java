package com.bytedance.ies.xbridge.bridgeInterfaces;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: XCoreBridgeMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u0012J,\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010J#\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018H\u0016¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/bytedance/ies/xbridge/bridgeInterfaces/XCoreBridgeMethod;", "Lcom/bytedance/ies/xbridge/XBridgeMethod;", "()V", "contextProviderFactory", "Lcom/bytedance/ies/xbridge/model/context/XContextProviderFactory;", "getContextProviderFactory", "()Lcom/bytedance/ies/xbridge/model/context/XContextProviderFactory;", "setContextProviderFactory", "(Lcom/bytedance/ies/xbridge/model/context/XContextProviderFactory;)V", "onFailure", "", "callback", "Lcom/bytedance/ies/xbridge/XBridgeMethod$Callback;", "code", "", "msg", "", "data", "", "", "onSuccess", "provideContext", "T", "clz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "setProviderFactory", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class XCoreBridgeMethod implements XBridgeMethod {
    private XContextProviderFactory contextProviderFactory;

    public XBridgeMethod.a getAccess() {
        return XBridgeMethod.d.c(this);
    }

    public Class<? extends XBaseParamModel> provideParamModel() {
        return XBridgeMethod.d.a(this);
    }

    public Class<? extends XBaseResultModel> provideResultModel() {
        return XBridgeMethod.d.b(this);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void release() {
        XBridgeMethod.d.d(this);
    }

    public final XContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    public final void setContextProviderFactory(XContextProviderFactory xContextProviderFactory) {
        this.contextProviderFactory = xContextProviderFactory;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
        this.contextProviderFactory = xContextProviderFactory;
    }

    public <T> T provideContext(Class<T> clz) {
        l.d(clz, "clz");
        XContextProviderFactory xContextProviderFactory = this.contextProviderFactory;
        if (xContextProviderFactory != null) {
            return (T) xContextProviderFactory.a(clz);
        }
        return null;
    }

    public static /* synthetic */ void onSuccess$default(XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.b bVar, Map map, String str, int i, Object obj) {
        XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
        }
        if ((i & 4) != 0) {
            str = "";
        }
        xCoreBridgeMethod.onSuccess(bVar2, map2, str);
    }

    public final void onSuccess(XBridgeMethod.b bVar, Map<String, Object> map, String str) {
        XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bVar2, "callback");
        l.d(map2, "data");
        l.d(str, "msg");
        Map<String, Object> map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map3.put("code", 1);
        map3.put("msg", str);
        map3.put("data", map2);
        bVar2.a(map3);
    }

    public static /* synthetic */ void onFailure$default(XCoreBridgeMethod xCoreBridgeMethod, XBridgeMethod.b bVar, int i, String str, Map map, int i2, Object obj) {
        XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailure");
        }
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 8) != 0) {
            map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        xCoreBridgeMethod.onFailure(bVar2, i, str, map2);
    }

    public final void onFailure(XBridgeMethod.b bVar, int i, String str, Map<String, Object> map) {
        XBridgeMethod.b bVar2 = (XBridgeMethod.b) ZeusTransformUtils.wrapperContextForParams(bVar, XBridgeMethod.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bVar2, "callback");
        l.d(str, "msg");
        l.d(map2, "data");
        Map<String, Object> map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map3.put("code", Integer.valueOf(i));
        map3.put("msg", str);
        map3.put("data", map2);
        bVar2.a(map3);
    }
}
