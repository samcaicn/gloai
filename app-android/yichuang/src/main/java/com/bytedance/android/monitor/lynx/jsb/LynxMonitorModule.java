package com.bytedance.android.monitor.lynx.jsb;

import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.data.entity.LynxNativeErrorData;
import com.bytedance.android.monitor.util.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.Gson;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LynxMonitorModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\u0013\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/monitor/lynx/jsb/LynxMonitorModule;", "Lcom/lynx/jsbridge/LynxModule;", "context", "Landroid/content/Context;", "param", "", "(Landroid/content/Context;Ljava/lang/Object;)V", "gson", "Lcom/google/gson/Gson;", "convertJson", "Lorg/json/JSONObject;", "dataMap", "Lcom/lynx/react/bridge/ReadableMap;", "customReport", "", "callback", "Lcom/lynx/react/bridge/Callback;", "getError", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData;", "reportJSError", "Companion", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxMonitorModule extends LynxModule {
    public static final String ERROR_CODE = "errorCode";
    public static final String ERROR_MESSAGE = "errorMessage";
    public static final int FAIL = -1;
    public static final String NAME = "hybridMonitor";
    public static final int SUCCESS = 0;
    private final Gson gson;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxMonitorModule(android.content.Context r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            com.google.gson.Gson r3 = new com.google.gson.Gson
            r3.<init>()
            r2.gson = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule.<init>(android.content.Context, java.lang.Object):void");
    }

    @LynxMethod
    public final void reportJSError(ReadableMap dataMap, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(dataMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null || this.mParam == null) {
            return;
        }
        WritableMap b = com.lynx.jsbridge.a.b();
        b.putInt(ERROR_CODE, -1);
        if (ZeusTransformUtils.instanceOf(this.mParam, MonitorViewProvider.class)) {
            Object obj = this.mParam;
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.monitor.lynx.jsb.MonitorViewProvider");
            }
            LynxView a = ((MonitorViewProvider) ZeusTransformUtils.preCheckCast(obj, MonitorViewProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
            if (a != null) {
                LynxMonitor.a.a().a(a, getError(readableMap));
                b.putInt(ERROR_CODE, 0);
            }
        }
        if (callback2 != null) {
            callback2.invoke(b);
        }
    }

    @LynxMethod
    public final void customReport(ReadableMap dataMap, Callback callback) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(dataMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null || this.mParam == null) {
            return;
        }
        WritableMap b = com.lynx.jsbridge.a.b();
        b.putInt(ERROR_CODE, -1);
        if (ZeusTransformUtils.instanceOf(this.mParam, MonitorViewProvider.class)) {
            Object obj = this.mParam;
            if (obj == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.monitor.lynx.jsb.MonitorViewProvider");
            }
            LynxView a = ((MonitorViewProvider) ZeusTransformUtils.preCheckCast(obj, MonitorViewProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
            if (a != null) {
                try {
                    LynxMonitor.a.a().a(a, readableMap.getString("eventName", ""), a.getTemplateUrl(), convertJson(readableMap.getMap(Api.COL_CAT)), convertJson(readableMap.getMap("metrics")), convertJson(readableMap.getMap("extra")), convertJson(readableMap.getMap("timing")), null, readableMap.getInt("canSample", 1) == 1);
                    b.putInt(ERROR_CODE, 0);
                } catch (Exception e) {
                    b.putString(ERROR_MESSAGE, "cause: " + e.getMessage());
                    c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            } else {
                b.putString(ERROR_MESSAGE, "view is empty.");
            }
        } else {
            b.putString(ERROR_MESSAGE, "mParam is not MonitorViewProvider.");
        }
        if (callback2 != null) {
            callback2.invoke(b);
        }
    }

    private final LynxNativeErrorData getError(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxNativeErrorData lynxNativeErrorData = new LynxNativeErrorData();
        try {
            lynxNativeErrorData.a("lynx_error_custom");
            lynxNativeErrorData.a(201);
            lynxNativeErrorData.b(String.valueOf(convertJson(readableMap2)));
            return lynxNativeErrorData;
        } catch (Exception e) {
            c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return lynxNativeErrorData;
        }
    }

    private final JSONObject convertJson(ReadableMap dataMap) {
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(dataMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableMap == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            return new JSONObject(this.gson.toJson(readableMap));
        } catch (Throwable th) {
            c.a(th);
            return jSONObject;
        }
    }
}
