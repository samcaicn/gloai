package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CronetSsCallConfig {
    private static final int CONNECT_INTERVAL = 4;
    private static final String KEY_BLOCK_ERROR_CODE_LIST = "block_code_list";
    private static final String KEY_CONCURRENT_HOST_GROUP = "concurrent_hosts";
    private static final String KEY_CONCURRENT_REQUEST_ENABLED = "enabled";
    private static final String KEY_CONNECT_TIME_INTERVAL = "connect_interval";
    private static final String KEY_CONTINUE_FAILED_COUNTS = "fail_count";
    private static final String KEY_FORBIDDEN_SECONDS = "forbid_seconds";
    private static final String KEY_HOST_GROUP = "host_group";
    private static final String KEY_PATH_EQUAL_GROUP = "equal_group";
    private static final String KEY_PATH_PATTERN_GROUP = "pattern_group";
    private static final String KEY_PATH_PREFIX_GROUP = "prefix_group";
    private static final String KEY_RETRY_FOR_NOT_2XX_CODE = "retry_for_not_2xx_code";
    private static final String KEY_URL_MATCH_RULE = "match_rules";
    private static final String TAG = "CronetSsCallConfig";
    private static volatile CronetSsCallConfig sInstance;
    private volatile int mConcurrentRequestEnabled = 0;
    private volatile int mRetryForNot2xxCode = 0;
    private List<UrlMatchRule> mUrlMatchRuleList = new CopyOnWriteArrayList();
    private volatile int mConnectTimeInterval = 4;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class UrlMatchRule {
        Set<Integer> mBlockErrorCodeSet;
        final List<String> mConcurrentHostList;
        volatile int mContinueFailedCount;
        List<String> mEqualPathList;
        int mForbiddenDurationSeconds;
        volatile long mForbiddenTimeStart;
        final List<String> mHostList;
        volatile boolean mIsForbidden;
        int mMaxFailedCount;
        List<Pattern> mPatternPathList;
        List<String> mPrefixPathList;
        String mRuleId;

        public UrlMatchRule(List<String> list, List<String> list2) {
            List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List<String> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mHostList = list3;
            this.mConcurrentHostList = list4;
            this.mForbiddenTimeStart = SystemClock.uptimeMillis();
            this.mContinueFailedCount = 0;
            this.mMaxFailedCount = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
            this.mForbiddenDurationSeconds = 0;
            this.mIsForbidden = false;
            this.mRuleId = UUID.randomUUID().toString();
        }

        public List<String> getDomainList() {
            return this.mConcurrentHostList;
        }

        public String getRuleId() {
            return this.mRuleId;
        }
    }

    private CronetSsCallConfig() {
    }

    private UrlMatchRule getRuleById(String str) {
        Iterator<UrlMatchRule> it = this.mUrlMatchRuleList.iterator();
        while (it.hasNext()) {
            UrlMatchRule urlMatchRule = (UrlMatchRule) ZeusTransformUtils.preCheckCast(it.next(), UrlMatchRule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (urlMatchRule.getRuleId().equals(str)) {
                return urlMatchRule;
            }
        }
        return null;
    }

    public static CronetSsCallConfig inst() {
        if (sInstance == null) {
            synchronized (CronetSsCallConfig.class) {
                if (sInstance == null) {
                    sInstance = new CronetSsCallConfig();
                }
            }
        }
        return sInstance;
    }

    private static boolean isEmpty(List<?> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return list2 == null || list2.isEmpty();
    }

    private boolean isUrlMatchRule(Request request, UrlMatchRule urlMatchRule) {
        boolean z;
        if (urlMatchRule.mForbiddenDurationSeconds > 0 && urlMatchRule.mIsForbidden) {
            return false;
        }
        String url = request.getUrl();
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        Iterator<String> it = urlMatchRule.mHostList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (UrlUtils.matchPattern(request.getHost(), (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                z = true;
                break;
            }
        }
        if (!z) {
            Logger.d(TAG, "host not match: " + url);
            return false;
        }
        String path = request.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if (!isEmpty(urlMatchRule.mEqualPathList)) {
            Iterator<String> it2 = urlMatchRule.mEqualPathList.iterator();
            while (it2.hasNext()) {
                if (path.equals((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        if (!isEmpty(urlMatchRule.mPrefixPathList)) {
            Iterator<String> it3 = urlMatchRule.mPrefixPathList.iterator();
            while (it3.hasNext()) {
                if (path.startsWith((String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        if (!isEmpty(urlMatchRule.mPatternPathList)) {
            Iterator<Pattern> it4 = urlMatchRule.mPatternPathList.iterator();
            while (it4.hasNext()) {
                Pattern pattern = (Pattern) ZeusTransformUtils.preCheckCast(it4.next(), Pattern.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (pattern != null && pattern.matcher(path).matches()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean parseJSONArrayList(JSONObject jSONObject, String str, List<String> list) {
        JSONArray optJSONArray;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONObject == null || TextUtils.isEmpty(str) || list2 == null || (optJSONArray = jSONObject.optJSONArray(str)) == null) {
            return false;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            String optString = optJSONArray.optString(i);
            if (!TextUtils.isEmpty(optString)) {
                list2.add(optString);
            }
        }
        return true;
    }

    private void parseUrlMatchRule(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        parseJSONArrayList(jSONObject, KEY_HOST_GROUP, arrayList);
        ArrayList arrayList2 = new ArrayList();
        parseJSONArrayList(jSONObject, KEY_CONCURRENT_HOST_GROUP, arrayList2);
        if (arrayList.isEmpty() || arrayList2.size() < 2) {
            return;
        }
        UrlMatchRule urlMatchRule = new UrlMatchRule(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        if (parseJSONArrayList(jSONObject, KEY_PATH_EQUAL_GROUP, arrayList3)) {
            urlMatchRule.mEqualPathList = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        if (parseJSONArrayList(jSONObject, KEY_PATH_PREFIX_GROUP, arrayList4)) {
            urlMatchRule.mPrefixPathList = arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray(KEY_PATH_PATTERN_GROUP);
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString = optJSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    try {
                        arrayList5.add(Pattern.compile(optString, 2));
                    } catch (Throwable unused) {
                    }
                }
            }
            urlMatchRule.mPatternPathList = arrayList5;
        }
        urlMatchRule.mMaxFailedCount = jSONObject.optInt(KEY_CONTINUE_FAILED_COUNTS, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
        urlMatchRule.mForbiddenDurationSeconds = jSONObject.optInt(KEY_FORBIDDEN_SECONDS, 0);
        HashSet hashSet = new HashSet();
        JSONArray optJSONArray2 = jSONObject.optJSONArray(KEY_BLOCK_ERROR_CODE_LIST);
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                hashSet.add(Integer.valueOf(optJSONArray2.optInt(i2)));
            }
            urlMatchRule.mBlockErrorCodeSet = hashSet;
        }
        this.mUrlMatchRuleList.add(urlMatchRule);
    }

    private void recoverRuleStatusFromForbidden() {
        Iterator<UrlMatchRule> it = this.mUrlMatchRuleList.iterator();
        while (it.hasNext()) {
            UrlMatchRule urlMatchRule = (UrlMatchRule) ZeusTransformUtils.preCheckCast(it.next(), UrlMatchRule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (urlMatchRule.mIsForbidden) {
                long uptimeMillis = SystemClock.uptimeMillis() - urlMatchRule.mForbiddenTimeStart;
                if (uptimeMillis > urlMatchRule.mForbiddenDurationSeconds * 1000) {
                    urlMatchRule.mIsForbidden = false;
                }
                if (Logger.debug()) {
                    Logger.d(TAG, "Rule id: " + urlMatchRule.mRuleId + " has forbidden duration: " + uptimeMillis + " fail count: " + urlMatchRule.mContinueFailedCount + " forbidden duration: " + (urlMatchRule.mForbiddenDurationSeconds * 1000));
                }
            }
        }
    }

    private void tryForbiddenCurrentRule(UrlMatchRule urlMatchRule, boolean z) {
        if (Logger.debug()) {
            Logger.d(TAG, "Forbidden: " + urlMatchRule.mIsForbidden + " failed count: " + urlMatchRule.mContinueFailedCount + " max count: " + urlMatchRule.mMaxFailedCount);
        }
        if (z) {
            if (urlMatchRule.mContinueFailedCount != 0 || urlMatchRule.mIsForbidden) {
                urlMatchRule.mContinueFailedCount = 0;
                urlMatchRule.mIsForbidden = false;
                return;
            }
            return;
        }
        int i = urlMatchRule.mContinueFailedCount + 1;
        urlMatchRule.mContinueFailedCount = i;
        if (i < urlMatchRule.mMaxFailedCount) {
            return;
        }
        if (!urlMatchRule.mIsForbidden) {
            urlMatchRule.mIsForbidden = true;
            urlMatchRule.mForbiddenTimeStart = SystemClock.uptimeMillis();
        }
        if (Logger.debug()) {
            Logger.d(TAG, "Forbidden: " + urlMatchRule.mIsForbidden + " failed count: " + urlMatchRule.mContinueFailedCount);
        }
    }

    public boolean canRetryForNot2XXCode() {
        return this.mRetryForNot2xxCode > 0;
    }

    public int getConnectTimeInterval() {
        return this.mConnectTimeInterval;
    }

    public UrlMatchRule getUrlMatchRuleFromRequest(Request request) {
        recoverRuleStatusFromForbidden();
        Iterator<UrlMatchRule> it = this.mUrlMatchRuleList.iterator();
        while (it.hasNext()) {
            UrlMatchRule urlMatchRule = (UrlMatchRule) ZeusTransformUtils.preCheckCast(it.next(), UrlMatchRule.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (isUrlMatchRule(request, urlMatchRule)) {
                return urlMatchRule;
            }
        }
        return null;
    }

    public boolean inBlockErrorCode(int i, String str) {
        UrlMatchRule ruleById;
        Set<Integer> set;
        if (i == 0 || TextUtils.isEmpty(str) || (ruleById = getRuleById(str)) == null || (set = ruleById.mBlockErrorCodeSet) == null) {
            return false;
        }
        return set.contains(Integer.valueOf(i));
    }

    public boolean isConcurrentRequestEnabled() {
        return this.mConcurrentRequestEnabled > 0;
    }

    public void notifyConcurrentRequestFinished(String str, boolean z) {
        UrlMatchRule ruleById;
        if (TextUtils.isEmpty(str) || (ruleById = getRuleById(str)) == null) {
            return;
        }
        tryForbiddenCurrentRule(ruleById, z);
    }

    public void onNetConfigChanged(String str) {
        Logger.d(TAG, "onNetConfigChanged config: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mConcurrentRequestEnabled = jSONObject.optInt(KEY_CONCURRENT_REQUEST_ENABLED, 0);
            this.mConnectTimeInterval = jSONObject.optInt(KEY_CONNECT_TIME_INTERVAL, 4);
            this.mRetryForNot2xxCode = jSONObject.optInt(KEY_RETRY_FOR_NOT_2XX_CODE, 0);
            this.mUrlMatchRuleList.clear();
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_URL_MATCH_RULE);
            for (int i = 0; i < jSONArray.length(); i++) {
                parseUrlMatchRule((JSONObject) ZeusTransformUtils.preCheckCast(jSONArray.get(i), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Throwable unused) {
            Logger.d(TAG, "parse json config error");
        }
    }
}
