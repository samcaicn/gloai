package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: LuckyBoxMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cm extends i {

    @SerializedName("user")
    public User a;

    @SerializedName("box_id")
    public long b;

    @SerializedName("send_time")
    public long c;

    @SerializedName("delay_time")
    public int d;

    @SerializedName("box_type")
    public int e;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public String f;

    @SerializedName("diamond_count")
    public int g;

    @SerializedName("priority")
    public int h;

    @SerializedName("large")
    public boolean i;

    @SerializedName("description_list")
    public List<com.bytedance.android.livesdk.chatroom.model.ag> j;

    @SerializedName("background")
    public ImageModel k;

    @SerializedName("is_official")
    public boolean l;

    @SerializedName("lucky_icon")
    @Deprecated
    public ImageModel m;

    @SerializedName("display_duration")
    public long n;

    @SerializedName("box_status")
    public int o;

    @SerializedName("flat_duration")
    public int p;

    @SerializedName("unpack_type")
    public int q;

    @SerializedName("rush_condition")
    public int r;

    @SerializedName("business_type")
    public long s;

    @SerializedName("top_cover_image")
    public ImageModel t;

    @SerializedName("bottom_cover_image")
    public ImageModel u;

    @SerializedName("bottom_comment_msg")
    public com.bytedance.android.livesdk.chatroom.model.af v;

    @SerializedName("is_risky_owner")
    public boolean w;
    public transient boolean x;
    public transient WeakReference<com.bytedance.android.livesdk.chatroom.textmessage.b> y;
    public transient boolean z = true;
    public transient boolean A = false;

    public boolean canText() {
        return true;
    }

    public cm() {
        setType(MessageType.LUCKY_BOX);
    }

    public long a() {
        return (this.c + (this.d * 1000)) - com.bytedance.android.livesdk.utils.ntp.a.a();
    }
}
