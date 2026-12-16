package com.bytedance.android.live.saas.middleware.applog;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.network.ICommonApi;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultNetworkClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010%\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J3\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\n\u001a\u00020\bH\u0002J<\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016JN\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\u001a\u0010\u0014\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000f\u0018\u00010\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/applog/DefaultNetworkClient;", "Lcom/bytedance/common/utility/NetworkClient;", "()V", "convertHeaders", "", "Lcom/bytedance/retrofit2/client/Header;", "headers", "", "", "get", IHostAction.BUNDLE_URL, "requestHeaders", "ctx", "Lcom/bytedance/common/utility/NetworkClient$ReqContext;", "parseUrl", "Landroid/util/Pair;", "post", "data", "", "", "params", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultNetworkClient extends NetworkClient {
    private final List<Header> convertHeaders(Map<String, String> headers) {
        String str;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        if (l.a(BDLiveSdk.getAppInfo().channel(), "local_test")) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("x-app-id", "4207");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog == null || (str = appLog.getDid()) == null) {
                str = "";
            }
            map2.put("x-device-id", str);
        }
        List<Header> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            list.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
        }
        return list;
    }

    private final Pair<String, String> parseUrl(String url) {
        Uri parse = Uri.parse(url);
        StringBuilder sb = new StringBuilder();
        l.b(parse, "uri");
        String scheme = parse.getScheme();
        String host = parse.getHost();
        int port = parse.getPort();
        if (host != null) {
            if (scheme != null) {
                sb.append(scheme);
                sb.append("://");
            }
            sb.append(host);
            if (port > 0) {
                sb.append(':');
                sb.append(port);
            }
        }
        String sb2 = sb.toString();
        l.b(sb2, "buffer.toString()");
        String path = parse.getPath();
        String query = parse.getQuery();
        if (query != null) {
            path = path + '?' + query;
        }
        return new Pair<>(sb2, path);
    }

    public String get(String url, Map<String, String> requestHeaders, NetworkClient.ReqContext ctx) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestHeaders, Map.class, "com.byted.broadcast.lite");
        l.d(url, IHostAction.BUNDLE_URL);
        Pair<String, String> parseUrl = parseUrl(url);
        String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
        Object createSsService = RetrofitUtils.createSsService(str, ICommonApi.class);
        l.b(createSsService, "RetrofitUtils.createSsSe…, ICommonApi::class.java)");
        return (String) ZeusTransformUtils.preCheckCast(((ICommonApi) ZeusTransformUtils.preCheckCast(createSsService, ICommonApi.class, "com.byted.broadcast.lite")).get(-1, str2, convertHeaders(map), ctx != null && ctx.addCommonParams).execute().body(), String.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String post(String url, List<? extends Pair<String, String>> params, Map<String, String> requestHeaders, NetworkClient.ReqContext ctx) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(params, List.class, "com.byted.broadcast.lite");
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestHeaders, Map.class, "com.byted.broadcast.lite");
        l.d(url, IHostAction.BUNDLE_URL);
        try {
            Pair<String, String> parseUrl = parseUrl(url);
            String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
            Object createSsService = RetrofitUtils.createSsService(str, ICommonApi.class);
            l.b(createSsService, "RetrofitUtils.createSsSe…, ICommonApi::class.java)");
            ICommonApi iCommonApi = (ICommonApi) ZeusTransformUtils.preCheckCast(createSsService, ICommonApi.class, "com.byted.broadcast.lite");
            List<Header> convertHeaders = convertHeaders(map);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                    Object obj = pair.first;
                    l.b(obj, "p.first");
                    Object obj2 = pair.second;
                    l.b(obj2, "p.second");
                    map2.put(obj, obj2);
                }
            }
            return (String) ZeusTransformUtils.preCheckCast(iCommonApi.postForm(-1, str2, map2, convertHeaders, ctx != null && ctx.addCommonParams).execute().body(), String.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            if (ZeusTransformUtils.instanceOf(e, HttpResponseException.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new CommonHttpException(((HttpResponseException) ZeusTransformUtils.preCheckCast(e, HttpResponseException.class, "com.byted.broadcast.lite")).getStatusCode(), e.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new CommonHttpException(0, e.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public String post(String url, byte[] data, Map<String, String> requestHeaders, NetworkClient.ReqContext ctx) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestHeaders, Map.class, "com.byted.broadcast.lite");
        l.d(url, IHostAction.BUNDLE_URL);
        try {
            Pair<String, String> parseUrl = parseUrl(url);
            String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
            Object createSsService = RetrofitUtils.createSsService(str, ICommonApi.class);
            l.b(createSsService, "RetrofitUtils.createSsSe…, ICommonApi::class.java)");
            ICommonApi iCommonApi = (ICommonApi) ZeusTransformUtils.preCheckCast(createSsService, ICommonApi.class, "com.byted.broadcast.lite");
            String str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            if (map != null) {
                String str4 = (String) ZeusTransformUtils.preCheckCast(map.get("Content-Type"), String.class, "com.byted.broadcast.lite");
                map.remove("Content-Type");
                str3 = str4;
            }
            return (String) ZeusTransformUtils.preCheckCast(iCommonApi.postData(-1, str2, (TypedOutput) ZeusTransformUtils.preCheckCast(new TypedByteArray(str3, data, new String[0]), TypedOutput.class, "com.byted.broadcast.lite"), convertHeaders(map), ctx != null && ctx.addCommonParams).execute().body(), String.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            if (ZeusTransformUtils.instanceOf(e, HttpResponseException.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new CommonHttpException(((HttpResponseException) ZeusTransformUtils.preCheckCast(e, HttpResponseException.class, "com.byted.broadcast.lite")).getStatusCode(), e.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new CommonHttpException(0, e.getMessage()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }
}
