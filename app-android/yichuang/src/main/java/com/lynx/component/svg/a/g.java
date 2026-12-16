package com.lynx.component.svg.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.component.svg.a.d;
import com.lynx.component.svg.a.f;
import com.lynx.component.svg.c;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Stack;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SVGAndroidRenderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private Canvas a;
    private float b;
    private float c;
    private float d;
    private com.lynx.component.svg.c e;
    private f f;
    private b g;
    private Stack<b> h;
    private Stack<f.ae> i;
    private Stack<Matrix> j;

    private static int a(float f) {
        int i = (int) (f * 256.0f);
        if (i < 0) {
            return 0;
        }
        if (i > 255) {
            return 255;
        }
        return i;
    }

    static /* synthetic */ void a(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, f.u uVar) {
        b(f, f2, f3, f4, f5, z, z2, f6, f7, (f.u) ZeusTransformUtils.wrapperContextForParams(uVar, f.u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SVGAndroidRenderer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b {
        f.ab a;
        boolean b;
        boolean c;
        Paint d;
        Paint e;
        f.a f;
        f.a g;
        boolean h;

        b() {
            Paint paint = new Paint();
            this.d = paint;
            paint.setFlags(193);
            if (Build.VERSION.SDK_INT >= 14) {
                this.d.setHinting(0);
            }
            this.d.setStyle(Paint.Style.FILL);
            this.d.setTypeface(Typeface.DEFAULT);
            Paint paint2 = new Paint();
            this.e = paint2;
            paint2.setFlags(193);
            if (Build.VERSION.SDK_INT >= 14) {
                this.e.setHinting(0);
            }
            this.e.setStyle(Paint.Style.STROKE);
            this.e.setTypeface(Typeface.DEFAULT);
            this.a = f.ab.a();
        }

        b(b bVar) {
            this.b = bVar.b;
            this.c = bVar.c;
            this.d = new Paint(bVar.d);
            this.e = new Paint(bVar.e);
            f.a aVar = bVar.f;
            if (aVar != null) {
                this.f = new f.a(aVar);
            }
            f.a aVar2 = bVar.g;
            if (aVar2 != null) {
                this.g = new f.a(aVar2);
            }
            this.h = bVar.h;
            try {
                this.a = (f.ab) ZeusTransformUtils.preCheckCast(bVar.a.clone(), f.ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (CloneNotSupportedException e) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e);
                this.a = f.ab.a();
            }
        }
    }

    private void f() {
        this.g = new b();
        this.h = new Stack<>();
        a(this.g, f.ab.a());
        this.g.f = null;
        this.g.h = false;
        this.h.push(new b(this.g));
        this.j = new Stack<>();
        this.i = new Stack<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Canvas canvas, float f, float f2, float f3, com.lynx.component.svg.c cVar) {
        this.a = canvas;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.c / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f.a e() {
        if (this.g.g != null) {
            return this.g.g;
        }
        return this.g.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(f fVar, e eVar) {
        Objects.requireNonNull(eVar, "renderOptions shouldn't be null");
        this.f = fVar;
        f.ac a2 = fVar.a();
        if (a2 == null) {
            a("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        f.a aVar = a2.r;
        d dVar = a2.q;
        f();
        b((f.ai) a2);
        g();
        a(a2, new f.a(eVar.b), aVar, dVar);
        h();
    }

    private void a(f.ai aiVar) {
        if (ZeusTransformUtils.instanceOf(aiVar, f.q.class)) {
            return;
        }
        g();
        b(aiVar);
        if (ZeusTransformUtils.instanceOf(aiVar, f.ac.class)) {
            a((f.ac) ZeusTransformUtils.preCheckCast(aiVar, f.ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.ao.class)) {
            a((f.ao) ZeusTransformUtils.preCheckCast(aiVar, f.ao.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.l.class)) {
            a((f.l) ZeusTransformUtils.preCheckCast(aiVar, f.l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.n.class)) {
            a((f.n) ZeusTransformUtils.preCheckCast(aiVar, f.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.s.class)) {
            a((f.s) ZeusTransformUtils.preCheckCast(aiVar, f.s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.y.class)) {
            a((f.y) ZeusTransformUtils.preCheckCast(aiVar, f.y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.c.class)) {
            a((f.c) ZeusTransformUtils.preCheckCast(aiVar, f.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.h.class)) {
            a((f.h) ZeusTransformUtils.preCheckCast(aiVar, f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.p.class)) {
            a((f.p) ZeusTransformUtils.preCheckCast(aiVar, f.p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.x.class)) {
            a((f.x) ZeusTransformUtils.preCheckCast(aiVar, f.x.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(aiVar, f.w.class)) {
            a((f.w) ZeusTransformUtils.preCheckCast(aiVar, f.w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        h();
    }

    private void a(f.ae aeVar, boolean z) {
        f.ae aeVar2 = (f.ae) ZeusTransformUtils.wrapperContextForParams(aeVar, f.ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            a(aeVar2);
        }
        Iterator<f.ai> it = aeVar2.b().iterator();
        while (it.hasNext()) {
            a((f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (z) {
            i();
        }
    }

    private void g() {
        this.a.save();
        this.h.push(this.g);
        this.g = new b(this.g);
    }

    private void h() {
        this.a.restore();
        this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private void a(f.ae aeVar) {
        this.i.push((f.ae) ZeusTransformUtils.wrapperContextForParams(aeVar, f.ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.j.push(this.a.getMatrix());
    }

    private void i() {
        this.i.pop();
        this.j.pop();
    }

    private void a(b bVar, f.ag agVar) {
        bVar.a.a(agVar.p == null);
        if (agVar.m != null) {
            a(bVar, agVar.m);
        }
        if (agVar.n != null) {
            a(bVar, agVar.n);
        }
    }

    private void b(f.ai aiVar) {
        if (ZeusTransformUtils.instanceOf(aiVar, f.ag.class)) {
            f.ag agVar = (f.ag) ZeusTransformUtils.preCheckCast(aiVar, f.ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (agVar.l != null) {
                this.g.h = agVar.l.booleanValue();
            }
        }
    }

    private void a(f.af afVar, Path path) {
        if (ZeusTransformUtils.instanceOf(this.g.a.b, f.r.class)) {
            f.ai b2 = this.f.b(((f.r) ZeusTransformUtils.preCheckCast(this.g.a.b, f.r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
            if (ZeusTransformUtils.instanceOf(b2, f.v.class)) {
                a(afVar, path, (f.v) ZeusTransformUtils.preCheckCast(b2, f.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
        }
        this.a.drawPath(path, this.g.d);
    }

    private void a(Path path) {
        if (this.g.a.A == f.ab.e.NonScalingStroke) {
            Matrix matrix = this.a.getMatrix();
            Path path2 = new Path();
            path.transform(matrix, path2);
            this.a.setMatrix(new Matrix());
            Shader shader = this.g.e.getShader();
            Matrix matrix2 = new Matrix();
            if (shader != null) {
                shader.getLocalMatrix(matrix2);
                Matrix matrix3 = new Matrix(matrix2);
                matrix3.postConcat(matrix);
                shader.setLocalMatrix(matrix3);
            }
            this.a.drawPath(path2, this.g.e);
            this.a.setMatrix(matrix);
            if (shader != null) {
                shader.setLocalMatrix(matrix2);
                return;
            }
            return;
        }
        this.a.drawPath(path, this.g.e);
    }

    private static void a(String str, Object... objArr) {
        LLog.d("SVGAndroidRenderer", String.format(str, objArr));
    }

    private static void b(String str, Object... objArr) {
        LLog.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private static void c(String str, Object... objArr) {
        LLog.b("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void a(f.ac acVar) {
        a(acVar, a(acVar.a, acVar.b, acVar.c, acVar.d), acVar.r, acVar.q);
    }

    private void a(f.ac acVar, f.a aVar) {
        a(acVar, aVar, acVar.r, acVar.q);
    }

    private void a(f.ac acVar, f.a aVar, f.a aVar2, d dVar) {
        c("Svg render", new Object[0]);
        if (aVar.c == 0.0f || aVar.d == 0.0f) {
            return;
        }
        if (dVar == null) {
            dVar = acVar.q != null ? acVar.q : new d(d.a.none, d.b.meet);
        }
        a(this.g, acVar);
        if (l()) {
            this.g.f = aVar;
            if (!this.g.a.o.booleanValue()) {
                a(this.g.f.a, this.g.f.b, this.g.f.c, this.g.f.d);
            }
            b(acVar, this.g.f);
            if (aVar2 != null) {
                this.a.concat(a(this.g.f, aVar2, dVar));
                this.g.g = acVar.r;
            } else {
                this.a.translate(this.g.f.a, this.g.f.b);
            }
            boolean j = j();
            o();
            a((f.ae) acVar, true);
            if (j) {
                b((f.af) acVar);
            }
            a((f.af) acVar);
        }
    }

    private f.a a(f.o oVar, f.o oVar2, f.o oVar3, f.o oVar4) {
        float a2 = oVar != null ? oVar.a(this) : 0.0f;
        float b2 = oVar2 != null ? oVar2.b(this) : 0.0f;
        f.a e = e();
        return new f.a(a2, b2, oVar3 != null ? oVar3.a(this) : e.c, oVar4 != null ? oVar4.b(this) : e.d);
    }

    private void a(f.l lVar) {
        c(lVar.a() + " render", new Object[0]);
        a(this.g, lVar);
        if (l()) {
            if (lVar.b != null) {
                this.a.concat(lVar.b);
            }
            d(lVar);
            boolean j = j();
            a((f.ae) lVar, true);
            if (j) {
                b((f.af) lVar);
            }
            a((f.af) lVar);
        }
    }

    private void a(f.af afVar) {
        if (afVar.p == null || afVar.j == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) ZeusTransformUtils.preCheckCast(this.j.peek(), Matrix.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invert(matrix)) {
            float[] fArr = {afVar.j.a, afVar.j.b, afVar.j.a(), afVar.j.b, afVar.j.a(), afVar.j.b(), afVar.j.a, afVar.j.b()};
            matrix.preConcat(this.a.getMatrix());
            matrix.mapPoints(fArr);
            RectF rectF = new RectF(fArr[0], fArr[1], fArr[0], fArr[1]);
            for (int i = 2; i <= 6; i += 2) {
                if (fArr[i] < rectF.left) {
                    rectF.left = fArr[i];
                }
                if (fArr[i] > rectF.right) {
                    rectF.right = fArr[i];
                }
                int i2 = i + 1;
                if (fArr[i2] < rectF.top) {
                    rectF.top = fArr[i2];
                }
                if (fArr[i2] > rectF.bottom) {
                    rectF.bottom = fArr[i2];
                }
            }
            f.af afVar2 = (f.af) ZeusTransformUtils.preCheckCast(this.i.peek(), f.af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (afVar2.j == null) {
                afVar2.j = f.a.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                afVar2.j.a(f.a.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private boolean j() {
        if (!k()) {
            return false;
        }
        this.a.saveLayerAlpha(null, a(this.g.a.m.floatValue()), 31);
        this.h.push(this.g);
        this.g = new b(this.g);
        return true;
    }

    private void b(f.af afVar) {
        a(afVar, afVar.j);
    }

    private void a(f.af afVar, f.a aVar) {
        h();
    }

    private boolean k() {
        return this.g.a.m.floatValue() < 1.0f;
    }

    private void a(f.ao aoVar) {
        c("Use render", new Object[0]);
        if (aoVar.e == null || !aoVar.e.b()) {
            if (aoVar.f == null || !aoVar.f.b()) {
                a(this.g, aoVar);
                if (l()) {
                    f.ai b2 = aoVar.o.b(aoVar.a);
                    if (b2 == null) {
                        b("Use reference '%s' not found", aoVar.a);
                        return;
                    }
                    if (aoVar.b != null) {
                        this.a.concat(aoVar.b);
                    }
                    this.a.translate(aoVar.c != null ? aoVar.c.a(this) : 0.0f, aoVar.d != null ? aoVar.d.b(this) : 0.0f);
                    d(aoVar);
                    boolean j = j();
                    a((f.ae) aoVar);
                    if (ZeusTransformUtils.instanceOf(b2, f.ac.class)) {
                        f.ac acVar = (f.ac) ZeusTransformUtils.preCheckCast(b2, f.ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        f.a a2 = a((f.o) null, (f.o) null, aoVar.e, aoVar.f);
                        g();
                        a(acVar, a2);
                        h();
                    } else {
                        a(b2);
                    }
                    i();
                    if (j) {
                        b((f.af) aoVar);
                    }
                    a((f.af) aoVar);
                }
            }
        }
    }

    private void a(f.s sVar) {
        c("Path render", new Object[0]);
        if (sVar.a == null) {
            return;
        }
        a(this.g, sVar);
        if (l() && m()) {
            if (this.g.c || this.g.b) {
                if (sVar.e != null) {
                    this.a.concat(sVar.e);
                }
                Path a2 = new a(sVar.a).a();
                if (sVar.j == null) {
                    sVar.j = b(a2);
                }
                a((f.af) sVar);
                c((f.af) sVar);
                d(sVar);
                boolean j = j();
                if (this.g.b) {
                    a2.setFillType(n());
                    a(sVar, a2);
                }
                if (this.g.c) {
                    a(a2);
                }
                if (j) {
                    b((f.af) sVar);
                }
            }
        }
    }

    private f.a b(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new f.a(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private void a(f.y yVar) {
        c("Rect render", new Object[0]);
        if (yVar.c == null || yVar.d == null || yVar.c.b() || yVar.d.b()) {
            return;
        }
        a(this.g, yVar);
        if (l() && m()) {
            if (yVar.e != null) {
                this.a.concat(yVar.e);
            }
            Path b2 = b(yVar);
            a((f.af) yVar);
            c((f.af) yVar);
            d(yVar);
            boolean j = j();
            if (this.g.b) {
                a(yVar, b2);
            }
            if (this.g.c) {
                a(b2);
            }
            if (j) {
                b((f.af) yVar);
            }
        }
    }

    private void a(f.c cVar) {
        c("Circle render", new Object[0]);
        if (cVar.c == null || cVar.c.b()) {
            return;
        }
        a(this.g, cVar);
        if (l() && m()) {
            if (cVar.e != null) {
                this.a.concat(cVar.e);
            }
            Path b2 = b(cVar);
            a((f.af) cVar);
            c((f.af) cVar);
            d(cVar);
            boolean j = j();
            if (this.g.b) {
                a(cVar, b2);
            }
            if (this.g.c) {
                a(b2);
            }
            if (j) {
                b((f.af) cVar);
            }
        }
    }

    private void a(f.h hVar) {
        c("Ellipse render", new Object[0]);
        if (hVar.c == null || hVar.d == null || hVar.c.b() || hVar.d.b()) {
            return;
        }
        a(this.g, hVar);
        if (l() && m()) {
            if (hVar.e != null) {
                this.a.concat(hVar.e);
            }
            Path b2 = b(hVar);
            a((f.af) hVar);
            c((f.af) hVar);
            d(hVar);
            boolean j = j();
            if (this.g.b) {
                a(hVar, b2);
            }
            if (this.g.c) {
                a(b2);
            }
            if (j) {
                b((f.af) hVar);
            }
        }
    }

    private void a(f.p pVar) {
        c("Line render", new Object[0]);
        a(this.g, pVar);
        if (l() && m() && this.g.c) {
            if (pVar.e != null) {
                this.a.concat(pVar.e);
            }
            Path b2 = b(pVar);
            a((f.af) pVar);
            c((f.af) pVar);
            d(pVar);
            boolean j = j();
            a(b2);
            if (j) {
                b((f.af) pVar);
            }
        }
    }

    private void a(f.w wVar) {
        c("PolyLine render", new Object[0]);
        a(this.g, wVar);
        if (l() && m()) {
            if (this.g.c || this.g.b) {
                if (wVar.e != null) {
                    this.a.concat(wVar.e);
                }
                if (wVar.a.length < 2) {
                    return;
                }
                Path b2 = b(wVar);
                a((f.af) wVar);
                b2.setFillType(n());
                c((f.af) wVar);
                d(wVar);
                boolean j = j();
                if (this.g.b) {
                    a(wVar, b2);
                }
                if (this.g.c) {
                    a(b2);
                }
                if (j) {
                    b((f.af) wVar);
                }
            }
        }
    }

    private void a(f.x xVar) {
        c("Polygon render", new Object[0]);
        a(this.g, xVar);
        if (l() && m()) {
            if (this.g.c || this.g.b) {
                if (xVar.e != null) {
                    this.a.concat(xVar.e);
                }
                if (xVar.a.length < 2) {
                    return;
                }
                Path b2 = b((f.w) xVar);
                a((f.af) xVar);
                c((f.af) xVar);
                d(xVar);
                boolean j = j();
                if (this.g.b) {
                    a(xVar, b2);
                }
                if (this.g.c) {
                    a(b2);
                }
                if (j) {
                    b((f.af) xVar);
                }
            }
        }
    }

    private void a(final f.n nVar) {
        c("Image render", new Object[0]);
        if (nVar.d == null || nVar.d.b() || nVar.e == null || nVar.e.b() || nVar.a == null) {
            return;
        }
        final d dVar = nVar.q != null ? nVar.q : d.c;
        Bitmap a2 = a(nVar.a);
        if (a2 == null) {
            this.e.a(nVar.a, new c.a() { // from class: com.lynx.component.svg.a.g.1
                @Override // com.lynx.component.svg.c.a
                public void a() {
                }

                @Override // com.lynx.component.svg.c.a
                public void a(Bitmap bitmap) {
                    g.this.a(nVar, dVar, bitmap);
                }
            });
        } else {
            a(nVar, dVar, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f.n nVar, d dVar, Bitmap bitmap) {
        if (bitmap == null) {
            b("Could not locate image '%s'", nVar.a);
            return;
        }
        f.a aVar = new f.a(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        a(this.g, nVar);
        if (l() && m()) {
            if (nVar.f != null) {
                this.a.concat(nVar.f);
            }
            this.g.f = new f.a(nVar.b != null ? nVar.b.a(this) : 0.0f, nVar.c != null ? nVar.c.b(this) : 0.0f, nVar.d.a(this), nVar.e.a(this));
            if (!this.g.a.o.booleanValue()) {
                a(this.g.f.a, this.g.f.b, this.g.f.c, this.g.f.d);
            }
            nVar.j = this.g.f;
            a((f.af) nVar);
            d(nVar);
            boolean j = j();
            o();
            this.a.save();
            this.a.concat(a(this.g.f, aVar, dVar));
            this.a.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(this.g.a.B != f.ab.d.optimizeSpeed ? 2 : 0));
            this.a.restore();
            if (j) {
                b((f.af) nVar);
            }
        }
    }

    private Bitmap a(String str) {
        int indexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (indexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(indexOf - 7, indexOf))) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str.substring(indexOf + 1), 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e);
            return null;
        }
    }

    private boolean l() {
        if (this.g.a.q != null) {
            return this.g.a.q.booleanValue();
        }
        return true;
    }

    private boolean m() {
        if (this.g.a.r != null) {
            return this.g.a.r.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r11 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Matrix a(com.lynx.component.svg.a.f.a r9, com.lynx.component.svg.a.f.a r10, com.lynx.component.svg.a.d r11) {
        /*
            r8 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L9d
            com.lynx.component.svg.a.d$a r1 = r11.a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r9.c
            float r2 = r10.c
            float r1 = r1 / r2
            float r2 = r9.d
            float r3 = r10.d
            float r2 = r2 / r3
            float r3 = r10.a
            float r3 = -r3
            float r4 = r10.b
            float r4 = -r4
            com.lynx.component.svg.a.d r5 = com.lynx.component.svg.a.d.b
            boolean r5 = r11.equals(r5)
            if (r5 == 0) goto L35
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            com.lynx.component.svg.a.d$b r5 = r11.b()
            com.lynx.component.svg.a.d$b r6 = com.lynx.component.svg.a.d.b.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r9.c
            float r2 = r2 / r1
            float r5 = r9.d
            float r5 = r5 / r1
            int[] r6 = com.lynx.component.svg.a.g.AnonymousClass2.a
            com.lynx.component.svg.a.d$a r7 = r11.a()
            int r7 = r7.ordinal()
            r6 = r6[r7]
            r7 = 1073741824(0x40000000, float:2.0)
            switch(r6) {
                case 1: goto L62;
                case 2: goto L62;
                case 3: goto L62;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L67
        L5e:
            float r6 = r10.c
            float r6 = r6 - r2
            goto L66
        L62:
            float r6 = r10.c
            float r6 = r6 - r2
            float r6 = r6 / r7
        L66:
            float r3 = r3 - r6
        L67:
            int[] r2 = com.lynx.component.svg.a.g.AnonymousClass2.a
            com.lynx.component.svg.a.d$a r11 = r11.a()
            int r11 = r11.ordinal()
            r11 = r2[r11]
            r2 = 2
            if (r11 == r2) goto L8b
            r2 = 3
            if (r11 == r2) goto L87
            r2 = 5
            if (r11 == r2) goto L8b
            r2 = 6
            if (r11 == r2) goto L87
            r2 = 7
            if (r11 == r2) goto L8b
            r2 = 8
            if (r11 == r2) goto L87
            goto L90
        L87:
            float r10 = r10.d
            float r10 = r10 - r5
            goto L8f
        L8b:
            float r10 = r10.d
            float r10 = r10 - r5
            float r10 = r10 / r7
        L8f:
            float r4 = r4 - r10
        L90:
            float r10 = r9.a
            float r9 = r9.b
            r0.preTranslate(r10, r9)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.a.g.a(com.lynx.component.svg.a.f$a, com.lynx.component.svg.a.f$a, com.lynx.component.svg.a.d):android.graphics.Matrix");
    }

    private boolean a(f.ab abVar, long j) {
        return (abVar.a & j) != 0;
    }

    private void a(b bVar, f.ab abVar) {
        if (a(abVar, 4096L)) {
            bVar.a.n = abVar.n;
        }
        if (a(abVar, 2048L)) {
            bVar.a.m = abVar.m;
        }
        if (a(abVar, 1L)) {
            bVar.a.b = abVar.b;
            bVar.b = (abVar.b == null || abVar.b == f.e.c) ? false : true;
        }
        if (a(abVar, 4L)) {
            bVar.a.d = abVar.d;
        }
        if (a(abVar, 6149L)) {
            a(bVar, true, bVar.a.b);
        }
        if (a(abVar, 2L)) {
            bVar.a.c = abVar.c;
        }
        if (a(abVar, 8L)) {
            bVar.a.e = abVar.e;
            bVar.c = (abVar.e == null || abVar.e == f.e.c) ? false : true;
        }
        if (a(abVar, 16L)) {
            bVar.a.f = abVar.f;
        }
        if (a(abVar, 6168L)) {
            a(bVar, false, bVar.a.e);
        }
        if (a(abVar, 34359738368L)) {
            bVar.a.A = abVar.A;
        }
        if (a(abVar, 32L)) {
            bVar.a.g = abVar.g;
            bVar.e.setStrokeWidth(bVar.a.g.c(this));
            bVar.c = bVar.c && !abVar.g.b();
        }
        if (a(abVar, 64L)) {
            bVar.a.h = abVar.h;
            int i = AnonymousClass2.b[abVar.h.ordinal()];
            if (i == 1) {
                bVar.e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i == 2) {
                bVar.e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i == 3) {
                bVar.e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (a(abVar, 128L)) {
            bVar.a.i = abVar.i;
            int i2 = AnonymousClass2.c[abVar.i.ordinal()];
            if (i2 == 1) {
                bVar.e.setStrokeJoin(Paint.Join.MITER);
            } else if (i2 == 2) {
                bVar.e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i2 == 3) {
                bVar.e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (a(abVar, 256L)) {
            bVar.a.j = abVar.j;
            bVar.e.setStrokeMiter(abVar.j.floatValue());
        }
        if (a(abVar, 512L)) {
            bVar.a.k = abVar.k;
        }
        if (a(abVar, 1024L)) {
            bVar.a.l = abVar.l;
        }
        if (a(abVar, 1536L)) {
            if (bVar.a.k == null) {
                bVar.e.setPathEffect(null);
            } else {
                int length = bVar.a.k.length;
                int i3 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i3];
                float f = 0.0f;
                for (int i4 = 0; i4 < i3; i4++) {
                    fArr[i4] = bVar.a.k[i4 % length].c(this);
                    f += fArr[i4];
                }
                if (f == 0.0f) {
                    bVar.e.setPathEffect(null);
                } else {
                    float c = bVar.a.l.c(this);
                    if (c < 0.0f) {
                        c = (c % f) + f;
                    }
                    bVar.e.setPathEffect(new DashPathEffect(fArr, c));
                }
            }
        }
        if (a(abVar, 524288L)) {
            bVar.a.o = abVar.o;
        }
        if (a(abVar, 16777216L)) {
            bVar.a.q = abVar.q;
        }
        if (a(abVar, 33554432L)) {
            bVar.a.r = abVar.r;
        }
        if (a(abVar, 1048576L)) {
            bVar.a.p = abVar.p;
        }
        if (a(abVar, 268435456L)) {
            bVar.a.u = abVar.u;
        }
        if (a(abVar, 536870912L)) {
            bVar.a.v = abVar.v;
        }
        if (a(abVar, 67108864L)) {
            bVar.a.s = abVar.s;
        }
        if (a(abVar, 134217728L)) {
            bVar.a.t = abVar.t;
        }
        if (a(abVar, 8589934592L)) {
            bVar.a.y = abVar.y;
        }
        if (a(abVar, 17179869184L)) {
            bVar.a.z = abVar.z;
        }
        if (a(abVar, 137438953472L)) {
            bVar.a.B = abVar.B;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: com.lynx.component.svg.a.g$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[f.ab.c.values().length];
            c = iArr;
            try {
                iArr[f.ab.c.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[f.ab.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[f.ab.c.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[f.ab.b.values().length];
            b = iArr2;
            try {
                iArr2[f.ab.b.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[f.ab.b.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[f.ab.b.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[d.a.values().length];
            a = iArr3;
            try {
                iArr3[d.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[d.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[d.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[d.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[d.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[d.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[d.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[d.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private void a(b bVar, boolean z, f.aj ajVar) {
        int i;
        f.ab abVar = bVar.a;
        float floatValue = (z ? abVar.d : abVar.f).floatValue();
        if (ZeusTransformUtils.instanceOf(ajVar, f.e.class)) {
            i = ((f.e) ZeusTransformUtils.preCheckCast(ajVar, f.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        } else if (!ZeusTransformUtils.instanceOf(ajVar, f.C0140f.class)) {
            return;
        } else {
            i = bVar.a.n.a;
        }
        int a2 = a(i, floatValue);
        if (z) {
            bVar.d.setColor(a2);
        } else {
            bVar.e.setColor(a2);
        }
    }

    private static int a(int i, float f) {
        int i2 = 255;
        int round = Math.round(((i >> 24) & 255) * f);
        if (round < 0) {
            i2 = 0;
        } else if (round <= 255) {
            i2 = round;
        }
        return (i & 16777215) | (i2 << 24);
    }

    private Path.FillType n() {
        if (this.g.a.c != null && this.g.a.c == f.ab.a.EvenOdd) {
            return Path.FillType.EVEN_ODD;
        }
        return Path.FillType.WINDING;
    }

    private void a(float f, float f2, float f3, float f4) {
        float f5 = f3 + f;
        float f6 = f4 + f2;
        if (this.g.a.p != null) {
            f += this.g.a.p.d.a(this);
            f2 += this.g.a.p.a.b(this);
            f5 -= this.g.a.p.b.a(this);
            f6 -= this.g.a.p.c.b(this);
        }
        this.a.clipRect(f, f2, f5, f6);
    }

    private void o() {
        int i;
        if (ZeusTransformUtils.instanceOf(this.g.a.y, f.e.class)) {
            i = ((f.e) ZeusTransformUtils.preCheckCast(this.g.a.y, f.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        } else if (!ZeusTransformUtils.instanceOf(this.g.a.y, f.C0140f.class)) {
            return;
        } else {
            i = this.g.a.n.a;
        }
        if (this.g.a.z != null) {
            i = a(i, this.g.a.z.floatValue());
        }
        this.a.drawColor(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SVGAndroidRenderer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements f.u {
        Path a = new Path();
        float b;
        float c;

        a(f.t tVar) {
            if (tVar == null) {
                return;
            }
            tVar.a(this);
        }

        Path a() {
            return this.a;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2) {
            this.a.moveTo(f, f2);
            this.b = f;
            this.c = f2;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void b(float f, float f2) {
            this.a.lineTo(f, f2);
            this.b = f;
            this.c = f2;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, float f4, float f5, float f6) {
            this.a.cubicTo(f, f2, f3, f4, f5, f6);
            this.b = f5;
            this.c = f6;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, float f4) {
            this.a.quadTo(f, f2, f3, f4);
            this.b = f3;
            this.c = f4;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            g.a(this.b, this.c, f, f2, f3, z, z2, f4, f5, this);
            this.b = f4;
            this.c = f5;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void b() {
            this.a.close();
        }
    }

    private static void b(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, f.u uVar) {
        f.u uVar2 = (f.u) ZeusTransformUtils.wrapperContextForParams(uVar, f.u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (f == f6 && f2 == f7) {
            return;
        }
        if (f3 == 0.0f || f4 == 0.0f) {
            uVar2.b(f6, f7);
            return;
        }
        float abs = Math.abs(f3);
        float abs2 = Math.abs(f4);
        double radians = Math.toRadians(f5 % 360.0d);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d = (f - f6) / 2.0d;
        double d2 = (f2 - f7) / 2.0d;
        double d3 = (cos * d) + (sin * d2);
        double d4 = ((-sin) * d) + (d2 * cos);
        double d5 = abs * abs;
        double d6 = abs2 * abs2;
        double d7 = d3 * d3;
        double d8 = d4 * d4;
        double d9 = (d7 / d5) + (d8 / d6);
        if (d9 > 0.99999d) {
            double sqrt = Math.sqrt(d9) * 1.00001d;
            abs = (float) (abs * sqrt);
            abs2 = (float) (sqrt * abs2);
            d5 = abs * abs;
            d6 = abs2 * abs2;
        }
        double d10 = z == z2 ? -1.0d : 1.0d;
        double d11 = d5 * d6;
        double d12 = d5 * d8;
        double d13 = d6 * d7;
        double d14 = ((d11 - d12) - d13) / (d12 + d13);
        if (d14 < 0.0d) {
            d14 = 0.0d;
        }
        double sqrt2 = d10 * Math.sqrt(d14);
        double d15 = abs;
        double d16 = abs2;
        double d17 = ((d15 * d4) / d16) * sqrt2;
        float f8 = abs;
        float f9 = abs2;
        double d18 = sqrt2 * (-((d16 * d3) / d15));
        double d19 = ((f + f6) / 2.0d) + ((cos * d17) - (sin * d18));
        double d20 = ((f2 + f7) / 2.0d) + (sin * d17) + (cos * d18);
        double d21 = (d3 - d17) / d15;
        double d22 = (d4 - d18) / d16;
        double d23 = ((-d3) - d17) / d15;
        double d24 = ((-d4) - d18) / d16;
        double d25 = (d21 * d21) + (d22 * d22);
        double acos = (d22 < 0.0d ? -1.0d : 1.0d) * Math.acos(d21 / Math.sqrt(d25));
        double a2 = ((d21 * d24) - (d22 * d23) >= 0.0d ? 1.0d : -1.0d) * a(((d21 * d23) + (d22 * d24)) / Math.sqrt(d25 * ((d23 * d23) + (d24 * d24))));
        if (a2 == 0.0d) {
            uVar2.b(f6, f7);
            return;
        }
        if (!z2 && a2 > 0.0d) {
            a2 -= 6.283185307179586d;
        } else if (z2 && a2 < 0.0d) {
            a2 += 6.283185307179586d;
        }
        float[] a3 = a(acos % 6.283185307179586d, a2 % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(f8, f9);
        matrix.postRotate(f5);
        matrix.postTranslate((float) d19, (float) d20);
        matrix.mapPoints(a3);
        a3[a3.length - 2] = f6;
        a3[a3.length - 1] = f7;
        for (int i = 0; i < a3.length; i += 6) {
            uVar2.a(a3[i], a3[i + 1], a3[i + 2], a3[i + 3], a3[i + 4], a3[i + 5]);
        }
    }

    private static double a(double d) {
        if (d < -1.0d) {
            return 3.141592653589793d;
        }
        if (d > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d);
    }

    private static float[] a(double d, double d2) {
        int ceil = (int) Math.ceil((Math.abs(d2) * 2.0d) / 3.141592653589793d);
        double d3 = d2 / ceil;
        double d4 = d3 / 2.0d;
        double sin = (Math.sin(d4) * 1.3333333333333333d) / (Math.cos(d4) + 1.0d);
        float[] fArr = new float[ceil * 6];
        int i = 0;
        int i2 = 0;
        while (i < ceil) {
            double d5 = d + (i * d3);
            double cos = Math.cos(d5);
            double sin2 = Math.sin(d5);
            int i3 = i2 + 1;
            double d6 = d3;
            fArr[i2] = (float) (cos - (sin * sin2));
            int i4 = i3 + 1;
            fArr[i3] = (float) (sin2 + (cos * sin));
            double d7 = d5 + d6;
            double cos2 = Math.cos(d7);
            double sin3 = Math.sin(d7);
            int i5 = i4 + 1;
            fArr[i4] = (float) ((sin * sin3) + cos2);
            int i6 = i5 + 1;
            fArr[i5] = (float) (sin3 - (sin * cos2));
            int i7 = i6 + 1;
            fArr[i6] = (float) cos2;
            i2 = i7 + 1;
            fArr[i7] = (float) sin3;
            i++;
            d3 = d6;
        }
        return fArr;
    }

    private b c(f.ai aiVar) {
        b bVar = new b();
        a(bVar, f.ab.a());
        return a(aiVar, bVar);
    }

    private b a(f.ai aiVar, b bVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (ZeusTransformUtils.instanceOf(aiVar, f.ag.class)) {
                arrayList.add(0, (f.ag) ZeusTransformUtils.preCheckCast(aiVar, f.ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (aiVar.p == null) {
                break;
            }
            aiVar = (f.ai) ZeusTransformUtils.preCheckCast(aiVar.p, f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a(bVar, (f.ag) ZeusTransformUtils.preCheckCast(it.next(), f.ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        bVar.g = this.g.g;
        bVar.f = this.g.f;
        return bVar;
    }

    private void c(f.af afVar) {
        if (ZeusTransformUtils.instanceOf(this.g.a.b, f.r.class)) {
            a(true, afVar.j, (f.r) ZeusTransformUtils.preCheckCast(this.g.a.b, f.r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (ZeusTransformUtils.instanceOf(this.g.a.e, f.r.class)) {
            a(false, afVar.j, (f.r) ZeusTransformUtils.preCheckCast(this.g.a.e, f.r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private void a(boolean z, f.a aVar, f.r rVar) {
        f.ai b2 = this.f.b(rVar.a);
        if (b2 == null) {
            Object[] objArr = new Object[2];
            objArr[0] = z ? "Fill" : "Stroke";
            objArr[1] = rVar.a;
            b("%s reference '%s' not found", objArr);
            if (rVar.b != null) {
                a(this.g, z, rVar.b);
                return;
            } else if (z) {
                this.g.b = false;
                return;
            } else {
                this.g.c = false;
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(b2, f.ah.class)) {
            a(z, aVar, (f.ah) ZeusTransformUtils.preCheckCast(b2, f.ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(b2, f.al.class)) {
            a(z, aVar, (f.al) ZeusTransformUtils.preCheckCast(b2, f.al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(b2, f.z.class)) {
            a(z, (f.z) ZeusTransformUtils.preCheckCast(b2, f.z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private void a(boolean z, f.a aVar, f.ah ahVar) {
        float f;
        float a2;
        float f2;
        float f3;
        int i;
        if (ahVar.e != null) {
            a(ahVar, ahVar.e);
        }
        int i2 = 0;
        boolean z2 = ahVar.b != null && ahVar.b.booleanValue();
        b bVar = this.g;
        Paint paint = z ? bVar.d : bVar.e;
        if (z2) {
            f.a e = e();
            float a3 = ahVar.f != null ? ahVar.f.a(this) : 0.0f;
            float b2 = ahVar.g != null ? ahVar.g.b(this) : 0.0f;
            f3 = ahVar.h != null ? ahVar.h.a(this) : e.c;
            f = a3;
            f2 = b2;
            a2 = ahVar.i != null ? ahVar.i.b(this) : 0.0f;
        } else {
            float a4 = ahVar.f != null ? ahVar.f.a(this, 1.0f) : 0.0f;
            float a5 = ahVar.g != null ? ahVar.g.a(this, 1.0f) : 0.0f;
            float a6 = ahVar.h != null ? ahVar.h.a(this, 1.0f) : 1.0f;
            f = a4;
            a2 = ahVar.i != null ? ahVar.i.a(this, 1.0f) : 0.0f;
            f2 = a5;
            f3 = a6;
        }
        g();
        this.g = c(ahVar);
        Matrix matrix = new Matrix();
        if (!z2) {
            matrix.preTranslate(aVar.a, aVar.b);
            matrix.preScale(aVar.c, aVar.d);
        }
        if (ahVar.c != null) {
            matrix.preConcat(ahVar.c);
        }
        int size = ahVar.a.size();
        if (size == 0) {
            h();
            if (z) {
                this.g.b = false;
                return;
            } else {
                this.g.c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        float f4 = -1.0f;
        Iterator<f.ai> it = ahVar.a.iterator();
        while (it.hasNext()) {
            f.aa aaVar = (f.aa) ZeusTransformUtils.preCheckCast((f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), f.aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float floatValue = aaVar.a != null ? aaVar.a.floatValue() : 0.0f;
            if (i2 == 0 || floatValue >= f4) {
                fArr[i2] = floatValue;
                f4 = floatValue;
            } else {
                fArr[i2] = f4;
            }
            g();
            a(this.g, aaVar);
            f.e eVar = (f.e) ZeusTransformUtils.preCheckCast(this.g.a.s, f.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar == null) {
                eVar = f.e.b;
            }
            iArr[i2] = a(eVar.a, this.g.a.t.floatValue());
            i2++;
            h();
        }
        if (f == f3 && f2 == a2) {
            i = 1;
        } else {
            i = 1;
            if (size != 1) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                if (ahVar.d != null) {
                    if (ahVar.d == f.j.reflect) {
                        tileMode = Shader.TileMode.MIRROR;
                    } else if (ahVar.d == f.j.repeat) {
                        tileMode = Shader.TileMode.REPEAT;
                    }
                }
                h();
                LinearGradient linearGradient = new LinearGradient(f, f2, f3, a2, iArr, fArr, tileMode);
                linearGradient.setLocalMatrix(matrix);
                paint.setShader(linearGradient);
                paint.setAlpha(a(this.g.a.d.floatValue()));
                return;
            }
        }
        h();
        paint.setColor(iArr[size - i]);
    }

    private void a(boolean z, f.a aVar, f.al alVar) {
        float f;
        float a2;
        float f2;
        if (alVar.e != null) {
            a(alVar, alVar.e);
        }
        int i = 0;
        boolean z2 = alVar.b != null && alVar.b.booleanValue();
        b bVar = this.g;
        Paint paint = z ? bVar.d : bVar.e;
        if (z2) {
            f.o oVar = new f.o(50.0f, f.an.percent);
            float a3 = alVar.f != null ? alVar.f.a(this) : oVar.a(this);
            float b2 = alVar.g != null ? alVar.g.b(this) : oVar.b(this);
            if (alVar.h != null) {
                oVar = alVar.h;
            }
            a2 = oVar.c(this);
            f = a3;
            f2 = b2;
        } else {
            float a4 = alVar.f != null ? alVar.f.a(this, 1.0f) : 0.5f;
            float a5 = alVar.g != null ? alVar.g.a(this, 1.0f) : 0.5f;
            f = a4;
            a2 = alVar.h != null ? alVar.h.a(this, 1.0f) : 0.5f;
            f2 = a5;
        }
        g();
        this.g = c(alVar);
        Matrix matrix = new Matrix();
        if (!z2) {
            matrix.preTranslate(aVar.a, aVar.b);
            matrix.preScale(aVar.c, aVar.d);
        }
        if (alVar.c != null) {
            matrix.preConcat(alVar.c);
        }
        int size = alVar.a.size();
        if (size == 0) {
            h();
            if (z) {
                this.g.b = false;
                return;
            } else {
                this.g.c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        float f3 = -1.0f;
        Iterator<f.ai> it = alVar.a.iterator();
        while (it.hasNext()) {
            f.aa aaVar = (f.aa) ZeusTransformUtils.preCheckCast((f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), f.aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float floatValue = aaVar.a != null ? aaVar.a.floatValue() : 0.0f;
            if (i == 0 || floatValue >= f3) {
                fArr[i] = floatValue;
                f3 = floatValue;
            } else {
                fArr[i] = f3;
            }
            g();
            a(this.g, aaVar);
            f.e eVar = (f.e) ZeusTransformUtils.preCheckCast(this.g.a.s, f.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar == null) {
                eVar = f.e.b;
            }
            iArr[i] = a(eVar.a, this.g.a.t.floatValue());
            i++;
            h();
        }
        if (a2 == 0.0f || size == 1) {
            h();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        if (alVar.d != null) {
            if (alVar.d == f.j.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (alVar.d == f.j.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        h();
        RadialGradient radialGradient = new RadialGradient(f, f2, a2, iArr, fArr, tileMode);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(a(this.g.a.d.floatValue()));
    }

    private void a(f.i iVar, String str) {
        f.ai b2 = iVar.o.b(str);
        if (b2 == null) {
            a("Gradient reference '%s' not found", str);
            return;
        }
        if (!ZeusTransformUtils.instanceOf(b2, f.i.class)) {
            b("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (b2 == iVar) {
            b("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        f.i iVar2 = (f.i) ZeusTransformUtils.preCheckCast(b2, f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iVar.b == null) {
            iVar.b = iVar2.b;
        }
        if (iVar.c == null) {
            iVar.c = iVar2.c;
        }
        if (iVar.d == null) {
            iVar.d = iVar2.d;
        }
        if (iVar.a.isEmpty()) {
            iVar.a = iVar2.a;
        }
        try {
            if (ZeusTransformUtils.instanceOf(iVar, f.ah.class)) {
                a((f.ah) ZeusTransformUtils.preCheckCast(iVar, f.ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (f.ah) ZeusTransformUtils.preCheckCast(b2, f.ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                a((f.al) ZeusTransformUtils.preCheckCast(iVar, f.al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (f.al) ZeusTransformUtils.preCheckCast(b2, f.al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (ClassCastException unused) {
        }
        if (iVar2.e != null) {
            a(iVar, iVar2.e);
        }
    }

    private void a(f.ah ahVar, f.ah ahVar2) {
        if (ahVar.f == null) {
            ahVar.f = ahVar2.f;
        }
        if (ahVar.g == null) {
            ahVar.g = ahVar2.g;
        }
        if (ahVar.h == null) {
            ahVar.h = ahVar2.h;
        }
        if (ahVar.i == null) {
            ahVar.i = ahVar2.i;
        }
    }

    private void a(f.al alVar, f.al alVar2) {
        if (alVar.f == null) {
            alVar.f = alVar2.f;
        }
        if (alVar.g == null) {
            alVar.g = alVar2.g;
        }
        if (alVar.h == null) {
            alVar.h = alVar2.h;
        }
        if (alVar.i == null) {
            alVar.i = alVar2.i;
        }
        if (alVar.j == null) {
            alVar.j = alVar2.j;
        }
    }

    private void a(boolean z, f.z zVar) {
        if (z) {
            if (a(zVar.m, 2147483648L)) {
                this.g.a.b = zVar.m.w;
                this.g.b = zVar.m.w != null;
            }
            if (a(zVar.m, 4294967296L)) {
                this.g.a.d = zVar.m.x;
            }
            if (a(zVar.m, 6442450944L)) {
                b bVar = this.g;
                a(bVar, z, bVar.a.b);
                return;
            }
            return;
        }
        if (a(zVar.m, 2147483648L)) {
            this.g.a.e = zVar.m.w;
            this.g.c = zVar.m.w != null;
        }
        if (a(zVar.m, 4294967296L)) {
            this.g.a.f = zVar.m.x;
        }
        if (a(zVar.m, 6442450944L)) {
            b bVar2 = this.g;
            a(bVar2, z, bVar2.a.e);
        }
    }

    private void d(f.af afVar) {
        b(afVar, afVar.j);
    }

    private void b(f.af afVar, f.a aVar) {
        if (this.g.a.u == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Path c = c(afVar, aVar);
            if (c != null) {
                this.a.clipPath(c);
                return;
            }
            return;
        }
        d(afVar, aVar);
    }

    private Path c(f.af afVar, f.a aVar) {
        Path a2;
        f.ai b2 = afVar.o.b(this.g.a.u);
        if (b2 == null) {
            b("ClipPath reference '%s' not found", this.g.a.u);
            return null;
        }
        f.d dVar = (f.d) ZeusTransformUtils.preCheckCast(b2, f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h.push(this.g);
        this.g = c((f.ai) dVar);
        boolean z = dVar.a == null || dVar.a.booleanValue();
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(aVar.a, aVar.b);
            matrix.preScale(aVar.c, aVar.d);
        }
        if (dVar.b != null) {
            matrix.preConcat(dVar.b);
        }
        Path path = new Path();
        Iterator<f.ai> it = dVar.i.iterator();
        while (it.hasNext()) {
            f.ai aiVar = (f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(aiVar, f.af.class) && (a2 = a((f.af) ZeusTransformUtils.preCheckCast(aiVar, f.af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) != null) {
                path.op(a2, Path.Op.UNION);
            }
        }
        if (this.g.a.u != null) {
            if (dVar.j == null) {
                dVar.j = b(path);
            }
            Path c = c(dVar, dVar.j);
            if (c != null) {
                path.op(c, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return path;
    }

    private Path a(f.af afVar, boolean z) {
        Path b2;
        Path c;
        this.h.push(this.g);
        b bVar = new b(this.g);
        this.g = bVar;
        a(bVar, afVar);
        if (!l() || !m()) {
            this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return null;
        }
        if (ZeusTransformUtils.instanceOf(afVar, f.ao.class)) {
            if (!z) {
                b("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            f.ao aoVar = (f.ao) ZeusTransformUtils.preCheckCast(afVar, f.ao.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            f.ai b3 = afVar.o.b(aoVar.a);
            if (b3 == null) {
                b("Use reference '%s' not found", aoVar.a);
                this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return null;
            }
            if (!ZeusTransformUtils.instanceOf(b3, f.af.class)) {
                this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return null;
            }
            b2 = a((f.af) ZeusTransformUtils.preCheckCast(b3, f.af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
            if (b2 == null) {
                return null;
            }
            if (aoVar.j == null) {
                aoVar.j = b(b2);
            }
            if (aoVar.b != null) {
                b2.transform(aoVar.b);
            }
        } else {
            if (!ZeusTransformUtils.instanceOf(afVar, f.k.class)) {
                b("Invalid %s element found in clipPath definition", afVar.a());
                return null;
            }
            f.k kVar = (f.k) ZeusTransformUtils.preCheckCast(afVar, f.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(afVar, f.s.class)) {
                b2 = new a(((f.s) ZeusTransformUtils.preCheckCast(afVar, f.s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a).a();
                if (afVar.j == null) {
                    afVar.j = b(b2);
                }
            } else {
                b2 = ZeusTransformUtils.instanceOf(afVar, f.y.class) ? b((f.y) ZeusTransformUtils.preCheckCast(afVar, f.y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : ZeusTransformUtils.instanceOf(afVar, f.c.class) ? b((f.c) ZeusTransformUtils.preCheckCast(afVar, f.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : ZeusTransformUtils.instanceOf(afVar, f.h.class) ? b((f.h) ZeusTransformUtils.preCheckCast(afVar, f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : ZeusTransformUtils.instanceOf(afVar, f.w.class) ? b((f.w) ZeusTransformUtils.preCheckCast(afVar, f.w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : null;
            }
            if (b2 == null) {
                return null;
            }
            if (kVar.j == null) {
                kVar.j = b(b2);
            }
            if (kVar.e != null) {
                b2.transform(kVar.e);
            }
            b2.setFillType(r());
        }
        if (this.g.a.u != null && (c = c(afVar, afVar.j)) != null) {
            b2.op(c, Path.Op.INTERSECT);
        }
        this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return b2;
    }

    private void d(f.af afVar, f.a aVar) {
        f.ai b2 = afVar.o.b(this.g.a.u);
        if (b2 == null) {
            b("ClipPath reference '%s' not found", this.g.a.u);
            return;
        }
        f.d dVar = (f.d) ZeusTransformUtils.preCheckCast(b2, f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar.i.isEmpty()) {
            this.a.clipRect(0, 0, 0, 0);
            return;
        }
        boolean z = dVar.a == null || dVar.a.booleanValue();
        if (ZeusTransformUtils.instanceOf(afVar, f.l.class) && !z) {
            a("<clipPath clipPathUnits=\"objectBoundingBox\"> is not supported when referenced from container elements (like %s)", afVar.a());
            return;
        }
        p();
        if (!z) {
            Matrix matrix = new Matrix();
            matrix.preTranslate(aVar.a, aVar.b);
            matrix.preScale(aVar.c, aVar.d);
            this.a.concat(matrix);
        }
        if (dVar.b != null) {
            this.a.concat(dVar.b);
        }
        this.g = c((f.ai) dVar);
        d(dVar);
        Path path = new Path();
        Iterator<f.ai> it = dVar.i.iterator();
        while (it.hasNext()) {
            a((f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true, path, new Matrix());
        }
        this.a.clipPath(path);
        q();
    }

    private void a(f.ai aiVar, boolean z, Path path, Matrix matrix) {
        if (l()) {
            p();
            if (ZeusTransformUtils.instanceOf(aiVar, f.ao.class)) {
                if (z) {
                    a((f.ao) ZeusTransformUtils.preCheckCast(aiVar, f.ao.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), path, matrix);
                } else {
                    b("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
            } else if (ZeusTransformUtils.instanceOf(aiVar, f.s.class)) {
                a((f.s) ZeusTransformUtils.preCheckCast(aiVar, f.s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), path, matrix);
            } else if (ZeusTransformUtils.instanceOf(aiVar, f.k.class)) {
                a((f.k) ZeusTransformUtils.preCheckCast(aiVar, f.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), path, matrix);
            } else {
                b("Invalid %s element found in clipPath definition", aiVar.toString());
            }
            q();
        }
    }

    private void p() {
        com.lynx.component.svg.a.b.a(this.a, com.lynx.component.svg.a.b.a);
        this.h.push(this.g);
        this.g = new b(this.g);
    }

    private void q() {
        this.a.restore();
        this.g = (b) ZeusTransformUtils.preCheckCast(this.h.pop(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private Path.FillType r() {
        if (this.g.a.v != null && this.g.a.v == f.ab.a.EvenOdd) {
            return Path.FillType.EVEN_ODD;
        }
        return Path.FillType.WINDING;
    }

    private void a(f.s sVar, Path path, Matrix matrix) {
        a(this.g, sVar);
        if (l() && m()) {
            if (sVar.e != null) {
                matrix.preConcat(sVar.e);
            }
            Path a2 = new a(sVar.a).a();
            if (sVar.j == null) {
                sVar.j = b(a2);
            }
            d(sVar);
            path.setFillType(r());
            path.addPath(a2, matrix);
        }
    }

    private void a(f.k kVar, Path path, Matrix matrix) {
        Path b2;
        a(this.g, kVar);
        if (l() && m()) {
            if (kVar.e != null) {
                matrix.preConcat(kVar.e);
            }
            if (ZeusTransformUtils.instanceOf(kVar, f.y.class)) {
                b2 = b((f.y) ZeusTransformUtils.preCheckCast(kVar, f.y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else if (ZeusTransformUtils.instanceOf(kVar, f.c.class)) {
                b2 = b((f.c) ZeusTransformUtils.preCheckCast(kVar, f.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else if (ZeusTransformUtils.instanceOf(kVar, f.h.class)) {
                b2 = b((f.h) ZeusTransformUtils.preCheckCast(kVar, f.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else if (!ZeusTransformUtils.instanceOf(kVar, f.w.class)) {
                return;
            } else {
                b2 = b((f.w) ZeusTransformUtils.preCheckCast(kVar, f.w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            d(kVar);
            path.setFillType(r());
            path.addPath(b2, matrix);
        }
    }

    private void a(f.ao aoVar, Path path, Matrix matrix) {
        a(this.g, aoVar);
        if (l() && m()) {
            if (aoVar.b != null) {
                matrix.preConcat(aoVar.b);
            }
            f.ai b2 = aoVar.o.b(aoVar.a);
            if (b2 == null) {
                b("Use reference '%s' not found", aoVar.a);
            } else {
                d(aoVar);
                a(b2, false, path, matrix);
            }
        }
    }

    private Path b(f.p pVar) {
        float a2 = pVar.a == null ? 0.0f : pVar.a.a(this);
        float b2 = pVar.b == null ? 0.0f : pVar.b.b(this);
        float a3 = pVar.c == null ? 0.0f : pVar.c.a(this);
        float b3 = pVar.d != null ? pVar.d.b(this) : 0.0f;
        if (pVar.j == null) {
            pVar.j = new f.a(Math.min(a2, a3), Math.min(b2, b3), Math.abs(a3 - a2), Math.abs(b3 - b2));
        }
        Path path = new Path();
        path.moveTo(a2, b2);
        path.lineTo(a3, b3);
        return path;
    }

    private Path b(f.y yVar) {
        float a2;
        float b2;
        if (yVar.f == null && yVar.g == null) {
            a2 = 0.0f;
            b2 = 0.0f;
        } else {
            if (yVar.f == null) {
                a2 = yVar.g.b(this);
            } else if (yVar.g == null) {
                a2 = yVar.f.a(this);
            } else {
                a2 = yVar.f.a(this);
                b2 = yVar.g.b(this);
            }
            b2 = a2;
        }
        float min = Math.min(a2, yVar.c.a(this) / 2.0f);
        float min2 = Math.min(b2, yVar.d.b(this) / 2.0f);
        float a3 = yVar.a != null ? yVar.a.a(this) : 0.0f;
        float b3 = yVar.b != null ? yVar.b.b(this) : 0.0f;
        float a4 = yVar.c.a(this);
        float b4 = yVar.d.b(this);
        if (yVar.j == null) {
            yVar.j = new f.a(a3, b3, a4, b4);
        }
        float f = a3 + a4;
        float f2 = b3 + b4;
        Path path = new Path();
        if (min == 0.0f || min2 == 0.0f) {
            path.addRect(a3, b3, f, f2, Path.Direction.CW);
            return path;
        }
        float f3 = min * 0.5522848f;
        float f4 = 0.5522848f * min2;
        float f5 = b3 + min2;
        path.moveTo(a3, f5);
        float f6 = f5 - f4;
        float f7 = a3 + min;
        float f8 = f7 - f3;
        path.cubicTo(a3, f6, f8, b3, f7, b3);
        float f9 = f - min;
        path.lineTo(f9, b3);
        float f10 = f9 + f3;
        path.cubicTo(f10, b3, f, f6, f, f5);
        float f11 = f2 - min2;
        path.lineTo(f, f11);
        float f12 = f11 + f4;
        path.cubicTo(f, f12, f10, f2, f9, f2);
        path.lineTo(f7, f2);
        path.cubicTo(f8, f2, a3, f12, a3, f11);
        path.lineTo(a3, f5);
        path.close();
        return path;
    }

    private Path b(f.c cVar) {
        float a2 = cVar.a != null ? cVar.a.a(this) : 0.0f;
        float b2 = cVar.b != null ? cVar.b.b(this) : 0.0f;
        float c = cVar.c.c(this);
        float f = a2 - c;
        float f2 = b2 - c;
        float f3 = a2 + c;
        float f4 = b2 + c;
        if (cVar.j == null) {
            float f5 = 2.0f * c;
            cVar.j = new f.a(f, f2, f5, f5);
        }
        float f6 = 0.5522848f * c;
        Path path = new Path();
        path.moveTo(f3, b2);
        float f7 = b2 + f6;
        float f8 = a2 + f6;
        path.cubicTo(f3, f7, f8, f4, a2, f4);
        float f9 = a2 - f6;
        path.cubicTo(f9, f4, f, f7, f, b2);
        float f10 = b2 - f6;
        path.cubicTo(f, f10, f9, f2, a2, f2);
        path.cubicTo(f8, f2, f3, f10, f3, b2);
        path.close();
        return path;
    }

    private Path b(f.h hVar) {
        float a2 = hVar.a != null ? hVar.a.a(this) : 0.0f;
        float b2 = hVar.b != null ? hVar.b.b(this) : 0.0f;
        float a3 = hVar.c.a(this);
        float b3 = hVar.d.b(this);
        float f = a2 - a3;
        float f2 = b2 - b3;
        float f3 = a2 + a3;
        float f4 = b2 + b3;
        if (hVar.j == null) {
            hVar.j = new f.a(f, f2, a3 * 2.0f, 2.0f * b3);
        }
        float f5 = a3 * 0.5522848f;
        float f6 = 0.5522848f * b3;
        Path path = new Path();
        path.moveTo(a2, f2);
        float f7 = a2 + f5;
        float f8 = b2 - f6;
        path.cubicTo(f7, f2, f3, f8, f3, b2);
        float f9 = f6 + b2;
        path.cubicTo(f3, f9, f7, f4, a2, f4);
        float f10 = a2 - f5;
        path.cubicTo(f10, f4, f, f9, f, b2);
        path.cubicTo(f, f8, f10, f2, a2, f2);
        path.close();
        return path;
    }

    private Path b(f.w wVar) {
        Path path = new Path();
        path.moveTo(wVar.a[0], wVar.a[1]);
        for (int i = 2; i < wVar.a.length; i += 2) {
            path.lineTo(wVar.a[i], wVar.a[i + 1]);
        }
        if (ZeusTransformUtils.instanceOf(wVar, f.x.class)) {
            path.close();
        }
        if (wVar.j == null) {
            wVar.j = b(path);
        }
        return path;
    }

    private void a(f.af afVar, Path path, f.v vVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z = vVar.a != null && vVar.a.booleanValue();
        if (vVar.h != null) {
            a(vVar, vVar.h);
        }
        if (z) {
            f = vVar.d != null ? vVar.d.a(this) : 0.0f;
            f3 = vVar.e != null ? vVar.e.b(this) : 0.0f;
            f4 = vVar.f != null ? vVar.f.a(this) : 0.0f;
            f2 = vVar.g != null ? vVar.g.b(this) : 0.0f;
        } else {
            float a2 = vVar.d != null ? vVar.d.a(this, 1.0f) : 0.0f;
            float a3 = vVar.e != null ? vVar.e.a(this, 1.0f) : 0.0f;
            float a4 = vVar.f != null ? vVar.f.a(this, 1.0f) : 0.0f;
            float a5 = vVar.g != null ? vVar.g.a(this, 1.0f) : 0.0f;
            f = (a2 * afVar.j.c) + afVar.j.a;
            float f6 = (a3 * afVar.j.d) + afVar.j.b;
            float f7 = a4 * afVar.j.c;
            f2 = a5 * afVar.j.d;
            f3 = f6;
            f4 = f7;
        }
        if (f4 == 0.0f || f2 == 0.0f) {
            return;
        }
        d dVar = vVar.q != null ? vVar.q : d.c;
        g();
        this.a.clipPath(path);
        b bVar = new b();
        a(bVar, f.ab.a());
        bVar.a.o = false;
        this.g = a(vVar, bVar);
        f.a aVar = afVar.j;
        if (vVar.c != null) {
            this.a.concat(vVar.c);
            Matrix matrix = new Matrix();
            if (vVar.c.invert(matrix)) {
                float[] fArr = {afVar.j.a, afVar.j.b, afVar.j.a(), afVar.j.b, afVar.j.a(), afVar.j.b(), afVar.j.a, afVar.j.b()};
                matrix.mapPoints(fArr);
                RectF rectF = new RectF(fArr[0], fArr[1], fArr[0], fArr[1]);
                for (int i = 2; i <= 6; i += 2) {
                    if (fArr[i] < rectF.left) {
                        rectF.left = fArr[i];
                    }
                    if (fArr[i] > rectF.right) {
                        rectF.right = fArr[i];
                    }
                    int i2 = i + 1;
                    if (fArr[i2] < rectF.top) {
                        rectF.top = fArr[i2];
                    }
                    if (fArr[i2] > rectF.bottom) {
                        rectF.bottom = fArr[i2];
                    }
                }
                aVar = new f.a(rectF.left, rectF.top, rectF.right - rectF.left, rectF.bottom - rectF.top);
            }
        }
        float floor = f + (((float) Math.floor((aVar.a - f) / f4)) * f4);
        float a6 = aVar.a();
        float b2 = aVar.b();
        f.a aVar2 = new f.a(0.0f, 0.0f, f4, f2);
        boolean j = j();
        for (float floor2 = f3 + (((float) Math.floor((aVar.b - f3) / f2)) * f2); floor2 < b2; floor2 += f2) {
            float f8 = floor;
            while (f8 < a6) {
                aVar2.a = f8;
                aVar2.b = floor2;
                g();
                if (this.g.a.o.booleanValue()) {
                    f5 = floor;
                } else {
                    f5 = floor;
                    a(aVar2.a, aVar2.b, aVar2.c, aVar2.d);
                }
                if (vVar.r != null) {
                    this.a.concat(a(aVar2, vVar.r, dVar));
                } else {
                    boolean z2 = vVar.b == null || vVar.b.booleanValue();
                    this.a.translate(f8, floor2);
                    if (!z2) {
                        this.a.scale(afVar.j.c, afVar.j.d);
                    }
                }
                Iterator<f.ai> it = vVar.i.iterator();
                while (it.hasNext()) {
                    a((f.ai) ZeusTransformUtils.preCheckCast(it.next(), f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                h();
                f8 += f4;
                floor = f5;
            }
        }
        if (j) {
            b((f.af) vVar);
        }
        h();
    }

    private void a(f.v vVar, String str) {
        f.ai b2 = vVar.o.b(str);
        if (b2 == null) {
            a("Pattern reference '%s' not found", str);
            return;
        }
        if (!ZeusTransformUtils.instanceOf(b2, f.v.class)) {
            b("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (b2 == vVar) {
            b("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        f.v vVar2 = (f.v) ZeusTransformUtils.preCheckCast(b2, f.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (vVar.a == null) {
            vVar.a = vVar2.a;
        }
        if (vVar.b == null) {
            vVar.b = vVar2.b;
        }
        if (vVar.c == null) {
            vVar.c = vVar2.c;
        }
        if (vVar.d == null) {
            vVar.d = vVar2.d;
        }
        if (vVar.e == null) {
            vVar.e = vVar2.e;
        }
        if (vVar.f == null) {
            vVar.f = vVar2.f;
        }
        if (vVar.g == null) {
            vVar.g = vVar2.g;
        }
        if (vVar.i.isEmpty()) {
            vVar.i = vVar2.i;
        }
        if (vVar.r == null) {
            vVar.r = vVar2.r;
        }
        if (vVar.q == null) {
            vVar.q = vVar2.q;
        }
        if (vVar2.h != null) {
            a(vVar, vVar2.h);
        }
    }
}
