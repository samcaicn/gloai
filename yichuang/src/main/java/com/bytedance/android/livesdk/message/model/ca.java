package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.liveinteract.videotalk.DiffCallBack;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LinkMicMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ca extends i {

    @SerializedName("tips")
    public String A;

    @SerializedName("end_reason")
    public int B;

    @SerializedName("invite_type")
    public int C;

    @SerializedName("sub_type")
    public long D;

    @SerializedName("confluence_type")
    public int E;

    @SerializedName("rtc_ext_info")
    public String F;

    @SerializedName("inviter_rival_extra")
    public com.bytedance.android.livesdk.chatroom.g_.a_.u G;

    @SerializedName("rtc_app_id")
    public String H;

    @SerializedName("app_id")
    public String I;

    @SerializedName("app_sign")
    public String J;

    @SerializedName("anchor_linkmic_id_str")
    public String K;

    @SerializedName("rival_anchor_open_id")
    public String L;

    @SerializedName("rival_linkmic_id")
    public long M;

    @SerializedName("rival_linkmic_id_str")
    public String N;

    @SerializedName("scene")
    public int O;

    @SerializedName("support_update_link_type")
    public boolean P;

    @SerializedName("play_modes")
    public List<Integer> Q;

    @SerializedName("linked_list_users")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> R;

    @SerializedName("invitor_info")
    public a S;

    @SerializedName("link_type")
    public int T;

    @SerializedName("source")
    public int U;

    @SerializedName("backup_anchor_linkmic_info")
    public com.bytedance.android.livesdk.message.linker.a V;

    @SerializedName("locked_positions")
    public List<com.bytedance.android.live.liveinteract.multianchor.g.g> W;

    @SerializedName("message_type")
    int a;

    @SerializedName("access_key")
    public String b;

    @SerializedName("anchor_linkmic_id")
    public int c;

    @SerializedName("open_id")
    public String d;

    @SerializedName(DiffCallBack.PAYLOAD_KEY_FAN_TICKET)
    public long e;

    @SerializedName("total_linkmic_fan_ticket")
    long f;

    @SerializedName("channel_id")
    public long g;

    @SerializedName("layout")
    public int h;

    @SerializedName("vendor")
    public int i;

    @SerializedName("dimension")
    public int j;

    @SerializedName(FileUtils.PICTURE_THEME)
    public String k;

    @SerializedName("invite_open_id")
    public String l;

    @SerializedName("answer")
    public int m;

    @SerializedName("reply_type")
    public int n;

    @SerializedName("reply_prompts")
    public String o;

    @SerializedName("start_time_ms")
    public long p;

    @SerializedName("duration")
    public int q;

    @SerializedName("user_scores")
    public List<BattleScorePair> r;

    @SerializedName("match_type")
    public int s;

    @SerializedName("win")
    public boolean t;

    @SerializedName("prompts")
    public String u;

    @SerializedName("to_open_id")
    public String v;

    @SerializedName("sec_to_user_id")
    public String w;

    @SerializedName("from_open_id")
    public String x;

    @SerializedName("sec_from_user_id")
    @Deprecated
    public String y;

    @SerializedName("from_room_id")
    public long z;

    /* compiled from: LinkMicMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("invitor_nick_name")
        public String a;

        @SerializedName("invitor_avatar")
        public ImageModel b;
    }

    public ca() {
        this.type = MessageType.LINK_MIC;
    }

    public int getType() {
        return this.a;
    }

    public int a() {
        return this.O;
    }
}
