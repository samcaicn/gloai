package com.bytedance.frameworks.baselib.network.http.impl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.CookieManager;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SSCookieHandler extends CookieManager {
    public static final String COOKIE = "Cookie";
    public static final String SET_COOKIE = "Set-Cookie";
    public static final String SS_COOKIE = "X-SS-Cookie";
    public static final String SS_SET_COOKIE = "X-SS-Set-Cookie";
    private static final String TAG = "SSCookieHandler";
    public static boolean USE_SS_COOKIE = false;
    public static final String X_HEADER_NO_COOKIE = "X-SS-No-Cookie";
    private static final String event = "TTNET-COOKIE";
    private static boolean sDebugAppCookieStore = false;
    private volatile CookieManagerWrap mAppCookieMgr;
    private final ICookieEventHandler mCookieEventHandler;
    private ArrayList<String> mCookieFlushPathList;
    private final android.webkit.CookieManager mCookieMgr;
    private Pattern pattern;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ICookieEventHandler {
        void onEvent(String str, String str2, JSONObject jSONObject);
    }

    public SSCookieHandler(Context context, int i, android.webkit.CookieManager cookieManager, ArrayList<String> arrayList, ICookieEventHandler iCookieEventHandler) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ICookieEventHandler iCookieEventHandler2 = (ICookieEventHandler) ZeusTransformUtils.wrapperContextForParams(iCookieEventHandler, ICookieEventHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.pattern = Pattern.compile("(?<=Domain=)([^;]*)", 2);
        if (i > 0) {
            TTExecutors.getScheduledThreadPool().schedule(new Runnable(this, context2) { // from class: com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler.1
                final /* synthetic */ SSCookieHandler this$0;
                final /* synthetic */ Context val$context;

                {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$context = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.this$0.mAppCookieMgr = new CookieManagerWrap(new PersistentCookieStore(this.val$context), CookiePolicy.ACCEPT_ALL);
                }
            }, i, TimeUnit.SECONDS);
        } else {
            this.mAppCookieMgr = new CookieManagerWrap(new PersistentCookieStore(context2), CookiePolicy.ACCEPT_ALL);
        }
        this.mCookieMgr = cookieManager;
        this.mCookieFlushPathList = arrayList;
        this.mCookieEventHandler = iCookieEventHandler2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", "success");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ICookieEventHandler iCookieEventHandler3 = this.mCookieEventHandler;
        if (iCookieEventHandler3 != null) {
            iCookieEventHandler3.onEvent(event, "init", jSONObject);
        }
    }

    private void flushCookiesIfPathMatched(String str, boolean z) {
        if (z) {
            android.webkit.CookieManager.getInstance().flush();
            Logger.d(TAG, "Force flush cookie: " + str);
            return;
        }
        ArrayList<String> arrayList = this.mCookieFlushPathList;
        if (arrayList == null || arrayList.isEmpty() || Build.VERSION.SDK_INT < 21) {
            return;
        }
        Iterator<String> it = this.mCookieFlushPathList.iterator();
        while (it.hasNext()) {
            if (str.equals((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                android.webkit.CookieManager.getInstance().flush();
                Logger.d(TAG, "Path match flush cookie: " + str);
                return;
            }
        }
    }

    private Map<String, List<String>> getCookieMap(List<String> list, Map<String, List<String>> map) {
        List<String> headerListIgnoreCase;
        List<String> headerListIgnoreCase2;
        List<String> headerListIgnoreCase3;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<String>> emptyMap = Collections.emptyMap();
        if (!USE_SS_COOKIE) {
            return (map2 == null || (headerListIgnoreCase = getHeaderListIgnoreCase(map2, COOKIE)) == null || headerListIgnoreCase.isEmpty()) ? Collections.singletonMap(COOKIE, list2) : emptyMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map2 == null || (headerListIgnoreCase3 = getHeaderListIgnoreCase(map2, COOKIE)) == null || headerListIgnoreCase3.isEmpty()) {
            linkedHashMap.put(COOKIE, list2);
        }
        if (map2 != null && (headerListIgnoreCase2 = getHeaderListIgnoreCase(map2, SS_COOKIE)) != null && !headerListIgnoreCase2.isEmpty()) {
            return linkedHashMap;
        }
        linkedHashMap.put(SS_COOKIE, list2);
        return linkedHashMap;
    }

    private List<String> getHeaderListIgnoreCase(Map<String, List<String>> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        List<String> list = (List) ZeusTransformUtils.preCheckCast(map2.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (list == null || list.isEmpty()) ? (List) ZeusTransformUtils.preCheckCast(map2.get(str.toLowerCase()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : list;
    }

    private boolean isDomainMatch(URI uri, String str) {
        if (uri != null && !StringUtils.isEmpty(str)) {
            try {
                String lowerCase = uri.getHost().toLowerCase();
                Matcher matcher = this.pattern.matcher(str);
                String lowerCase2 = matcher.find() ? matcher.group().toLowerCase() : "";
                if (TextUtils.isEmpty(lowerCase2)) {
                    return false;
                }
                return lowerCase.endsWith(lowerCase2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private void reportCookieSaveLog(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || this.mCookieEventHandler == null || !z) {
            return;
        }
        try {
            jSONObject.put("return", str);
        } catch (JSONException unused) {
        }
        this.mCookieEventHandler.onEvent(event, "put", jSONObject);
    }

    public static void setDebugAppCookieStore(boolean z) {
        sDebugAppCookieStore = z;
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) throws IOException {
        String str;
        Map<String, List<String>> map2;
        Map<String, List<String>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        android.webkit.CookieManager cookieManager = null;
        try {
            str = uri.toString();
            if (map3 != null) {
                try {
                    List<String> headerListIgnoreCase = getHeaderListIgnoreCase(map3, X_HEADER_NO_COOKIE);
                    if (headerListIgnoreCase != null) {
                        Iterator<String> it = headerListIgnoreCase.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (str2 != null && Boolean.parseBoolean(str2)) {
                                if (Logger.debug()) {
                                    Logger.v(TAG, "X-SS-No-Cookie " + str);
                                }
                                return Collections.emptyMap();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                    if (uri != null) {
                    }
                    return Collections.emptyMap();
                }
            }
            NetworkParams.AppCookieStore appCookieStore = NetworkParams.getAppCookieStore();
            if (appCookieStore != null && (map2 = appCookieStore.get(uri, map3)) != null && !map2.isEmpty() && (map2.containsKey(COOKIE) || map2.containsKey(SS_COOKIE))) {
                return map2;
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
        }
        if (uri != null || this.mCookieMgr == null) {
            return Collections.emptyMap();
        }
        try {
            NetworkParams.CookieShareInterceptor cookieShareInterceptor = NetworkParams.getCookieShareInterceptor();
            if (cookieShareInterceptor != null) {
                if (!sDebugAppCookieStore) {
                    cookieManager = this.mCookieMgr;
                }
                List<String> shareCookie = cookieShareInterceptor.getShareCookie(cookieManager, this.mAppCookieMgr, uri);
                if (!Lists.isEmpty(shareCookie)) {
                    return getCookieMap(shareCookie, map3);
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        if (!sDebugAppCookieStore) {
            try {
                String cookie = this.mCookieMgr.getCookie(str);
                if (cookie != null && cookie.length() > 0) {
                    if (Logger.debug()) {
                        Logger.v(TAG, "send cookie: " + str + " " + cookie);
                    }
                    return getCookieMap(Collections.singletonList(cookie), map3);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.mAppCookieMgr == null) {
            return Collections.emptyMap();
        }
        try {
            Map<String, List<String>> map4 = this.mAppCookieMgr.get(uri, map3 == null ? new LinkedHashMap<>() : map3);
            if (map4 != null && !map4.isEmpty()) {
                return getCookieMap((List) ZeusTransformUtils.preCheckCast(map4.get(COOKIE), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), map3);
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        return Collections.emptyMap();
    }

    @Override // java.net.CookieManager, java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) throws IOException {
        String obj;
        String str;
        LinkedHashMap linkedHashMap;
        int i;
        boolean z;
        boolean z2;
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        NetworkParams.CookieShareInterceptor cookieShareInterceptor = NetworkParams.getCookieShareInterceptor();
        List<String> shareCookieHostList = cookieShareInterceptor != null ? cookieShareInterceptor.getShareCookieHostList(uri.getHost()) : null;
        JSONObject jSONObject = new JSONObject();
        int i2 = 0;
        boolean z3 = map2 != null && map2.containsKey("Set-Cookie");
        if (shareCookieHostList == null) {
            obj = "";
        } else {
            try {
                obj = shareCookieHostList.toString();
            } catch (JSONException unused) {
            }
        }
        jSONObject.put("shareHostList", obj);
        if (z3) {
            jSONObject.put("responseHeaders", map2.toString());
        }
        jSONObject.put("url", uri != null ? uri.toString() : "");
        try {
            NetworkParams.AppCookieStore appCookieStore = NetworkParams.getAppCookieStore();
            if (appCookieStore != null) {
                appCookieStore.put(uri, map2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!sDebugAppCookieStore) {
            if (uri == null || map2 == null || this.mCookieMgr == null) {
                str = "uri responseHeaders or mCookieMgr is null";
                reportCookieSaveLog(jSONObject, str, z3);
            }
            String uri2 = uri.toString();
            String[] strArr = USE_SS_COOKIE ? new String[]{SS_SET_COOKIE, "Set-Cookie"} : new String[]{"Set-Cookie"};
            int length = strArr.length;
            boolean z4 = false;
            while (i2 < length) {
                String str2 = strArr[i2];
                String[] strArr2 = strArr;
                List list = (List) ZeusTransformUtils.preCheckCast(map2.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if ((list == null || list.isEmpty()) && ((list = (List) ZeusTransformUtils.preCheckCast(map2.get(str2.toLowerCase()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || list.isEmpty())) {
                    i = length;
                } else {
                    i = length;
                    try {
                        jSONObject.put("cookieMgrList", list.toString());
                    } catch (JSONException unused2) {
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Iterator it2 = it;
                        if (str3.toLowerCase().trim().contains("sessionid=")) {
                            z4 = true;
                        }
                        this.mCookieMgr.setCookie(uri2, str3);
                        if (!Lists.isEmpty(shareCookieHostList)) {
                            Iterator<String> it3 = shareCookieHostList.iterator();
                            while (it3.hasNext()) {
                                Iterator<String> it4 = it3;
                                String str4 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                try {
                                } catch (Throwable unused3) {
                                    z2 = z4;
                                }
                                if (!StringUtils.isEmpty(str4) && !uri.getHost().endsWith(str4) && isDomainMatch(uri, str3)) {
                                    String replaceFirst = this.pattern.matcher(str3).replaceFirst(str4);
                                    if (!StringUtils.isEmpty(replaceFirst)) {
                                        z2 = z4;
                                        try {
                                            this.mCookieMgr.setCookie(str4, replaceFirst);
                                        } catch (Throwable unused4) {
                                        }
                                        it3 = it4;
                                        z4 = z2;
                                    }
                                }
                                it3 = it4;
                            }
                            z = z4;
                            if (Logger.debug()) {
                                Logger.v(TAG, "receive cookie: " + uri2 + " " + str2 + ": " + str3);
                            }
                            it = it2;
                            z4 = z;
                        } else {
                            z = z4;
                            it = it2;
                            z4 = z;
                        }
                    }
                }
                i2++;
                strArr = strArr2;
                length = i;
            }
            try {
                flushCookiesIfPathMatched(uri.getPath(), z4);
            } catch (Throwable unused5) {
            }
        }
        if (this.mAppCookieMgr == null) {
            str = "mAppCookieMgr is null";
        } else {
            try {
                linkedHashMap = new LinkedHashMap();
                if (USE_SS_COOKIE && map2.containsKey(SS_SET_COOKIE) && !map2.containsKey("Set-Cookie")) {
                    linkedHashMap.put("Set-Cookie", map2.get(SS_SET_COOKIE));
                }
                linkedHashMap.putAll(map2);
                this.mAppCookieMgr.put(uri, linkedHashMap);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (!(!Lists.isEmpty(shareCookieHostList))) {
                reportCookieSaveLog(jSONObject, "isInShareCookieList is false", z3);
                return;
            }
            Iterator<String> it5 = shareCookieHostList.iterator();
            while (it5.hasNext()) {
                String str5 = (String) ZeusTransformUtils.preCheckCast(it5.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    if (!StringUtils.isEmpty(str5) && !uri.getHost().endsWith(str5)) {
                        List list2 = (List) ZeusTransformUtils.preCheckCast(map2.get("Set-Cookie"), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (list2 == null) {
                            reportCookieSaveLog(jSONObject, "cookieList is null", z3);
                            return;
                        }
                        LinkedList linkedList = new LinkedList();
                        Iterator it6 = list2.iterator();
                        while (it6.hasNext()) {
                            String str6 = (String) ZeusTransformUtils.preCheckCast(it6.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (isDomainMatch(uri, str6)) {
                                String replaceFirst2 = this.pattern.matcher(str6).replaceFirst(str5);
                                if (!StringUtils.isEmpty(replaceFirst2)) {
                                    linkedList.add(replaceFirst2);
                                }
                            }
                        }
                        linkedHashMap.put("Set-Cookie", linkedList);
                        this.mAppCookieMgr.put(URI.create(uri.getScheme() + "://" + str5), linkedHashMap);
                    }
                } catch (Throwable unused6) {
                }
            }
            str = "last return";
        }
        reportCookieSaveLog(jSONObject, str, z3);
    }
}
