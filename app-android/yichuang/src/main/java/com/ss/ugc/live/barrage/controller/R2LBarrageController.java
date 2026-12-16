package com.ss.ugc.live.barrage.controller;

import android.graphics.RectF;
import android.view.View;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: R2LBarrageController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/R2LBarrageController;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "barrageLayout", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "lineHeight", "", "barrageLines", "duration", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;III)V", "onPlayBarrage", "", "runningBarrageList", "", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "deltaTime", "", "release", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class R2LBarrageController extends AbsBarrageController {
    private final BarrageLayout a;

    /* renamed from: e, reason: collision with root package name */
    private final int f1257e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1258f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1259g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R2LBarrageController(BarrageLayout barrageLayout, int i, int i2, int i3) {
        super((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"));
        l.d(barrageLayout, "barrageLayout");
        this.a = barrageLayout;
        this.f1257e = i;
        this.f1258f = i2;
        this.f1259g = i3;
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void a(List<AbsBarrage> list, float f2) {
        List runningBarrageList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(runningBarrageList, "runningBarrageList");
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        float[] fArr = new float[this.f1258f];
        float f3 = width;
        float f4 = (f2 / this.f1259g) * f3;
        Iterator it = runningBarrageList.iterator();
        while (it.hasNext()) {
            AbsBarrage absBarrage = (AbsBarrage) ZeusTransformUtils.preCheckCast(it.next(), AbsBarrage.class, "com.byted.broadcast.lite");
            if (absBarrage.c.right < 0) {
                it.remove();
            } else {
                int i = (int) (absBarrage.c.top / this.f1257e);
                if (absBarrage.c.right > fArr[i]) {
                    fArr[i] = absBarrage.c.right;
                }
                absBarrage.c.offset(-f4, 0.0f);
            }
        }
        int i2 = this.f1258f;
        for (int i3 = 0; i3 < i2; i3++) {
            boolean z = true;
            if (this.f1257e * i3 <= height) {
                if (fArr[i3] < f3) {
                    AbsBarrage k = k();
                    if (k != null) {
                        float width2 = k.c.width();
                        float height2 = k.c.height();
                        RectF rectF = k.c;
                        rectF.left = f3;
                        rectF.right = width2 + f3;
                        rectF.top = i3 * this.f1257e;
                        rectF.bottom = (this.f1257e * i3) + height2;
                        runningBarrageList.add(k);
                    }
                }
                z = false;
            }
            if (z) {
                return;
            }
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void b() {
        try {
            j();
            super.b();
        } catch (Throwable unused) {
        }
    }
}
