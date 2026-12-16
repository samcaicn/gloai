package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LuckyBoxRushListResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ad {

    @SerializedName("succeed")
    public boolean a;

    @SerializedName("expired")
    public boolean b;

    @SerializedName("image")
    public ImageModel c;

    @SerializedName("text")
    public String d;

    @SerializedName("diamond_count")
    public int e;

    @SerializedName("rushed_list")
    public List<a> f;

    /* compiled from: LuckyBoxRushListResult.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("user")
        public User a;

        @SerializedName("image")
        public ImageModel b;

        @SerializedName("text")
        public String c;

        @SerializedName("nick_name")
        public String d;
    }
}
