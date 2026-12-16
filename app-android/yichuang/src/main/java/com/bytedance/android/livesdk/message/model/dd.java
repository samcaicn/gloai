package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: PrizeNoticeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dd extends i {

    @SerializedName("asset_id")
    public long a;

    @SerializedName("image_info")
    public a b;

    @SerializedName("landscape_bg_img")
    public ImageModel c;

    @SerializedName("landscape_content")
    public String d;

    public dd() {
        this.type = MessageType.PRIZE_NOTICE_MESSAGE;
    }

    /* compiled from: PrizeNoticeMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("img")
        public ImageModel a;

        @SerializedName("start")
        public long b;

        @SerializedName("duration")
        public long c;

        @SerializedName("x")
        public long d;

        @SerializedName("y")
        public long e;

        @SerializedName("width")
        public long f;

        @SerializedName("height")
        public long g;

        @SerializedName("need_circle")
        public boolean h;

        public float a() {
            return ((float) this.d) / 10000.0f;
        }

        public float b() {
            return ((float) this.e) / 10000.0f;
        }

        public float c() {
            return ((float) this.f) / 10000.0f;
        }

        public float d() {
            return ((float) this.g) / 10000.0f;
        }
    }
}
