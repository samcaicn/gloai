package com.bytedance.sdk.bridge.js.plugin;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: JSBridgePluginManager.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/sdk/bridge/js/plugin/JSBridgePluginManager;", "", "()V", "jsWebViewClientPlugins", "", "Lcom/bytedance/sdk/bridge/js/plugin/WebViewClientPlugin;", "getJsWebViewClientPlugins", "()Ljava/util/List;", "setJsWebViewClientPlugins", "(Ljava/util/List;)V", "pluginEnable", "", "getPluginEnable", "()Z", "setPluginEnable", "(Z)V", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JSBridgePluginManager {
    private static boolean b;
    public static final JSBridgePluginManager a = new JSBridgePluginManager();
    private static List<WebViewClientPlugin> c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    private JSBridgePluginManager() {
    }

    public final boolean a() {
        return b;
    }

    public final List<WebViewClientPlugin> b() {
        return c;
    }
}
