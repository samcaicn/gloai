package com.bytedance.android.live.recharge.period;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.pay.PayResult;
import com.bytedance.android.live.recharge.period.adapter.ItemClickCallback;
import com.bytedance.android.live.recharge.period.adapter.PeriodViewPagerAdapter;
import com.bytedance.android.live.recharge.period.model.BeforeBuyBanner;
import com.bytedance.android.live.recharge.period.model.Extra;
import com.bytedance.android.live.recharge.period.model.PeriodCardResult;
import com.bytedance.android.live.recharge.period.model.SingleCardInfo;
import com.bytedance.android.live.recharge.period.utils.PeriodLogUtils;
import com.bytedance.android.live.recharge.period.viewmodel.PeriodPackageViewModel;
import com.bytedance.android.live.recharge.view.PeriodCountDownView;
import com.bytedance.android.live.recharge.view.SmoothViewPager;
import com.bytedance.android.live.recharge.view.StrikethroughText;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: PeriodPackageFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000é\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0006\u0018\u0000 o2\u00020\u0001:\u0001oB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010B\u001a\u00020CH\u0002J\u0010\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u0018H\u0002J\u0018\u0010F\u001a\u00020C2\u0006\u0010E\u001a\u00020\u00182\u0006\u0010G\u001a\u00020\u0004H\u0002J\b\u0010H\u001a\u00020CH\u0002J\b\u0010I\u001a\u00020CH\u0002J\b\u0010J\u001a\u00020CH\u0002J\b\u0010K\u001a\u00020CH\u0002J\b\u0010L\u001a\u00020CH\u0002J\b\u0010M\u001a\u00020CH\u0002J\u0012\u0010N\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010PH\u0002J\u0012\u0010Q\u001a\u00020C2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0012\u0010T\u001a\u00020U2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J&\u0010V\u001a\u0004\u0018\u00010-2\u0006\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010[\u001a\u00020CH\u0016J\u0012\u0010\\u001a\u00020C2\b\u0010]\u001a\u0004\u0018\u00010)H\u0002J\u0012\u0010^\u001a\u00020C2\b\u0010]\u001a\u0004\u0018\u00010)H\u0002J\b\u0010_\u001a\u00020CH\u0002J\u0017\u0010`\u001a\u00020C2\b\u0010a\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010bJ\u0012\u0010c\u001a\u00020C2\b\u0010d\u001a\u0004\u0018\u00010eH\u0002J\u0012\u0010f\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010gH\u0002J\u001a\u0010h\u001a\u00020C2\u0006\u0010i\u001a\u00020-2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010j\u001a\u00020CH\u0002J\u0010\u0010k\u001a\u00020C2\u0006\u0010l\u001a\u00020\u0004H\u0002J\u0010\u0010m\u001a\u00020C2\u0006\u0010n\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000204X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u000e\u00109\u001a\u00020:X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/bytedance/android/live/recharge/period/PeriodPackageFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "isViewPagerClick", "", "itemClickCallback", "com/bytedance/android/live/recharge/period/PeriodPackageFragment$itemClickCallback$1", "Lcom/bytedance/android/live/recharge/period/PeriodPackageFragment$itemClickCallback$1;", "mAdapter", "Lcom/bytedance/android/live/recharge/period/adapter/PeriodViewPagerAdapter;", "mBannerFrame", "Landroid/widget/FrameLayout;", "mBannerImg", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mCoinAnim", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "mCoinAnimView", "mContext", "Landroid/content/Context;", "mCountdownView", "Lcom/bytedance/android/live/recharge/view/PeriodCountDownView;", "mCurrentCardInfo", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "mCurrentItem", "", "mDialogView", "Landroid/widget/LinearLayout;", "mDiscountContainer", "mLoadingView", "Lcom/bytedance/android/live/uikit/recyclerview/LoadingStatusView;", "mMonthDiscount", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mMonthDiscountPrice", "Landroid/widget/TextView;", "mMonthOriginalPrice", "Lcom/bytedance/android/live/recharge/view/StrikethroughText;", "mNameImg", "Landroid/widget/ImageView;", "mPromotionTv", "mRemainCount", "mRequestPage", "", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRootView", "Landroid/view/View;", "mTranslateLength", "", "mTvEnterAnim", "Landroid/view/animation/Animation;", "mTvLeaveAnim", "mViewModel", "Lcom/bytedance/android/live/recharge/period/viewmodel/PeriodPackageViewModel;", "getMViewModel", "()Lcom/bytedance/android/live/recharge/period/viewmodel/PeriodPackageViewModel;", "setMViewModel", "(Lcom/bytedance/android/live/recharge/period/viewmodel/PeriodPackageViewModel;)V", "mViewPager", "Lcom/bytedance/android/live/recharge/view/SmoothViewPager;", "mWeekDiscount", "mWeekDiscountPrice", "mWeekOriginalPrice", "promotionDisposable", "Lio/reactivex/disposables/Disposable;", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "buyCard", "", "changePriceView", "position", "changePromotionView", "isPromotionEnter", "clearCoinAnim", "clearTvAnim", "initCoinInterval", "initData", "initEvents", "loadCoinAnim", "onBuyCardResult", "result", "Lcom/bytedance/android/live/recharge/pay/PayResult;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onPayCancel", "message", "onPayError", "onPayOk", "onPayProgress", "progress", "(Ljava/lang/Integer;)V", "onPeriodCardResultError", "error", "", "onPeriodCardResultSuccess", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "onViewCreated", "view", "setBanner", "translateDialog", "hide", "updatePrice", "cardType", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodPackageFragment extends LiveDialogFragment {
    public static final a b = new a(null);
    private SingleCardInfo A;
    private com.facebook.fresco.animation.b.a B;
    private Animation C;
    private Animation D;
    private Context E;
    private int F;
    private boolean G;
    private HashMap I;
    public PeriodPackageViewModel a;
    private View c;
    private LinearLayout d;
    private FrameLayout e;
    private HSImageView f;
    private ImageView g;
    private TextView h;
    private PeriodCountDownView i;
    private SmoothViewPager j;
    private FrameLayout k;
    private ConstraintLayout l;
    private TextView m;
    private StrikethroughText n;
    private ConstraintLayout o;
    private TextView p;
    private StrikethroughText q;
    private TextView r;
    private HSImageView s;
    private LoadingStatusView t;
    private float u;
    private Room v;
    private String w;
    private Disposable y;
    private PeriodViewPagerAdapter z;
    private CompositeDisposable x = new CompositeDisposable();
    private final g H = new g();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.I;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i2) {
        if (this.I == null) {
            this.I = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.I.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.I.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            PeriodPackageFragment.this.h();
            PeriodPackageFragment periodPackageFragment = PeriodPackageFragment.this;
            periodPackageFragment.a(periodPackageFragment.F, true);
            PeriodPackageFragment.a(PeriodPackageFragment.this, Observable.timer(2520L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.recharge.d.a_.b.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l2) {
                    PeriodPackageFragment.this.j();
                    PeriodPackageFragment.this.a(PeriodPackageFragment.this.F, false);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "result", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Observer<PeriodCardResult> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((PeriodCardResult) ZeusTransformUtils.preCheckCast(obj, PeriodCardResult.class, "com.byted.broadcast.lite"));
        }

        public final void a(PeriodCardResult periodCardResult) {
            PeriodPackageFragment.this.a(periodCardResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "error", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Observer<Throwable> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            PeriodPackageFragment.this.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "result", "Lcom/bytedance/android/live/recharge/pay/PayResult;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Observer<PayResult> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((PayResult) ZeusTransformUtils.preCheckCast(obj, PayResult.class, "com.byted.broadcast.lite"));
        }

        public final void a(PayResult payResult) {
            PeriodPackageFragment.this.a(payResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "progress", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Observer<Integer> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            PeriodPackageFragment.this.a(num);
        }
    }

    public static final /* synthetic */ void a(PeriodPackageFragment periodPackageFragment, Context context) {
        periodPackageFragment.E = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(PeriodPackageFragment periodPackageFragment, Disposable disposable) {
        periodPackageFragment.y = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ HSImageView g(PeriodPackageFragment periodPackageFragment) {
        HSImageView hSImageView = periodPackageFragment.f;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mBannerImg");
        }
        return hSImageView;
    }

    public static final /* synthetic */ SmoothViewPager l(PeriodPackageFragment periodPackageFragment) {
        SmoothViewPager smoothViewPager = periodPackageFragment.j;
        if (smoothViewPager == null) {
            kotlin.jvm.internal.l.c("mViewPager");
        }
        return smoothViewPager;
    }

    public final PeriodPackageViewModel a() {
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        return periodPackageViewModel;
    }

    public final void a(PeriodPackageViewModel periodPackageViewModel) {
        kotlin.jvm.internal.l.d(periodPackageViewModel, "<set-?>");
        this.a = periodPackageViewModel;
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/recharge/period/PeriodPackageFragment$Companion;", "", "()V", "COIN_ANIM_DURATION", "", "COIN_ANIM_LOOP_TIME", "TAG", "", "newInstance", "Lcom/bytedance/android/live/recharge/period/PeriodPackageFragment;", "context", "Landroid/content/Context;", "bundle", "Landroid/os/Bundle;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final PeriodPackageFragment a(Context context, Bundle bundle) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(bundle, "bundle");
            PeriodPackageFragment periodPackageFragment = new PeriodPackageFragment();
            PeriodPackageFragment.a(periodPackageFragment, context2);
            String string = bundle.getString("KEY_REQUEST_PAGE");
            if (string == null) {
                string = "live_detail";
            }
            periodPackageFragment.w = string;
            ViewModel viewModel = ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite")).get(PeriodPackageViewModel.class);
            kotlin.jvm.internal.l.b(viewModel, "ViewModelProviders.of(co…ageViewModel::class.java]");
            periodPackageFragment.a((PeriodPackageViewModel) ZeusTransformUtils.preCheckCast(viewModel, PeriodPackageViewModel.class, "com.byted.broadcast.lite"));
            return periodPackageFragment;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        int i2;
        String str;
        Resources resources;
        Configuration configuration;
        super.onCreate(savedInstanceState);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        setVertical((context == null || (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 1) ? false : true);
        if (getIsVertical()) {
            i2 = R.style.ttlive_CommonBottomDialog;
            str = "ttlive_CommonBottomDialog";
        } else {
            i2 = R.style.ttlive_CommonRightDialog;
            str = "ttlive_CommonRightDialog";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i2, "style", str));
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            if (getIsVertical()) {
                window.setGravity(80);
                window.setLayout(-1, -2);
            } else {
                int a2 = bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                window.setGravity(8388613);
                window.setLayout(a2, -1);
            }
        }
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        b();
        c();
        ((FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.period_discount_container, "id", "period_discount_container")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PeriodPackageFragment.this.e();
        }
    }

    private final void b() {
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel.h();
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        this.v = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        Animation loadAnimation = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anim_period_price_enter, "anim", "ttlive_anim_period_price_enter"));
        kotlin.jvm.internal.l.b(loadAnimation, "AnimationUtils.loadAnima…_anim_period_price_enter)");
        this.C = loadAnimation;
        Animation loadAnimation2 = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anim_period_price_leave, "anim", "ttlive_anim_period_price_leave"));
        kotlin.jvm.internal.l.b(loadAnimation2, "AnimationUtils.loadAnima…_anim_period_price_leave)");
        this.D = loadAnimation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PeriodCardResult periodCardResult) {
        List<SingleCardInfo> a2;
        LoadingStatusView loadingStatusView = this.t;
        if (loadingStatusView == null) {
            kotlin.jvm.internal.l.c("mLoadingView");
        }
        loadingStatusView.a();
        if (periodCardResult == null || ((a2 = periodCardResult.a()) != null && a2.size() == 0)) {
            LoadingStatusView loadingStatusView2 = this.t;
            if (loadingStatusView2 == null) {
                kotlin.jvm.internal.l.c("mLoadingView");
            }
            loadingStatusView2.e();
            return;
        }
        List<SingleCardInfo> a3 = periodCardResult.a();
        if (a3 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                SingleCardInfo singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(it.next(), SingleCardInfo.class, "com.byted.broadcast.lite");
                if (singleCardInfo.getStatus() == 2) {
                    ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), singleCardInfo.getAfterBuySchemeUrl());
                    dismissAllowingStateLoss();
                    return;
                }
            }
        }
        LoadingStatusView loadingStatusView3 = this.t;
        if (loadingStatusView3 == null) {
            kotlin.jvm.internal.l.c("mLoadingView");
        }
        loadingStatusView3.setVisibility(8);
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("mDialogView");
        }
        linearLayout.setVisibility(0);
        Context context = this.E;
        if (context == null) {
            kotlin.jvm.internal.l.c("mContext");
        }
        PeriodViewPagerAdapter periodViewPagerAdapter = new PeriodViewPagerAdapter(periodCardResult, context, (ItemClickCallback) ZeusTransformUtils.preCheckCast(this.H, ItemClickCallback.class, "com.byted.broadcast.lite"), getIsVertical());
        this.z = periodViewPagerAdapter;
        this.A = periodViewPagerAdapter.b(this.F);
        SmoothViewPager smoothViewPager = this.j;
        if (smoothViewPager == null) {
            kotlin.jvm.internal.l.c("mViewPager");
        }
        smoothViewPager.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(this.z, PagerAdapter.class, "com.byted.broadcast.lite"));
        PeriodViewPagerAdapter periodViewPagerAdapter2 = this.z;
        smoothViewPager.setCanSwipe((periodViewPagerAdapter2 != null ? periodViewPagerAdapter2.getCount() : 0) > 1);
        smoothViewPager.setPageMargin(an.a(12.0f));
        smoothViewPager.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new j(smoothViewPager, this), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        PeriodLogUtils.a.a("livesdk_supercard_buy_show", this.A);
        d();
        List<SingleCardInfo> a4 = periodCardResult.a();
        if (a4 != null) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(a4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                a(((SingleCardInfo) ZeusTransformUtils.preCheckCast(it2.next(), SingleCardInfo.class, "com.byted.broadcast.lite")).getCardType());
            }
        }
        g();
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/recharge/period/PeriodPackageFragment$onPeriodCardResultSuccess$2$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements ViewPager.OnPageChangeListener {
        final /* synthetic */ SmoothViewPager a;
        final /* synthetic */ PeriodPackageFragment b;

        j(SmoothViewPager smoothViewPager, PeriodPackageFragment periodPackageFragment) {
            this.a = smoothViewPager;
            this.b = periodPackageFragment;
        }

        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                this.b.G = false;
            }
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (this.b.G || f <= 0.5d) {
                return;
            }
            this.a.setCurrentItem(1, true);
            this.b.F = 1;
        }

        public void onPageSelected(int position) {
            Log.d("PeriodPackageFragment", "period_package_viewpager--------onPageSelected----isViewPagerClick = " + this.b.G + "---position = " + position);
            Disposable disposable = this.b.y;
            if (disposable == null || disposable.isDisposed()) {
                this.b.b(position);
            } else {
                Disposable disposable2 = this.b.y;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.b.a(position, false);
            }
            this.b.F = position;
            PeriodPackageFragment periodPackageFragment = this.b;
            PeriodViewPagerAdapter periodViewPagerAdapter = periodPackageFragment.z;
            periodPackageFragment.A = periodViewPagerAdapter != null ? periodViewPagerAdapter.b(this.b.F) : null;
            PeriodViewPagerAdapter periodViewPagerAdapter2 = this.b.z;
            if (periodViewPagerAdapter2 != null) {
                periodViewPagerAdapter2.a(this.b.F);
            }
            PeriodLogUtils.a.a("livesdk_supercard_buy_show", this.b.A);
        }
    }

    private final void c() {
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel.a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel2 = this.a;
        if (periodPackageViewModel2 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel2.b().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel3 = this.a;
        if (periodPackageViewModel3 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel3.c().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel4 = this.a;
        if (periodPackageViewModel4 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel4.d().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
    }

    private final void d() {
        ImageModel a2;
        List urls;
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        Extra extra = (Extra) ZeusTransformUtils.preCheckCast(periodPackageViewModel.g().getValue(), Extra.class, "com.byted.broadcast.lite");
        BeforeBuyBanner beforeBuyBanner = extra != null ? extra.getBeforeBuyBanner() : null;
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse((beforeBuyBanner == null || (a2 = beforeBuyBanner.a()) == null || (urls = a2.getUrls()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite"))).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new l(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.f;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mBannerImg");
        }
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        ImageView imageView = this.g;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mNameImg");
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, beforeBuyBanner != null ? beforeBuyBanner.getTextImg() : null);
        TextView textView = this.h;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mRemainCount");
        }
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_period_remain_count, "string", "ttlive_period_remain_count");
        Object[] objArr = new Object[1];
        PeriodPackageViewModel periodPackageViewModel2 = this.a;
        if (periodPackageViewModel2 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        Extra extra2 = (Extra) ZeusTransformUtils.preCheckCast(periodPackageViewModel2.g().getValue(), Extra.class, "com.byted.broadcast.lite");
        objArr[0] = extra2 != null ? Integer.valueOf(extra2.getTotalRestCount()) : null;
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        PeriodCountDownView periodCountDownView = this.i;
        if (periodCountDownView == null) {
            kotlin.jvm.internal.l.c("mCountdownView");
        }
        PeriodPackageViewModel periodPackageViewModel3 = this.a;
        if (periodPackageViewModel3 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        Extra extra3 = (Extra) ZeusTransformUtils.preCheckCast(periodPackageViewModel3.g().getValue(), Extra.class, "com.byted.broadcast.lite");
        periodCountDownView.a(extra3 != null ? extra3.getRemainTimeMillisecond() : 0);
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/recharge/period/PeriodPackageFragment$setBanner$draweeController$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        l() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite");
            if (fVar2 != null) {
                int a = bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PeriodPackageFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                float b = a * (fVar2.b() / fVar2.a());
                ViewGroup.LayoutParams layoutParams = PeriodPackageFragment.g(PeriodPackageFragment.this).getLayoutParams();
                kotlin.jvm.internal.l.b(layoutParams, "mBannerImg.layoutParams");
                layoutParams.width = a;
                layoutParams.height = (int) b;
                PeriodPackageFragment.g(PeriodPackageFragment.this).setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        Context context = this.E;
        if (context == null) {
            kotlin.jvm.internal.l.c("mContext");
        }
        this.z = new PeriodViewPagerAdapter(null, context, null, getIsVertical());
        LoadingStatusView loadingStatusView = this.t;
        if (loadingStatusView == null) {
            kotlin.jvm.internal.l.c("mLoadingView");
        }
        loadingStatusView.a();
        LoadingStatusView loadingStatusView2 = this.t;
        if (loadingStatusView2 == null) {
            kotlin.jvm.internal.l.c("mLoadingView");
        }
        loadingStatusView2.e();
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        } else {
            au.a("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        SingleCardInfo b2;
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("recharge").build()).observeOn(AndroidSchedulers.mainThread()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
            return;
        }
        PeriodViewPagerAdapter periodViewPagerAdapter = this.z;
        if (periodViewPagerAdapter == null || (b2 = periodViewPagerAdapter.b(this.F)) == null) {
            return;
        }
        this.A = b2;
        PeriodLogUtils.a.a("livesdk_supercard_buy_click", this.A);
        ChargeDeal chargeDeal = b2.getChargeDeal();
        if (chargeDeal != null) {
            PeriodPackageViewModel periodPackageViewModel = this.a;
            if (periodPackageViewModel == null) {
                kotlin.jvm.internal.l.c("mViewModel");
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            Room room = this.v;
            periodPackageViewModel.a(activity, chargeDeal, room != null ? Long.valueOf(room.getId()) : null, this.w);
            a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PayResult payResult) {
        if (payResult != null) {
            int a2 = payResult.getA();
            if (a2 == 1) {
                PeriodLogUtils.a.a("livesdk_supercard_buy_success", this.A);
                f();
            } else if (a2 == 2) {
                a(payResult.getB());
            } else {
                if (a2 != 3) {
                    return;
                }
                b(payResult.getB());
            }
        }
    }

    private final void f() {
        SingleCardInfo singleCardInfo = this.A;
        if (singleCardInfo != null) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_period_buy_card_toast, "string", "ttlive_period_buy_card_toast"));
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), singleCardInfo.getAfterBuySchemeUrl());
        }
        dismissAllowingStateLoss();
    }

    private final void a(String str) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            au.a(str);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pay_cancel, "string", "ttlive_pay_cancel"));
        }
        a(false);
    }

    private final void b(String str) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            au.a(str);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pay_fail, "string", "ttlive_pay_fail"));
        }
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer num) {
        if (num != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
        }
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/recharge/period/PeriodPackageFragment$itemClickCallback$1", "Lcom/bytedance/android/live/recharge/period/adapter/ItemClickCallback;", "onClick", "", "position", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements ItemClickCallback {
        g() {
        }

        @Override // com.bytedance.android.live.recharge.period.adapter.ItemClickCallback
        public void a(int i) {
            Log.d("PeriodPackageFragment", "period_package_viewpager--------onClick-----isViewPagerClick = " + PeriodPackageFragment.this.G);
            PeriodPackageFragment.this.G = true;
            PeriodPackageFragment.l(PeriodPackageFragment.this).setCurrentItem(i, true);
            PeriodPackageFragment.this.F = i;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_period_package, "layout", "ttlive_dialog_period_package"), container, false, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_package_dialog, "id", "period_package_dialog"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.period_package_dialog)");
        this.d = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_package_banner_framelayout, "id", "period_package_banner_framelayout"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.period…ckage_banner_framelayout)");
        this.e = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById2, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_package_banner, "id", "period_package_banner"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.period_package_banner)");
        this.f = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById3, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_name_icon, "id", "period_name_icon"));
        kotlin.jvm.internal.l.b(findViewById4, "findViewById(R.id.period_name_icon)");
        this.g = (ImageView) ZeusTransformUtils.preCheckCast(findViewById4, ImageView.class, "com.byted.broadcast.lite");
        View findViewById5 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_remain_count, "id", "period_remain_count"));
        kotlin.jvm.internal.l.b(findViewById5, "findViewById(R.id.period_remain_count)");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        View findViewById6 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_countdown_view, "id", "period_countdown_view"));
        kotlin.jvm.internal.l.b(findViewById6, "findViewById(R.id.period_countdown_view)");
        this.i = (PeriodCountDownView) ZeusTransformUtils.preCheckCast(findViewById6, PeriodCountDownView.class, "com.byted.broadcast.lite");
        View findViewById7 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_package_viewpager, "id", "period_package_viewpager"));
        kotlin.jvm.internal.l.b(findViewById7, "findViewById(R.id.period_package_viewpager)");
        this.j = (SmoothViewPager) ZeusTransformUtils.preCheckCast(findViewById7, SmoothViewPager.class, "com.byted.broadcast.lite");
        View findViewById8 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_discount_container, "id", "period_discount_container"));
        kotlin.jvm.internal.l.b(findViewById8, "findViewById(R.id.period_discount_container)");
        this.k = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById8, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById9 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_week_discount, "id", "period_week_discount"));
        kotlin.jvm.internal.l.b(findViewById9, "findViewById(R.id.period_week_discount)");
        this.l = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById9, ConstraintLayout.class, "com.byted.broadcast.lite");
        View findViewById10 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_week_discount_price, "id", "period_week_discount_price"));
        kotlin.jvm.internal.l.b(findViewById10, "findViewById(R.id.period_week_discount_price)");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById10, TextView.class, "com.byted.broadcast.lite");
        View findViewById11 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_week_original_price, "id", "period_week_original_price"));
        kotlin.jvm.internal.l.b(findViewById11, "findViewById(R.id.period_week_original_price)");
        StrikethroughText strikethroughText = (StrikethroughText) ZeusTransformUtils.preCheckCast(findViewById11, StrikethroughText.class, "com.byted.broadcast.lite");
        this.n = strikethroughText;
        if (strikethroughText == null) {
            kotlin.jvm.internal.l.c("mWeekOriginalPrice");
        }
        strikethroughText.a(3.0f, -1, Paint.Cap.ROUND);
        View findViewById12 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_month_discount, "id", "period_month_discount"));
        kotlin.jvm.internal.l.b(findViewById12, "findViewById(R.id.period_month_discount)");
        this.o = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById12, ConstraintLayout.class, "com.byted.broadcast.lite");
        View findViewById13 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_month_discount_price, "id", "period_month_discount_price"));
        kotlin.jvm.internal.l.b(findViewById13, "findViewById(R.id.period_month_discount_price)");
        this.p = (TextView) ZeusTransformUtils.preCheckCast(findViewById13, TextView.class, "com.byted.broadcast.lite");
        View findViewById14 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_month_original_price, "id", "period_month_original_price"));
        kotlin.jvm.internal.l.b(findViewById14, "findViewById(R.id.period_month_original_price)");
        StrikethroughText strikethroughText2 = (StrikethroughText) ZeusTransformUtils.preCheckCast(findViewById14, StrikethroughText.class, "com.byted.broadcast.lite");
        this.q = strikethroughText2;
        if (strikethroughText2 == null) {
            kotlin.jvm.internal.l.c("mMonthOriginalPrice");
        }
        strikethroughText2.a(3.0f, -1, Paint.Cap.ROUND);
        View findViewById15 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_package_promotion, "id", "period_package_promotion"));
        kotlin.jvm.internal.l.b(findViewById15, "findViewById(R.id.period_package_promotion)");
        this.r = (TextView) ZeusTransformUtils.preCheckCast(findViewById15, TextView.class, "com.byted.broadcast.lite");
        View findViewById16 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_coin_anim, "id", "period_coin_anim"));
        kotlin.jvm.internal.l.b(findViewById16, "findViewById(R.id.period_coin_anim)");
        this.s = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById16, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById17 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.period_loading_view, "id", "period_loading_view"));
        kotlin.jvm.internal.l.b(findViewById17, "findViewById(R.id.period_loading_view)");
        this.t = (LoadingStatusView) ZeusTransformUtils.preCheckCast(findViewById17, LoadingStatusView.class, "com.byted.broadcast.lite");
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(inflate.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_period_error_view, "layout", "ttlive_period_error_view"), (ViewGroup) null, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate2, "LayoutInflater.from(cont…_period_error_view, null)");
        inflate2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        LoadingStatusView loadingStatusView = this.t;
        if (loadingStatusView == null) {
            kotlin.jvm.internal.l.c("mLoadingView");
        }
        LoadingStatusView.a a2 = LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(loadingStatusView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Context context = this.E;
        if (context == null) {
            kotlin.jvm.internal.l.c("mContext");
        }
        loadingStatusView.setBuilder(a2.a((View) ZeusTransformUtils.preCheckCast(new DouyinLoadingLayout(context), View.class, "com.byted.broadcast.lite")).c(inflate2));
        loadingStatusView.setVisibility(0);
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("mDialogView");
        }
        linearLayout.setVisibility(4);
        loadingStatusView.c();
        kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…)\n            }\n        }");
        this.c = inflate;
        if (inflate == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        return inflate;
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/recharge/period/PeriodPackageFragment$onCreateView$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PeriodPackageFragment.this.a().h();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDestroyView() {
        Disposable disposable;
        super.onDestroyView();
        Disposable disposable2 = this.y;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.y) != null) {
            disposable.dispose();
        }
        this.x.clear();
        com.facebook.fresco.animation.b.a aVar = this.B;
        if (aVar != null) {
            aVar.stop();
        }
        this.B = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
        ConstraintLayout constraintLayout = this.l;
        if (constraintLayout == null) {
            kotlin.jvm.internal.l.c("mWeekDiscount");
        }
        constraintLayout.clearAnimation();
        ConstraintLayout constraintLayout2 = this.o;
        if (constraintLayout2 == null) {
            kotlin.jvm.internal.l.c("mMonthDiscount");
        }
        constraintLayout2.clearAnimation();
        PeriodCountDownView periodCountDownView = this.i;
        if (periodCountDownView == null) {
            kotlin.jvm.internal.l.c("mCountdownView");
        }
        periodCountDownView.a();
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel.i();
        PeriodPackageViewModel periodPackageViewModel2 = this.a;
        if (periodPackageViewModel2 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel2.a().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel3 = this.a;
        if (periodPackageViewModel3 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel3.b().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel4 = this.a;
        if (periodPackageViewModel4 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel4.c().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        PeriodPackageViewModel periodPackageViewModel5 = this.a;
        if (periodPackageViewModel5 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        periodPackageViewModel5.d().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        _$_clearFindViewByIdCache();
    }

    private final void a(int i2) {
        ChargeDeal chargeDeal;
        ChargeDeal chargeDeal2;
        PeriodPackageViewModel periodPackageViewModel = this.a;
        if (periodPackageViewModel == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        SingleCardInfo singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(periodPackageViewModel.e().getValue(), SingleCardInfo.class, "com.byted.broadcast.lite");
        int discountPrice = ((singleCardInfo == null || (chargeDeal2 = singleCardInfo.getChargeDeal()) == null) ? 0 : chargeDeal2.getDiscountPrice()) / 100;
        PeriodPackageViewModel periodPackageViewModel2 = this.a;
        if (periodPackageViewModel2 == null) {
            kotlin.jvm.internal.l.c("mViewModel");
        }
        SingleCardInfo singleCardInfo2 = (SingleCardInfo) ZeusTransformUtils.preCheckCast(periodPackageViewModel2.e().getValue(), SingleCardInfo.class, "com.byted.broadcast.lite");
        int price = ((singleCardInfo2 == null || (chargeDeal = singleCardInfo2.getChargeDeal()) == null) ? 0 : chargeDeal.getPrice()) / 100;
        PeriodViewPagerAdapter periodViewPagerAdapter = this.z;
        Integer c2 = periodViewPagerAdapter != null ? periodViewPagerAdapter.c(this.F) : null;
        if (c2 != null && c2.intValue() == 2) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            constraintLayout.setVisibility(8);
            ConstraintLayout constraintLayout2 = this.o;
            if (constraintLayout2 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            constraintLayout2.setVisibility(0);
        }
        if (discountPrice == 0 || price == 0) {
            return;
        }
        if (i2 == 1) {
            TextView textView = this.m;
            if (textView == null) {
                kotlin.jvm.internal.l.c("mWeekDiscountPrice");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_period_rush_purchase, "string", "ttlive_period_rush_purchase"), new Object[]{Integer.valueOf(discountPrice)}), CharSequence.class, "com.byted.broadcast.lite"));
            StrikethroughText strikethroughText = this.n;
            if (strikethroughText == null) {
                kotlin.jvm.internal.l.c("mWeekOriginalPrice");
            }
            strikethroughText.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_period_price, "string", "ttlive_period_price"), new Object[]{Integer.valueOf(price)}), CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        if (i2 != 2) {
            return;
        }
        TextView textView2 = this.p;
        if (textView2 == null) {
            kotlin.jvm.internal.l.c("mMonthDiscountPrice");
        }
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_period_rush_purchase, "string", "ttlive_period_rush_purchase"), new Object[]{Integer.valueOf(discountPrice)}), CharSequence.class, "com.byted.broadcast.lite"));
        StrikethroughText strikethroughText2 = this.q;
        if (strikethroughText2 == null) {
            kotlin.jvm.internal.l.c("mMonthOriginalPrice");
        }
        strikethroughText2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_period_price, "string", "ttlive_period_price"), new Object[]{Integer.valueOf(price)}), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final void g() {
        this.x.add(com.bytedance.android.livesdk.utils.c.b.a(7L, 7L, TimeUnit.SECONDS, Schedulers.io()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        Log.d("PeriodPackageFragment", "changePriceView-----position = " + i2);
        i();
        TextView textView = this.r;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mPromotionTv");
        }
        textView.setVisibility(8);
        ConstraintLayout constraintLayout = this.l;
        if (constraintLayout == null) {
            kotlin.jvm.internal.l.c("mWeekDiscount");
        }
        constraintLayout.setVisibility(0);
        ConstraintLayout constraintLayout2 = this.o;
        if (constraintLayout2 == null) {
            kotlin.jvm.internal.l.c("mMonthDiscount");
        }
        constraintLayout2.setVisibility(0);
        PeriodViewPagerAdapter periodViewPagerAdapter = this.z;
        Integer c2 = periodViewPagerAdapter != null ? periodViewPagerAdapter.c(i2) : null;
        if (c2 != null && c2.intValue() == 1) {
            ConstraintLayout constraintLayout3 = this.l;
            if (constraintLayout3 == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            Animation animation = this.C;
            if (animation == null) {
                kotlin.jvm.internal.l.c("mTvEnterAnim");
            }
            constraintLayout3.startAnimation(animation);
            ConstraintLayout constraintLayout4 = this.o;
            if (constraintLayout4 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            Animation animation2 = this.D;
            if (animation2 == null) {
                kotlin.jvm.internal.l.c("mTvLeaveAnim");
            }
            constraintLayout4.startAnimation(animation2);
            return;
        }
        PeriodViewPagerAdapter periodViewPagerAdapter2 = this.z;
        Integer c3 = periodViewPagerAdapter2 != null ? periodViewPagerAdapter2.c(i2) : null;
        if (c3 != null && c3.intValue() == 2) {
            ConstraintLayout constraintLayout5 = this.l;
            if (constraintLayout5 == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            Animation animation3 = this.D;
            if (animation3 == null) {
                kotlin.jvm.internal.l.c("mTvLeaveAnim");
            }
            constraintLayout5.startAnimation(animation3);
            ConstraintLayout constraintLayout6 = this.o;
            if (constraintLayout6 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            Animation animation4 = this.C;
            if (animation4 == null) {
                kotlin.jvm.internal.l.c("mTvEnterAnim");
            }
            constraintLayout6.startAnimation(animation4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Log.d("PeriodPackageFragment", "loadCoinAnim");
        HSImageView hSImageView = this.s;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("mCoinAnimView");
        }
        hSImageView.setVisibility(0);
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new h(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
        SettingKey<String> settingKey = LiveConfigSettingKeys.PERIOD_COIN_WEBP_URL;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.PERIOD_COIN_WEBP_URL");
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(eVar.a(Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"))).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView2 = this.s;
        if (hSImageView2 == null) {
            kotlin.jvm.internal.l.c("mCoinAnimView");
        }
        hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/recharge/period/PeriodPackageFragment$loadCoinAnim$listener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        h() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            com.facebook.fresco.animation.b.a aVar;
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 == null || !ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                return;
            }
            PeriodPackageFragment.this.B = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
            if (!PeriodPackageFragment.this.isShowing() || (aVar = PeriodPackageFragment.this.B) == null) {
                return;
            }
            aVar.start();
        }

        public void onFailure(String id, Throwable throwable) {
            PeriodPackageFragment.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, boolean z) {
        Log.d("PeriodPackageFragment", "changePromotionView-----position = " + i2 + ",isPromotionEnter = " + z);
        i();
        TextView textView = this.r;
        if (textView == null) {
            kotlin.jvm.internal.l.c("mPromotionTv");
        }
        textView.setVisibility(0);
        PeriodViewPagerAdapter periodViewPagerAdapter = this.z;
        Integer c2 = periodViewPagerAdapter != null ? periodViewPagerAdapter.c(i2) : null;
        if (c2 != null && c2.intValue() == 1) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = this.o;
            if (constraintLayout2 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            constraintLayout2.setVisibility(8);
            if (z) {
                TextView textView2 = this.r;
                if (textView2 == null) {
                    kotlin.jvm.internal.l.c("mPromotionTv");
                }
                Animation animation = this.C;
                if (animation == null) {
                    kotlin.jvm.internal.l.c("mTvEnterAnim");
                }
                textView2.startAnimation(animation);
                ConstraintLayout constraintLayout3 = this.l;
                if (constraintLayout3 == null) {
                    kotlin.jvm.internal.l.c("mWeekDiscount");
                }
                Animation animation2 = this.D;
                if (animation2 == null) {
                    kotlin.jvm.internal.l.c("mTvLeaveAnim");
                }
                constraintLayout3.startAnimation(animation2);
                return;
            }
            TextView textView3 = this.r;
            if (textView3 == null) {
                kotlin.jvm.internal.l.c("mPromotionTv");
            }
            Animation animation3 = this.D;
            if (animation3 == null) {
                kotlin.jvm.internal.l.c("mTvLeaveAnim");
            }
            textView3.startAnimation(animation3);
            ConstraintLayout constraintLayout4 = this.l;
            if (constraintLayout4 == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            Animation animation4 = this.C;
            if (animation4 == null) {
                kotlin.jvm.internal.l.c("mTvEnterAnim");
            }
            constraintLayout4.startAnimation(animation4);
            return;
        }
        PeriodViewPagerAdapter periodViewPagerAdapter2 = this.z;
        Integer c3 = periodViewPagerAdapter2 != null ? periodViewPagerAdapter2.c(i2) : null;
        if (c3 != null && c3.intValue() == 2) {
            ConstraintLayout constraintLayout5 = this.l;
            if (constraintLayout5 == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            constraintLayout5.setVisibility(8);
            ConstraintLayout constraintLayout6 = this.o;
            if (constraintLayout6 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            constraintLayout6.setVisibility(0);
            if (z) {
                TextView textView4 = this.r;
                if (textView4 == null) {
                    kotlin.jvm.internal.l.c("mPromotionTv");
                }
                Animation animation5 = this.C;
                if (animation5 == null) {
                    kotlin.jvm.internal.l.c("mTvEnterAnim");
                }
                textView4.startAnimation(animation5);
                ConstraintLayout constraintLayout7 = this.o;
                if (constraintLayout7 == null) {
                    kotlin.jvm.internal.l.c("mMonthDiscount");
                }
                Animation animation6 = this.D;
                if (animation6 == null) {
                    kotlin.jvm.internal.l.c("mTvLeaveAnim");
                }
                constraintLayout7.startAnimation(animation6);
                return;
            }
            TextView textView5 = this.r;
            if (textView5 == null) {
                kotlin.jvm.internal.l.c("mPromotionTv");
            }
            Animation animation7 = this.D;
            if (animation7 == null) {
                kotlin.jvm.internal.l.c("mTvLeaveAnim");
            }
            textView5.startAnimation(animation7);
            ConstraintLayout constraintLayout8 = this.o;
            if (constraintLayout8 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            Animation animation8 = this.C;
            if (animation8 == null) {
                kotlin.jvm.internal.l.c("mTvEnterAnim");
            }
            constraintLayout8.startAnimation(animation8);
        }
    }

    private final void i() {
        if (isShowing()) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout == null) {
                kotlin.jvm.internal.l.c("mWeekDiscount");
            }
            constraintLayout.clearAnimation();
            ConstraintLayout constraintLayout2 = this.o;
            if (constraintLayout2 == null) {
                kotlin.jvm.internal.l.c("mMonthDiscount");
            }
            constraintLayout2.clearAnimation();
            TextView textView = this.r;
            if (textView == null) {
                kotlin.jvm.internal.l.c("mPromotionTv");
            }
            textView.clearAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (isShowing()) {
            Log.d("PeriodPackageFragment", "clearCoinAnim");
            com.facebook.fresco.animation.b.a aVar = this.B;
            if (aVar != null) {
                aVar.stop();
            }
            this.B = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
        }
    }

    private final void a(boolean z) {
        int width;
        View view = getView();
        if (view != null) {
            if (z) {
                if (getIsVertical()) {
                    width = view.getHeight();
                } else {
                    width = view.getWidth();
                }
                this.u = width;
            }
            view.post((Runnable) ZeusTransformUtils.preCheckCast(new m(z, view), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PeriodPackageFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements Runnable {
        final /* synthetic */ boolean b;
        final /* synthetic */ View c;

        m(boolean z, View view) {
            this.b = z;
            this.c = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TranslateAnimation translateAnimation;
            if (PeriodPackageFragment.this.getIsVertical()) {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.b ? 0.0f : PeriodPackageFragment.this.u, this.b ? PeriodPackageFragment.this.u : 0.0f);
            } else {
                translateAnimation = new TranslateAnimation(this.b ? 0.0f : PeriodPackageFragment.this.u, this.b ? PeriodPackageFragment.this.u : 0.0f, 0.0f, 0.0f);
            }
            translateAnimation.setDuration(300L);
            translateAnimation.setFillAfter(true);
            this.c.startAnimation((Animation) ZeusTransformUtils.preCheckCast(translateAnimation, Animation.class, "com.byted.broadcast.lite"));
        }
    }
}
