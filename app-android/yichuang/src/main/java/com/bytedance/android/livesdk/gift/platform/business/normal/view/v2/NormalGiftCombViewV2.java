package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Build;
import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.INormalGiftAnimatorCreator;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback;
import com.bytedance.android.livesdk.gift.platform.business.normal.listener.GiftPlayListener;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView;
import com.bytedance.android.livesdk.gift.platform.business.tray.BigGiftTrayMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.strategy.DouyinGiftUIStrategy;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: NormalGiftCombViewV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018*\u0001\f\u0018\u0000 G2\u00020\u0001:\u0001GB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\b\u0010)\u001a\u00020&H\u0016J\b\u0010*\u001a\u00020&H\u0016J\u001c\u0010+\u001a\u00020&2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J$\u0010+\u001a\u00020&2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010.\u001a\u00020\tH\u0002J \u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007J\b\u00104\u001a\u00020\tH\u0002J\u001a\u00105\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u00020\tH\u0016J\b\u00107\u001a\u00020&H\u0016J\b\u00108\u001a\u00020&H\u0016J\b\u00109\u001a\u00020&H\u0016J\u0012\u0010:\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010;\u001a\u00020&2\b\u0010<\u001a\u0004\u0018\u00010\u00192\u0006\u00106\u001a\u00020\tH\u0016J\u0012\u0010=\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016J\u0018\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u0007H\u0016J\u0010\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020\u0007H\u0016J\u0010\u0010C\u001a\u00020&2\u0006\u0010!\u001a\u00020\tH\u0016J\b\u0010D\u001a\u00020&H\u0016J\u0010\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020\tH\u0002R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n $*\u0004\u0018\u00010#0#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2;", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/BaseNormalGiftCombView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "isInLandscapeSpiltMode", "", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "callback", "com/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$callback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$callback$1;", "clickListener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/NormalGiftEventListener;", "curAnimator", "Landroid/animation/AnimatorSet;", "disposable", "Lio/reactivex/disposables/Disposable;", "duration", "", "giftAnimatorCreator", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/INormalGiftAnimatorCreator;", "giftMsg", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "giftPlayListener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/GiftPlayListener;", "isComboAnimating", "isPk", "isReleased", "listener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/GiftAnimationListener;", "showCombo", "strategy", "Lcom/bytedance/android/livesdk/gift/platform/core/strategy/IGiftUIStrategy;", "kotlin.jvm.PlatformType", "bindGiftIconImage", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "cancelComboAnimation", "exit", "frescoLoadBitmap", "view", "Landroid/widget/ImageView;", "clipRound", "getNewBitmap", "Landroid/graphics/Bitmap;", "bitmap", "newWidth", "newHeight", "isAutoExit", "playAnimation", "isRTL", "playContinueAnimation", "release", "resetUI", "setClickListener", "setGiftMessage", "msg", "setGiftPlayListener", "setPosition", "x", "y", "setRoomOrientation", "orientation", "setShowCombo", "stopAnimation", "toggleGiftIcon", "showIcon", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NormalGiftCombViewV2 extends BaseNormalGiftCombView {
    public static final a a = new a(null);
    private long b;
    private AnimatorSet c;
    private boolean d;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.a e;
    private com.bytedance.android.livesdk.gift.platform.business.normal.listener.d f;
    private com.bytedance.android.livesdk.gift.platform.business.normal.e.b g;
    private Disposable h;
    private boolean i;
    private boolean j;
    private boolean k;
    private final com.bytedance.android.livesdk.gift.platform.core.strategy.c l;
    private final INormalGiftAnimatorCreator m;
    private GiftPlayListener n;
    private final c o;
    private final boolean p;
    private HashMap q;

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public View a(int i) {
        if (this.q == null) {
            this.q = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.q.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void setRoomOrientation(int orientation) {
    }

    public static final /* synthetic */ void a(NormalGiftCombViewV2 normalGiftCombViewV2, Disposable disposable) {
        normalGiftCombViewV2.h = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NormalGiftCombViewV2(android.content.Context r3, android.util.AttributeSet r4, int r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2.<init>(android.content.Context, android.util.AttributeSet, int, boolean):void");
    }

    /* compiled from: NormalGiftCombViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$Companion;", "", "()V", "DEFAULT_COMBO_COUNT", "", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: NormalGiftCombViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$callback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimationCallback;", "combAnimationEnd", "", "combAnimationStart", "entryAnimationEnd", "entryAnimationStart", "exitAnimationEnd", "waitEnd", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements NormalGiftAnimationCallback {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: NormalGiftCombViewV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<T> implements Consumer<Long> {
            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void a(Long l) {
                c.this.f();
            }
        }

        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback
        public void a() {
            GiftPlayListener giftPlayListener = NormalGiftCombViewV2.this.n;
            if (giftPlayListener != null) {
                giftPlayListener.a();
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback
        public void c() {
            GiftPlayListener giftPlayListener = NormalGiftCombViewV2.this.n;
            if (giftPlayListener != null) {
                giftPlayListener.a();
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback
        public void b() {
            if (!ZeusTransformUtils.instanceOf(NormalGiftCombViewV2.this.g, BigGiftTrayMessage.class) && NormalGiftCombViewV2.this.d && ((LinearLayout) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite")) != null) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite");
                l.b(linearLayout, "combo_body");
                linearLayout.setVisibility(0);
                NormalGiftCombViewV2 normalGiftCombViewV2 = NormalGiftCombViewV2.this;
                normalGiftCombViewV2.c = normalGiftCombViewV2.m.b((LinearLayout) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite"), (NormalGiftAnimationCallback) ZeusTransformUtils.preCheckCast(this, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite"));
                NormalGiftCombViewV2.this.j = true;
                AnimatorSet animatorSet = NormalGiftCombViewV2.this.c;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            }
            d();
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback
        public void d() {
            GiftIconMaskView giftIconMaskView;
            Disposable disposable = NormalGiftCombViewV2.this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            if (NormalGiftCombViewV2.this.g()) {
                NormalGiftCombViewV2 normalGiftCombViewV2 = NormalGiftCombViewV2.this;
                NormalGiftCombViewV2.a(normalGiftCombViewV2, Observable.timer(normalGiftCombViewV2.b, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite")));
            }
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar = NormalGiftCombViewV2.this.g;
            int o = bVar != null ? bVar.o() : 0;
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar2 = NormalGiftCombViewV2.this.g;
            int a2 = o * (bVar2 != null ? bVar2.a() : 0);
            if (ZeusTransformUtils.instanceOf(NormalGiftCombViewV2.this.l, DouyinGiftUIStrategy.class) && ((DouyinGiftUIStrategy) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.l, DouyinGiftUIStrategy.class, "com.byted.broadcast.lite")).f(a2) >= 2 && (giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite")) != null) {
                giftIconMaskView.a();
            }
            NormalGiftCombViewV2.this.j = false;
            com.bytedance.android.livesdk.gift.platform.business.normal.listener.a aVar = NormalGiftCombViewV2.this.e;
            if (aVar != null) {
                aVar.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: NormalGiftCombViewV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                NormalGiftCombViewV2.this.c = NormalGiftCombViewV2.this.m.c((View) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this, View.class, "com.byted.broadcast.lite"), (NormalGiftAnimationCallback) ZeusTransformUtils.preCheckCast(c.this, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite"));
                AnimatorSet animatorSet = NormalGiftCombViewV2.this.c;
                if (animatorSet != null) {
                    animatorSet.start();
                }
                com.bytedance.android.livesdk.gift.platform.business.normal.listener.a aVar = NormalGiftCombViewV2.this.e;
                if (aVar != null) {
                    aVar.b();
                }
            }
        }

        public void f() {
            NormalGiftCombViewV2.this.post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.NormalGiftAnimationCallback
        public void e() {
            com.bytedance.android.livesdk.gift.platform.business.normal.listener.a aVar = NormalGiftCombViewV2.this.e;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void a() {
        f();
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_count, "id", "combo_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "combo_count");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(1), CharSequence.class, "com.byted.broadcast.lite"));
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout, "combo_body");
        linearLayout.setVisibility(8);
        setAlpha(1.0f);
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite");
        if (giftIconMaskView != null) {
            giftIconMaskView.b();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void setShowCombo(boolean showCombo) {
        this.d = showCombo;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar, boolean z) {
        String str;
        Spanned fromHtml;
        User n;
        String nickName;
        User n2;
        User owner;
        User k;
        String nickName2;
        User k2;
        com.bytedance.android.live.base.model.user.d border;
        User k3;
        this.g = bVar;
        int o = (bVar != null ? bVar.o() : 0) * (bVar != null ? bVar.a() : 0);
        int a2 = this.l.a(o);
        this.b = this.l.e(o);
        View a3 = a(ZeusTransformUtils.mapRes(R.id.normal_gift_bg_view, "id", "normal_gift_bg_view"));
        if (a3 != null) {
            a3.setBackgroundResource(a2);
        }
        a((ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.user_avatar_iv, "id", "user_avatar_iv")), ImageView.class, "com.byted.broadcast.lite"), (bVar == null || (k3 = bVar.k()) == null) ? null : k3.getAvatarThumb());
        if (bVar != null && (k2 = bVar.k()) != null && (border = k2.getBorder()) != null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.iv_avatar_border, "id", "iv_avatar_border")), HSImageView.class, "com.byted.broadcast.lite"), border.a());
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.user_name_tv, "id", "user_name_tv")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ((bVar == null || (k = bVar.k()) == null || (nickName2 = k.getNickName()) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(nickName2, CharSequence.class, "com.byted.broadcast.lite")));
        }
        Spannable spannable = e.a;
        if ((bVar != null ? bVar.m() : null) != null) {
            Text m = bVar.m();
            String j = bVar.j();
            Spannable a4 = e.a(m, j != null ? j : "");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_description_tv, "id", "gift_description_tv")), TextView.class, "com.byted.broadcast.lite");
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a4, CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            if (bVar == null || (str = bVar.j()) == null) {
                str = "";
            }
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_description_tv, "id", "gift_description_tv")), TextView.class, "com.byted.broadcast.lite");
            if (textView3 != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
            IService a5 = com.bytedance.android.live.m.e.a(m.class);
            l.b(a5, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a5, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (!l.a((currentRoom == null || (owner = currentRoom.getOwner()) == null) ? null : owner.getId(), (bVar == null || (n2 = bVar.n()) == null) ? null : n2.getId())) {
                int a6 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (bVar == null || (n = bVar.n()) == null || (nickName = n.getNickName()) == null) ? "" : nickName, 0, false, 6, (Object) null);
                if (a6 != -1) {
                    Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                    String substring = str.substring(0, a6);
                    l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                    String substring2 = str.substring(a6);
                    l.c(substring2, "(this as java.lang.String).substring(startIndex)");
                    StringBuilder sb = new StringBuilder();
                    sb.append(substring);
                    sb.append(" <font color = '#FACE15'>" + substring2 + "</font> ");
                    com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(bVar != null ? bVar.i() : 0L);
                    sb.append(findGiftById != null ? findGiftById.a() : null);
                    String sb2 = sb.toString();
                    if (Build.VERSION.SDK_INT >= 24) {
                        fromHtml = Html.fromHtml(sb2, 0);
                    } else {
                        fromHtml = Html.fromHtml(sb2);
                    }
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_description_tv, "id", "gift_description_tv")), TextView.class, "com.byted.broadcast.lite");
                    l.b(textView4, "gift_description_tv");
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(fromHtml, CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar, BigGiftTrayMessage.class)) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.group_body, "id", "group_body")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            View a7 = a(ZeusTransformUtils.mapRes(R.id.dummy_view, "id", "dummy_view"));
            if (a7 != null) {
                a7.setVisibility(0);
            }
            if (!((BigGiftTrayMessage) ZeusTransformUtils.preCheckCast(bVar, BigGiftTrayMessage.class, "com.byted.broadcast.lite")).getA()) {
                a(false);
                return;
            } else {
                a(true);
                a(((BigGiftTrayMessage) ZeusTransformUtils.preCheckCast(bVar, BigGiftTrayMessage.class, "com.byted.broadcast.lite")).e());
                return;
            }
        }
        a(true);
        if (this.d) {
            LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_count, "id", "combo_count")), TextView.class, "com.byted.broadcast.lite");
            if (textView5 != null) {
                textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(bVar != null ? bVar.c() : 1), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        a(bVar != null ? bVar.e() : null);
        int a8 = bVar != null ? bVar.a() : 1;
        if (a8 > 1) {
            View a9 = a(ZeusTransformUtils.mapRes(R.id.dummy_view, "id", "dummy_view"));
            if (a9 != null) {
                a9.setVisibility(8);
            }
            LinearLayout linearLayout4 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.group_body, "id", "group_body")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.group_count, "id", "group_count")), TextView.class, "com.byted.broadcast.lite");
            if (textView6 != null) {
                textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(a8), CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        View a10 = a(ZeusTransformUtils.mapRes(R.id.dummy_view, "id", "dummy_view"));
        if (a10 != null) {
            a10.setVisibility(0);
        }
        LinearLayout linearLayout5 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.group_body, "id", "group_body")), LinearLayout.class, "com.byted.broadcast.lite");
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(8);
        }
    }

    private final void a(boolean z) {
        if (z) {
            GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite");
            if (giftIconMaskView != null) {
                giftIconMaskView.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.linearLayout, "id", "linearLayout")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "linearLayout");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (this.p) {
                layoutParams.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_user_info_body_width_landscape_spilt, "dimen", "ttlive_gift_user_info_body_width_landscape_spilt"));
            } else {
                layoutParams.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_user_info_body_width, "dimen", "ttlive_gift_user_info_body_width"));
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.linearLayout, "id", "linearLayout")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout2, "linearLayout");
            linearLayout2.setLayoutParams(layoutParams);
            return;
        }
        GiftIconMaskView giftIconMaskView2 = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite");
        if (giftIconMaskView2 != null) {
            giftIconMaskView2.setVisibility(8);
        }
        LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.linearLayout, "id", "linearLayout")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout3, "linearLayout");
        ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
        if (this.p) {
            layoutParams2.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_user_info_body_width_no_icon_landscape_spilt, "dimen", "ttlive_gift_user_info_body_width_no_icon_landscape_spilt"));
        } else {
            layoutParams2.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_user_info_body_width_no_icon, "dimen", "ttlive_gift_user_info_body_width_no_icon"));
        }
        LinearLayout linearLayout4 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.linearLayout, "id", "linearLayout")), LinearLayout.class, "com.byted.broadcast.lite");
        l.b(linearLayout4, "linearLayout");
        linearLayout4.setLayoutParams(layoutParams2);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void a(int i, int i2) {
        this.m.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), i, i2);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void setClickListener(com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar) {
        this.f = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void a(com.bytedance.android.livesdk.gift.platform.business.normal.listener.a aVar, boolean z) {
        this.e = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.a.class, "com.byted.broadcast.lite");
        AnimatorSet a2 = this.m.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), (NormalGiftAnimationCallback) ZeusTransformUtils.preCheckCast(this.o, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite"));
        this.c = a2;
        if (a2 != null) {
            a2.start();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void b() {
        if (this.i) {
            return;
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_count, "id", "combo_count")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "combo_count");
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar = this.g;
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(bVar != null ? bVar.c() : 1), CharSequence.class, "com.byted.broadcast.lite"));
        AnimatorSet b2 = this.m.b((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.combo_body, "id", "combo_body")), LinearLayout.class, "com.byted.broadcast.lite"), (NormalGiftAnimationCallback) ZeusTransformUtils.preCheckCast(this.o, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite"));
        this.c = b2;
        this.j = true;
        if (b2 != null) {
            b2.start();
        }
    }

    public void f() {
        if (this.i) {
            return;
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.c;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.c;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.c = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
        }
        this.e = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.normal.listener.a.class, "com.byted.broadcast.lite");
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite");
        if (giftIconMaskView != null) {
            giftIconMaskView.b();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void c() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        if (!this.j || (animatorSet = this.c) == null || !animatorSet.isRunning() || (animatorSet2 = this.c) == null) {
            return;
        }
        animatorSet2.cancel();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void d() {
        f();
        this.e = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.normal.listener.a.class, "com.byted.broadcast.lite");
        this.f = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite");
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        this.i = true;
        this.k = false;
        GiftIconMaskView giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite");
        if (giftIconMaskView != null) {
            giftIconMaskView.b();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void e() {
        this.o.f();
        com.bytedance.android.livesdk.gift.platform.business.normal.listener.a aVar = this.e;
        if (aVar != null) {
            aVar.c();
        }
    }

    private final void a(ImageView imageView, ImageModel imageModel) {
        a(imageView, imageModel, true);
    }

    /* compiled from: NormalGiftCombViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$frescoLoadBitmap$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ boolean b;
        final /* synthetic */ ImageView c;

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
        }

        d(boolean z, ImageView imageView) {
            this.b = z;
            this.c = imageView;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            Bitmap b;
            if (bitmap == null) {
                return;
            }
            if (this.b) {
                b = com.bytedance.android.livesdk.gift.effect.c.a.a.a(bitmap);
            } else {
                b = com.bytedance.android.livesdk.gift.effect.c.a.a.b(bitmap);
            }
            if (b == null || b.isRecycled()) {
                return;
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageBitmap(b);
            }
            NormalGiftCombViewV2.this.invalidate();
        }
    }

    private final void a(ImageView imageView, ImageModel imageModel, boolean z) {
        IHostFrescoHelper iHostFrescoHelper = (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite");
        if (iHostFrescoHelper != null) {
            iHostFrescoHelper.loadFirstAvailableImageBitmap(imageModel, (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new d(z, imageView), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: NormalGiftCombViewV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/view/v2/NormalGiftCombViewV2$bindGiftIconImage$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IHostFrescoHelper.GetBitmapCallBack {
        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
        }

        b() {
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            float b;
            Bitmap a;
            GiftIconMaskView giftIconMaskView;
            if (!NormalGiftCombViewV2.this.p) {
                if (NormalGiftCombViewV2.this.k) {
                    b = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NormalGiftCombViewV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f);
                } else {
                    b = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NormalGiftCombViewV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 40.0f);
                }
            } else {
                b = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NormalGiftCombViewV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 28.0f);
            }
            int i = (int) b;
            if (bitmap == null) {
                NormalGiftCombViewV2 normalGiftCombViewV2 = NormalGiftCombViewV2.this;
                Bitmap decodeResource = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(normalGiftCombViewV2, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_gift, "drawable", "ttlive_ic_default_gift"));
                l.b(decodeResource, "BitmapFactory.decodeReso…e.ttlive_ic_default_gift)");
                a = normalGiftCombViewV2.a(decodeResource, i, i);
            } else {
                NormalGiftCombViewV2 normalGiftCombViewV22 = NormalGiftCombViewV2.this;
                Bitmap b2 = com.bytedance.android.livesdk.gift.effect.c.a.a.b(bitmap);
                l.b(b2, "BitmapTranslateUtils.createBitmapSafely(bitmap)");
                a = normalGiftCombViewV22.a(b2, i, i);
            }
            if (a == null || a.isRecycled() || (giftIconMaskView = (GiftIconMaskView) ZeusTransformUtils.preCheckCast(NormalGiftCombViewV2.this.a(ZeusTransformUtils.mapRes(R.id.gift_icon_animation_view, "id", "gift_icon_animation_view")), GiftIconMaskView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            giftIconMaskView.a(a);
        }
    }

    private final void a(ImageModel imageModel) {
        IHostFrescoHelper iHostFrescoHelper = (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite");
        if (iHostFrescoHelper != null) {
            iHostFrescoHelper.loadFirstAvailableImageBitmap(imageModel, (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new b(), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
        }
    }

    public final Bitmap a(Bitmap bitmap, int i, int i2) {
        l.d(bitmap, "bitmap");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(i / width, i2 / height);
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        return !ZeusTransformUtils.instanceOf(this.g, BigGiftTrayMessage.class);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.BaseNormalGiftCombView
    public void setGiftPlayListener(GiftPlayListener giftPlayListener) {
        this.n = (GiftPlayListener) ZeusTransformUtils.wrapperContextForParams(giftPlayListener, GiftPlayListener.class, "com.byted.broadcast.lite");
    }
}
