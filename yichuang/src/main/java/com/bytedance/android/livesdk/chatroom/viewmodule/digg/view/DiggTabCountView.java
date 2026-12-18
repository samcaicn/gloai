package com.bytedance.android.livesdk.chatroom.viewmodule.digg.view;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.random.d;

/* compiled from: DiggTabCountView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001\"B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0016j\b\u0012\u0004\u0012\u00020\u0007`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTabCountView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animStartPosition", "Landroid/graphics/PointF;", "countAnimController", "Lcom/bytedance/android/livesdk/utils/ManyAnimator$Controller;", "diggCountText", "Landroid/widget/TextView;", "diggCountTextLayout", "Landroid/view/View;", "kotlin.jvm.PlatformType", "diggCountTextPrefix", "diggTapBitmapSize", "", "needShowAnimCounts", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "showOffset", "determineShowAnimCounts", "", "start", "end", "dismissDiggCountView", "initialDiggCountView", "tryPlay", "consecutiveDiggCount", "position", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggTabCountView extends FrameLayout {
    public static final a a = new a(null);
    private static float j;
    private final View b;
    private final TextView c;
    private final TextView d;
    private PointF e;
    private final float f;
    private final float g;
    private final HashSet<Integer> h;
    private ay.a i;

    public DiggTabCountView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggTabCountView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function1<ay, ab> {
        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTabCountView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass3 extends m implements Function1<ay, ab> {
            AnonymousClass3() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: DiggTabCountView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/ManyAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass1 extends m implements Function1<ay, ab> {
                AnonymousClass1() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: DiggTabCountView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class C00831 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                    C00831() {
                        super(1);
                    }

                    public /* synthetic */ Object invoke(Object obj) {
                        a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                        return ab.a;
                    }

                    public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                        l.d(aVar, "$receiver");
                        aVar.a(s.a(DiggTabCountView.this.b));
                        aVar.a(150L);
                        com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils(aVar, new float[]{0.4f, 1.5f}, (Function1) null, 2, (Object) null);
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: DiggTabCountView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$1$2, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass2 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                    AnonymousClass2() {
                        super(1);
                    }

                    public /* synthetic */ Object invoke(Object obj) {
                        a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                        return ab.a;
                    }

                    public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                        l.d(aVar, "$receiver");
                        aVar.a(s.a(DiggTabCountView.this.b));
                        aVar.a(200L);
                        aVar.a((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
                        com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils(aVar, new float[]{1.5f, 0.8f}, (Function1) null, 2, (Object) null);
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(ay ayVar) {
                    l.d(ayVar, "$receiver");
                    ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new C00831(), Function1.class, "com.byted.broadcast.lite"));
                    ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: DiggTabCountView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$2, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class AnonymousClass2 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                AnonymousClass2() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: DiggTabCountView.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "value", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
                /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$2$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
                public static final class AnonymousClass1 extends m implements Function2<View, Float, ab> {
                    AnonymousClass1() {
                        super(2);
                    }

                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(obj2, Number.class, "com.byted.broadcast.lite")).floatValue());
                        return ab.a;
                    }

                    public final void a(View view, float f) {
                        PointF pointF;
                        if (view == null || (pointF = DiggTabCountView.this.e) == null) {
                            return;
                        }
                        view.setY((((pointF.y - (view.getHeight() / 2)) - (DiggTabCountView.this.g / 2)) - DiggTabCountView.this.f) - f);
                    }
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(s.a(DiggTabCountView.this.b));
                    aVar.a(200L);
                    aVar.b(150L);
                    aVar.a((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.66f, 0.0f, 0.34f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
                    com.bytedance.android.livesdk.utils.a.a(aVar, new float[]{0.0f, com.bytedance.android.live.core.utils.ay.a(15)}, (TypeEvaluator) null, (Function2) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function2.class, "com.byted.broadcast.lite"), 2, (Object) null);
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: DiggTabCountView.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/utils/AnAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
            /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$3$3, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
            public static final class C00843 extends m implements Function1<com.bytedance.android.livesdk.utils.a, ab> {
                C00843() {
                    super(1);
                }

                public /* synthetic */ Object invoke(Object obj) {
                    a((com.bytedance.android.livesdk.utils.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.utils.a.class, "com.byted.broadcast.lite"));
                    return ab.a;
                }

                public final void a(com.bytedance.android.livesdk.utils.a aVar) {
                    l.d(aVar, "$receiver");
                    aVar.a(s.a(DiggTabCountView.this.b));
                    aVar.a(50L);
                    aVar.b(300L);
                    com.bytedance.android.livesdk.utils.a.a(aVar, new float[]{1.0f, 0.0f}, (Function1) null, 2, (Object) null);
                }
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(ay ayVar) {
                l.d(ayVar, "$receiver");
                ayVar.c((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function1.class, "com.byted.broadcast.lite"));
                ayVar.a((Function1) ZeusTransformUtils.preCheckCast(new C00843(), Function1.class, "com.byted.broadcast.lite"));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTabCountView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DiggTabCountView.this.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTabCountView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b$2, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass2 extends m implements Function0<ab> {
            AnonymousClass2() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DiggTabCountView.this.a();
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ay) ZeusTransformUtils.preCheckCast(obj, ay.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(ay ayVar) {
            l.d(ayVar, "$receiver");
            ayVar.a((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
            ayVar.b((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass2(), Function0.class, "com.byted.broadcast.lite"));
            ayVar.b((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass3(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ DiggTabCountView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DiggTabCountView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5, r6, r7)
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r5)
            int r7 = com.byted.broadcast.lite.R.layout.ttlive_layout_tap_count_text
            java.lang.String r0 = "layout"
            java.lang.String r2 = "ttlive_layout_tap_count_text"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r2)
            r0 = 0
            android.view.View r6 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r6, r7, r0, r1)
            r4.b = r6
            int r7 = com.byted.broadcast.lite.R.id.tv_digg_count
            java.lang.String r0 = "id"
            java.lang.String r2 = "tv_digg_count"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r2)
            android.view.View r7 = r6.findViewById(r7)
            java.lang.String r2 = "diggCountTextLayout.find…wById(R.id.tv_digg_count)"
            kotlin.jvm.internal.l.b(r7, r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r2, r1)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r4.c = r7
            int r2 = com.byted.broadcast.lite.R.id.tv_digg_count_prefix
            java.lang.String r3 = "tv_digg_count_prefix"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r3)
            android.view.View r0 = r6.findViewById(r0)
            java.lang.String r2 = "diggCountTextLayout.find….id.tv_digg_count_prefix)"
            kotlin.jvm.internal.l.b(r0, r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4.d = r0
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r3 = -2
            r2.<init>(r3, r3)
            java.lang.String r3 = "diggCountTextLayout"
            kotlin.jvm.internal.l.b(r6, r3)
            r3 = 0
            r6.setAlpha(r3)
            java.lang.Class<android.view.ViewGroup$LayoutParams> r3 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r4.addView(r6, r2)
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: java.lang.Exception -> L94
            java.lang.String r6 = "font/ttlive_base_gift_combo_font.ttf"
            android.graphics.Typeface r5 = android.graphics.Typeface.createFromAsset(r5, r6)     // Catch: java.lang.Exception -> L94
            r7.setTypeface(r5)     // Catch: java.lang.Exception -> L94
            r0.setTypeface(r5)     // Catch: java.lang.Exception -> L94
            goto Lb2
        L94:
            r5 = move-exception
            r5.printStackTrace()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "load font asset exception: "
            r6.append(r7)
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "DiggTabCountView"
            com.bytedance.android.live.core.b_.a.e(r6, r5)
        Lb2:
            r5 = 16
            float r5 = com.bytedance.android.live.core.utils.ay.a(r5)
            r4.f = r5
            r5 = 42
            float r5 = com.bytedance.android.live.core.utils.ay.a(r5)
            r4.g = r5
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r4.h = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView$b
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function1> r6 = kotlin.jvm.functions.Function1.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            com.bytedance.android.livesdk.utils.ay$a r5 = com.bytedance.android.livesdk.utils.az.a(r5)
            r4.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTabCountView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: DiggTabCountView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTabCountView$Companion;", "", "()V", "TAG", "", "spaceWidth", "", "getSpaceWidth", "()F", "setSpaceWidth", "(F)V", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(int i, PointF pointF) {
        int parseColor;
        l.d(pointF, "position");
        if (i < 10) {
            return;
        }
        if (i % 10 == 0) {
            a(i, i + 10);
        }
        if (this.h.contains(Integer.valueOf(i))) {
            this.i.b();
            this.e = new PointF(pointF.x, pointF.y);
            this.c.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
            if (10 <= i && 49 >= i) {
                parseColor = -1;
            } else if (50 <= i && 99 >= i) {
                parseColor = Color.parseColor("#FFEBB6");
            } else {
                parseColor = Color.parseColor("#FFA9A9");
            }
            this.c.setTextColor(parseColor);
            this.d.setTextColor(parseColor);
            this.c.post((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DiggTabCountView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DiggTabCountView.this.i.a();
        }
    }

    private final void a(int i, int i2) {
        this.h.clear();
        while (i < i2) {
            this.h.add(Integer.valueOf(i));
            i += d.a_.a(2, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        View view = this.b;
        l.b(view, "diggCountTextLayout");
        view.setAlpha(0.0f);
        this.e = (PointF) ZeusTransformUtils.preCheckCast((Object) null, PointF.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        PointF pointF = this.e;
        if (pointF != null) {
            View view = this.b;
            view.setAlpha(1.0f);
            view.setScaleX(0.4f);
            view.setScaleY(0.4f);
            float f = 2;
            view.setPivotX((view.getWidth() - j) / f);
            view.setPivotY(view.getHeight() / f);
            view.setX(pointF.x - ((view.getWidth() - j) / f));
            view.setY(((pointF.y - (view.getHeight() / 2)) - (this.g / f)) - this.f);
        }
    }
}
