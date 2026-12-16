package com.bytedance.android.livesdk.gift.platform.business.tray;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ag;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.OnGiftTrayIdleStateListener;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayIdleStateMachine;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bj;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: GiftTrayWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0003\u000f\u0014\u001b\u0018\u0000 O2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001OB\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0017\u0010#\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010%J\u0017\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010%J\b\u0010(\u001a\u00020 H\u0002J\b\u0010)\u001a\u00020\u0019H\u0016J\u0012\u0010*\u001a\u00020 2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\b\u0010-\u001a\u00020\fH\u0002J\b\u0010.\u001a\u00020\fH\u0002J\u0010\u0010/\u001a\u00020 2\u0006\u00100\u001a\u000201H\u0002J\u0012\u00102\u001a\u00020 2\b\u00103\u001a\u0004\u0018\u00010\u0003H\u0016J\u000e\u00104\u001a\u00020 2\u0006\u0010+\u001a\u000205J\u0006\u00106\u001a\u00020 J\u0006\u00107\u001a\u00020 J\u001f\u00108\u001a\u00020 2\u0010\u00109\u001a\f\u0012\u0006\b\u0001\u0012\u00020;\u0018\u00010:H\u0016¢\u0006\u0002\u0010<J\u001f\u0010=\u001a\u00020 2\u0010\u00109\u001a\f\u0012\u0006\b\u0001\u0012\u00020;\u0018\u00010:H\u0016¢\u0006\u0002\u0010<J\u0012\u0010>\u001a\u00020 2\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\b\u0010A\u001a\u00020 H\u0016J\u000e\u0010B\u001a\u00020 2\u0006\u0010!\u001a\u00020CJ,\u0010D\u001a\u00020 \"\u0004\b\u0000\u0010E2\f\u0010F\u001a\b\u0012\u0004\u0012\u0002HE0G2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u0002HE\u0018\u00010IH\u0003J\b\u0010J\u001a\u00020 H\u0002J\b\u0010K\u001a\u00020 H\u0002J\b\u0010L\u001a\u00020 H\u0002J\u0010\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020\u0019H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "dismissShadowAnimator", "Landroid/view/ViewPropertyAnimator;", "giftBackgroundShadow", "Landroid/view/View;", "giftTrayIdleStateMachine", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayIdleStateMachine;", "isAnchor", "", "isOpenGiftDialog", "mBigGiftTrayListener", "com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mBigGiftTrayListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mBigGiftTrayListener$1;", "mGiftTrayView", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayAnimationView;", "mNormalGiftTrayListener", "com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mNormalGiftTrayListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mNormalGiftTrayListener$1;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "normalGiftBottomPadding", "", "onGiftTrayIdleStateListener", "com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$onGiftTrayIdleStateListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$onGiftTrayIdleStateListener$1;", "showShadowAnimator", "translateYAnimator", "adjustGiftTrayLayoutBottomMargin", "", "message", "Lcom/bytedance/android/livesdk/message/model/LayoutParamsChangeMessage;", "adjustGiftTrayLayoutHeight", "height", "(Ljava/lang/Integer;)V", "animateTranslate", "translateY", "clearGiftMessage", "getLayoutId", "handleGiftDialogSwitchEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/GiftDialogSwitchEvent;", "isInPk", "isInScreenLandscapeWithSpiltMode", "onAvatarClick", "userId", "", "onChanged", "kvData", "onEvent", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "onGiftBusy", "onGiftIdle", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onTrayClick", "msg", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "onUnload", "receiveNormalGiftMessage", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "resumeGiftMessage", "tryDismissShadowInSpiltMode", "tryShowShadowInSpiltMode", "updateContainerViewVisibility", "visibility", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTrayWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private Room b;
    private GiftTrayAnimationView c;
    private View d;
    private int e;
    private boolean f;
    private boolean g;
    private ViewPropertyAnimator h;
    private ViewPropertyAnimator i;
    private ViewPropertyAnimator j;
    private GiftTrayIdleStateMachine k;
    private final c l = new c();
    private final b m = new b();
    private final d n = new d();

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarLandscapeBlockEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<ToolbarLandscapeBlockEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ToolbarLandscapeBlockEvent) ZeusTransformUtils.preCheckCast(obj, ToolbarLandscapeBlockEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
            GiftTrayWidget giftTrayWidget = GiftTrayWidget.this;
            l.b(toolbarLandscapeBlockEvent, "it");
            giftTrayWidget.a(toolbarLandscapeBlockEvent);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$Companion;", "", "()V", "TAG", "", "TRANSLATE_ANIMATION_TIME_300", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J6\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u0014"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mNormalGiftTrayListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/NormalGiftEventListener;", "onAvatarClickEvent", "", "userId", "", "onGiftEndEvent", "fromUser", "Lcom/bytedance/android/live/base/model/user/User;", "endDescription", "giftId", "", "giftMessage", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "combCount", "", "onSpecialEffectEvent", "onTrayClickEvent", "message", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.livesdk.gift.platform.business.normal.listener.d {
        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void b(bb bbVar) {
            com.bytedance.ies.sdk.widgets.a aVar;
            if (bbVar == null || (aVar = GiftTrayWidget.this.dataCenter) == null) {
                return;
            }
            aVar.a("cmd_show_special_group_gift", bbVar);
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(String str) {
            l.d(str, "userId");
            GiftTrayWidget.this.a(str);
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(User user, String str, long j, bb bbVar, int i) {
            com.bytedance.ies.sdk.widgets.a aVar;
            ImageModel d;
            com.bytedance.android.livesdk.gift.model.c s;
            ag agVar = new ag(user, str, j);
            ImageModel imageModel = null;
            agVar.a(bbVar != null ? bbVar.getBaseMessage() : null);
            agVar.a(i);
            agVar.b((bbVar == null || (s = bbVar.s()) == null) ? 0 : s.e());
            agVar.c(bbVar != null ? bbVar.p() : 0);
            agVar.d(bbVar != null ? bbVar.h() : 0);
            if (bbVar != null && (d = bbVar.d()) != null) {
                imageModel = d;
            }
            agVar.a(imageModel);
            agVar.a(bbVar != null ? bbVar.t() : false);
            com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(j);
            if ((findGiftById == null || findGiftById.getType() != 8) && (aVar = GiftTrayWidget.this.dataCenter) != null) {
                aVar.a("data_normal_gift_end_event", agVar);
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
            GiftTrayWidget.this.a(bVar);
        }
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J6\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u0014"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$mBigGiftTrayListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/NormalGiftEventListener;", "onAvatarClickEvent", "", "userId", "", "onGiftEndEvent", "fromUser", "Lcom/bytedance/android/live/base/model/user/User;", "endDescription", "giftId", "", "giftMessage", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "combCount", "", "onSpecialEffectEvent", "onTrayClickEvent", "message", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.bytedance.android.livesdk.gift.platform.business.normal.listener.d {
        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(User user, String str, long j, bb bbVar, int i) {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void b(bb bbVar) {
        }

        b() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(String str) {
            l.d(str, "userId");
            GiftTrayWidget.this.a(str);
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.d
        public void a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
            GiftTrayWidget.this.a(bVar);
        }
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$onGiftTrayIdleStateListener$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/OnGiftTrayIdleStateListener;", "onBusy", "", "onIdle", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements OnGiftTrayIdleStateListener {
        d() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.OnGiftTrayIdleStateListener
        public void a() {
            GiftTrayIdleStateMachine giftTrayIdleStateMachine = GiftTrayWidget.this.k;
            if (giftTrayIdleStateMachine != null) {
                giftTrayIdleStateMachine.a((GiftTrayIdleStateMachine.a.AbstractC0137a) ZeusTransformUtils.preCheckCast(GiftTrayIdleStateMachine.a.AbstractC0137a.b.a, GiftTrayIdleStateMachine.a.AbstractC0137a.class, "com.byted.broadcast.lite"));
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.listener.OnGiftTrayIdleStateListener
        public void b() {
            GiftTrayIdleStateMachine giftTrayIdleStateMachine = GiftTrayWidget.this.k;
            if (giftTrayIdleStateMachine != null) {
                giftTrayIdleStateMachine.a((GiftTrayIdleStateMachine.a.AbstractC0137a) ZeusTransformUtils.preCheckCast(GiftTrayIdleStateMachine.a.AbstractC0137a.C0138a.a, GiftTrayIdleStateMachine.a.AbstractC0137a.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void a(Object[] objArr) {
        this.c = (GiftTrayAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.gift, "id", "gift")), GiftTrayAnimationView.class, "com.byted.broadcast.lite");
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.background_shadow, "id", "background_shadow"));
        this.d = findViewById;
        if (findViewById != null) {
            GiftTrayBackgroundDrawable giftTrayBackgroundDrawable = new GiftTrayBackgroundDrawable();
            giftTrayBackgroundDrawable.a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_landscape_spilt_gift_tray_color, "color", "ttlive_landscape_spilt_gift_tray_color")), an.b(ZeusTransformUtils.mapRes(R.color.ttlive_landscape_spilt_gift_tray_color_alpha, "color", "ttlive_landscape_spilt_gift_tray_color_alpha")));
            giftTrayBackgroundDrawable.a(ay.b(12));
            findViewById.setBackground((Drawable) ZeusTransformUtils.preCheckCast(giftTrayBackgroundDrawable, Drawable.class, "com.byted.broadcast.lite"));
        }
        GiftTrayAnimationView giftTrayAnimationView = this.c;
        if (giftTrayAnimationView != null) {
            giftTrayAnimationView.setOnGiftTrayIdleStateListener((OnGiftTrayIdleStateListener) ZeusTransformUtils.preCheckCast(this.n, OnGiftTrayIdleStateListener.class, "com.byted.broadcast.lite"));
        }
    }

    public void b(Object[] objArr) {
        Room room;
        GiftTrayAnimationView giftTrayAnimationView = this.c;
        if (giftTrayAnimationView != null) {
            giftTrayAnimationView.a((com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.preCheckCast(this.l, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.preCheckCast(this.m, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite"));
        }
        GiftTrayAnimationView giftTrayAnimationView2 = this.c;
        if (giftTrayAnimationView2 != null) {
            giftTrayAnimationView2.a();
        }
        this.k = new GiftTrayIdleStateMachine(this);
        Room room2 = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.b = room2;
        if (room2 != null) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite");
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            this.g = booleanValue;
            GiftTrayAnimationView giftTrayAnimationView3 = this.c;
            if (giftTrayAnimationView3 != null) {
                giftTrayAnimationView3.a(booleanValue, room2.getOwner(), room2.isMediaRoom());
            }
            GiftTrayAnimationView giftTrayAnimationView4 = this.c;
            if (giftTrayAnimationView4 != null) {
                Object b2 = this.dataCenter.b("data_is_portrait", true);
                l.b(b2, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
                giftTrayAnimationView4.setPortrait(((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            }
            a(0);
        }
        this.dataCenter.a("data_xt_landscape_tab_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_normal_gift_layout_height_update", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"), true).a("cmd_gift_dialog_switch", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_normal_gift_layout_bottom_margin_update", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"), true).a("data_room_gift_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_media_introduction_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_clear_gift_message", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_resume_gift_message", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_hiboard_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_normal_gift_landscape_lock_translate", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        a(ToolbarLandscapeBlockEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        if (w() || (room = this.b) == null || !room.isMediaRoom() || !this.g) {
            return;
        }
        View view = this.contentView;
        l.b(view, "contentView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = an.a(157.0f);
            View view2 = this.contentView;
            l.b(view2, "contentView");
            view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        l.d(toolbarLandscapeBlockEvent, "event");
        if (w() || !com.bytedance.android.livesdk.utils.b.b.a(this.g)) {
            return;
        }
        if (toolbarLandscapeBlockEvent.getA()) {
            a(8);
        } else {
            a(0);
        }
    }

    private final void a(int i) {
        RoomAuthStatus roomAuthStatus;
        Room room = this.b;
        if ((room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableGift) || (!w() && !k())) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
        } else {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), i);
        }
    }

    public int getLayoutId() {
        if (k()) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_gift_tray_landscape_spilt, "layout", "ttlive_widget_gift_tray_landscape_spilt");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_gift_tray, "layout", "ttlive_widget_gift_tray");
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x012e, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.ies.sdk.widgets.d r7) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget.a(com.bytedance.ies.sdk.widgets.d):void");
    }

    private final <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(Integer num) {
        if (num != null) {
            num.intValue();
            ViewPropertyAnimator viewPropertyAnimator = this.j;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.j = (ViewPropertyAnimator) ZeusTransformUtils.preCheckCast((Object) null, ViewPropertyAnimator.class, "com.byted.broadcast.lite");
            ViewPropertyAnimator translationY = this.contentView.animate().setDuration(200L).translationY(num.intValue());
            this.j = translationY;
            if (translationY != null) {
                translationY.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        com.bytedance.ies.sdk.widgets.a aVar;
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return;
        }
        Room room = this.b;
        if (room == null || !room.isStar()) {
            Room room2 = this.b;
            if ((room2 == null || !room2.isKoiRoom()) && (aVar = this.dataCenter) != null) {
                aVar.a("cmd_show_user_profile", new UserProfileEvent(str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        bb q;
        com.bytedance.android.livesdk.gift.model.c s;
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_GIFT_ENABLE_TRAY_CLICK_LOCATE;
        l.b(settingKey, "LiveSettingKeys.LIVE_GIFT_ENABLE_TRAY_CLICK_LOCATE");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_GIF…E_TRAY_CLICK_LOCATE.value");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || bVar == null || (q = bVar.q()) == null || (s = q.s()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("gift_show_from", "tab");
        com.bytedance.android.livesdk.ak.a a2 = com.bytedance.android.livesdk.ak.a.a();
        User n = bVar.n();
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_no_support_gift, "string", "ttlive_no_support_gift"), new Object[]{s.a()});
        l.b(a3, "ResUtil.getString(R.stri…_support_gift, this.name)");
        a2.a(new bg(n, new LocateGiftInfo(0, s, a3, 1, true, 1, (kotlin.jvm.internal.g) null), bundle, "", 1));
    }

    public final void a(bb bbVar) {
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        GiftTrayAnimationView giftTrayAnimationView;
        l.d(bbVar, "message");
        if (bbVar.s() != null) {
            findGiftById = bbVar.s();
        } else {
            findGiftById = GiftManager.inst().findGiftById(bbVar.g());
        }
        if (GiftManager.inst().findGiftById(findGiftById != null ? findGiftById.d() : 0L) == null || findGiftById == null) {
            return;
        }
        bbVar.a(findGiftById);
        Room room = this.b;
        if (room == null || (giftTrayAnimationView = this.c) == null) {
            return;
        }
        if (room == null) {
            l.a();
        }
        User owner = room.getOwner();
        l.b(owner, "mRoom!!.owner");
        giftTrayAnimationView.a(bbVar, findGiftById, owner);
    }

    private final void d() {
        GiftTrayAnimationView giftTrayAnimationView;
        if (!isViewValid() || (giftTrayAnimationView = this.c) == null) {
            return;
        }
        giftTrayAnimationView.c();
    }

    private final void e() {
        if (isViewValid()) {
            GiftTrayAnimationView giftTrayAnimationView = this.c;
            if (giftTrayAnimationView != null) {
                giftTrayAnimationView.b();
            }
            GiftTrayAnimationView giftTrayAnimationView2 = this.c;
            if (giftTrayAnimationView2 != null ? giftTrayAnimationView2.d() : false) {
                View view = this.d;
                if (view != null) {
                    ay.a(view);
                }
                GiftTrayIdleStateMachine giftTrayIdleStateMachine = this.k;
                if (giftTrayIdleStateMachine != null) {
                    giftTrayIdleStateMachine.a((GiftTrayIdleStateMachine.a.AbstractC0137a) ZeusTransformUtils.preCheckCast(GiftTrayIdleStateMachine.a.AbstractC0137a.b.a, GiftTrayIdleStateMachine.a.AbstractC0137a.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    private final void a(o oVar) {
        if (oVar == null || !isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if ((((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_TRAY_ADJUST_WITH_DIALOG_IN_LANDSCAPE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || w()) && !k()) {
            this.f = oVar.a;
            View view = this.contentView;
            l.b(view, "contentView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            int i = oVar.b;
            if (oVar.a) {
                if (layoutParams2.bottomMargin >= i) {
                    return;
                }
            } else {
                i = this.e;
                if (i == 0) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "getContext()");
                    i = (int) ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_widget_padding_bottom, "dimen", "ttlive_gift_anim_widget_padding_bottom"));
                }
            }
            ObjectAnimator.ofFloat(this.contentView, "translationY", layoutParams2.bottomMargin - i).setDuration(300).start();
        }
    }

    private final void a(bj bjVar) {
        Boolean bool;
        Integer valueOf = bjVar != null ? Integer.valueOf(bjVar.a()) : null;
        if (valueOf != null) {
            ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
            if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            this.e = valueOf.intValue();
            if (this.f) {
                return;
            }
            View view = this.contentView;
            l.b(view, "contentView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            boolean z = false;
            try {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                if (aVar != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")) != null) {
                    z = bool.booleanValue();
                }
            } catch (Exception unused) {
            }
            if (!l() || bjVar.b || z) {
                layoutParams2.bottomMargin = valueOf.intValue();
                View view2 = this.contentView;
                l.b(view2, "contentView");
                view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void b(Integer num) {
        if (num != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
            if (!isViewValid() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            View view = this.contentView;
            l.b(view, "contentView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.height = num.intValue();
            View view2 = this.contentView;
            l.b(view2, "contentView");
            view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        d();
        GiftTrayMessagePoll.a.a((com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) null);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public final void b() {
        Log.d("GiftTrayWidget", "onIdle");
        if (k()) {
            j();
        }
    }

    public final void c() {
        Log.d("GiftTrayWidget", "onBusy");
        if (k()) {
            f();
        }
    }

    private final void f() {
        View view = this.d;
        if (view != null) {
            ViewPropertyAnimator viewPropertyAnimator = this.h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.i;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            ViewPropertyAnimator listener = view.animate().alpha(1.0f).setDuration(100L).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new g(view), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            this.h = listener;
            if (listener != null) {
                listener.start();
            }
        }
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$tryShowShadowInSpiltMode$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends AnimatorListenerAdapter {
        final /* synthetic */ View b;

        g(View view) {
            this.b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            this.b.setAlpha(0.0f);
            ay.c(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.b.setAlpha(1.0f);
            GiftTrayWidget.this.h = (ViewPropertyAnimator) ZeusTransformUtils.preCheckCast((Object) null, ViewPropertyAnimator.class, "com.byted.broadcast.lite");
        }
    }

    private final void j() {
        View view = this.d;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.h;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.i;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator listener = view.animate().alpha(0.0f).setDuration(100L).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new f(view), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        this.i = listener;
        if (listener != null) {
            listener.start();
        }
    }

    /* compiled from: GiftTrayWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayWidget$tryDismissShadowInSpiltMode$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends AnimatorListenerAdapter {
        final /* synthetic */ View b;

        f(View view) {
            this.b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            ay.c(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ay.a(this.b);
            GiftTrayWidget.this.i = (ViewPropertyAnimator) ZeusTransformUtils.preCheckCast((Object) null, ViewPropertyAnimator.class, "com.byted.broadcast.lite");
        }
    }

    private final boolean k() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.b = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        if (w()) {
            return false;
        }
        boolean z = this.g;
        Room room = this.b;
        return com.bytedance.android.livesdk.utils.b.b.a(z, room != null ? room.isMediaRoom() : false);
    }

    private final boolean l() {
        if (this.dataCenter == null) {
            return false;
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
        return com.bytedance.android.live.liveinteract.api.l.b(num != null ? num.intValue() : 0, 4);
    }
}
