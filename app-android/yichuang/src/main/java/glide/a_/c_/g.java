package glide.a_.c_;

import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public long f75259a;

    public g(int i2, int i3, int i4, int i5) {
        this.f75259a = 0L;
        this.f75259a = LSONativeShaderLib.t4initOnGPU(i4, i5, i2, i3);
    }

    public final int a(int i2) {
        return LSONativeShaderLib.t4draw(this.f75259a, i2);
    }

    public final void b() {
        long j2 = this.f75259a;
        if (j2 != 0) {
            LSONativeShaderLib.t4releaseOnGPU(j2);
            this.f75259a = 0L;
        }
    }

    public final void c(float f2) {
        LSONativeShaderLib.t4setRotate(this.f75259a, f2);
    }

    public final void d(float f2, float f3) {
        LSONativeShaderLib.t4setScaleValue(this.f75259a, f2, f3);
    }

    public final void e(boolean z, boolean z2) {
        LSONativeShaderLib.t4setMirrorXY(this.f75259a, z, z2);
    }

    public final void f(float f2) {
        LSONativeShaderLib.t4setAlphaPercent(this.f75259a, f2);
    }

    public final void g(float f2, float f3) {
        LSONativeShaderLib.t4setPosition(this.f75259a, f2, f3);
    }
}
