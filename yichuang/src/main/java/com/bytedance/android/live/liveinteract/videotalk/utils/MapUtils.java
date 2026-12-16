package com.bytedance.android.live.liveinteract.videotalk.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MapUtils {
    private MapUtils() {
    }

    public static boolean isSameMap(Map map, Map map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        if (map3 == map4) {
            return true;
        }
        if (map3 == null || map4 == null || map3.size() != map4.size()) {
            return false;
        }
        for (Object obj : map3.keySet()) {
            if (!map4.containsKey(obj) || !map3.get(obj).equals(map4.get(obj))) {
                return false;
            }
        }
        return true;
    }
}
