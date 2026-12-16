package com.bytedance.ies.xbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: XBridge.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007J,\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007J0\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\t\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007J.\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\t\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004J%\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\b\b\u0000\u0010\u0019*\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\t¢\u0006\u0002\u0010\u001bJ.\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\t\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004J.\u0010\u001d\u001a\u00020\u001e2\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007J.\u0010 \u001a\u00020\u001e2\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0007J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/ies/xbridge/XBridge;", "", "()V", "DEFAULT_NAMESPACE", "", "idlRegistryMap", "", "Lcom/bytedance/ies/xbridge/IDLXBridgeRegistry;", "platformMap", "Ljava/lang/Class;", "Lcom/bytedance/ies/xbridge/XBridgePlatform;", "registryMap", "Lcom/bytedance/ies/xbridge/XBridgeRegistry;", "findIDLMethodClass", "Lcom/bytedance/ies/xbridge/IDLXBridgeMethod;", "platformType", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "name", "namespace", "findMethodClass", "Lcom/bytedance/ies/xbridge/XBridgeMethod;", "getIDLMethodList", "", "getMethodList", "getPlatform", "T", "clazz", "(Ljava/lang/Class;)Lcom/bytedance/ies/xbridge/XBridgePlatform;", "getStandardMethodList", "registerIDLMethod", "", "scope", "registerMethod", "registerRegistry", "registry", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XBridge {
    public static final XBridge a = new XBridge();
    private static final Map<Class<Object>, Object> b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Map<String, XBridgeRegistry> c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final Map<String, Object> d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public final void a(Class<? extends XBridgeMethod> cls) {
        a(this, cls, null, null, 6, null);
    }

    private XBridge() {
    }

    public static /* synthetic */ void a(XBridge xBridge, Class cls, XBridgePlatformType xBridgePlatformType, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            xBridgePlatformType = XBridgePlatformType.ALL;
        }
        if ((i & 4) != 0) {
            str = "DEFAULT";
        }
        xBridge.a(cls, xBridgePlatformType, str);
    }

    public final void a(Class<? extends XBridgeMethod> cls, XBridgePlatformType xBridgePlatformType, String str) {
        kotlin.jvm.internal.l.d(xBridgePlatformType, "scope");
        kotlin.jvm.internal.l.d(str, "namespace");
        if (cls != null) {
            Map<String, XBridgeRegistry> map = c;
            if (map.get(str) == null) {
                map.put(str, new XBridgeRegistry());
            }
            XBridgeRegistry xBridgeRegistry = (XBridgeRegistry) ZeusTransformUtils.preCheckCast(map.get(str), XBridgeRegistry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (xBridgeRegistry != null) {
                XBridgeRegistry.a(xBridgeRegistry, cls, xBridgePlatformType, false, 4, null);
            }
        }
    }

    public final Map<String, Class<? extends XBridgeMethod>> a(XBridgePlatformType xBridgePlatformType, String str) {
        XBridgeRegistry xBridgeRegistry;
        kotlin.jvm.internal.l.d(xBridgePlatformType, "platformType");
        kotlin.jvm.internal.l.d(str, "namespace");
        Map<String, XBridgeRegistry> map = c;
        if (((XBridgeRegistry) ZeusTransformUtils.preCheckCast(map.get(str), XBridgeRegistry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (xBridgeRegistry = (XBridgeRegistry) ZeusTransformUtils.preCheckCast(map.get(str), XBridgeRegistry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return xBridgeRegistry.a(xBridgePlatformType);
    }
}
