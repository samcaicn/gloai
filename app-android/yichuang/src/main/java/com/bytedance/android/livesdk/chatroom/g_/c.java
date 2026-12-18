package com.bytedance.android.livesdk.chatroom.g_;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.live.room.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.authorize.AuthRewardTreasureBoxDialog;
import com.bytedance.android.livesdk.chatroom.event.HideTopIndicatorEvent;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.event.aw;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.game.GamePortraitInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.STIDebugHelper;
import com.bytedance.android.livesdk.chatroom.ui.DragPlayerWidget;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.utils.k;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightRetainConsultWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.ClearScreenWaterMarkWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.CrossRoomCountdownProvider;
import com.bytedance.android.livesdk.chatroom.viewmodule.FullVideoButtonWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveTicketExpandManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.DrawerGuideUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.NewLiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.chatroom.widget.LiveRoomTopContainerWidget;
import com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.drawsomething.LiveGuessDrawPlayWidget;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder;
import com.bytedance.android.livesdk.slideuptip.SlideTaskWidget;
import com.bytedance.android.livesdk.slideuptip.SlideTaskManager;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.MessageTextUtils;
import com.bytedance.android.livesdk.widget.MagicGestureActivityAudienceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.BottomRightBanner;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ILayoutConstraint;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AudiencePortraitInteractionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends a implements e.b {
    private FragmentDelegateCallback aA;
    private View aj;
    private ViewStub ak;
    private View al;
    private FullVideoButtonWidget am;
    private LiveGuessDrawPlayWidget an;
    private FrameLayout ao;
    private View ap;
    private View aq;
    private ViewGroup ar;
    private int at;
    private GamePortraitInteractionDelegate av;
    private boolean aw;
    private com.bytedance.android.livesdk.room.placeholder.widget.a ax;
    private final com.bytedance.android.livesdk.l.a ay;
    private final com.bytedance.android.livesdk.l.a az;
    private boolean as = false;
    private boolean au = false;

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean B() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a, com.bytedance.android.live.room.e
    public boolean h() {
        return true;
    }

    public c() {
        this.aw = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() > 0;
        this.ay = new com.bytedance.android.livesdk.l.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$c$Y9cDC03MkgsYdXwqbQmSE0-a094
            @Override // com.bytedance.android.livesdk.l.a
            public final boolean intercept(Runnable runnable, boolean z) {
                boolean c;
                c = c.c(runnable, z);
                return c;
            }
        };
        this.az = new com.bytedance.android.livesdk.l.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$c$UkUPIdHzxlB_2yhCXg3krBUdaZE
            @Override // com.bytedance.android.livesdk.l.a
            public final boolean intercept(Runnable runnable, boolean z) {
                boolean b;
                b = c.this.b(runnable, z);
                return b;
            }
        };
        this.aA = new FragmentDelegateCallback() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.7
            @Override // com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback
            public Context getContext() {
                return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            }

            @Override // com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback
            public FragmentActivity getActivity() {
                return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a, com.bytedance.android.live.room.e
    public View f() {
        return this.aj;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int mapRes;
        if (LiveRoomFollowMoveDownUtils.a.b()) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_portrait_interaction_v2, "layout", "ttlive_fragment_portrait_interaction_v2");
        } else if (LiveRoomFollowMoveDownUtils.a.c()) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_portrait_interaction_v3, "layout", "ttlive_fragment_portrait_interaction_v3");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_portrait_interaction, "layout", "ttlive_fragment_portrait_interaction");
        }
        return ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), mapRes, viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view) {
        super.a(view);
        this.aq = view;
        this.ar = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), ViewGroup.class, "com.byted.broadcast.lite");
        view.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")).setVisibility(0);
        bc.a.a(view.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), Integer.valueOf(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_portrait_text_mesage_region_height_ab, "dimen", "ttlive_portrait_text_mesage_region_height_ab"))));
        this.t = view.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container"));
        this.ao = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.oval_follow_container, "id", "oval_follow_container")), FrameLayout.class, "com.byted.broadcast.lite");
        this.aj = view.findViewById(ZeusTransformUtils.mapRes(R.id.full_video_layout, "id", "full_video_layout"));
        ViewStub viewStub = (ViewStub) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_indicator_container, "id", "top_indicator_container")), ViewStub.class, "com.byted.broadcast.lite");
        this.ak = viewStub;
        View inflate = viewStub.inflate();
        this.al = inflate;
        this.r = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.task_indicator_container, "id", "task_indicator_container"));
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.close_in_top_container, "id", "close_in_top_container"));
        this.ap = findViewById;
        if (findViewById != null) {
            LiveAccessibilityHelper.a(findViewById, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_broadcast_close, "string", "ttlive_live_broadcast_close")));
            this.ap.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$c$UmlynYkGog5g49CDIqnp8upqtWI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.e(view2);
                }
            });
        }
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(View view) {
        com.bytedance.android.livesdk.ak.a.a().a(new y(6));
    }

    private void X() {
        View findViewById;
        if (getView() == null || (findViewById = getView().findViewById(ZeusTransformUtils.mapRes(R.id.top_indicator_container, "id", "top_indicator_container"))) == null || this.e == null || !this.e.isMediaRoom()) {
            return;
        }
        UIUtils.updateLayoutMargin(findViewById, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 102), -3, -3);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view, Bundle bundle) {
        IRoomUserInfoService iRoomUserInfoService;
        IRoomUserInfoService iRoomUserInfoService2;
        super.a(view, bundle);
        if (T() == LiveMode.VIDEO || T() == LiveMode.AUDIO) {
            this.a = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkControlWidget(new BaseLinkControlWidget.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.1
                public Widget a(int i) {
                    switch (i) {
                        case 0:
                            LiveWidget createInteractAudienceAnchorWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createInteractAudienceAnchorWidget(c.this.b);
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.normal_interact_window_container, "id", "normal_interact_window_container"), createInteractAudienceAnchorWidget, false);
                            return createInteractAudienceAnchorWidget;
                        case 1:
                            LiveWidget createInteractAudienceGuestWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createInteractAudienceGuestWidget();
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.normal_interact_window_container, "id", "normal_interact_window_container"), createInteractAudienceGuestWidget, false);
                            return createInteractAudienceGuestWidget;
                        case 2:
                            BaseLinkWidget createLinkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkCrossRoomWidget(c.this.b);
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.pk_container, "id", "pk_container"), createLinkCrossRoomWidget, false);
                            return createLinkCrossRoomWidget;
                        case 3:
                            BaseLinkWidget createLinkInRoomAudioWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkInRoomAudioWidget(c.this.S, c.this.V());
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.normal_interact_window_container, "id", "normal_interact_window_container"), createLinkInRoomAudioWidget, false);
                            return createLinkInRoomAudioWidget;
                        case 4:
                            LiveWidget createLinkInRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkInRoomWidget();
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.inroom_pk_container, "id", "inroom_pk_container"), createLinkInRoomWidget, false);
                            return createLinkInRoomWidget;
                        case 5:
                            LiveWidget createLinkVideoTalkRoomGuestWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkVideoTalkRoomGuestWidget();
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.video_talkroom_container, "id", "video_talkroom_container"), createLinkVideoTalkRoomGuestWidget, false);
                            return createLinkVideoTalkRoomGuestWidget;
                        case 6:
                            BaseLinkWidget createMultiAnchorWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createMultiAnchorWidget(c.this.b);
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.multi_anchor_container, "id", "multi_anchor_container"), createMultiAnchorWidget);
                            return createMultiAnchorWidget;
                        case 7:
                            LiveWidget a = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkService().a();
                            c.this.C.a(ZeusTransformUtils.mapRes(R.id.common_window_container, "id", "common_window_container"), a, false);
                            return a;
                        default:
                            return null;
                    }
                }

                public void a(Widget widget) {
                    c.this.C.b(widget);
                }

                public e a() {
                    return c.this.b;
                }
            }, (ViewGroup) ZeusTransformUtils.preCheckCast(this.aq.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), ViewGroup.class, "com.byted.broadcast.lite"), false);
        } else if (T() == LiveMode.THIRD_PARTY) {
            this.a = d(view);
        }
        if (U()) {
            this.an = (LiveGuessDrawPlayWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.draw_guess_container, "id", "draw_guess_container"), LiveGuessDrawPlayWidget.class, false), LiveGuessDrawPlayWidget.class, "com.byted.broadcast.lite");
        }
        this.T = new LiveRecordWidget(false);
        this.C.a(ZeusTransformUtils.mapRes(R.id.record_bottom_bar_view_container, "id", "record_bottom_bar_view_container"), this.T);
        L();
        this.C.a(ZeusTransformUtils.mapRes(R.id.interact_debug_info_container, "id", "interact_debug_info_container"), this.a);
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("live.intent.extra.EXTRA_NO_FULL_VIDEO_BTN", false)) {
            if (R() != null && !R().isStar() && (R().isThirdParty || R().isScreenshot)) {
                this.am = new FullVideoButtonWidget();
                this.aj.setVisibility(0);
            }
            this.C.a(ZeusTransformUtils.mapRes(R.id.full_video_layout, "id", "full_video_layout"), this.am);
            if (com.bytedance.android.live.m.e.a(IMediaReplayService.class) != null && ((IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite")).isShowGenerating()) {
                this.aj.setVisibility(8);
            }
        }
        if (LiveRoomFollowMoveDownUtils.a.b() && (iRoomUserInfoService2 = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite")) != null) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.oval_follow_container, "id", "oval_follow_container"), iRoomUserInfoService2.getOvalFollowWidget());
        }
        if (LiveRoomFollowMoveDownUtils.a.c() && this.e != null && !this.e.isMediaRoom() && (iRoomUserInfoService = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite")) != null) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.minimalist_user_info_container, "id", "minimalist_user_info_container"), iRoomUserInfoService.getMinimalistUserInfoWidget());
        }
        if (this.e != null && this.e.isMediaRoom() && LiveRoomFollowMoveDownUtils.a.c()) {
            this.G = (LiveRoomUserInfoWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), LiveRoomUserInfoWidget.class), LiveRoomUserInfoWidget.class, "com.byted.broadcast.lite");
        }
        boolean a = r.a(this.y);
        if (this.e != null && !this.e.isMediaRoom() && a) {
            c(view);
        } else if (this.e != null) {
            this.e.isMediaRoom();
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.drag_video_container, "id", "drag_video_container"), DragPlayerWidget.class);
        this.C.a(new SlideTaskWidget(W()));
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.top_indicator_container, "id", "top_indicator_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.C.a(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container, "id", "short_term_indicator_container"), PortraitShortTermIndicatorWidget.class, false);
        if (n.a() && viewGroup != null) {
            STIDebugHelper.a(this.z, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), this, (RelativeLayout) ZeusTransformUtils.preCheckCast(view.getRootView().findViewById(ZeusTransformUtils.mapRes(R.id.interaction_layout, "id", "interaction_layout")), RelativeLayout.class, "com.byted.broadcast.lite"));
        }
        if (ab()) {
            this.I = (ActivityTopRightBannerWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.activity_indicator_container, "id", "activity_indicator_container"), ActivityTopRightBannerWidget.class, false, new View[]{this.al}), ActivityTopRightBannerWidget.class, "com.byted.broadcast.lite");
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.water_mark_container, "id", "water_mark_container"), ClearScreenWaterMarkWidget.class);
        Y();
        if (this.ax == null) {
            this.ax = (com.bytedance.android.livesdk.room.placeholder.widget.a) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.ec_promotion_card_container, "id", "ec_promotion_card_container"), RightCardPlaceHolder.class), com.bytedance.android.livesdk.room.placeholder.widget.a.class, "com.byted.broadcast.lite");
        }
        this.c = new MagicGestureActivityAudienceWidget();
        this.C.a(this.c);
        Bundle b = com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.b(arguments, "live.intent.extra.ENTER_LIVE_EXTRA");
        String string = b.getString("series_id");
        String string2 = b.getString("city_name");
        this.y.a("series_id", string);
        this.y.a("city_name", string2);
        this.d = (BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.bottom_right_retain_consult_container, "id", "bottom_right_retain_consult_container"), BottomRightRetainConsultWidget.class), BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public Map<ILayoutConstraint, com.bytedance.android.livesdk.room.placeholder.widget.a> z() {
        HashMap hashMap = new HashMap();
        if (this.ax == null) {
            this.ax = (com.bytedance.android.livesdk.room.placeholder.widget.a) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.ec_promotion_card_container, "id", "ec_promotion_card_container"), RightCardPlaceHolder.class), com.bytedance.android.livesdk.room.placeholder.widget.a.class, "com.byted.broadcast.lite");
        }
        hashMap.put(BottomRightBanner.INSTANCE, this.ax);
        return hashMap;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(boolean z) {
        int a;
        if (this.au && this.U != null && U()) {
            if (z) {
                if (com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    a = an.a(412.0f);
                } else {
                    a = (an.a(122.0f) + (an.a() / 2)) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_ktv_view_height, "dimen", "ttlive_ktv_view_height"));
                }
                this.V = a;
                this.U.setY(this.V);
            } else {
                Z();
            }
            this.y.a("data_is_ktv_move", false);
            if (this.as) {
                a(true, false);
            }
        }
    }

    private void Y() {
        if (this.U == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.U.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.addRule(3, 0);
        layoutParams.setMargins(0, 0, 0, 0);
        this.U.setLayoutParams(layoutParams);
        Z();
        this.U.bringToFront();
    }

    private void Z() {
        if (U()) {
            this.V = an.a(316.0f);
        } else {
            this.V = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_ktv_position_top_y, "dimen", "ttlive_ktv_position_top_y"));
        }
        this.U.setY(this.V);
    }

    private void a(boolean z, boolean z2) {
        int i;
        if (this.au && this.U != null && U()) {
            RelativeLayout.LayoutParams layoutParams = null;
            ViewGroup viewGroup = getView() != null ? (ViewGroup) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), ViewGroup.class, "com.byted.broadcast.lite") : null;
            if (viewGroup != null && ZeusTransformUtils.instanceOf(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            }
            if (layoutParams == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    this.at = layoutParams.height;
                }
                i = aa();
            } else {
                i = this.at;
            }
            if (i != layoutParams.height && i != 0) {
                layoutParams.height = i;
                viewGroup.setLayoutParams(layoutParams);
            }
            if (layoutParams.height == 0) {
                j.b().a("ttlive_comment_error", "comment height to 0 by : AudiencePortraitInteractionFragment.adjustAudioKtvMessageHeight");
            }
        }
    }

    private int aa() {
        int i;
        String str;
        if (this.aq == null || this.U == null) {
            return this.at;
        }
        int height = this.aq.getHeight();
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_is_score_open", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            i = R.dimen.ttlive_ktv_view_score_height;
            str = "ttlive_ktv_view_score_height";
        } else {
            i = R.dimen.ttlive_ktv_view_height;
            str = "ttlive_ktv_view_height";
        }
        int d = ((int) this.V) + an.d(ZeusTransformUtils.mapRes(i, "dimen", str));
        int d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_bottom_margin, "dimen", "ttlive_text_message_widget_bottom_margin"));
        int i2 = this.at;
        return height < (d + i2) + d2 ? Math.max((height - d) - d2, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_text_message_widget_height_audio_min_height, "dimen", "ttlive_text_message_widget_height_audio_min_height"))) : i2;
    }

    private boolean ab() {
        if ((this.e == null || this.e.mRoomAuthStatus == null || this.e.mRoomAuthStatus.enableBanner == 2) ? false : true) {
            if (r.a(this.y)) {
                return true;
            }
            if (this.e != null && this.e.isMediaRoom()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a, com.bytedance.android.live.room.e
    public void c() {
        super.c();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void c(boolean z) {
        super.c(z);
        if (z == this.as) {
            return;
        }
        if (!z) {
            a(false, false);
        } else {
            this.y.a("data_is_ktv_move", false);
            if (this.V != this.U.getY()) {
                this.U.setY(this.V);
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_is_ktv_move", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                a(true, false);
            }
        }
        this.as = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void d(boolean z) {
        super.d(z);
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_is_ktv_move", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(true, true);
            if (this.Y) {
                int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_ktv_view_score_height, "dimen", "ttlive_ktv_view_score_height")) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_ktv_view_height, "dimen", "ttlive_ktv_view_height"));
                if (z) {
                    this.U.setY(this.V - d);
                } else {
                    this.U.setY(this.V);
                }
            }
        }
        if (this.W && z) {
            if (aa() != this.at) {
                this.V = an.a(186.0f);
                this.U.setY(this.V);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void a(u uVar) {
        super.a(uVar);
        if (this.U == null) {
            return;
        }
        if (uVar.a == 0) {
            this.W = true;
            ViewGroup viewGroup = getView() != null ? (ViewGroup) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), ViewGroup.class, "com.byted.broadcast.lite") : null;
            if (viewGroup != null && ZeusTransformUtils.instanceOf(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                this.at = ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).height;
            }
            if (!com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                this.V = an.a(186.0f);
            } else if (ZeusTransformUtils.instanceOf(uVar.b, Integer.class)) {
                this.V = ((Integer) ZeusTransformUtils.preCheckCast(uVar.b, Integer.class, "com.byted.broadcast.lite")).intValue() - (an.a(10.0f) + (-an.a(4.0f)));
            }
            if (aa() != this.at) {
                this.V = an.a(186.0f);
            }
            this.U.setY(this.V);
            return;
        }
        if (uVar.a == 1) {
            this.W = false;
            Z();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(com.bytedance.android.livesdk.chatroom.event.bc bcVar) {
        super.a(bcVar);
        if (this.U == null) {
            return;
        }
        if (bcVar.c == 0) {
            int i = bcVar.e;
            int i2 = bcVar.d;
            if (ZeusTransformUtils.instanceOf(this.U.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.U.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams.rightMargin = an.a(i2);
                this.U.setLayoutParams(layoutParams);
            }
            this.V = this.aq.getHeight() - an.a(i);
            this.U.setY(this.V);
            this.X = true;
            return;
        }
        if (bcVar.c == 1) {
            if (ZeusTransformUtils.instanceOf(this.U.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.U.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams2.rightMargin = 0;
                this.U.setLayoutParams(layoutParams2);
            }
            Z();
            this.X = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void b(af afVar) {
        super.b(afVar);
        if (this.U == null) {
            return;
        }
        if (afVar.c == 1) {
            this.V = (afVar.d - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_ktv_view_height, "dimen", "ttlive_ktv_view_height"))) - an.a(8.0f);
            this.U.setY(this.V);
            this.Y = true;
        } else if (afVar.c == 2) {
            Z();
            this.Y = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void c(final int i) {
        super.c(i);
        if (LiveRoomFollowMoveDownUtils.a.a()) {
            if (i == 0) {
                UIUtils.setViewVisibility(this.H, 0);
                UIUtils.setViewVisibility(this.ao, 0);
                this.H.animate().alpha(1.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }
                }).start();
                if (LiveRoomFollowMoveDownUtils.a.b()) {
                    this.ao.animate().alpha(1.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.3
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                        }
                    }).start();
                    return;
                }
                return;
            }
            this.H.animate().alpha(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (i == 8) {
                        UIUtils.setViewVisibility(c.this.H, 8);
                    }
                }
            }).start();
            if (LiveRoomFollowMoveDownUtils.a.b()) {
                this.ao.animate().alpha(0.0f).setDuration(200L).setInterpolator(new com.bytedance.android.live.core.widget.d()).setListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (i == 8) {
                            UIUtils.setViewVisibility(c.this.ao, 8);
                        }
                    }
                }).start();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(c.f fVar) {
        super.a(fVar);
        b(fVar);
    }

    private void b(c.f fVar) {
        if (fVar != c.f.b || com.bytedance.android.live.m.e.a(IPerformanceManager.class) == null) {
            return;
        }
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("live_pk");
    }

    private void c(View view) {
        if (view == null) {
            return;
        }
        if (k.a(getArguments(), R())) {
            if (DrawerGuideUtils.a.c()) {
                this.C.a(ZeusTransformUtils.mapRes(R.id.below_drawer_entrance_container, "id", "below_drawer_entrance_container"), NewLiveDrawerEntranceWidget.class);
            } else {
                this.C.a(ZeusTransformUtils.mapRes(R.id.below_drawer_entrance_container, "id", "below_drawer_entrance_container"), LiveDrawerEntranceWidget.class);
            }
        }
        this.C.a(ZeusTransformUtils.mapRes(R.id.new_red_package_container, "id", "new_red_package_container"), LiveRoomTopContainerWidget.class);
        UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_right_widget_container, "id", "top_right_widget_container")), (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f), -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4), -3);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(HideTopIndicatorEvent hideTopIndicatorEvent) {
        super.a(hideTopIndicatorEvent);
        UIUtils.setViewVisibility(this.al, hideTopIndicatorEvent.getA() ? 0 : 8);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(aa aaVar) {
        super.a(aaVar);
        if (this.e == null || !this.e.isMediaRoom()) {
            UIUtils.setViewVisibility(this.ap, aaVar.b ? 8 : 0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(RoomTopRightBannerEvent roomTopRightBannerEvent) {
        super.a(roomTopRightBannerEvent);
        com.bytedance.android.livesdk.chatroom.utils.u.a(roomTopRightBannerEvent, this.al, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(RoomBannerBarEvent roomBannerBarEvent) {
        super.a(roomBannerBarEvent);
        com.bytedance.android.livesdk.chatroom.utils.u.a(roomBannerBarEvent, (TextView) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite"));
    }

    public void E() {
        int i;
        ac();
        Rect rect = new Rect();
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
            ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            i = rect.bottom;
        } else {
            i = 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(this.t.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        int i2 = marginLayoutParams.bottomMargin + marginLayoutParams.height;
        if ((this.l < ((int) ((((double) i) * 0.2d) + ((double) ((UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) / 4) * 3))))) && this.j && this.l > 0 && S()) {
            marginLayoutParams.height = -1;
            int i3 = 80;
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                i3 = (!this.e.isMediaRoom() || this.e.getRoomAuthStatus().enableGift) ? 84 : 32;
            }
            marginLayoutParams.topMargin = this.l + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i3));
            this.y.a("cmd_update_sticker_position", new aw(UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - marginLayoutParams.topMargin));
            if (S()) {
                bj bjVar = new bj();
                a(bjVar, i, ZeusTransformUtils.mapRes(R.dimen.ttlive_full_screen_gift_top_bias, "dimen", "ttlive_full_screen_gift_top_bias"), this.l + rect.top);
                this.y.a("cmd_normal_gift_layout_bottom_margin_update", bjVar);
                bj bjVar2 = new bj();
                a(bjVar2, i, ZeusTransformUtils.mapRes(R.dimen.ttlive_full_screen_enter_top_bias, "dimen", "ttlive_full_screen_enter_top_bias"), this.l + rect.top);
                this.y.a("cmd_enter_widget_layout_change", bjVar2);
            }
            a("update_video_direction", "height: MATCH_PARENT, topMargin: " + marginLayoutParams.topMargin);
            return;
        }
        if (S()) {
            bj bjVar3 = new bj();
            bjVar3.a(((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f)) + i2);
            this.y.a("cmd_normal_gift_layout_bottom_margin_update", bjVar3);
            bj bjVar4 = new bj();
            bjVar4.a(i2 + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f)));
            this.y.a("cmd_enter_widget_layout_change", bjVar4);
        }
    }

    private void a(bj bjVar, int i, int i2, int i3) {
        if (i2 != 0) {
            try {
                i -= (int) ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDimension(i2);
            } catch (Exception unused) {
            }
        }
        if (i3 != 0) {
            i -= i3;
        }
        bjVar.a(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a
    public void k() {
        if (this.R || this.e.isMediaRoom()) {
            return;
        }
        this.ae.a((Widget) this.D);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a, com.bytedance.android.live.room.e
    public void a(String str) {
        super.a(str);
        if (this.an == null || !U()) {
            return;
        }
        this.an.a(str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void a(boolean z, int i) {
        Logger.d("AbsInteractionFragment", "horizontal=" + z + " videoBottom=" + i);
        super.a(z, i);
        if (this.q != null && z) {
            N();
        }
        if (this.t != null) {
            E();
        }
    }

    @Override // com.bytedance.android.live.room.e.b
    public void a(long j, long j2) {
        if (R() == null || R().getStreamType() != LiveMode.AUDIO) {
            c((float) j);
        } else {
            c((float) j2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void l() {
        super.l();
        LiveTicketExpandManager.b.b();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ac();
    }

    private void ac() {
        View view = this.aj;
        if (view == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin = this.l - ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.m.e.a(IMediaReplayService.class) == null || !((IMediaReplayService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite")).isReplaySync(this.e.getId())) ? 44.0f : 40.0f));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean F() {
        return this.aw;
    }

    private BaseLinkControlWidget d(View view) {
        return ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkControlWidget(new BaseLinkControlWidget.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.c.6
            public Widget a(int i) {
                if (i != 1) {
                    if (i == 2) {
                        BaseLinkWidget createLinkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkCrossRoomWidget(c.this.b);
                        c.this.C.a(ZeusTransformUtils.mapRes(R.id.pk_container, "id", "pk_container"), createLinkCrossRoomWidget, false);
                        return createLinkCrossRoomWidget;
                    }
                    if (i == 4) {
                        LiveWidget createLinkInRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkInRoomWidget();
                        c.this.C.a(ZeusTransformUtils.mapRes(R.id.inroom_pk_container, "id", "inroom_pk_container"), createLinkInRoomWidget, false);
                        return createLinkInRoomWidget;
                    }
                    if (i == 6) {
                        BaseLinkWidget createMultiAnchorWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createMultiAnchorWidget(c.this.b);
                        c.this.C.a(ZeusTransformUtils.mapRes(R.id.multi_anchor_container, "id", "multi_anchor_container"), createMultiAnchorWidget);
                        return createMultiAnchorWidget;
                    }
                } else if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    LiveWidget createInteractAudienceGuestWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createInteractAudienceGuestWidget();
                    c.this.C.a(ZeusTransformUtils.mapRes(R.id.normal_interact_window_container, "id", "normal_interact_window_container"), createInteractAudienceGuestWidget, false);
                    return createInteractAudienceGuestWidget;
                }
                return null;
            }

            public void a(Widget widget) {
                c.this.C.b(widget);
            }

            public e a() {
                return c.this.b;
            }
        }, (ViewGroup) ZeusTransformUtils.preCheckCast(this.aq.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), ViewGroup.class, "com.byted.broadcast.lite"), false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public GameAbsInteractionDelegate D() {
        GamePortraitInteractionDelegate gamePortraitInteractionDelegate = this.av;
        if (gamePortraitInteractionDelegate != null) {
            gamePortraitInteractionDelegate.b();
        }
        GamePortraitInteractionDelegate gamePortraitInteractionDelegate2 = new GamePortraitInteractionDelegate(this.z, this.y, this.aA);
        this.av = gamePortraitInteractionDelegate2;
        return gamePortraitInteractionDelegate2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void v() {
        super.v();
        if (com.bytedance.android.livesdk.chatroom.e.a().e() && !W().contains(this.az)) {
            W().add(0, this.az);
        }
        if (W().contains(this.ay)) {
            return;
        }
        W().add(0, this.ay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (z) {
            return false;
        }
        return LiveTicketExpandManager.b.a(runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b(Runnable runnable, boolean z) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (z) {
            return false;
        }
        return b(runnable2);
    }

    private boolean b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.e.getId() <= 0 || com.bytedance.android.livesdk.provider.a.b.a.a().b()) {
            return false;
        }
        a.a f = com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.f();
        if (!(f != null && glide.a()) && !TextUtils.equals(String.valueOf(this.e.getId()), CrossRoomCountdownProvider.a.b())) {
            return false;
        }
        if (CrossRoomCountdownProvider.a.c() <= 0 && ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            return false;
        }
        AuthRewardTreasureBoxDialog authRewardTreasureBoxDialog = new AuthRewardTreasureBoxDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (CrossRoomCountdownProvider.a.c() <= 0 || ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) ? CrossRoomCountdownProvider.a.c() <= 0 ? 2 : 3 : 1, runnable2);
        authRewardTreasureBoxDialog.setCancelable(false);
        authRewardTreasureBoxDialog.setCanceledOnTouchOutside(false);
        authRewardTreasureBoxDialog.show();
        return true;
    }
}
