package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerSetting {

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("max_member_limit")
    public long maxLimit;

    @SerializedName("owner_room_id")
    public long ownerRoomId;

    @SerializedName("owner_open_id")
    public String ownerUserId;

    @SerializedName("scene")
    public int scene;

    @SerializedName("vendor")
    public int vendor;
}
