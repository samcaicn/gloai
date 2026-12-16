package com.bytedance.ies.xbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;

/* compiled from: XBridgeRegister.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0010H\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/bytedance/ies/xbridge/XBridgeRegister;", "Lcom/bytedance/ies/xbridge/IRegister;", "()V", "table", "Lcom/bytedance/ies/xbridge/XBridgeRegister$XBridgeTable;", "getTable", "()Lcom/bytedance/ies/xbridge/XBridgeRegister$XBridgeTable;", "table$delegate", "Lkotlin/Lazy;", "findIDLMethod", "Lcom/bytedance/ies/xbridge/IDLXBridgeMethodProvider;", "name", "", "findMethod", "Lcom/bytedance/ies/xbridge/XBridgeMethodProvider;", "getIDLMethodList", "", "getMethodList", "registerMethod", "", "methodProvider", "XBridgeTable", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XBridgeRegister {
    private final kotlin.g a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    private final a b() {
        return (a) ZeusTransformUtils.preCheckCast(this.a.a(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: XBridgeRegister.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/xbridge/XBridgeRegister$XBridgeTable;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<a> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a();
        }
    }

    public void a(String str, XBridgeMethodProvider xBridgeMethodProvider) {
        XBridgeMethodProvider xBridgeMethodProvider2 = (XBridgeMethodProvider) ZeusTransformUtils.wrapperContextForParams(xBridgeMethodProvider, XBridgeMethodProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(xBridgeMethodProvider2, "methodProvider");
        b().a(str, xBridgeMethodProvider2);
    }

    public Map<String, XBridgeMethodProvider> a() {
        return b().a();
    }

    /* compiled from: XBridgeRegister.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0005J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0010J\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0010J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/ies/xbridge/XBridgeRegister$XBridgeTable;", "", "()V", "idlMethodMap", "", "", "Lcom/bytedance/ies/xbridge/IDLXBridgeMethodProvider;", "methodMap", "Lcom/bytedance/ies/xbridge/XBridgeMethodProvider;", "add", "", "name", "methodProvider", "find", "findIDL", "getAll", "", "getAllIDL", "remove", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final Map<String, XBridgeMethodProvider> a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private final Map<String, Object> b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

        public final void a(String str, XBridgeMethodProvider xBridgeMethodProvider) {
            XBridgeMethodProvider xBridgeMethodProvider2 = (XBridgeMethodProvider) ZeusTransformUtils.wrapperContextForParams(xBridgeMethodProvider, XBridgeMethodProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(str, "name");
            kotlin.jvm.internal.l.d(xBridgeMethodProvider2, "methodProvider");
            this.a.put(str, xBridgeMethodProvider2);
        }

        public final Map<String, XBridgeMethodProvider> a() {
            return ak.b(this.a);
        }
    }
}
