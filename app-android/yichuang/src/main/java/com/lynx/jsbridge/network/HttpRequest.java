package com.lynx.jsbridge.network;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.shadow.text.RawTextShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HttpRequest {
    public String a;
    public String b;
    public byte[] c;
    public Map<String, String> d;
    public boolean e;
    public Map<String, String> f;

    public static HttpRequest CreateHttpRequest(String str, String str2, byte[] bArr, JavaOnlyMap javaOnlyMap, boolean z, JavaOnlyMap javaOnlyMap2) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.a = str;
        httpRequest.b = str2;
        httpRequest.c = bArr;
        if (javaOnlyMap != null) {
            httpRequest.d = a(javaOnlyMap);
        }
        httpRequest.e = z;
        if (javaOnlyMap2 != null) {
            httpRequest.f = a(javaOnlyMap2);
        }
        return httpRequest;
    }

    public static Map<String, String> a(JavaOnlyMap javaOnlyMap) {
        HashMap hashMap = new HashMap();
        Iterator<String> it = javaOnlyMap.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = javaOnlyMap.get(str);
            if (ZeusTransformUtils.instanceOf(obj, List.class)) {
                hashMap.put(str, TextUtils.join(",", (Iterable) ZeusTransformUtils.preCheckCast(obj, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } else if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
                hashMap.put(str, RawTextShadowNode.b(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue()));
            } else if (obj != null) {
                hashMap.put(str, obj.toString());
            }
        }
        return hashMap;
    }
}
