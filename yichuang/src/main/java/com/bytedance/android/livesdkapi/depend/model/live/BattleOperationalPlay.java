package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleOperationalPlay {

    @SerializedName("multiple_matches_3")
    public BattleMultipleMatches3 multipleMatches3;

    @SerializedName("operational_play_type")
    public int operationalPlayType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum OperationalPlayType {
        OperationalPlayType_Unknwon,
        OperationalPlayType_Unknwon1,
        OperationalPlayType_MultipleMatches3;

        public static OperationalPlayType valueOf(String str) {
            return (OperationalPlayType) ZeusTransformUtils.preCheckCast(Enum.valueOf(OperationalPlayType.class, str), OperationalPlayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
