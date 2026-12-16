package f.a.c;

import android.opengl.GLES30;
import java.nio.IntBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y4 {
    public IntBuffer a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public int f612c;

    /* renamed from: d, reason: collision with root package name */
    public int f613d;

    /* renamed from: e, reason: collision with root package name */
    public int f614e;

    /* renamed from: f, reason: collision with root package name */
    public int f615f = 0;
    public int g = 1;
    public boolean h;

    public y4(int i, int i2) {
        this.a = null;
        this.h = true;
        this.h = true;
        this.b = i;
        this.f613d = i2;
        int i3 = ((i << 2) + 127) & (-128);
        this.f614e = i3;
        this.f612c = i3 * i2;
        IntBuffer allocate = IntBuffer.allocate(2);
        this.a = allocate;
        GLES30.glGenBuffers(2, allocate);
        GLES30.glBindBuffer(35051, this.a.get(0));
        GLES30.glBufferData(35051, this.f612c, null, 35045);
        GLES30.glBindBuffer(35051, this.a.get(1));
        GLES30.glBufferData(35051, this.f612c, null, 35045);
        GLES30.glBindBuffer(35051, 0);
    }

    public final void a() {
        s.f("pbo yuv reader release...");
        IntBuffer intBuffer = this.a;
        if (intBuffer != null) {
            GLES30.glDeleteBuffers(2, intBuffer);
            this.a = null;
        }
        s.f("pbo yuv reader release end.");
    }

    public final void b() {
        GLES30.glBindBuffer(35051, 0);
        int i = this.f615f;
        this.f615f = this.g;
        this.g = i;
    }
}
