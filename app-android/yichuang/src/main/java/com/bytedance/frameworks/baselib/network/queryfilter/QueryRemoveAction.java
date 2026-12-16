package com.bytedance.frameworks.baselib.network.queryfilter;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class QueryRemoveAction extends QueryFilterAction {
    private static final String TAG = "QueryRemoveAction";
    private boolean mIsInvalid;
    private List<String> mKeepQueryList;
    private List<String> mRemoveQueryList;

    public QueryRemoveAction(int i) {
        super(i);
        this.mKeepQueryList = new ArrayList();
        this.mRemoveQueryList = new ArrayList();
        this.mIsInvalid = false;
    }

    private void parseArrayListConfig(JSONArray jSONArray, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONArray == null || list2 == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    list2.add(string);
                }
            } catch (JSONException unused) {
                return;
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterAction
    public boolean dispatch(Request request, Map<String, List<String>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mIsInvalid || !isMatchUrlRules(request)) {
            return false;
        }
        if (this.mKeepQueryList.isEmpty()) {
            if (this.mRemoveQueryList.isEmpty()) {
                return true;
            }
            Iterator<String> it = this.mRemoveQueryList.iterator();
            while (it.hasNext()) {
                map2.remove((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return true;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> it2 = this.mKeepQueryList.iterator();
        while (it2.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2.containsKey(str)) {
                linkedHashMap.put(str, map2.get(str));
            }
        }
        map2.clear();
        map2.putAll(linkedHashMap);
        return true;
    }

    @Override // com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterAction
    public void loadActionParam(JSONObject jSONObject) {
        loadMatchRules(jSONObject);
        parseArrayListConfig(jSONObject.optJSONArray("keep_list"), this.mKeepQueryList);
        parseArrayListConfig(jSONObject.optJSONArray("remove_list"), this.mRemoveQueryList);
        if (this.mKeepQueryList.isEmpty() || this.mRemoveQueryList.isEmpty()) {
            return;
        }
        this.mIsInvalid = true;
    }
}
