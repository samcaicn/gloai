package f.r.a.q.x;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.luxin.yichuang.view.stickerview.StickerView;

/* compiled from: BitmapStickerIcon.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b extends d implements g {
    public float m;
    public float n;
    public float o;
    public int p;
    public g q;

    public b(Drawable drawable, int i) {
        super(drawable);
        this.m = 30.0f;
        this.p = 0;
        this.p = i;
    }

    public float A() {
        return this.n;
    }

    public float B() {
        return this.o;
    }

    public void C(g gVar) {
        this.q = gVar;
    }

    public void D(float f2) {
        this.n = f2;
    }

    public void E(float f2) {
        this.o = f2;
    }

    @Override // f.r.a.q.x.g
    public void a(StickerView stickerView, MotionEvent motionEvent) {
        g gVar = this.q;
        if (gVar != null) {
            gVar.a(stickerView, motionEvent);
        }
    }

    @Override // f.r.a.q.x.g
    public void b(StickerView stickerView, MotionEvent motionEvent) {
        g gVar = this.q;
        if (gVar != null) {
            gVar.b(stickerView, motionEvent);
        }
    }

    @Override // f.r.a.q.x.g
    public void c(StickerView stickerView, MotionEvent motionEvent) {
        g gVar = this.q;
        if (gVar != null) {
            gVar.c(stickerView, motionEvent);
        }
    }

    @Override // f.r.a.q.x.f
    public int p() {
        return 0;
    }

    public void x(Canvas canvas, Paint paint) {
        super.e(canvas);
    }

    public float y() {
        return this.m;
    }

    public int z() {
        return this.p;
    }
}
