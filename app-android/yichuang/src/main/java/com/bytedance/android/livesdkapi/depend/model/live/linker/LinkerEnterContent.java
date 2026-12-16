package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.liveinteract.multianchor.g.e;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerEnterContent {

    @SerializedName("apply_type")
    public int mApplyType;

    @SerializedName("city_effect")
    public CityEffect mCityEffect;

    @SerializedName("linked_users")
    public List<e> mLinkUsers;

    @SerializedName("match_effect")
    public MatchEffect mMatchEffect;

    @SerializedName("user_open_id")
    public String mUserOpenId;

    @SerializedName("pre_link_users")
    public List<e> preOnlineUsers;
}
