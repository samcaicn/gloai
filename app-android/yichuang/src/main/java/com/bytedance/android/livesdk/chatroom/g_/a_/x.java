package com.bytedance.android.livesdk.chatroom.g_.a_;

import com.bytedance.android.livesdk.chatroom.g_.a_.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* compiled from: RivalsListsData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class x {

    @SerializedName("followed_list")
    public List<Room> a;

    @SerializedName("recent_list")
    public List<Room> b;

    @SerializedName("recommend_list")
    public List<Room> c;

    @SerializedName("rival_extra_infos")
    public HashMap<Long, u> d;

    @SerializedName("auto_match_banner")
    public h e;

    @SerializedName("tips")
    public String f;

    @SerializedName("search_bar")
    public y g;

    @SerializedName("tip_bar")
    public z h;

    @SerializedName("skin_type")
    public int i;

    @SerializedName("room2tags")
    public HashMap<Long, Object> j;

    @SerializedName("activity_data")
    public v k;

    @SerializedName("panel_banner")
    public c.a l;

    @SerializedName("activity_time_config")
    public d m;
}
