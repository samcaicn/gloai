package com.bytedance.android.livesdk.chatroom.barrage.controller;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.View;
import androidx.core.math.MathUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.barrage.barrage.DiggBarrage;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DiggPathController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u001e\u0010\u0018\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0014J\b\u0010\u001c\u001a\u00020\u0015H\u0016R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggPathController;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "barrageView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "path", "Landroid/graphics/Path;", "duration", "", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;Landroid/graphics/Path;I)V", "diggAnimOptimization", "", "getDiggAnimOptimization", "()Z", "pathMeasure", "Landroid/graphics/PathMeasure;", "progressList", "Ljava/util/ArrayList;", "", "startPos", "", "onBarrageAdded", "", "barrage", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "onPlayBarrage", "runningBarrageList", "", "deltaTime", "release", "Companion", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggPathController extends com.ss.ugc.live.barrage.controller.AbsBarrageController {
    public static final a a = new a(null);
    private final float[] e;
    private final ArrayList<Float> f;
    private final PathMeasure g;
    private final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggPathController(BarrageLayout barrageLayout, Path path, int i) {
        super((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"));
        l.d(barrageLayout, "barrageView");
        l.d(path, "path");
        this.h = i;
        float[] fArr = new float[2];
        this.e = fArr;
        this.f = new ArrayList<>();
        PathMeasure pathMeasure = new PathMeasure();
        pathMeasure.setPath(path, false);
        pathMeasure.getPosTan(0.0f, fArr, null);
        this.g = pathMeasure;
    }

    private final boolean l() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_DIGG_ANIM_WEAKEN_STYLE");
        return 8 == (((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() & 8);
    }

    public void a(com.ss.ugc.live.barrage.barrage.AbsBarrage aVar) {
        l.d(aVar, "barrage");
        i();
    }

    public void a(List<com.ss.ugc.live.barrage.barrage.AbsBarrage> list, float f) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "runningBarrageList");
        float f2 = f / this.h;
        Iterator it = list2.iterator();
        ListIterator<Float> listIterator = this.f.listIterator();
        l.b(listIterator, "progressList.listIterator()");
        while (it.hasNext()) {
            com.ss.ugc.live.barrage.barrage.AbsBarrage aVar = (com.ss.ugc.live.barrage.barrage.AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.live.barrage.barrage.AbsBarrage.class, "com.byted.broadcast.lite");
            Float next = listIterator.next();
            l.b(next, "progressIterator.next()");
            float floatValue = ((Number) ZeusTransformUtils.preCheckCast(next, Number.class, "com.byted.broadcast.lite")).floatValue();
            if (ZeusTransformUtils.instanceOf(aVar, DiggBarrage.class)) {
                float[] fArr = new float[2];
                float[] fArr2 = new float[2];
                PathMeasure pathMeasure = this.g;
                pathMeasure.getPosTan(pathMeasure.getLength() * floatValue, fArr, null);
                PathMeasure pathMeasure2 = this.g;
                float f3 = floatValue + f2;
                pathMeasure2.getPosTan(f3 * pathMeasure2.getLength(), fArr2, null);
                RectF rectF = aVar.c;
                rectF.top += fArr2[1] - fArr[1];
                rectF.bottom += fArr2[1] - fArr[1];
                rectF.left += fArr2[0] - fArr[0];
                rectF.right += fArr2[0] - fArr[0];
                if (l()) {
                    if (f3 > 0.75f) {
                        ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).a((int) (((1.0f - floatValue) - f2) * 612.0f));
                    }
                } else if (f3 > 0.5f) {
                    ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).a((int) (((1.0f - floatValue) - f2) * 326.4f));
                }
                if (!l()) {
                    if (f3 < 0.2f) {
                        ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).a((2.8f * f3) + 0.24f);
                    }
                    ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).b((float) (Math.sin(((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).getJ() + (floatValue * 3.141592653589793d * 8)) * 4));
                } else if (f3 < 0.2f || ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).getH() <= 0.8f) {
                    ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).a(MathUtils.clamp((3.2f * f3) + 0.36f, 0.0f, 0.8f));
                } else {
                    ((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).a(0.8f);
                }
                if (f3 >= 1) {
                    it.remove();
                    listIterator.remove();
                } else if (((DiggBarrage) ZeusTransformUtils.preCheckCast(aVar, DiggBarrage.class, "com.byted.broadcast.lite")).getG() == 0) {
                    it.remove();
                    listIterator.remove();
                } else {
                    listIterator.set(Float.valueOf(f3));
                }
            }
        }
        while (true) {
            com.ss.ugc.live.barrage.barrage.AbsBarrage k = k();
            if (k == null) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(k, DiggBarrage.class)) {
                float width = k.c.width();
                float height = k.c.height();
                RectF rectF2 = k.c;
                rectF2.left = this.e[0];
                rectF2.right = this.e[0] + width;
                rectF2.top = this.e[1];
                rectF2.bottom = this.e[1] + height;
                ((DiggBarrage) ZeusTransformUtils.preCheckCast(k, DiggBarrage.class, "com.byted.broadcast.lite")).a(l() ? 0.36f : 0.0f);
                list2.add(k);
                this.f.add(Float.valueOf(0.0f));
            }
        }
    }

    public void b() {
        j();
        this.f.clear();
        super.b();
    }

    /* compiled from: DiggPathController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/controller/DiggPathController$Companion;", "", "()V", "ALPHA_255", "", "DEGREES", "", "DEGREES_COUNT", "DIGG_ALPHA_OUT_PROGRESS", "DIGG_ALPHA_OUT_PROGRESS_OPTIMIZATION", "DIGG_SCALED_IN_PROGRESS", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
