package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: GameInviteMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class au extends i {

    @SerializedName("invite_item")
    public a a;

    @SerializedName("invitation_switch")
    public b b;

    @SerializedName("config_extra")
    public String c;

    /* compiled from: GameInviteMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("id")
        public String a;

        @SerializedName("id_str")
        public String b;

        @SerializedName("kind")
        public int c;

        @SerializedName("create_time")
        public long d;

        @SerializedName("now_time")
        public long e;

        @SerializedName("expire_time")
        public long f;

        @SerializedName("status")
        public int g;

        @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
        public long h;
    }

    /* compiled from: GameInviteMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {

        @SerializedName("id")
        public long a;

        @SerializedName("game_kind")
        public int b;

        @SerializedName("game_id")
        public long c;

        @SerializedName("play_kind")
        public int d;

        @SerializedName("status")
        public int e;

        @SerializedName("message")
        public String f;

        @SerializedName("extra_base")
        public c g;

        @SerializedName("extra_for_open")
        public d h;

        @SerializedName("id_str")
        public String i;
    }

    /* compiled from: GameInviteMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c {

        @SerializedName("schema_for_check")
        public String a;
    }

    /* compiled from: GameInviteMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d {

        @SerializedName("schema_for_open")
        public String a;
    }

    public au() {
        this.type = MessageType.GAME_INVITE_MESSAGE;
    }
}
