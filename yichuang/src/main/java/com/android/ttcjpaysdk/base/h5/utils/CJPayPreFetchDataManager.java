package com.android.ttcjpaysdk.base.h5.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.h5.bean.CJPayPrefetchBean;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CJPayPreFetchDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\"\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\tJ\u001e\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010%\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004H\u0007J\b\u0010'\u001a\u00020\u0019H\u0007J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0004H\u0007J \u0010(\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006*"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/utils/CJPayPreFetchDataManager;", "", "()V", "KEY_PRE_FETCH_DATA", "", "TYPE_NATIVE", "TYPE_WEB", "cacheDataMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lorg/json/JSONObject;", "getCacheDataMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "setCacheDataMap", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "executor", "Ljava/util/concurrent/ExecutorService;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "requestTagMap", "", "getRequestTagMap", "setRequestTagMap", "getDataFromMemory", "", "type", "path", "host", "callback", "Lcom/android/ttcjpaysdk/base/h5/utils/IGetDataCallback;", "getHttpData", "", "method", "dataJson", "getPrefetchData", "Lcom/android/ttcjpaysdk/base/h5/bean/CJPayPrefetchBean;", "prefetchData", "url", "releaseAll", "removeCacheData", "key", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayPreFetchDataManager {
    public static final String KEY_PRE_FETCH_DATA = "key_pre_fetch_data";
    public static final String TYPE_NATIVE = "cjpay_native";
    public static final String TYPE_WEB = "cjpay_h5";
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayPreFetchDataManager.class), "executor", "getExecutor()Ljava/util/concurrent/ExecutorService;")), h.class, "com.byted.broadcast.lite")};
    public static final CJPayPreFetchDataManager INSTANCE = new CJPayPreFetchDataManager();
    private static ConcurrentHashMap<String, JSONObject> cacheDataMap = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> requestTagMap = new ConcurrentHashMap<>();
    private static final g executor$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager$executor$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    private final ExecutorService getExecutor() {
        g gVar = executor$delegate;
        h hVar = $$delegatedProperties[0];
        return (ExecutorService) ZeusTransformUtils.preCheckCast(gVar.a(), ExecutorService.class, "com.byted.broadcast.lite");
    }

    private CJPayPreFetchDataManager() {
    }

    public final ConcurrentHashMap<String, JSONObject> getCacheDataMap() {
        return cacheDataMap;
    }

    public final void setCacheDataMap(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        l.d(concurrentHashMap, "<set-?>");
        cacheDataMap = concurrentHashMap;
    }

    public final ConcurrentHashMap<String, Boolean> getRequestTagMap() {
        return requestTagMap;
    }

    public final void setRequestTagMap(ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        l.d(concurrentHashMap, "<set-?>");
        requestTagMap = concurrentHashMap;
    }

    @JvmStatic
    public static final void prefetchData(String type, String url) {
        l.d(type, "type");
        l.d(url, "url");
        if ((((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? url : null) != null) {
            try {
                HashMap hashMap = new HashMap();
                Uri parse = Uri.parse(url);
                l.b(parse, "uri");
                String path = parse.getPath();
                Iterator<String> it = parse.getQueryParameterNames().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                    l.b(str, "key");
                    map.put(str, parse.getQueryParameter(str));
                }
                INSTANCE.getExecutor().execute((Runnable) ZeusTransformUtils.preCheckCast(new GetSettingsRunnable(type, path, hashMap, parse.getHost()), Runnable.class, "com.byted.broadcast.lite"));
            } catch (Exception unused) {
            }
        }
    }

    @JvmStatic
    public static final void getDataFromMemory(String type, String path, String host, IGetDataCallback callback) {
        IGetDataCallback iGetDataCallback = (IGetDataCallback) ZeusTransformUtils.wrapperContextForParams(callback, IGetDataCallback.class, "com.byted.broadcast.lite");
        l.d(type, "type");
        l.d(path, "path");
        l.d(host, "host");
        l.d(iGetDataCallback, "callback");
        String str = type + path + host;
        if (!requestTagMap.containsKey(str)) {
            iGetDataCallback.onGetData(null);
        } else {
            INSTANCE.getExecutor().execute((Runnable) ZeusTransformUtils.preCheckCast(new GetDataRunnable(str, iGetDataCallback), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    public final Map<String, String> getHttpData(String method, JSONObject dataJson) {
        l.d(method, "method");
        l.d(dataJson, "dataJson");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = dataJson.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (next == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            String str = (String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite");
            String optString = dataJson.optString(str);
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            l.b(optString, "value");
            map.put(str, optString);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("method", method);
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final void releaseAll() {
        cacheDataMap.clear();
        requestTagMap.clear();
    }

    @JvmStatic
    public static final void removeCacheData(String type, String path, String host) {
        l.d(type, "type");
        l.d(path, "path");
        l.d(host, "host");
        removeCacheData(type + path + host);
    }

    @JvmStatic
    public static final void removeCacheData(String key) {
        l.d(key, "key");
        cacheDataMap.remove(key);
        requestTagMap.remove(key);
    }

    @JvmStatic
    public static final CJPayPrefetchBean getPrefetchData(String path, String host) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("webview_prefetch_config");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(settingsInfo, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            JSONArray optJSONArray = new JSONObject(settingsInfo).optJSONArray("prefetch_data");
            if (optJSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(CJPayPrefetchBean.transformJson(optJSONArray.optJSONObject(i)));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CJPayPrefetchBean cJPayPrefetchBean = (CJPayPrefetchBean) ZeusTransformUtils.preCheckCast(it.next(), CJPayPrefetchBean.class, "com.byted.broadcast.lite");
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(cJPayPrefetchBean.path, CharSequence.class, "com.byted.broadcast.lite"))) {
                    Iterator<String> it2 = cJPayPrefetchBean.hostList.iterator();
                    while (it2.hasNext()) {
                        if (l.a(host, (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"))) {
                            return cJPayPrefetchBean;
                        }
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
