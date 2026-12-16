package com.android.ttcjpaysdk.base.h5.xbridge.base;

import android.content.Context;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayABTestMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayAuthAliPayMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayBioShowStateMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayBioSwitchStateMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayCheckAppInstallMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayCloseCallbackMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayDeviceInfoMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayEncryptMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayFacePPMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayFaceVerificationMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayGoSettingsMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayOCRMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayOpenSchemaMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayTTPayMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.utils.PayBridgeParamsUtil;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.bytedance.ies.xbridge.b;
import com.bytedance.ies.xbridge.b.a;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.c;
import com.bytedance.ies.xbridge.e;
import com.bytedance.ies.xbridge.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: IXPayBaseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0014J \u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "Lcom/bytedance/ies/xbridge/bridgeInterfaces/XCoreBridgeMethod;", "()V", "access", "Lcom/bytedance/ies/xbridge/XBridgeMethod$Access;", "getAccess", "()Lcom/bytedance/ies/xbridge/XBridgeMethod$Access;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "getContextDependInstance", "Lcom/bytedance/ies/xbridge/base/runtime/depend/IHostContextDepend;", "getLogDependInstance", "Lcom/bytedance/ies/xbridge/base/runtime/depend/IHostLogDepend;", "getParamsWithBasicInfo", "Lcom/bytedance/ies/xbridge/XReadableMap;", "handle", "Lcom/bytedance/ies/xbridge/XBridgeMethod$Callback;", "type", "Lcom/bytedance/ies/xbridge/XBridgePlatformType;", "Companion", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class IXPayBaseMethod extends a {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void registerAllMethods() {
        INSTANCE.registerAllMethods();
    }

    public abstract void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback);

    public c.a getAccess() {
        return c.a.b;
    }

    public void handle(n nVar, c.b bVar, e eVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        final c.b bVar2 = (c.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.b.class, "com.byted.broadcast.lite");
        l.d(nVar2, "params");
        l.d(bVar2, "callback");
        l.d(eVar, "type");
        Context context = (Context) ZeusTransformUtils.preCheckCast(provideContext(Context.class), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            onFailure(bVar2, 0, "Context not provided in host", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"));
        } else {
            callNative(context, getParamsWithBasicInfo(nVar2), (ICJPayXBridgeCallback) ZeusTransformUtils.preCheckCast(new ICJPayXBridgeCallback(this, bVar2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod$handle$1
                final /* synthetic */ c.b $callback;
                final /* synthetic */ IXPayBaseMethod this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    c.b bVar3 = (c.b) ZeusTransformUtils.wrapperContextForParams(bVar2, c.b.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$callback = bVar3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback
                public void success(Map<String, Object> ret) {
                    Map map = (Map) ZeusTransformUtils.wrapperContextForParams(ret, Map.class, "com.byted.broadcast.lite");
                    l.d(map, "ret");
                    a.onSuccess$default(this.this$0, this.$callback, map, (String) null, 4, (Object) null);
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback
                public void fail(Map<String, Object> ret) {
                    Map map = (Map) ZeusTransformUtils.wrapperContextForParams(ret, Map.class, "com.byted.broadcast.lite");
                    l.d(map, "ret");
                    this.this$0.onFailure(this.$callback, 0, "fail", map);
                }
            }, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite"));
        }
    }

    private final IHostContextDepend getContextDependInstance() {
        IHostContextDepend hostContextDepend;
        XBaseRuntime xBaseRuntime = (XBaseRuntime) ZeusTransformUtils.preCheckCast(provideContext(XBaseRuntime.class), XBaseRuntime.class, "com.byted.broadcast.lite");
        if (xBaseRuntime != null && (hostContextDepend = xBaseRuntime.getHostContextDepend()) != null) {
            return hostContextDepend;
        }
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null) {
            return instance.getHostContextDepend();
        }
        return null;
    }

    private final IHostLogDepend getLogDependInstance() {
        IHostLogDepend hostLogDepend;
        XBaseRuntime xBaseRuntime = (XBaseRuntime) ZeusTransformUtils.preCheckCast(provideContext(XBaseRuntime.class), XBaseRuntime.class, "com.byted.broadcast.lite");
        if (xBaseRuntime != null && (hostLogDepend = xBaseRuntime.getHostLogDepend()) != null) {
            return hostLogDepend;
        }
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null) {
            return instance.getHostLogDepend();
        }
        return null;
    }

    public final JSONObject getParamsWithBasicInfo(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        l.d(nVar2, "params");
        JSONObject convertReadableMapToJson = PayBridgeParamsUtil.INSTANCE.convertReadableMapToJson(nVar2);
        IHostContextDepend contextDependInstance = getContextDependInstance();
        if (contextDependInstance != null) {
            convertReadableMapToJson.put("did", contextDependInstance.getDeviceId());
            convertReadableMapToJson.put("aid", contextDependInstance.getAppId());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", contextDependInstance.getChannel());
            IHostLogDepend logDependInstance = getLogDependInstance();
            if (logDependInstance != null) {
                HashMap hashMap = new HashMap();
                logDependInstance.putCommonParams((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), true);
                if (hashMap.containsKey("iid")) {
                    jSONObject.put("iid", hashMap.get("iid"));
                }
            }
            convertReadableMapToJson.put("riskInfoParams", jSONObject);
        }
        return convertReadableMapToJson;
    }

    /* compiled from: IXPayBaseMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0018\u00010\u0004J\b\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod$Companion;", "", "()V", "getXBridgePayMethodList", "", "", "Ljava/lang/Class;", "Lcom/bytedance/ies/xbridge/XBridgeMethod;", "registerAllMethods", "", "base-h5_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        public final Map<String, Class<? extends c>> getXBridgePayMethodList() {
            return null;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final void registerAllMethods() {
            b.a(b.a, XPayAuthAliPayMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayBioShowStateMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayBioSwitchStateMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayEncryptMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayOCRMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayOpenSchemaMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayFacePPMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayFaceVerificationMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayTTPayMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayCheckAppInstallMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayDeviceInfoMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayCloseCallbackMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayGoSettingsMethod.class, (e) null, (String) null, 6, (Object) null);
            b.a(b.a, XPayABTestMethod.class, (e) null, (String) null, 6, (Object) null);
        }
    }
}
