package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Reservation {

    @SerializedName("appointment_id")
    public long appointmentId;

    @SerializedName("btn_color")
    public String buttonColor;

    @SerializedName("btn_rect")
    public List<Long> buttonRect;

    @SerializedName("is_reserved")
    public boolean isReserved;
}
