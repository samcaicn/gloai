package com.bytedance.android.monitor.webview;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: TTWebViewClientDelegateHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k implements InvocationHandler {
    private Class<?> a;
    private Object b;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            return method.invoke(this.b, objArr);
        }
        if ("onPageStarted".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("onPageFinished".equals(method.getName())) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objArr[1], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("onReceivedError".equals(method.getName()) && objArr.length == 3) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (WebResourceRequest) ZeusTransformUtils.preCheckCast(objArr[1], WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (WebResourceError) ZeusTransformUtils.preCheckCast(objArr[2], WebResourceError.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("onReceivedError".equals(method.getName()) && objArr.length == 4) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((Integer) ZeusTransformUtils.preCheckCast(objArr[1], Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), (String) ZeusTransformUtils.preCheckCast(objArr[2], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(objArr[3], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        if ("onReceivedHttpError".equals(method.getName()) && objArr.length == 3) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (WebResourceRequest) ZeusTransformUtils.preCheckCast(objArr[1], WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (WebResourceResponse) ZeusTransformUtils.preCheckCast(objArr[2], WebResourceResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return method.invoke(this.b, objArr);
        }
        return method.invoke(this.b, objArr);
    }

    public Object a() throws Exception {
        this.a = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebViewClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.WebViewClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
        return Proxy.newProxyInstance(this.a.getClassLoader(), new Class[]{this.a}, this);
    }
}
