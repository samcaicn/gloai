package com.bytedance.applog.isolate;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.BaseData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DataIsolateUtils {
    public static Map<String, List<BaseData>> splitBaseDataByIsolateKey(DataIsolateKey dataIsolateKey, List<BaseData> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String isolateKeyValue = getIsolateKeyValue(dataIsolateKey, baseData, "");
            if (!hashMap.containsKey(isolateKeyValue)) {
                hashMap.put(isolateKeyValue, new ArrayList());
            }
            ((List) ZeusTransformUtils.preCheckCast(hashMap.get(isolateKeyValue), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(baseData);
        }
        return hashMap;
    }

    public static String getIsolateKeyValue(DataIsolateKey dataIsolateKey, JSONObject jSONObject, String str) {
        return (jSONObject == null || dataIsolateKey == null || dataIsolateKey != DataIsolateKey.USER_ID) ? str : jSONObject.optString(Api.KEY_USER_ID, Room.USER_FROM_TIMELINE);
    }

    public static String getIsolateKeyValue(DataIsolateKey dataIsolateKey, BaseData baseData, String str) {
        return (baseData == null || dataIsolateKey == null || dataIsolateKey != DataIsolateKey.USER_ID) ? str : String.valueOf(baseData.user_id);
    }
}
