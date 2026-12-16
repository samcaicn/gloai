package f.a.c;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y1 extends m6 {

    /* renamed from: c, reason: collision with root package name */
    public Surface f601c;

    /* renamed from: d, reason: collision with root package name */
    public int f602d;

    /* renamed from: e, reason: collision with root package name */
    public int f603e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f604f;
    public List<o> g;
    public p h;

    public y1(l6 l6Var, SurfaceTexture surfaceTexture, int i, int i2, List<o> list, p pVar) {
        super(l6Var);
        this.g = new ArrayList();
        this.f604f = surfaceTexture;
        this.f602d = i;
        this.f603e = i2;
        if (list != null) {
            for (o oVar : list) {
                if (oVar != null && !oVar.B()) {
                    this.g.add(oVar);
                }
            }
        }
        this.h = pVar;
        if (pVar == null) {
            this.h = new p();
        }
    }

    public y1(l6 l6Var, Surface surface, int i, int i2, List<o> list, p pVar) {
        super(l6Var);
        this.g = new ArrayList();
        this.f601c = surface;
        this.f602d = i;
        this.f603e = i2;
        for (o oVar : list) {
            if (oVar != null && !oVar.B()) {
                this.g.add(oVar);
            }
        }
        this.h = pVar;
        if (pVar == null) {
            this.h = new p();
        }
    }

    public final boolean g(SurfaceTexture surfaceTexture) {
        return this.f604f == surfaceTexture;
    }

    public final boolean h() {
        SurfaceTexture surfaceTexture = this.f604f;
        if (surfaceTexture != null && surfaceTexture != null) {
            this.f601c = new Surface(this.f604f);
        }
        Surface surface = this.f601c;
        if (surface != null) {
            return d(surface);
        }
        return false;
    }
}
