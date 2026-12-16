package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RedPacket.java */
/* renamed from: com.bytedance.android.livesdk.message.model.do, reason: invalid class name */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class Cdo {

    @SerializedName("red_packet_group_id")
    public long a;

    @SerializedName("bonus_type")
    public long b;

    @SerializedName("combo_count")
    public long c;

    @SerializedName("bonus_count")
    public long d;

    @SerializedName("count_down")
    public long e;

    @SerializedName("rush_time")
    public long f;

    @SerializedName("icon_url")
    public String g;

    @SerializedName("disappear_time")
    public long h;

    @SerializedName("owner")
    public a i;

    @SerializedName("total_count_down")
    public long j;

    @SerializedName("red_packet_source")
    public String k;

    /* compiled from: RedPacket.java */
    /* renamed from: com.bytedance.android.livesdk.message.model.do$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("user_id")
        long a;

        @SerializedName("name")
        String b;

        @SerializedName("avatar_url")
        String c;
        ImageModel d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            ImageModel imageModel = this.d;
            if (imageModel == null || Lists.isEmpty(imageModel.mUrls)) {
                return;
            }
            this.c = (String) ZeusTransformUtils.preCheckCast(this.d.mUrls.get(0), String.class, "com.byted.broadcast.lite");
        }
    }
}
