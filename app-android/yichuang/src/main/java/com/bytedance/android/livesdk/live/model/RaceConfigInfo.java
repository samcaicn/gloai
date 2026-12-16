package com.bytedance.android.livesdk.live.model;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RaceConfigInfo {

    @SerializedName("top_bg_url")
    public List<String> bgUrls;

    @SerializedName("race_anchor_ids")
    public List<String> raceAnchorIds;

    public static RaceConfigInfo getDefaultInstance() {
        return a.a;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class a {
        private static RaceConfigInfo a = new RaceConfigInfo();
    }

    public boolean isGameRaceRoom(Room room) {
        if (room == null || CollectionUtils.isEmpty(this.raceAnchorIds)) {
            return false;
        }
        Iterator<String> it = this.raceAnchorIds.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (str != null && TextUtils.equals(str, room.getOwnerUserId())) {
                return true;
            }
        }
        return false;
    }
}
