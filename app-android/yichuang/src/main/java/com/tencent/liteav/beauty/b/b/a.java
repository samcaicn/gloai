package com.tencent.liteav.beauty.b.b;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.a.k;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a extends k implements com.tencent.liteav.beauty.b.b {

    @NonNull
    private final d b;

    @NonNull
    private final e c;

    @NonNull
    private final c d;

    @NonNull
    private final b e;
    private float f = 0.1f;
    private float g = 2.0f;
    private int h = 0;
    private int i = 0;

    public a() {
        b bVar = new b();
        this.e = bVar;
        d dVar = new d();
        this.b = dVar;
        e eVar = new e();
        this.c = eVar;
        c cVar = new c();
        this.d = cVar;
        k.a aVar = this.a;
        k.a a = a(dVar);
        a.a(aVar);
        k.a a2 = a(eVar);
        a2.a(a);
        a2.a("inputImageTexture2", aVar);
        k.a a3 = a(cVar);
        a3.a(a2);
        k.a a4 = a(bVar);
        a4.a(a3);
        a4.a("inputImageTexture2", aVar);
    }

    @Override // com.tencent.liteav.beauty.b.b
    public final void a(float f) {
        e eVar = this.c;
        LiteavLog.i("SmoothVertical", "setBeautyLevel ".concat(String.valueOf(f)));
        eVar.b = f;
        eVar.setFloatOnDraw(eVar.a, f);
    }

    @Override // com.tencent.liteav.beauty.b.b
    public final void b(float f) {
        b bVar = this.e;
        LiteavLog.i("BeautyBlend", "setWhitenessLevel ".concat(String.valueOf(f)));
        bVar.c = f;
        bVar.setFloatOnDraw(bVar.a, f);
    }

    @Override // com.tencent.liteav.beauty.b.b
    public final void c(float f) {
        b bVar = this.e;
        LiteavLog.i("BeautyBlend", "setRuddyLevel ".concat(String.valueOf(f)));
        bVar.d = f;
        bVar.setFloatOnDraw(bVar.b, f / 2.0f);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final boolean canBeSkipped() {
        return this.c.canBeSkipped() && this.e.canBeSkipped() && this.d.canBeSkipped();
    }

    @Override // com.tencent.liteav.beauty.b.b
    public final void d(float f) {
        LiteavLog.i("BeautySmoothFilter", "setSharpenLevel ".concat(String.valueOf(f)));
        this.f = f;
        this.d.a(f / 1.2f);
    }

    @Override // com.tencent.liteav.videobase.a.k, com.tencent.liteav.videobase.a.b
    public final void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        this.h = i;
        this.i = i2;
        if (Math.abs(this.g - 1.0f) > 1.0E-5d) {
            float f = this.h;
            float f2 = this.g;
            this.h = (int) (f / f2);
            this.i = (int) (this.i / f2);
        }
        LiteavLog.i("BeautySmoothFilter", "mResampleRatio: %f, mResampleWidth: %d, mResampleHeight: %d", Float.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i));
        this.b.onOutputSizeChanged(this.h, this.i);
        this.c.onOutputSizeChanged(this.h, this.i);
    }
}
