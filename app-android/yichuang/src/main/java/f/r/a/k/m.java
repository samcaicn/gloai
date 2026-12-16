package f.r.a.k;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.util.Objects;

/* compiled from: VideoEncoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class m extends f {
    public l e;

    /* renamed from: f, reason: collision with root package name */
    public Surface f369f;

    public m(l lVar) {
        super(lVar.g);
        this.e = lVar;
    }

    @Override // f.r.a.k.f
    public MediaFormat c() {
        return this.e.a();
    }

    @Override // f.r.a.k.f
    public void g(MediaCodec mediaCodec) {
        this.f369f = mediaCodec.createInputSurface();
    }

    @Override // f.r.a.k.f
    public void j() {
        Surface surface = this.f369f;
        if (surface != null) {
            surface.release();
            this.f369f = null;
        }
        super.j();
    }

    public Surface n() {
        Surface surface = this.f369f;
        Objects.requireNonNull(surface, "doesn't prepare()");
        return surface;
    }
}
