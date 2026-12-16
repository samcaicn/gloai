package com.bytedance.android.livesdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: ManyAnimator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u00100\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105JL\u00109\u001a\u00020\u00172\n\u00109\u001a\u00020:\"\u00020!28\u00104\u001a4\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0013\u0012\u00110!¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u00170;J\u0006\u0010=\u001a\u00020\u0007J\\\u0010>\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032\u000e\b\u0002\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@28\u00104\u001a4\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0013\u0012\u001103¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u00170;J9\u0010A\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110!¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J\\\u0010B\u001a\u00020\u00172\n\u00101\u001a\u00020:\"\u00020!2\u000e\b\u0002\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@28\u00104\u001a4\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0013\u0012\u00110!¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u00170;J\u000e\u0010C\u001a\u00020\u00172\u0006\u0010C\u001a\u00020DJ]\u0010C\u001a\u00020\u00172\u0006\u0010C\u001a\u00020D2M\u00104\u001aI\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0013\u0012\u001103¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(F\u0012\u0013\u0012\u001103¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00170EJ\u0016\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u0002032\u0006\u0010J\u001a\u000203J9\u0010H\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010K\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010L\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105JM\u0010M\u001a\u00020\u00172\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u0002030N2\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105JA\u0010M\u001a\u00020\u00172\u0006\u0010O\u001a\u00020P2\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010Q\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010R\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010S\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010T\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010U\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010V\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010W\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010X\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010Y\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105J9\u0010Z\u001a\u00020\u00172\n\u00101\u001a\u000202\"\u0002032%\b\u0002\u00104\u001a\u001f\u0012\u0013\u0012\u00110!¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u0017\u0018\u000105R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\u0004\u0018\u0001`\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\u0004\u0018\u0001`\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000eR \u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006["}, d2 = {"Lcom/bytedance/android/livesdk/utils/AnAnimator;", "", "()V", "animatorSet", "Landroid/animation/AnimatorSet;", "animators", "Ljava/util/ArrayList;", "Landroid/animation/Animator;", "Lkotlin/collections/ArrayList;", Api.KEY_DURATION, "", "getDuration", "()J", "setDuration", "(J)V", "interpolator", "Landroid/animation/TimeInterpolator;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "setInterpolator", "(Landroid/animation/TimeInterpolator;)V", "onEnd", "Lkotlin/Function0;", "", "Lcom/bytedance/android/livesdk/utils/Listener;", "getOnEnd", "()Lkotlin/jvm/functions/Function0;", "setOnEnd", "(Lkotlin/jvm/functions/Function0;)V", "onStart", "getOnStart", "setOnStart", "repeatCount", "", "getRepeatCount", "()I", "setRepeatCount", "(I)V", "startDelay", "getStartDelay", "setStartDelay", "targets", "", "Landroid/view/View;", "getTargets", "()Ljava/util/List;", "setTargets", "(Ljava/util/List;)V", "alpha", "values", "", "", "onUpdate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "colors", "", "Lkotlin/Function2;", "target", "createAnimator", "floatValues", "evaluator", "Landroid/animation/TypeEvaluator;", "height", "intValues", "path", "Landroid/graphics/Path;", "Lkotlin/Function3;", "valueX", "valueY", "pivot", "x", "y", "pivotX", "pivotY", "property", "Landroid/util/Property;", "propertyName", "", "rotation", "rotationX", "rotationY", "scale", "scaleX", "scaleY", "translation", "translationX", "translationY", "width", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnAnimator {
    private int d;
    private Function0<kotlin.ab> f;
    private Function0<kotlin.ab> g;
    private TimeInterpolator h;
    private long i;
    private final AnimatorSet a = new AnimatorSet();
    private final ArrayList<Animator> b = new ArrayList<>();
    private List<? extends View> c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private long e = 300;

    public final void a(List<? extends View> list) {
        List<? extends View> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(list2, "<set-?>");
        this.c = list2;
    }

    public final void a(long j) {
        this.e = j;
    }

    public final Function0<kotlin.ab> a() {
        return this.f;
    }

    public final Function0<kotlin.ab> b() {
        return this.g;
    }

    public final void a(TimeInterpolator timeInterpolator) {
        this.h = (TimeInterpolator) ZeusTransformUtils.wrapperContextForParams(timeInterpolator, TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void b(long j) {
        this.i = j;
    }

    public final Animator c() {
        AnimatorSet animatorSet = this.a;
        if (this.f != null || this.g != null) {
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        animatorSet.setDuration(this.e);
        animatorSet.setInterpolator(this.h);
        animatorSet.setStartDelay(this.i);
        animatorSet.playTogether((Collection<Animator>) ZeusTransformUtils.preCheckCast(this.b, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/utils/AnAnimator$createAnimator$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Function0<kotlin.ab> a = AnAnimator.this.a();
            if (a != null) {
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Function0<kotlin.ab> b = AnAnimator.this.b();
            if (b != null) {
            }
        }
    }

    public static /* synthetic */ void a(AnAnimator anAnimator, float[] fArr, Function1 function1, int i, Object obj) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        anAnimator.a(fArr, function12);
    }

    public final void a(float[] fArr, Function1<Object, kotlin.ab> function1) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fArr, "values");
        Property<View, Float> property = View.ALPHA;
        kotlin.jvm.internal.l.b(property, "View.ALPHA");
        a(property, Arrays.copyOf(fArr, fArr.length), function12);
    }

    public final void b(float[] fArr, Function1<Object, kotlin.ab> function1) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fArr, "values");
        Property<View, Float> property = View.SCALE_X;
        kotlin.jvm.internal.l.b(property, "View.SCALE_X");
        a(property, Arrays.copyOf(fArr, fArr.length), function12);
    }

    public final void c(float[] fArr, Function1<Object, kotlin.ab> function1) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fArr, "values");
        Property<View, Float> property = View.SCALE_Y;
        kotlin.jvm.internal.l.b(property, "View.SCALE_Y");
        a(property, Arrays.copyOf(fArr, fArr.length), function12);
    }

    public static /* synthetic */ void b(AnAnimator anAnimator, float[] fArr, Function1 function1, int i, Object obj) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        anAnimator.d(fArr, function12);
    }

    public final void d(float[] fArr, Function1<Object, kotlin.ab> function1) {
        Function1<Object, kotlin.ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fArr, "values");
        b(Arrays.copyOf(fArr, fArr.length), function12);
        c(Arrays.copyOf(fArr, fArr.length), function12);
    }

    public final void a(Property<View, Float> property, float[] fArr, Function1<Object, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(property, "property");
        kotlin.jvm.internal.l.d(fArr, "values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), property, Arrays.copyOf(fArr, fArr.length));
            kotlin.jvm.internal.l.b(ofFloat, "valueAnimator");
            ofFloat.setRepeatCount(this.d);
            if (function12 != null) {
                ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(this, property, fArr, function12), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.b.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "animator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/utils/AnAnimator$property$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ AnAnimator a;
        final /* synthetic */ Property b;
        final /* synthetic */ float[] c;
        final /* synthetic */ Function1 d;

        f(AnAnimator anAnimator, Property property, float[] fArr, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = anAnimator;
            this.b = property;
            this.c = fArr;
            this.d = function12;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Function1 function1 = this.d;
            kotlin.jvm.internal.l.b(valueAnimator, "animator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            kotlin.jvm.internal.l.b(animatedValue, "animator.animatedValue");
            function1.invoke(animatedValue);
        }
    }

    public static /* synthetic */ void a(AnAnimator anAnimator, float[] fArr, TypeEvaluator typeEvaluator, Function2 function2, int i, Object obj) {
        TypeEvaluator<?> typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function2<? super View, ? super Float, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.preCheckCast((Object) null, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        anAnimator.a(fArr, typeEvaluator2, function22);
    }

    public final void a(float[] fArr, TypeEvaluator<?> typeEvaluator, Function2<? super View, ? super Float, kotlin.ab> function2) {
        TypeEvaluator typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fArr, "values");
        kotlin.jvm.internal.l.d(function22, "onUpdate");
        if (this.c.isEmpty()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(function22), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (typeEvaluator2 != null) {
                ofFloat.setEvaluator(typeEvaluator2);
            }
            this.b.add(ofFloat);
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(view, this, fArr, function22, typeEvaluator2), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (typeEvaluator2 != null) {
                ofFloat2.setEvaluator(typeEvaluator2);
            }
            this.b.add(ofFloat2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ Function2 a;

        c(Function2 function2) {
            this.a = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Function2 function2 = this.a;
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            function2.invoke((Object) null, (Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/utils/AnAnimator$floatValues$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ AnAnimator b;
        final /* synthetic */ float[] c;
        final /* synthetic */ Function2 d;
        final /* synthetic */ TypeEvaluator e;

        b(View view, AnAnimator anAnimator, float[] fArr, Function2 function2, TypeEvaluator typeEvaluator) {
            Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TypeEvaluator typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = view;
            this.b = anAnimator;
            this.c = fArr;
            this.d = function22;
            this.e = typeEvaluator2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Function2 function2 = this.d;
            View view = this.a;
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Float");
            }
            function2.invoke(view, (Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static /* synthetic */ void a(AnAnimator anAnimator, int[] iArr, TypeEvaluator typeEvaluator, Function2 function2, int i, Object obj) {
        TypeEvaluator<?> typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function2<? super View, ? super Integer, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.preCheckCast((Object) null, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        anAnimator.a(iArr, typeEvaluator2, function22);
    }

    public final void a(int[] iArr, TypeEvaluator<?> typeEvaluator, Function2<? super View, ? super Integer, kotlin.ab> function2) {
        TypeEvaluator typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(iArr, "values");
        kotlin.jvm.internal.l.d(function22, "onUpdate");
        if (this.c.isEmpty()) {
            ValueAnimator ofInt = ValueAnimator.ofInt(Arrays.copyOf(iArr, iArr.length));
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(function22), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (typeEvaluator2 != null) {
                ofInt.setEvaluator(typeEvaluator2);
            }
            this.b.add(ofInt);
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it.next(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ValueAnimator ofInt2 = ValueAnimator.ofInt(Arrays.copyOf(iArr, iArr.length));
            ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(view, this, iArr, function22, typeEvaluator2), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (typeEvaluator2 != null) {
                ofInt2.setEvaluator(typeEvaluator2);
            }
            this.b.add(ofInt2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ Function2 a;

        e(Function2 function2) {
            this.a = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Function2 function2 = this.a;
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Int");
            }
            function2.invoke((Object) null, (Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ManyAnimator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/utils/AnAnimator$intValues$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ AnAnimator b;
        final /* synthetic */ int[] c;
        final /* synthetic */ Function2 d;
        final /* synthetic */ TypeEvaluator e;

        d(View view, AnAnimator anAnimator, int[] iArr, Function2 function2, TypeEvaluator typeEvaluator) {
            Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TypeEvaluator typeEvaluator2 = (TypeEvaluator) ZeusTransformUtils.wrapperContextForParams(typeEvaluator, TypeEvaluator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = view;
            this.b = anAnimator;
            this.c = iArr;
            this.d = function22;
            this.e = typeEvaluator2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Function2 function2 = this.d;
            View view = this.a;
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.Int");
            }
            function2.invoke(view, (Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
