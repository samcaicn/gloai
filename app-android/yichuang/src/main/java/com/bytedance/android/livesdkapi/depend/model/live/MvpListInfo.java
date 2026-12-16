package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MvpListInfo {

    @SerializedName("anchor_open_id")
    public String anchorId;

    @SerializedName("anchor_union_id")
    public String anchorUnionId;

    @SerializedName("rank_list")
    public List<MvpExtra> rankList;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class MvpExtra {

        @SerializedName("avatar_thumb")
        public ImageModel avatar;

        @SerializedName("nickname")
        public String nickname;

        @SerializedName("score")
        public int score;

        @SerializedName("union_id")
        public String unionId;

        @SerializedName("open_id")
        public String userId;
    }
}
