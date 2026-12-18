package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.GiftTip;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationViewWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.SimpleSweepGiftViewHolder;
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
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: VerticalGiftViewHolderOptimize.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\bH\u0002J\u0014\u0010K\u001a\u00020G2\n\u0010L\u001a\u0006\u0012\u0002\b\u00030&H\u0016J\b\u0010M\u001a\u00020GH\u0002J\u0006\u0010N\u001a\u00020GJ\u001a\u0010O\u001a\u00020G2\n\u0010P\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010Q\u001a\u00020\rJ\b\u0010R\u001a\u00020*H\u0016J\n\u0010S\u001a\u0004\u0018\u00010,H\u0016J\b\u0010T\u001a\u00020GH\u0016J\b\u0010U\u001a\u00020GH\u0002J\b\u0010V\u001a\u00020\rH\u0002J\b\u0010W\u001a\u00020GH\u0002J\b\u0010X\u001a\u00020\rH\u0002J\b\u0010Y\u001a\u00020GH\u0002J\u0014\u0010Z\u001a\u00020G2\n\u0010L\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\b\u0010[\u001a\u00020GH\u0002J\b\u0010\\u001a\u00020GH\u0002J\u0014\u0010]\u001a\u00020G2\n\u0010L\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\b\u0010^\u001a\u00020GH\u0002J\b\u0010_\u001a\u00020GH\u0002J\b\u0010`\u001a\u00020GH\u0016J\b\u0010a\u001a\u00020\rH\u0002J\u0018\u0010b\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010e\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0003H\u0002J\u0010\u0010f\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0003H\u0002J\b\u0010g\u001a\u00020GH\u0002J\b\u0010h\u001a\u00020GH\u0016J\b\u0010i\u001a\u00020GH\u0002J\u0010\u0010j\u001a\u00020G2\u0006\u0010J\u001a\u00020\bH\u0016J\u0010\u0010k\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0003H\u0002J\b\u0010l\u001a\u00020GH\u0016J\b\u0010m\u001a\u00020GH\u0016J2\u0010n\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u00032\b\u0010c\u001a\u0004\u0018\u00010d2\u0006\u0010H\u001a\u00020\b2\u0006\u0010o\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0002J\b\u0010p\u001a\u00020GH\u0002J\b\u0010q\u001a\u00020GH\u0002J\u0014\u0010r\u001a\u00020G2\n\u0010L\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\b\u0010s\u001a\u00020GH\u0002J\u0010\u0010t\u001a\u00020G2\u0006\u0010u\u001a\u00020vH\u0002J\u0010\u0010w\u001a\u00020G2\u0006\u0010x\u001a\u00020yH\u0002J\u0010\u0010z\u001a\u00020G2\u0006\u0010{\u001a\u00020\rH\u0002J\b\u0010|\u001a\u00020GH\u0016J\u0010\u0010}\u001a\u00020G2\u0006\u0010x\u001a\u00020yH\u0002J\b\u0010~\u001a\u00020\rH\u0002J\b\u0010\u007f\u001a\u00020\rH\u0016J\t\u0010\u0080\u0001\u001a\u00020GH\u0002J\u0013\u0010\u0081\u0001\u001a\u00020G2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0016J\t\u0010\u0084\u0001\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u00101R\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u000e\u00106\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010;\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b=\u0010>R\u000e\u0010A\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/SimpleSweepGiftViewHolder;", "itemView", "Landroid/view/View;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Landroid/view/View;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "LONG_CLICK_TIME", "", "buffLevel", "getBuffLevel", "()I", "canTriggerGroup", "", "diamondCount", "getDiamondCount", "dynamicImgForSelected", "Lcom/bytedance/android/live/base/model/ImageModel;", "getDynamicImgForSelected", "()Lcom/bytedance/android/live/base/model/ImageModel;", "enableAvatarLogo", "hasLogedDefaulted", "hasLogedTab", "isSupportGroup", "()Z", "isSupportLongPressCombo", "mAvatarLabelView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mComboView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "getMComboView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mContainerView", "getMContainerView", "()Landroid/view/View;", "mCurrentShowPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "mDiamondTv", "Landroid/widget/TextView;", "mGiftImageMaskHelper", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper;", "mGiftImageMaskView", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;", "mGiftLockIcon", "mIsEnable", "getMIsEnable", "setMIsEnable", "(Z)V", "mLabelView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftLabelTextView;", "getMLabelView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/GiftLabelTextView;", "mLeftDiamondIv", "mLeftLogoHeight", "", "mLeftLogoIv", "mOnceTouchFinish", "mSendGiftView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationViewWrapper;", "getMSendGiftView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationViewWrapper;", "mSendGiftView$delegate", "Lkotlin/Lazy;", "mTime", "mTimeDisposable", "Lio/reactivex/disposables/Disposable;", "mViewModel", "unitTime", "ClickEventManager", "", "clickEvent", v.a, "source", "bindView", "absPanel", "cancel", "changeGiftStructInfo", "changeIcon", "panel", "needShowChangeIconAnim", "getGiftImageMaskHelper", "getGiftImageMaskView", "handleComboCount", "handleDefaultSelectAnim", "handleDynamicImageForSelect", "handleLocateAnim", "handleNormalSelectAnim", "handleSingleClick", "initCurrentShowPanel", "initDiamondIcon", "initDiamondTv", "initGiftLabel", "initLeftIcon", "initLock", "initOperation", "isOnSelected", "onPanelTouch", "event", "Landroid/view/MotionEvent;", "onSelectPanel", "onSelectPanelInList", "onSendGiftFinish", "onSendMultiGift", "onSendMultiGiftFinished", "onSingleClick", "onTriggerGroup", "onViewAttachedToWindow", "onViewDetachedFromWindow", "panelTouchEvent", "longClickEvent", "playGiftDownAnim", "playGiftResumeAnim", "resetGift", "sendGroupGuideHint", "setCountDownTime", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "setDisplayLabelText", "giftTip", "Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "setGroupStatus", "isGroup", "setGuideHintHasShown", "setImage", "shouldHideComboView", "shouldShowGuide", "showComboView", "toggleSelected", "type", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "walletHasMoney", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VerticalGiftViewHolderOptimize extends SimpleSweepGiftViewHolder {
    public static final a a = new a(null);
    private final GiftImageMaskHelper A;
    private final CompositeDisposable B;
    private boolean C;
    private boolean D;
    private final int b;
    private final int c;
    private final r d;
    private final HSImageView e;
    private final HSImageView f;
    private final HSImageView l;
    private final TextView m;
    private final kotlin.g n;
    private final GiftLabelTextView o;
    private final View p;
    private final GiftIconMaskView q;
    private final View r;
    private boolean s;
    private float t;
    private int u;
    private boolean v;
    private Disposable w;
    private com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> x;
    private int y;
    private int z;

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveSendGiftAnimationViewWrapper q() {
        return (LiveSendGiftAnimationViewWrapper) ZeusTransformUtils.preCheckCast(this.n.a(), LiveSendGiftAnimationViewWrapper.class, "com.byted.broadcast.lite");
    }

    public void i() {
    }

    public void p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "success", "", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements com.bytedance.android.live.core.utils.a.a<Boolean> {
        public static final j a = new j();

        j() {
        }

        public final void a(Boolean bool) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function0<ab> {
        m() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            VerticalGiftViewHolderOptimize.this.getP().setAlpha(0.32f);
            VerticalGiftViewHolderOptimize.this.a(false);
        }
    }

    public static final /* synthetic */ void a(VerticalGiftViewHolderOptimize verticalGiftViewHolderOptimize, Disposable disposable) {
        verticalGiftViewHolderOptimize.w = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalGiftViewHolderOptimize(View view, r rVar) {
        super(view);
        kotlin.jvm.internal.l.d(view, "itemView");
        kotlin.jvm.internal.l.d(rVar, "viewModel");
        this.b = 500;
        this.c = 20;
        this.d = rVar;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.left_logo, "id", "left_logo"));
        kotlin.jvm.internal.l.b(findViewById, "itemView.findViewById(R.id.left_logo)");
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond_left_icon, "id", "diamond_left_icon"));
        kotlin.jvm.internal.l.b(findViewById2, "itemView.findViewById(R.id.diamond_left_icon)");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById2, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_logo_for_label, "id", "avatar_logo_for_label"));
        kotlin.jvm.internal.l.b(findViewById3, "itemView.findViewById(R.id.avatar_logo_for_label)");
        this.l = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById3, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond"));
        kotlin.jvm.internal.l.b(findViewById4, "itemView.findViewById(R.id.diamond)");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        this.n = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new f(view), Function0.class, "com.byted.broadcast.lite"));
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_label, "id", "gift_label"));
        kotlin.jvm.internal.l.b(findViewById5, "itemView.findViewById(R.id.gift_label)");
        this.o = (GiftLabelTextView) ZeusTransformUtils.preCheckCast(findViewById5, GiftLabelTextView.class, "com.byted.broadcast.lite");
        View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.container_view, "id", "container_view"));
        kotlin.jvm.internal.l.b(findViewById6, "itemView.findViewById(R.id.container_view)");
        this.p = findViewById6;
        View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_image_mask_view, "id", "gift_image_mask_view"));
        kotlin.jvm.internal.l.b(findViewById7, "itemView.findViewById(R.id.gift_image_mask_view)");
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(findViewById7, GiftIconMaskView.class, "com.byted.broadcast.lite");
        this.q = giftIconMaskView;
        View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_lock_icon, "id", "gift_lock_icon"));
        kotlin.jvm.internal.l.b(findViewById8, "itemView.findViewById(R.id.gift_lock_icon)");
        this.r = findViewById8;
        this.s = true;
        this.v = true;
        this.B = new CompositeDisposable();
        this.C = true;
        this.D = true;
        view.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                kotlin.jvm.internal.l.d(view2, v.a);
                kotlin.jvm.internal.l.d(motionEvent, "event");
                return VerticalGiftViewHolderOptimize.this.a(view2, motionEvent);
            }
        }, View.OnTouchListener.class, "com.byted.broadcast.lite"));
        this.t = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 13.0f);
        HSImageView hSImageView = this.h;
        kotlin.jvm.internal.l.b(hSImageView, "mGiftIconIv");
        this.A = new GiftImageMaskHelper(giftIconMaskView, (View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveSendGiftAnimationViewWrapper;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<LiveSendGiftAnimationViewWrapper> {
        final /* synthetic */ View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(View view) {
            super(0);
            this.a = view;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSendGiftAnimationViewWrapper invoke() {
            return new LiveSendGiftAnimationViewWrapper((ViewStub) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.send_gift_animation_view, "id", "send_gift_animation_view")), ViewStub.class, "com.byted.broadcast.lite"));
        }
    }

    /* renamed from: c, reason: from getter */
    public final GiftLabelTextView getO() {
        return this.o;
    }

    /* renamed from: d, reason: from getter */
    public final View getP() {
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
    public GiftImageMaskHelper getA() {
        return this.A;
    }

    public final LiveGiftComboViewNew e() {
        q<LiveGiftComboWidget> r;
        LiveGiftComboWidget liveGiftComboWidget;
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (r = a2.r()) == null || (liveGiftComboWidget = (LiveGiftComboWidget) ZeusTransformUtils.preCheckCast(r.c(), LiveGiftComboWidget.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return liveGiftComboWidget.b();
    }

    private final void r() {
        q<LiveGiftComboWidget> r;
        LiveGiftComboWidget liveGiftComboWidget;
        int[] iArr = new int[2];
        this.p.getLocationInWindow(iArr);
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (r = a2.r()) == null || (liveGiftComboWidget = (LiveGiftComboWidget) ZeusTransformUtils.preCheckCast(r.c(), LiveGiftComboWidget.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        liveGiftComboWidget.a(iArr[0], iArr[1]);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        LiveGiftComboViewNew e2;
        LiveGiftComboViewNew e3;
        kotlin.jvm.internal.l.d(bVar, "absPanel");
        super.a(bVar);
        c(bVar);
        d(bVar);
        if (this.g == null) {
            return;
        }
        s();
        t();
        u();
        v();
        i();
        b(bVar);
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
        kotlin.jvm.internal.l.b(bVar2, "mPanel");
        b.a C = bVar2.C();
        kotlin.jvm.internal.l.b(C, "mPanel.selectType");
        a(C);
        if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.f.class)) {
            LiveGiftComboViewNew e4 = e();
            if (e4 != null) {
                e4.setGiftId(bVar.s());
            }
        } else if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
            }
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite");
            if (prop.gift != null && (e2 = e()) != null) {
                com.bytedance.android.livesdk.gift.model.c cVar = prop.gift;
                kotlin.jvm.internal.l.b(cVar, "prop.gift");
                e2.setGiftId(cVar.d());
            }
        }
        LiveGiftComboViewNew e5 = e();
        if (e5 != null) {
            e5.setPanel(bVar);
        }
        if (A() || (e3 = e()) == null) {
            return;
        }
        e3.a();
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
                com.bytedance.android.live.core.b_.a.c("CustomSpecialGiftEffects", "show gift id: " + cVar.d() + " relatedid: " + b2.d());
            }
        }
    }

    private final void c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        this.x = bVar;
        if (ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class)) {
            GiftStateMachineConfig.a.C0118a c0118a = (GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite");
            if ((c0118a != null ? c0118a.e() : null) == this.g) {
                GiftStateMachineConfig.a.C0118a c0118a2 = (GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f2 = c0118a2 != null ? c0118a2.f() : null;
                this.x = f2;
                if (f2 == null) {
                    this.x = bVar;
                }
            }
        }
    }

    private final void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        this.s = this.o.a(cVar.Q * 1000, cVar.R, (Function0) ZeusTransformUtils.preCheckCast(new m(), Function0.class, "com.byted.broadcast.lite"));
        this.o.setVisibility(0);
    }

    public final void h() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        d(bVar);
    }

    private final void a(GiftTip giftTip) {
        Spannable a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(giftTip.displayText, "");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.o.setVisibility(8);
            this.l.setVisibility(8);
        } else {
            this.o.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
            this.o.setVisibility(0);
        }
    }

    private final void b(GiftTip giftTip) {
        if (giftTip.perfixImage != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(this.l, ImageView.class, "com.byted.broadcast.lite"), giftTip.perfixImage, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            this.o.setPadding(an.a(19.0f), 0, an.a(5.0f), 0);
            this.o.setVisibility(0);
            this.l.setVisibility(0);
            return;
        }
        this.l.setVisibility(8);
        this.o.setVisibility(8);
    }

    private final void d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        if (ZeusTransformUtils.instanceOf(bVar.y(), com.bytedance.android.livesdk.gift.model.c.class) && this.D) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
            GiftTip giftTip = com.bytedance.android.livesdk.gift.util.a.a(cVar.d()).getGiftTip();
            if (giftTip == null) {
                this.o.setVisibility(8);
                this.l.setVisibility(8);
                return;
            }
            this.o.setPadding(an.a(5.0f), 0, an.a(5.0f), 0);
            if (cVar.Q > 0) {
                a(cVar);
            } else if (giftTip.perfixImage != null) {
                if (com.bytedance.android.livesdk.gift.platform.business.dialog.v2.e.a(this.d)) {
                    b(giftTip);
                    a(giftTip);
                } else {
                    this.o.setVisibility(8);
                    this.l.setVisibility(8);
                }
            } else if (giftTip.displayText != null) {
                a(giftTip);
            } else {
                this.o.setVisibility(8);
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(giftTip.backgroundColor, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Drawable background = this.o.getBackground();
            if (background == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            }
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(giftTip.backgroundColor));
            return;
        }
        this.o.setVisibility(8);
    }

    private final void s() {
        if (this.g != null) {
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
                this.r.setVisibility(cVar.P() != null && cVar.P().a != 0 ? 0 : 8);
            }
        }
    }

    private final void t() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (bVar.t() != null) {
            this.f.setVisibility(0);
            HSImageView hSImageView = this.f;
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            x.a(hSImageView, bVar2.t(), this.f.getWidth(), this.f.getHeight(), (z.a) ZeusTransformUtils.preCheckCast(new d(), z.a.class, "com.byted.broadcast.lite"));
            return;
        }
        this.f.setVisibility(8);
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$initDiamondIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements z.a {
        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        d() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            ViewGroup.LayoutParams layoutParams = VerticalGiftViewHolderOptimize.this.f.getLayoutParams();
            layoutParams.width = (int) (layoutParams.height * (i / i2));
            VerticalGiftViewHolderOptimize.this.f.setLayoutParams(layoutParams);
            VerticalGiftViewHolderOptimize.this.f.setVisibility(0);
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
            VerticalGiftViewHolderOptimize.this.f.setVisibility(8);
        }
    }

    private final void u() {
        String a2;
        String str;
        boolean z;
        String str2;
        int j2 = j();
        if (j2 > 0) {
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
                    a2 = String.valueOf(j2) + " " + diamondConfig.getG();
                    str2 = String.valueOf(j2) + " " + diamondConfig.getG();
                    str = str2;
                }
            }
            a2 = String.valueOf(j2) + " " + diamondConfig.getF();
            str2 = String.valueOf(j2) + " " + diamondConfig.getE();
            str = str2;
        } else {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_free, "string", "ttlive_live_free"));
            kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.string.ttlive_live_free)");
            str = a2;
        }
        this.m.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        this.m.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond")));
        this.m.requestLayout();
        ImageModel F = F();
        if (F == null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.x;
            F = bVar3 != null ? bVar3.r() : null;
        }
        ImageModel imageModel = F;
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
            z = z2;
        } else {
            z = false;
        }
        LiveSendGiftAnimationViewWrapper q = q();
        int b2 = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_base_gift_panel_diamond, "color", "ttlive_base_gift_panel_diamond"));
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_giving, "string", "ttlive_giving"));
        kotlin.jvm.internal.l.b(a3, "ResUtil.getString(R.string.ttlive_giving)");
        q.a(imageModel, str, b2, a3, z);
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

    private final void v() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        if (bVar.q() != null) {
            this.e.setVisibility(0);
            HSImageView hSImageView = this.e;
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            x.a(hSImageView, bVar2.q(), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_left_logo_width, "dimen", "ttlive_gift_left_logo_width")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_left_logo_height, "dimen", "ttlive_gift_left_logo_height")), (z.a) ZeusTransformUtils.preCheckCast(new e(), z.a.class, "com.byted.broadcast.lite"));
            return;
        }
        this.e.setVisibility(8);
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$initLeftIcon$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements z.a {
        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
        }

        e() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            if (i == 0 || i2 == 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = VerticalGiftViewHolderOptimize.this.e.getLayoutParams();
            layoutParams.width = (int) (i * (VerticalGiftViewHolderOptimize.this.t / i2));
            VerticalGiftViewHolderOptimize.this.e.setLayoutParams(layoutParams);
        }
    }

    private final boolean w() {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2;
        if ((ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.d.class) || ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class) || ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.f.class)) && (d2 = com.bytedance.android.livesdk.gift.util.f.d()) != null) {
            long s = d2.s();
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (s == bVar.s()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(View view, MotionEvent motionEvent) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2;
        if (w()) {
            return a(view, motionEvent, 2, 0, 1);
        }
        if (ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.b.class) && (d2 = com.bytedance.android.livesdk.gift.util.f.d()) != null) {
            long s = d2.s();
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (s == bVar.s()) {
                return a(view, motionEvent, 2, 3, 2);
            }
        }
        return a(view, motionEvent, 1, 0, 0);
    }

    private final boolean a(View view, MotionEvent motionEvent, int i2, int i3, int i4) {
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.v = false;
            this.u = 0;
            int i5 = this.c;
            com.bytedance.android.livesdk.utils.c.b.a(i5, i5, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new l(i3, view, i4), Observer.class, "com.byted.broadcast.lite"));
            return true;
        }
        if (this.v) {
            return false;
        }
        if (motionEvent.getAction() == 2 && this.u >= this.b) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f2 = 0;
            if (x < f2 || x > view.getWidth() || y < f2 || y > view.getHeight()) {
                x();
                this.v = true;
                K();
                return true;
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.u < this.b) {
                if (motionEvent.getAction() != 3) {
                    a(i2, view, i4);
                }
                this.v = true;
                K();
            } else {
                x();
                return true;
            }
        }
        return false;
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$panelTouchEvent$1", "Lio/reactivex/Observer;", "", "onComplete", "", "onError", "e", "", "onNext", "aLong", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements Observer<Long> {
        final /* synthetic */ int b;
        final /* synthetic */ View c;
        final /* synthetic */ int d;

        l(int i, View view, int i2) {
            this.b = i;
            this.c = view;
            this.d = i2;
        }

        public /* synthetic */ void onNext(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(disposable, "d");
            VerticalGiftViewHolderOptimize.a(VerticalGiftViewHolderOptimize.this, disposable);
        }

        public void a(long j) {
            VerticalGiftViewHolderOptimize.this.u += VerticalGiftViewHolderOptimize.this.c;
            if (VerticalGiftViewHolderOptimize.this.u >= VerticalGiftViewHolderOptimize.this.b) {
                VerticalGiftViewHolderOptimize.this.a(this.b, this.c, this.d);
                VerticalGiftViewHolderOptimize.this.K();
            }
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            VerticalGiftViewHolderOptimize.this.K();
        }

        public void onComplete() {
            VerticalGiftViewHolderOptimize.this.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, View view, int i3) {
        if (i2 == 0) {
            c(view);
            return;
        }
        if (i2 == 1) {
            b(view);
        } else if (i2 == 2) {
            a(i3);
        } else {
            if (i2 != 3) {
                return;
            }
            l();
        }
    }

    public void l() {
        LiveGiftComboViewNew e2;
        if (A() && this.d.a()) {
            LiveGiftComboViewNew e3 = e();
            if (e3 != null) {
                e3.a((Runnable) ZeusTransformUtils.preCheckCast(new h(), Runnable.class, "com.byted.broadcast.lite"), true);
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2 = com.bytedance.android.livesdk.gift.util.f.d();
            if (d2 == null || (e2 = e()) == null) {
                return;
            }
            e2.a((Runnable) ZeusTransformUtils.preCheckCast(new g(d2, this), Runnable.class, "com.byted.broadcast.lite"), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VerticalGiftViewHolderOptimize.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$onSendMultiGift$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b a;
        final /* synthetic */ VerticalGiftViewHolderOptimize b;

        g(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, VerticalGiftViewHolderOptimize verticalGiftViewHolderOptimize) {
            this.a = bVar;
            this.b = verticalGiftViewHolderOptimize;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.m(this.a, 1, 3, this.b.G(), false, 16, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            this.b.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VerticalGiftViewHolderOptimize.this.J();
        }
    }

    private final void x() {
        LiveGiftComboViewNew e2;
        if (!A() || (e2 = e()) == null) {
            return;
        }
        e2.b((Runnable) ZeusTransformUtils.preCheckCast(new i(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view) {
        b(false);
        if (com.bytedance.android.livesdk.gift.util.f.b() != null && ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.f.class)) {
            a(b.a.IDLE);
            LiveGiftComboViewNew e2 = e();
            if (e2 != null) {
                e2.b();
            }
            LiveGiftComboViewNew e3 = e();
            if (e3 != null) {
                e3.setVisibility(8);
            }
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(GiftStateMachineConfig.b.k.a, GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
        d(view);
        if (o()) {
            y();
        }
    }

    private final void c(View view) {
        if (this.C) {
            if (m()) {
                b(true);
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ak;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.GROUP_GIFT_GUIDE_HINT");
                cVar.setValue(true);
                com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.al;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.GROUP_GIFT_PROP_GUIDE_HINT");
                cVar2.setValue(true);
                d(view);
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
                kotlin.jvm.internal.l.b(bVar, "mPanel");
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.u(bVar), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                return;
            }
            SettingKey<String> settingKey = LiveSettingKeys.SUPPORT_GIFT_GROUP_TIPS;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.SUPPORT_GIFT_GROUP_TIPS");
            au.a((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
            b(false);
            float f2 = 20;
            ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.itemView, PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -20.0f), Keyframe.ofFloat(0.26f, f2), Keyframe.ofFloat(0.42f, -20.0f), Keyframe.ofFloat(0.58f, f2), Keyframe.ofFloat(0.74f, -20.0f), Keyframe.ofFloat(0.9f, f2), Keyframe.ofFloat(1.0f, 0.0f))).setDuration(500L);
            duration.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new k(view), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            duration.start();
        }
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$onTriggerGroup$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        final /* synthetic */ View b;

        k(View view) {
            this.b = view;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            super.onAnimationEnd(animation);
            VerticalGiftViewHolderOptimize.this.b(this.b);
        }
    }

    public final boolean m() {
        if (ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            if (bVar == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
            }
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).d()) {
                return true;
            }
        }
        return false;
    }

    private final void y() {
        q<LiveGiftComboWidget> r;
        LiveGiftComboWidget liveGiftComboWidget;
        n();
        int[] iArr = new int[2];
        this.p.getLocationOnScreen(iArr);
        GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
        if (a2 == null || (r = a2.r()) == null || (liveGiftComboWidget = (LiveGiftComboWidget) ZeusTransformUtils.preCheckCast(r.c(), LiveGiftComboWidget.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        liveGiftComboWidget.b(iArr[0], iArr[1]);
    }

    public void n() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ak;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.GROUP_GIFT_GUIDE_HINT");
        cVar.setValue(true);
    }

    private final boolean z() {
        return ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().isDiamondAvailable(1L);
    }

    private final boolean A() {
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

    public boolean o() {
        if (m() && z()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.ak;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.GROUP_GIFT_GUIDE_HINT");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.C) {
                return true;
            }
        }
        return false;
    }

    public void a(b.a aVar) {
        GiftContext a2;
        kotlin.jvm.internal.l.d(aVar, "type");
        LiveGiftComboViewNew e2 = e();
        if (e2 != null) {
            e2.b();
        }
        LiveGiftComboViewNew e3 = e();
        if (e3 != null) {
            e3.setVisibility(8);
        }
        if (aVar != b.a.IDLE && (a2 = com.bytedance.android.livesdk.gift.util.a.a()) != null) {
            a2.v().a(Integer.valueOf(getLayoutPosition()));
        }
        LiveAccessibilityHelper.a(this.itemView, "", true, true);
        int i2 = com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.b.a[aVar.ordinal()];
        if (i2 == 1) {
            this.g.B();
            B();
            GiftLogUtils.a(((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom(), this.g.y(), getLayoutPosition(), this.d.e(), this.d.f(), false);
            return;
        }
        if (i2 == 2) {
            C();
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (bVar.w() && this.y == 0 && this.z == 0) {
                GiftPage h2 = com.bytedance.android.livesdk.gift.util.f.h();
                int i3 = h2 != null ? h2.pageType : 1;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
                kotlin.jvm.internal.l.b(bVar2, "mPanel");
                GiftLogUtils.a(bVar2.y(), i3, getLayoutPosition(), this.d.e(), this.d.f());
                this.y++;
                return;
            }
            return;
        }
        if (i2 == 3) {
            D();
            if (this.z == 0) {
                GiftPage h3 = com.bytedance.android.livesdk.gift.util.f.h();
                int i4 = h3 != null ? h3.pageType : 1;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
                kotlin.jvm.internal.l.b(bVar3, "mPanel");
                GiftLogUtils.a(bVar3.y(), i4, getLayoutPosition(), this.d.e(), this.d.f());
                this.z++;
                return;
            }
            return;
        }
        if (i2 == 4) {
            if (q().a() != 0) {
                q().a(0);
                this.p.setVisibility(8);
                LiveGiftComboViewNew e4 = e();
                if (e4 != null) {
                    e4.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        q().a(8);
        q().b();
        this.p.setVisibility(0);
        LiveAccessibilityHelper.a(this.itemView, "", false, true);
    }

    private final boolean B() {
        boolean z = false;
        if (q().a() != 0) {
            q().a(0);
            z = E();
            if (!z) {
                q().a(1.06f);
                this.p.setVisibility(8);
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            b(bVar.z());
            J();
        }
        return z;
    }

    private final void C() {
        if (q().a() != 0) {
            q().a(0);
            if (E()) {
                return;
            }
            q().c();
            this.p.setVisibility(8);
        }
    }

    private final void D() {
        if (q().a() != 0) {
            q().a(0);
            if (E()) {
                return;
            }
            q().c();
            this.p.setVisibility(8);
        }
    }

    private final boolean E() {
        this.p.setVisibility(8);
        ImageModel F = F();
        if (F == null || !Lists.notEmpty(F.mUrls)) {
            return false;
        }
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((String) ZeusTransformUtils.preCheckCast(F.mUrls.get(0), String.class, "com.byted.broadcast.lite")).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        kotlin.jvm.internal.l.b(j2, "Fresco.newDraweeControll…\n                .build()");
        com.facebook.drawee.g.a aVar = (com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite");
        HSImageView d2 = q().d();
        if (d2 != null) {
            d2.setController(aVar);
        }
        q().a(1.06f, (Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$handleDynamicImageForSelect$listener$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            HSImageView d;
            com.facebook.drawee.g.a controller;
            Animatable r;
            com.facebook.drawee.g.a controller2;
            kotlin.jvm.internal.l.d(animation, "animation");
            HSImageView d2 = VerticalGiftViewHolderOptimize.this.q().d();
            Animatable animatable = null;
            if ((d2 != null ? d2.getController() : null) != null) {
                HSImageView d3 = VerticalGiftViewHolderOptimize.this.q().d();
                if (d3 != null && (controller2 = d3.getController()) != null) {
                    animatable = controller2.r();
                }
                if (animatable == null || (d = VerticalGiftViewHolderOptimize.this.q().d()) == null || (controller = d.getController()) == null || (r = controller.r()) == null) {
                    return;
                }
                r.start();
            }
        }
    }

    private final ImageModel F() {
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
            q().a(z, z2);
        } else {
            q().a(z, false);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
        kotlin.jvm.internal.l.b(bVar3, "mPanel");
        bVar3.a(z);
    }

    private final void d(View view) {
        if (this.g != null) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
            kotlin.jvm.internal.l.b(bVar, "mPanel");
            if (bVar.w() || !this.s) {
                return;
            }
            LiveGiftComboViewNew e2 = e();
            if (e2 != null) {
                e2.b();
            }
            LiveGiftComboViewNew e3 = e();
            if (e3 != null) {
                e3.setVisibility(8);
            }
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
            kotlin.jvm.internal.l.b(bVar2, "mPanel");
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.l(bVar2, b.a.NORMAL_SELECTED, false, false, 12, null), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
            if (ZeusTransformUtils.instanceOf(this.g.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                Object y = this.g.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                a(((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int G() {
        if (!ZeusTransformUtils.instanceOf(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class)) {
            return 0;
        }
        GiftStateMachineConfig.a.C0118a c0118a = (GiftStateMachineConfig.a.C0118a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.f.b(), GiftStateMachineConfig.a.C0118a.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> f2 = c0118a != null ? c0118a.f() : null;
        if (f2 != null) {
            return f2.D();
        }
        return 0;
    }

    public void a(int i2) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d2;
        b(false);
        if (this.d.a()) {
            p();
            H();
            if (this.d.b((com.bytedance.android.live.core.utils.a.a<Boolean>) ZeusTransformUtils.preCheckCast(j.a, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite"), 1) || (d2 = com.bytedance.android.livesdk.gift.util.f.d()) == null) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(d2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
                Object y = d2.y();
                if (y == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                com.bytedance.android.livesdk.gift.model.c cVar = (com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.gift.model.c b2 = CustomGiftHelper.b(cVar);
                if (b2 != null) {
                    com.bytedance.android.live.core.b_.a.c("CustomSpecialGiftEffects", "send gift id: " + cVar.d() + " relatedid: " + b2.d());
                    com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> j2 = com.bytedance.android.livesdk.gift.util.f.j();
                    if (j2 != null) {
                        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.m(j2, 1, 4, 0, i2 == 1), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.m(d2, 1, 4, G(), i2 == 1), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
                return;
            }
            com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.m(d2, 1, 4, G(), i2 == 1), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
        }
    }

    private final void H() {
        if (I()) {
            return;
        }
        q().a(8);
        r();
        LiveGiftComboViewNew e2 = e();
        if (e2 != null) {
            e2.a((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VerticalGiftViewHolderOptimize.this.J();
        }
    }

    private final boolean I() {
        if (!ZeusTransformUtils.instanceOf(this.g, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class)) {
            return false;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        if (bVar == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsGiftPanel<*>");
        }
        if (((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).h()) {
            return true;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = this.g;
        kotlin.jvm.internal.l.b(bVar2, "mPanel");
        if (!ZeusTransformUtils.instanceOf(bVar2.y(), com.bytedance.android.livesdk.gift.model.c.class)) {
            return false;
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar3 = this.g;
        kotlin.jvm.internal.l.b(bVar3, "mPanel");
        Object y = bVar3.y();
        if (y == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
        }
        if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() != 4) {
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar4 = this.g;
            kotlin.jvm.internal.l.b(bVar4, "mPanel");
            Object y2 = bVar4.y();
            if (y2 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
            }
            if (((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y2, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).getType() != 2) {
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar5 = this.g;
                kotlin.jvm.internal.l.b(bVar5, "mPanel");
                Object y3 = bVar5.y();
                if (y3 == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Gift");
                }
                GiftPreviewInfo P = ((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(y3, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite")).P();
                return P == null || P.a != 0;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J() {
        LiveGiftComboViewNew e2 = e();
        if (e2 != null) {
            e2.setVisibility(8);
        }
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = this.g;
        kotlin.jvm.internal.l.b(bVar, "mPanel");
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.c(bVar), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K() {
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, boolean z) {
        kotlin.jvm.internal.l.d(bVar, "panel");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar2 = this.x;
        if (bVar2 == null || bVar2.s() != bVar.s()) {
            if (z) {
                LiveSendGiftAnimationViewWrapper q = q();
                ImageModel r = bVar.r();
                int i2 = bVar.c;
                com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar3 = this.x;
                q.a(r, i2 < (bVar3 != null ? bVar3.c : 0));
            }
            this.x = bVar;
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a() {
        this.A.b();
        this.B.clear();
        super.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void b() {
        super.b();
        i();
    }

    /* compiled from: VerticalGiftViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize$Companion;", "", "()V", "COMBO_PANEL_TOUCH", "", "EVENT_SELECT_PANEL", "EVENT_SEND_MULTIGIFT", "EVENT_SEND_SINGLE_GIFT", "EVENT_TIRGGER_GROUP", "GUIDE_MIN_MONEY", "PANEL_TOUCH", "SELECTED_PANEL_TOUCH", "SHAKE_DISTANCE", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
