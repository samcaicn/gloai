package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: ListRivalsSearchData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i {

    @SerializedName("anchor_info_list")
    private List<n> a;

    @SerializedName("has_more")
    private boolean b;

    @SerializedName("search_id")
    private String c;

    public List<n> a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }
}
