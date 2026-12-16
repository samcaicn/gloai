package com.bytedance.android.monitor.webview;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: TTWebViewDelegateHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements InvocationHandler {
    private Class<?> a;
    private Object b;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            return method.invoke(this.b, objArr);
        }
        if ("init".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).k((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("loadUrl".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("goBack".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).q((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("reload".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("destroy".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).m((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("onAttachedToWindow".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).s((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        return method.invoke(this.b, objArr);
    }

    public Object a() throws Exception {
        this.a = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebViewDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.WebViewDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
        return Proxy.newProxyInstance(this.a.getClassLoader(), new Class[]{this.a}, this);
    }
}
