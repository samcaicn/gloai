package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: GroupRivals.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n {

    @SerializedName("group_rivals_type")
    public Long a;

    @SerializedName("rivals")
    public List<j> b;

    @SerializedName("impr_id")
    public String c;

    @SerializedName("group_name")
    public String d;

    @SerializedName("detail_type")
    public String e;

    /* compiled from: GroupRivals.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        GroupUndefined,
        GroupFeedFollowed,
        GroupFeedRecommend,
        GroupRivalsSearchHourlyRank,
        GroupRivalsActivity,
        GroupRivalsSearchPopularityRank;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
