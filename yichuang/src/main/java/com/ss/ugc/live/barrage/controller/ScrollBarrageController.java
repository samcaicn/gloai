package com.ss.ugc.live.barrage.controller;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.barrage.MultilineBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

/* compiled from: ScrollBarrageController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016*\u0002\u0014,\u0018\u0000 e2\u00020\u0001:\tefghijklmB+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\rJ\u0006\u0010D\u001a\u00020BJ\b\u0010E\u001a\u00020BH\u0016J\u0016\u0010F\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010G\u001a\u00020#J\u0010\u0010H\u001a\u00020B2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020B2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010L\u001a\u00020#2\u0006\u0010M\u001a\u00020\u0011H\u0002J\u0006\u0010N\u001a\u00020#J\b\u0010O\u001a\u0004\u0018\u00010\rJ\u0012\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010Q\u001a\u00020\u0011H\u0002J\u001e\u0010R\u001a\u00020B2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0T2\u0006\u0010U\u001a\u00020#H\u0014J\u0010\u0010V\u001a\u00020\u00072\u0006\u0010W\u001a\u00020XH\u0016J\b\u0010Y\u001a\u00020BH\u0016J\u0006\u0010Z\u001a\u00020BJ\u0006\u0010[\u001a\u00020BJ\u000e\u0010\\u001a\u00020B2\u0006\u0010]\u001a\u00020\u0005J\u000e\u0010^\u001a\u00020B2\u0006\u0010_\u001a\u00020#J\u000e\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\u0007J\u000e\u0010=\u001a\u00020B2\u0006\u0010b\u001a\u00020\rJ\u0006\u0010c\u001a\u00020BJ\u0010\u0010d\u001a\u00020B2\u0006\u0010]\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u001c\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\r0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00107\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020<0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020<`\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "barrageLayout", "Landroid/view/View;", "initialDanmakuConfig", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$DanmakuConfig;", "isLandscape", "", "speedStrategy", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;", "(Landroid/view/View;Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$DanmakuConfig;ZLcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;)V", "barrageWithConfigs", "Ljava/util/HashMap;", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "Lkotlin/collections/HashMap;", "canFillingLines", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "comparator", "com/ss/ugc/live/barrage/controller/ScrollBarrageController$comparator$1", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$comparator$1;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "()Landroid/content/Context;", "danmakuLineDraw", "danmakuLinePaint", "Landroid/graphics/Paint;", "getDanmakuLinePaint", "()Landroid/graphics/Paint;", "danmakuLinePaint$delegate", "Lkotlin/Lazy;", "delta", "", "internalDanmakuConfig", "isGiftMessageOpen", "()Z", "setGiftMessageOpen", "(Z)V", "isStop", "lineDanmakuRights", "linePriorityStrategy", "com/ss/ugc/live/barrage/controller/ScrollBarrageController$linePriorityStrategy$1", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$linePriorityStrategy$1;", "multiLineBarragePendingList", "Ljava/util/Deque;", "Lcom/ss/ugc/live/barrage/barrage/MultilineBarrage;", "pendingBarrageList", "perDanmakuLineSpacingThreshold", "getPerDanmakuLineSpacingThreshold", "()I", "random", "Ljava/util/Random;", "stickBackAnimators", "Ljava/util/HashSet;", "Landroid/animation/Animator;", "Lkotlin/collections/HashSet;", "stickBackSnapshotBarragePairs", "Landroid/graphics/RectF;", "stickBarrage", "stickBarrageSnapshotRectF", "tempRectF", "tempTouchBounds", "cancelStickBarrage", "", "barrage", "cancelStickBarrageIfExist", "clearLists", "dip2Px", "dipValue", "draw", "canvas", "Landroid/graphics/Canvas;", "drawLayer", "getDanmakuRights", "line", "getDelta", "getStickBarrage", "nextPreparedBarrage", "fillingLine", "onPlayBarrage", "runningBarrageList", "", "deltaTime", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "release", "resetAlpha", "resumeAll", "setDanmakuConfig", "danmakuConfig", "setDanmuAlpha", TextureRenderKeys.KEY_IS_ALPHA, "setDebug", DownloadSettingKeys.DEBUG, "absBarrage", "stopAll", "updateSupremeLockLines", "Companion", "DanmakuConfig", "IBlockLineBarrage", "IBlockMultiLineBarrage", "ISpecificLineBarrage", "IStayBarrage", "ITargetLineBarrage", "LinePriorityStrategy", "SpeedStrategy", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.controller.ScrollBarrageController, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ScrollBarrageController extends AbsBarrageController {
    static final /* synthetic */ KProperty[] a = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ScrollBarrageController.class), "danmakuLinePaint", "getDanmakuLinePaint()Landroid/graphics/Paint;")), KProperty.class, "com.byted.broadcast.lite")};

    /* renamed from: e, reason: collision with root package name */
    public static final a f1260e = new a(null);
    private final boolean A;
    private final h B;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1261f;

    /* renamed from: g, reason: collision with root package name */
    private final Lazy f1262g;
    private DanmakuConfig h;
    private final Deque<AbsBarrage> i;
    private final Deque<MultilineBarrage> j;
    private final k k;
    private final Random l;
    private final HashMap<Integer, AbsBarrage> m;
    private final ArrayList<Integer> n;
    private boolean o;
    private final HashMap<AbsBarrage, DanmakuConfig> p;
    private final i q;
    private final RectF r;
    private AbsBarrage s;
    private HashMap<AbsBarrage, RectF> t;
    private HashSet<Animator> u;
    private final RectF v;
    private boolean w;
    private float x;
    private final RectF y;
    private final View z;

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$IBlockLineBarrage;", "", "blockLine", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
        boolean a();
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$IBlockMultiLineBarrage;", "", "blockLine", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface d {
        boolean c();
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$ISpecificLineBarrage;", "", "getSpace", "", "getSpecificLine", "", "isMultiline", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface e {
        boolean a();

        int[] p();
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$IStayBarrage;", "", "onStay", "", "deltaTime", "", "shouldStay", "", "canvasWidth", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface f {
        void a(float f2);

        boolean a(int i);
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$ITargetLineBarrage;", "", "getTargetLine", "", "totalLine", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface g {
        int[] a(int i);
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;", "", "getSpeed", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "DefaultSpeedStrategy", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface h {
        float getSpeed(AbsBarrage absBarrage);
    }

    private final Paint m() {
        Lazy lazy = this.f1262g;
        KProperty kProperty = a[0];
        return (Paint) ZeusTransformUtils.preCheckCast(lazy.a(), Paint.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"setTouchBounds", "", "absBarrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class l extends Lambda implements Function1<AbsBarrage, ab> {
        l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ ab invoke(AbsBarrage absBarrage) {
            a((AbsBarrage) ZeusTransformUtils.preCheckCast(absBarrage, AbsBarrage.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(AbsBarrage absBarrage) {
            kotlin.jvm.internal.l.d(absBarrage, "absBarrage");
            ScrollBarrageController.this.y.set(absBarrage.c);
            ScrollBarrageController.this.y.top = ((DanmakuConfig) ZeusTransformUtils.preCheckCast(ScrollBarrageController.this.p.get(absBarrage), DanmakuConfig.class, "com.byted.broadcast.lite")) != null ? r1.a(absBarrage.getF1234g()) : ScrollBarrageController.this.y.top;
            ScrollBarrageController.this.y.bottom = ((DanmakuConfig) ZeusTransformUtils.preCheckCast(ScrollBarrageController.this.p.get(absBarrage), DanmakuConfig.class, "com.byted.broadcast.lite")) != null ? r1.b(absBarrage.getF1234g()) : ScrollBarrageController.this.y.bottom;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollBarrageController(View barrageLayout, DanmakuConfig initialDanmakuConfig, boolean z, h hVar) {
        super(barrageLayout);
        h speedStrategy = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(barrageLayout, "barrageLayout");
        kotlin.jvm.internal.l.d(initialDanmakuConfig, "initialDanmakuConfig");
        kotlin.jvm.internal.l.d(speedStrategy, "speedStrategy");
        this.z = barrageLayout;
        this.A = z;
        this.B = speedStrategy;
        this.f1262g = kotlin.h.a(LazyThreadSafetyMode.NONE, (Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, "com.byted.broadcast.lite"));
        this.h = initialDanmakuConfig;
        this.i = (Deque) ZeusTransformUtils.preCheckCast(new LinkedList(), Deque.class, "com.byted.broadcast.lite");
        this.j = (Deque) ZeusTransformUtils.preCheckCast(new LinkedList(), Deque.class, "com.byted.broadcast.lite");
        this.k = new k();
        this.l = new Random();
        this.m = new HashMap<>();
        this.n = new ArrayList<>();
        this.o = true;
        this.p = new HashMap<>();
        this.q = new i();
        this.r = new RectF();
        this.t = new HashMap<>();
        this.u = new HashSet<>();
        this.v = new RectF();
        this.y = new RectF();
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$Companion;", "", "()V", "TAG", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    private final Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.z.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/graphics/Paint;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class j extends Lambda implements Function0<Paint> {
        public static final j a = new j();

        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            paint.setColor(-1);
            paint.setStrokeWidth(1.0f);
            return paint;
        }
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/ss/ugc/live/barrage/controller/ScrollBarrageController$linePriorityStrategy$1", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$LinePriorityStrategy;", "getLinePriority", "", "line", "totalLine", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class k {
        k() {
        }

        public int a(int i, int i2) {
            if (i2 >= 5) {
                i = Math.abs(i - 2);
            } else if (i2 >= 3) {
                i = Math.abs(i - 1);
            }
            return i2 - i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int n() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        return (int) a(context, 6.0f);
    }

    public final void a(boolean z) {
        this.o = z;
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000e"}, d2 = {"com/ss/ugc/live/barrage/controller/ScrollBarrageController$comparator$1", "Ljava/util/Comparator;", "", "currentTotalLine", "getCurrentTotalLine", "()I", "setCurrentTotalLine", "(I)V", "width", "getWidth", "setWidth", "compare", "a", "b", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class i implements Comparator<Integer> {
        private int b;
        private int c;

        i() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Integer num, Integer num2) {
            return a(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(num2, Number.class, "com.byted.broadcast.lite")).intValue());
        }

        public final void a(int i) {
            this.b = i;
        }

        public final void b(int i) {
            this.c = i;
        }

        public int a(int i, int i2) {
            float a = ScrollBarrageController.this.a(i);
            float a2 = ScrollBarrageController.this.a(i2);
            if (a < this.b - ScrollBarrageController.this.n()) {
                a = 0.0f;
            }
            if (a2 < this.b - ScrollBarrageController.this.n()) {
                a2 = 0.0f;
            }
            if (a == a2) {
                int a3 = ScrollBarrageController.this.k.a(i, this.c);
                int a4 = ScrollBarrageController.this.k.a(i2, this.c);
                if (a3 == a4) {
                    return kotlin.b_.a.a(i - i2);
                }
                return kotlin.b_.a.a(a4 - a3);
            }
            return kotlin.b_.a.a((int) (a - a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float a(int i2) {
        RectF rectF;
        AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(this.m.get(Integer.valueOf(i2)), AbsBarrage.class, "com.byted.broadcast.lite");
        if (absBarrage == null || (rectF = absBarrage.c) == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x04b9 A[LOOP:3: B:104:0x0273->B:114:0x04b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04c0 A[SYNTHETIC] */
    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.List<com.ss.ugc.live.barrage.barrage.AbsBarrage> r19, float r20) {
        /*
            Method dump skipped, instructions count: 1217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.controller.ScrollBarrageController.a(java.util.List, float):void");
    }

    private final AbsBarrage b(int i2) {
        Iterator<AbsBarrage> it = this.i.iterator();
        kotlin.jvm.internal.l.b(it, "pendingBarrageList.iterator()");
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(absBarrage, g.class) && kotlin.collections.j.a(((g) ZeusTransformUtils.preCheckCast(absBarrage, g.class, "com.byted.broadcast.lite")).a(this.h.getA()), i2) && absBarrage.getF1233f()) {
                it.remove();
                return absBarrage;
            }
        }
        boolean z = true;
        if (!((Collection) ZeusTransformUtils.preCheckCast(this.j, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            MultilineBarrage multilineBarrage = (MultilineBarrage) ZeusTransformUtils.preCheckCast(this.j.getFirst(), MultilineBarrage.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(multilineBarrage, e.class) && kotlin.collections.j.a(multilineBarrage.p(), i2) && multilineBarrage.getF1233f()) {
                if (!multilineBarrage.a()) {
                    if (a(i2) + multilineBarrage.q() >= this.z.getWidth()) {
                        return null;
                    }
                    this.j.removeFirst();
                    return (AbsBarrage) ZeusTransformUtils.preCheckCast(multilineBarrage, AbsBarrage.class, "com.byted.broadcast.lite");
                }
                for (int i3 : multilineBarrage.p()) {
                    if (a(i3) + multilineBarrage.q() > this.z.getWidth()) {
                        z = false;
                    }
                }
                if (!z) {
                    return null;
                }
                this.j.removeFirst();
                return (AbsBarrage) ZeusTransformUtils.preCheckCast(multilineBarrage, AbsBarrage.class, "com.byted.broadcast.lite");
            }
        }
        AbsBarrage k2 = super.k();
        while (ZeusTransformUtils.instanceOf(k2, g.class) && !kotlin.collections.j.a(((g) ZeusTransformUtils.preCheckCast(k2, g.class, "com.byted.broadcast.lite")).a(this.h.getA()), i2)) {
            this.i.add(k2);
            k2 = super.k();
        }
        while (ZeusTransformUtils.instanceOf(k2, e.class)) {
            this.j.add((MultilineBarrage) ZeusTransformUtils.preCheckCast(k2, MultilineBarrage.class, "com.byted.broadcast.lite"));
            k2 = super.k();
        }
        if (k2 != null || !(true ^ ((Collection) ZeusTransformUtils.preCheckCast(this.j, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            return k2;
        }
        MultilineBarrage multilineBarrage2 = (MultilineBarrage) ZeusTransformUtils.preCheckCast(this.j.getFirst(), MultilineBarrage.class, "com.byted.broadcast.lite");
        return (!(multilineBarrage2.a() && i2 == multilineBarrage2.p()[0]) && (multilineBarrage2.a() || !kotlin.collections.j.a(multilineBarrage2.p(), i2))) ? k2 : (AbsBarrage) ZeusTransformUtils.preCheckCast(this.j.removeFirst(), AbsBarrage.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void b(Canvas canvas) {
        kotlin.jvm.internal.l.d(canvas, "canvas");
        if (this.f1261f) {
            float width = this.z.getWidth();
            DanmakuConfig danmakuConfig = this.h;
            float lineHeight = danmakuConfig.getLineHeight();
            float lineSpacing = danmakuConfig.getLineSpacing();
            int a2 = danmakuConfig.getA();
            float f2 = lineSpacing;
            for (int i2 = 0; i2 < a2; i2++) {
                canvas.drawLine(0.0f, f2, width, f2, m());
                float f3 = f2 + lineHeight;
                canvas.drawLine(0.0f, f3, width, f3, m());
                f2 = f3 + lineSpacing;
            }
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void b() {
        try {
            j();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.u, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, "com.byted.broadcast.lite")).cancel();
            }
            this.u.clear();
            super.b();
        } catch (Throwable unused) {
        }
    }

    public final void a(DanmakuConfig danmakuConfig) {
        kotlin.jvm.internal.l.d(danmakuConfig, "danmakuConfig");
        if (danmakuConfig.getA() != this.h.getA()) {
            b(danmakuConfig);
        }
        this.h = danmakuConfig;
        this.z.invalidate();
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void a(Canvas canvas) {
        kotlin.jvm.internal.l.d(canvas, "canvas");
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(this.c.get(i2), AbsBarrage.class, "com.byted.broadcast.lite");
            if ((!kotlin.jvm.internal.l.a(absBarrage, this.s)) && !((Map) ZeusTransformUtils.preCheckCast(this.t, Map.class, "com.byted.broadcast.lite")).containsKey(absBarrage)) {
                absBarrage.a(canvas);
            }
        }
        Iterator it = ((Map) ZeusTransformUtils.preCheckCast(this.t, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            AbsBarrage absBarrage2 = (AbsBarrage) ZeusTransformUtils.preCheckCast(entry.getKey(), AbsBarrage.class, "com.byted.broadcast.lite");
            absBarrage2.c.set((RectF) ZeusTransformUtils.preCheckCast(entry.getValue(), RectF.class, "com.byted.broadcast.lite"));
            absBarrage2.a(canvas);
        }
        AbsBarrage absBarrage3 = this.s;
        if (absBarrage3 != null) {
            this.v.set(absBarrage3.c);
            absBarrage3.c.set(this.r);
            absBarrage3.a(canvas);
            absBarrage3.c.set(this.v);
        }
    }

    private final void b(DanmakuConfig danmakuConfig) {
        int[] iArr = this.z.getHeight() == danmakuConfig.getDisplayHeight() ? new int[]{Math.max((danmakuConfig.getA() / 2) - 1, 0), danmakuConfig.getA() / 2} : new int[]{Math.max(danmakuConfig.getA() - 2, 0), Math.max(danmakuConfig.getA() - 1, 0)};
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((MultilineBarrage) ZeusTransformUtils.preCheckCast(it.next(), MultilineBarrage.class, "com.byted.broadcast.lite")).a(iArr);
        }
    }

    /* compiled from: ScrollBarrageController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$DanmakuConfig;", "", "lineHeight", "", "lineSpacing", "displayHeight", "duration", "(IIII)V", "canDisplayLines", "getCanDisplayLines", "()I", "getDisplayHeight", "getDuration", "getLineHeight", "getLineSpacing", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getLineBottom", "line", "getLineTop", "hashCode", "toString", "", "barrage_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.ugc.live.barrage.c.d$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final /* data */ class DanmakuConfig {
        private final int a;

        /* renamed from: b, reason: from toString */
        private final int lineHeight;

        /* renamed from: c, reason: from toString */
        private final int lineSpacing;

        /* renamed from: d, reason: collision with root package name and from toString */
        private final int displayHeight;

        /* renamed from: e, reason: collision with root package name and from toString */
        private final int duration;

        public boolean equals(Object other) {
            if (this != other) {
                if (ZeusTransformUtils.instanceOf(other, DanmakuConfig.class)) {
                    DanmakuConfig danmakuConfig = (DanmakuConfig) ZeusTransformUtils.preCheckCast(other, DanmakuConfig.class, "com.byted.broadcast.lite");
                    if (this.lineHeight == danmakuConfig.lineHeight) {
                        if (this.lineSpacing == danmakuConfig.lineSpacing) {
                            if (this.displayHeight == danmakuConfig.displayHeight) {
                                if (this.duration == danmakuConfig.duration) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((((this.lineHeight * 31) + this.lineSpacing) * 31) + this.displayHeight) * 31) + this.duration;
        }

        public String toString() {
            return "DanmakuConfig(lineHeight=" + this.lineHeight + ", lineSpacing=" + this.lineSpacing + ", displayHeight=" + this.displayHeight + ", duration=" + this.duration + ")";
        }

        public DanmakuConfig(int i, int i2, int i3, int i4) {
            this.lineHeight = i;
            this.lineSpacing = i2;
            this.displayHeight = i3;
            this.duration = i4;
            this.a = (i3 - i2) / (i + i2);
        }

        /* renamed from: b, reason: from getter */
        public final int getLineHeight() {
            return this.lineHeight;
        }

        /* renamed from: c, reason: from getter */
        public final int getLineSpacing() {
            return this.lineSpacing;
        }

        /* renamed from: d, reason: from getter */
        public final int getDisplayHeight() {
            return this.displayHeight;
        }

        /* renamed from: e, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        /* renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        public final int a(int i) {
            int i2 = this.lineSpacing;
            return i2 + ((this.lineHeight + i2) * i);
        }

        public final int b(int i) {
            return a(i) + this.lineHeight;
        }
    }

    public final float a(Context context, float f2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "context.resources");
        return (f2 * resources.getDisplayMetrics().density) + 0.5f;
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public boolean a(MotionEvent event) {
        AbsBarrage e2;
        kotlin.jvm.internal.l.d(event, "event");
        l lVar = new l();
        int action = event.getAction();
        if (action == 0) {
            Iterator<AbsBarrage> it = this.c.iterator();
            while (it.hasNext()) {
                AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
                lVar.a(absBarrage);
                if (this.y.contains(event.getX(), event.getY()) && absBarrage.a(event, getJ())) {
                    b(absBarrage);
                    return true;
                }
            }
            return false;
        }
        if (action == 1) {
            AbsBarrage e3 = getF1252f();
            if (e3 == null) {
                return false;
            }
            lVar.a(e3);
            if (this.y.contains(event.getX(), event.getY())) {
                return e3.a(event, getJ());
            }
            return false;
        }
        if ((action != 2 && action != 3) || (e2 = getF1252f()) == null) {
            return false;
        }
        lVar.a(e2);
        if (this.y.contains(event.getX(), event.getY())) {
            return e2.a(event, getJ());
        }
        return false;
    }

    /* renamed from: l, reason: from getter */
    public final float getX() {
        return this.x;
    }
}
