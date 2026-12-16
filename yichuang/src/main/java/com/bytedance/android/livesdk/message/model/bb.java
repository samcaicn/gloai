package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: GiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bb extends i implements com.bytedance.android.livesdk.message.d {

    @SerializedName("user")
    User a;

    @SerializedName("to_user")
    User b;

    @SerializedName("gift_id")
    long c;

    @SerializedName("repeat_count")
    int d;

    @SerializedName("fan_ticket_count")
    int e;

    @SerializedName("room_fan_ticket_count")
    long f;

    @SerializedName("repeat_end")
    int g;

    @SerializedName("combo_count")
    int h;

    @SerializedName("group_count")
    int i;

    @SerializedName("group_id")
    long j;

    @SerializedName("text_effect")
    el k;

    @SerializedName("public_area_common")
    public PublicAreaCommon l;
    public transient boolean m;

    @SerializedName("priority")
    ba n;

    @SerializedName("gift")
    com.bytedance.android.livesdk.gift.model.c o;

    @SerializedName("log_id")
    String p;

    @SerializedName("tray_display_text")
    Text q;

    @SerializedName("banned_display_effects")
    int r;
    public int s;
    private boolean t;

    public bb() {
        this.type = MessageType.GIFT;
        this.t = false;
    }

    public void a(PublicAreaCommon publicAreaCommon) {
        this.l = publicAreaCommon;
    }

    public ImageModel d() {
        PublicAreaCommon publicAreaCommon = this.l;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    public String e() {
        return this.p;
    }

    public void a(String str) {
        this.p = str;
    }

    public el f() {
        return this.k;
    }

    public long g() {
        return this.c;
    }

    public void a(long j) {
        this.c = j;
    }

    public int h() {
        return this.d;
    }

    public void a(int i) {
        this.d = i;
    }

    public User i() {
        return this.a;
    }

    public void a(User user) {
        this.a = user;
    }

    public int j() {
        return this.e;
    }

    public void b(int i) {
        this.e = i;
    }

    public long k() {
        return this.f;
    }

    public void b(long j) {
        this.f = j;
    }

    public void a(Text text) {
        this.q = text;
    }

    public int l() {
        return this.g;
    }

    public void c(int i) {
        this.g = i;
    }

    public Text m() {
        return this.q;
    }

    public boolean canText() {
        return this.a != null;
    }

    public User n() {
        return this.b;
    }

    public void b(User user) {
        this.b = user;
    }

    public int o() {
        return this.h;
    }

    @SerializedName("combo_count")
    public void d(int i) {
        this.h = i;
    }

    public int p() {
        return this.i;
    }

    @SerializedName("group_count")
    public void e(int i) {
        this.i = i;
    }

    public long q() {
        return this.j;
    }

    @SerializedName("group_id")
    public void c(long j) {
        this.j = j;
    }

    public boolean r() {
        return this.t;
    }

    public void a(boolean z) {
        this.t = z;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public ba a() {
        return this.n;
    }

    @SerializedName("gift")
    public void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.o = cVar;
    }

    public com.bytedance.android.livesdk.gift.model.c s() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public boolean b() {
        return this.m;
    }

    @Override // com.bytedance.android.livesdk.message.d
    public String c() {
        if (this.n == null) {
            return "GiftMessage: invalid configure";
        }
        return "GiftMessage: priority: " + this.n.c + " queue size: " + this.n.a + " self: " + this.n.b;
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }

    public boolean t() {
        return (this.r & 1) != 0;
    }

    public boolean u() {
        return (this.r & 2) != 0;
    }

    public boolean v() {
        return (this.r & 4) != 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GiftMessage{fromUserId=");
        sb.append(this.a);
        sb.append(", toUserId=");
        User user = this.b;
        sb.append(user != null ? user.getId() : 0);
        sb.append(", giftId=");
        sb.append(this.c);
        sb.append(", repeatCount=");
        sb.append(this.d);
        sb.append(", fanTicketCount=");
        sb.append(this.e);
        sb.append(", repeatEnd=");
        sb.append(this.g);
        sb.append(", comboCount=");
        sb.append(this.h);
        sb.append(", groupCount=");
        sb.append(this.i);
        sb.append(", groupId=");
        sb.append(this.j);
        sb.append(", textEffect=");
        sb.append(GsonHelper.get().toJson(this.k));
        sb.append(", isUrgent=");
        sb.append(this.t);
        sb.append(", isLocal=");
        sb.append(this.m);
        sb.append(", bannedDisplayEffects=");
        sb.append(this.r);
        sb.append('}');
        return sb.toString();
    }
}
