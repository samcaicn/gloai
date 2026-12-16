package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleConfig {

    @SerializedName("game_id")
    public long gameId;

    @SerializedName("prop_id")
    public long propId;

    @SerializedName("toast")
    public String toast;

    public String toJsonString() {
        return GsonHelper.get().toJson(this);
    }

    public static BattleConfig fromJson(String str) {
        try {
            return (BattleConfig) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, BattleConfig.class), BattleConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }
}
