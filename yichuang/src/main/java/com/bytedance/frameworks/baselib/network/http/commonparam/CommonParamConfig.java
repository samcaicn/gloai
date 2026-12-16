package com.bytedance.frameworks.baselib.network.http.commonparam;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CommonParamConfig {
    public static final String EQUAL_MATCH = "equal_match";
    private static final String KEY_EQUAL_GROUP = "equal_group";
    private static final String KEY_HOST_GROUP = "host_group";
    private static final String KEY_L0_PATH = "L0_path";
    private static final String KEY_L1_PATH = "L1_path";
    private static final String KEY_MIN_PARAMS_EXCLUDE = "min_params_exclude";
    private static final String KEY_PATTERN_GROUP = "pattern_group";
    private static final String KEY_PREFIX_GROUP = "prefix_group";
    public static final String PATTERN_MATCH = "pattern_match";
    public static final String PREFIX_MATCH = "prefix_match";
    private static final String TAG = "CommonParamConfig";
    private CopyOnWriteArraySet<String> mAddMaxParamsEqualPathSet;
    private CopyOnWriteArraySet<Pattern> mAddMaxParamsPatternSet;
    private CopyOnWriteArraySet<String> mAddMaxParamsPrefixPathSet;
    private volatile boolean mAddMinCommonParamsWhenDomainMatch;
    private CopyOnWriteArraySet<String> mAddMinParamsEqualPathSet;
    private CopyOnWriteArraySet<Pattern> mAddMinParamsPatternSet;
    private CopyOnWriteArraySet<String> mAddMinParamsPrefixPathSet;
    private CopyOnWriteArraySet<String> mDomainFilterSet;
    private volatile String mLocalConfig;
    private CopyOnWriteArraySet<String> mMinParamsExcludeSet;
    private volatile boolean mNewStrategyEnabled;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private boolean mMinCommonParamsWhenDomainMatch;
        private boolean mNewStrategyEnabled;
        private CopyOnWriteArraySet<String> mDomainFilterSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<String> mAddMaxParamsEqualPathSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<String> mAddMaxParamsPrefixPathSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<Pattern> mAddMaxParamsPatternSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<String> mAddMinParamsEqualPathSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<String> mAddMinParamsPrefixPathSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<Pattern> mAddMinParamsPatternSet = new CopyOnWriteArraySet<>();
        private CopyOnWriteArraySet<String> mMinParamsExcludeSet = new CopyOnWriteArraySet<>();

        public CommonParamConfig build() {
            return new CommonParamConfig(this);
        }

        public Builder enableMinCommonParamsWhenDomainMatch(boolean z) {
            this.mMinCommonParamsWhenDomainMatch = z;
            return this;
        }

        public Builder enableNewAddcommonParamsStrategy(boolean z) {
            this.mNewStrategyEnabled = z;
            return this;
        }

        public Builder setAddMaxParamsPathFilterMap(Map<String, List<String>> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null || map2.isEmpty()) {
                throw new IllegalArgumentException("addMaxParamsPathFilterMap can not be null or empty.");
            }
            List list = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.EQUAL_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!CommonParamConfig.access$1000(list)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.mAddMaxParamsEqualPathSet.add((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.PREFIX_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!CommonParamConfig.access$1000(list2)) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    this.mAddMaxParamsPrefixPathSet.add((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.PATTERN_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list3 != null && !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            this.mAddMaxParamsPatternSet.add(Pattern.compile(str, 2));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            return this;
        }

        public Builder setAddMinParamsPathFilterMap(Map<String, List<String>> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null || map2.isEmpty()) {
                throw new IllegalArgumentException("addMinParamsPathFilterMap can not be null or empty.");
            }
            List list = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.EQUAL_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!CommonParamConfig.access$1000(list)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.mAddMinParamsEqualPathSet.add((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.PREFIX_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!CommonParamConfig.access$1000(list2)) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    this.mAddMinParamsPrefixPathSet.add((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(map2.get(CommonParamConfig.PATTERN_MATCH), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!CommonParamConfig.access$1000(list3)) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            this.mAddMinParamsPatternSet.add(Pattern.compile(str, 2));
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            return this;
        }

        public Builder setDomainFilterList(List<String> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (CommonParamConfig.access$1000(list2)) {
                throw new IllegalArgumentException("domainFilterList can not be null or empty.");
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.mDomainFilterSet.add((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return this;
        }

        public Builder setMinParamsExcludeList(List<String> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (CommonParamConfig.access$1000(list2)) {
                throw new IllegalArgumentException("minParamsExcludeList can not be null or empty.");
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.mMinParamsExcludeSet.add((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return this;
        }
    }

    public CommonParamConfig(Builder builder) {
        this.mNewStrategyEnabled = builder.mNewStrategyEnabled;
        this.mAddMinCommonParamsWhenDomainMatch = builder.mMinCommonParamsWhenDomainMatch;
        this.mDomainFilterSet = builder.mDomainFilterSet;
        this.mAddMaxParamsEqualPathSet = builder.mAddMaxParamsEqualPathSet;
        this.mAddMaxParamsPrefixPathSet = builder.mAddMaxParamsPrefixPathSet;
        this.mAddMaxParamsPatternSet = builder.mAddMaxParamsPatternSet;
        this.mAddMinParamsEqualPathSet = builder.mAddMinParamsEqualPathSet;
        this.mAddMinParamsPrefixPathSet = builder.mAddMinParamsPrefixPathSet;
        this.mAddMinParamsPatternSet = builder.mAddMinParamsPatternSet;
        this.mMinParamsExcludeSet = builder.mMinParamsExcludeSet;
    }

    static /* synthetic */ boolean access$1000(List list) {
        return isEmptyList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private static boolean isEmptyList(List<?> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return list2 == null || list2.isEmpty();
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private static void parseArraySetPatternConfig(JSONArray jSONArray, Set<Pattern> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONArray == null || set2 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            hashSet.add(((Pattern) ZeusTransformUtils.preCheckCast(it.next(), Pattern.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString());
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string) && !hashSet.contains(string)) {
                    set2.add(Pattern.compile(string, 2));
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    private static void parseArraySetStringConfig(JSONArray jSONArray, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONArray == null || set2 == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                set2.add(jSONArray.getString(i));
            } catch (JSONException unused) {
                return;
            }
        }
    }

    public boolean addMinCommonParamsWhenDomainMatch() {
        return this.mAddMinCommonParamsWhenDomainMatch;
    }

    public Set<String> getAddMaxParamsEqualPathSet() {
        return this.mAddMaxParamsEqualPathSet;
    }

    public Set<Pattern> getAddMaxParamsPatternSet() {
        return this.mAddMaxParamsPatternSet;
    }

    public Set<String> getAddMaxParamsPrefixPathSet() {
        return this.mAddMaxParamsPrefixPathSet;
    }

    public Set<String> getAddMinParamsEqualPathSet() {
        return this.mAddMinParamsEqualPathSet;
    }

    public Set<Pattern> getAddMinParamsPatternSet() {
        return this.mAddMinParamsPatternSet;
    }

    public Set<String> getAddMinParamsPrefixPathSet() {
        return this.mAddMinParamsPrefixPathSet;
    }

    public Set<String> getDomainFilterSet() {
        return this.mDomainFilterSet;
    }

    public Set<String> getMinParamsExcludeSet() {
        return this.mMinParamsExcludeSet;
    }

    public boolean isNewStrategyEnabled() {
        return this.mNewStrategyEnabled;
    }

    public void onNetConfigChanged(String str) {
        Logger.d(TAG, "onNetConfigChanged config: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(this.mLocalConfig) && this.mLocalConfig.equals(str)) {
            Logger.d(TAG, "Config is same with local config, do not parse.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.mLocalConfig = str;
            parseArraySetStringConfig(jSONObject.optJSONArray(KEY_HOST_GROUP), this.mDomainFilterSet);
            parseArraySetStringConfig(jSONObject.optJSONArray(KEY_MIN_PARAMS_EXCLUDE), this.mMinParamsExcludeSet);
            JSONObject optJSONObject = jSONObject.optJSONObject(KEY_L0_PATH);
            if (optJSONObject != null) {
                parseArraySetStringConfig(optJSONObject.optJSONArray(KEY_EQUAL_GROUP), this.mAddMaxParamsEqualPathSet);
                parseArraySetStringConfig(optJSONObject.optJSONArray(KEY_PREFIX_GROUP), this.mAddMaxParamsPrefixPathSet);
                parseArraySetPatternConfig(optJSONObject.optJSONArray(KEY_PATTERN_GROUP), this.mAddMaxParamsPatternSet);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(KEY_L1_PATH);
            if (optJSONObject2 != null) {
                parseArraySetStringConfig(optJSONObject2.optJSONArray(KEY_EQUAL_GROUP), this.mAddMinParamsEqualPathSet);
                parseArraySetStringConfig(optJSONObject2.optJSONArray(KEY_PREFIX_GROUP), this.mAddMinParamsPrefixPathSet);
                parseArraySetPatternConfig(optJSONObject2.optJSONArray(KEY_PATTERN_GROUP), this.mAddMinParamsPatternSet);
            }
        } catch (Throwable unused) {
        }
    }
}
