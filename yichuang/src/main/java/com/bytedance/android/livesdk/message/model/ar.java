package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.google.gson.annotations.SerializedName;

/* compiled from: FreeCellGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ar extends i {

    @SerializedName("gift_id")
    public long a;

    @SerializedName("fan_ticket_count")
    public long b;

    @SerializedName("room_fan_ticket_count")
    public long c;

    @SerializedName("group_count")
    public long d;

    @SerializedName("repeat_count")
    public long e;

    @SerializedName("combo_count")
    public long f;

    @SerializedName("user")
    public User g;

    @SerializedName("to_user")
    public User h;

    @SerializedName("free_cell")
    public com.bytedance.android.livesdk.gift.b.a.a i;
    public boolean j;

    @SerializedName("log_id")
    public String k;

    @SerializedName("public_area_common")
    public PublicAreaCommon l;

    public ar() {
        setType(MessageType.FREE_CELL_GIFT_MESSAGE);
    }

    public boolean canText() {
        return this.g != null;
    }

    public static bb a(ar arVar, boolean z) {
        if (arVar == null) {
            return null;
        }
        bb bbVar = new bb();
        bbVar.m = arVar.j;
        bbVar.setBaseMessage(arVar.getBaseMessage());
        bbVar.a(arVar.a);
        bbVar.b((int) arVar.b);
        bbVar.b(arVar.c);
        bbVar.e((int) arVar.d);
        bbVar.a((int) arVar.e);
        bbVar.d((int) arVar.f);
        bbVar.a(arVar.g);
        bbVar.b(arVar.h);
        bbVar.c(0);
        bbVar.a(arVar.l);
        if (z) {
            bbVar.setType(arVar.type);
        }
        return bbVar;
    }
}
