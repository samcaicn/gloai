package com.bytedance.android.livesdk.rank.entrance.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.av;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.rank.entrance.RankContext;
import com.bytedance.android.livesdk.rank.entrance.repository.AllRankEntranceRepository;
import com.bytedance.android.livesdk.rank.entrance.utils.RankEntranceLogger;
import com.bytedance.android.livesdk.utils.q;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: VerticalRankEntranceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\"\u001a\n \f*\u0004\u0018\u00010#0#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0002J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020\u001bH\u0002J \u0010)\u001a\n \f*\u0004\u0018\u00010#0#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0018\u0010*\u001a\n \f*\u0004\u0018\u00010+0+2\u0006\u0010,\u001a\u00020\u0012H\u0002J\u0010\u0010-\u001a\n \f*\u0004\u0018\u00010#0#H\u0002J\u001f\u0010.\u001a\u00020/2\u0010\u00100\u001a\f\u0012\u0006\b\u0001\u0012\u000202\u0018\u000101H\u0016¢\u0006\u0002\u00103J\u001f\u00104\u001a\u00020/2\u0010\u00100\u001a\f\u0012\u0006\b\u0001\u0012\u000202\u0018\u000101H\u0016¢\u0006\u0002\u00103J\b\u00105\u001a\u00020/H\u0016J\u0010\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R#\u0010\u0015\u001a\n \f*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001a\u001a\n \f*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u001f\u001a\n \f*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b \u0010\u001d¨\u00068"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "animating", "", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "currItem", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "hideAllAnimation", "iconView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "getIconView", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "iconView$delegate", "Lkotlin/Lazy;", "nextTextView", "", "rankCtx", "Lcom/bytedance/android/livesdk/rank/entrance/RankContext;", "textContainer", "Landroid/widget/FrameLayout;", "getTextContainer", "()Landroid/widget/FrameLayout;", "textContainer$delegate", "textView1", "Landroid/widget/TextView;", "getTextView1", "()Landroid/widget/TextView;", "textView1$delegate", "textView2", "getTextView2", "textView2$delegate", "getHideAnimator", "Landroid/animation/ObjectAnimator;", "view", "Landroid/view/View;", "needAnim", "getLayoutId", "getNextTextView", "getShowAnimator", "getTextContainerResizeAnimator", "Landroid/animation/ValueAnimator;", "toWidth", "getWidgetFadeInAnimator", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "openRankDialog", "rankType", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VerticalRankEntranceWidget extends LiveRecyclableWidget {
    private RankContext e;
    private VerticalRankEntranceItem g;
    private boolean h;
    private boolean i;
    private final kotlin.g a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private CompositeDisposable f = new CompositeDisposable();
    private int j = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public final HSImageView b() {
        return (HSImageView) ZeusTransformUtils.preCheckCast(this.a.a(), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView c() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView d() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.c.a(), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout e() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.d.a(), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "newItem", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Consumer<VerticalRankEntranceItem> {
        final /* synthetic */ RankEntranceLogger b;

        d(RankEntranceLogger rankEntranceLogger) {
            this.b = rankEntranceLogger;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: VerticalRankEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceWidget$d$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<Animator, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(Animator animator) {
                l.d(animator, "it");
                View view = VerticalRankEntranceWidget.this.contentView;
                l.b(view, "contentView");
                ay.c(view);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: VerticalRankEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceWidget$d$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass2 extends m implements Function1<Animator, ab> {
            final /* synthetic */ TextView a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TextView textView) {
                super(1);
                this.a = textView;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(Animator animator) {
                l.d(animator, "it");
                TextView textView = this.a;
                l.b(textView, "currView");
                ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: VerticalRankEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceWidget$d$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<Animator, ab> {
            final /* synthetic */ TextView a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(TextView textView) {
                super(1);
                this.a = textView;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(Animator animator) {
                l.d(animator, "it");
                ay.c((View) ZeusTransformUtils.preCheckCast(this.a, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: VerticalRankEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceWidget$d$4, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass4 extends m implements Function1<Animator, ab> {
            AnonymousClass4() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(Animator animator) {
                l.d(animator, "it");
                VerticalRankEntranceWidget.this.h = false;
            }
        }

        public /* synthetic */ void accept(Object obj) {
            a((VerticalRankEntranceItem) ZeusTransformUtils.preCheckCast(obj, VerticalRankEntranceItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(VerticalRankEntranceItem verticalRankEntranceItem) {
            if (VerticalRankEntranceWidget.this.h) {
                return;
            }
            boolean z = true;
            VerticalRankEntranceWidget.this.h = true;
            this.b.a(verticalRankEntranceItem.getRankType(), verticalRankEntranceItem.getContentType(), true);
            TextView f = VerticalRankEntranceWidget.this.f();
            TextView d = f == VerticalRankEntranceWidget.this.c() ? VerticalRankEntranceWidget.this.d() : VerticalRankEntranceWidget.this.c();
            int contentType = verticalRankEntranceItem.getContentType();
            VerticalRankEntranceItem verticalRankEntranceItem2 = VerticalRankEntranceWidget.this.g;
            if (verticalRankEntranceItem2 != null && contentType == verticalRankEntranceItem2.getContentType()) {
                z = false;
            }
            f.setText((CharSequence) ZeusTransformUtils.preCheckCast(verticalRankEntranceItem.getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (VerticalRankEntranceWidget.this.i) {
                if (VerticalRankEntranceWidget.this.g == null) {
                    View view = VerticalRankEntranceWidget.this.contentView;
                    l.b(view, "contentView");
                    ay.c(view);
                } else {
                    l.b(d, "currView");
                    ay.a((View) ZeusTransformUtils.preCheckCast(d, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                FrameLayout e = VerticalRankEntranceWidget.this.e();
                l.b(e, "textContainer");
                e.getLayoutParams().width = (int) f.getPaint().measureText(verticalRankEntranceItem.getContent());
                VerticalRankEntranceWidget.this.e().requestLayout();
                ay.c((View) ZeusTransformUtils.preCheckCast(f, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                VerticalRankEntranceWidget.this.h = false;
            } else {
                if (VerticalRankEntranceWidget.this.g == null) {
                    ((ObjectAnimator) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.c.a((Animator) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.j(), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObjectAnimator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
                } else {
                    VerticalRankEntranceWidget verticalRankEntranceWidget = VerticalRankEntranceWidget.this;
                    l.b(d, "currView");
                    ((ObjectAnimator) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.c.b((Animator) ZeusTransformUtils.preCheckCast(verticalRankEntranceWidget.b((View) ZeusTransformUtils.preCheckCast(d, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(d), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObjectAnimator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
                }
                VerticalRankEntranceWidget.this.a((int) f.getPaint().measureText(verticalRankEntranceItem.getContent())).start();
                ((ObjectAnimator) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.c.b(com.bytedance.android.live.core.utils.c.a((Animator) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.a((View) ZeusTransformUtils.preCheckCast(f, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(f), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass4(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObjectAnimator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
            }
            com.bytedance.android.livesdk.chatroom.n.l.a(VerticalRankEntranceWidget.this.b(), verticalRankEntranceItem.getIcon());
            VerticalRankEntranceWidget.this.g = verticalRankEntranceItem;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Integer;)Ljava/lang/Void;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends m implements Function1 {
        public static final e a = new e();

        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Void a(Integer num) {
            Log.e("VerticalRankEntrance", "榜单Lynx Dialog未能打开");
            return null;
        }
    }

    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<HSImageView> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HSImageView invoke() {
            return (HSImageView) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_icon, "id", "rank_entrance_icon")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g extends m implements Function0<TextView> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_text1, "id", "rank_entrance_text1")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h extends m implements Function0<TextView> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_text2, "id", "rank_entrance_text2")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f extends m implements Function0<FrameLayout> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(VerticalRankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_text_container, "id", "rank_entrance_text_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView f() {
        int i = this.j;
        this.j = i + 1;
        if (i % 2 == 0) {
            TextView c2 = c();
            l.b(c2, "textView1");
            return c2;
        }
        TextView d2 = d();
        l.b(d2, "textView2");
        return d2;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_vertical_rank_entrance, "layout", "ttlive_vertical_rank_entrance");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
        Log.d("VerticalRankEntrance", "onInit");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        IConstantNullable n;
        IRankContext iRankContext;
        Log.d("VerticalRankEntrance", "onLoad");
        this.f = new CompositeDisposable();
        boolean z = false;
        this.h = false;
        this.g = (VerticalRankEntranceItem) ZeusTransformUtils.preCheckCast((Object) null, VerticalRankEntranceItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        FrameLayout e2 = e();
        l.b(e2, "textContainer");
        e2.getLayoutParams().width = 0;
        e().requestLayout();
        View view = this.contentView;
        l.b(view, "contentView");
        ay.a(view);
        TextView c2 = c();
        l.b(c2, "textView1");
        ay.a((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView d2 = d();
        l.b(d2, "textView2");
        ay.a((View) ZeusTransformUtils.preCheckCast(d2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        i a2 = i.a.a(i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null);
        if (a2 == null || (n = a2.n()) == null || (iRankContext = (IRankContext) ZeusTransformUtils.preCheckCast(n.c(), IRankContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        if (iRankContext == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.rank.entrance.RankContext");
        }
        RankContext rankContext = (RankContext) ZeusTransformUtils.preCheckCast(iRankContext, RankContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = rankContext;
        if (rankContext == null) {
            l.c("rankCtx");
        }
        RankEntranceLogger rankEntranceLogger = new RankEntranceLogger(rankContext.getD());
        this.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(rankEntranceLogger), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        float a3 = q.a(com.bytedance.android.live.core.utils.l.a(aVar).c());
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        l.b(aVar2, "dataCenter");
        if (!com.bytedance.android.live.core.utils.l.a(aVar2).c()) {
            double d3 = a3;
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
            if (d3 >= ((av) ZeusTransformUtils.preCheckCast(settingKey.getValue(), av.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
                SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
                l.b(settingKey2, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
                if (d3 <= ((av) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), av.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
                    SettingKey settingKey3 = LiveConfigSettingKeys.LIVE_LOW_SCORE_DEGRADE_CONFIG;
                    l.b(settingKey3, "LiveConfigSettingKeys.LI…_LOW_SCORE_DEGRADE_CONFIG");
                    if (((av) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), av.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d()) {
                        z = true;
                    }
                }
            }
        }
        this.i = z;
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gU;
        l.b(cVar, "LivePluginProperties.LIV…OW_SCORE_DOWNGRADE_ENABLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num != null && num.intValue() == 1) {
            this.i = true;
        }
        RankContext rankContext2 = this.e;
        if (rankContext2 == null) {
            l.c("rankCtx");
        }
        k.a(k.b(((AllRankEntranceRepository) ZeusTransformUtils.preCheckCast(rankContext2.a().c(), AllRankEntranceRepository.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(rankEntranceLogger), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.f);
    }

    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ RankEntranceLogger b;

        c(RankEntranceLogger rankEntranceLogger) {
            this.b = rankEntranceLogger;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VerticalRankEntranceItem verticalRankEntranceItem = VerticalRankEntranceWidget.this.g;
            if (verticalRankEntranceItem != null) {
                Log.d("VerticalRankEntrance", "打开榜单：" + verticalRankEntranceItem.getContent() + " (" + verticalRankEntranceItem.getRankType() + ')');
                this.b.b(verticalRankEntranceItem.getRankType(), verticalRankEntranceItem.getContentType(), true);
                VerticalRankEntranceWidget.this.b(verticalRankEntranceItem.getRankType());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator j() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f);
        l.b(ofFloat, "it");
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofFloat.setDuration(300L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator a(int i) {
        FrameLayout e2 = e();
        l.b(e2, "textContainer");
        ValueAnimator ofInt = ValueAnimator.ofInt(e2.getLayoutParams().width, i);
        l.b(ofInt, "it");
        ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofInt.setDuration(300L);
        ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return ofInt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerticalRankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceWidget$getTextContainerResizeAnimator$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FrameLayout e = VerticalRankEntranceWidget.this.e();
            l.b(e, "textContainer");
            ViewGroup.LayoutParams layoutParams = e.getLayoutParams();
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                layoutParams.width = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                VerticalRankEntranceWidget.this.e().requestLayout();
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator a(View view, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.9f);
        l.b(ofFloat, "it");
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofFloat.setDuration(z ? 300L : 0L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator b(View view, boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 0.9f, 0.0f);
        l.b(ofFloat, "it");
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ofFloat.setDuration(z ? 300L : 0L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        IRankService iRankService = (IRankService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRankService.class), IRankService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context = this.context;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        l.b(aVar2, "dataCenter");
        Room a2 = com.bytedance.android.live.core.utils.l.a(aVar2).a();
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        l.b(aVar3, "dataCenter");
        iRankService.showAnnieHourRankDialog(context, aVar, i, a2, com.bytedance.android.live.core.utils.l.a(aVar3).c(), true, System.currentTimeMillis(), ak.a(), (Function1) ZeusTransformUtils.preCheckCast(e.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        Log.d("VerticalRankEntrance", "onUnload");
        this.f.dispose();
    }
}
