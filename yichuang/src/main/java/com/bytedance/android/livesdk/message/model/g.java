package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: BackRecordVideoMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends i {

    @SerializedName("m3u8_url")
    public String a = null;

    @SerializedName("ts_urls")
    public List<String> b = null;

    @SerializedName("execution_id")
    public String c = null;

    @SerializedName("succeed")
    public boolean d = false;

    @SerializedName("start_time")
    public long e = 0;

    @SerializedName("end_time")
    public long f = 0;

    public g() {
        this.type = MessageType.ANCHOR_BACK_RECORD_MESSAGE;
    }
}
