package com.bytedance.android.live.liveinteract.plantform.widgt;

import android.content.Context;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.c_.b;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.linkpk.a;
import com.bytedance.android.live.liveinteract.plantform.a.h.c;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseAdminLinkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001b\u001a\u00020\u0014H\u0002J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0016H\u0016J \u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010&\u001a\u00020!H\u0016J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u001dH\u0016J\b\u0010+\u001a\u00020\u001dH\u0016J\u001a\u0010,\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0018\u0010/\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u00100\u001a\u000201H\u0016J\u001a\u00102\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020!H\u0016J\u001a\u00105\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u00106\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u00107\u001a\u00020\u001d2\u0006\u0010(\u001a\u000208H\u0016J\u0010\u00109\u001a\u00020\u001d2\u0006\u0010(\u001a\u000208H\u0016J\u0010\u0010:\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\u001d2\u0006\u0010(\u001a\u000208H\u0016J\u0010\u0010=\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0016J\u000e\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020@R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006A"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAdminLinkWidget;", "T", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter$ILinkUserInfo;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseGuestLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IAdminLinkListener;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "mAdminManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "getMAdminManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;", "setMAdminManager", "(Lcom/bytedance/android/live/liveinteract/plantform/core/AdminLinkManager;)V", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mIsKickingOut", "", "mReadWaitingListNum", "", "getMReadWaitingListNum", "()I", "setMReadWaitingListNum", "(I)V", "checkAdminPermission", "invite", "", "roomId", "", "uid", "", "secUid", "layout", "kickOut", "userId", "reqFrom", "onAnchorSwitchStream", "message", "Lcom/bytedance/android/livesdk/message/model/LinkerMessage;", "onCreate", "onDestroy", "onInviteFailed", "throwable", "", "onInviteSuccess", "result", "Lcom/bytedance/android/livesdk/chatroom/interact/model/LinkInviteResult;", "onKickOutFailed", "onKickOutSuccess", "toUserId", "onPermitFailed", "onPermitSuccess", "onReceiveAgreeAdminFirstInvite", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "onReceiveAutoJoin", "onReceiveLinkMicGuide", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage;", "onReceiveReply", "onReceiveUpdateUser", "permit", "targetUser", "Lcom/bytedance/android/live/base/model/user/User;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseAdminLinkWidget<T extends h.c> extends BaseGuestLinkWidget<T> implements IAdminLinkListener {
    private a dataHolder;
    public AdminLinkManager mAdminManager;
    private final CompositeDisposable mCompositeDisposable;
    private boolean mIsKickingOut;
    private int mReadWaitingListNum;

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onAnchorSwitchStream(ch chVar) {
        l.d(chVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitSuccess(String uid) {
        l.d(uid, "uid");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveAgreeAdminFirstInvite(ca caVar) {
        l.d(caVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveAutoJoin(ca caVar) {
        l.d(caVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveLinkMicGuide(bz bzVar) {
        l.d(bzVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
    public void onReceiveUpdateUser(ch chVar) {
        l.d(chVar, "message");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public a getDataHolder() {
        return this.dataHolder;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void setDataHolder(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "<set-?>");
        this.dataHolder = aVar2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseAdminLinkWidget(com.bytedance.android.live.linkpk.a r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.linkpk.a> r0 = com.bytedance.android.live.linkpk.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.live.linkpk.a r3 = (com.bytedance.android.live.linkpk.a) r3
            java.lang.String r0 = "dataHolder"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.dataHolder = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.mCompositeDisposable = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget.<init>(com.bytedance.android.live.linkpk.a):void");
    }

    public final AdminLinkManager getMAdminManager() {
        AdminLinkManager adminLinkManager = this.mAdminManager;
        if (adminLinkManager == null) {
            l.c("mAdminManager");
        }
        return adminLinkManager;
    }

    public final void setMAdminManager(AdminLinkManager adminLinkManager) {
        l.d(adminLinkManager, "<set-?>");
        this.mAdminManager = adminLinkManager;
    }

    public final int getMReadWaitingListNum() {
        return this.mReadWaitingListNum;
    }

    public final void setMReadWaitingListNum(int i) {
        this.mReadWaitingListNum = i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void onCreate() {
        super.onCreate();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        AdminLinkManager adminLinkManager = new AdminLinkManager(aVar, getDataHolder());
        this.mAdminManager = adminLinkManager;
        if (adminLinkManager == null) {
            l.c("mAdminManager");
        }
        adminLinkManager.a();
        AdminLinkManager adminLinkManager2 = this.mAdminManager;
        if (adminLinkManager2 == null) {
            l.c("mAdminManager");
        }
        adminLinkManager2.a((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this, IAdminLinkListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.widgt.BaseGuestLinkWidget
    public void onDestroy() {
        super.onDestroy();
        AdminLinkManager adminLinkManager = this.mAdminManager;
        if (adminLinkManager == null) {
            l.c("mAdminManager");
        }
        adminLinkManager.b((IAdminLinkListener) ZeusTransformUtils.preCheckCast(this, IAdminLinkListener.class, "com.byted.broadcast.lite"));
        AdminLinkManager adminLinkManager2 = this.mAdminManager;
        if (adminLinkManager2 == null) {
            l.c("mAdminManager");
        }
        adminLinkManager2.d();
    }

    private final boolean checkAdminPermission() {
        boolean h = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h();
        if (!h) {
            if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
            }
        }
        return h;
    }

    public final void permit(User targetUser) {
        l.d(targetUser, "targetUser");
        if (checkAdminPermission()) {
            AdminLinkManager adminLinkManager = this.mAdminManager;
            if (adminLinkManager == null) {
                l.c("mAdminManager");
            }
            String id = targetUser.getId();
            l.b(id, "targetUser.id");
            String secUid = targetUser.getSecUid();
            l.b(secUid, "targetUser.secUid");
            adminLinkManager.a(id, secUid);
        }
    }

    public void invite(long roomId, String uid, String secUid, int layout) {
        l.d(uid, "uid");
        l.d(secUid, "secUid");
        if (checkAdminPermission()) {
            AdminLinkManager adminLinkManager = this.mAdminManager;
            if (adminLinkManager == null) {
                l.c("mAdminManager");
            }
            adminLinkManager.a(roomId, uid, secUid, layout);
        }
    }

    public void kickOut(String userId, String secUid, String reqFrom) {
        l.d(userId, "userId");
        l.d(secUid, "secUid");
        l.d(reqFrom, "reqFrom");
        if (checkAdminPermission() && !this.mIsKickingOut) {
            this.mIsKickingOut = true;
            AdminLinkManager adminLinkManager = this.mAdminManager;
            if (adminLinkManager == null) {
                l.c("mAdminManager");
            }
            adminLinkManager.a(userId, secUid, reqFrom);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onPermitFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        o.a(this.context, throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_permit_error, "string", "ttlive_live_interact_list_permit_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutSuccess(String toUserId) {
        l.d(toUserId, "toUserId");
        this.mIsKickingOut = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onKickOutFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        this.mIsKickingOut = false;
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), throwable, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_kick_out_error, "string", "ttlive_live_interact_list_kick_out_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteSuccess(String str, com.bytedance.android.livesdk.chatroom.g_.a_.o oVar) {
        l.d(str, "uid");
        l.d(oVar, "result");
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_toast, "string", "ttlive_interact_video_talk_invite_toast"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onInviteFailed(String uid, Throwable throwable) {
        l.d(uid, "uid");
        if (ZeusTransformUtils.instanceOf(throwable, b.class)) {
            au.a(((b) ZeusTransformUtils.preCheckCast(throwable, b.class, "com.byted.broadcast.lite")).c());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IAdminLinkListener
    public void onReceiveReply(ca caVar) {
        l.d(caVar, "message");
        if (caVar.n == dq.Reject.ordinal()) {
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(caVar.o, CharSequence.class, "com.byted.broadcast.lite"))) {
                au.a(caVar.o);
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_battle_invite_reject, "string", "ttlive_live_interact_battle_invite_reject"));
            }
        }
    }
}
