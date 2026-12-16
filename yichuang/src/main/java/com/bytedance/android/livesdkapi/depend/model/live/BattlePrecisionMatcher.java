package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattlePrecisionMatcher {

    @SerializedName("room")
    public Room room;

    @SerializedName("status")
    public int status;

    @SerializedName("tags")
    public List<BattleRivalTag> tagList;

    @SerializedName("open_id")
    public String userId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Status {
        StatusUndefined,
        StatusNotReady,
        StatusReady,
        StatusRejected;

        public static Status valueOf(String str) {
            return (Status) ZeusTransformUtils.preCheckCast(Enum.valueOf(Status.class, str), Status.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
