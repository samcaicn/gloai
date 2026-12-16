package com.bytedance.android.monitorV2.webview;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: TTWebViewDelegateHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements InvocationHandler {
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String str;
        Integer num;
        HashMap hashMap;
        Object[] objArr2;
        try {
            str = (String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            num = (Integer) ZeusTransformUtils.preCheckCast(objArr[1], Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            hashMap = (HashMap) ZeusTransformUtils.preCheckCast(objArr[2], HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            objArr2 = (Object[]) hashMap.get("args");
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
        if (!((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            return null;
        }
        if (!"ttwebviewdelegate".equals(str) && 1 != num.intValue()) {
            return null;
        }
        if ("init".equals(hashMap.get("name"))) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
        if ("loadUrl".equals(hashMap.get("name"))) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objArr2[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
        if ("goBack".equals(hashMap.get("name"))) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
        if ("reload".equals(hashMap.get("name"))) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
        if ("destroy".equals(hashMap.get("name"))) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
        return null;
    }
}
