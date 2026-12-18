package com.bytedance.android.live.base.model.rank;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* compiled from: FeedRankItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("user")
    public User f2255a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("score")
    public long f2256b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("rank")
    public long f2257c;

    @SerializedName("gap_description")
    public String d;

    @SerializedName("raw_ad_data")
    public String e;

    @SerializedName("room")
    public c f;

    @SerializedName("label")
    public String g;

    public Room a() {
        Room room = new Room();
        room.setOwner(this.f2255a);
        c cVar = this.f;
        if (cVar != null) {
            room.setCover(cVar.e);
            room.setId(this.f.f2260a.longValue());
            room.setIdStr(this.f.f2261b);
            room.setTitle(this.f.f2262c);
            room.setUserCount((int) this.f.d);
            room.contentLabel = this.f.g_;
        }
        return room;
    }
}
