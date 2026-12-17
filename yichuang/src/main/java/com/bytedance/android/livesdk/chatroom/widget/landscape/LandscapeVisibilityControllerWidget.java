package com.bytedance.android.livesdk.chatroom.widget.landscape;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.jsbridge.event.WebDialogShowEvent;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.barrage.IBarrageService;
import com.bytedance.android.livesdk.chatroom.event.LandscapeRootViewChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.an;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.ui.event.LandscapeSideDialogOnDismissEvent;
import com.bytedance.android.livesdk.chatroom.utils.u;
import com.bytedance.android.livesdk.chatroom.view.MonitorFrameLayout;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.LandscapeVisibilityCommand;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.SetsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeVisibilityControllerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001tB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00132\u0006\u00102\u001a\u000203H\u0002J\u0018\u00104\u001a\u0002002\u0006\u00101\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0013H\u0002J\u0018\u00106\u001a\u0002002\u0006\u00101\u001a\u00020\u00132\u0006\u00102\u001a\u000203H\u0002J\u001a\u00107\u001a\u0002002\u0006\u00101\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u000203H\u0002J\b\u00108\u001a\u00020\u0013H\u0002J\u001c\u00109\u001a\u0002002\b\b\u0002\u00102\u001a\u0002032\b\b\u0002\u0010:\u001a\u00020\u0013H\u0002J\u001a\u0010;\u001a\u0002002\b\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\tH\u0002J\b\u0010=\u001a\u000200H\u0002J\b\u0010>\u001a\u00020\u0013H\u0002J\b\u0010?\u001a\u00020\u0013H\u0002J\u0012\u0010@\u001a\u0002002\b\u0010A\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010B\u001a\u0002002\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u0010\u0010B\u001a\u0002002\u0006\u0010E\u001a\u00020FH\u0002J\u0012\u0010B\u001a\u0002002\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u000e\u0010B\u001a\u0002002\u0006\u0010E\u001a\u00020IJ\u0012\u0010B\u001a\u0002002\b\u0010J\u001a\u0004\u0018\u00010KH\u0002J\u0012\u0010B\u001a\u0002002\b\u0010L\u001a\u0004\u0018\u00010MH\u0002J\u0012\u0010B\u001a\u0002002\b\u0010E\u001a\u0004\u0018\u00010NH\u0002J\u001f\u0010O\u001a\u0002002\u0010\u0010P\u001a\f\u0012\u0006\b\u0001\u0012\u00020R\u0018\u00010QH\u0016¢\u0006\u0002\u0010SJ\u001f\u0010T\u001a\u0002002\u0010\u0010P\u001a\f\u0012\u0006\b\u0001\u0012\u00020R\u0018\u00010QH\u0016¢\u0006\u0002\u0010SJ\b\u0010U\u001a\u000200H\u0016J\b\u0010V\u001a\u000200H\u0016J,\u0010W\u001a\u000200\"\u0004\b\u0000\u0010X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u0002HX0Z2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u0002HX\u0018\u00010\\H\u0003J\u0006\u0010]\u001a\u000200J\u001a\u0010^\u001a\u0002002\u0006\u0010_\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u000203H\u0002J\u001a\u0010`\u001a\u0002002\u0006\u0010_\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u000203H\u0002J\u001a\u0010a\u001a\u0002002\u0006\u0010:\u001a\u00020\t2\b\b\u0002\u00102\u001a\u000203H\u0002J\u001a\u0010b\u001a\u0002002\u0006\u0010_\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u000203H\u0007J\b\u0010c\u001a\u000200H\u0002J\u0006\u0010d\u001a\u000200J\u0006\u0010e\u001a\u000200J\u0006\u0010f\u001a\u000200J\u0010\u0010g\u001a\u0002002\u0006\u0010h\u001a\u00020\u0013H\u0002J\u001a\u0010i\u001a\u0002002\b\u0010j\u001a\u0004\u0018\u00010\u00052\u0006\u0010k\u001a\u00020\tH\u0002J\u0010\u0010l\u001a\u0002002\u0006\u0010:\u001a\u00020\tH\u0002J\b\u0010m\u001a\u000200H\u0002J\b\u0010n\u001a\u000200H\u0002J\u0010\u0010o\u001a\u0002002\u0006\u0010:\u001a\u00020\tH\u0002J\u0010\u0010p\u001a\u0002002\u0006\u0010:\u001a\u00020\tH\u0002J\u0010\u0010q\u001a\u0002002\u0006\u0010r\u001a\u00020\u0013H\u0002J\u0018\u0010s\u001a\u0002002\u0006\u0010:\u001a\u00020\t2\u0006\u00102\u001a\u000203H\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapeVisibilityControllerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "rootView", "Landroid/view/View;", "(Landroid/view/View;)V", "ALWAYS_HIDE_VIEW_IDS", "", "", "BOTTOM_VIEW_IDS", "", "HIDE_VIEW_IDS", "TOP_VIEW_IDS", "alwaysHideViews", "", "bottomHideViews", "Landroid/util/SparseArray;", "canStartHideViewTask", "", "getCanStartHideViewTask", "()Z", "setCanStartHideViewTask", "(Z)V", "hideButtonViews", "hideViewObservable", "Lio/reactivex/Observable;", "", "hideViewSubscribe", "Lio/reactivex/disposables/Disposable;", "hideViews", "interactionVisible", "isAnchor", "isBannerGone", "value", "isLocked", "setLocked", "landscapeIndicatorContainer", "Landroid/view/ViewStub;", "lockTranslateXDistance", "", "lostHideViewTouchTime", "mediaVisible", "officialVisible", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "topHideViews", "animateBottomComponents", "", "hide", "config", "Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapeVisibilityControllerWidget$Config;", "animateLockView", "keepLock", "animatePublishScreenViews", "animateTopComponents", "enableActivityBanner", "handleBannerNameVisibility", "visibility", "handleFastGiftVisibility", "it", "initHideViewIdList", "isInRecordingWithClearScreenMode", "mediaHasNoBottom", "onChanged", "t", "onEvent", "webDialogShowEvent", "Lcom/bytedance/android/live/browser/jsbridge/event/WebDialogShowEvent;", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "recordClearScreenEvent", "Lcom/bytedance/android/livesdk/chatroom/event/RecordClearScreenEvent;", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "userProfileEvent", "Lcom/bytedance/android/livesdk/chatroom/event/UserProfileEvent;", "wannaSendGiftEvent", "Lcom/bytedance/android/livesdk/chatroom/event/WannaSendGiftEvent;", "Lcom/bytedance/android/livesdk/chatroom/ui/event/LandscapeSideDialogOnDismissEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPause", "onUnload", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "resetHideViewTask", "setInteractionVisibility", "visible", "setMediaInteractionVisibility", "setOfficialInteractionVisibility", "setVisibility", "showGiftAnimated", "startHideViewTask", "stopHideViewTask", "toggleInteractionVisibility", "translatePublicScreenInBubbleMode", "commentInputBarHide", "translateY", "view", "y", "updateCommentInputContainerVisibility", "updateLandscapeViews", "updateMessageContainerBottomMargin", "updateMessageContainerVisibility", "updateSpiltAreaVisibility", "updateSpiltCommentInputContainerVisibility", "isLock", "updateToolbarButtonVisibility", "Config", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeVisibilityControllerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private final Set<Integer> a;
    private final int[] b;
    private final int[] c;
    private final Set<Integer> d;
    private boolean e;
    private boolean f;
    private int g;
    private final List<View> h;
    private final List<View> i;
    private SparseArray<View> j;
    private SparseArray<View> k;
    private List<View> l;
    private Observable<Long> m;
    private Disposable n;
    private Room o;
    private ViewStub p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private float u;
    private final View v;

    public void a(Object[] objArr) {
    }

    public final void c(boolean z) {
        a(this, z, (Config) null, 2, (Object) null);
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<ToolbarLandscapeBlockEvent> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ToolbarLandscapeBlockEvent) ZeusTransformUtils.preCheckCast(obj, ToolbarLandscapeBlockEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
            LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = LandscapeVisibilityControllerWidget.this;
            l.b(toolbarLandscapeBlockEvent, "it");
            landscapeVisibilityControllerWidget.a(toolbarLandscapeBlockEvent);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/ui/event/LandscapeSideDialogOnDismissEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<LandscapeSideDialogOnDismissEvent> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LandscapeSideDialogOnDismissEvent) ZeusTransformUtils.preCheckCast(obj, LandscapeSideDialogOnDismissEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LandscapeSideDialogOnDismissEvent landscapeSideDialogOnDismissEvent) {
            LandscapeVisibilityControllerWidget.this.a(landscapeSideDialogOnDismissEvent);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/RecordClearScreenEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<an> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((an) ZeusTransformUtils.preCheckCast(obj, an.class, "com.byted.broadcast.lite"));
        }

        public final void a(an anVar) {
            LandscapeVisibilityControllerWidget.this.a(anVar);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/UserProfileEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<UserProfileEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((UserProfileEvent) ZeusTransformUtils.preCheckCast(obj, UserProfileEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(UserProfileEvent userProfileEvent) {
            LandscapeVisibilityControllerWidget.this.a(userProfileEvent);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/WannaSendGiftEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<bg> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((bg) ZeusTransformUtils.preCheckCast(obj, bg.class, "com.byted.broadcast.lite"));
        }

        public final void a(bg bgVar) {
            LandscapeVisibilityControllerWidget.this.a(bgVar);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/WebDialogShowEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<aa> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((aa) ZeusTransformUtils.preCheckCast(obj, aa.class, "com.byted.broadcast.lite"));
        }

        public final void a(aa aaVar) {
            LandscapeVisibilityControllerWidget.this.a(aaVar);
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<LandscapeRootViewChangeEvent> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LandscapeRootViewChangeEvent) ZeusTransformUtils.preCheckCast(obj, LandscapeRootViewChangeEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
            LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget = LandscapeVisibilityControllerWidget.this;
            l.b(landscapeRootViewChangeEvent, "it");
            landscapeVisibilityControllerWidget.a(landscapeRootViewChangeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Long> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LandscapeVisibilityControllerWidget.this.a(false, new Config(!r9.getT(), false, false, false, 14, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Throwable> {
        public static final j a = new j();

        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(th), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public LandscapeVisibilityControllerWidget(View view) {
        l.d(view, "rootView");
        this.v = view;
        this.a = SetsKt.mutableSetOf(new Integer[]{Integer.valueOf(ZeusTransformUtils.mapRes(R.id.live_decoration_container, "id", "live_decoration_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.guard_container, "id", "guard_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.room_push_layout, "id", "room_push_layout"))});
        this.b = new int[]{ZeusTransformUtils.mapRes(R.id.publish_video_container, "id", "publish_video_container"), ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner"), ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner"), ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv"), ZeusTransformUtils.mapRes(R.id.landscape_bottom_right_indicator_container, "id", "landscape_bottom_right_indicator_container"), ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new")};
        this.c = new int[]{ZeusTransformUtils.mapRes(R.id.landscape_bottom_mask, "id", "landscape_bottom_mask"), ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container"), ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container")};
        this.d = SetsKt.mutableSetOf(new Integer[]{Integer.valueOf(ZeusTransformUtils.mapRes(R.id.top_mask, "id", "top_mask")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.landscape_rank_info_container, "id", "landscape_rank_info_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.top_widget_container, "id", "top_widget_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.top_left_activity_banner_container, "id", "top_left_activity_banner_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.douyin_official_info_container, "id", "douyin_official_info_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.ll_landscape_rank_info_container, "id", "ll_landscape_rank_info_container")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), Integer.valueOf(ZeusTransformUtils.mapRes(R.id.live_scene_container, "id", "live_scene_container"))});
        this.e = true;
        this.f = true;
        this.h = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.i = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.j = new SparseArray<>();
        this.k = new SparseArray<>();
        this.l = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.s = true;
        this.u = 102.0f;
    }

    public final void a(boolean z) {
        this.s = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    public final void b(boolean z) {
        this.t = z;
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dv;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_LOCK_ENABLE");
        cVar.setValue(Boolean.valueOf(this.t));
        a(!z, new Config(false, true, false, false, 13, null));
    }

    public void b(Object[] objArr) {
        Room room;
        com.bytedance.ies.sdk.widgets.a b2;
        com.bytedance.ies.sdk.widgets.a b3;
        com.bytedance.ies.sdk.widgets.a b4;
        com.bytedance.ies.sdk.widgets.a a;
        com.bytedance.ies.sdk.widgets.a a2;
        com.bytedance.ies.sdk.widgets.a a3;
        com.bytedance.ies.sdk.widgets.a a4;
        com.bytedance.ies.sdk.widgets.a a5;
        com.bytedance.ies.sdk.widgets.a a6;
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.o = room;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        this.q = (aVar2 == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
        if (((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")) == null) {
            this.a.add(Integer.valueOf(ZeusTransformUtils.mapRes(R.id.landscape_mic_room_container, "id", "landscape_mic_room_container")));
        }
        Room room2 = this.o;
        if (room2 == null) {
            l.c("room");
        }
        if (room2.isMediaRoom()) {
            this.d.remove(Integer.valueOf(ZeusTransformUtils.mapRes(R.id.live_scene_container, "id", "live_scene_container")));
            this.a.add(Integer.valueOf(ZeusTransformUtils.mapRes(R.id.live_scene_container, "id", "live_scene_container")));
        }
        j();
        if (com.bytedance.android.livesdk.utils.b.b.a(this.q)) {
            b(0);
        } else {
            boolean z = this.q;
            Room room3 = this.o;
            if (room3 == null) {
                l.c("room");
            }
            if (com.bytedance.android.livesdk.utils.b.b.a(z, room3.isMediaRoom())) {
                c(0);
            } else {
                b(8);
            }
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                ay.a(view);
            }
        }
        m();
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), FrameLayout.class, "com.byted.broadcast.lite");
        a(frameLayout != null ? frameLayout.getVisibility() : 8);
        n();
        a(ToolbarLandscapeBlockEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        a(LandscapeSideDialogOnDismissEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        a(an.class, (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        a(UserProfileEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        a(bg.class, (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        a(aa.class, (Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"));
        if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
            a(LandscapeRootViewChangeEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        if (aVar3 != null) {
            aVar3.a("data_is_hiding_landscape_buttons", false);
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
        if (aVar4 == null || (b2 = aVar4.b("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (b3 = b2.b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (b4 = b3.b("data_activity_top_right_banner_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a = b4.a("cmd_wanna_follow_anchor", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a2 = a.a("cmd_on_money_not_enough", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a3 = a2.a("cmd_show_fans_club_dialog", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a4 = a3.a("cmd_show_landscape_rank_info_dialog", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a5 = a4.a("cmd_show_user_profile", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null || (a6 = a5.a("cmd_video_is_seeking", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"))) == null) {
            return;
        }
        a6.a("cmd_show_lucky_box_dialog", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_is_hiding_landscape_buttons", false);
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void onPause() {
        super.onPause();
        f();
    }

    private final void j() {
        this.i.clear();
        this.k.clear();
        this.j.clear();
        ViewStub viewStub = (ViewStub) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_right_indicator_container, "id", "landscape_bottom_right_indicator_container")), ViewStub.class, "com.byted.broadcast.lite");
        this.p = viewStub;
        if (viewStub != null) {
            viewStub.inflate();
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            this.h.add(this.v.findViewById(((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        for (int i2 : this.b) {
            this.i.add(this.v.findViewById(i2));
        }
        for (int i3 : this.c) {
            this.k.put(i3, this.v.findViewById(i3));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(it2.next(), Number.class, "com.byted.broadcast.lite")).intValue();
            this.j.put(intValue, this.v.findViewById(intValue));
        }
    }

    public static /* synthetic */ void a(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, boolean z, Config config, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            config = new Config(false, false, false, false, 15, null);
        }
        landscapeVisibilityControllerWidget.a(z, config);
    }

    public final void a(boolean z, Config config) {
        l.d(config, "config");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("data_is_hiding_landscape_buttons", Boolean.valueOf(!z));
        }
        Room room = this.o;
        if (room == null) {
            l.c("room");
        }
        if (room.isMediaRoom()) {
            c(z, config);
        } else {
            b(z, config);
        }
        d();
        a(config, z);
    }

    private final void b(boolean z, Config config) {
        View view;
        View findViewById;
        if (isViewValid()) {
            this.e = z;
            boolean z2 = true;
            if (z && this.t) {
                a(false, config.getKeepLock());
                d(true);
                return;
            }
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View view2 = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite");
                if (view2 != null) {
                    view2.setVisibility(z ? 0 : 8);
                }
                collection.add(ab.a);
            }
            if (this.r || !l()) {
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
                l.b(settingKey, "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveConfigSettingKeys.LI…TTOM_DANMAKU_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (view = this.v) != null && (findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner"))) != null) {
                    findViewById.setVisibility(8);
                }
            }
            int i2 = z ? 0 : 8;
            a(i2);
            a(i2, config);
            m();
            d(!z, config);
            e(!z, config);
            a(!z, config.getKeepLock());
            f(!z, config);
            ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).setInteractionVisibility(i2);
            boolean z3 = this.q;
            Room room = this.o;
            if (room == null) {
                l.c("room");
            }
            if (com.bytedance.android.livesdk.utils.b.b.a(z3, room.isMediaRoom())) {
                e(this.t);
            }
            if (this.dataCenter != null) {
                Object b2 = this.dataCenter.b("data_is_portrait", true);
                l.b(b2, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
                z2 = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            if (!z2 && !com.bytedance.android.livesdk.utils.b.a.a(z2)) {
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner")), FrameLayout.class, "com.byted.broadcast.lite");
                l.b(frameLayout, "rootView.landscape_top_left_task_banner");
                frameLayout.setVisibility(8);
            }
            a(config, z);
        }
    }

    public final void c() {
        Room room = this.o;
        if (room == null) {
            l.c("room");
        }
        if (room.isMediaRoom()) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            if (aVar != null) {
                aVar.a("data_is_hiding_landscape_buttons", Boolean.valueOf(this.f));
            }
            b(this, !this.f, null, 2, null);
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a("data_is_hiding_landscape_buttons", Boolean.valueOf(this.e));
        }
        b(!this.e, new Config(!this.t, false, false, false, 14, null));
    }

    static /* synthetic */ void b(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, boolean z, Config config, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            config = new Config(false, false, false, false, 15, null);
        }
        landscapeVisibilityControllerWidget.c(z, config);
    }

    private final void c(boolean z, Config config) {
        FrameLayout frameLayout;
        RelativeLayout relativeLayout;
        this.f = z;
        if (!z) {
            RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_container, "id", "bottom_container")), RelativeLayout.class, "com.byted.broadcast.lite");
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(4);
            }
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container, "id", "short_term_indicator_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
            FrameLayout frameLayout5 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(8);
            }
            FrameLayout frameLayout6 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(8);
            }
            FrameLayout frameLayout7 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(8);
            }
            a(config, z);
        } else if (!this.t) {
            if (!o() && (relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_container, "id", "bottom_container")), RelativeLayout.class, "com.byted.broadcast.lite")) != null) {
                relativeLayout.setVisibility(0);
            }
            FrameLayout frameLayout8 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_right_toolbar_container, "id", "landscape_top_right_toolbar_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout8 != null) {
                frameLayout8.setVisibility(0);
            }
            FrameLayout frameLayout9 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container, "id", "short_term_indicator_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout9 != null) {
                frameLayout9.setVisibility(0);
            }
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
            l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
                l.b(settingKey, "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveConfigSettingKeys.LI…TTOM_DANMAKU_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new")), FrameLayout.class, "com.byted.broadcast.lite")) != null) {
                    frameLayout.setVisibility(0);
                }
            }
            Room room = this.o;
            if (room == null) {
                l.c("room");
            }
            if (room.isMediaRoom()) {
                Room room2 = this.o;
                if (room2 == null) {
                    l.c("room");
                }
                RoomAuthStatus roomAuthStatus = room2.getRoomAuthStatus();
                if (roomAuthStatus == null || roomAuthStatus.enableBanner != 2) {
                    FrameLayout frameLayout10 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    if (frameLayout10 != null) {
                        frameLayout10.setVisibility(0);
                    }
                    a(config, z);
                }
            }
        }
        a(!z, config.getKeepLock());
        if (z && this.t) {
            d(true);
            return;
        }
        d(!z, config);
        e(!z, config);
        f(!z, config);
        ((IBarrageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBarrageService.class), IBarrageService.class, "com.byted.broadcast.lite")).setInteractionVisibility(z ? 0 : 8);
        IMediaService iMediaService = (IMediaService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMediaService.class), IMediaService.class, "com.byted.broadcast.lite");
        if (iMediaService != null) {
            View findViewById = this.v.findViewById(ZeusTransformUtils.mapRes(R.id.live_media_container, "id", "live_media_container"));
            l.b(findViewById, "rootView.findViewById(R.id.live_media_container)");
            iMediaService.setInteractionVisibility(findViewById, z);
        }
        boolean z2 = this.q;
        Room room3 = this.o;
        if (room3 == null) {
            l.c("room");
        }
        if (com.bytedance.android.livesdk.utils.b.b.a(z2, room3.isMediaRoom())) {
            e(this.t);
        }
    }

    private final <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(int i2, Config config) {
        if (i2 == 8) {
            this.l.clear();
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite");
            int childCount = linearLayout != null ? linearLayout.getChildCount() : 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ((LinearLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite")).getChildAt(i3);
                l.b(childAt, "view");
                Object tag = childAt.getTag();
                if ((!config.getKeepGift() || (tag != ToolbarButton.RECHARGE_GUIDE && tag != ToolbarButton.FAST_GIFT && tag != ToolbarButton.GIFT && childAt.getTag() != ToolbarButton.AIRDROP_GIFT)) && (!config.getKeepInteract() || tag != ToolbarButton.INTERACTION)) {
                    this.l.add(childAt);
                    if (tag == ToolbarButton.INTERACTION) {
                        al.a().a(ToolbarButton.INTERACTION, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new LandscapeVisibilityCommand(8), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                    } else {
                        childAt.setVisibility(8);
                    }
                }
            }
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.l, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite");
            Object tag2 = view != null ? view.getTag() : null;
            if (!ZeusTransformUtils.instanceOf(tag2, ToolbarButton.class)) {
                tag2 = null;
            }
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(tag2, ToolbarButton.class, "com.byted.broadcast.lite");
            if (toolbarButton != null) {
                ak a = al.a();
                if (!ZeusTransformUtils.instanceOf(a, ak.class)) {
                    a = null;
                }
                ToolbarButton toolbarButton2 = (a != null ? a.c(toolbarButton) : null) != null ? toolbarButton : null;
                if (toolbarButton2 != null) {
                    if (toolbarButton2 == ToolbarButton.INTERACTION) {
                        al.a().a(ToolbarButton.INTERACTION, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new LandscapeVisibilityCommand(i2), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                    } else if (toolbarButton2 == ToolbarButton.COMMERCE) {
                        al.a().a(ToolbarButton.COMMERCE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new LandscapeVisibilityCommand(i2), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                    } else {
                        a(view, i2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0114, code lost:
    
        if ((r9 != null ? r9.getTag() : null) == com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.AIRDROP_GIFT) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.view.View r9, int r10) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.a(android.view.View, int):void");
    }

    private final void d(boolean z, Config config) {
        int i2;
        RelativeLayout relativeLayout;
        if (o()) {
            return;
        }
        int[] iArr = this.c;
        int length = iArr.length;
        while (i2 < length) {
            int i3 = iArr[i2];
            if (i3 == ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
                l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
                Boolean value = cVar.getValue();
                l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
                    l.b(settingKey, "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE");
                    i2 = ((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 0 : i2 + 1;
                }
                Room room = this.o;
                if (room == null) {
                    l.c("room");
                }
                if (!room.isMediaRoom()) {
                    Room room2 = this.o;
                    if (room2 == null) {
                        l.c("room");
                    }
                    if (room2.getRoomAuthStatus().enableChat) {
                        Room room3 = this.o;
                        if (room3 == null) {
                            l.c("room");
                        }
                        RoomAuthStatus roomAuthStatus = room3.getRoomAuthStatus();
                        l.b(roomAuthStatus, "room.roomAuthStatus");
                        if (!roomAuthStatus.isEnableLandscapeChat()) {
                        }
                    }
                }
            }
            a(0, config);
            if (!z || i3 != ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container") || !config.getKeepGift()) {
                b((View) ZeusTransformUtils.preCheckCast(this.k.get(i3), View.class, "com.byted.broadcast.lite"), (!z || (relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_container, "id", "bottom_container")), RelativeLayout.class, "com.byted.broadcast.lite")) == null) ? 0 : relativeLayout.getHeight());
            }
        }
    }

    private final void k() {
        View view = (View) ZeusTransformUtils.preCheckCast(this.k.get(ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container")), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            b(view, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void e(boolean r16, com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.Config r17) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.e(boolean, com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget$a):void");
    }

    private final boolean l() {
        Room room = this.o;
        if (room == null) {
            l.c("room");
        }
        if (room != null) {
            Room room2 = this.o;
            if (room2 == null) {
                l.c("room");
            }
            if (room2.mRoomAuthStatus != null) {
                Room room3 = this.o;
                if (room3 == null) {
                    l.c("room");
                }
                if (room3.mRoomAuthStatus.enableBanner != 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void b(View view, int i2) {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator translationY;
        if (view == null || (animate = view.animate()) == null || (duration = animate.setDuration(200L)) == null || (translationY = duration.translationY(i2)) == null) {
            return;
        }
        translationY.start();
    }

    private final void a(boolean z, boolean z2) {
        ImageView imageView;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator duration;
        if (z2 || (imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.lock, "id", "lock")), ImageView.class, "com.byted.broadcast.lite")) == null || (animate = imageView.animate()) == null) {
            return;
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(false)) {
            animate.alpha(z ? 0.0f : 1.0f);
        }
        if (animate != null) {
            ViewPropertyAnimator translationX = animate.translationX(z ? -ay.a(this.u) : 0.0f);
            if (translationX == null || (duration = translationX.setDuration(200L)) == null) {
                return;
            }
            duration.start();
        }
    }

    private final void f(boolean z, Config config) {
        if (config.getTriggerDueToKeyboard()) {
            return;
        }
        d(z);
    }

    private final void d(boolean z) {
        if (!com.bytedance.android.livesdk.utils.b.b.a(this.q) || o()) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_container, "id", "bottom_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        int height = z ? relativeLayout != null ? relativeLayout.getHeight() - ay.b(24) : 0 : 0;
        b((MonitorFrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), MonitorFrameLayout.class, "com.byted.broadcast.lite"), height);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_normal_gift_landscape_lock_translate", Integer.valueOf(height));
        }
    }

    private final void m() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            a(this, (Config) null, false, 3, (Object) null);
            View findViewById = this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_right_indicator_container, "id", "landscape_bottom_right_indicator_container"));
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            View findViewById2 = this.v.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container_new, "id", "short_term_indicator_container_new"));
            if (findViewById2 != null) {
                findViewById2.setVisibility(8);
            }
        }
        if (o()) {
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_bottom_mask, "id", "landscape_bottom_mask")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            FrameLayout frameLayout4 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.toolbar_container, "id", "toolbar_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(8);
            }
        }
    }

    static /* synthetic */ void a(LandscapeVisibilityControllerWidget landscapeVisibilityControllerWidget, Config config, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            config = new Config(false, false, false, false, 15, null);
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        landscapeVisibilityControllerWidget.a(config, z);
    }

    private final void a(Config config, boolean z) {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "rootView.activity_indicator_banner_name_tv");
            textView.setVisibility(8);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_activity_banner, "id", "landscape_top_left_activity_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "rootView.landscape_top_left_activity_banner");
            frameLayout.setVisibility(8);
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.landscape_top_left_task_banner, "id", "landscape_top_left_task_banner")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
                return;
            }
            return;
        }
        if (!config.getTriggerDueToKeyboard() || z) {
            if (u.b(this.q)) {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "rootView.activity_indicator_banner_name_tv");
                textView2.setVisibility(0);
            } else {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "rootView.activity_indicator_banner_name_tv");
                textView3.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
    
        if (com.bytedance.android.livesdk.utils.b.b.a() == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(int r7) {
        /*
            r6 = this;
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE
            java.lang.String r1 = "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "LiveConfigSettingKeys.LI…TTOM_DANMAKU_ENABLE.value"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "room"
            java.lang.String r3 = "comment_input_container"
            java.lang.String r4 = "id"
            if (r0 == 0) goto L4e
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.o
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.l.c(r1)
        L2d:
            boolean r0 = r0.isMediaRoom()
            if (r0 != 0) goto L4e
            android.view.View r7 = r6.v
            int r0 = com.byted.broadcast.lite.R.id.comment_input_container
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r4, r3)
            android.view.View r7 = r7.findViewById(r0)
            java.lang.Class<android.widget.FrameLayout> r0 = android.widget.FrameLayout.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r2)
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            if (r7 == 0) goto L4d
            r0 = 0
            r7.setVisibility(r0)
        L4d:
            return
        L4e:
            android.view.View r0 = r6.v
            int r5 = com.byted.broadcast.lite.R.id.comment_input_container
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r4, r3)
            android.view.View r0 = r0.findViewById(r3)
            java.lang.Class<android.widget.FrameLayout> r3 = android.widget.FrameLayout.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            if (r0 == 0) goto La0
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = r6.o
            if (r3 != 0) goto L6b
            kotlin.jvm.internal.l.c(r1)
        L6b:
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r1 = r3.getRoomAuthStatus()
            if (r1 == 0) goto L77
            boolean r1 = r1.isEnableLandscapeChat()
            if (r1 == 0) goto L9b
        L77:
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r1 = com.bytedance.android.livesdk.ao.b.du
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE"
            kotlin.jvm.internal.l.b(r1, r3)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value"
            kotlin.jvm.internal.l.b(r1, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L9d
            boolean r1 = com.bytedance.android.livesdk.utils.b.b.a()
            if (r1 != 0) goto L9d
        L9b:
            r7 = 8
        L9d:
            r0.setVisibility(r7)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.a(int):void");
    }

    private final void e(boolean z) {
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_comment_view_container, "id", "spilt_comment_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            Room room = this.o;
            if (room == null) {
                l.c("room");
            }
            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
            int i2 = 8;
            if (roomAuthStatus == null || roomAuthStatus.isEnableLandscapeChat()) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
                l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
                Boolean value = cVar.getValue();
                l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !p() && !z) {
                    i2 = 0;
                }
            }
            frameLayout.setVisibility(i2);
        }
    }

    private final void n() {
        if (com.bytedance.android.livesdk.utils.b.b.a(this.q)) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), FrameLayout.class, "com.byted.broadcast.lite");
            UIUtils.updateLayoutMargin((MonitorFrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container")), MonitorFrameLayout.class, "com.byted.broadcast.lite"), -3, -3, -3, (frameLayout == null || frameLayout.getVisibility() != 0) ? 0 : com.bytedance.android.live.core.utils.an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_landscape_bubble_message_bottom_margin, "dimen", "ttlive_landscape_bubble_message_bottom_margin")));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (o() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void b(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.v
            int r1 = com.byted.broadcast.lite.R.id.message_view_container
            java.lang.String r2 = "id"
            java.lang.String r3 = "message_view_container"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            android.view.View r0 = r0.findViewById(r1)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.view.MonitorFrameLayout> r1 = com.bytedance.android.livesdk.chatroom.view.MonitorFrameLayout.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.livesdk.chatroom.view.MonitorFrameLayout r0 = (com.bytedance.android.livesdk.chatroom.view.MonitorFrameLayout) r0
            if (r0 == 0) goto L60
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r4.o
            if (r1 != 0) goto L25
            java.lang.String r3 = "room"
            kotlin.jvm.internal.l.c(r3)
        L25:
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r1 = r1.getRoomAuthStatus()
            if (r1 == 0) goto L31
            boolean r1 = r1.isEnableLandscapeChat()
            if (r1 == 0) goto L5b
        L31:
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r1 = com.bytedance.android.livesdk.ao.b.du
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE"
            kotlin.jvm.internal.l.b(r1, r3)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value"
            kotlin.jvm.internal.l.b(r1, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L5b
            boolean r1 = r4.p()
            if (r1 != 0) goto L5b
            boolean r1 = r4.o()
            if (r1 == 0) goto L5d
        L5b:
            r5 = 8
        L5d:
            r0.setVisibility(r5)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.b(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r1.isMediaRoom() == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void c(int r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.v
            int r1 = com.byted.broadcast.lite.R.id.spilt_public_screen_layout
            java.lang.String r2 = "id"
            java.lang.String r3 = "spilt_public_screen_layout"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            android.view.View r0 = r0.findViewById(r1)
            if (r0 == 0) goto L8c
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r5.o
            java.lang.String r2 = "room"
            if (r1 != 0) goto L1b
            kotlin.jvm.internal.l.c(r2)
        L1b:
            boolean r1 = com.bytedance.android.livesdk.utils.b.b.a(r1)
            java.lang.String r3 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L4e
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r1 = com.bytedance.android.livesdk.ao.b.du
            java.lang.String r4 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE"
            kotlin.jvm.internal.l.b(r1, r4)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r4 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value"
            kotlin.jvm.internal.l.b(r1, r4)
            java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L4e
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r5.o
            if (r1 != 0) goto L48
            kotlin.jvm.internal.l.c(r2)
        L48:
            boolean r1 = r1.isMediaRoom()
            if (r1 != 0) goto L50
        L4e:
            r6 = 8
        L50:
            r0.setVisibility(r6)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r6 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r6 = com.bytedance.android.live.m.e.a(r6)
            java.lang.String r1 = "ServiceManager.getServic…eractService::class.java)"
            kotlin.jvm.internal.l.b(r6, r1)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r1 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r1, r3)
            com.bytedance.android.live.liveinteract.api.IInteractService r6 = (com.bytedance.android.live.liveinteract.api.IInteractService) r6
            com.bytedance.android.live.liveinteract.api.e r6 = r6.getInteractAudienceService()
            int r1 = r0.getVisibility()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L74
            r1 = 1
            goto L75
        L74:
            r1 = 0
        L75:
            r6.b(r1)
            com.bytedance.android.livesdk.ak.a r6 = com.bytedance.android.livesdk.ak.a.a()
            com.bytedance.android.livesdk.chatroom.event.t r1 = new com.bytedance.android.livesdk.chatroom.event.t
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L85
            goto L86
        L85:
            r2 = 0
        L86:
            r1.<init>(r2)
            r6.a(r1)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.c(int):void");
    }

    private final boolean o() {
        FrameLayout frameLayout;
        Room room = this.o;
        if (room == null) {
            l.c("room");
        }
        return room.isMediaRoom() && ((frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.v.findViewById(ZeusTransformUtils.mapRes(R.id.comment_input_container, "id", "comment_input_container")), FrameLayout.class, "com.byted.broadcast.lite")) == null || frameLayout.getVisibility() != 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent r9) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.a(com.bytedance.android.livesdk.chatroom.event.ay):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(aa aaVar) {
        if (aaVar != null) {
            a(false, new Config(!this.t, false, false, false, 14, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(bg bgVar) {
        if (bgVar != null) {
            a(false, new Config(!this.t, false, false, false, 14, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(UserProfileEvent userProfileEvent) {
        if (userProfileEvent != null) {
            a(false, new Config(!this.t, false, false, false, 14, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LandscapeRootViewChangeEvent landscapeRootViewChangeEvent) {
        this.u = landscapeRootViewChangeEvent.getMarginStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LandscapeSideDialogOnDismissEvent landscapeSideDialogOnDismissEvent) {
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(an anVar) {
        if (anVar != null) {
            if (anVar.a) {
                boolean z = this.q;
                Room room = this.o;
                if (room == null) {
                    l.c("room");
                }
                if (com.bytedance.android.livesdk.utils.b.b.a(z, room.isMediaRoom())) {
                    c(8);
                    return;
                }
                return;
            }
            boolean z2 = this.q;
            Room room2 = this.o;
            if (room2 == null) {
                l.c("room");
            }
            if (com.bytedance.android.livesdk.utils.b.b.a(z2, room2.isMediaRoom())) {
                c(0);
                e(this.t);
            }
        }
    }

    private final boolean p() {
        return com.bytedance.android.livesdk.al.h.k().j().isRecording() && com.bytedance.android.livesdk.al.h.k().j().isClearScreen();
    }

    public final void d() {
        if (this.s && this.e && this.f && this.g != 8) {
            e();
        }
    }

    public final void e() {
        if (this.m == null) {
            this.m = Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observable = this.m;
        this.n = observable != null ? observable.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new i(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(j.a, Consumer.class, "com.byted.broadcast.lite")) : null;
    }

    public final void f() {
        Disposable disposable = this.n;
        if (disposable != null) {
            if (disposable.isDisposed()) {
                disposable = null;
            }
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        be beVar;
        if (isViewValid()) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(dVar != null ? dVar.a() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return;
            }
            String a = dVar != null ? dVar.a() : null;
            if (a == null) {
                return;
            }
            switch (a.hashCode()) {
                case -2059899161:
                    if (!a.equals("cmd_show_landscape_rank_info_dialog")) {
                        return;
                    }
                    a(false, new Config(!this.t, false, false, false, 14, null));
                    return;
                case -1978218576:
                    if (a.equals("cmd_show_lucky_box_dialog")) {
                        a(this, false, (Config) null, 2, (Object) null);
                        return;
                    }
                    return;
                case -1143848920:
                    if (a.equals("data_activity_top_right_banner_show") && (beVar = (be) ZeusTransformUtils.preCheckCast(dVar.b(), be.class, "com.byted.broadcast.lite")) != null && beVar.b == 1) {
                        this.r = !beVar.a;
                        return;
                    }
                    return;
                case 114183855:
                    if (!a.equals("cmd_show_fans_club_dialog")) {
                        return;
                    }
                    a(false, new Config(!this.t, false, false, false, 14, null));
                    return;
                case 294674590:
                    if (!a.equals("data_keyboard_status_douyin")) {
                        return;
                    }
                    break;
                case 518467862:
                    if (!a.equals("cmd_on_money_not_enough")) {
                        return;
                    }
                    a(false, new Config(!this.t, false, false, false, 14, null));
                    return;
                case 1060055221:
                    if (!a.equals("data_keyboard_status")) {
                        return;
                    }
                    break;
                case 1722450802:
                    if (!a.equals("cmd_show_user_profile")) {
                        return;
                    }
                    a(false, new Config(!this.t, false, false, false, 14, null));
                    return;
                case 1804595966:
                    if (a.equals("cmd_video_is_seeking")) {
                        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
                        if (bool == null) {
                            bool = false;
                        }
                        l.b(bool, "t.getData<Boolean>() ?: false");
                        if (bool.booleanValue()) {
                            f();
                            return;
                        } else {
                            d();
                            return;
                        }
                    }
                    return;
                case 2143307222:
                    if (a.equals("cmd_wanna_follow_anchor")) {
                        d();
                        return;
                    }
                    return;
                default:
                    return;
            }
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            if (bool2 == null) {
                bool2 = true;
            }
            l.b(bool2, "t.getData<Boolean>() ?: true");
            boolean booleanValue = bool2.booleanValue();
            if (booleanValue) {
                f();
            } else {
                d();
            }
            a(!booleanValue, new Config(false, false, true, false, 11, null));
        }
    }

    /* compiled from: LandscapeVisibilityControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapeVisibilityControllerWidget$Config;", "", "keepGift", "", "keepLock", "triggerDueToKeyboard", "keepInteract", "(ZZZZ)V", "getKeepGift", "()Z", "getKeepInteract", "getKeepLock", "getTriggerDueToKeyboard", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class Config {

        /* renamed from: a, reason: from toString */
        private final boolean keepGift;

        /* renamed from: b, reason: from toString */
        private final boolean keepLock;

        /* renamed from: c, reason: from toString */
        private final boolean triggerDueToKeyboard;

        /* renamed from: d, reason: from toString */
        private final boolean keepInteract;

        public Config() {
            this(false, false, false, false, 15, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Config.class)) {
                return false;
            }
            Config config = (Config) ZeusTransformUtils.preCheckCast(other, Config.class, "com.byted.broadcast.lite");
            return this.keepGift == config.keepGift && this.keepLock == config.keepLock && this.triggerDueToKeyboard == config.triggerDueToKeyboard && this.keepInteract == config.keepInteract;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
        /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
        public int hashCode() {
            boolean z = this.keepGift;
            var r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            var r2 = this.keepLock;
            int i2 = r2;
            if (r2 != 0) {
                i2 = 1;
            }
            int i3 = (i + i2) * 31;
            var r22 = this.triggerDueToKeyboard;
            int i4 = r22;
            if (r22 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            boolean z2 = this.keepInteract;
            return i5 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public String toString() {
            return "Config(keepGift=" + this.keepGift + ", keepLock=" + this.keepLock + ", triggerDueToKeyboard=" + this.triggerDueToKeyboard + ", keepInteract=" + this.keepInteract + ")";
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4) {
            this.keepGift = z;
            this.keepLock = z2;
            this.triggerDueToKeyboard = z3;
            this.keepInteract = z4;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getKeepGift() {
            return this.keepGift;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getKeepLock() {
            return this.keepLock;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getTriggerDueToKeyboard() {
            return this.triggerDueToKeyboard;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ Config(boolean r2, boolean r3, boolean r4, boolean r5, int r6, kotlin.jvm.internal.g r7) {
            /*
                r1 = this;
                r7 = r6 & 1
                r0 = 0
                if (r7 == 0) goto L6
                r2 = 0
            L6:
                r7 = r6 & 2
                if (r7 == 0) goto Lb
                r3 = 0
            Lb:
                r7 = r6 & 4
                if (r7 == 0) goto L10
                r4 = 0
            L10:
                r6 = r6 & 8
                if (r6 == 0) goto L15
                r5 = r2
            L15:
                r1.<init>(r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.Config.<init>(boolean, boolean, boolean, boolean, int, kotlin.jvm.internal.g):void");
        }

        /* renamed from: d, reason: from getter */
        public final boolean getKeepInteract() {
            return this.keepInteract;
        }
    }
}
