package com.bytedance.android.livesdk.interactivity.comment.view;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.ay;
import com.bytedance.android.livesdk.utils.az;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: CommentWidgetAnimator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u0010J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0013\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u001fR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/view/CommentWidgetAnimator;", "", "rootView", "Landroid/view/View;", "divider", "hint", "switch", "Lcom/airbnb/lottie/LottieAnimationView;", "bgColor", "", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/airbnb/lottie/LottieAnimationView;I)V", "backgroundDrawable", "Lcom/bytedance/android/livesdk/interactivity/comment/view/CommentInputDrawable;", "getBgColor", "()I", "block", "", "getBlock", "()Z", "setBlock", "(Z)V", "blockOffAnimatorController", "Lcom/bytedance/android/livesdk/utils/ManyAnimator$Controller;", "blockOnAnimatorController", "getDivider", "()Landroid/view/View;", "getHint", "getRootView", "getSwitch", "()Lcom/airbnb/lottie/LottieAnimationView;", "init", "", "isRunning", "logBlockClick", "withAnim", "toggle", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentWidgetAnimator {
    private ay.a a;
    private ay.a b;
    private final CommentInputDrawable c;
    private boolean d;
    private final View e;
    private final View f;
    private final View g;
    private final LottieAnimationView h;
    private final int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentWidgetAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function1<ay, ab> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i) {
            super(1);
            this.b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CommentWidgetAnimator.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<ay, ab> {
            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CommentWidgetAnimator.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01621 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                C01621() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: CommentWidgetAnimator.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "value", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01631 extends m implements Function2<View, Integer, ab> {
                    C01631() {
                        super(2);
                    }

                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
                        return ab.a;
                    }

                    public final void a(View view, int i) {
                        CommentWidgetAnimator.this.c.a(i);
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(500L);
                    com.bytedance.android.livesdk.utils.a.a(aVar, new int[]{a.this.b, a.this.b - com.bytedance.android.live.core.utils.ay.b(100)}, (TypeEvaluator) null, (Function2) ZeusTransformUtils.preCheckCast(new C01631(), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CommentWidgetAnimator.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a$1$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                AnonymousClass2() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: CommentWidgetAnimator.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "value", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$a$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01641 extends m implements Function2<View, Integer, ab> {
                    C01641() {
                        super(2);
                    }

                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
                        return ab.a;
                    }

                    public final void a(View view, int i) {
                        float f = i;
                        CommentWidgetAnimator.this.c.setAlpha((int) (0.3f * f));
                        View g = CommentWidgetAnimator.this.getG();
                        if (g != null) {
                            g.setAlpha(f / NormalGiftView.ALPHA_255);
                        }
                        View f2 = CommentWidgetAnimator.this.getF();
                        if (f2 != null) {
                            f2.setAlpha(f / NormalGiftView.ALPHA_255);
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(300L);
                    com.bytedance.android.livesdk.utils.a.a(aVar, new int[]{NormalGiftView.ALPHA_255, 0}, (TypeEvaluator) null, (Function2) ZeusTransformUtils.preCheckCast(new C01641(), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(ay ayVar) {
                l.d(ayVar, "$receiver");
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new C01621(), Function1.class, "com.byted.broadcast.lite"));
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(ay ayVar) {
            l.d(ayVar, "$receiver");
            ayVar.b((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentWidgetAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function1<ay, ab> {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i) {
            super(1);
            this.b = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CommentWidgetAnimator.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<ay, ab> {
            AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CommentWidgetAnimator.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C01651 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                C01651() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: CommentWidgetAnimator.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "value", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01661 extends m implements Function2<View, Integer, ab> {
                    C01661() {
                        super(2);
                    }

                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
                        return ab.a;
                    }

                    public final void a(View view, int i) {
                        CommentWidgetAnimator.this.c.a(i);
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(500L);
                    com.bytedance.android.livesdk.utils.a.a(aVar, new int[]{b.this.b - com.bytedance.android.live.core.utils.ay.b(100), b.this.b}, (TypeEvaluator) null, (Function2) ZeusTransformUtils.preCheckCast(new C01661(), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CommentWidgetAnimator.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                AnonymousClass2() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: CommentWidgetAnimator.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "value", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1$2$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C01671 extends m implements Function2<View, Integer, ab> {
                    C01671() {
                        super(2);
                    }

                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).intValue());
                        return ab.a;
                    }

                    public final void a(View view, int i) {
                        float f = i;
                        CommentWidgetAnimator.this.c.setAlpha((int) (0.3f * f));
                        View g = CommentWidgetAnimator.this.getG();
                        if (g != null) {
                            g.setAlpha(f / NormalGiftView.ALPHA_255);
                        }
                        View f2 = CommentWidgetAnimator.this.getF();
                        if (f2 != null) {
                            f2.setAlpha(f / NormalGiftView.ALPHA_255);
                        }
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(300L);
                    aVar.b(150L);
                    com.bytedance.android.livesdk.utils.a.a(aVar, new int[]{0, NormalGiftView.ALPHA_255}, (TypeEvaluator) null, (Function2) ZeusTransformUtils.preCheckCast(new C01671(), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: CommentWidgetAnimator.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.interactivity.comment.view.b$b$1$3, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass3 extends m implements Function0<ab> {
                AnonymousClass3() {
                    super(0);
                }

                public /* synthetic */ Object invoke() {
                    a();
                    return ab.a;
                }

                public final void a() {
                    CommentWidgetAnimator.this.c.a();
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(ay ayVar) {
                l.d(ayVar, "$receiver");
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new C01651(), Function1.class, "com.byted.broadcast.lite"));
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
                ayVar.b((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function0.class, "com.byted.broadcast.lite"));
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(ay ayVar) {
            l.d(ayVar, "$receiver");
            ayVar.b((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public CommentWidgetAnimator(View view, View view2, View view3, LottieAnimationView lottieAnimationView, int i) {
        this.e = view;
        this.f = view2;
        this.g = view3;
        this.h = lottieAnimationView;
        this.i = i;
        this.c = new CommentInputDrawable(i);
    }

    /* renamed from: e, reason: from getter */
    public final View getF() {
        return this.f;
    }

    /* renamed from: f, reason: from getter */
    public final View getG() {
        return this.g;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final boolean b() {
        ay.a aVar = this.a;
        if (aVar != null && aVar.c()) {
            return true;
        }
        ay.a aVar2 = this.b;
        return aVar2 != null && aVar2.c();
    }

    public final void c() {
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.d = booleanValue;
        a(booleanValue, false);
    }

    public final void d() {
        if (b()) {
            return;
        }
        boolean z = !this.d;
        this.d = z;
        a(z, true);
        com.bytedance.android.livesdk.ak.a.a().a(new ToolbarLandscapeBlockEvent(this.d));
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
        l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
        cVar.setValue(Boolean.valueOf(this.d));
        a(this.d);
    }

    public final void a(boolean z, boolean z2) {
        this.d = z;
        View view = this.e;
        if (view != null) {
            int width = view.getWidth();
            if (z) {
                LottieAnimationView lottieAnimationView = this.h;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("comment/close.json");
                }
                if (!z2) {
                    View view2 = this.f;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                    View view3 = this.g;
                    if (view3 != null) {
                        view3.setAlpha(0.0f);
                    }
                    view.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
                } else {
                    this.c.a();
                    view.setBackground((Drawable) ZeusTransformUtils.preCheckCast(this.c, Drawable.class, "com.byted.broadcast.lite"));
                    this.a = az.a((Function1) ZeusTransformUtils.preCheckCast(new a(width), Function1.class, "com.byted.broadcast.lite")).a();
                }
            } else {
                LottieAnimationView lottieAnimationView2 = this.h;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setAnimation("comment/open.json");
                }
                if (!z2) {
                    View view4 = this.f;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                    View view5 = this.g;
                    if (view5 != null) {
                        view5.setAlpha(1.0f);
                    }
                    view.setBackground((Drawable) ZeusTransformUtils.preCheckCast(this.c, Drawable.class, "com.byted.broadcast.lite"));
                } else {
                    view.setBackground((Drawable) ZeusTransformUtils.preCheckCast(this.c, Drawable.class, "com.byted.broadcast.lite"));
                    this.b = az.a((Function1) ZeusTransformUtils.preCheckCast(new b(width), Function1.class, "com.byted.broadcast.lite")).a();
                }
            }
            LottieAnimationView lottieAnimationView3 = this.h;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.playAnimation();
            }
        }
    }

    private final void a(boolean z) {
        h a2 = h.a();
        n[] nVarArr = new n[2];
        nVarArr[0] = t.a("room_orientation", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        nVarArr[1] = t.a("mute_barrage_type", z ? "close" : "open");
        a2.a("livesdk_landscape_mute_gift_barrage_click", ak.a(nVarArr), new Object[]{Room.class, new s().b("live").f("click").a("live_detail")});
    }
}
