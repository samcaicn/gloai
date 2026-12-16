package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: ListSearchHintData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j {

    @SerializedName("source")
    private String a;

    @SerializedName("type")
    private String b;

    @SerializedName("words")
    private List<p> c;

    public String getType() {
        return this.b;
    }

    public List<p> a() {
        return this.c;
    }
}
