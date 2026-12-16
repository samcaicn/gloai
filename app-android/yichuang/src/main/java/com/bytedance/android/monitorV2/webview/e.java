package com.bytedance.android.monitorV2.webview;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: TTWebChromeClientDelegateHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements InvocationHandler {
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
        if (("ttwebviewdelegate".equals(str) || 1 == num.intValue()) && "onProgressChanged".equals(hashMap.get("name")) && objArr2.length == 2) {
            ((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((WebView) ZeusTransformUtils.preCheckCast(objArr2[0], WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ((Integer) ZeusTransformUtils.preCheckCast(objArr2[1], Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        }
        return null;
    }
}
