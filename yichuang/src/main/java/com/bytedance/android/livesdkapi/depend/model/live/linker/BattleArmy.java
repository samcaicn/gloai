package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleArmy {

    @SerializedName("anchor_open_id")
    public String anchorId;

    @SerializedName("anchor_id_str")
    public String anchorIdStr;

    @SerializedName("rank_list")
    public List<RankUser> rankList;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class RankUser {

        @SerializedName("avatar_thumb")
        public ImageModel avatar;

        @SerializedName("nickname")
        public String nickname;

        @SerializedName("score")
        public int score;

        @SerializedName("user_id_str")
        public String uidStr;

        @SerializedName("open_id")
        public String userId;
    }
}
