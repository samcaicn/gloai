package com.bytedance.android.livesdk.chatroom.g_;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.live.textmessage.api.TextWidgetType;
import com.bytedance.android.live.textmessage.util.g;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.ap.core.ITextRenderEngine;
import com.bytedance.android.livesdk.ap.core.RenderCallback;
import com.bytedance.android.livesdk.ap.core.SyncDecodeContext;
import com.bytedance.android.livesdk.audiencerecord.BacktrackProvider;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.event.az;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.am;
import com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendDialogWidget;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPublishProgressWidget;
import com.bytedance.android.livesdk.chatroom.record.h;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.utils.k;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomGuideWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightRetainConsultWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.ToolbarButtonSortWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.widget.AnchorGameStateWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltManager;
import com.bytedance.android.livesdk.coin.RapidLiveTaskWidget;
import com.bytedance.android.livesdk.coin.RequestLoginWidget;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.config.BroadcastPauseConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGiftQueueConfig;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.gift.effect.entry.view.EnterAnimationView;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.aq;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.record.LiveScreenRecordEvent;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.MessageTextUtils;
import com.bytedance.android.livesdk.widget.MagicGestureActivityAudienceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.LogEvent;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ILayoutConstraint;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: AbsAudienceInteractionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends com.bytedance.android.livesdk.chatroom.ui.a {
    protected BaseLinkControlWidget a;
    private com.bytedance.android.livesdk.popup.c aj;
    private int ak;
    private int al;
    private int am;
    protected e b;
    protected MagicGestureActivityAudienceWidget c;
    protected BottomRightRetainConsultWidget d;

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(af afVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(boolean z) {
    }

    public void k() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void p() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean s() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Z();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void i() {
        super.i();
        a(LiveScreenRecordEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$rBztQve8XrzvUdPGa7-iQvFl7Fk
            public final void accept(Object obj) {
                a.this.a((LiveScreenRecordEvent) obj);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void j() {
        super.j();
        this.A.a(this.e.getId(), false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(String str) {
        super.b(str);
        this.y.a("data_is_anchor", false);
        this.z.h().b(false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view, Bundle bundle) {
        this.E = (LiveToolbarWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container"), LiveToolbarWidget.class, false), LiveToolbarWidget.class, "com.byted.broadcast.lite");
        this.C.a(ZeusTransformUtils.mapRes(R.id.publish_video_container, "id", "publish_video_container"), LiveRecordPublishProgressWidget.class);
        if (!B() && C().c()) {
            this.D = this.C.a(((LandscapeSpiltManager) ZeusTransformUtils.preCheckCast(C().b(), LandscapeSpiltManager.class, "com.byted.broadcast.lite")).b(), ((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getTextWidget(TextWidgetType.WIDGET_TYPE_NORMAL, this.y), false);
        } else if (B()) {
            this.D = this.C.a(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container"), ((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getTextWidget(TextWidgetType.WIDGET_TYPE_NORMAL, this.y), false);
            k();
        }
        if (this.e != null) {
            this.C.a(RecommendDialogWidget.class);
        }
        this.C.a(AnchorGameStateWidget.class);
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.TOOLBAR_ITEM_SORT_SEQ_LIST.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
            this.C.a(new ToolbarButtonSortWidget());
        }
        if (this.e != null && view != null && this.e.isStar()) {
            E();
        }
        if (h.b(false, R()) || BacktrackProvider.a.a() != null) {
            al.b().a(ToolbarButton.AUDIENCE_RECORD, BacktrackProvider.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), h()));
            if (!this.e.isMediaRoom() && !h()) {
                al.c().a(ToolbarButton.AUDIENCE_RECORD, BacktrackProvider.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), h()));
            }
            HashMap hashMap = new HashMap();
            if (R() != null) {
                hashMap.put("live_type", ar.a.a(R().getStreamType()));
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_audience_live_record_get", hashMap, new Object[]{Room.class, s.class});
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.task_reward_toast, "id", "task_reward_toast"), new RapidLiveTaskWidget());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view, IMicRoomService iMicRoomService, boolean z) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        super.a(view, iMicRoomService2, z);
        if (iMicRoomService2 == null || !iMicRoomService2.isMicRoom(this.e)) {
            return;
        }
        this.C.a(iMicRoomService2.getMicRoomAudienceControlWidget());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(IMicRoomService iMicRoomService, View view) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        super.a(iMicRoomService2, view);
        if (iMicRoomService2 != null && iMicRoomService2.isMicRoom(this.e)) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), iMicRoomService2.getMicRoomOfficialInfoWidget());
            this.C.a(ZeusTransformUtils.mapRes(R.id.mic_room_container, "id", "mic_room_container"), iMicRoomService2.getMicRoomAnchorWidget());
        } else if (iMicRoomService2 != null) {
            this.C.a(iMicRoomService2.getMicRoomEnterOfficialWidget());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(IMicRoomService iMicRoomService, View view) {
        IMicRoomService iMicRoomService2 = (IMicRoomService) ZeusTransformUtils.wrapperContextForParams(iMicRoomService, IMicRoomService.class, "com.byted.broadcast.lite");
        super.b(iMicRoomService2, view);
        if (iMicRoomService2 != null && iMicRoomService2.isMicRoom(this.e)) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), iMicRoomService2.getMicRoomOfficialInfoWidget());
            this.C.a(ZeusTransformUtils.mapRes(R.id.mic_room_container, "id", "mic_room_container"), iMicRoomService2.getMicRoomAnchorWidget());
        } else if (iMicRoomService2 != null) {
            this.C.a(iMicRoomService2.getMicRoomEnterOfficialWidget());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void l() {
        super.l();
        if (this.e != null && this.e.getStatus() == 3) {
            aa a = com.bytedance.android.livesdk.chatroom.bl.b.a(this.e.getId(), false);
            if (ba.a() != null) {
                ba.a().a(a, true);
            }
        }
        if (getArguments() == null) {
            return;
        }
        IEnterConfigManager.a a2 = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        if (a2 != null && a2.getJ()) {
            return;
        }
        if (a2 != null && a2.getB()) {
            this.C.a(new RequestLoginWidget(a2));
            a2.k();
        } else if (B()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.bottom_guide_container, "id", "bottom_guide_container"), BottomGuideWidget.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean m() {
        return com.bytedance.android.livesdk.utils.b.b.a(false, this.e.isMediaRoom());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void n() {
        if (this.f && TTLiveSDKContext.getHostService().g().d()) {
            if (!this.e.getOwner().isFollowing()) {
                f(true);
                this.i = true;
            }
            a(120000L);
        }
    }

    private void E() {
        com.bytedance.android.livesdk.ae.c cVar = (com.bytedance.android.livesdk.ae.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().h().a(com.bytedance.android.livesdk.ae.c.class), com.bytedance.android.livesdk.ae.c.class, "com.byted.broadcast.lite");
        if (cVar == null || this.C == null) {
            return;
        }
        this.C.a(cVar.a());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view) {
        super.a(view);
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_broadcast_pause_state_new", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if ((this.e == null || this.e.getMosaicStatus() != 1) && !booleanValue) {
            return;
        }
        a(true, "under mosaic status.");
        if (this.e.isLiveTypeAudio()) {
            UIUtils.setViewVisibility(this.o, 0);
        } else {
            UIUtils.setViewVisibility(this.p, 0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onResume() {
        Activity activity;
        super.onResume();
        LiveZygoteEventHub liveZygoteEventHub = (LiveZygoteEventHub) ZeusTransformUtils.preCheckCast(this.y.b("zygote_event_hub", (Object) null), LiveZygoteEventHub.class, "com.byted.broadcast.lite");
        if (liveZygoteEventHub != null) {
            liveZygoteEventHub.w().postValue(true);
        }
        if (!VideoFloatWindowHelper.a.a() || (activity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || activity.isFinishing()) {
            return;
        }
        VideoFloatWindowHelper.a.a(activity);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void o() {
        com.bytedance.android.livesdk.ak.a.a().a(new y(20));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(String str, am.a aVar) {
        com.bytedance.android.live.core.b_.a.b("AbsInteractionFragment", "handleStreamControlMessage type: " + aVar.a + ", mIsAnchor: false");
        if (e(aVar.a)) {
            return;
        }
        com.bytedance.android.live.core.b_.a.e("AbsInteractionFragment", "handleStreamControlMessage type is error: " + aVar.a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return e(str);
    }

    private boolean e(String str) {
        return "pull".equals(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(aa aaVar) {
        this.K = false;
        if (this.ai != null) {
            this.ai.a(2);
        }
        this.y.a("data_broadcast_pause_state_new", false);
        d(aaVar);
    }

    private void d(aa aaVar) {
        if (this.e.getMosaicStatus() == 0) {
            a(false, "receive resume control msg.");
            UIUtils.setViewVisibility(this.o, 8);
            UIUtils.setViewVisibility(this.p, 8);
            if (this.y != null) {
                BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
                broadcastPauseEvent.a(3);
                this.y.a("data_broadcast_pause_state", broadcastPauseEvent);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new y(31));
            a(aaVar, new com.bytedance.android.live.core.utils.a.b() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$a$D6uLR0pU6JNMUXxmPWyJHyV9FnU
                public final Object apply(Object obj) {
                    Void f;
                    f = a.this.f((String) obj);
                    return f;
                }
            });
            return;
        }
        a(true, "receive resume control msg but on mosaic status.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), str);
        return null;
    }

    private void a(aa aaVar, com.bytedance.android.live.core.utils.a.b<String, Void> bVar) {
        com.bytedance.android.live.core.utils.a.b bVar2 = (com.bytedance.android.live.core.utils.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.utils.a.b.class, "com.byted.broadcast.lite");
        if (aaVar != null && aaVar.baseMessage != null && aaVar.baseMessage.displayText != null) {
            ITextRenderEngine.a.a().a(aaVar.baseMessage.displayText, null, new SyncDecodeContext(), new RenderCallback(this, bVar2) { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.1
                final /* synthetic */ com.bytedance.android.live.core.utils.a.b a;
                final /* synthetic */ a b;

                @Override // com.bytedance.android.livesdk.ap.core.RenderCallback
                public void a(ImageModel imageModel) {
                }

                {
                    com.bytedance.android.live.core.utils.a.b bVar3 = (com.bytedance.android.live.core.utils.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.live.core.utils.a.b.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = bVar3;
                }

                @Override // com.bytedance.android.livesdk.ap.core.RenderCallback
                public void a(Spannable spannable, RenderCallback.a aVar) {
                    this.a.apply(((Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite")).toString());
                }
            });
        } else {
            bVar2.apply(aaVar.b());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(final aa aaVar) {
        if (!this.R) {
            this.K = true;
            if (this.ai != null) {
                this.ai.a(3);
            }
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            com.bytedance.android.livesdk.ak.a.a().a(new y(30));
            this.y.a("data_broadcast_pause_state_new", true);
            View view = getView();
            if (view != null && !l.b(intValue, 4) && !l.b(intValue, 64)) {
                view.findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_page_container, "id", "broadcast_pause_page_container")).post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!((BroadcastPauseConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue(), BroadcastPauseConfig.class, "com.byted.broadcast.lite")).getEnable() || a.this.e.isLiveTypeAudio()) {
                            if (a.this.o.getVisibility() != 0) {
                                if (aaVar.d() == null || !"anchor_pause".equals(aaVar.d().a())) {
                                    a.this.h(false);
                                    return;
                                } else {
                                    a.this.h(true);
                                    return;
                                }
                            }
                            return;
                        }
                        if (a.this.p.getVisibility() != 0) {
                            a.this.X();
                        }
                    }
                });
            }
        }
        if (this.o == null || this.o.getVisibility() != 8 || this.p == null || this.p.getVisibility() != 8 || aaVar.d() == null || !"anchor_pause".equals(aaVar.d().a()) || this.y == null) {
            return;
        }
        BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
        broadcastPauseEvent.a(1);
        this.y.a("data_broadcast_pause_state", broadcastPauseEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(boolean z) {
        if (this.o == null) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.o.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (this.t != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.t.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.bottomMargin = ((layoutParams2.height + layoutParams2.bottomMargin) - an.a(74)) / 2;
        }
        layoutParams.rightMargin = an.a(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkRoomAnchorContainerOffset());
        this.o.setLayoutParams(layoutParams);
        if (!l.b(intValue, 8)) {
            UIUtils.setViewVisibility(this.o, 0);
            if (z) {
                a(true, "receive pause control msg by anchor suspend.");
            } else {
                a(true, "receive pause control msg by anchor background.");
            }
        }
        i(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (this.p == null) {
            return;
        }
        if (!l.b(((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 8)) {
            UIUtils.setViewVisibility(this.p, 0);
            a(true, "receive pause control msg by anchor suspend.");
        }
        i(true);
    }

    private void i(boolean z) {
        HashMap hashMap = new HashMap();
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (l.b(linkMode, 32) || l.b(linkMode, 8)) {
            hashMap.put("interact_function", "chat_room");
        } else if (l.b(linkMode, 2)) {
            hashMap.put("interact_function", "audience_connect");
        } else if (l.b(linkMode, 4) || l.b(linkMode, 64)) {
            hashMap.put("interact_function", "anchor_connect");
        }
        if (z) {
            hashMap.put("anchor_status", "suspend");
        } else {
            hashMap.put("anchor_status", "background");
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_suspend_reminder_show", hashMap, new Object[]{s.class, Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(dp dpVar) {
        if (getView() != null) {
            getView().findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_pause_page_container, "id", "broadcast_pause_page_container")).post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.3
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.e.isLiveTypeAudio()) {
                        if (a.this.o.getVisibility() != 0) {
                            UIUtils.setViewVisibility(a.this.o, 0);
                        }
                    } else if (a.this.p != null) {
                        a.this.p.setVisibility(0);
                    }
                }
            });
        }
        a(true, "by live illegal block");
        this.e.setMosaicStatus(1);
        if (this.ai != null) {
            this.ai.a(dpVar);
        }
        this.y.a("cmd_force_close_linkin", true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(int i, RelativeLayout.LayoutParams layoutParams, String str) {
        if (i > -1) {
            layoutParams.rightMargin = i;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void q() {
        if (this.n.getX() >= this.n.getWidth() / 2.0d) {
            a(1.0f, 0.0f);
        } else {
            a(-1.0f, 0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(float f) {
        if (P() && !ZeusTransformUtils.instanceOf(this, b.class)) {
            int width = this.n.getWidth();
            if (this.n.getX() != 0.0f || f <= 0.0f) {
                if (this.n.getX() != this.n.getWidth() || f >= 0.0f) {
                    float min = Math.min(Math.max(0.0f, this.n.getX() - f), this.n.getWidth());
                    if (this.k) {
                        if (getView() == null) {
                            return;
                        }
                        float f2 = width;
                        this.M.setAlpha(Math.min(1.0f, Math.max(0.0f, (min - (f2 / 2.0f)) / (f2 * 0.5f))));
                    }
                    this.n.setX(min);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (motionEvent != null && motionEvent2 != null) {
            Logger.d("AbsInteractionFragment", String.format("onFling, Event1={%f, %f}, Event2={%f, %f}, velocityX=%f, velocityY=%f", Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Float.valueOf(motionEvent2.getX()), Float.valueOf(motionEvent2.getY()), Float.valueOf(f), Float.valueOf(f2)));
            float x = motionEvent2.getX() - motionEvent.getX();
            float y = motionEvent2.getY() - motionEvent.getY();
            boolean z = Math.abs(x) > 200.0f && Math.abs(f) > 100.0f;
            if (Math.abs(y) > 200.0f) {
                int i = (Math.abs(f2) > 100.0f ? 1 : (Math.abs(f2) == 100.0f ? 0 : -1));
            }
            if (z) {
                a(x, f);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void r() {
        super.r();
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        Intent intent = activity == null ? null : activity.getIntent();
        if (intent != null) {
            intent.putExtra("live_room_effect_watch_one_min", true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(ShareParams.Builder builder) {
        builder.setDescription(this.e.getUserShareText()).setAnchor(false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    /* renamed from: b */
    public void j(float f) {
        if (f > 0.0f) {
            Y();
        }
    }

    private void Y() {
        if (k.a(getArguments(), R())) {
            if ((!TextUtils.equals(com.bytedance.android.livesdk.chatroom.e.a().getReqFrom(), "homepage_follow") || TTLiveSDKContext.getHostService().g().d()) && this.n.getTranslationX() == 0.0f) {
                Bundle bundle = new Bundle();
                bundle.putString("pull_type", "draw");
                com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("draw"));
                com.bytedance.android.livesdk.drawer.b.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), true, bundle, this.y);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean t() {
        return h.a(false, this.e);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(View view) {
        IMediaService iMediaService = (IMediaService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaService.class), IMediaService.class, "com.byted.broadcast.lite");
        if (iMediaService != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            LiveViewStub liveViewStub = (LiveViewStub) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_media_container, "id", "live_media_container")), LiveViewStub.class, "com.byted.broadcast.lite");
            this.P = iMediaService.createView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), B());
            liveViewStub.a(this.P);
            iMediaService.initMediaView(this.P, this.C);
        }
        UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.enter_animate_container, "id", "enter_animate_container")), 8);
        UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.close_in_top_container, "id", "close_in_top_container")), 8);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(final View view, aq aqVar) {
        Context context;
        if (B() && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.livesdk.popup.c cVar = this.aj;
            if (cVar != null) {
                cVar.j();
            }
            final String a = aqVar.a();
            final com.bytedance.android.livesdk.popup.c cVar2 = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(context).a(ZeusTransformUtils.mapRes(R.layout.ttlive_view_hs_fraternity_tip_popup, "layout", "ttlive_view_hs_fraternity_tip_popup")), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).a(new c.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$a$ZLY0hJnUf1oixqzGfzRzGrPsEak
                public final void initViews(View view2, com.bytedance.android.livesdk.popup.c cVar3) {
                    a.this.a(a, view, view2, cVar3);
                }
            }).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
            cVar2.a(view, 1, 0);
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$a$DNE34Rpbl9HIRsERQXvArYfHQK8
                public final void accept(Object obj) {
                    a.this.a(cVar2, (Long) obj);
                }
            });
            this.aj = cVar2;
            com.bytedance.android.livesdk.log.h.a().a("livesdk_fraternity_guide_popup_show", new Object[]{Room.class, s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, final View view, View view2, final com.bytedance.android.livesdk.popup.c cVar) {
        ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fraternity_tip, "id", "tv_fraternity_tip")), TextView.class, "com.byted.broadcast.lite")).setText(str);
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$a$W1aTjnCa8q7DmN0Z_ckVkHWtQXQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                a.this.a(cVar, view, view3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.popup.c cVar, View view, View view2) {
        cVar.j();
        view.performClick();
        this.aj = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.livesdk.popup.c cVar, Long l) throws Exception {
        cVar.j();
        this.aj = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean a(boolean z, boolean z2, boolean z3) {
        return (this.e == null || this.e.getRoomAuthStatus() == null || this.e.getRoomAuthStatus().isEnableUserCard() || z || z2 || z3) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public String u() {
        if (this.e == null || TextUtils.isEmpty(this.e.anchorScheduledTimeText)) {
            return null;
        }
        return this.e.anchorScheduledTimeText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void v() {
        if (this.a != null) {
            W().add(0, this.a);
        }
        super.v();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a, com.bytedance.android.live.room.e
    public void a(String str) {
        super.a(str);
        BaseLinkControlWidget baseLinkControlWidget = this.a;
        if (baseLinkControlWidget != null) {
            baseLinkControlWidget.a(str);
        }
        MagicGestureActivityAudienceWidget magicGestureActivityAudienceWidget = this.c;
        if (magicGestureActivityAudienceWidget != null) {
            magicGestureActivityAudienceWidget.a(str, this.s, this.e);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean a(MotionEvent motionEvent) {
        MagicGestureActivityAudienceWidget magicGestureActivityAudienceWidget = this.c;
        if (magicGestureActivityAudienceWidget != null && magicGestureActivityAudienceWidget.a(motionEvent)) {
            com.bytedance.android.live.core.b_.a.e("AbsInteractionFragment", "onDiggTap isMagicClick is true ");
            this.c.b();
            return false;
        }
        return super.a(motionEvent);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(u uVar) {
        if (this.f) {
            super.a(uVar);
            if (uVar.a == 0) {
                N();
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.u, (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_BOTTOM_BG_URL.getValue(), String.class, "com.byted.broadcast.lite"));
                UIUtils.setViewVisibility(this.u, 0);
            } else if (uVar.a == 1) {
                O();
                UIUtils.setViewVisibility(this.u, 8);
            }
            if (com.bytedance.android.live.core.utils.aq.a && com.bytedance.android.live.core.utils.aq.b && com.bytedance.android.live.core.utils.aq.b() && this.u != null) {
                this.u.setPadding(-3, -com.bytedance.android.live.core.utils.aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3, -3);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.livesdk.popup.c cVar = this.aj;
        if (cVar != null) {
            cVar.j();
            this.aj = null;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public g.a w() {
        g.a aVar = new g.a(false, h(), this.aa, this.ab, this.ac && this.af && this.q != null && this.q.getVisibility() == 0, this.ad);
        az azVar = (az) ZeusTransformUtils.preCheckCast(this.y.b("data_bottom_right_state", (Object) null), az.class, "com.byted.broadcast.lite");
        if (azVar != null && azVar.a() && azVar.b() > 0) {
            aVar.a(new g.b("MINI_APP", azVar.b()));
        }
        aVar.a(ae());
        aVar.a(this.O, this.am);
        return aVar;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void x() {
        if (getArguments() == null || this.g || getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") <= 0) {
            return;
        }
        this.g = true;
        long currentTimeMillis = System.currentTimeMillis() - getArguments().getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME");
        HashMap hashMap = new HashMap();
        hashMap.put("duration", String.valueOf(currentTimeMillis));
        hashMap.put("room_type", LivePerformanceManager.convertRoomType(LiveMode.valueOf(getArguments().getInt("live.intent.extra.STREAM_TYPE", 0))));
        hashMap.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_interaction_load_duration", hashMap, new Object[]{Room.class, s.class});
    }

    public void a(LiveScreenRecordEvent liveScreenRecordEvent) {
        com.bytedance.android.live.pushstream.b bVar;
        if (liveScreenRecordEvent == null || liveScreenRecordEvent.getA() == null || this.e == null || liveScreenRecordEvent.getA().getId() != this.e.getId() || this.T == null || getView() == null) {
            return;
        }
        View findViewById = getView() != null ? getView().findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")) : null;
        boolean z = this.S == null;
        if (this.S == null) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
            bVar = ((IPushStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPushStreamService.class), IPushStreamService.class, "com.byted.broadcast.lite")).getRecordLiveStream((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            bVar = this.S;
        }
        this.T.a(bVar);
        this.T.a(findViewById);
        this.T.a(new com.bytedance.android.livesdk.record.c(this, bVar, z) { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.4
            final /* synthetic */ com.bytedance.android.live.pushstream.b a;
            final /* synthetic */ boolean b;
            final /* synthetic */ a c;

            {
                com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = bVar2;
                this.b = z;
            }

            @Override // com.bytedance.android.livesdk.record.c, com.bytedance.android.livesdk.ai.a.b
            public void a() {
                com.bytedance.android.live.pushstream.b bVar2 = this.a;
                if (bVar2 == null || !this.b) {
                    return;
                }
                bVar2.c();
            }

            @Override // com.bytedance.android.livesdk.record.c, com.bytedance.android.livesdk.ai.a.b
            public void a(String str) {
                com.bytedance.android.live.pushstream.b bVar2 = this.a;
                if (bVar2 == null || !this.b) {
                    return;
                }
                bVar2.d();
            }

            @Override // com.bytedance.android.livesdk.record.c, com.bytedance.android.livesdk.ai.a.b
            public void a(int i, Exception exc) {
                com.bytedance.android.live.pushstream.b bVar2 = this.a;
                if (bVar2 == null || !this.b) {
                    return;
                }
                bVar2.d();
            }
        });
        this.T.c();
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.e.author().getId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.e.getId()));
        String str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        hashMap.put("is_anchor", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (!B()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        }
        hashMap.put("room_orientation", str);
        hashMap.put("enter_way", "long_press");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pm_live_record_screen_click", hashMap, new Object[]{new s(), Room.class});
    }

    private void Z() {
        int i;
        String str;
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite") == null) {
            return;
        }
        if (!aa()) {
            float dimension = ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
            Resources resources = ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (ab()) {
                i = R.dimen.ttlive_gift_anim_bg_height_v2;
                str = "ttlive_gift_anim_bg_height_v2";
            } else {
                i = R.dimen.ttlive_gift_anim_bg_height;
                str = "ttlive_gift_anim_bg_height";
            }
            this.ak = (int) (resources.getDimension(ZeusTransformUtils.mapRes(i, "dimen", str)) + dimension);
            int dimension2 = (int) ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ab() ? ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding") : ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding_bottom, "dimen", "ttlive_gift_anim_gift_padding_bottom"));
            this.al = dimension2;
            this.al = (int) (dimension2 + dimension);
            return;
        }
        float dimension3 = ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
        this.ak = (int) (ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_height_v2_landscape_spilt, "dimen", "ttlive_gift_anim_bg_height_v2_landscape_spilt")) + dimension3);
        this.al = 0;
        this.al = (int) (0 + dimension3);
    }

    private boolean aa() {
        return !h() && com.bytedance.android.livesdk.utils.b.b.a(false, this.e.isMediaRoom());
    }

    private boolean ab() {
        return ((LiveGiftQueueConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GIFT_QUEUE_CONFIG.getValue(), LiveGiftQueueConfig.class, "com.byted.broadcast.lite")).getA() || !(h() || com.bytedance.android.livesdk.utils.b.b.a());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(boolean z, int i) {
        super.a(z, i);
        ac();
        if (!this.R || this.l < ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_bottom_minimum, "dimen", "ttlive_video_bottom_minimum"))) {
            return;
        }
        ad();
    }

    private void ac() {
        if (this.l >= ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_bottom_minimum, "dimen", "ttlive_video_bottom_minimum"))) {
            this.n.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.5
                @Override // java.lang.Runnable
                public void run() {
                    Rect rect = new Rect();
                    a.this.n.getGlobalVisibleRect(rect);
                    int i = rect.bottom - rect.top;
                    Logger.d("AbsInteractionFragment", "computeVideoBottom->fullScreenHeight " + i);
                    a aVar = a.this;
                    aVar.m = i - aVar.l;
                    Logger.d("AbsInteractionFragment", "computeVideoBottom->Viewable area： " + a.this.m);
                    a.this.y.a("data_abs_bottom_to_video_height", Integer.valueOf(a.this.m));
                }
            });
        }
    }

    private void ad() {
        this.v.add(com.bytedance.android.livesdk.utils.c.b.a(1L, 5L, 1L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.newThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.g_.a_.6
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) throws Exception {
                a.this.y();
            }
        }));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void y() {
        RelativeLayout.LayoutParams a = this.ae.a(this.t);
        if (a != null) {
            g.a w = w();
            if (this.R && this.l >= ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_video_bottom_minimum, "dimen", "ttlive_video_bottom_minimum"))) {
                int dimension = (int) ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_gift_padding, "dimen", "ttlive_gift_anim_gift_padding"));
                double d = dimension;
                int screenHeight = (int) ((((((n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? UIUtils.getScreenHeight((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) : ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView().getHeight()) - this.l) - (this.ak - (0.5d * d))) - (this.al + (((int) UIUtils.dip2Px((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), 1.5f)) + dimension))) - ZeusTransformUtils.getResources((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_view_padding_bottom, "dimen", "ttlive_gift_anim_view_padding_bottom"))) - d);
                if (bc.a.a()) {
                    screenHeight = (int) (screenHeight - UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f));
                }
                int i = screenHeight - a.bottomMargin;
                int a2 = this.ae.a();
                if (b(screenHeight, a.bottomMargin)) {
                    if (i >= a2) {
                        w.a(screenHeight, 0, 0);
                        a(i, a.bottomMargin + dimension);
                    } else {
                        w.a(a2);
                        a(a2, a.bottomMargin + dimension);
                    }
                }
            }
            this.ae.a(w, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a);
            this.ae.a(w, this.t, a);
            if (this.e.isMediaRoom() && this.e.getRoomAuthStatus().enableGift && h()) {
                return;
            }
            a(a.height, a.bottomMargin);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(int i) {
        if (getView() == null || !S() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.J = i;
        View findViewById = ((ViewGroup) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.enter_animate_container, "id", "enter_animate_container")), ViewGroup.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_enter, "id", "ttlive_enter"));
        if (ZeusTransformUtils.instanceOf(findViewById, EnterAnimationView.class)) {
            ((EnterAnimationView) ZeusTransformUtils.preCheckCast(findViewById, EnterAnimationView.class, "com.byted.broadcast.lite")).setChildMarginBottom(i);
        }
    }

    private boolean b(int i, int i2) {
        int i3 = i - i2;
        if (i3 >= 90 && i3 < UIUtils.getScreenHeight((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) / 2) {
            return true;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("margin", Integer.valueOf(i));
        hashMap.put("paddingEnter", Integer.valueOf(i2));
        hashMap.put("videoBottom", Integer.valueOf(this.l));
        hashMap.put("isGameLive", this.R ? "true" : "false");
        j.b().a("ttlive_pk_message", hashMap);
        return false;
    }

    private boolean ae() {
        int i = 0;
        if (this.y == null) {
            return false;
        }
        try {
            i = ((Integer) ZeusTransformUtils.preCheckCast(this.y.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        } catch (Exception unused) {
        }
        return l.b(i, 4);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public RoomState a(Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, boolean z) {
        return com.bytedance.android.livesdk.room.d.a_.a(false, B(), bundle, room, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public Map<ILayoutConstraint, com.bytedance.android.livesdk.room.placeholder.widget.a> z() {
        return new HashMap();
    }
}
