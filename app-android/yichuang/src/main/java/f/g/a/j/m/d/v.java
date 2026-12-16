package f.g.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: RoundedCorners.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v extends f {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f1236c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(f.g.a.j.c.a);
    public final int b;

    public v(int i) {
        f.g.a.p.i.a(i > 0, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // f.g.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f1236c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // f.g.a.j.m.d.f
    public Bitmap c(@NonNull f.g.a.j.k.x.e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return x.n(eVar, bitmap, this.b);
    }

    @Override // f.g.a.j.c
    public boolean equals(Object obj) {
        return (obj instanceof v) && this.b == ((v) obj).b;
    }

    @Override // f.g.a.j.c
    public int hashCode() {
        return f.g.a.p.j.m(-569625254, f.g.a.p.j.l(this.b));
    }
}
