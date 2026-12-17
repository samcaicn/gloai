package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.GiftTip;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper.CustomGiftHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper.GiftImageMaskHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: DefaultGiftViewHolderNewKt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0088\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\bH\u0002J\u0014\u0010L\u001a\u00020H2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030'H\u0016J\b\u0010N\u001a\u00020HH\u0002J\b\u0010O\u001a\u00020HH\u0002J\u0006\u0010P\u001a\u00020HJ\u001a\u0010Q\u001a\u00020H2\n\u0010R\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010S\u001a\u00020\rJ\b\u0010T\u001a\u00020+H\u0016J\n\u0010U\u001a\u0004\u0018\u00010-H\u0016J\b\u0010V\u001a\u00020HH\u0016J\b\u0010W\u001a\u00020HH\u0002J\b\u0010X\u001a\u00020\rH\u0002J\b\u0010Y\u001a\u00020HH\u0002J\b\u0010Z\u001a\u00020\rH\u0002J\b\u0010[\u001a\u00020HH\u0002J\u0014\u0010\\\u001a\u00020H2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030'H\u0002J\b\u0010]\u001a\u00020HH\u0002J\b\u0010^\u001a\u00020HH\u0002J\u0014\u0010_\u001a\u00020H2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030'H\u0002J\b\u0010`\u001a\u00020HH\u0002J\b\u0010a\u001a\u00020HH\u0002J\b\u0010b\u001a\u00020HH\u0016J\u0014\u0010c\u001a\u00020H2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030'H\u0002J\b\u0010d\u001a\u00020\rH\u0002J\u0018\u0010e\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u00032\u0006\u0010f\u001a\u00020gH\u0002J\u0010\u0010h\u001a\u00020H2\u0006\u0010J\u001a\u00020\u0003H\u0002J\u0010\u0010i\u001a\u00020H2\u0006\u0010J\u001a\u00020\u0003H\u0002J\b\u0010j\u001a\u00020HH\u0002J\b\u0010k\u001a\u00020HH\u0016J\b\u0010l\u001a\u00020HH\u0002J\u0010\u0010m\u001a\u00020H2\u0006\u0010K\u001a\u00020\bH\u0016J\u0010\u0010n\u001a\u00020H2\u0006\u0010J\u001a\u00020\u0003H\u0002J\b\u0010o\u001a\u00020HH\u0016J\b\u0010p\u001a\u00020HH\u0016J2\u0010q\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u00032\b\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010I\u001a\u00020\b2\u0006\u0010r\u001a\u00020\b2\u0006\u0010K\u001a\u00020\bH\u0002J\b\u0010s\u001a\u00020HH\u0002J\b\u0010t\u001a\u00020HH\u0002J\u0014\u0010u\u001a\u00020H2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030'H\u0002J\b\u0010v\u001a\u00020HH\u0002J\u0010\u0010w\u001a\u00020H2\u0006\u0010x\u001a\u00020yH\u0002J\u0010\u0010z\u001a\u00020H2\u0006\u0010{\u001a\u00020|H\u0002J\u0010\u0010}\u001a\u00020H2\u0006\u0010~\u001a\u00020\rH\u0002J\b\u0010\u007f\u001a\u00020HH\u0016J\u0011\u0010\u0080\u0001\u001a\u00020H2\u0006\u0010{\u001a\u00020|H\u0002J\t\u0010\u0081\u0001\u001a\u00020\rH\u0002J\t\u0010\u0082\u0001\u001a\u00020\rH\u0016J\t\u0010\u0083\u0001\u001a\u00020HH\u0002J\u0013\u0010\u0084\u0001\u001a\u00020H2\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0016J\t\u0010\u0087\u0001\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0018\"\u0004\b1\u00102R\u0011\u00103\u001a\u000204¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0089\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleSweepGiftViewHolder;", "itemView", "Landroid/view/View;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Landroid/view/View;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "LONG_CLICK_TIME", "", "buffLevel", "getBuffLevel", "()I", "canTriggerGroup", "", "diamondCount", "getDiamondCount", "dynamicImgForSelected", "Lcom/bytedance/android/live/base/model/ImageModel;", "getDynamicImgForSelected", "()Lcom/bytedance/android/live/base/model/ImageModel;", "enableAvatarLogo", "hasLogedDefaulted", "hasLogedTab", "isSupportGroup", "()Z", "isSupportLongPressCombo", "mAvatarLabelView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mAvatarView", "mComboView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "getMComboView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mContainerView", "getMContainerView", "()Landroid/view/View;", "mCurrentShowPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "mDiamondTv", "Landroid/widget/TextView;", "mGiftImageMaskHelper", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper;", "mGiftImageMaskView", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;", "mGiftLockIcon", "mIsEnable", "getMIsEnable", "setMIsEnable", "(Z)V", "mLabelView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftLabelTextView;", "getMLabelView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftLabelTextView;", "mLeftDiamondIv", "mLeftLogoHeight", "", "mLeftLogoIv", "mOnceTouchFinish", "mOperationTv", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftCountDownTextView;", "getMOperationTv", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftCountDownTextView;", "mSendGiftView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationView;", "mTime", "mTimeDisposable", "Lio/reactivex/disposables/Disposable;", "mViewModel", "unitTime", "ClickEventManager", "", "clickEvent", v.a, "source", "bindView", "absPanel", "cancel", "cancelHint", "changeGiftStructInfo", "changeIcon", "panel", "needShowChangeIconAnim", "getGiftImageMaskHelper", "getGiftImageMaskView", "handleComboCount", "handleDefaultSelectAnim", "handleDynamicImageForSelect", "handleLocateAnim", "handleNormalSelectAnim", "handleSingleClick", "initCurrentShowPanel", "initDiamondIcon", "initDiamondTv", "initGiftLabel", "initLeftIcon", "initLock", "initOperation", "initSelfAvatar", "isOnSelected", "onPanelTouch", "event", "Landroid/view/MotionEvent;", "onSelectPanel", "onSelectPanelInList", "onSendGiftFinish", "onSendMultiGift", "onSendMultiGiftFinished", "onSingleClick", "onTriggerGroup", "onViewAttachedToWindow", "onViewDetachedFromWindow", "panelTouchEvent", "longClickEvent", "playGiftDownAnim", "playGiftResumeAnim", "resetGift", "sendGroupGuideHint", "setCountDownTime", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "setDisplayLabelText", "giftTip", "Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "setGroupStatus", "isGroup", "setGuideHintHasShown", "setImage", "shouldHideComboView", "shouldShowGuide", "showComboView", "toggleSelected", "type", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "walletHasMoney", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultGiftViewHolderNewKt extends SimpleSweepGiftViewHolder {
    public static final a a = new a(null);
    private final r b;
    private final HSImageView c;
    private final HSImageView d;
    private final HSImageView e;
    private final HSImageView f;
    private final TextView l;
    private final LiveSendGiftAnimationView m;
    private final GiftLabelTextView n;
    private final View o;
    private final GiftCountDownTextView p;
    private final GiftIconMaskView q;
    private final View r;
    private boolean s;
    private float t;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> u;
    private int v;
    private int w;
    private final GiftImageMaskHelper x;
    private final CompositeDisposable y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function0<ab> {
        e() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            DefaultGiftViewHolderNewKt.this.getO().setAlpha(0.32f);
            DefaultGiftViewHolderNewKt.this.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function0<ab> {
        f() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            DefaultGiftViewHolderNewKt.this.getO().setAlpha(0.32f);
            DefaultGiftViewHolderNewKt.this.a(false);
        }
    }

    /* renamed from: c, reason: from getter */
    public final GiftLabelTextView getN() {
        return this.n;
    }

    /* renamed from: d, reason: from getter */
    public final View getO() {
        return this.o;
    }

    /* renamed from: e, reason: from getter */
    public final GiftCountDownTextView getP() {
        return this.p;
    }

    public final void a(boolean z) {
        this.s = z;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.SimpleSweepGiftViewHolder
    /* renamed from: f, reason: from getter */
    public GiftIconMaskView getQ() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.SimpleSweepGiftViewHolder
    /* renamed from: g, reason: from getter */
    public GiftImageMaskHelper getX() {
        return this.x;
    }

    public final LiveGiftComboViewNew h() {
        q<LiveGiftComboWidget> r;
        LiveGiftComboWidget liveGiftComboWidget;
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (r = a2.r()) == null || (liveGiftComboWidget = (LiveGiftComboWidget) ZeusTransformUtils.preCheckCast(r.c(), LiveGiftComboWidget.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return liveGiftComboWidget.b();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        LiveGiftComboViewNew h;
        LiveGiftComboViewNew h2;
        kotlin.jvm.internal.l.d(bVar, "absPanel");
        super.a(bVar);
        c(bVar);
        d(bVar);
        e(bVar);
        if (this.g == null) {
            return;
        }
        l();
        m();
        n();
        o();
        i();
        b(bVar);
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
        kotlin.jvm.internal.l.b(bVar2, "mPanel");
        b.a C = bVar2.C();
        kotlin.jvm.internal.l.b(C, "mPanel.selectType");
        a(C);
        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class)) {
            LiveGiftComboViewNew h3 = h();
            if (h3 != null) {
                h3.setGiftId(bVar.s());
            }
        } else if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
            }
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite");
            if (prop.gift != null && (h = h()) != null) {
                com.bytedance.android.livesdk.gift.model.c cVar = prop.gift;
                kotlin.jvm.internal.l.b(cVar, "prop.gift");
                h.setGiftId(cVar.d());
            }
        }
        LiveGiftComboViewNew h4 = h();
        if (h4 != null) {
            h4.setPanel(bVar);
        }
        if (p() || (h2 = h()) == null) {
            return;
        }
        h2.a();
    }

    private final void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.model.c b2 = CustomGiftHelper.b(cVar);
            if (b2 != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.h, ImageView.class, "com.byted.broadcast.lite"), b2.b());
                TextView textView = this.k;
                kotlin.jvm.internal.l.b(textView, "mGiftNameTv");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(b2.a(), CharSequence.class, "com.byted.broadcast.lite"));
                com.bytedance.android.live.core.b.a.c("CustomSpecialGiftEffects", "show gift id: " + cVar.d() + " relatedid: " + b2.d());
            }
        }
    }

    private final void c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        this.u = bVar;
        if (ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class)) {
            GiftStateMachineConfig.a.C0118a c0118a = (GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite");
            if ((c0118a != null ? c0118a.e() : null) == this.g) {
                GiftStateMachineConfig.a.C0118a c0118a2 = (GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f2 = c0118a2 != null ? c0118a2.f() : null;
                this.u = f2;
                if (f2 == null) {
                    this.u = bVar;
                }
            }
        }
    }

    private final void d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && this.z) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_GIF…L_AND_TAB_SCROLL_OPTIMIZE");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Object y = bVar.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                if (cVar.R() != null && this.b.b()) {
                    com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.e, ImageView.class, "com.byted.broadcast.lite"), cVar.R(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                    this.e.setVisibility(0);
                    return;
                }
            }
        }
        this.e.setVisibility(8);
    }

    private final void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.s = this.n.a(cVar.Q * 1000, cVar.R, (Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));
        this.n.setVisibility(0);
    }

    private final void a(GiftTip giftTip) {
        Spannable a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(giftTip.displayText, "");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.n.setVisibility(8);
            this.f.setVisibility(8);
        } else {
            this.n.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
            this.n.setVisibility(0);
        }
    }

    private final void b(GiftTip giftTip) {
        if (giftTip.perfixImage != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.f, ImageView.class, "com.byted.broadcast.lite"), giftTip.perfixImage, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            this.n.setPadding(an.a(19.0f), 0, an.a(5.0f), 0);
            this.n.setVisibility(0);
            this.f.setVisibility(0);
            return;
        }
        this.f.setVisibility(8);
        this.n.setVisibility(8);
    }

    private final void e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && this.z) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_GIF…L_AND_TAB_SCROLL_OPTIMIZE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_GIF…TAB_SCROLL_OPTIMIZE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Object y = bVar.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                GiftTip giftTip = com.bytedance.android.livesdk.gift.util.a.a(cVar.d()).getGiftTip();
                if (giftTip == null) {
                    this.n.setVisibility(8);
                    this.f.setVisibility(8);
                    return;
                }
                this.n.setPadding(an.a(5.0f), 0, an.a(5.0f), 0);
                if (cVar.Q > 0) {
                    a(cVar);
                } else if (giftTip.perfixImage != null) {
                    if (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.e.a(this.b)) {
                        b(giftTip);
                        a(giftTip);
                    } else {
                        this.n.setVisibility(8);
                        this.f.setVisibility(8);
                    }
                } else if (giftTip.displayText != null) {
                    a(giftTip);
                } else {
                    this.n.setVisibility(8);
                }
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(giftTip.backgroundColor, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                Drawable background = this.n.getBackground();
                if (background == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                }
                ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(giftTip.backgroundColor));
                return;
            }
        }
        this.n.setVisibility(8);
    }

    private final void l() {
        if (this.r == null || this.g == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            Object y = bVar2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            boolean z = (cVar.P() == null || cVar.P().a == 0) ? false : true;
            View view = this.r;
            if (view != null) {
                view.setVisibility(z ? 0 : 8);
            }
        }
    }

    private final void m() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (bVar.t() != null) {
            this.d.setVisibility(0);
            HSImageView hSImageView = this.d;
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            x.a(hSImageView, bVar2.t(), (z.a) ZeusTransformUtils.preCheckCast(new c(), z.a.class, "com.byted.broadcast.lite"));
            return;
        }
        this.d.setVisibility(8);
    }

    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt$initDiamondIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements z.a {
        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        c() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            ViewGroup.LayoutParams layoutParams = DefaultGiftViewHolderNewKt.this.d.getLayoutParams();
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            DefaultGiftViewHolderNewKt.this.d.setLayoutParams(layoutParams);
            DefaultGiftViewHolderNewKt.this.d.setVisibility(0);
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
            DefaultGiftViewHolderNewKt.this.d.setVisibility(8);
        }
    }

    public void i() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_GIF…L_AND_TAB_SCROLL_OPTIMIZE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_GIF…TAB_SCROLL_OPTIMIZE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        this.p.a();
        this.s = true;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            Object y = bVar2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cVar.K(), CharSequence.class, "com.byted.broadcast.lite"))) {
                this.p.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar.K(), CharSequence.class, "com.byted.broadcast.lite"));
                this.p.setVisibility(0);
            }
            if (cVar.Q > 0) {
                this.s = this.p.a(1000 * cVar.Q, cVar.R, (Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
                this.p.setVisibility(0);
            }
            if (cVar.Q <= 0 && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cVar.K(), CharSequence.class, "com.byted.broadcast.lite"))) {
                this.p.setVisibility(8);
            }
        }
        this.o.setAlpha(this.s ? 1.0f : 0.32f);
    }

    private final void n() {
        String a2;
        String str;
        boolean z;
        String str2;
        int j = j();
        if (j > 0) {
            DiamondConfig diamondConfig = (DiamondConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND, DiamondConfig.a.a()), DiamondConfig.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                IGiftDialogStrategy iGiftDialogStrategy = (IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
                kotlin.jvm.internal.l.b(bVar2, "mPanel");
                Object y = bVar2.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                if (iGiftDialogStrategy.a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"))) {
                    a2 = String.valueOf(j) + " " + diamondConfig.getG();
                    str2 = String.valueOf(j) + " " + diamondConfig.getG();
                    str = str2;
                }
            }
            a2 = String.valueOf(j) + " " + diamondConfig.getF();
            str2 = String.valueOf(j) + " " + diamondConfig.getE();
            str = str2;
        } else {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_free, "string", "ttlive_live_free"));
            kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.string.ttlive_live_free)");
            str = a2;
        }
        this.l.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        this.l.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")));
        this.l.requestLayout();
        ImageModel u = u();
        if (u == null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.u;
            u = bVar3 != null ? bVar3.r() : null;
        }
        ImageModel imageModel = u;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar4 = this.g;
        kotlin.jvm.internal.l.b(bVar4, "mPanel");
        boolean z2 = false;
        if (ZeusTransformUtils.instanceOf(bVar4.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar5 = this.g;
            kotlin.jvm.internal.l.b(bVar5, "mPanel");
            Object y2 = bVar5.y();
            if (y2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.P() != null && cVar.P().a == 1) {
                z2 = true;
            }
            this.m.setSendText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(cVar.S(), ""));
            z = z2;
        } else {
            z = false;
        }
        this.m.a(imageModel, str, an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_v2, "string", "ttlive_send_v2")), z);
    }

    public int j() {
        if (ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            if (bVar != null) {
                return ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).a();
            }
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
        kotlin.jvm.internal.l.b(bVar2, "mPanel");
        if (!ZeusTransformUtils.instanceOf(bVar2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return 0;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
        kotlin.jvm.internal.l.b(bVar3, "mPanel");
        Object y = bVar3.y();
        if (y == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
        return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).e();
    }

    private final void o() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (bVar.q() != null) {
            this.c.setVisibility(0);
            HSImageView hSImageView = this.c;
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            x.a(hSImageView, bVar2.q(), (z.a) ZeusTransformUtils.preCheckCast(new d(), z.a.class, "com.byted.broadcast.lite"));
            return;
        }
        this.c.setVisibility(8);
    }

    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt$initLeftIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements z.a {
        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
        }

        d() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            if (i == 0 || i2 == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = DefaultGiftViewHolderNewKt.this.c.getLayoutParams();
            layoutParams.width = (int) (i * (DefaultGiftViewHolderNewKt.this.t / i2));
            DefaultGiftViewHolderNewKt.this.c.setLayoutParams(layoutParams);
        }
    }

    private final boolean p() {
        if (ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            if (bVar == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            }
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).e()) {
                return true;
            }
        }
        return false;
    }

    public void a(b.a aVar) {
        GiftContext a2;
        kotlin.jvm.internal.l.d(aVar, "type");
        LiveGiftComboViewNew h = h();
        if (h != null) {
            h.b();
        }
        LiveGiftComboViewNew h2 = h();
        if (h2 != null) {
            h2.setVisibility(8);
        }
        if (aVar != b.a.IDLE && (a2 = com.bytedance.android.livesdk.gift.util.a.a()) != null) {
            a2.v().a(Integer.valueOf(getLayoutPosition()));
        }
        LiveAccessibilityHelper.a(this.itemView, "", true, true);
        int i = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.e.a[aVar.ordinal()];
        if (i == 1) {
            this.g.B();
            GiftLogUtils.a(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), this.g.y(), getLayoutPosition(), this.b.e(), this.b.f(), q());
            return;
        }
        if (i == 2) {
            r();
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (bVar.w() && this.v == 0 && this.w == 0) {
                GiftPage h3 = com.bytedance.android.livesdk.gift.util.f.h();
                int i2 = h3 != null ? h3.pageType : 1;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
                kotlin.jvm.internal.l.b(bVar2, "mPanel");
                GiftLogUtils.a(bVar2.y(), i2, getLayoutPosition(), this.b.e(), this.b.f());
                this.v++;
                return;
            }
            return;
        }
        if (i == 3) {
            s();
            if (this.w == 0) {
                GiftPage h4 = com.bytedance.android.livesdk.gift.util.f.h();
                int i3 = h4 != null ? h4.pageType : 1;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
                kotlin.jvm.internal.l.b(bVar3, "mPanel");
                GiftLogUtils.a(bVar3.y(), i3, getLayoutPosition(), this.b.e(), this.b.f());
                this.w++;
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.m.getVisibility() != 0) {
                this.m.setVisibility(0);
                this.o.setVisibility(8);
                LiveGiftComboViewNew h5 = h();
                if (h5 != null) {
                    h5.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        this.m.setVisibility(8);
        this.m.c();
        this.o.setVisibility(0);
        LiveAccessibilityHelper.a(this.itemView, "", false, true);
    }

    private final boolean q() {
        boolean z = false;
        if (this.m.getVisibility() != 0) {
            this.m.setVisibility(0);
            z = t();
            if (!z) {
                this.m.a(1.06f);
                this.o.setVisibility(8);
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            b(bVar.z());
            v();
        }
        return z;
    }

    private final void r() {
        if (this.m.getVisibility() != 0) {
            this.m.setVisibility(0);
            if (t()) {
                return;
            }
            this.m.a();
            this.o.setVisibility(8);
        }
    }

    private final void s() {
        if (this.m.getVisibility() != 0) {
            this.m.setVisibility(0);
            if (t()) {
                return;
            }
            this.m.a();
            this.o.setVisibility(8);
        }
    }

    private final boolean t() {
        this.o.setVisibility(8);
        ImageModel u = u();
        if (u == null || !Lists.notEmpty(u.mUrls)) {
            return false;
        }
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((String) ZeusTransformUtils.preCheckCast(u.mUrls.get(0), String.class, "com.byted.broadcast.lite")).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        kotlin.jvm.internal.l.b(j, "Fresco.newDraweeControll…\n                .build()");
        com.facebook.drawee.g.a aVar = (com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite");
        HSImageView giftImage = this.m.getGiftImage();
        if (giftImage != null) {
            giftImage.setController(aVar);
        }
        this.m.a(1.06f, (Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt$handleDynamicImageForSelect$listener$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            HSImageView giftImage;
            com.facebook.drawee.g.a controller;
            Animatable r;
            com.facebook.drawee.g.a controller2;
            kotlin.jvm.internal.l.d(animation, "animation");
            HSImageView giftImage2 = DefaultGiftViewHolderNewKt.this.m.getGiftImage();
            Animatable animatable = null;
            if ((giftImage2 != null ? giftImage2.getController() : null) != null) {
                HSImageView giftImage3 = DefaultGiftViewHolderNewKt.this.m.getGiftImage();
                if (giftImage3 != null && (controller2 = giftImage3.getController()) != null) {
                    animatable = controller2.r();
                }
                if (animatable == null || (giftImage = DefaultGiftViewHolderNewKt.this.m.getGiftImage()) == null || (controller = giftImage.getController()) == null || (r = controller.r()) == null) {
                    return;
                }
                r.start();
            }
        }
    }

    private final ImageModel u() {
        com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            Object y = bVar2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            return ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).Q();
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
        kotlin.jvm.internal.l.b(bVar3, "mPanel");
        if (ZeusTransformUtils.instanceOf(bVar3.y(), Prop.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar4 = this.g;
            kotlin.jvm.internal.l.b(bVar4, "mPanel");
            Object y2 = bVar4.y();
            if (y2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
            }
            cVar = ((Prop) ZeusTransformUtils.preCheckCast(y2, Prop.class, "com.byted.broadcast.lite")).gift;
        }
        if (cVar != null) {
            return cVar.Q();
        }
        return null;
    }

    private final void b(boolean z) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        boolean z2 = false;
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            Object y = bVar2.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            if (cVar.P() != null && cVar.P().a == 1) {
                z2 = true;
            }
            this.m.a(z, z2);
        } else {
            this.m.a(z, false);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
        kotlin.jvm.internal.l.b(bVar3, "mPanel");
        bVar3.a(z);
    }

    private final void v() {
        LiveGiftComboViewNew h = h();
        if (h != null) {
            h.setVisibility(8);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.c(bVar), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, boolean z) {
        kotlin.jvm.internal.l.d(bVar, "panel");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = this.u;
        if (bVar2 == null || bVar2.s() != bVar.s()) {
            if (z) {
                LiveSendGiftAnimationView liveSendGiftAnimationView = this.m;
                ImageModel r = bVar.r();
                int i = bVar.c;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.u;
                liveSendGiftAnimationView.a(r, i < (bVar3 != null ? bVar3.c : 0));
            }
            this.u = bVar;
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a() {
        this.p.a();
        this.x.b();
        this.y.clear();
        super.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void b() {
        super.b();
        i();
    }

    /* compiled from: DefaultGiftViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt$Companion;", "", "()V", "COMBO_PANEL_TOUCH", "", "EVENT_SELECT_PANEL", "EVENT_SEND_MULTIGIFT", "EVENT_SEND_SINGLE_GIFT", "EVENT_TIRGGER_GROUP", "GUIDE_MIN_MONEY", "PANEL_TOUCH", "SELECTED_PANEL_TOUCH", "SHAKE_DISTANCE", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
