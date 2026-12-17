package com.ss.ugc.live.barrage.controller;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.util.BarrageList;
import com.ss.ugc.live.barrage.view.SurfaceBarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

/* compiled from: AbsBarrageController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 F2\u00020\u0001:\u0002EFB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u000200H\u0007J\b\u00101\u001a\u00020-H\u0017J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0017J\u0010\u00105\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0016J\b\u00106\u001a\u00020%H\u0003J\n\u00107\u001a\u0004\u0018\u00010\u0018H\u0005J\b\u00108\u001a\u00020-H\u0003J\u0012\u00109\u001a\u00020-2\b\b\u0001\u0010.\u001a\u00020\u0018H\u0015J\u001e\u0010:\u001a\u00020-2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c2\u0006\u0010<\u001a\u00020\u0015H%J\u0010\u0010=\u001a\u0002002\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020-H\u0007J\b\u0010A\u001a\u00020-H\u0017J\b\u0010B\u001a\u00020-H\u0007J\b\u0010C\u001a\u00020-H\u0007J\b\u0010D\u001a\u00020-H\u0007R\u0014\u0010\u0005\u001a\u00020\u00038DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0004X\u0085\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0011R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001a¨\u0006G"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "", "barrageView", "Landroid/view/View;", "(Landroid/view/View;)V", "attachedView", "getAttachedView", "()Landroid/view/View;", "barrageCallback", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController$BarrageCallback;", "getBarrageCallback", "()Lcom/ss/ugc/live/barrage/controller/AbsBarrageController$BarrageCallback;", "setBarrageCallback", "(Lcom/ss/ugc/live/barrage/controller/AbsBarrageController$BarrageCallback;)V", "cacheSize", "", "getCacheSize", "()I", "lastUpdateTime", "", "oldAnimatorValue", "", "preparingList", "Ljava/util/Deque;", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "getPreparingList", "()Ljava/util/Deque;", "runningList", "", "size", "getSize", "touchBarrage", "getTouchBarrage", "()Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "setTouchBarrage", "(Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;)V", "valueAnimator", "Landroid/animation/ValueAnimator;", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "valueAnimator$delegate", "Lkotlin/Lazy;", "waitingList", "getWaitingList", "addBarrage", "", "barrage", "addToFront", "", "clearLists", "draw", "canvas", "Landroid/graphics/Canvas;", "drawLayer", "initAnimation", "nextPreparedBarrage", "notifyPrepare", "onBarrageAdded", "onPlayBarrage", "runningBarrageList", "deltaTime", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "pause", "release", "resume", "start", "stop", "BarrageCallback", "Companion", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.controller.AbsBarrageController, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AbsBarrageController {
    static final /* synthetic */ KProperty[] b = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(AbsBarrageController.class), "valueAnimator", "getValueAnimator()Landroid/animation/ValueAnimator;")), KProperty.class, "com.byted.broadcast.lite")};

    /* renamed from: d, reason: collision with root package name */
    public static final b f1250d = new b(null);
    private final Deque<AbsBarrage> a;
    protected final List<AbsBarrage> c;

    /* renamed from: e, reason: collision with root package name */
    private final Deque<AbsBarrage> f1251e;

    /* renamed from: f, reason: collision with root package name */
    private AbsBarrage f1252f;

    /* renamed from: g, reason: collision with root package name */
    private float f1253g;
    private final Lazy h;
    private a i;
    private final View j;

    /* compiled from: AbsBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/AbsBarrageController$BarrageCallback;", "", "onBarrageHide", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "onBarrageShow", "onPrintLog", "tag", "", "msg", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(AbsBarrage absBarrage);

        void a(String str, String str2);

        void b(AbsBarrage absBarrage);
    }

    private final ValueAnimator l() {
        Lazy lazy = this.h;
        KProperty kProperty = b[0];
        return (ValueAnimator) ZeusTransformUtils.preCheckCast(lazy.a(), ValueAnimator.class, "com.byted.broadcast.lite");
    }

    public abstract void a(List<AbsBarrage> list, float f2);

    public void b(Canvas canvas) {
        l.d(canvas, "canvas");
    }

    public final void c(AbsBarrage absBarrage) {
        a(this, absBarrage, false, 2, null);
    }

    public AbsBarrageController(View barrageView) {
        l.d(barrageView, "barrageView");
        this.j = barrageView;
        this.c = (List) ZeusTransformUtils.preCheckCast(new BarrageList((BarrageList.b) ZeusTransformUtils.preCheckCast(new d(), BarrageList.b.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite");
        this.a = (Deque) ZeusTransformUtils.preCheckCast(new LinkedList(), Deque.class, "com.byted.broadcast.lite");
        this.f1251e = (Deque) ZeusTransformUtils.preCheckCast(new LinkedList(), Deque.class, "com.byted.broadcast.lite");
        this.h = h.a(LazyThreadSafetyMode.NONE, (Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AbsBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/ss/ugc/live/barrage/controller/AbsBarrageController$runningList$1", "Lcom/ss/ugc/live/barrage/util/BarrageList$OnChangeListener;", "onAdded", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "onRemoved", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d implements BarrageList.b {
        d() {
        }

        @Override // com.ss.ugc.live.barrage.util.BarrageList.b
        public void a(AbsBarrage barrage) {
            l.d(barrage, "barrage");
            a i = AbsBarrageController.this.getI();
            if (i != null) {
                i.a(barrage);
            }
        }

        @Override // com.ss.ugc.live.barrage.util.BarrageList.b
        public void b(AbsBarrage barrage) {
            l.d(barrage, "barrage");
            a i = AbsBarrageController.this.getI();
            if (i != null) {
                i.b(barrage);
            }
        }
    }

    public final Deque<AbsBarrage> c() {
        return this.a;
    }

    public final Deque<AbsBarrage> d() {
        return this.f1251e;
    }

    public final void b(AbsBarrage absBarrage) {
        this.f1252f = absBarrage;
    }

    /* renamed from: e, reason: from getter */
    public final AbsBarrage getF1252f() {
        return this.f1252f;
    }

    /* compiled from: AbsBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class e extends Lambda implements Function0<ValueAnimator> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueAnimator invoke() {
            return AbsBarrageController.this.m();
        }
    }

    /* renamed from: f, reason: from getter */
    public final View getJ() {
        return this.j;
    }

    public int a() {
        return this.c.size() + this.f1251e.size() + this.a.size();
    }

    public int g() {
        return this.f1251e.size() + this.a.size();
    }

    public final void a(a aVar) {
        this.i = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: h, reason: from getter */
    public final a getI() {
        return this.i;
    }

    public static /* synthetic */ void a(AbsBarrageController absBarrageController, AbsBarrage absBarrage, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addBarrage");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        absBarrageController.a(absBarrage, z);
    }

    public final void a(AbsBarrage barrage, boolean z) {
        l.d(barrage, "barrage");
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        if (z) {
            this.a.addFirst(barrage);
        } else {
            this.a.add(barrage);
        }
        a(barrage);
    }

    public void a(AbsBarrage barrage) {
        l.d(barrage, "barrage");
        barrage.a(AbsBarrage.d.ADDED);
        i();
    }

    public final void i() {
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        if (!l().isRunning()) {
            l().start();
        }
        n();
    }

    public final void j() {
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        a aVar = this.i;
        if (aVar != null) {
            aVar.a("AbsBarrageController", "stop");
        }
        if (l().isRunning()) {
            l().cancel();
        }
        this.j.invalidate();
        if (ZeusTransformUtils.instanceOf(this.j, SurfaceBarrageLayout.class)) {
            ((SurfaceBarrageLayout) ZeusTransformUtils.preCheckCast(this.j, SurfaceBarrageLayout.class, "com.byted.broadcast.lite")).b();
        }
    }

    public void b() {
        com.ss.ugc.live.barrage.util.b.a(null, 1, null);
        a aVar = this.i;
        if (aVar != null) {
            aVar.a("AbsBarrageController", "release");
        }
        if (l().isRunning()) {
            l().cancel();
        }
        this.a.clear();
        this.f1251e.clear();
        this.c.clear();
        this.j.invalidate();
        if (ZeusTransformUtils.instanceOf(this.j, SurfaceBarrageLayout.class)) {
            ((SurfaceBarrageLayout) ZeusTransformUtils.preCheckCast(this.j, SurfaceBarrageLayout.class, "com.byted.broadcast.lite")).b();
        }
    }

    public void a(Canvas canvas) {
        l.d(canvas, "canvas");
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            ((AbsBarrage) ZeusTransformUtils.preCheckCast(this.c.get(i), AbsBarrage.class, "com.byted.broadcast.lite")).a(canvas);
        }
    }

    public boolean a(MotionEvent event) {
        RectF rectF;
        AbsBarrage absBarrage;
        AbsBarrage absBarrage2;
        RectF rectF2;
        AbsBarrage absBarrage3;
        l.d(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                AbsBarrage absBarrage4 = this.f1252f;
                if (absBarrage4 == null || (rectF = absBarrage4.c) == null || !rectF.contains(event.getX(), event.getY()) || (absBarrage = this.f1252f) == null) {
                    return false;
                }
                return absBarrage.a(event, this.j);
            }
            if ((action != 2 && action != 3) || (absBarrage2 = this.f1252f) == null || absBarrage2 == null || (rectF2 = absBarrage2.c) == null || !rectF2.contains(event.getX(), event.getY()) || (absBarrage3 = this.f1252f) == null) {
                return false;
            }
            return absBarrage3.a(event, this.j);
        }
        Iterator<AbsBarrage> it = this.c.iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage5 = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            if (absBarrage5.c.contains(event.getX(), event.getY()) && absBarrage5.a(event, this.j)) {
                this.f1252f = absBarrage5;
                return true;
            }
        }
        return false;
    }

    public final AbsBarrage k() {
        Iterator<AbsBarrage> it = this.f1251e.iterator();
        l.b(it, "preparingList.iterator()");
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            if (absBarrage.getF1233f()) {
                it.remove();
                n();
                return absBarrage;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator m() {
        ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 1000);
        l.b(animator, "animator");
        animator.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        animator.setDuration(1000);
        animator.setRepeatMode(1);
        animator.setRepeatCount(-1);
        animator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        return animator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            float f2 = AbsBarrageController.this.f1253g;
            l.b(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            if (animatedValue != null) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                AbsBarrageController.this.f1253g = floatValue;
                float f3 = floatValue - f2;
                if (floatValue < f2) {
                    f3 = (1000 - f2) + floatValue;
                }
                AbsBarrageController absBarrageController = AbsBarrageController.this;
                absBarrageController.a(absBarrageController.c, f3);
                if (AbsBarrageController.this.c().isEmpty() && AbsBarrageController.this.d().isEmpty() && AbsBarrageController.this.c.isEmpty()) {
                    AbsBarrageController.this.j();
                }
                if (ZeusTransformUtils.instanceOf(AbsBarrageController.this.j, SurfaceBarrageLayout.class)) {
                    ((SurfaceBarrageLayout) ZeusTransformUtils.preCheckCast(AbsBarrageController.this.j, SurfaceBarrageLayout.class, "com.byted.broadcast.lite")).a();
                    return;
                } else {
                    AbsBarrageController.this.j.invalidate();
                    return;
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
        }
    }

    private final void n() {
        while (this.f1251e.size() <= 8 && this.a.size() != 0) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(this.a.removeFirst(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage.a(AbsBarrage.d.PREPARING);
            if (absBarrage.getI()) {
                this.f1251e.addFirst(absBarrage);
            } else {
                this.f1251e.add(absBarrage);
            }
        }
    }

    /* compiled from: AbsBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/AbsBarrageController$Companion;", "", "()V", "ANIMATOR_DURATION", "", "FRAME_DELAY", "PRE_BUILD_COUNT", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }
}
