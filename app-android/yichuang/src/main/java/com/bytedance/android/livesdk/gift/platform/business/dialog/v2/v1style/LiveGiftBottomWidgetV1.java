package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.ak;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.i;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.ui.SpecialCombView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: LiveGiftBottomWidgetV1.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001kB\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0002J\u001e\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u0006\u0010>\u001a\u00020\u000fH\u0002J\u0010\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020\u001dH\u0002J\u0012\u0010A\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010CH\u0002J\b\u0010D\u001a\u000200H\u0016J\u0010\u0010E\u001a\u00020<2\u0006\u0010F\u001a\u00020GH\u0016J\u0016\u0010H\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0002J\u0012\u0010I\u001a\u00020<2\b\u0010J\u001a\u0004\u0018\u00010KH\u0002J\b\u0010L\u001a\u00020<H\u0002J\b\u0010M\u001a\u00020<H\u0002J\b\u0010N\u001a\u00020<H\u0002J\b\u0010O\u001a\u00020<H\u0002J\b\u0010P\u001a\u00020<H\u0002J\b\u0010Q\u001a\u00020\u000fH\u0002J\u0012\u0010R\u001a\u00020<2\b\u0010S\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010T\u001a\u00020<2\u0006\u0010U\u001a\u00020\u0019H\u0016J\b\u0010V\u001a\u00020<H\u0016J\b\u0010W\u001a\u00020<H\u0016J\u000e\u0010X\u001a\u00020<2\u0006\u0010Y\u001a\u00020ZJ\u0018\u0010[\u001a\u00020<2\u0006\u0010\\u001a\u0002002\u0006\u0010]\u001a\u00020\u000fH\u0002J\b\u0010^\u001a\u00020<H\u0016J\b\u0010_\u001a\u00020<H\u0002J\u0010\u0010`\u001a\u00020<2\u0006\u0010a\u001a\u00020\fH\u0002J\b\u0010b\u001a\u00020<H\u0002J\u0012\u0010c\u001a\u00020<2\b\u0010d\u001a\u0004\u0018\u00010eH\u0002J\b\u0010f\u001a\u00020<H\u0002J\b\u0010g\u001a\u00020\u000fH\u0002J\b\u0010h\u001a\u00020<H\u0002J\b\u0010i\u001a\u00020<H\u0002J\b\u0010j\u001a\u00020<H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010/\u001a\n \r*\u0004\u0018\u00010000X\u0082\u0004¢\u0006\u0004\n\u0002\u00101R\u000e\u00102\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftBottomWidgetV1;", "Lcom/bytedance/ies/sdk/widgets/Widget;", "Landroid/view/View$OnClickListener;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "goldenTaskScheme", "", "kotlin.jvm.PlatformType", "hotsoonStyle", "", "interpolator", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftBottomResInterpolator;", "getInterpolator", "()Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftBottomResInterpolator;", "interpolator$delegate", "Lkotlin/Lazy;", "mCharge", "Landroid/widget/TextView;", "mChargeArrow", "Landroid/view/View;", "mCountInputDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/NumberInputDialogFragment;", "mCurrMonetaryType", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager$MonetaryType;", "mCurrSelectGift", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsGiftPanel;", "mDiamondView", "mGroupSelector", "Landroidx/appcompat/widget/ListPopupWindow;", "mHandler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "mIsAnchor", "mIvDiamond", "Landroid/widget/ImageView;", "mPrefHelper", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "mProgressAnim", "Landroid/animation/ObjectAnimator;", "mRechargeGuideButton", "mRechargeGuideHintView", "mRechargeLayout", "mRepeatSendTimeOut", "", "Ljava/lang/Integer;", "mSelectedGroupCount", "mSendGroupCount", "mSendView", "mSpecialCombView", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SpecialCombView;", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "walletDisposable", "Lio/reactivex/disposables/Disposable;", "changeButtonState", "", "selectGift", "isForced", "changeMonetaryType", "monetaryType", "getFirstChargeTipText", "firstChargeCheck", "Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck;", "getLayoutId", "handleMsg", "msg", "Landroid/os/Message;", "handleRepeat", "handleStateChange", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "hideRepeatCombo", "initGroupSelector", "initRechargeGuide", "initView", "initWalletInfo", "isNeedShowRechargeGuide", "onChanged", "kvData", "onClick", v.a, "onCreate", "onDestroy", "onEvent", "event", "Lcom/bytedance/android/livesdk/event/RechargeDialogPaySuccessEvent;", "onGroupCountChange", "count", "isSelected", "onResume", "onWalletSyncFinish", "openGoldenTaskWebView", "schemaUrl", "recharge", "refreshDiamonds", "wallet", "Lcom/bytedance/android/live/wallet/IWalletCenter;", "sendGift", "shouldShowRechargeRewardPopup", "showCountInputDialog", "showFirstChargeTipIfNeeded", "showGroupCountSelector", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftBottomWidgetV1 extends Widget implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d>, WeakHandler.IHandler {
    public static final a a = new a(null);
    private View b;
    private TextView c;
    private ImageView d;
    private TextView e;
    private View f;
    private TextView g;
    private View h;
    private TextView i;
    private TextView j;
    private SpecialCombView k;
    private ListPopupWindow l;
    private com.bytedance.ies.e.a m;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> n;
    private r.a o;
    private int p;
    private final Integer q;
    private ObjectAnimator r;
    private final WeakHandler s;
    private boolean t;
    private Disposable u;
    private final CompositeDisposable v;
    private final String w;
    private final kotlin.g x;
    private final r y;

    /* JADX INFO: Access modifiers changed from: private */
    public final ILiveGiftBottomResInterpolator a() {
        return (ILiveGiftBottomResInterpolator) ZeusTransformUtils.preCheckCast(this.x.a(), ILiveGiftBottomResInterpolator.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Long> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveGiftBottomWidgetV1.this.i();
        }
    }

    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "rechargeDialogPaySuccessEvent", "Lcom/bytedance/android/livesdk/event/RechargeDialogPaySuccessEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.livesdk.event.i> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.event.i) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.event.i.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.event.i iVar) {
            LiveGiftBottomWidgetV1 liveGiftBottomWidgetV1 = LiveGiftBottomWidgetV1.this;
            l.b(iVar, "rechargeDialogPaySuccessEvent");
            liveGiftBottomWidgetV1.a(iVar);
        }
    }

    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
            LiveGiftBottomWidgetV1.this.a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "success", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements com.bytedance.android.live.core.utils.a.a<Boolean> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            l.b(bool, "success");
            if (bool.booleanValue()) {
                LiveGiftBottomWidgetV1 liveGiftBottomWidgetV1 = LiveGiftBottomWidgetV1.this;
                liveGiftBottomWidgetV1.b((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?>) liveGiftBottomWidgetV1.n);
            }
        }
    }

    public LiveGiftBottomWidgetV1(r rVar) {
        l.d(rVar, "viewModel");
        this.y = rVar;
        this.o = r.a.DIAMOND;
        SettingKey<Integer> settingKey = ak.G;
        l.b(settingKey, "LiveOtherSettingKeys.GIFT_REPEAT_SEND_TIMEOUT");
        this.q = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        this.s = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
        this.v = new CompositeDisposable();
        SettingKey<String> settingKey2 = LiveConfigSettingKeys.LIVE_GOLDEN_BEAN_TASK_SCHEMA;
        l.b(settingKey2, "LiveConfigSettingKeys.LIVE_GOLDEN_BEAN_TASK_SCHEMA");
        this.w = (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite");
        this.x = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftBottomWidgetV1$Companion;", "", "()V", "CIRCLE_PROGRESS_360F", "", "FIRST_CHARGE_TIP_SHOW_LIMIT", "", "GIFT_GROUP_MAX_COUNT", "GIFT_GROUP_MIN_COUNT", "MSG_WHAT_COMBO_ANIMATION_END", "PREF_GIFT_GROUP_COUNT", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftBottomResInterpolator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<ILiveGiftBottomResInterpolator> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ILiveGiftBottomResInterpolator invoke() {
            return (ILiveGiftBottomResInterpolator) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(ILiveGiftBottomResInterpolator.class), ILiveGiftBottomResInterpolator.class, "com.byted.broadcast.lite");
        }
    }

    public int getLayoutId() {
        return a().i();
    }

    public void onCreate() {
        super.onCreate();
        this.m = com.bytedance.ies.e.a.a(this.context);
        this.t = this.y.i();
        c();
        d();
        e();
        this.v.clear();
        this.v.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.event.i.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite")));
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
        }
        b();
        this.dataCenter.a("data_first_charge_in_room", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.y.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e>) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        Integer valueOf = eVar != null ? Integer.valueOf(eVar.a()) : null;
        if (valueOf != null && valueOf.intValue() == 2) {
            if (ZeusTransformUtils.instanceOf(eVar.b(), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b2 = eVar.b();
                if (b2 == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<kotlin.Any!>");
                }
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> aVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(b2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite");
                if (!l.a(this.n, aVar)) {
                    l();
                }
                a(aVar);
                return;
            }
            return;
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            l();
            a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?>) null);
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_GIFT_SELECT_AND_DOODLE_SETTING;
            l.b(settingKey, "LiveSettingKeys.LIVE_GIF…SELECT_AND_DOODLE_SETTING");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (eVar.t()) {
                if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3)) {
                    this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(6, eVar.s()));
                }
            }
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if ((dVar != null ? dVar.b() : null) == null) {
            return;
        }
        String a2 = dVar.a();
        if (a2.hashCode() == -1688481778 && a2.equals("data_first_charge_in_room")) {
            e();
            b();
            a(this.n);
        }
    }

    private final void b() {
        TextView textView;
        if (this.n != null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        FirstChargeCheck firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite");
        if (room == null || firstChargeCheck == null || firstChargeCheck.getExtra() == null) {
            return;
        }
        String a2 = a(firstChargeCheck);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")) || (textView = this.e) == null) {
            return;
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public void onResume() {
        com.bytedance.android.live.wallet.b walletCenter;
        super.onResume();
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService == null || (walletCenter = iWalletService.walletCenter()) == null) {
            return;
        }
        walletCenter.c();
    }

    private final void c() {
        this.b = this.contentView.findViewById(a().c());
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().d()), TextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(a().e()), ImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().f()), TextView.class, "com.byted.broadcast.lite");
        this.f = this.contentView.findViewById(a().g());
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().a()), TextView.class, "com.byted.broadcast.lite");
        this.h = this.contentView.findViewById(a().b());
        this.i = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().h()), TextView.class, "com.byted.broadcast.lite");
        this.j = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().j()), TextView.class, "com.byted.broadcast.lite");
        this.k = (SpecialCombView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(a().l()), SpecialCombView.class, "com.byted.broadcast.lite");
        TextView textView = this.e;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = this.f;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        SpecialCombView specialCombView = this.k;
        if (specialCombView != null) {
            specialCombView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        SpecialCombView specialCombView2 = this.k;
        if (specialCombView2 != null) {
            Integer num = this.q;
            l.b(num, "mRepeatSendTimeOut");
            specialCombView2.setCountDownTime(num.intValue());
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.a.a()), DiamondConfig.class, "com.byted.broadcast.lite");
        if (diamondConfig.getB() == 2) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, diamondConfig.getD());
        } else {
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setImageResource(diamondConfig.getC());
            }
        }
        a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?>) null);
    }

    private final void d() {
        com.bytedance.android.live.wallet.b walletCenter;
        Observable<Long> a2;
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        Disposable disposable = null;
        a(iWalletService != null ? iWalletService.walletCenter() : null);
        IWalletService iWalletService2 = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService2 != null && (walletCenter = iWalletService2.walletCenter()) != null && (a2 = walletCenter.a()) != null) {
            disposable = a2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        }
        this.u = disposable;
    }

    private final void e() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_NEED_INIT_RECHARGE_GUIDE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && f()) {
            TextView textView = this.g;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a((FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            View view = this.h;
            if (view != null) {
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("discount_type", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h.a().a("discount_recharge_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s().a("live_detail").c("enableGift").b("live_function"), new com.bytedance.android.livesdk.log.model.v()});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("discount_type", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h.a().a("discount_recharge_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s().a("live_detail").c("enableGift").b("live_function"), new com.bytedance.android.livesdk.log.model.v()});
            LiveGiftBottomWidgetV1.this.j();
        }
    }

    private final String a(FirstChargeCheck firstChargeCheck) {
        List panelBottomDesc;
        StringBuilder sb = new StringBuilder();
        FirstChargeCheck.FirstChargeCheckExtra extra = firstChargeCheck != null ? firstChargeCheck.getExtra() : null;
        if (extra != null && (panelBottomDesc = extra.getPanelBottomDesc()) != null && (!((Collection) ZeusTransformUtils.preCheckCast(panelBottomDesc, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            Iterator it = extra.getPanelBottomDesc().iterator();
            while (it.hasNext()) {
                FirstChargeCheck.FirstChargeCheckExtra.RichTextModel richTextModel = (FirstChargeCheck.FirstChargeCheckExtra.RichTextModel) ZeusTransformUtils.preCheckCast(it.next(), FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(richTextModel != null ? richTextModel.getText() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(richTextModel != null ? richTextModel.getType() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("text", CharSequence.class, "com.byted.broadcast.lite"))) {
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(richTextModel != null ? richTextModel.getType() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("rich_text", CharSequence.class, "com.byted.broadcast.lite"))) {
                        }
                    }
                    sb.append(richTextModel != null ? richTextModel.getText() : null);
                }
            }
        }
        String sb2 = sb.toString();
        l.b(sb2, "result.toString()");
        return sb2;
    }

    private final boolean f() {
        if (this.t) {
            return false;
        }
        FirstChargeCheck firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_first_charge_in_room", (Object) null), FirstChargeCheck.class, "com.byted.broadcast.lite");
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_user_in_room", (Object) null), User.class, "com.byted.broadcast.lite");
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        return ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(firstChargeCheck, user, iUserService != null ? iUserService.user() : null);
    }

    private final void g() {
        int dimensionPixelSize;
        ListPopupWindow listPopupWindow = new ListPopupWindow(this.context);
        this.l = listPopupWindow;
        if (listPopupWindow != null) {
            listPopupWindow.setOnDismissListener((PopupWindow.OnDismissListener) ZeusTransformUtils.preCheckCast(new b(), PopupWindow.OnDismissListener.class, "com.byted.broadcast.lite"));
            n nVar = (n) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GROUP_SELECTOR_SIZE, t.a(Integer.valueOf(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_width, "dimen", "ttlive_gift_group_count_popup_width")), Integer.valueOf(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_height, "dimen", "ttlive_gift_group_count_popup_height")))), n.class, "com.byted.broadcast.lite");
            Context context = this.context;
            l.b(context, "context");
            listPopupWindow.setContentWidth(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDimensionPixelSize(((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue()));
            Context context2 = this.context;
            l.b(context2, "context");
            listPopupWindow.setHeight(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimensionPixelSize(((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue()));
            Context context3 = this.context;
            l.b(context3, "context");
            listPopupWindow.setVerticalOffset(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_offset, "dimen", "ttlive_gift_group_count_popup_offset")));
            if (com.bytedance.android.live.uikit.c.b.a(this.context)) {
                Context context4 = this.context;
                l.b(context4, "context");
                dimensionPixelSize = -ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_h_offset, "dimen", "ttlive_gift_group_count_popup_h_offset"));
            } else {
                Context context5 = this.context;
                l.b(context5, "context");
                dimensionPixelSize = ZeusTransformUtils.getResources(context5, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_h_offset, "dimen", "ttlive_gift_group_count_popup_h_offset"));
            }
            listPopupWindow.setHorizontalOffset(dimensionPixelSize);
            GiftManager inst = GiftManager.inst();
            l.b(inst, "GiftManager.inst()");
            listPopupWindow.setAdapter((ListAdapter) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.i(inst.getGroupCountInfo(), (i.a) ZeusTransformUtils.preCheckCast(new c(listPopupWindow, this), i.a.class, "com.byted.broadcast.lite")), ListAdapter.class, "com.byted.broadcast.lite"));
            listPopupWindow.setAnchorView((View) ZeusTransformUtils.preCheckCast(this.j, View.class, "com.byted.broadcast.lite"));
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GROUP_SELECTOR_BACKGROUND_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_group_count_style, "drawable", "ttlive_bg_gift_group_count_style"))), Number.class, "com.byted.broadcast.lite")).intValue();
            Context context6 = this.context;
            l.b(context6, "context");
            listPopupWindow.setBackgroundDrawable(ZeusTransformUtils.getResources(context6, "com.byted.broadcast.lite").getDrawable(intValue));
            listPopupWindow.setModal(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "onDismiss", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftBottomWidgetV1$initGroupSelector$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            Context context = LiveGiftBottomWidgetV1.this.context;
            l.b(context, "context");
            Drawable drawable = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_panel_gift_group_arrow, "drawable", "ttlive_ic_panel_gift_group_arrow"));
            l.b(drawable, "icPanelGiftGroupArrow");
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            TextView textView = LiveGiftBottomWidgetV1.this.j;
            if (textView == null || textView.getId() != LiveGiftBottomWidgetV1.this.a().k()) {
                TextView textView2 = LiveGiftBottomWidgetV1.this.j;
                if (textView2 != null) {
                    textView2.setCompoundDrawables(null, null, drawable, null);
                }
            } else {
                TextView textView3 = LiveGiftBottomWidgetV1.this.j;
                if (textView3 != null) {
                    textView3.setCompoundDrawables(drawable, null, null, null);
                }
            }
            LiveGiftBottomWidgetV1.this.l = (ListPopupWindow) ZeusTransformUtils.preCheckCast((Object) null, ListPopupWindow.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveGiftBottomWidgetV1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/v1style/LiveGiftBottomWidgetV1$initGroupSelector$1$2", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftGroupCountAdapter$OnSelectedListener;", "onCountSelected", "", "count", "", "onOtherSelected", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements i.a {
        final /* synthetic */ ListPopupWindow a;
        final /* synthetic */ LiveGiftBottomWidgetV1 b;

        c(ListPopupWindow listPopupWindow, LiveGiftBottomWidgetV1 liveGiftBottomWidgetV1) {
            this.a = listPopupWindow;
            this.b = liveGiftBottomWidgetV1;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.i.a
        public void a(int i) {
            com.bytedance.ies.e.a a;
            if (this.b.isViewValid()) {
                this.a.dismiss();
                if (i < 1 || i > 1314) {
                    return;
                }
                com.bytedance.ies.e.a aVar = this.b.m;
                if (aVar != null && (a = aVar.a("hotsoon.pref.GIFT_GROUP_COUNT", Integer.valueOf(i))) != null) {
                    a.c();
                }
                this.b.a(i, true);
            }
        }
    }

    private final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> aVar) {
        a(aVar, false);
    }

    private final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> aVar, boolean z) {
        r.a aVar2;
        com.bytedance.android.live.wallet.b walletCenter;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> aVar3 = this.n;
        if (aVar3 == null || aVar3 != aVar || z) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).c());
            }
            this.n = aVar;
            if (aVar == null) {
                IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
                if (((iWalletService == null || (walletCenter = iWalletService.walletCenter()) == null) ? 0L : walletCenter.b()) <= 0) {
                    int intValue = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_EMPTY_SEND_VIEW_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_normal_btn, "drawable", "ttlive_bg_live_red_normal_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                    TextView textView2 = this.i;
                    if (textView2 != null) {
                        textView2.setBackgroundResource(intValue);
                    }
                    TextView textView3 = this.i;
                    if (textView3 != null) {
                        textView3.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
                    }
                } else {
                    int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_SEND_VIEW_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_normal_btn, "drawable", "ttlive_bg_live_gray_normal_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                    TextView textView4 = this.i;
                    if (textView4 != null) {
                        textView4.setBackgroundResource(intValue2);
                    }
                }
                TextView textView5 = this.i;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = this.j;
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
                a(1, false);
            } else if (aVar.a != 4 && aVar.d()) {
                com.bytedance.ies.e.a aVar4 = this.m;
                int a2 = aVar4 != null ? aVar4.a("hotsoon.pref.GIFT_GROUP_COUNT", 1) : 1;
                this.p = a2;
                TextView textView7 = this.j;
                if (textView7 != null) {
                    textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a2), CharSequence.class, "com.byted.broadcast.lite"));
                    textView7.setVisibility(0);
                    int intValue3 = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_select_group_btn, "drawable", "ttlive_bg_live_gray_select_group_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                    int intValue4 = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN_RTL, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_gray_select_group_rtl_btn, "drawable", "ttlive_bg_live_gray_select_group_rtl_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                    if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView7.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                        intValue3 = intValue4;
                    }
                    textView7.setBackgroundResource(intValue3);
                }
                int intValue5 = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_EMPTY_SEND_VIEW_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_normal_btn, "drawable", "ttlive_bg_live_red_normal_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                TextView textView8 = this.i;
                if (textView8 != null) {
                    textView8.setBackgroundResource(intValue5);
                }
                TextView textView9 = this.i;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                TextView textView10 = this.e;
                if (textView10 != null) {
                    textView10.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
                }
                a(this.p, true);
            } else {
                int intValue6 = ((Number) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_EMPTY_SEND_VIEW_ICON, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_normal_btn, "drawable", "ttlive_bg_live_red_normal_btn"))), Number.class, "com.byted.broadcast.lite")).intValue();
                TextView textView11 = this.i;
                if (textView11 != null) {
                    textView11.setBackgroundResource(intValue6);
                }
                TextView textView12 = this.i;
                if (textView12 != null) {
                    textView12.setVisibility(0);
                }
                TextView textView13 = this.j;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                TextView textView14 = this.e;
                if (textView14 != null) {
                    textView14.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
                }
                a(1, true);
            }
            if (aVar == null && f()) {
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_SHOW_SPECIAL_RECHARGE_GUIDE, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    TextView textView15 = this.g;
                    if (textView15 != null) {
                        textView15.setVisibility(8);
                    }
                    View view = this.h;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    TextView textView16 = this.e;
                    if (textView16 != null) {
                        textView16.setVisibility(this.o != r.a.GOLDEN_BEAN ? 0 : 8);
                    }
                    View view2 = this.f;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    TextView textView17 = this.c;
                    if (textView17 != null) {
                        textView17.setVisibility(0);
                    }
                    ImageView imageView = this.d;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    TextView textView18 = this.i;
                    if (textView18 != null) {
                        textView18.setVisibility(0);
                    }
                } else {
                    TextView textView19 = this.g;
                    if (textView19 != null) {
                        textView19.setVisibility(0);
                    }
                    View view3 = this.h;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    TextView textView20 = this.e;
                    if (textView20 != null) {
                        textView20.setVisibility(8);
                    }
                    View view4 = this.f;
                    if (view4 != null) {
                        view4.setVisibility(4);
                    }
                    TextView textView21 = this.c;
                    if (textView21 != null) {
                        textView21.setVisibility(4);
                    }
                    ImageView imageView2 = this.d;
                    if (imageView2 != null) {
                        imageView2.setVisibility(4);
                    }
                    TextView textView22 = this.i;
                    if (textView22 != null) {
                        textView22.setVisibility(4);
                    }
                }
            } else {
                TextView textView23 = this.g;
                if (textView23 != null) {
                    textView23.setVisibility(8);
                }
                View view5 = this.h;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                TextView textView24 = this.e;
                if (textView24 != null) {
                    textView24.setVisibility(this.o != r.a.GOLDEN_BEAN ? 0 : 8);
                }
                TextView textView25 = this.c;
                if (textView25 != null) {
                    textView25.setVisibility(0);
                }
                ImageView imageView3 = this.d;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                TextView textView26 = this.i;
                if (textView26 != null) {
                    textView26.setVisibility(0);
                }
            }
            if (aVar != null && aVar.g()) {
                aVar2 = r.a.GOLDEN_BEAN;
            } else {
                aVar2 = r.a.DIAMOND;
            }
            a(aVar2);
        }
    }

    private final void a(r.a aVar) {
        int mapRes;
        if (this.o == aVar) {
            return;
        }
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.wallet.b walletCenter = iWalletService != null ? iWalletService.walletCenter() : null;
        this.o = aVar;
        int i2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.v1style.e.a[aVar.ordinal()];
        if (i2 == 1) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_golden_bean, "drawable", "ttlive_ic_golden_bean");
            View view = this.f;
            if (view != null) {
                view.setVisibility(TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.w, CharSequence.class, "com.byted.broadcast.lite")) ? 8 : 0);
            }
            TextView textView = this.e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            a(walletCenter);
        } else if (i2 == 2) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_coin, "drawable", "ttlive_ic_coin");
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            a(walletCenter);
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_coin, "drawable", "ttlive_ic_coin");
            View view3 = this.f;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            a(walletCenter);
        }
        DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.a.a()), DiamondConfig.class, "com.byted.broadcast.lite");
        if (diamondConfig.getB() == 2) {
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, diamondConfig.getD());
            return;
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(mapRes);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        com.bytedance.android.live.wallet.b walletCenter;
        l.d(v, v.a);
        if (v.getId() == a().f()) {
            j();
            return;
        }
        if (v.getId() == a().h()) {
            if (this.n == null) {
                IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
                if (((iWalletService == null || (walletCenter = iWalletService.walletCenter()) == null) ? 0L : walletCenter.b()) <= 0) {
                    j();
                    return;
                }
                return;
            }
            h();
            return;
        }
        if (v.getId() == a().j() || v.getId() == a().k()) {
            k();
        } else if (v.getId() == a().l()) {
            h();
        }
    }

    private final void h() {
        if (this.y.a((com.bytedance.android.live.core.utils.a.a<Boolean>) ZeusTransformUtils.preCheckCast(new i(), com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite")) || !this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(7, null))) {
            return;
        }
        b(this.n);
    }

    private final void a(com.bytedance.android.live.wallet.b bVar) {
        com.bytedance.android.livesdk.user.f user;
        com.bytedance.android.livesdk.user.f user2;
        com.bytedance.android.live.wallet.b bVar2 = (com.bytedance.android.live.wallet.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.wallet.b_.class, "com.byted.broadcast.lite");
        Object obj = 0L;
        if (this.o == r.a.GOLDEN_BEAN) {
            TextView textView = this.c;
            if (textView != null) {
                IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                if (iUserService != null && (user2 = iUserService.user()) != null && user2.d() && bVar2 != null) {
                    obj = Integer.valueOf(bVar2.d());
                }
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(obj.toString(), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            IUserService iUserService2 = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService2 != null && (user = iUserService2.user()) != null && user.d()) {
                obj = bVar2 != null ? Long.valueOf(bVar2.b()) : null;
            }
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(obj), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (isViewValid()) {
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            a(iWalletService != null ? iWalletService.walletCenter() : null);
            a(this.n);
        }
    }

    public final void a(com.bytedance.android.livesdk.event.i iVar) {
        com.bytedance.android.live.wallet.b walletCenter;
        l.d(iVar, "event");
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null && (walletCenter = iWalletService.walletCenter()) != null) {
            walletCenter.c();
        }
        a(this.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(8, null));
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.i(null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    private final void k() {
        ListPopupWindow listPopupWindow = this.l;
        if (listPopupWindow != null) {
            if (listPopupWindow == null) {
                l.a();
            }
            if (listPopupWindow.isShowing()) {
                return;
            }
        }
        if (this.l == null) {
            g();
        }
        Context context = this.context;
        l.b(context, "context");
        Drawable drawable = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_panel_gift_group_arrow_top, "drawable", "ttlive_ic_panel_gift_group_arrow_top"));
        l.b(drawable, "icPanelGiftGroupArrowTop");
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        TextView textView = this.j;
        if (textView != null && textView.getId() == a().k()) {
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setCompoundDrawables(drawable, null, null, null);
            }
        } else {
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setCompoundDrawables(null, null, drawable, null);
            }
        }
        ListPopupWindow listPopupWindow2 = this.l;
        if (listPopupWindow2 != null) {
            listPopupWindow2.show();
        }
        Context context2 = this.context;
        l.b(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        ListPopupWindow listPopupWindow3 = this.l;
        ListView listView = listPopupWindow3 != null ? listPopupWindow3.getListView() : null;
        if (listView != null) {
            listView.setVerticalScrollBarEnabled(false);
            Boolean d2 = ((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).d();
            if (d2 != null) {
                if (d2.booleanValue()) {
                    listView.setPadding(0, (int) bs.b(this.context, 6.0f), 0, (int) bs.b(this.context, 6.0f));
                } else {
                    listView.setDivider((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(resources.getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_group_count_popup_divider, "color", "ttlive_gift_group_count_popup_divider"))), Drawable.class, "com.byted.broadcast.lite"));
                    listView.setDividerHeight(resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_group_count_popup_divider_height, "dimen", "ttlive_gift_group_count_popup_divider_height")));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, boolean z) {
        this.p = i2;
        TextView textView = this.j;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i2), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (z) {
            com.bytedance.android.livesdk.gift.platform.core.model.b bVar = new com.bytedance.android.livesdk.gift.platform.core.model.b();
            bVar.a = i2;
            this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(10, bVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a<?> aVar) {
        if (aVar == null || !aVar.c()) {
            return;
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        SpecialCombView specialCombView = this.k;
        if (specialCombView != null) {
            specialCombView.setVisibility(0);
        }
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        SpecialCombView specialCombView2 = this.k;
        if (specialCombView2 != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(specialCombView2, "progress", 360.0f, 0.0f).setDuration(this.q.intValue() * 1000);
            this.r = duration;
            if (duration != null) {
                duration.start();
            }
            specialCombView2.startScaleAnim(this.q.intValue() * 1000, null);
        }
        if (this.s.hasMessages(1001)) {
            this.s.removeMessages(1001);
        }
        this.s.sendEmptyMessageDelayed(1001, this.q.intValue() * 1000);
    }

    private final void l() {
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        if (this.s.hasMessages(1001)) {
            this.s.removeMessages(1001);
            this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(12, null));
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setVisibility(0);
        }
        SpecialCombView specialCombView = this.k;
        if (specialCombView != null) {
            specialCombView.setVisibility(8);
        }
        a(this.n, true);
    }

    public void handleMsg(Message msg) {
        ObjectAnimator objectAnimator;
        l.d(msg, "msg");
        if (msg.what == 1001) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setVisibility(0);
            }
            SpecialCombView specialCombView = this.k;
            if (specialCombView != null) {
                specialCombView.setVisibility(8);
            }
            ObjectAnimator objectAnimator2 = this.r;
            if (objectAnimator2 != null && objectAnimator2.isStarted() && (objectAnimator = this.r) != null) {
                objectAnimator.cancel();
            }
            this.y.a(new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d(12, null));
            a(this.n, true);
        }
    }

    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        if (this.s.hasMessages(1001)) {
            this.s.removeMessages(1001);
        }
        Disposable disposable2 = this.u;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.u) != null) {
            disposable.dispose();
        }
        this.y.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        if (!this.v.isDisposed()) {
            this.v.dispose();
        }
        SpecialCombView specialCombView = this.k;
        if (specialCombView != null) {
            specialCombView.release();
        }
    }
}
