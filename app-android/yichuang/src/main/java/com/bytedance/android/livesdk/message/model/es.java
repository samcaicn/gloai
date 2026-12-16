package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: UpdateKoiRoomStatusMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class es extends i {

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

    public es() {
        this.type = MessageType.UPDATE_KOI_ROOM_STATUS_MESSAGE;
    }
}
