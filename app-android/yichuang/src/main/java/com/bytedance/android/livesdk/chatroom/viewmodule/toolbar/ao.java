package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.model.LiveRecreationCenterConfig;
import com.bytedance.android.livesdkapi.model.RecreationItem;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ToolbarRecreationCenterHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ao {
    public static long a() {
        LiveRecreationCenterConfig liveRecreationCenterConfig = (LiveRecreationCenterConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENTERTAINMENT_CENTER_CONFIG.getValue(), LiveRecreationCenterConfig.class, "com.byted.broadcast.lite");
        if (liveRecreationCenterConfig != null) {
            return liveRecreationCenterConfig.getBubbleDuration();
        }
        return 0L;
    }

    public static boolean b() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bX.getValue(), Map.class, "com.byted.broadcast.lite");
        LiveRecreationCenterConfig liveRecreationCenterConfig = (LiveRecreationCenterConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENTERTAINMENT_CENTER_CONFIG.getValue(), LiveRecreationCenterConfig.class, "com.byted.broadcast.lite");
        if (map == null || liveRecreationCenterConfig == null || Lists.isEmpty(liveRecreationCenterConfig.getRecreationItem())) {
            return false;
        }
        Iterator it = liveRecreationCenterConfig.getRecreationItem().iterator();
        while (it.hasNext()) {
            RecreationItem recreationItem = (RecreationItem) ZeusTransformUtils.preCheckCast(it.next(), RecreationItem.class, "com.byted.broadcast.lite");
            if (recreationItem != null && recreationItem.getRedDotId() != 0 && !TextUtils.equals((String) ZeusTransformUtils.preCheckCast(map.get(String.valueOf(recreationItem.getId())), String.class, "com.byted.broadcast.lite"), String.valueOf(recreationItem.getRedDotId()))) {
                return true;
            }
        }
        return false;
    }

    public static RecreationItem a(long j) {
        LiveRecreationCenterConfig liveRecreationCenterConfig = (LiveRecreationCenterConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ENTERTAINMENT_CENTER_CONFIG.getValue(), LiveRecreationCenterConfig.class, "com.byted.broadcast.lite");
        if (liveRecreationCenterConfig == null || Lists.isEmpty(liveRecreationCenterConfig.getRecreationItem())) {
            return null;
        }
        Iterator it = liveRecreationCenterConfig.getRecreationItem().iterator();
        while (it.hasNext()) {
            RecreationItem recreationItem = (RecreationItem) ZeusTransformUtils.preCheckCast(it.next(), RecreationItem.class, "com.byted.broadcast.lite");
            if (recreationItem != null && recreationItem.getId() == j && !TextUtils.isEmpty(recreationItem.getSchemaUrl()) && !TextUtils.isEmpty(recreationItem.getIconUrl())) {
                return recreationItem;
            }
        }
        return null;
    }
}
