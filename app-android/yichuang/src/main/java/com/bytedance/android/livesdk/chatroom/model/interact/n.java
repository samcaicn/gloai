package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: RivalsSearchAnchorInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class n {

    @SerializedName("tags")
    public List<BattleRivalTag> a;

    @SerializedName("open_id")
    private String b;

    @SerializedName("sec_user_id")
    private String c;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    private long d;

    @SerializedName("avatar_thumb")
    private ImageModel e;

    @SerializedName("nick_name")
    private String f;

    @SerializedName("short_id")
    private long g;

    @SerializedName("fans_num")
    private long h;

    @SerializedName("link_status")
    private long i;

    @SerializedName("custom_verify")
    private String j;

    @SerializedName("display_id")
    private String k;

    @SerializedName("room")
    private Room l;

    public String a() {
        return this.b;
    }

    public long b() {
        return this.d;
    }

    public ImageModel c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public long e() {
        return this.h;
    }

    public long f() {
        return this.i;
    }

    public String g() {
        return this.j;
    }

    public String h() {
        return this.k;
    }

    public Room i() {
        return this.l;
    }
}
