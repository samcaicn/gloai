package com.bytedance.android.livesdk.message.model;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkMicAudienceEnterMessageExtra;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBanContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCancelContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCloseContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCreateContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerWaitingListChangeContent;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkerMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ch extends i {

    @SerializedName("message_type")
    public int a;

    @SerializedName("linker_id")
    public long b;

    @SerializedName("scene")
    public int c;

    @SerializedName("invite_content")
    public LinkerInviteContent d;

    @SerializedName("reply_content")
    public LinkerReplyContent e;

    @SerializedName("create_content")
    public LinkerCreateContent f;

    @SerializedName("close_content")
    public LinkerCloseContent g;

    @SerializedName("enter_content")
    public LinkerEnterContent h;

    @SerializedName("leave_content")
    public LinkerLeaveContent i;

    @SerializedName("ban_content")
    public LinkerBanContent j;

    @SerializedName("cancel_content")
    public LinkerCancelContent k;

    @SerializedName("kick_out_content")
    public LinkerKickOutContent l;

    @SerializedName("linked_list_change_content")
    public LinkerLinkedListChangeContent m;

    @SerializedName("update_user_content")
    public LinkerUpdateUserContent n;

    @SerializedName("waiting_list_change_content")
    public LinkerWaitingListChangeContent o;

    @SerializedName("sys_kick_out_content")
    public LinkerSysKickOutContent p;

    @SerializedName("lock_position_content")
    public LinkerLockPositionContent q;

    @SerializedName("apply_strong_reminder_content")
    public com.bytedance.android.livesdk.message.linker.c r;

    @SerializedName("update_link_type_apply_content")
    public LinkerUpdateLinkTypeApplyContent s;

    @SerializedName("update_link_type_reply_content")
    public LinkerUpdateLinkTypeReplyContent t;

    @SerializedName("follow_strong_guide_content")
    public LinkerFollowStrongGuideContent u;

    @SerializedName("anchor_stream_switch_content")
    public com.bytedance.android.livesdk.message.linker.b v;

    @SerializedName("extra")
    public String w;

    @SerializedName("switch_scene_content")
    public com.bytedance.android.livesdk.message.linker.d x;
    private BattleLinkerInviteMessageExtra y;
    private LinkMicAudienceEnterMessageExtra z;

    public BattleLinkerInviteMessageExtra a() {
        BattleLinkerInviteMessageExtra battleLinkerInviteMessageExtra = this.y;
        if (battleLinkerInviteMessageExtra != null) {
            return battleLinkerInviteMessageExtra;
        }
        if (this.w == null) {
            return null;
        }
        try {
            BattleLinkerInviteMessageExtra battleLinkerInviteMessageExtra2 = (BattleLinkerInviteMessageExtra) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(BattleLinkerInviteMessageExtra.class).decode(new com.bytedance.android.tools.pbadapter.a.g().a(com.bytedance.android.tools.pbadapter.a.d.a(Base64.decode(this.w, 0)))), BattleLinkerInviteMessageExtra.class, "com.byted.broadcast.lite");
            this.y = battleLinkerInviteMessageExtra2;
            return battleLinkerInviteMessageExtra2;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("ttlive_msg", e.toString());
            return null;
        }
    }

    public ch() {
        this.type = MessageType.LINKER;
    }

    public LinkMicAudienceEnterMessageExtra b() {
        LinkMicAudienceEnterMessageExtra linkMicAudienceEnterMessageExtra = this.z;
        if (linkMicAudienceEnterMessageExtra != null) {
            return linkMicAudienceEnterMessageExtra;
        }
        if (TextUtils.isEmpty(this.w)) {
            return null;
        }
        try {
            LinkMicAudienceEnterMessageExtra linkMicAudienceEnterMessageExtra2 = (LinkMicAudienceEnterMessageExtra) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(LinkMicAudienceEnterMessageExtra.class).decode(new com.bytedance.android.tools.pbadapter.a.g().a(com.bytedance.android.tools.pbadapter.a.d.a(Base64.decode(this.w, 0)))), LinkMicAudienceEnterMessageExtra.class, "com.byted.broadcast.lite");
            this.z = linkMicAudienceEnterMessageExtra2;
            return linkMicAudienceEnterMessageExtra2;
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.e("ttlive_msg", e.toString());
            return null;
        }
    }
}
