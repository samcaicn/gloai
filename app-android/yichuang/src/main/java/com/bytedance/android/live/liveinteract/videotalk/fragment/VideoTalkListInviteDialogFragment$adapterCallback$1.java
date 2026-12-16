package com.bytedance.android.live.liveinteract.videotalk.fragment;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.e.s;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import me.a.a.e;

/* compiled from: VideoTalkListInviteDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListInviteDialogFragment$adapterCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "accept", "", "linkPlayerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invite", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkListInviteDialogFragment$adapterCallback$1 implements s {
    final /* synthetic */ VideoTalkListInviteDialogFragment this$0;

    public void accept(d dVar) {
        l.d(dVar, "linkPlayerInfo");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoTalkListInviteDialogFragment$adapterCallback$1(VideoTalkListInviteDialogFragment videoTalkListInviteDialogFragment) {
        this.this$0 = videoTalkListInviteDialogFragment;
    }

    public void invite(final d dVar) {
        AdminLinkManager adminLinkManager;
        SimpleAnchorLinkListener simpleAnchorLinkListener;
        AnchorLinkManager anchorLinkManager;
        AnchorLinkManager anchorLinkManager2;
        SimpleAnchorLinkListener simpleAnchorLinkListener2;
        l.d(dVar, "linkPlayerInfo");
        User a = dVar.a();
        if (a != null) {
            this.this$0.mInviteCallback = (SimpleAnchorLinkListener) ZeusTransformUtils.preCheckCast(new SimpleAnchorLinkListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListInviteDialogFragment$adapterCallback$1$invite$$inlined$let$lambda$1
                @Override // com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
                public void onInviteSuccess(String str, o oVar) {
                    l.d(str, "uid");
                    l.d(oVar, "result");
                    dVar.C = true;
                    e mAdapter = VideoTalkListInviteDialogFragment$adapterCallback$1.this.this$0.getMAdapter();
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    }
                }
            }, SimpleAnchorLinkListener.class, "com.byted.broadcast.lite");
            Room room = this.this$0.getRoom();
            if (room != null) {
                if (this.this$0.isAnchor()) {
                    IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
                    if (a2 != null && (anchorLinkManager2 = a2.getAnchorLinkManager()) != null) {
                        simpleAnchorLinkListener2 = this.this$0.mInviteCallback;
                        if (simpleAnchorLinkListener2 == null) {
                            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                        }
                        anchorLinkManager2.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(simpleAnchorLinkListener2, IAdminLinkListener.class, "com.byted.broadcast.lite"));
                    }
                    IVideoTalkAnchorService a3 = IVideoTalkAnchorService.a.a();
                    if (a3 != null && (anchorLinkManager = a3.getAnchorLinkManager()) != null) {
                        long id = room.getId();
                        String id2 = a.getId();
                        l.b(id2, "it.id");
                        String secUid = a.getSecUid();
                        l.b(secUid, "it.secUid");
                        anchorLinkManager.a(id, id2, secUid, 16);
                    }
                } else if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                    IVideoTalkAdminService a4 = IVideoTalkAdminService.a.a();
                    if (a4 != null && (adminLinkManager = a4.getAdminLinkManager()) != null) {
                        simpleAnchorLinkListener = this.this$0.mInviteCallback;
                        if (simpleAnchorLinkListener == null) {
                            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                        }
                        adminLinkManager.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(simpleAnchorLinkListener, IAdminLinkListener.class, "com.byted.broadcast.lite"));
                    }
                    IVideoTalkAdminService a5 = IVideoTalkAdminService.a.a();
                    if (a5 != null) {
                        long id3 = room.getId();
                        String id4 = a.getId();
                        l.b(id4, "it.id");
                        String secUid2 = a.getSecUid();
                        l.b(secUid2, "it.secUid");
                        a5.invite(id3, id4, secUid2, 16);
                    }
                } else {
                    if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
                    } else {
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
                    }
                    LinkSlardarMonitor.a(TalkRoomOperate.INVITE);
                }
            }
            String str = this.this$0.isAnchor() ? "anchor" : "administrator";
            String id5 = a.getId();
            l.b(id5, "it.id");
            TalkRoomLogUtils.a(str, id5, "list", (Boolean) null, 8, (Object) null);
        }
    }
}
