package com.bytedance.android.livesdk.koi;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: KoiRoomStatusResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {

    @SerializedName("director_icon")
    public ImageModel a;

    @SerializedName("cur_round_index")
    public int b;

    @SerializedName("status")
    public int c;

    @SerializedName("director_schema_url")
    public String d;

    public int a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }

    public String toString() {
        return "KoiRoomStatusResponse{, curRoundIndex='" + this.b + "', status='" + this.c + "', directorSchemaUrl=" + this.d + '}';
    }
}
