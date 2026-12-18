package com.bytedance.android.livesdk.chatroom.g_;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.LandscapeSpiltAreaShowEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.game.GameLandscapeInteractionDelegate;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.LandscapeShortTermIndicatorWidget;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.NewLandscapeShortTermWidget;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.STIDebugHelper;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarLandscapeShareBehavior;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarScreenOrientationBehavior;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarVideoQualityBehavior;
import com.bytedance.android.livesdk.chatroom.utils.t;
import com.bytedance.android.livesdk.chatroom.utils.u;
import com.bytedance.android.livesdk.chatroom.viewmodule.ActionMessageWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerContainerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LandscapeTopToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarBlockBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.w;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeBrightnessVolumeWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapePositionSizeControllerWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeSpiltManager;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.gesture.BrightnessView;
import com.bytedance.android.livesdk.widget.gesture.VolumeView;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: AudienceLandscapeInteractionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends a implements View.OnClickListener, View.OnTouchListener, ILiveRecordService.RecordStatusChangeListener {
    private View ak;
    private LandscapeTopToolbarWidget al;
    private LandscapeVisibilityControllerWidget am;
    private LandscapePositionSizeControllerWidget an;
    private LandscapeBrightnessVolumeWidget ap;
    private LandscapeRootViewChangeManager aq;
    private GameLandscapeInteractionDelegate ar;
    private ImageView at;
    private View au;
    private View av;
    private TextView aw;
    private long ay;
    private long aj = 0;
    private com.bytedance.android.live.core.utils.a.d<LandscapeSpiltManager> ao = com.bytedance.android.live.core.utils.a.d.a();
    private boolean as = false;
    private boolean ax = false;
    private View.OnTouchListener az = new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.b.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (b.this.ap != null) {
                return b.this.ap.a(view, motionEvent);
            }
            return false;
        }
    };
    private DialogInterface.OnKeyListener aA = new DialogInterface.OnKeyListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$b$zKUuMjql-HGI3B4CbktusBuHqxw
        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            boolean a;
            a = b.a(dialogInterface, i, keyEvent);
            return a;
        }
    };
    private FragmentDelegateCallback aB = new FragmentDelegateCallback() { // from class: com.bytedance.android.livesdk.chatroom.g_.b.3
        @Override // com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback
        public FragmentActivity getActivity() {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.chatroom.game.FragmentDelegateCallback
        public Context getContext() {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean B() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        aa();
        if (this.y.b("data_is_anchor", false) != null) {
            ((Boolean) ZeusTransformUtils.preCheckCast(this.y.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(false)) {
            a(LandscapeRootViewChangeEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$_PuPjzOxri1Sz-MifMcs-_kfEag
                public final void accept(Object obj) {
                    b.this.a((LandscapeRootViewChangeEvent) obj);
                }
            });
            a(LandscapeSpiltAreaShowEvent.class, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$JdprooNA8zt5FXIbQR75jL4Orwg
                public final void accept(Object obj) {
                    b.this.a((LandscapeSpiltAreaShowEvent) obj);
                }
            });
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_landscape_interaction, "layout", "ttlive_fragment_landscape_interaction"), viewGroup, false, "com.byted.broadcast.lite");
        this.ak = inflate;
        this.at = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.lock, "id", "lock")), ImageView.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.utils.b.b.a(false, this.e.isMediaRoom())) {
            LandscapeSpiltManager landscapeSpiltManager = new LandscapeSpiltManager(this.ak);
            landscapeSpiltManager.a();
            this.ao = com.bytedance.android.live.core.utils.a.d.b(landscapeSpiltManager);
            return landscapeSpiltManager.getA();
        }
        return this.ak;
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.addFlags(1024);
        }
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            view.findViewById(ZeusTransformUtils.mapRes(R.id.hide_view_button, "id", "hide_view_button")).setOnTouchListener(this);
            view.findViewById(ZeusTransformUtils.mapRes(R.id.top_mask_layout, "id", "top_mask_layout")).setOnTouchListener(this);
            view.findViewById(ZeusTransformUtils.mapRes(R.id.lock, "id", "lock")).setOnClickListener(this);
            c(view.findViewById(ZeusTransformUtils.mapRes(R.id.publish_video_container, "id", "publish_video_container")));
        }
        n c = al.c();
        c.a(ToolbarButton.SWITCH_SCREEN_ORIENTATION, new ToolbarScreenOrientationBehavior(this.e));
        c.a(ToolbarButton.MANAGE, new w(true));
        c.a(ToolbarButton.SHARE, new ToolbarLandscapeShareBehavior(this.e));
        if (this.e != null && !this.e.isMediaRoom()) {
            c.a(ToolbarButton.BLOCK, new ToolbarBlockBehavior());
        }
        if (this.e != null && this.e.isMediaRoom()) {
            c.a(ToolbarButton.BLOCK_MEDIA, new ToolbarBlockBehavior());
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.e != null) {
            ToolbarVideoQualityBehavior toolbarVideoQualityBehavior = new ToolbarVideoQualityBehavior((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, B(), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$b$7qvsGVDXwI132J4QdcWarH3EXWU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b.this.e(view2);
                }
            });
            if (toolbarVideoQualityBehavior.a(this.e)) {
                c.a(ToolbarButton.SWITCH_VIDEO_QUALITY, toolbarVideoQualityBehavior);
            }
        }
        c.a(ToolbarButton.MORE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.y, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.g_.-$$Lambda$b$EHkra95UN5N_Z9syfvDyjeqa7IM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b.this.d(view2);
            }
        }));
        E();
        ad();
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow() == null || !ac()) {
            return;
        }
        ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.aq.getM());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        this.am.c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        this.am.c(false);
    }

    private void E() {
        if (this.ak == null || !com.bytedance.android.livesdk.utils.b.a.a(false)) {
            return;
        }
        View findViewById = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.top_widget_container, "id", "top_widget_container"));
        View findViewById2 = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container"));
        View findViewById3 = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container"));
        View findViewById4 = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"));
        int a = an.a(3.0f);
        UIUtils.updateLayoutMargin(findViewById, -3, a, -3, -3);
        UIUtils.updateLayoutMargin(findViewById2, -3, an.a(12.0f) + a, -3, -3);
        UIUtils.updateLayoutMargin(findViewById3, -3, -3, -3, an.a(8.0f) + a);
        UIUtils.updateLayoutMargin(findViewById4, -3, -3, -3, a);
    }

    private void g(int i) {
        View view = this.ak;
        if (view == null) {
            return;
        }
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.top_mask, "id", "top_mask"));
        View findViewById2 = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_mask, "id", "landscape_bottom_mask"));
        if (findViewById == null || findViewById2 == null || !ZeusTransformUtils.instanceOf(this.ak.getParent(), ViewGroup.class)) {
            return;
        }
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.ak.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).setClipChildren(false);
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.ak.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).setClipToPadding(false);
        UIUtils.updateLayoutMargin(findViewById, i, -3, -3, -3);
        UIUtils.updateLayoutMargin(findViewById2, i, -3, -3, -3);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void onResume() {
        super.onResume();
        h.k().j().addRecordStatsChangeListener(this);
        this.ay = System.currentTimeMillis();
        if (this.as) {
            this.am.d();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onStop() {
        super.onStop();
        HashMap hashMap = new HashMap();
        hashMap.put("time", String.valueOf(System.currentTimeMillis() - this.ay));
        hashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.ay));
        hashMap.put("room_orientation", B() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.log.h.a().a("transverse_screen_duration", hashMap, new Object[]{new s().b("live").f("other").a("live_detail"), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void onDestroy() {
        super.onDestroy();
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow() == null || !ac()) {
            return;
        }
        ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.aq.getM());
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void onPause() {
        super.onPause();
        h.k().j().removeRecordStatsChangeListener(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void l() {
        super.l();
        this.as = true;
        this.am.d();
        com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
    }

    private void a(View view, int i, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        int a = an.a(i2);
        if (ZeusTransformUtils.instanceOf(view.getParent(), RelativeLayout.class)) {
            if (ZeusTransformUtils.instanceOf(view.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
                layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            } else {
                layoutParams = new RelativeLayout.LayoutParams(view.getLayoutParams());
            }
            layoutParams.addRule(5, 0);
            layoutParams.addRule(18, 0);
            layoutParams.addRule(3, i);
            layoutParams.addRule(11);
            layoutParams.addRule(21);
            layoutParams.rightMargin = a;
            layoutParams.topMargin = an.a(4.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    private void X() {
        if (getView() == null) {
            return;
        }
        View findViewById = getView().findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv"));
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.leftToLeft = -1;
        layoutParams.rightToRight = ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner");
        findViewById.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        super.a(dVar);
        if (!S() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_is_media_replay_playing")) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            this.am.a(booleanValue);
            if (booleanValue) {
                this.am.d();
            } else {
                this.am.f();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void A() {
        super.A();
        this.am = new LandscapeVisibilityControllerWidget(getView());
        this.C.a(this.am);
        this.C.a(((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getLandscapePublicScreenService());
        Y();
        this.al = (LandscapeTopToolbarWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container"), LandscapeTopToolbarWidget.class, false), LandscapeTopToolbarWidget.class, "com.byted.broadcast.lite");
        if (this.e != null && !this.e.isMediaRoom() && !this.e.isHideOnlineCount()) {
            t.a(this.C, ZeusTransformUtils.mapRes(R.id.landscape_rank_info_container, "id", "landscape_rank_info_container"), 5);
        }
        if (getView() != null && com.bytedance.android.livesdk.utils.b.a.a(false)) {
            a(getView().findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_banner_container, "id", "landscape_top_banner_container")), ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container"), 14);
            UIUtils.updateLayoutMargin(getView().findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), an.a(4.0f), -3, -3, -3);
            X();
        }
        if (!this.e.isMediaRoom()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner"), TopRightBannerWidget.class);
        }
        if (Z()) {
            this.av = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner"));
            this.aw = (TextView) ZeusTransformUtils.preCheckCast(this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
            this.I = (ActivityTopRightBannerWidget) ZeusTransformUtils.preCheckCast(this.C.a(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner"), ActivityTopRightBannerWidget.class, false, new View[]{this.aw}), ActivityTopRightBannerWidget.class, "com.byted.broadcast.lite");
            if (this.e.isMediaRoom() && !com.bytedance.android.livesdk.utils.b.a.a(false)) {
                if (com.bytedance.android.livesdk.utils.b.b.a()) {
                    UIUtils.updateLayoutMargin(this.av, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 80.0f), -3, -3);
                    if (u.a()) {
                        UIUtils.updateLayoutMargin(this.aw, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 80.0f), -3, -3);
                    }
                } else {
                    UIUtils.updateLayoutMargin(this.av, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 92.0f), -3, -3);
                    if (u.a()) {
                        UIUtils.updateLayoutMargin(this.aw, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 92.0f), -3, -3);
                    }
                }
            }
        } else {
            View findViewById = this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner"));
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        }
        BrightnessView brightnessView = (BrightnessView) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.brightness_view, "id", "brightness_view")), BrightnessView.class, "com.byted.broadcast.lite");
        brightnessView.a(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow());
        this.ap = new LandscapeBrightnessVolumeWidget(brightnessView, (VolumeView) ZeusTransformUtils.preCheckCast(getView().findViewById(ZeusTransformUtils.mapRes(R.id.volume_view, "id", "volume_view")), VolumeView.class, "com.byted.broadcast.lite"));
        this.C.a(this.ap);
        a(this.az);
        a(this.aA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!(i == 25 || i == 24)) {
            return false;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.TobGoldBoxHelper.a(0, i, keyEvent));
        return true;
    }

    private void Y() {
        ViewGroup viewGroup;
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_right_indicator_container, "id", "landscape_bottom_right_indicator_container")), ViewGroup.class, "com.byted.broadcast.lite");
        } else {
            viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.top_indicator_container, "id", "top_indicator_container")), ViewGroup.class, "com.byted.broadcast.lite");
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.C.a(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container, "id", "short_term_indicator_container"), LandscapeShortTermIndicatorWidget.class, false);
        } else {
            this.C.a(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new"), NewLandscapeShortTermWidget.class, false);
        }
        if (!com.bytedance.android.live.core.setting.n.a() || viewGroup == null) {
            return;
        }
        STIDebugHelper.a(this.z, viewGroup, this, (RelativeLayout) ZeusTransformUtils.preCheckCast(this.ak.getRootView().findViewById(ZeusTransformUtils.mapRes(R.id.interaction_layout, "id", "interaction_layout")), RelativeLayout.class, "com.byted.broadcast.lite"));
    }

    private boolean Z() {
        return (this.e == null || this.e.mRoomAuthStatus == null || this.e.mRoomAuthStatus.enableBanner == 2) ? false : true;
    }

    private void aa() {
        bj bjVar = new bj();
        if (com.bytedance.android.livesdk.utils.b.b.a(false, this.e.isMediaRoom())) {
            bjVar.a(0);
        } else {
            bjVar.a((int) ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_obs_new_land_action_message_bottom_margin, "dimen", "ttlive_obs_new_land_action_message_bottom_margin")));
        }
        if (this.y != null) {
            this.y.a("cmd_normal_gift_layout_bottom_margin_update", bjVar);
        }
        bj bjVar2 = new bj();
        bjVar2.a((int) ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_obs_land_action_enter_widget_bottom_margin, "dimen", "ttlive_obs_land_action_enter_widget_bottom_margin")));
        if (this.y != null) {
            this.y.a("cmd_enter_widget_layout_change", bjVar2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void a(View view, Bundle bundle) {
        super.a(view, bundle);
        if (!this.e.isMediaRoom()) {
            UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), -an.a(12.0f), -3, -3, -3);
            this.T = new LiveRecordWidget(false);
            this.C.a(ZeusTransformUtils.mapRes(R.id.action_message_container, "id", "action_message_container"), new ActionMessageWidget());
            if (this.e != null && this.e.isD3Room()) {
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                    this.C.a(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container"), BottomRightBannerContainerWidget.class, false);
                } else {
                    this.C.a(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container"), BottomRightBannerWidget.class, false);
                }
            }
            if (this.e.mRoomAuthStatus != null && this.e.mRoomAuthStatus.enableBanner != 2) {
                UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container")), 0);
            } else {
                UIUtils.setViewVisibility(view.findViewById(ZeusTransformUtils.mapRes(R.id.left_bottom_banner_container, "id", "left_bottom_banner_container")), 8);
            }
            this.C.a(ZeusTransformUtils.mapRes(R.id.record_bottom_bar_view_container, "id", "record_bottom_bar_view_container"), this.T);
            L();
            this.C.a(ZeusTransformUtils.mapRes(R.id.obs_barrage_layout, "id", "obs_barrage_layout"), ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).provideLandscapeGiftBarrageWidget());
            if (!com.bytedance.android.livesdk.utils.b.a.a(false)) {
                UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_banner_container, "id", "landscape_top_banner_container")), -3, 0, -3, -3);
                if (com.bytedance.android.livesdk.utils.b.b.a()) {
                    UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_right_banner_container, "id", "top_right_banner_container")), -3, an.a(15.0f), -3, -3);
                    if (u.a()) {
                        UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), -3, an.a(15.0f), -3, -3);
                    }
                } else {
                    UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), -3, an.a(8.0f), -3, -3);
                    if (u.a()) {
                        UIUtils.updateLayoutMargin(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), -3, an.a(8.0f), -3, -3);
                    }
                }
            }
            if (T() == LiveMode.THIRD_PARTY) {
                this.a = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkControlWidget(new BaseLinkControlWidget.a() { // from class: com.bytedance.android.livesdk.chatroom.g_.b.2
                    public Widget a(int i) {
                        if (i != 1) {
                            if (i == 2) {
                                BaseLinkWidget createLinkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkCrossRoomWidget(b.this.b);
                                b.this.C.a(ZeusTransformUtils.mapRes(R.id.pk_container, "id", "pk_container"), createLinkCrossRoomWidget, false);
                                return createLinkCrossRoomWidget;
                            }
                            if (i == 4) {
                                LiveWidget createLinkInRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createLinkInRoomWidget();
                                b.this.C.a(ZeusTransformUtils.mapRes(R.id.inroom_pk_container, "id", "inroom_pk_container"), createLinkInRoomWidget, false);
                                return createLinkInRoomWidget;
                            }
                        } else if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            LiveWidget createInteractAudienceGuestWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).createInteractAudienceGuestWidget();
                            b.this.C.a(ZeusTransformUtils.mapRes(R.id.normal_interact_window_container, "id", "normal_interact_window_container"), createInteractAudienceGuestWidget, false);
                            return createInteractAudienceGuestWidget;
                        }
                        return null;
                    }

                    public void a(Widget widget) {
                        b.this.C.b(widget);
                    }

                    public e a() {
                        return b.this.b;
                    }
                }, (ViewGroup) ZeusTransformUtils.preCheckCast(this.ak.findViewById(ZeusTransformUtils.mapRes(R.id.parent_view, "id", "parent_view")), ViewGroup.class, "com.byted.broadcast.lite"), false);
                this.C.a(ZeusTransformUtils.mapRes(R.id.interact_debug_info_container, "id", "interact_debug_info_container"), this.a);
            }
        }
        if (com.bytedance.android.livesdk.utils.b.b.a()) {
            return;
        }
        this.an = new LandscapePositionSizeControllerWidget(getView());
        this.C.a(this.an);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("AbsInteractionFragment", String.format("Landscape onTouch, event={%f, %f}, action=%d", Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Integer.valueOf(motionEvent.getAction())));
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.hide_view_button, "id", "hide_view_button")) {
            if (!this.as) {
                return false;
            }
            motionEvent.getAction();
        } else if (view.getId() == ZeusTransformUtils.mapRes(R.id.top_mask_layout, "id", "top_mask_layout")) {
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public boolean b(MotionEvent motionEvent) {
        this.am.c();
        this.am.d();
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void c(MotionEvent motionEvent) {
        this.am.d();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.lock, "id", "lock")) {
            ab();
        }
    }

    private void ab() {
        this.at.setSelected(!r0.isSelected());
        this.am.b(this.at.isSelected());
        if (!this.e.isMediaRoom()) {
            this.am.e();
        }
        LandscapeBrightnessVolumeWidget landscapeBrightnessVolumeWidget = this.ap;
        if (landscapeBrightnessVolumeWidget != null) {
            landscapeBrightnessVolumeWidget.a(!this.at.isSelected());
        }
        h(this.at.isSelected());
    }

    public void onChange(ILiveRecordService.RecordStatus recordStatus) {
        if (recordStatus == ILiveRecordService.RecordStatus.READY) {
            this.am.c(false);
        } else if (recordStatus == ILiveRecordService.RecordStatus.RECORDING) {
            this.am.c(true);
            if (getView() != null && !B()) {
                UIUtils.updateLayoutMargin(getView().findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container")), -3, -3, an.a(64.0f), -3);
            }
        } else if (recordStatus == ILiveRecordService.RecordStatus.FINISH && getView() != null && !B()) {
            UIUtils.updateLayoutMargin(getView().findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container")), -3, -3, an.a(14.0f), -3);
        }
        if (recordStatus == ILiveRecordService.RecordStatus.READY || recordStatus == ILiveRecordService.RecordStatus.RECORDING) {
            this.am.f();
            this.am.a(false);
        } else {
            this.am.a(true);
            this.am.d();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.g_.a, com.bytedance.android.livesdk.chatroom.ui.a
    public void b(View view) {
        super.b(view);
        this.au = view.findViewById(ZeusTransformUtils.mapRes(R.id.live_media_container, "id", "live_media_container"));
        view.findViewById(ZeusTransformUtils.mapRes(R.id.top_mask, "id", "top_mask")).setVisibility(0);
        this.y.a("data_is_media_replay_playing", this);
    }

    void c(View view) {
        if (this.y == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        h.k().e().a(this.y, arrayList);
        int a = an.a(8.0f);
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0 || ((ToolbarButton) ZeusTransformUtils.preCheckCast(arrayList.get(size), ToolbarButton.class, "com.byted.broadcast.lite")) == ToolbarButton.RECORD) {
                break;
            } else {
                a += an.a(44.0f);
            }
        }
        int a2 = a - an.a(43.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.rightMargin = a2;
        view.setLayoutParams(layoutParams);
    }

    private void h(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("lock_type", z ? "lock" : "unlock");
        hashMap.put("room_orientation", B() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        com.bytedance.android.livesdk.log.h.a().a("landscape_screen_lock_click", hashMap, new Object[]{new s().b("live").f("other").a("live_detail"), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public com.bytedance.android.live.core.utils.a.d<LandscapeSpiltManager> C() {
        return this.ao;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(RoomTopRightBannerEvent roomTopRightBannerEvent) {
        super.a(roomTopRightBannerEvent);
        if (this.I != null) {
            u.a(roomTopRightBannerEvent, (View) this.I.containerView, this.aw, false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public void a(RoomBannerBarEvent roomBannerBarEvent) {
        super.a(roomBannerBarEvent);
        u.a(roomBannerBarEvent, this.aw);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.a
    public GameAbsInteractionDelegate D() {
        GameLandscapeInteractionDelegate gameLandscapeInteractionDelegate = this.ar;
        if (gameLandscapeInteractionDelegate != null) {
            gameLandscapeInteractionDelegate.b();
        }
        GameLandscapeInteractionDelegate gameLandscapeInteractionDelegate2 = new GameLandscapeInteractionDelegate(this.z, this.y, this.aB);
        this.ar = gameLandscapeInteractionDelegate2;
        return gameLandscapeInteractionDelegate2;
    }

    public void a(LandscapeSpiltAreaShowEvent landscapeSpiltAreaShowEvent) {
        if (ac()) {
            this.aq.a(landscapeSpiltAreaShowEvent);
        }
    }

    public void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        if (ac()) {
            this.aq.a(landscapeRootViewChangeEvent);
        }
    }

    private boolean ac() {
        if (this.aq != null) {
            return true;
        }
        if (this.ak == null || this.y == null || this.z == null) {
            return false;
        }
        this.aq = new LandscapeRootViewChangeManager(this.ak, this.y, this.z);
        return true;
    }

    private void ad() {
        View view;
        if (ac()) {
            this.aq.a(this.ak);
            this.aq.b();
        } else {
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || !com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || (view = this.ak) == null) {
                return;
            }
            UIUtils.updateLayoutMargin(view, UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3, -3, -3);
            g(-UIUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        }
    }
}
