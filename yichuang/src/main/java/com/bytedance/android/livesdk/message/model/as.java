package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameGiftMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class as extends i {

    @SerializedName("gift_id")
    public long a;

    @SerializedName("fan_ticket_count")
    public long b;

    @SerializedName("user")
    public User c;

    @SerializedName("to_user")
    public User d;

    @SerializedName("normalContent")
    public String e;

    @SerializedName("monkey_data")
    public a f;

    @SerializedName("log_id")
    public String g;

    @SerializedName("public_area_common")
    public PublicAreaCommon h;

    /* compiled from: GameGiftMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("score")
        public int a;

        @SerializedName("break_record")
        public boolean b;

        @SerializedName("need_popup")
        public boolean c;

        @SerializedName("popup_content")
        public String d;
    }

    public as() {
        this.type = MessageType.GAME_GIFT_MESSAGE;
    }

    public boolean canText() {
        return this.c != null;
    }

    public static bb a(as asVar) {
        if (asVar == null) {
            return null;
        }
        bb bbVar = new bb();
        bbVar.setBaseMessage(asVar.getBaseMessage());
        bbVar.a(asVar.a);
        bbVar.a(asVar.c);
        bbVar.b(asVar.d);
        bbVar.c(0);
        bbVar.setType(asVar.type);
        bbVar.a(asVar.h);
        return bbVar;
    }
}
