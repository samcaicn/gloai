package com.bytedance.android.livesdk.microom.api.a;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* compiled from: NextRoomData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public long a;

    @SerializedName("next_room")
    public Room b;

    @SerializedName("start_timestamp")
    public long c;
}
