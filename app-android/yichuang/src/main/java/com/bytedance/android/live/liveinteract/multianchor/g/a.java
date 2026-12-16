package com.bytedance.android.live.liveinteract.multianchor.g;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: AnchorLinkAutoMatchModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("bg_image")
    public ImageModel f5649a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("rival_room")
    public Room f5650b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("preview_user_list")
    public List<b> f5651c;

    @SerializedName("expect_time")
    public long d;

    @SerializedName("is_activity")
    public boolean e;
}
