package com.bytedance.android.live.liveinteract.videotalk.fragment;

import android.text.TextUtils;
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
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: VideoTalkListApplyDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/videotalk/fragment/VideoTalkListApplyDialogFragment$adapterCallback$1", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/list/ListCallback;", "accept", "", "linkPlayerInfo", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "invite", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkListApplyDialogFragment$adapterCallback$1 implements s {
    final /* synthetic */ VideoTalkListApplyDialogFragment this$0;

    public void invite(d dVar) {
        l.d(dVar, "linkPlayerInfo");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoTalkListApplyDialogFragment$adapterCallback$1(VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment) {
        this.this$0 = videoTalkListApplyDialogFragment;
    }

    public void accept(final d dVar) {
        AdminLinkManager adminLinkManager;
        IAdminLinkListener iAdminLinkListener;
        AnchorLinkManager anchorLinkManager;
        IAdminLinkListener iAdminLinkListener2;
        l.d(dVar, "linkPlayerInfo");
        this.this$0.mPermitCallback = (IAdminLinkListener) ZeusTransformUtils.wrapperContextForParams((IAdminLinkListener) ZeusTransformUtils.preCheckCast(new SimpleAnchorLinkListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.fragment.VideoTalkListApplyDialogFragment$adapterCallback$1$accept$1
            @Override // com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
            public void onPermitSuccess(String uid) {
                l.d(uid, "uid");
                VideoTalkListApplyDialogFragment videoTalkListApplyDialogFragment = VideoTalkListApplyDialogFragment$adapterCallback$1.this.this$0;
                User a = dVar.a();
                l.b(a, "linkPlayerInfo.user");
                String id = a.getId();
                l.b(id, "linkPlayerInfo.user.id");
                videoTalkListApplyDialogFragment.revertApplyUserFromAdapterList(id);
            }

            @Override // com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener, com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
            public void onPermitFailed(String uid, Throwable throwable) {
                l.d(uid, "uid");
                dVar.D = false;
            }
        }, IAdminLinkListener.class, "com.byted.broadcast.lite"), IAdminLinkListener.class, "com.byted.broadcast.lite");
        if (this.this$0.isAnchor()) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null && (anchorLinkManager = a.getAnchorLinkManager()) != null) {
                iAdminLinkListener2 = this.this$0.mPermitCallback;
                if (iAdminLinkListener2 != null) {
                    anchorLinkManager.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast((SimpleAnchorLinkListener) ZeusTransformUtils.preCheckCast(iAdminLinkListener2, SimpleAnchorLinkListener.class, "com.byted.broadcast.lite"), IAdminLinkListener.class, "com.byted.broadcast.lite"));
                } else {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                }
            }
            IVideoTalkAnchorService a2 = IVideoTalkAnchorService.a.a();
            if (a2 != null) {
                a2.permit(dVar);
            }
        } else if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            IVideoTalkAdminService a3 = IVideoTalkAdminService.a.a();
            if (a3 != null && (adminLinkManager = a3.getAdminLinkManager()) != null) {
                iAdminLinkListener = this.this$0.mPermitCallback;
                if (iAdminLinkListener != null) {
                    adminLinkManager.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast((SimpleAnchorLinkListener) ZeusTransformUtils.preCheckCast(iAdminLinkListener, SimpleAnchorLinkListener.class, "com.byted.broadcast.lite"), IAdminLinkListener.class, "com.byted.broadcast.lite"));
                } else {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                }
            }
            IVideoTalkAdminService a4 = IVideoTalkAdminService.a.a();
            if (a4 != null) {
                a4.permit(dVar);
            }
        } else {
            if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
            }
            LinkSlardarMonitor.a(TalkRoomOperate.PERMIT);
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.a;
        User a5 = dVar.a();
        l.b(a5, "linkPlayerInfo.user");
        String id = a5.getId();
        l.b(id, "linkPlayerInfo.user.id");
        TalkRoomLogUtils.a(talkRoomLogUtils, id, this.this$0.isAnchor() ? "anchor" : "administrator", (List) null, "list", !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.o != null ? r13.applyReason : null, CharSequence.class, "com.byted.broadcast.lite")), 4, (Object) null);
    }
}
