package com.bytedance.android.livehostapi.business.depend.miniapp;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* compiled from: MiniAppParamsUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/miniapp/MiniAppParamsUtil;", "", "()V", "buildParams", "Lcom/bytedance/android/livehostapi/business/depend/miniapp/MiniAppParams;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isHalfScreen", "", "liveStreamMap", "", "", "extra", "", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MiniAppParamsUtil {
    public static final MiniAppParamsUtil INSTANCE = new MiniAppParamsUtil();

    private MiniAppParamsUtil() {
    }

    @JvmStatic
    public static final MiniAppParams buildParams(Room room, boolean isHalfScreen, Map<String, String> liveStreamMap, Map<String, String> extra) {
        String idStr;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(liveStreamMap, Map.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (isHalfScreen) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("normal_height_split_rate", "0.7");
            map3.put("launch_config", jSONObject);
        }
        if (map != null && (!map.isEmpty())) {
            JSONObject jSONObject2 = new JSONObject();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            }
            map3.put("live_info", jSONObject2);
        }
        Map map4 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (room != null && (idStr = room.getIdStr()) != null) {
            map4.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
        }
        return new MiniAppParams(map3, null, map4, map2 != null ? (String) ZeusTransformUtils.preCheckCast(map2.get("scene"), String.class, "com.byted.broadcast.lite") : null, map2 != null ? (String) ZeusTransformUtils.preCheckCast(map2.get("location"), String.class, "com.byted.broadcast.lite") : null, map2 != null ? (String) ZeusTransformUtils.preCheckCast(map2.get("launch_from"), String.class, "com.byted.broadcast.lite") : null);
    }
}
