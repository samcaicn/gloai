package com.bytedance.android.live.liveinteract.plantform.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: PlayerInfoListData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i {

    @SerializedName("user")
    public List<d> a;

    @SerializedName("locked_positions")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.g> b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("total_count")
    public int d;

    @SerializedName("next_cursor")
    public String e;

    @SerializedName("pre_link_users")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> f;
}
