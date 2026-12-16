package com.bytedance.frameworks.baselib.network.queryfilter;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class QueryFilterAction {
    private static final String KEY_EQUAL_GROUP = "equal_group";
    private static final String KEY_HOST_GROUP = "host_group";
    private static final String KEY_PATTERN_GROUP = "pattern_group";
    private static final String KEY_PREFIX_GROUP = "prefix_group";
    private static final String KEY_RM_ACTION = "rm";
    private static final String TAG = "QueryFilterAction";
    private int mPriority;
    private int mSetReqPriority;
    private Set<String> mDomainFilterSet = new HashSet();
    private Set<String> mEqualPathSet = new HashSet();
    private Set<String> mPrefixPathSet = new HashSet();
    private Set<Pattern> mPatternPathSet = new HashSet();

    public QueryFilterAction(int i) {
        this.mPriority = i;
        this.mSetReqPriority = i;
    }

    public static QueryFilterAction createQueryFilterAction(String str, int i, int i2, JSONObject jSONObject) {
        if (!str.equals(KEY_RM_ACTION)) {
            return null;
        }
        QueryRemoveAction queryRemoveAction = new QueryRemoveAction(i);
        queryRemoveAction.loadActionParam(jSONObject);
        queryRemoveAction.setReqPriority(i2);
        return queryRemoveAction;
    }

    private boolean doDispatch(Request request, Map<String, List<String>> map) {
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (isActionEffective(request)) {
            return dispatch(request, map2);
        }
        return false;
    }

    private boolean isActionEffective(Request request) {
        return request.getQueryFilterPriority() <= this.mPriority;
    }

    private static boolean isEmptySet(Set<?> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return set2 == null || set2.isEmpty();
    }

    private static void parseArraySetPatternConfig(JSONArray jSONArray, Set<Pattern> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONArray == null || set2 == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        set2.add(Pattern.compile(string, 2));
                    } catch (Throwable unused) {
                    }
                }
            } catch (JSONException unused2) {
                return;
            }
        }
    }

    private void parseArraySetStringConfig(JSONArray jSONArray, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONArray == null || set2 == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    set2.add(string);
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    private void setReqPriority(int i) {
        this.mSetReqPriority = i;
    }

    public abstract boolean dispatch(Request request, Map<String, List<String>> map);

    public int getPriority() {
        return this.mPriority;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isMatchUrlRules(com.bytedance.retrofit2.client.Request r7) {
        /*
            r6 = this;
            java.util.Set<java.lang.String> r0 = r6.mDomainFilterSet
            boolean r0 = isEmptySet(r0)
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 0
            r3 = 1
            if (r0 == 0) goto Ld
            goto L2f
        Ld:
            java.util.Set<java.lang.String> r0 = r6.mDomainFilterSet
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L31
            java.lang.Object r4 = r0.next()
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = r7.getHost()
            boolean r4 = com.bytedance.frameworks.baselib.network.http.util.UrlUtils.matchPattern(r5, r4)
            if (r4 == 0) goto L13
        L2f:
            r0 = 1
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 != 0) goto L4f
            java.lang.String r0 = com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterAction.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Domain not match: "
            r1.append(r3)
            java.lang.String r7 = r7.getHost()
        L44:
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            com.bytedance.common.utility.Logger.d(r0, r7)
            return r2
        L4f:
            java.lang.String r7 = r7.getPath()
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L66
            java.lang.String r0 = com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterAction.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Path is empty: "
            r1.append(r3)
            goto L44
        L66:
            int r0 = r7.length()
            if (r0 <= r3) goto L7d
            int r0 = r0 - r3
            java.lang.String r4 = r7.substring(r0)
            java.lang.String r5 = "/"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L7d
            java.lang.String r7 = r7.substring(r2, r0)
        L7d:
            java.util.Set<java.lang.String> r0 = r6.mEqualPathSet
            boolean r0 = isEmptySet(r0)
            if (r0 != 0) goto L8e
            java.util.Set<java.lang.String> r0 = r6.mEqualPathSet
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L8e
            return r3
        L8e:
            java.util.Set<java.lang.String> r0 = r6.mPrefixPathSet
            boolean r0 = isEmptySet(r0)
            if (r0 != 0) goto Lb5
            java.util.Set<java.lang.String> r0 = r6.mPrefixPathSet
            java.util.Iterator r0 = r0.iterator()
        L9c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lb5
            java.lang.Object r4 = r0.next()
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r7.startsWith(r4)
            if (r4 == 0) goto L9c
            return r3
        Lb5:
            java.util.Set<java.util.regex.Pattern> r0 = r6.mPatternPathSet
            boolean r0 = isEmptySet(r0)
            if (r0 != 0) goto Le2
            java.util.Set<java.util.regex.Pattern> r0 = r6.mPatternPathSet
            java.util.Iterator r0 = r0.iterator()
        Lc3:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Le2
            java.lang.Object r4 = r0.next()
            java.lang.Class<java.util.regex.Pattern> r5 = java.util.regex.Pattern.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            java.util.regex.Pattern r4 = (java.util.regex.Pattern) r4
            if (r4 == 0) goto Lc3
            java.util.regex.Matcher r4 = r4.matcher(r7)
            boolean r4 = r4.matches()
            if (r4 == 0) goto Lc3
            return r3
        Le2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterAction.isMatchUrlRules(com.bytedance.retrofit2.client.Request):boolean");
    }

    public abstract void loadActionParam(JSONObject jSONObject);

    public void loadMatchRules(JSONObject jSONObject) {
        parseArraySetStringConfig(jSONObject.optJSONArray(KEY_HOST_GROUP), this.mDomainFilterSet);
        parseArraySetStringConfig(jSONObject.optJSONArray(KEY_EQUAL_GROUP), this.mEqualPathSet);
        parseArraySetStringConfig(jSONObject.optJSONArray(KEY_PREFIX_GROUP), this.mPrefixPathSet);
        parseArraySetPatternConfig(jSONObject.optJSONArray(KEY_PATTERN_GROUP), this.mPatternPathSet);
    }

    public boolean takeAction(Request request, Map<String, List<String>> map, List<QueryActionInfo> list) {
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        QueryActionInfo queryActionInfo = new QueryActionInfo();
        queryActionInfo.setActionStartTime(SystemClock.uptimeMillis());
        boolean doDispatch = doDispatch(request, map2);
        if (doDispatch) {
            request.setQueryFilterPriority(this.mSetReqPriority);
        }
        queryActionInfo.setActionHit(doDispatch);
        queryActionInfo.setActionPriority(this.mPriority);
        queryActionInfo.setActionEndTime(SystemClock.uptimeMillis());
        list2.add(queryActionInfo);
        return doDispatch;
    }
}
