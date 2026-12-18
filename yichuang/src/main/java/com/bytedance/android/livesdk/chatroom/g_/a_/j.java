package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeMedal;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: BattleRival.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j {

    @SerializedName("room")
    public Room a;

    @SerializedName("extra_info")
    public u b;

    @SerializedName("tags")
    public List<BattleRivalTag> c;

    @SerializedName("room_tags")
    public List<BattleRivalTag> d;

    @SerializedName("user_tags")
    public List<BattleRivalTag> e;

    @SerializedName("recommend_reason")
    public String f;

    @SerializedName("is_highlight")
    public boolean g;

    @SerializedName("invite_button")
    public k h;

    @SerializedName("activity_medal")
    public BattleStarActivityGradeMedal i;

    public Room a() {
        return this.a;
    }

    public u b() {
        return this.b;
    }
}
