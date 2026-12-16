package com.bytedance.ttnet.retrofit;

import android.os.SystemClock;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.utils.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b extends BaseSsInterceptor {
    private static volatile boolean a = false;

    private String a(String str) {
        List list;
        List list2;
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> parseUrlWithValueList = UrlUtils.parseUrlWithValueList(str, linkedHashMap);
            if (parseUrlWithValueList == null) {
                return str;
            }
            if (!linkedHashMap.isEmpty()) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry != null && (list2 = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !list2.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (linkedHashSet.contains(str2)) {
                                it2.remove();
                            } else {
                                linkedHashSet.add(str2);
                            }
                        }
                    }
                }
            }
            UrlBuilder urlBuilder = new UrlBuilder(((String) ZeusTransformUtils.preCheckCast(parseUrlWithValueList.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + ((String) ZeusTransformUtils.preCheckCast(parseUrlWithValueList.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            if (!linkedHashMap.isEmpty()) {
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry2 != null && entry2.getKey() != null && (list = (List) ZeusTransformUtils.preCheckCast(entry2.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            urlBuilder.addParam((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    }
                }
            }
            return urlBuilder.build();
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    public static void a(boolean z) {
        a = z;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor
    public Request intercept(Request request) {
        Request intercept = super.intercept(request);
        if (intercept == null) {
            return null;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        Request.Builder newBuilder = intercept.newBuilder();
        String a2 = a(intercept.getUrl());
        newBuilder.url(a2);
        if (intercept.getMetrics() != null) {
            intercept.getMetrics().filterDupQueryDuration = SystemClock.uptimeMillis() - uptimeMillis;
        }
        Long valueOf = Long.valueOf(SystemClock.uptimeMillis());
        ArrayList arrayList = new ArrayList();
        if (intercept.getHeaders() != null) {
            arrayList.addAll(intercept.getHeaders());
        }
        if (a) {
            try {
                LinkedList linkedList = new LinkedList();
                if (!linkedList.isEmpty()) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (pair != null) {
                            arrayList.add(new Header((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (intercept.getMetrics() != null) {
            intercept.getMetrics().encryptRequestDuration = SystemClock.uptimeMillis() - valueOf.longValue();
        }
        Long valueOf2 = Long.valueOf(SystemClock.uptimeMillis());
        try {
            String a3 = c.a(a2);
            if (!StringUtils.isEmpty(a3)) {
                arrayList.add(new Header("X-SS-REQ-TICKET", a3));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (intercept.getMetrics() != null) {
            intercept.getMetrics().genReqTicketDuration = SystemClock.uptimeMillis() - valueOf2.longValue();
        }
        Long valueOf3 = Long.valueOf(SystemClock.uptimeMillis());
        com.bytedance.ttnet.utils.a.a(a2, arrayList);
        if (intercept.getMetrics() != null) {
            intercept.getMetrics().preCdnCacheVerifyDuration = SystemClock.uptimeMillis() - valueOf3.longValue();
        }
        newBuilder.headers(arrayList);
        return newBuilder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fb A[Catch: all -> 0x021f, TryCatch #5 {all -> 0x021f, blocks: (B:63:0x013c, B:67:0x0153, B:70:0x0166, B:72:0x016e, B:77:0x0176, B:78:0x017a, B:80:0x0180, B:83:0x018f, B:85:0x019f, B:86:0x01a4, B:91:0x01af, B:99:0x01d0, B:102:0x01da, B:103:0x01df, B:106:0x01e7, B:107:0x01f2, B:109:0x01fb, B:110:0x01ff), top: B:62:0x013c }] */
    @Override // com.bytedance.frameworks.baselib.network.http.retrofit.BaseSsInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void intercept(com.bytedance.retrofit2.client.Request r19, com.bytedance.retrofit2.SsResponse r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.retrofit.b.intercept(com.bytedance.retrofit2.client.Request, com.bytedance.retrofit2.SsResponse):void");
    }
}
