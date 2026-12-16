package com.bytedance.frameworks.baselib.network.http.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.CookieManager;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CookieManagerWrap extends CookieManager {
    private static final String VERSION_ONE_HEADER = "Set-cookie2";
    private static final String VERSION_ZERO_HEADER = "Set-cookie";
    private CookiePolicy policy;
    private CookieStore store;

    public CookieManagerWrap() {
        this(null, null);
    }

    public CookieManagerWrap(CookieStore cookieStore, CookiePolicy cookiePolicy) {
        CookieStore cookieStore2 = (CookieStore) ZeusTransformUtils.wrapperContextForParams(cookieStore, CookieStore.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CookiePolicy cookiePolicy2 = (CookiePolicy) ZeusTransformUtils.wrapperContextForParams(cookiePolicy, CookiePolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.store = cookieStore2 == null ? new CookieStoreImpl() : cookieStore2;
        this.policy = cookiePolicy2 == null ? CookiePolicy.ACCEPT_ORIGINAL_SERVER : cookiePolicy2;
    }

    private static Map<String, List<String>> cookiesToHeaders(List<HttpCookie> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2.isEmpty()) {
            return Collections.emptyMap();
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list2.iterator();
        int i = 1;
        while (it.hasNext()) {
            i = Math.min(i, ((HttpCookie) ZeusTransformUtils.preCheckCast(it.next(), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getVersion());
        }
        if (i == 1) {
            sb.append("$Version=\"1\"; ");
        }
        sb.append(((HttpCookie) ZeusTransformUtils.preCheckCast(list2.get(0), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString());
        for (int i2 = 1; i2 < list2.size(); i2++) {
            sb.append("; ");
            sb.append(((HttpCookie) ZeusTransformUtils.preCheckCast(list2.get(i2), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString());
        }
        return Collections.singletonMap(SSCookieHandler.COOKIE, Collections.singletonList(sb.toString()));
    }

    private static List<HttpCookie> parseCookie(Map<String, List<String>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str != null && (str.equalsIgnoreCase(VERSION_ZERO_HEADER) || str.equalsIgnoreCase(VERSION_ONE_HEADER))) {
                Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it2.hasNext()) {
                    try {
                        Iterator<HttpCookie> it3 = HttpCookie.parse((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                        while (it3.hasNext()) {
                            arrayList.add((HttpCookie) ZeusTransformUtils.preCheckCast(it3.next(), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    public static String pathToCookiePath(String str) {
        return str == null ? "/" : str.substring(0, str.lastIndexOf(47) + 1);
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) throws IOException {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri == null || map2 == null) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<HttpCookie> it = this.store.get(uri).iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) ZeusTransformUtils.preCheckCast(it.next(), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (HttpCookie.pathMatches(httpCookie, uri) && HttpCookie.secureMatches(httpCookie, uri) && HttpCookie.portMatches(httpCookie, uri)) {
                arrayList.add(httpCookie);
            }
        }
        return cookiesToHeaders(arrayList);
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) throws IOException {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri == null || map2 == null) {
            throw new IllegalArgumentException();
        }
        Iterator<HttpCookie> it = parseCookie(map2).iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) ZeusTransformUtils.preCheckCast(it.next(), HttpCookie.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (httpCookie.getDomain() == null) {
                httpCookie.setDomain(uri.getHost());
            }
            if (httpCookie.getPath() == null) {
                httpCookie.setPath(pathToCookiePath(uri.getPath()));
            } else if (!HttpCookie.pathMatches(httpCookie, uri)) {
            }
            if ("".equals(httpCookie.getPortlist())) {
                httpCookie.setPortlist(Integer.toString(SerializableHttpCookie.getEffectivePort(uri.getScheme(), uri.getPort())));
            } else if (httpCookie.getPortlist() != null && !HttpCookie.portMatches(httpCookie, uri)) {
            }
            if (this.policy.shouldAccept(uri, httpCookie)) {
                this.store.add(uri, httpCookie);
            }
        }
    }

    public void setCookiePolicy(CookiePolicy cookiePolicy) {
        CookiePolicy cookiePolicy2 = (CookiePolicy) ZeusTransformUtils.wrapperContextForParams(cookiePolicy, CookiePolicy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cookiePolicy2 != null) {
            this.policy = cookiePolicy2;
        }
    }
}
