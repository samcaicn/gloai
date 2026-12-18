package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TopTip.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class aa {

    @SerializedName("content")
    public String a;

    @SerializedName("img")
    public ImageModel b;

    @SerializedName("top_tip_type")
    public long c;

    @SerializedName("scheme_url")
    public String d;

    /* compiled from: TopTip.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        TopTipUndefined,
        TopTipTeamTask,
        TopTipPunish;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }
}
