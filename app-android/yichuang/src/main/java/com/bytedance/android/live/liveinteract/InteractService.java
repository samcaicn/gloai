package com.bytedance.android.live.liveinteract;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener;
import com.bytedance.android.live.liveinteract.api.HandleInteractCallback;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.b.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.data.a.a.a;
import com.bytedance.android.live.liveinteract.api.e;
import com.bytedance.android.live.liveinteract.api.f;
import com.bytedance.android.live.liveinteract.api.g;
import com.bytedance.android.live.liveinteract.api.h;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.feed.CameraTalkRoomNewFeedView;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy;
import com.bytedance.android.live.liveinteract.multianchor.MultiAnchorLinkWidget;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.multianchor.transfer.MultiPlayerProxy;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.liveinteract.plantform.a.m;
import com.bytedance.android.live.liveinteract.plantform.a.n;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.widget.VideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class InteractService implements IInteractService {
    private static final int MULTI_ANCHOR_LINK_STATE = 2;
    private static final int PK_STATE = 1;
    private e audienceImp;
    private com.bytedance.android.live.liveinteract.api.c audioTalkImp;
    private PublishSubject<String> mInvitedSubject = PublishSubject.create();
    private WeakReference<LinkCrossRoomWidget> mLinkCrossRoomWidgetWeakRef;
    private WeakReference<LinkInRoomAudioWidget> mLinkInRoomAudioWidgetWeakRef;
    private WeakReference<InRoomControlWidget> mLinkInRoomWidgetRef;
    private h videoTalkImp;

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.ss.avframework.livestreamv2.c.b getLinkClient() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void jumpToCityMatchPage(Context context, Bundle bundle) {
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void logChatMatchClick() {
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void logChatMatchShow(String str) {
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void triggleFastMatch(int i) {
    }

    public InteractService() {
        com.bytedance.android.live.m.e.a(IInteractService.class, this);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public BaseLinkControlWidget createLinkControlWidget(BaseLinkControlWidget.a aVar, ViewGroup viewGroup, Boolean bool) {
        return new LinkControlWidget((BaseLinkControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, BaseLinkControlWidget.a.class, "com.byted.broadcast.lite"), viewGroup, bool);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public f linkCrossRoomWidget() {
        return new f() { // from class: com.bytedance.android.live.liveinteract.InteractService.1
            @Override // com.bytedance.android.live.liveinteract.api.f
            public int a() {
                return LinkCrossRoomWidget.h();
            }

            @Override // com.bytedance.android.live.liveinteract.api.f
            public int b() {
                return LinkCrossRoomWidget.i();
            }

            @Override // com.bytedance.android.live.liveinteract.api.f
            public int c() {
                return LinkCrossRoomWidget.g();
            }

            @Override // com.bytedance.android.live.liveinteract.api.f
            public float d() {
                return LinkCrossRoomWidget.j();
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public g multiAnchorLinkRoomWidget() {
        return new g() { // from class: com.bytedance.android.live.liveinteract.InteractService.2
            @Override // com.bytedance.android.live.liveinteract.api.g
            public int a() {
                return (int) (Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 0.49583333333333335d);
            }

            @Override // com.bytedance.android.live.liveinteract.api.g
            public int b() {
                return (int) (((Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 16) / 9) * 0.40286458333333336d);
            }

            @Override // com.bytedance.android.live.liveinteract.api.g
            public int c() {
                return (int) (((Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 16) / 9) * com.bytedance.android.live.liveinteract.multianchor.d.f5584a);
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public BaseLinkWidget createLinkCrossRoomWidget(com.bytedance.android.livesdk.chatroom.g.e eVar) {
        LinkCrossRoomWidget linkCrossRoomWidget = new LinkCrossRoomWidget((com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite"));
        this.mLinkCrossRoomWidgetWeakRef = new WeakReference<>(linkCrossRoomWidget);
        return linkCrossRoomWidget;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public BaseLinkWidget createMultiAnchorWidget(com.bytedance.android.livesdk.chatroom.g.e eVar) {
        return new MultiAnchorLinkWidget((com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite"), com.bytedance.android.live.linkpk.c.h());
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public LiveWidget createInteractAudienceAnchorWidget(com.bytedance.android.livesdk.chatroom.g.e eVar) {
        return new InteractAudienceAnchorWidget((com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite"), com.bytedance.android.live.linkpk.d.h());
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public LiveWidget createLinkInRoomWidget() {
        InRoomControlWidget inRoomControlWidget = new InRoomControlWidget();
        this.mLinkInRoomWidgetRef = new WeakReference<>(inRoomControlWidget);
        return inRoomControlWidget;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public BaseLinkWidget createLinkInRoomAudioWidget(com.bytedance.android.live.pushstream.b bVar, com.bytedance.android.livesdk.chatroom.g.f fVar) {
        LinkInRoomAudioWidget linkInRoomAudioWidget = new LinkInRoomAudioWidget((com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite"));
        this.mLinkInRoomAudioWidgetWeakRef = new WeakReference<>(linkInRoomAudioWidget);
        return linkInRoomAudioWidget;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public LiveWidget createInteractAudienceGuestWidget() {
        return new InteractAudienceGuestWidget();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public BaseLinkWidget createLinkVideoTalkRoomAnchorWidget(com.bytedance.android.livesdk.chatroom.g.e eVar, com.bytedance.android.live.pushstream.b bVar) {
        return new VideoTalkRoomAnchorWidget((com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite"), com.bytedance.android.live.linkpk.d.h());
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public LiveWidget createLinkVideoTalkRoomGuestWidget() {
        return new VideoTalkRoomGuestWidget();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public e getInteractAudienceService() {
        if (this.audienceImp == null) {
            this.audienceImp = new c();
        }
        return this.audienceImp;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public h getVideoTalkService() {
        if (this.videoTalkImp == null) {
            this.videoTalkImp = new d();
        }
        return this.videoTalkImp;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.liveinteract.api.c getAudioTalkService() {
        if (this.audioTalkImp == null) {
            this.audioTalkImp = new a();
        }
        return this.audioTalkImp;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.liveinteract.api.data.a.a.a createLiveSeiHelper(a.InterfaceC0110a interfaceC0110a, a.b bVar, a.c cVar, a.d dVar) {
        return new com.bytedance.android.live.liveinteract.api.c.f((a.InterfaceC0110a) ZeusTransformUtils.wrapperContextForParams(interfaceC0110a, a.InterfaceC0110a.class, "com.byted.broadcast.lite"), (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite"), (a.c) ZeusTransformUtils.wrapperContextForParams(cVar, a.c.class, "com.byted.broadcast.lite"), (a.d) ZeusTransformUtils.wrapperContextForParams(dVar, a.d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.liveinteract.plantform.a.h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserInfoCenter() {
        int linkMode = getLinkMode();
        if (l.b(linkMode, 32)) {
            if (m.a.a() != null) {
                return m.a.a().getLinkUserInfoCenter();
            }
            if (com.bytedance.android.live.liveinteract.plantform.a.l.a.a() != null) {
                return com.bytedance.android.live.liveinteract.plantform.a.l.a.a().getLinkUserInfoCenter();
            }
            return null;
        }
        l.b(linkMode, 8);
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void showOperationalPlayInviteDialog(int i, int i2) {
        com.bytedance.android.live.linkpk.c.h().a("data_show_operational_play_invite_dialog", Integer.valueOf(i2));
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void reloadChijiBanner() {
        WeakReference<InRoomControlWidget> weakReference = this.mLinkInRoomWidgetRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((InRoomControlWidget) ZeusTransformUtils.preCheckCast(this.mLinkInRoomWidgetRef.get(), InRoomControlWidget.class, "com.byted.broadcast.lite")).f();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void unloadChijiBanner() {
        WeakReference<InRoomControlWidget> weakReference = this.mLinkInRoomWidgetRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((InRoomControlWidget) ZeusTransformUtils.preCheckCast(this.mLinkInRoomWidgetRef.get(), InRoomControlWidget.class, "com.byted.broadcast.lite")).d();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isMatching() {
        return com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().c() || com.bytedance.android.live.linkpk.c.h().f4368c != 0;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public PublishSubject<String> getPkInvitedObservable() {
        return this.mInvitedSubject;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [android.content.Context, android.app.Activity, androidx.fragment.app.FragmentActivity] */
    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void showPkFeedbackDialog(FragmentActivity fragmentActivity) {
        var r7 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (r7 == 0) {
            return;
        }
        if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a((Context) r7, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_feedback_login_tip, "string", "ttlive_live_interact_feedback_login_tip"))).setSource("feedback").setFromType(0).build()).compose(j.a((Activity) r7)).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        String str = com.bytedance.android.live.linkpk.c.h().j == 0 ? PkFeedbackDialog.f4618c : PkFeedbackDialog.f4617b;
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            PkFeedbackDialog.a(false, currentRoom, str, null, null).show(r7.getSupportFragmentManager(), PkFeedbackDialog.f4616a);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void handleInteractState(com.bytedance.ies.sdk.widgets.a aVar, String str, HandleInteractCallback handleInteractCallback) {
        HandleInteractCallback handleInteractCallback2 = (HandleInteractCallback) ZeusTransformUtils.wrapperContextForParams(handleInteractCallback, HandleInteractCallback.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (TextUtils.equals(str, IInteractService.CMD_KTV)) {
            if (l.b(intValue, 8)) {
                handleInteractCallback2.a();
                return;
            } else {
                handleInteractCallback2.a();
                return;
            }
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_LINKMIC_AUDIENCE_EXCLUSIVELOGIC_OPT_ENABLED.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (isMatching() || com.bytedance.android.live.linkpk.c.h().f4368c != 0) {
                handleInteractCallback2.a(com.bytedance.android.live.linkpk.c.h().j <= 0 ? 2 : 1);
                return;
            }
            if (intValue == 0) {
                handleInteractCallback2.a();
                return;
            }
            if (intValue == 2) {
                if (getInteractAudienceService().a()) {
                    handleInteractCallback2.a(2);
                    return;
                }
                if (com.bytedance.android.live.liveinteract.plantform.a.d.a.a() != null) {
                    if (com.bytedance.android.live.liveinteract.plantform.a.d.a.a().b()) {
                        com.bytedance.android.live.liveinteract.plantform.a.d.a.a().a(handleInteractCallback2);
                        com.bytedance.android.live.liveinteract.plantform.a.d.a.a().d("intimate_exclude");
                        return;
                    } else {
                        handleInteractCallback2.a();
                        return;
                    }
                }
                return;
            }
            handleInteractCallback2.a(com.bytedance.android.live.linkpk.c.h().j <= 0 ? 2 : 1);
            return;
        }
        if (intValue == 0 && !isMatching() && com.bytedance.android.live.linkpk.c.h().f4368c == 0) {
            handleInteractCallback2.a();
        } else {
            handleInteractCallback2.a(com.bytedance.android.live.linkpk.c.h().j <= 0 ? 2 : 1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isAudienceLinkEngineOn() {
        if (com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            return com.bytedance.android.live.liveinteract.plantform.a.e.b.a().f();
        }
        if (n.b.a() != null) {
            return n.b.a().isEngineOn();
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isUserInMultiAnchorLink(String str) {
        AnchorLinkUserCenter f;
        i a2 = i.f.a();
        if (a2 == null || (f = a2.f()) == null || Lists.isEmpty(f.f())) {
            return false;
        }
        Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = f.f().iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
            if (eVar != null && eVar.a() != null && TextUtils.equals(eVar.a().getId(), str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void addMultiAnchorLinkedListListener(b.b bVar) {
        b.b bVar2 = (b.b) ZeusTransformUtils.wrapperContextForParams(bVar, b.b.class, "com.byted.broadcast.lite");
        i a2 = i.f.a();
        if (a2 == null || a2.f() == null) {
            return;
        }
        a2.f().a(bVar2);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public List<com.bytedance.android.live.liveinteract.multianchor.g.e> getMultiAnchorLink() {
        i a2 = i.f.a();
        if (a2 == null) {
            return new ArrayList();
        }
        AnchorLinkUserCenter f = a2.f();
        if (f == null) {
            return new ArrayList();
        }
        return f.f();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public Boolean isOnlineGuestLinkEmpty(boolean z) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> a2;
        int linkMode = getLinkMode();
        if (l.b(linkMode, 32)) {
            a2 = d.a(z);
        } else if (l.b(linkMode, 8)) {
            a2 = a.c();
        } else {
            a2 = l.b(linkMode, 2) ? c.a(z) : null;
        }
        return Boolean.valueOf(Lists.isEmpty(a2));
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getOnlineGuestLinkCount(boolean z) {
        if (c.a(z) == null) {
            return 0;
        }
        return c.a(z).size();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public String changeMode2String(int i) {
        com.bytedance.android.livesdk.chatroom.RoomContext iVar = (com.bytedance.android.livesdk.chatroom.RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(com.bytedance.android.livesdk.chatroom.RoomContext.class), com.bytedance.android.livesdk.chatroom.RoomContext.class, "com.byted.broadcast.lite");
        return l.b(i, 64) ? "video_anchor_connect" : l.b(i, 32) ? getCurrentScene() == 12 ? "video_friend_room" : "video_audience_multi" : l.b(i, 8) ? "voice_audience_multi" : l.b(i, 4) ? "video_anchor_pk" : l.b(i, 2) ? "video_audience_double" : (iVar == null || !((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom((Room) ZeusTransformUtils.preCheckCast(iVar.a().a(), Room.class, "com.byted.broadcast.lite"))) ? "" : "video_anchor_order";
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getPkState() {
        int k = g.-CC.s() != null ? g.-CC.s().k() : 0;
        if (l.b(k, 4)) {
            return 1;
        }
        return l.b(k, 64) ? 2 : 0;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isTwoAnchorGameUnavailable() {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && currentRoom.getStreamType() != LiveMode.VIDEO) {
            return true;
        }
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        if (!h.i || h.am == null || h.am.getStreamType() == LiveMode.VIDEO) {
            return (h.i || h.aq == null || h.aq.getStreamType() == LiveMode.VIDEO) ? false : true;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>> syncLinkerRankList(long j, String str, String str2, long j2) {
        return ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLinkerRankList(j, str, str2, j2);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void kickOutLinkUserInChatRoom(String str, String str2, String str3) {
        if (com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class) == null || com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class) == null || ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom() == null) {
            return;
        }
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        boolean equals = b2.equals(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom().getOwnerUserId());
        b2.equals(str);
        int linkMode = getLinkMode();
        if (l.b(linkMode, 32)) {
            if (equals) {
                if (m.a.a() != null) {
                    m.a.a().kickout(str, str2);
                    return;
                }
                return;
            } else {
                if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() || com.bytedance.android.live.liveinteract.plantform.a.l.a.a() == null) {
                    return;
                }
                com.bytedance.android.live.liveinteract.plantform.a.l.a.a().kickOut(str, str2);
                return;
            }
        }
        if (l.b(linkMode, 8) || l.b(linkMode, 2)) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.a(str, str2, str3);
            if (equals) {
                if (com.bytedance.android.live.liveinteract.plantform.a.d.a.a() != null) {
                    com.bytedance.android.live.liveinteract.plantform.a.d.a.a().a(str, str2, "anchor_stop_normal");
                }
            } else {
                if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() || com.bytedance.android.live.liveinteract.plantform.a.c.a.a() == null) {
                    return;
                }
                com.bytedance.android.live.liveinteract.plantform.a.c.a.a().kickOut(str, str2, "admin_stop_normal");
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isMicRoomHost(String str) {
        if (g.-CC.s() != null) {
            return g.-CC.s().c(str);
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public SurfaceView getAnchorLinkmicSurfaceView() {
        if (com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            return com.bytedance.android.live.liveinteract.plantform.a.e.b.a().b();
        }
        if (n.b.a() != null) {
            return n.b.a().getAnchorSurfaceView();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void resetAnchorLinkmicSurfaceView(SurfaceView surfaceView) {
        if (com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            com.bytedance.android.live.liveinteract.plantform.a.e.b.a().a(surfaceView);
        } else if (n.b.a() != null) {
            n.b.a().resetAnchorSurfaceView(surfaceView);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void finishPk() {
        WeakReference<LinkCrossRoomWidget> weakReference = this.mLinkCrossRoomWidgetWeakRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((LinkCrossRoomWidget) ZeusTransformUtils.preCheckCast(this.mLinkCrossRoomWidgetWeakRef.get(), LinkCrossRoomWidget.class, "com.byted.broadcast.lite")).f();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.base.model.user.h getPkRival() {
        return (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_guest_user", null), com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isClientStreamMix() {
        return com.bytedance.android.live.linkpk.c.h().aF;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getMultiAnchorLinkNum() {
        i a2 = i.f.a();
        if (a2 == null) {
            return 0;
        }
        AnchorLinkUserCenter f = a2.f();
        if (Lists.isEmpty(f.f())) {
            return 0;
        }
        return f.f().size();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getLinkMode() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            return s.k();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getVideoTalkRoomAnchorContainerOffset() {
        if (!l.b(getLinkMode(), 32) || getCurrentScene() == 12) {
            return 0;
        }
        return ((int) ((an.e(an.a()) - 200.0f) / 6.0f)) / 2;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isEnableTalkRoomEmoji() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_INTERACT_EMOJI_DISABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        int linkMode = getLinkMode();
        if (l.b(linkMode, 32)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ew.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (l.b(linkMode, 8)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ex.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.livesdk.widget.CommonBottomDialog getDynamicEmojiDialog(Context context, com.bytedance.ies.sdk.widgets.a aVar, String str) {
        return DynamicEmojiDialog.Companion.newInstance((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar, false, str);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean enableCaptureAudioOnBackground(boolean z) {
        boolean booleanValue;
        boolean z2;
        if (!NotificationManagerCompat.from((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).areNotificationsEnabled() || !((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        String ownerUserId = currentRoom == null ? "" : currentRoom.getOwnerUserId();
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        if (ownerUserId.equals(b2)) {
            booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_ANCHOR.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } else {
            booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_INTERACT_AUDIO_CAPTURE_BACKGROUND_GUEST.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        int selfSilenceType = (linkMode != 32 || ownerUserId.equals(b2) || n.b.a() == null) ? -1 : n.b.a().getSelfSilenceType();
        if (selfSilenceType != -1) {
            if (selfSilenceType == 0) {
                z2 = true;
            } else if (selfSilenceType != 1 && selfSilenceType != 2 && selfSilenceType == 3) {
                z2 = !z;
            }
            if (linkMode == 8 || !TextUtils.equals(ownerUserId, b2)) {
                return z2 && booleanValue;
            }
            return z2 && booleanValue && !((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).broadcastFloatWindowManager().a(currentRoom);
        }
        z2 = false;
        if (linkMode == 8) {
        }
        if (z2) {
            return false;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void handleInteractClick() {
        if (g.-CC.s() != null) {
            g.-CC.s().o();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.livesdk.LiveDialogFragment getFeedbackDialog(int i, boolean z, String str, String str2, FeedbackDialogListener feedbackDialogListener) {
        return TalkRoomFeedbackDialog.a(i, z, str, str2, (FeedbackDialogListener) ZeusTransformUtils.wrapperContextForParams(feedbackDialogListener, FeedbackDialogListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public Single<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.d>> getUserWaitingRankPosition(long j, long j2, int i) {
        return ((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).getUserWaitingRankPosition(j, j2, i, 0);
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getCurrentScene() {
        if (com.bytedance.android.live.liveinteract.plantform.a.d.a.a() != null || com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            return 4;
        }
        if (m.a.a() == null && n.b.a() == null) {
            return 0;
        }
        com.bytedance.android.livesdk.chatroom.RoomContext iVar = (com.bytedance.android.livesdk.chatroom.RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(com.bytedance.android.livesdk.chatroom.RoomContext.class), com.bytedance.android.livesdk.chatroom.RoomContext.class, "com.byted.broadcast.lite");
        return (iVar == null || iVar.r().c() == null || ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(iVar.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a().a() != 12) ? 8 : 12;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public int getOnlineGuestCount() {
        if (l.b(getLinkMode(), 32)) {
            m a2 = m.a.a();
            if (a2 == null || a2.getLinkUserInfoCenter() == null) {
                return 0;
            }
            return a2.getLinkUserInfoCenter().i();
        }
        l.b(getLinkMode(), 8);
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public String getLinkConnectionType() {
        int linkMode = getLinkMode();
        if (l.b(linkMode, 64)) {
            return com.bytedance.android.live.linkpk.c.h().O == 1 ? "random_connection" : "anchor";
        }
        if (l.b(linkMode, 4)) {
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                return "manual_pk";
            }
            if (com.bytedance.android.live.linkpk.c.h().N == 1) {
                return "random_pk";
            }
            if (com.bytedance.android.live.linkpk.c.h().N == 3) {
                return "match_bell";
            }
        } else if (l.b(linkMode, 2) || l.b(linkMode, 8) || l.b(linkMode, 32)) {
            return "audience";
        }
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.liveinteract.plantform.model.j tryGetCurrUserType() {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            boolean equals = currentRoom.getOwnerUserId().equals(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
            boolean z = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 2;
            if (equals) {
                return com.bytedance.android.live.liveinteract.plantform.model.j.b;
            }
            if (z) {
                return com.bytedance.android.live.liveinteract.plantform.model.j.c;
            }
            return com.bytedance.android.live.liveinteract.plantform.model.j.d;
        }
        return com.bytedance.android.live.liveinteract.plantform.model.j.a;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public com.bytedance.android.live.liveinteract.plantform.model.j tryGetTargetUserType(String str) {
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null && currentRoom.getOwnerUserId().equals(str)) {
            return com.bytedance.android.live.liveinteract.plantform.model.j.b;
        }
        if (l.b(getLinkMode(), 32)) {
            if (m.a.a() != null) {
                m a2 = m.a.a();
                return (a2.getLinkUserInfoCenter() == null || a2.getLinkUserInfoCenter().b(str, "") == null) ? com.bytedance.android.live.liveinteract.plantform.model.j.d : com.bytedance.android.live.liveinteract.plantform.model.j.c;
            }
            if (n.b.a() != null) {
                n a3 = n.b.a();
                return (a3.getLinkUserInfoCenter() == null || a3.getLinkUserInfoCenter().b(str, "") == null) ? com.bytedance.android.live.liveinteract.plantform.model.j.d : com.bytedance.android.live.liveinteract.plantform.model.j.c;
            }
        } else {
            l.b(getLinkMode(), 8);
        }
        return com.bytedance.android.live.liveinteract.plantform.model.j.a;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void showLinkDistributeSetting(Context context, int i, String str, ILinkDistributionSettingCallback iLinkDistributionSettingCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILinkDistributionSettingCallback iLinkDistributionSettingCallback2 = (ILinkDistributionSettingCallback) ZeusTransformUtils.wrapperContextForParams(iLinkDistributionSettingCallback, ILinkDistributionSettingCallback.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog eVar = new com.bytedance.android.live.liveinteract.widget.widget.LinkDistributeSettingDialog(context2, i, str, iLinkDistributionSettingCallback2);
        eVar.a();
        eVar.show();
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void addAnchorPreView(View view) {
        if (m.a.a() != null) {
            m.a.a().addAnchorPreView(view);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public IInteractFeedView getInteractFeedView(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i == 9) {
            return new EqualTalkRoomFeedView(context2, i2);
        }
        if (i == 10) {
            return new CameraTalkRoomNewFeedView(context2, i2);
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean isVideoFriendPlayMode() {
        List b2;
        com.bytedance.android.livesdk.chatroom.RoomContext iVar = (com.bytedance.android.livesdk.chatroom.RoomContext) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(com.bytedance.android.livesdk.chatroom.RoomContext.class), com.bytedance.android.livesdk.chatroom.RoomContext.class, "com.byted.broadcast.lite");
        if (iVar == null || iVar.r().c() == null || (b2 = ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(iVar.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a().b()) == null) {
            return false;
        }
        Iterator it = b2.iterator();
        while (it.hasNext()) {
            if (((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public void logAnchorFastMatchShow() {
        ChatMatchWidget.b.a("live_end");
        new com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger((Room) null).a(LinkMatchType.MATCH.getH());
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public String getLinkAnchorCount() {
        int linkMode = getLinkMode();
        if (l.b(linkMode, 64)) {
            if (getMultiAnchorLinkNum() == 2) {
                return "2";
            }
            if (getMultiAnchorLinkNum() == 3) {
                return UserInfo.PWD_NOT_CHECK_PWD;
            }
            if (getMultiAnchorLinkNum() == 4) {
                return "4";
            }
        } else if (l.b(linkMode, 4)) {
            return "2";
        }
        return "1";
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean inOperationalPlayInviting() {
        return com.bytedance.android.live.linkpk.c.h().x;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public boolean inOperationalPlayBeInvited() {
        return com.bytedance.android.live.linkpk.c.h().y;
    }

    @Override // com.bytedance.android.live.liveinteract.api.IInteractService
    public IMultiPlayerProxy createMultiPlayerProxy(com.bytedance.ies.sdk.widgets.a aVar, boolean z, boolean z2) {
        return new MultiPlayerProxy(aVar, z, Boolean.valueOf(z2));
    }
}
