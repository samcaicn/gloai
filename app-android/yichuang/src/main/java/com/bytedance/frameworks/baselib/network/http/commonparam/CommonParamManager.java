package com.bytedance.frameworks.baselib.network.http.commonparam;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CommonParamManager {
    private static final int MAX_PARAM_LEVEL = 0;
    private static final int MIN_PARAM_LEVEL = 1;
    private static final String TAG = "CommonParamManager";
    private static volatile CommonParamManager sInstance;
    private CommonParamConfig mCommonParamConfig;
    private volatile boolean mForceAddMinParamsEnabled = false;

    private CommonParamManager() {
    }

    private String addCommonParamsByQueryMap(Map<String, String> map, String str, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(str.indexOf(63) < 0 ? "?" : "&");
        ArrayList arrayList = new ArrayList();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                Set<String> minParamsExcludeSet = this.mCommonParamConfig.getMinParamsExcludeSet();
                if (!z || isEmptySet(minParamsExcludeSet) || !minParamsExcludeSet.contains(entry.getKey())) {
                    arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                }
            }
        }
        sb.append(NetworkUtils.format(arrayList, "UTF-8"));
        Logger.d(TAG, "addCommonParamsByQueryMap url: " + sb.toString());
        return sb.toString();
    }

    public static CommonParamManager inst() {
        if (sInstance == null) {
            synchronized (CommonParamManager.class) {
                if (sInstance == null) {
                    sInstance = new CommonParamManager();
                }
            }
        }
        return sInstance;
    }

    private static boolean isEmptySet(Set<?> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return set2 == null || set2.isEmpty();
    }

    private boolean isMatchPathRule(Set<String> set, Set<String> set2, Set<Pattern> set3, String str) {
        Set set4 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set5 = (Set) ZeusTransformUtils.wrapperContextForParams(set2, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set6 = (Set) ZeusTransformUtils.wrapperContextForParams(set3, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!isEmptySet(set4)) {
            Iterator it = set4.iterator();
            while (it.hasNext()) {
                if (str.equals((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        if (!isEmptySet(set5)) {
            Iterator it2 = set5.iterator();
            while (it2.hasNext()) {
                if (str.startsWith((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        if (isEmptySet(set6)) {
            return false;
        }
        Iterator it3 = set6.iterator();
        while (it3.hasNext()) {
            Pattern pattern = (Pattern) ZeusTransformUtils.preCheckCast(it3.next(), Pattern.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (pattern != null && pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public String addCommonParamsByPathLevel(Request request, String str) {
        boolean z;
        String str2;
        Set<String> domainFilterSet = this.mCommonParamConfig.getDomainFilterSet();
        if (isEmptySet(domainFilterSet)) {
            return str;
        }
        Iterator<String> it = domainFilterSet.iterator();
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
            str2 = "Domain not match: " + str;
        } else {
            if (!TextUtils.isEmpty(request.getPath())) {
                if (this.mForceAddMinParamsEnabled) {
                    Logger.d(TAG, "ForceAddMinParams match url: " + str);
                    return addCommonParamsByQueryMap(NetworkParams.getCommonParamsByLevel(1), str, true);
                }
                if (isMatchPathRule(this.mCommonParamConfig.getAddMaxParamsEqualPathSet(), this.mCommonParamConfig.getAddMaxParamsPrefixPathSet(), this.mCommonParamConfig.getAddMaxParamsPatternSet(), request.getPath())) {
                    Logger.d(TAG, "AddMaxParamsPathFilterMap match: " + str);
                    return addCommonParamsByQueryMap(NetworkParams.getCommonParamsByLevel(0), str, false);
                }
                if (isMatchPathRule(this.mCommonParamConfig.getAddMinParamsEqualPathSet(), this.mCommonParamConfig.getAddMinParamsPrefixPathSet(), this.mCommonParamConfig.getAddMinParamsPatternSet(), request.getPath())) {
                    Logger.d(TAG, "AddMinParamsPathFilterMap match: " + str);
                    return addCommonParamsByQueryMap(NetworkParams.getCommonParamsByLevel(1), str, true);
                }
                if (this.mCommonParamConfig.addMinCommonParamsWhenDomainMatch()) {
                    Logger.d(TAG, "addMinCommonParamsWhenDomainMatch is enabled.");
                    return addCommonParamsByQueryMap(NetworkParams.getCommonParamsByLevel(1), str, true);
                }
                Logger.d(TAG, "add max common params by default.");
                return addCommonParamsByQueryMap(NetworkParams.getCommonParamsByLevel(0), str, false);
            }
            str2 = "Path is empty: " + request.getPath();
        }
        Logger.d(TAG, str2);
        return str;
    }

    public CommonParamConfig getCommonParamConfig() {
        return this.mCommonParamConfig;
    }

    public void setCommonParamConfig(CommonParamConfig commonParamConfig) {
        if (this.mCommonParamConfig != null) {
            throw new IllegalStateException("CommonParamConfig has been initialized before.");
        }
        if (commonParamConfig == null) {
            throw new IllegalArgumentException("config is null, please init CommonParamConfig before.");
        }
        this.mCommonParamConfig = commonParamConfig;
    }

    public void setForceAddMinParamsEnabled(boolean z) {
        this.mForceAddMinParamsEnabled = z;
    }
}
