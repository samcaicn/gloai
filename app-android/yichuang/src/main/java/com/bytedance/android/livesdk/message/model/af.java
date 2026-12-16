package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: DoodleGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class af extends i implements com.bytedance.android.livesdk.message.d {

    @SerializedName("user")
    User a;

    @SerializedName("to_user")
    User b;

    @SerializedName("gift_id")
    long c;

    @SerializedName("repeat_count")
    int d;

    @SerializedName("fan_ticket_count")
    long e;

    @SerializedName("room_fan_ticket_count")
    long f;

    @SerializedName("compose")
    ag g;

    @SerializedName("priority")
    ba h;

    @SerializedName("tray_display_text")
    Text i;
    public transient boolean j;

    @SerializedName("log_id")
    String k;

    @SerializedName("public_area_common")
    public PublicAreaCommon l;
    public int m;

    public af() {
        this.type = MessageType.DOODLE_GIFT;
    }

    public ImageModel d() {
        PublicAreaCommon publicAreaCommon = this.l;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    public long e() {
        return this.c;
    }

    public User f() {
        return this.a;
    }

    public long g() {
        return this.e;
    }

    public long h() {
        return this.f;
    }

    public Text i() {
        return this.i;
    }

    public ag j() {
        return this.g;
    }

    public boolean canText() {
        return this.a != null;
    }

    public User k() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public ba a() {
        return this.h;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public boolean b() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public String c() {
        if (this.h == null) {
            return "DoodleGiftMessage: invalid configure";
        }
        return "DoodleGiftMessage: priority: " + this.h.c + " queue size: " + this.h.a + " self: " + this.h.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DoodleGiftMessage{fromUserId=");
        User user = this.a;
        Object obj = 0;
        sb.append(user != null ? user.getId() : obj);
        sb.append(", toUserId=");
        User user2 = this.b;
        if (user2 != null) {
            obj = user2.getId();
        }
        sb.append(obj);
        sb.append(", giftId=");
        sb.append(this.c);
        sb.append(", repeatCount=");
        sb.append(this.d);
        sb.append(", fanTicketCount=");
        sb.append(this.e);
        sb.append(", compose=");
        sb.append(GsonHelper.get().toJson(this.g));
        sb.append('}');
        return sb.toString();
    }
}
