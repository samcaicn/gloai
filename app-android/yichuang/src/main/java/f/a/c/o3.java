package f.a.c;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o3 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public int f511d;

    /* renamed from: e, reason: collision with root package name */
    public b6 f512e;

    /* renamed from: f, reason: collision with root package name */
    public AtomicBoolean f513f;

    public o3() {
        super("this empty Input");
        this.f511d = -1;
        this.f512e = null;
        this.f513f = new AtomicBoolean(false);
    }

    @Override // f.a.c.i4
    public final b6 a() {
        if (this.f511d == -1) {
            Bitmap createBitmap = Bitmap.createBitmap(320, 320, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(new byte[409600]));
            this.f511d = d1.b(createBitmap, this.f511d, true);
        }
        if (this.f512e == null) {
            this.f512e = new b6(this.f511d, 320, 320);
        }
        b6 b6Var = this.f512e;
        b6Var.a = this.f511d;
        b6Var.f414e = this.b;
        return b6Var;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.f513f.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.f513f.set(true);
        int i = this.f511d;
        if (i != -1) {
            d1.f(i);
            this.f511d = -1;
        }
    }
}
