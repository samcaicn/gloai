package com.bytedance.android.livesdk.gift.fastgift;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: FastGiftViewV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 L2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001LB%\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\u000e\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\u001aJ\u0012\u0010.\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u000e\u00101\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J\b\u00104\u001a\u00020*H\u0014J\b\u00105\u001a\u00020*H\u0014J\b\u00106\u001a\u00020*H\u0002J\u0012\u00107\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109H\u0002J\b\u0010:\u001a\u00020*H\u0002J\u0012\u0010;\u001a\u00020*2\b\u0010<\u001a\u0004\u0018\u00010=H\u0002J\b\u0010>\u001a\u00020*H\u0002J\u0010\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020*H\u0002J\u0012\u0010C\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010AH\u0002J\u0010\u0010D\u001a\u00020*2\u0006\u0010E\u001a\u00020\u001aH\u0002J\b\u0010F\u001a\u00020*H\u0002J\u0010\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020\u001aH\u0002J\b\u0010I\u001a\u00020*H\u0002J\u0012\u0010I\u001a\u00020*2\b\u0010J\u001a\u0004\u0018\u00010KH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\n \u0010*\u0004\u0018\u00010\t0\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\"\u001a\n \u0010*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010#\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LifecycleOwner;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "circleProgressAnim", "Landroid/animation/ObjectAnimator;", "confirmDialog", "Landroid/app/Dialog;", "currentCount", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "giftImageSize", "giftViewAnim", "Landroid/animation/AnimatorSet;", "handler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "inCombo", "", "isIconInit", "isValid", "isVertical", "lifeCycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "loadIconDisposable", "Lio/reactivex/disposables/Disposable;", "repeatSendCount", "ringAnim", "sendGiftLogDisposable", "viewModel", "Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftViewModel;", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "handleComboClickDouyin", "", "handleComboClickHotsoon", "handleGray", "gray", "handleMsg", "msg", "Landroid/os/Message;", "initData", "initView", "log", "onAttachedToWindow", "onDetachedFromWindow", "onGiftIconClick", "showApiError", "error", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "showConfirm", "showGiftSendSuccessAnim", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "showLogin", "showMoneyNotEnough", "mMessage", "", "showRechargeDialog", "showToast", "toggleHint", "showHint", "trySendGift", "updateBackground", "show", "updateIconIfNeed", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.fastgift.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftViewV2 extends FrameLayout implements LifecycleOwner, WeakHandler.IHandler {
    public static final a a = new a(null);
    private final LifecycleRegistry b;
    private ObjectAnimator c;
    private AnimatorSet d;
    private ObjectAnimator e;
    private boolean f;
    private boolean g;
    private Dialog h;
    private final Integer i;
    private final int j;
    private Integer k;
    private boolean l;
    private final WeakHandler m;
    private boolean n;
    private final FastGiftViewModel o;
    private com.bytedance.ies.sdk.widgets.a p;
    private Disposable q;
    private Disposable r;
    private HashMap s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t implements Action {
        public static final t a = new t();

        t() {
        }

        public final void run() {
        }
    }

    public View a(int i2) {
        if (this.s == null) {
            this.s = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.s.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.s.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            FastGiftViewV2.this.i();
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Observer<com.bytedance.android.livesdk.gift.model.j> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.model.j jVar) {
            FastGiftViewV2.this.a(jVar);
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "fastGift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Observer<com.bytedance.android.livesdk.gift.model.c> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.model.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.model.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.model.c cVar) {
            FastGiftViewV2.this.a(cVar);
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "show", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            FastGiftViewV2 fastGiftViewV2 = FastGiftViewV2.this;
            if (bool == null) {
                bool = false;
            }
            fastGiftViewV2.c(bool.booleanValue());
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "e", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i<T> implements Observer<com.bytedance.android.live.base.c_.b> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.c_.b bVar) {
            FastGiftViewV2.this.a(bVar);
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "msg", "", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Observer<String> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            FastGiftViewV2.this.a(str);
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "notEnoughMessage", "Lcom/bytedance/android/livesdk/gift/fastgift/NotEnoughMessage;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Observer<NotEnoughMessage> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((NotEnoughMessage) ZeusTransformUtils.preCheckCast(obj, NotEnoughMessage.class, "com.byted.broadcast.lite"));
        }

        public final void a(NotEnoughMessage notEnoughMessage) {
            if (notEnoughMessage == null || !notEnoughMessage.getA()) {
                return;
            }
            FastGiftViewV2.this.b(notEnoughMessage.getB());
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "notLogin", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Observer<Boolean> {
        l() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, true)) {
                FastGiftViewV2.this.e();
            }
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "need", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Observer<Boolean> {
        m() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, true)) {
                FastGiftViewV2.this.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2$updateIconIfNeed$1$1$1", "com/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2$$special$$inlined$run$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r<T> implements Consumer<Bitmap> {
        r() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            if (!FastGiftViewV2.this.o.n()) {
                kotlin.jvm.internal.l.b(bitmap, "it");
                Bitmap a = com.bytedance.android.livesdk.gift.fastgift.g.a(bitmap, 60.0f);
                AutoRTLImageView autoRTLImageView = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(FastGiftViewV2.this.a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
                if (autoRTLImageView != null) {
                    autoRTLImageView.setImageBitmap(a);
                }
            } else {
                AutoRTLImageView autoRTLImageView2 = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(FastGiftViewV2.this.a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
                if (autoRTLImageView2 != null) {
                    autoRTLImageView2.setImageBitmap(bitmap);
                }
            }
            AutoRTLImageView autoRTLImageView3 = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(FastGiftViewV2.this.a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
            if (autoRTLImageView3 != null) {
                autoRTLImageView3.setAlpha(1.0f);
            }
            com.bytedance.ies.sdk.widgets.a aVar = FastGiftViewV2.this.p;
            if (aVar != null) {
                aVar.a("data_has_fast_gift", true);
            }
            FastGiftLoggerHelper.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s<T> implements Consumer<Throwable> {
        public static final s a = new s();

        s() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ FastGiftViewV2(Context context, AttributeSet attributeSet, int i2, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FastGiftViewV2(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4, r5, r6)
            r5 = 1
            r3.f = r5
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r5 = com.bytedance.android.livesdk.config.ak.G
            java.lang.String r6 = "LiveOtherSettingKeys.GIFT_REPEAT_SEND_TIMEOUT"
            kotlin.jvm.internal.l.b(r5, r6)
            java.lang.Object r5 = r5.getValue()
            java.lang.Class<java.lang.Integer> r6 = java.lang.Integer.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            java.lang.Integer r5 = (java.lang.Integer) r5
            r3.i = r5
            android.content.Context r6 = r3.getContext()
            android.content.Context r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r6, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            r0 = 1104150528(0x41d00000, float:26.0)
            float r6 = com.bytedance.common.utility.UIUtils.dip2Px(r6, r0)
            int r6 = (int) r6
            r3.j = r6
            r3.k = r5
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r5 = new com.bytedance.android.livesdkapi.depend.handler.WeakHandler
            java.lang.Class<com.bytedance.android.livesdkapi.depend.handler.WeakHandler$IHandler> r6 = com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r6, r1)
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler$IHandler r6 = (com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler) r6
            r5.<init>(r6)
            r3.m = r5
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r4)
            int r6 = com.byted.broadcast.lite.R.layout.ttlive_view_fast_gift
            java.lang.String r0 = "layout"
            java.lang.String r2 = "ttlive_view_fast_gift"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            java.lang.Class<android.view.ViewGroup> r0 = android.view.ViewGroup.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r5, r6, r0, r1)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r5 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            androidx.lifecycle.ViewModelProvider r4 = androidx.lifecycle.ViewModelProviders.of(r4)
            java.lang.Class<com.bytedance.android.livesdk.gift.fastgift.e> r5 = com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel.class
            androidx.lifecycle.ViewModel r4 = r4.get(r5)
            java.lang.String r5 = "ViewModelProviders.of(co…iftViewModel::class.java)"
            kotlin.jvm.internal.l.b(r4, r5)
            java.lang.Class<com.bytedance.android.livesdk.gift.fastgift.e> r5 = com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.gift.fastgift.e r4 = (com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel) r4
            r3.o = r4
            androidx.lifecycle.LifecycleRegistry r4 = new androidx.lifecycle.LifecycleRegistry
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r5 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r1)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            r4.<init>(r5)
            r3.b = r4
            androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.CREATED
            r4.markState(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV2.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "dataCenter");
        this.p = aVar;
        this.o.a(aVar);
        aVar.a("data_has_fast_gift", false);
        this.o.a((Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite"));
        FastGiftViewModel fastGiftViewModel = this.o;
        Object b2 = aVar.b("data_is_anchor", false);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        fastGiftViewModel.a(((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        Object b3 = aVar.b("data_is_portrait", true);
        kotlin.jvm.internal.l.b(b3, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(b3, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        c();
        b(true);
    }

    private final void a() {
        b(true);
        CircleProgressView circleProgressView = (CircleProgressView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.douyin_ring, "id", "douyin_ring")), CircleProgressView.class, "com.byted.broadcast.lite");
        if (circleProgressView != null) {
            circleProgressView.setVisibility(8);
        }
        View a2 = a(ZeusTransformUtils.mapRes(R.id.hotsoon_ring, "id", "hotsoon_ring"));
        if (a2 != null) {
            a2.setVisibility(8);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.count, "id", "count")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.count, "id", "count")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
        if (autoRTLImageView != null) {
            autoRTLImageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        AutoRTLImageView autoRTLImageView2 = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        LiveAccessibilityHelper.a(autoRTLImageView2, ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_toolbar_fast_gift, "string", "ttlive_a11y_toolbar_fast_gift")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastGiftViewV2.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FastGiftViewV2.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (!this.f || this.o.getO()) {
            return;
        }
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null || animatorSet == null || !animatorSet.isRunning()) {
            if (!this.o.o()) {
                if (this.d == null) {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 1.3f, 1.0f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 1.3f, 1.0f);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.d = animatorSet2;
                    animatorSet2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
                    AnimatorSet animatorSet3 = this.d;
                    if (animatorSet3 != null) {
                        animatorSet3.setDuration(300L);
                    }
                    AnimatorSet animatorSet4 = this.d;
                    if (animatorSet4 != null) {
                        animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new n(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                    }
                    AnimatorSet animatorSet5 = this.d;
                    if (animatorSet5 != null) {
                        animatorSet5.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
                    }
                }
                AnimatorSet animatorSet6 = this.d;
                if (animatorSet6 != null) {
                    animatorSet6.start();
                    return;
                }
                return;
            }
            d();
        }
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2$onGiftIconClick$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        n() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FastGiftViewV2.this.d();
        }
    }

    public final void a(boolean z) {
        a(this.o.q());
    }

    private final void b(boolean z) {
        int mapRes;
        Room c2;
        FastGiftViewModel fastGiftViewModel = this.o;
        if (fastGiftViewModel != null && (c2 = fastGiftViewModel.getC()) != null && c2.isD3Room() && this.o.n()) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_toolbar_icon_background_d3, "drawable", "ttlive_toolbar_icon_background_d3");
        } else if (this.g) {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_live_selector_toolbar_common_gift, "drawable", "ttlive_live_selector_toolbar_common_gift");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_live_selector_toolbar_common_gift_land, "drawable", "ttlive_live_selector_toolbar_common_gift_land");
        }
        if (!z) {
            mapRes = 0;
        }
        setBackgroundResource(mapRes);
    }

    private final void c() {
        a(this.o.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.model.c cVar) {
        if (this.f) {
            if (this.o.getD()) {
                com.bytedance.ies.sdk.widgets.a aVar = this.p;
                if (aVar != null) {
                    aVar.a("data_has_fast_gift", false);
                }
                this.n = true;
                return;
            }
            if (cVar != null) {
                ImageModel b2 = cVar.b();
                Disposable disposable = this.r;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.r = com.bytedance.android.livesdk.chatroom.utils.l.a(b2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new r(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(s.a, Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(t.a, Action.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        com.bytedance.live.datacontext.IConstantNullable<IAnimatedButtonController> q2;
        if (this.f && this.o.p() && !this.o.getO()) {
            FastGiftLoggerHelper.a(this.g);
            com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(RoomContext.class);
            IAnimatedButtonController iAnimatedButtonController = null;
            if (!ZeusTransformUtils.instanceOf(a2, RoomContext.class)) {
                a2 = null;
            }
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((RoomContext) ZeusTransformUtils.preCheckCast(a2, RoomContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), RoomContext.class, "com.byted.broadcast.lite");
            if (roomContext != null && (q2 = roomContext.q()) != null) {
                iAnimatedButtonController = (IAnimatedButtonController) ZeusTransformUtils.preCheckCast(q2.c(), IAnimatedButtonController.class, "com.byted.broadcast.lite");
            }
            if (iAnimatedButtonController != null) {
                iAnimatedButtonController.g();
            }
            this.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(-1).setEnterFrom("live_detail").setActionType("enableGift").setSource("gift").build()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        if (str != null) {
            au.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.f && this.o.p()) {
            Dialog dialog = this.h;
            if (dialog == null || !dialog.isShowing()) {
                com.bytedance.android.livesdk.gift.model.c q2 = this.o.q();
                int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_confirm_message_v2, "string", "ttlive_live_fast_gift_confirm_message_v2");
                Object[] objArr = new Object[2];
                objArr[0] = q2 != null ? Integer.valueOf(q2.e()) : 0;
                objArr[1] = "抖币";
                String a2 = an.a(mapRes, objArr);
                kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.stri….diamondCount ?: 0, \"抖币\")");
                FastGiftLoggerHelper.b();
                com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.a aVar = new com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                aVar.setTitle(a2);
                com.bytedance.android.livesdk.b_.a().b();
                this.h = (Dialog) ZeusTransformUtils.preCheckCast(new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4).a(6).b((View) ZeusTransformUtils.preCheckCast(aVar, View.class, "com.byted.broadcast.lite")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_send, "string", "ttlive_live_fast_gift_send"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new o(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_cancel, "string", "ttlive_live_fast_gift_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(p.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(q.a, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite")).b(), Dialog.class, "com.byted.broadcast.lite");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements DialogInterface.OnClickListener {
        o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            FastGiftViewV2.this.o.s();
            dialogInterface2.dismiss();
            FastGiftViewV2.this.o.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FastGiftViewV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p implements DialogInterface.OnClickListener {
        public static final p a = new p();

        p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q implements DialogInterface.OnDismissListener {
        public static final q a = new q();

        q() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            com.bytedance.android.livesdk.b_.a().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        if (this.f && this.o.p()) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
            } else {
                au.a(str);
            }
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.a aVar = this.p;
            if (aVar != null) {
                aVar.a("cmd_on_money_not_enough", num);
            }
            if (num != null && num.intValue() == 1) {
                h();
                return;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (activity != null) {
                ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).openWallet(activity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.model.j jVar) {
        if (this.f && jVar != null) {
            g();
        }
    }

    private final void g() {
        ObjectAnimator objectAnimator;
        Disposable disposable;
        if (this.o.o()) {
            ObjectAnimator objectAnimator2 = this.c;
            if (objectAnimator2 == null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat((CircleProgressView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.douyin_ring, "id", "douyin_ring")), CircleProgressView.class, "com.byted.broadcast.lite"), "progress", 360.0f, 0.0f);
                this.c = ofFloat;
                if (ofFloat != null) {
                    ofFloat.setDuration(this.i.intValue() * 1000);
                }
                ObjectAnimator objectAnimator3 = this.c;
                if (objectAnimator3 != null) {
                    objectAnimator3.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                }
            } else if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.c) != null) {
                objectAnimator.cancel();
            }
            CircleProgressView circleProgressView = (CircleProgressView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.douyin_ring, "id", "douyin_ring")), CircleProgressView.class, "com.byted.broadcast.lite");
            if (circleProgressView != null) {
                circleProgressView.setVisibility(0);
            }
            ObjectAnimator objectAnimator4 = this.c;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
            Disposable disposable2 = this.q;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.q) != null) {
                disposable.dispose();
            }
            this.q = Observable.timer(this.i.intValue(), TimeUnit.SECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            return;
        }
        this.l = false;
        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
        if (autoRTLImageView != null) {
            autoRTLImageView.setVisibility(0);
        }
        CircleProgressView circleProgressView2 = (CircleProgressView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.douyin_ring, "id", "douyin_ring")), CircleProgressView.class, "com.byted.broadcast.lite");
        if (circleProgressView2 != null) {
            circleProgressView2.setVisibility(8);
        }
        i();
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2$handleComboClickDouyin$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        b() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            CircleProgressView circleProgressView = (CircleProgressView) ZeusTransformUtils.preCheckCast(FastGiftViewV2.this.a(ZeusTransformUtils.mapRes(R.id.douyin_ring, "id", "douyin_ring")), CircleProgressView.class, "com.byted.broadcast.lite");
            if (circleProgressView != null) {
                circleProgressView.setVisibility(8);
            }
        }
    }

    private final void h() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            if (!ZeusTransformUtils.instanceOf(activity, FragmentActivity.class)) {
                activity = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("key_bundle_is_anchor", this.o.getD());
                bundle.putString("KEY_CHARGE_REASON", "shortcut_gift");
                IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
                if (iWalletService != null) {
                    iWalletService.showRechargeDialog(fragmentActivity, bundle, this.p, null);
                }
            }
        }
    }

    public void handleMsg(Message msg) {
        ObjectAnimator objectAnimator;
        if (msg != null && msg.what == 1) {
            Integer valueOf = Integer.valueOf(this.k.intValue() - 1);
            this.k = valueOf;
            if (kotlin.jvm.internal.l.a(valueOf.intValue(), 1) < 0) {
                this.l = false;
                AutoRTLImageView autoRTLImageView = (AutoRTLImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fast_gift, "id", "fast_gift")), AutoRTLImageView.class, "com.byted.broadcast.lite");
                if (autoRTLImageView != null) {
                    autoRTLImageView.setVisibility(0);
                }
                View a2 = a(ZeusTransformUtils.mapRes(R.id.hotsoon_ring, "id", "hotsoon_ring"));
                if (a2 != null) {
                    a2.setVisibility(8);
                }
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.count, "id", "count")), TextView.class, "com.byted.broadcast.lite");
                if (textView != null) {
                    textView.setVisibility(8);
                }
                b(true);
                this.m.removeMessages(1);
                ObjectAnimator objectAnimator2 = this.e;
                if (objectAnimator2 != null && objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.e) != null) {
                    objectAnimator.end();
                }
                i();
                return;
            }
            this.l = true;
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.count, "id", "count")), TextView.class, "com.byted.broadcast.lite");
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(this.k.intValue()), CharSequence.class, "com.byted.broadcast.lite"));
            }
            this.m.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.hint_view, "id", "hint_view")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.base.c_.b bVar) {
        if (bVar != null) {
            if (40001 == bVar.b()) {
                b("");
            } else if (this.f) {
                com.bytedance.android.live.core.utils.o.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Throwable) ZeusTransformUtils.preCheckCast(bVar, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        FastGiftLoggerHelper.a(this.o.r(), this.o.t(), this.o.getP(), this.g, this.o.getC(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.p, (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(this.o.f().getValue(), com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite"));
        this.o.u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        this.b.markState(Lifecycle.State.STARTED);
        a();
        this.o.f().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, "com.byted.broadcast.lite"));
        this.o.d().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, "com.byted.broadcast.lite"));
        this.o.e().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, "com.byted.broadcast.lite"));
        this.o.g().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, "com.byted.broadcast.lite"));
        this.o.h().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, "com.byted.broadcast.lite"));
        this.o.i().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, "com.byted.broadcast.lite"));
        this.o.j().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new l(), Observer.class, "com.byted.broadcast.lite"));
        this.o.k().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new m(), Observer.class, "com.byted.broadcast.lite"));
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.b.markState(Lifecycle.State.DESTROYED);
        this.f = false;
        this.o.v();
        this.n = false;
        this.l = false;
        this.k = this.i;
        this.m.removeCallbacksAndMessages((Object) null);
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDetachedFromWindow();
    }

    public Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(this.b, Lifecycle.class, "com.byted.broadcast.lite");
    }

    /* compiled from: FastGiftViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/FastGiftViewV2$Companion;", "", "()V", "DIP_VALUE_26", "", "DURATION_300", "", "FLOAT_1_POINT_3", "FLOAT_360", "MSG_WHAT_UPDATE_COUNT", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
