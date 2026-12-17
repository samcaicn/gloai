package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.merge;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewCallback;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.LiveGiftBottomWidgetV1;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.LiveGiftTopTabStyleWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftBottomWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftFirstChargeWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListLandscapeStyleWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftListVerticalWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.LiveGiftTopConfigurationStyleWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveBaseGiftPanelResInterpolator;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.ui.honor.LiveGiftHonorLevelWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.model.LiveHonorLevelSettings;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001-B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\u0012\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\nH\u0016J\u001f\u0010\"\u001a\u00020\u001a2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u001f\u0010'\u001a\u00020\u001a2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\b\u0010(\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u001aH\u0002J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/merge/LiveBaseGiftPanelWidgetMerge;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "LANDSCAPE_GIFT_PANEL_NEW_STYLE", "", "LANDSCAPE_GIFT_PANEL_WIDTH_DP", "giftEmptyView", "Landroid/view/View;", "giftHonorProgressContainer", "giftPanelView", "giftTopDetailContainer", "Landroid/widget/FrameLayout;", "giftVipProgressContainer", "receiverViewContainer", "topViewContainer", "topViewControllerMap", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/merge/LiveBaseGiftPanelWidgetMerge$TopViewAttachInfo;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "getLayoutId", "handleState", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "handleStateChange", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "loadTopViewController", "onClick", v.a, "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "prepareLoadChildWidget", "unloadTopViewController", "updateGiftTopView", "pageType", "TopViewAttachInfo", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBaseGiftPanelWidgetMerge extends LiveRecyclableWidget implements View.OnClickListener {
    private final int a;
    private final int b;
    private FrameLayout c;
    private FrameLayout d;
    private View e;
    private View f;
    private View g;
    private View h;
    private View i;
    private final Map<PanelTopViewController<?>, a> j;
    private final r k;

    /* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
            LiveBaseGiftPanelWidgetMerge.this.a(eVar);
        }
    }

    /* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Observer<GiftStateMachineConfig.g> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveBaseGiftPanelWidgetMerge.a(LiveBaseGiftPanelWidgetMerge.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    public LiveBaseGiftPanelWidgetMerge(r rVar) {
        l.d(rVar, "viewModel");
        this.k = rVar;
        this.a = an.a(490.0f);
        this.b = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_base_panel_gradient_new, "drawable", "ttlive_bg_base_panel_gradient_new");
        this.j = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LiveBaseGiftPanelWidgetMerge liveBaseGiftPanelWidgetMerge, GiftStateMachineConfig.g gVar) {
        liveBaseGiftPanelWidgetMerge.a((GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        ILiveBaseGiftPanelResInterpolator iLiveBaseGiftPanelResInterpolator = (ILiveBaseGiftPanelResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveBaseGiftPanelResInterpolator.class), ILiveBaseGiftPanelResInterpolator.class, "com.byted.broadcast.lite");
        this.c = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(iLiveBaseGiftPanelResInterpolator.j()), FrameLayout.class, "com.byted.broadcast.lite");
        this.d = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(iLiveBaseGiftPanelResInterpolator.f()), FrameLayout.class, "com.byted.broadcast.lite");
        this.f = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.e());
        this.g = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.g());
        this.h = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.m());
        this.e = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.l());
        this.i = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.n());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ff, code lost:
    
        r14 = r0.a((r22 & 1) != 0 ? r0.openDialog : java.lang.System.currentTimeMillis(), (r22 & 2) != 0 ? r0.giftPreview : 0, (r22 & 4) != 0 ? r0.giftDoubleClick : 0, (r22 & 8) != 0 ? r0.sendGift : 0, (r22 & 16) != 0 ? r0.giftShow : 0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.merge.LiveBaseGiftPanelWidgetMerge.b(java.lang.Object[]):void");
    }

    /* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        public static final c a = new c();

        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
    }

    private final void b() {
        Widget widget;
        LiveRecyclableWidget liveRecyclableWidget;
        Widget widget2;
        f user;
        View view;
        q<LiveGiftComboWidget> r;
        enableSubWidgetManager();
        IGiftDialogUIStrategy iGiftDialogUIStrategy = (IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite");
        ILiveBaseGiftPanelResInterpolator iLiveBaseGiftPanelResInterpolator = (ILiveBaseGiftPanelResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveBaseGiftPanelResInterpolator.class), ILiveBaseGiftPanelResInterpolator.class, "com.byted.broadcast.lite");
        Context context = this.context;
        l.b(context, "context");
        Resources resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite");
        l.b(resources, "context.resources");
        boolean z = resources.getConfiguration().orientation == 2;
        h hVar = this.subWidgetManager;
        int a2 = iLiveBaseGiftPanelResInterpolator.a();
        int a3 = iGiftDialogUIStrategy.a();
        if (a3 == 0) {
            widget = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftTopConfigurationStyleWidget(this.k), Widget.class, "com.byted.broadcast.lite");
        } else if (a3 == 1) {
            widget = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftTopTabStyleWidget(this.k), Widget.class, "com.byted.broadcast.lite");
        } else {
            widget = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftTopConfigurationStyleWidget(this.k), Widget.class, "com.byted.broadcast.lite");
        }
        hVar.a(a2, widget);
        View findViewById = this.contentView.findViewById(iLiveBaseGiftPanelResInterpolator.a());
        if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        if (!z) {
            this.subWidgetManager.a(iLiveBaseGiftPanelResInterpolator.o(), (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftFusionWidget(this.k), Widget.class, "com.byted.broadcast.lite"));
        }
        h hVar2 = this.subWidgetManager;
        int c2 = iLiveBaseGiftPanelResInterpolator.c();
        int b2 = iGiftDialogUIStrategy.b();
        if (b2 == 0) {
            liveRecyclableWidget = (LiveRecyclableWidget) ZeusTransformUtils.preCheckCast(new LiveGiftListLandscapeStyleWidget(this.k), LiveRecyclableWidget.class, "com.byted.broadcast.lite");
        } else if (b2 == 1) {
            liveRecyclableWidget = (LiveRecyclableWidget) ZeusTransformUtils.preCheckCast(new LiveGiftListVerticalWidget(this.k), LiveRecyclableWidget.class, "com.byted.broadcast.lite");
        } else {
            liveRecyclableWidget = (LiveRecyclableWidget) ZeusTransformUtils.preCheckCast(new LiveGiftListLandscapeStyleWidget(this.k), LiveRecyclableWidget.class, "com.byted.broadcast.lite");
        }
        hVar2.a(c2, (Widget) ZeusTransformUtils.preCheckCast(liveRecyclableWidget, Widget.class, "com.byted.broadcast.lite"));
        if (iLiveBaseGiftPanelResInterpolator.b() != 0) {
            h hVar3 = this.subWidgetManager;
            int b3 = iLiveBaseGiftPanelResInterpolator.b();
            GiftContext a4 = com.bytedance.android.livesdk.gift.util.a.a();
            hVar3.a(b3, (Widget) ZeusTransformUtils.preCheckCast((a4 == null || (r = a4.r()) == null) ? null : (LiveGiftComboWidget) ZeusTransformUtils.preCheckCast(r.c(), LiveGiftComboWidget.class, "com.byted.broadcast.lite"), Widget.class, "com.byted.broadcast.lite"));
        }
        h hVar4 = this.subWidgetManager;
        int d2 = iLiveBaseGiftPanelResInterpolator.d();
        int c3 = iGiftDialogUIStrategy.c();
        if (c3 == 0) {
            widget2 = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftBottomWidget(this.k), Widget.class, "com.byted.broadcast.lite");
        } else if (c3 == 1) {
            widget2 = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftBottomWidgetV1(this.k), Widget.class, "com.byted.broadcast.lite");
        } else {
            widget2 = (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftBottomWidget(this.k), Widget.class, "com.byted.broadcast.lite");
        }
        hVar4.a(d2, widget2);
        if (iGiftDialogUIStrategy.d() == 1 && iLiveBaseGiftPanelResInterpolator.k() != 0) {
            this.subWidgetManager.a(iLiveBaseGiftPanelResInterpolator.k(), (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftFirstChargeWidget(this.k), Widget.class, "com.byted.broadcast.lite"));
        }
        if (iGiftDialogUIStrategy.e() && iLiveBaseGiftPanelResInterpolator.e() != 0) {
            this.subWidgetManager.a(iLiveBaseGiftPanelResInterpolator.e(), (Widget) ZeusTransformUtils.preCheckCast(new LiveGiftHonorLevelWidget(this.k), Widget.class, "com.byted.broadcast.lite"));
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null && user.d() && (view = this.f) != null) {
                view.setVisibility(0);
            }
        }
        if (iGiftDialogUIStrategy.b() != 1 && iGiftDialogUIStrategy.f() && iLiveBaseGiftPanelResInterpolator.h() != 0) {
            h hVar5 = this.subWidgetManager;
            int h = iLiveBaseGiftPanelResInterpolator.h();
            IService a5 = com.bytedance.android.live.m.e.a(IRechargeService.class);
            l.b(a5, "ServiceManager.getServic…hargeService::class.java)");
            hVar5.a(h, (Widget) ZeusTransformUtils.preCheckCast(((IRechargeService) ZeusTransformUtils.preCheckCast(a5, IRechargeService.class, "com.byted.broadcast.lite")).getCashExchangeWidget(), Widget.class, "com.byted.broadcast.lite"));
        }
        if (!iGiftDialogUIStrategy.h() || iLiveBaseGiftPanelResInterpolator.h() == 0) {
            return;
        }
        h hVar6 = this.subWidgetManager;
        int h2 = iLiveBaseGiftPanelResInterpolator.h();
        IService a6 = com.bytedance.android.live.m.e.a(IRechargeService.class);
        l.b(a6, "ServiceManager.getServic…hargeService::class.java)");
        hVar6.a(h2, (Widget) ZeusTransformUtils.preCheckCast(((IRechargeService) ZeusTransformUtils.preCheckCast(a6, IRechargeService.class, "com.byted.broadcast.lite")).getDiamondExchangeWidget(), Widget.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        View view;
        GiftPage h;
        a((eVar == null || (h = eVar.h()) == null) ? 1 : h.pageType);
        if (eVar == null || eVar.a() != 4) {
            return;
        }
        View view2 = this.h;
        int height = view2 != null ? view2.getHeight() : an.a(342.0f);
        int i = 0;
        if (this.k.q() && (view = this.e) != null) {
            i = view.getHeight();
        }
        this.dataCenter.a("cmd_gift_dialog_switch", new o(height + i, true));
    }

    private final void a(GiftStateMachineConfig.g gVar) {
        View view;
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.e.b.class)) {
            a(com.bytedance.android.livesdk.gift.util.f.c());
            View view2 = this.h;
            int height = view2 != null ? view2.getHeight() : an.a(342.0f);
            int i = 0;
            if (this.k.q() && (view = this.e) != null) {
                i = view.getHeight();
            }
            this.dataCenter.a("cmd_gift_dialog_switch", new o(height + i, true));
            return;
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.g.class)) {
            a(com.bytedance.android.livesdk.gift.util.f.c());
        } else if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.h.a.class)) {
            a(((GiftStateMachineConfig.h.a) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.h.a.class, "com.byted.broadcast.lite")).getA());
        }
    }

    private final void a(int i) {
        f user;
        if (i == 6) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
                return;
            }
            return;
        }
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService != null && (user = iUserService.user()) != null && user.d()) {
            SettingKey<LiveHonorLevelSettings> settingKey = LiveSettingKeys.LIVE_HONOR_LEVEL_SETTINGS_SETTING_KEY;
            l.b(settingKey, "LiveSettingKeys.LIVE_HON…EVEL_SETTINGS_SETTING_KEY");
            LiveHonorLevelSettings liveHonorLevelSettings = (LiveHonorLevelSettings) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveHonorLevelSettings.class, "com.byted.broadcast.lite");
            if (liveHonorLevelSettings != null && liveHonorLevelSettings.mShowLevelPanel) {
                View view3 = this.g;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.f;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                FrameLayout frameLayout2 = this.d;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                    return;
                }
                return;
            }
        }
        View view5 = this.g;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.f;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.d;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(8);
        }
    }

    public void a_() {
        this.k.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.gift.util.a.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        d();
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    public int getLayoutId() {
        return ((ILiveBaseGiftPanelResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveBaseGiftPanelResInterpolator.class), ILiveBaseGiftPanelResInterpolator.class, "com.byted.broadcast.lite")).i();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == null || v.getId() != ((ILiveBaseGiftPanelResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveBaseGiftPanelResInterpolator.class), ILiveBaseGiftPanelResInterpolator.class, "com.byted.broadcast.lite")).j()) {
            return;
        }
        FrameLayout frameLayout = this.c;
        if ((frameLayout != null ? frameLayout.getFocusedChild() : null) == null) {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/merge/LiveBaseGiftPanelWidgetMerge$TopViewAttachInfo;", "", "controllerDisposable", "Lio/reactivex/disposables/Disposable;", "currentTopView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "(Lio/reactivex/disposables/Disposable;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;)V", "getControllerDisposable", "()Lio/reactivex/disposables/Disposable;", "setControllerDisposable", "(Lio/reactivex/disposables/Disposable;)V", "getCurrentTopView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "setCurrentTopView", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;)V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private Disposable a;
        private PanelTopView b;

        public a(Disposable disposable, PanelTopView panelTopView) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            l.d(disposable2, "controllerDisposable");
            this.a = disposable2;
            this.b = panelTopView;
        }

        /* renamed from: a, reason: from getter */
        public final Disposable getA() {
            return this.a;
        }

        public final void a(Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            l.d(disposable2, "<set-?>");
            this.a = disposable2;
        }

        public final void a(PanelTopView panelTopView) {
            this.b = panelTopView;
        }

        /* renamed from: b, reason: from getter */
        public final PanelTopView getB() {
            return this.b;
        }
    }

    private final void c() {
        Map<GiftPluginType, IGiftPlugin> e2;
        Collection<IGiftPlugin> values;
        IGiftInternalService b2 = com.bytedance.android.livesdk.gift.util.a.b();
        if (b2 == null || (e2 = b2.e()) == null || (values = e2.values()) == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PanelTopViewController<?> c2 = ((IGiftPlugin) ZeusTransformUtils.preCheckCast(it.next(), IGiftPlugin.class, "com.byted.broadcast.lite")).c();
            if (c2 != null && !this.j.containsKey(c2)) {
                Disposable disposed = Disposables.disposed();
                l.b(disposed, "Disposables.disposed()");
                a aVar = new a(disposed, null);
                aVar.a(c2.a((IPanelTopViewService) ZeusTransformUtils.preCheckCast(new b(aVar, this), IPanelTopViewService.class, "com.byted.broadcast.lite")));
                this.j.put(c2, aVar);
            }
        }
    }

    /* compiled from: LiveBaseGiftPanelWidgetMerge.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\n¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/merge/LiveBaseGiftPanelWidgetMerge$loadTopViewController$1$1", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/IPanelTopViewService;", "isAdded", "", "()Z", "add", "", "topView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopView;", "remove", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IPanelTopViewService {
        final /* synthetic */ a a;
        final /* synthetic */ LiveBaseGiftPanelWidgetMerge b;

        b(a aVar, LiveBaseGiftPanelWidgetMerge liveBaseGiftPanelWidgetMerge) {
            this.a = aVar;
            this.b = liveBaseGiftPanelWidgetMerge;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService
        public void a(PanelTopView panelTopView) {
            l.d(panelTopView, "topView");
            FrameLayout frameLayout = this.b.c;
            if (a() || frameLayout == null) {
                return;
            }
            View view = panelTopView.getView();
            if (!l.a(view.getParent(), frameLayout)) {
                ViewParent parent = view.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                frameLayout.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(panelTopView.getLayoutParams(), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            this.a.a(panelTopView);
            IPanelTopViewCallback callback = panelTopView.getCallback();
            if (callback != null) {
                callback.g();
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService
        public boolean a() {
            return this.a.getB() != null;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.topview.IPanelTopViewService
        public void b() {
            PanelTopView b = this.a.getB();
            if (b != null) {
                FrameLayout frameLayout = this.b.c;
                if (frameLayout != null) {
                    frameLayout.removeView(b.getView());
                }
                this.a.a((PanelTopView) ZeusTransformUtils.preCheckCast((Object) null, PanelTopView.class, "com.byted.broadcast.lite"));
                IPanelTopViewCallback callback = b.getCallback();
                if (callback != null) {
                    callback.h();
                }
            }
        }
    }

    private final void d() {
        IPanelTopViewCallback callback;
        IPanelTopViewCallback callback2;
        Map<PanelTopViewController<?>, a> map = this.j;
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(map.size()), Collection.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<PanelTopViewController<?>, a>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            collection.add((a) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), a.class, "com.byted.broadcast.lite"));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, "com.byted.broadcast.lite");
            aVar.getA().dispose();
            PanelTopView b2 = aVar.getB();
            if (b2 != null && (callback2 = b2.getCallback()) != null) {
                callback2.h();
            }
            PanelTopView b3 = aVar.getB();
            if (b3 != null && (callback = b3.getCallback()) != null) {
                callback.i();
            }
            aVar.a((PanelTopView) ZeusTransformUtils.preCheckCast((Object) null, PanelTopView.class, "com.byted.broadcast.lite"));
        }
        this.j.clear();
    }
}
