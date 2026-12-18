package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.s_;
import glide.u_;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3CookieInterceptor implements u {
    public ac intercept(u.a aVar) throws IOException {
        URI createUriWithOutQuery;
        Set b;
        Set b2;
        u.a aVar2 = (u.a) ZeusTransformUtils.wrapperContextForParams(aVar, u.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aa a = aVar2.a();
        try {
            createUriWithOutQuery = a.a().a();
        } catch (Exception unused) {
            createUriWithOutQuery = URIUtils.createUriWithOutQuery(a.a().toString());
        }
        aa.a f = a.f();
        CookieHandler cookieHandler = CookieHandler.getDefault();
        s c = a.c();
        try {
            HashMap hashMap = new HashMap();
            if (c != null && (b2 = c.b()) != null && !b2.isEmpty()) {
                Iterator it = b2.iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap.put(str, c.b(str));
                }
            }
            Map<String, List<String>> map = null;
            if (cookieHandler != null) {
                try {
                    map = cookieHandler.get(createUriWithOutQuery, hashMap);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (map != null && map.size() > 0) {
                Iterator<Map.Entry<String, List<String>>> it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    StringBuilder sb = new StringBuilder();
                    if (SSCookieHandler.SS_COOKIE.equalsIgnoreCase(str2) || SSCookieHandler.COOKIE.equalsIgnoreCase(str2) || "Cookie2".equalsIgnoreCase(str2)) {
                        if (!((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                            int i = 0;
                            Iterator it3 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                            while (it3.hasNext()) {
                                String str3 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (i > 0) {
                                    sb.append("; ");
                                }
                                sb.append(str3);
                                i++;
                            }
                            glide.b(str2, sb.toString());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            a = glide.c();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        ac a2 = aVar2.a(a);
        HashMap hashMap2 = new HashMap();
        s g = a2.g();
        if (g != null && (b = g.b()) != null && !b.isEmpty()) {
            Iterator it4 = b.iterator();
            while (it4.hasNext()) {
                String str4 = (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                hashMap2.put(str4, g.b(str4));
            }
        }
        if (cookieHandler != null) {
            try {
                cookieHandler.put(createUriWithOutQuery, hashMap2);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return a2;
    }
}
