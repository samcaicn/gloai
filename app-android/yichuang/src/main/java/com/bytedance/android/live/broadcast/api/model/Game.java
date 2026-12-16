package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class Game {

    @SerializedName("game_id")
    public long gameId;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("name")
    public String name;

    public String toJsonString() {
        if (com.bytedance.android.live.core.setting.n.c() != null) {
            return com.bytedance.android.live.core.setting.n.c().toJson(this);
        }
        return GsonHelper.get().toJson(this);
    }

    public static Game fromJson(String str) {
        try {
            return com.bytedance.android.live.core.setting.n.c() != null ? (Game) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.n.c().fromJson(str, Game.class), Game.class, "com.byted.broadcast.lite") : (Game) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, Game.class), Game.class, "com.byted.broadcast.lite");
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }
}
