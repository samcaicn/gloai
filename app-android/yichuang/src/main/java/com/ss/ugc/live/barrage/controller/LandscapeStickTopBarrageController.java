package com.ss.ugc.live.barrage.controller;

import android.view.View;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeStickTopBarrageController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0016J6\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/ss/ugc/live/barrage/controller/LandscapeStickTopBarrageController;", "Lcom/ss/ugc/live/barrage/controller/AbsBarrageController;", "barrageLayout", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "lineHeight", "", "barrageLines", "duration", "", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;IIJ)V", "lineTotalTime", "", "onPlayBarrage", "", "runningBarrageList", "", "Lcom/ss/ugc/live/barrage/barrage/AbsBarrage;", "deltaTime", "", "release", "updateOrInsertBarrage", "barrage", "predicate", "Lkotlin/Function1;", "", "updateWhenMatch", "barrage_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.ugc.live.barrage.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class LandscapeStickTopBarrageController extends AbsBarrageController {
    private long[] a;

    /* renamed from: e, reason: collision with root package name */
    private final BarrageLayout f1254e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1255f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1256g;
    private final long h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeStickTopBarrageController(BarrageLayout barrageLayout, int i, int i2, long j) {
        super((View) ZeusTransformUtils.preCheckCast(barrageLayout, View.class, "com.byted.broadcast.lite"));
        l.d(barrageLayout, "barrageLayout");
        this.f1254e = barrageLayout;
        this.f1255f = i;
        this.f1256g = i2;
        this.h = j;
        this.a = new long[i2];
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7 A[LOOP:1: B:13:0x0055->B:18:0x00a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa A[SYNTHETIC] */
    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.List<com.ss.ugc.live.barrage.barrage.AbsBarrage> r18, float r19) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = r18
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            java.util.List r1 = (java.util.List) r1
            java.lang.String r3 = "runningBarrageList"
            kotlin.jvm.internal.l.d(r1, r3)
            com.ss.ugc.live.barrage.view.BarrageLayout r3 = r0.f1254e
            int r3 = r3.getHeight()
            com.ss.ugc.live.barrage.view.BarrageLayout r4 = r0.f1254e
            int r4 = r4.getWidth()
            long r5 = java.lang.System.currentTimeMillis()
            java.util.Iterator r7 = r1.iterator()
        L27:
            boolean r8 = r7.hasNext()
            r9 = 0
            if (r8 == 0) goto L51
            java.lang.Object r8 = r7.next()
            java.lang.Class<com.ss.ugc.live.barrage.a.a> r11 = com.ss.ugc.live.barrage.barrage.AbsBarrage.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r11, r2)
            com.ss.ugc.live.barrage.a.a r8 = (com.ss.ugc.live.barrage.barrage.AbsBarrage) r8
            int r8 = r8.getF1234g()
            long[] r11 = r0.a
            r12 = r11[r8]
            long r12 = r5 - r12
            long r14 = r0.h
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 <= 0) goto L27
            r11[r8] = r9
            r7.remove()
            goto L27
        L51:
            long[] r2 = r0.a
            int r2 = r2.length
            r8 = 0
        L55:
            if (r8 >= r2) goto Laa
            int r11 = r0.f1255f
            int r11 = r11 * r8
            if (r11 <= r3) goto L5f
        L5d:
            r7 = 0
            goto La4
        L5f:
            long[] r11 = r0.a
            r12 = r11[r8]
            int r11 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r11 != 0) goto L5d
            com.ss.ugc.live.barrage.a.a r11 = r17.k()
            if (r11 == 0) goto La3
            android.graphics.RectF r12 = r11.c
            float r12 = r12.width()
            android.graphics.RectF r13 = r11.c
            float r13 = r13.height()
            android.graphics.RectF r14 = r11.c
            float r15 = (float) r4
            float r15 = r15 - r12
            r7 = 2
            float r7 = (float) r7
            float r15 = r15 / r7
            r14.left = r15
            android.graphics.RectF r7 = r11.c
            float r7 = r7.left
            float r7 = r7 + r12
            r14.right = r7
            int r7 = r0.f1255f
            int r7 = r7 * r8
            float r7 = (float) r7
            r14.top = r7
            int r7 = r0.f1255f
            int r7 = r7 * r8
            float r7 = (float) r7
            float r7 = r7 + r13
            r14.bottom = r7
            r11.b(r8)
            r1.add(r11)
            long[] r7 = r0.a
            r7[r8] = r5
            goto L5d
        La3:
            r7 = 1
        La4:
            if (r7 == 0) goto La7
            goto Laa
        La7:
            int r8 = r8 + 1
            goto L55
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.controller.LandscapeStickTopBarrageController.a(java.util.List, float):void");
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public void b() {
        int length = this.a.length;
        for (int i = 0; i < length; i++) {
            this.a[i] = 0;
        }
        try {
            j();
            super.b();
        } catch (Throwable unused) {
        }
    }
}
