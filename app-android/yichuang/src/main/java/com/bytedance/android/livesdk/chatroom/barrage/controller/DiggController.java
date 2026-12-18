package com.bytedance.android.livesdk.chatroom.barrage.controller;

import android.graphics.Path;
import android.view.View;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.random.d;

/* compiled from: DiggController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\u0011H\u0014J\b\u0010#\u001a\u00020\u0018H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggController;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "barrageView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "duration", "", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;I)V", "addNextBarrageDisposable", "Lio/reactivex/disposables/Disposable;", "diggAnimOptimization", "", "getDiggAnimOptimization", "()Z", "diggPathControllers", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggPathController;", "progress", "", "random", "Ljava/util/Random;", "size", "getSize", "()I", "addNextBarrage", "", "delay", "", "addPath", "path", "Landroid/graphics/Path;", "onPlayBarrage", "runningBarrageList", "", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "deltaTime", "release", "Companion", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggController extends com.ss.ugc.live.barrage.controller.AbsBarrageController {
    public static final a a = new a(null);
    private final ArrayList<DiggPathController> e;
    private final Random f;
    private float g;
    private Disposable h;
    private final BarrageLayout i;
    private final int j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggPathController;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<DiggPathController, Integer> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Integer.valueOf(a((DiggPathController) ZeusTransformUtils.preCheckCast(obj, DiggPathController.class, "com.byted.broadcast.lite")));
        }

        public final int a(DiggPathController diggPathController) {
            l.d(diggPathController, "it");
            return diggPathController.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggController(BarrageLayout barrageLayout, int i) {
        super((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"));
        l.d(barrageLayout, "barrageView");
        this.i = barrageLayout;
        this.j = i;
        this.e = new ArrayList<>();
        this.f = new Random();
        this.g = 1.0f;
    }

    private final boolean l() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE");
        return 8 == (((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() & 8);
    }

    /* compiled from: DiggController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggController$Companion;", "", "()V", "DIGG_PROGRESS_PADDING", "", "DIGG_PROGRESS_PADDING_OPTIMIZATION", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(Path path) {
        l.d(path, "path");
        DiggPathController diggPathController = new DiggPathController(this.i, path, this.j);
        this.e.add(diggPathController);
        this.i.a((com.ss.ugc.live.barrage.controller.AbsBarrageController) ZeusTransformUtils.preCheckCast(diggPathController, com.ss.ugc.live.barrage.controller.AbsBarrageController.class, "com.byted.broadcast.lite"));
    }

    public int a() {
        int a2 = super.a();
        Iterator a3 = h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(c.a, Function1.class, "com.byted.broadcast.lite")).a();
        if (!a3.hasNext()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("Empty sequence can't be reduced."), Throwable.class, "com.byted.broadcast.lite"));
        }
        Object next = a3.next();
        while (a3.hasNext()) {
            next = Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(next, Number.class, "com.byted.broadcast.lite")).intValue() + ((Number) ZeusTransformUtils.preCheckCast(a3.next(), Number.class, "com.byted.broadcast.lite")).intValue());
        }
        return a2 + ((Number) ZeusTransformUtils.preCheckCast(next, Number.class, "com.byted.broadcast.lite")).intValue();
    }

    public void a(List<com.ss.ugc.live.barrage.barrage.AbsBarrage> list, float f) {
        l.d((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "runningBarrageList");
        this.g += f / this.j;
        if (this.g > (l() ? 0.2f : 0.32f)) {
            long j = 0;
            if (l()) {
                float a2 = d.a_.a(1, 100);
                SettingKey<Float> settingKey = LiveConfigSettingKeys.LIVE_DIGG_ANIM_DENSITY_PERCENT_OTHER;
                l.b(settingKey, "LiveConfigSettingKeys.LI…NIM_DENSITY_PERCENT_OTHER");
                if (a2 < ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).floatValue() * 100) {
                    return;
                }
                int nextInt = this.f.nextInt(2) + 1;
                for (int i = 0; i < nextInt; i++) {
                    a(j);
                    j += Math.max(200L, this.f.nextInt((int) ((this.j * r9) / nextInt)));
                }
            } else {
                a(0L);
            }
            this.g = 0.0f;
        }
    }

    private final void a(long j) {
        if (j <= 0) {
            com.ss.ugc.live.barrage.barrage.AbsBarrage k = k();
            if (k != null) {
                ((DiggPathController) ZeusTransformUtils.preCheckCast(this.e.get(this.f.nextInt(this.e.size())), DiggPathController.class, "com.byted.broadcast.lite")).a(k, false);
                return;
            }
            return;
        }
        this.h = AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"), j, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiggController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.ss.ugc.live.barrage.barrage.AbsBarrage k = DiggController.this.k();
            if (k != null) {
                ((DiggPathController) ZeusTransformUtils.preCheckCast(DiggController.this.e.get(DiggController.this.f.nextInt(DiggController.this.e.size())), DiggPathController.class, "com.byted.broadcast.lite")).a(k, false);
            }
        }
    }

    public void b() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        j();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((DiggPathController) ZeusTransformUtils.preCheckCast(it.next(), DiggPathController.class, "com.byted.broadcast.lite")).b();
        }
        super.b();
    }
}
