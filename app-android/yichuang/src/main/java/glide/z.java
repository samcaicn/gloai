package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealCall.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class z implements e {
    final x a;
    final glide.a_.c_.j b;
    final aa c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f1614d;

    /* renamed from: e, reason: collision with root package name */
    private p f1615e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1616f;

    private z(x xVar, aa aaVar, boolean z) {
        this.a = xVar;
        this.c = aaVar;
        this.f1614d = z;
        this.b = new glide.a_.c_.j(xVar, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z a(x xVar, aa aaVar, boolean z) {
        z zVar = new z(xVar, aaVar, z);
        zVar.f1615e = xVar.y().a(zVar);
        return zVar;
    }

    @Override // glide.e
    public aa a() {
        return this.c;
    }

    @Override // glide.e
    public ac b() throws IOException {
        synchronized (this) {
            if (this.f1616f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f1616f = true;
        }
        k();
        this.f1615e.callStart(this);
        try {
            try {
                this.a.t().a(this);
                ac j = j();
                if (j != null) {
                    return j;
                }
                throw new IOException("Canceled");
            } catch (IOException e2) {
                this.f1615e.callFailed(this, e2);
                throw e2;
            }
        } finally {
            this.a.t().b(this);
        }
    }

    private void k() {
        this.b.a(glide.a_.g.f.c().a("response.body().close()"));
    }

    @Override // glide.e
    public void a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        synchronized (this) {
            if (this.f1616f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f1616f = true;
        }
        k();
        this.f1615e.callStart(this);
        this.a.t().a(new a(this, fVar2));
    }

    @Override // glide.e
    public void c() {
        this.b.a();
    }

    @Override // glide.e
    public synchronized boolean d() {
        return this.f1616f;
    }

    @Override // glide.e
    public boolean e() {
        return this.b.b();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public z clone() {
        return a(this.a, this.c, this.f1614d);
    }

    public glide.a_.b_.g g() {
        return this.b.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class a extends glide.a_.b {
        final /* synthetic */ z a;
        private final f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar, f fVar) {
            super("OkHttp %s", zVar.i());
            f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
            this.a = zVar;
            this.c = fVar2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String a() {
            return this.a.c.a().f();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public z b() {
            return this.a;
        }

        @Override // glide.a_.b
        public void c() {
            Throwable th;
            IOException iOException;
            boolean z = true;
            try {
                ac j = this.a.j();
                try {
                    if (this.a.b.b()) {
                        this.c.onFailure(this.a, new IOException("Canceled"));
                    } else {
                        this.c.onResponse(this.a, j);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (ZeusTransformUtils.instanceOf(th, IOException.class)) {
                            iOException = (IOException) ZeusTransformUtils.preCheckCast(th, IOException.class, "com.byted.broadcast.lite");
                        } else {
                            iOException = new IOException(th);
                        }
                        if (!z) {
                            this.a.f1615e.callFailed(this.a, iOException);
                            this.c.onFailure(this.a, iOException);
                        } else {
                            glide.a_.g.f.c().a(4, "Callback failure for " + this.a.h(), iOException);
                        }
                    } finally {
                        this.a.a.t().b(this);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }
    }

    String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(e() ? "canceled " : "");
        sb.append(this.f1614d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(i());
        return sb.toString();
    }

    String i() {
        return this.c.a().l();
    }

    ac j() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.w());
        arrayList.add(this.b);
        arrayList.add(new glide.a_.c_.a(this.a.g()));
        arrayList.add(new glide.a_.a_.a(this.a.h()));
        arrayList.add(new glide.a_.b_.a(this.a));
        if (!this.f1614d) {
            arrayList.addAll(this.a.x());
        }
        arrayList.add(new glide.a_.c_.b(this.f1614d));
        return new glide.a_.c_.g(arrayList, null, null, null, 0, this.c, this, this.f1615e, this.a.a(), this.a.b(), this.a.c()).a(this.c);
    }
}
