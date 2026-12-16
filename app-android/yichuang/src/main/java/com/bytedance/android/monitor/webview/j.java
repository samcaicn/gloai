package com.bytedance.android.monitor.webview;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: TTWebChromeClientDelegateHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j implements InvocationHandler {
    private Class<?> a;
    private Object b;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            return method.invoke(this.b, objArr);
        }
        if ("onProgressChanged".equals(method.getName()) && objArr.length == 2) {
            ((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((WebView) ZeusTransformUtils.preCheckCast(objArr[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((Integer) ZeusTransformUtils.preCheckCast(objArr[1], Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }
        return method.invoke(this.b, objArr);
    }

    public Object a() throws Exception {
        this.a = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebChromeClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.WebChromeClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
        return Proxy.newProxyInstance(this.a.getClassLoader(), new Class[]{this.a}, this);
    }
}
