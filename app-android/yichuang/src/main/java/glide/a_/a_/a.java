package glide.a_.a_;

import android.opengl.GLES20;
import android.util.Log;
import com.lansosdk.box.LanSoEditor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.s;
import g.t;
import java.io.IOException;
import java.nio.Buffer;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public i f74885c;

    /* renamed from: d, reason: collision with root package name */
    public f f74886d;

    /* renamed from: a, reason: collision with root package name */
    public d f74883a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f74884b = -1;

    /* renamed from: e, reason: collision with root package name */
    public d f74887e = null;

    /* renamed from: f, reason: collision with root package name */
    public k f74888f = null;

    /* compiled from: CacheInterceptor.java */
    /* renamed from: glide.a_.a_.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class AnonymousClass1 implements s {

        /* renamed from: a, reason: collision with root package name */
        boolean f74889a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g.e f74890b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f74891c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ g.d f74892d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f74893e;

        AnonymousClass1(a aVar, g.e eVar, b bVar, g.d dVar) {
            g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
            this.f74893e = aVar;
            this.f74890b = eVar2;
            this.f74891c = bVar2;
            this.f74892d = dVar2;
        }

        @Override // g.s
        public long a(g.c cVar, long j2) throws IOException {
            try {
                long a2 = this.f74890b.a(cVar, j2);
                if (a2 != -1) {
                    cVar.a(this.f74892d.c(), cVar.b() - a2, a2);
                    this.f74892d.y();
                    return a2;
                }
                if (!this.f74889a) {
                    this.f74889a = true;
                    this.f74892d.close();
                }
                return -1L;
            } catch (IOException e2) {
                if (!this.f74889a) {
                    this.f74889a = true;
                    this.f74891c.b();
                }
                throw e2;
            }
        }

        @Override // g.s
        public t a() {
            return this.f74890b.a();
        }

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f74889a && !glide.a_.c_.a(this, 100, TimeUnit.MILLISECONDS)) {
                this.f74889a = true;
                this.f74891c.b();
            }
            this.f74890b.close();
        }
    }

    public final int a(boolean z, boolean z2, boolean z3, int i2, int i3, int i4, int i5) {
        if (i5 != -1) {
            try {
                if (this.f74885c == null) {
                    this.f74885c = new i(z, z2, z3);
                    this.f74883a = new d(i3, i4);
                }
                this.f74885c.f74970l = i5;
                this.f74883a.b();
                i iVar = this.f74885c;
                if (iVar != null) {
                    GLES20.glUseProgram(iVar.f74959a);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(iVar.f74960b, i2);
                    GLES20.glEnableVertexAttribArray(iVar.f74967i);
                    GLES20.glVertexAttribPointer(iVar.f74967i, iVar.f74964f, 5126, false, iVar.f74965g, (Buffer) iVar.f74961c);
                    GLES20.glEnableVertexAttribArray(iVar.f74968j);
                    GLES20.glVertexAttribPointer(iVar.f74968j, 2, 5126, false, iVar.f74966h, (Buffer) iVar.f74962d);
                    GLES20.glEnableVertexAttribArray(iVar.f74969k);
                    GLES20.glVertexAttribPointer(iVar.f74969k, 2, 5126, false, iVar.f74966h, (Buffer) iVar.f74963e);
                    GLES20.glActiveTexture(33987);
                    GLES20.glBindTexture(3553, iVar.f74970l);
                    GLES20.glUniform1i(iVar.f74971m, 3);
                    GLES20.glDrawArrays(5, 0, 4);
                    GLES20.glDisableVertexAttribArray(iVar.f74967i);
                    GLES20.glDisableVertexAttribArray(iVar.f74968j);
                    GLES20.glDisableVertexAttribArray(iVar.f74969k);
                    GLES20.glBindTexture(iVar.f74960b, 0);
                    GLES20.glUseProgram(0);
                }
                GLES20.glBindFramebuffer(36160, 0);
                return this.f74883a.f74911b[0];
            } catch (Exception e2) {
                Log.e(LanSoEditor.TAG, "drawWithFbo texture error. ", e2);
            }
        }
        return i2;
    }

    public void b() {
        d dVar = this.f74887e;
        if (dVar != null) {
            dVar.c();
            this.f74887e = null;
        }
        k kVar = this.f74888f;
        if (kVar != null) {
            kVar.c();
            this.f74888f = null;
        }
        i iVar = this.f74885c;
        if (iVar != null) {
            iVar.b();
            this.f74885c = null;
        }
        d dVar2 = this.f74883a;
        if (dVar2 != null) {
            dVar2.c();
            this.f74883a = null;
        }
        f fVar = this.f74886d;
        if (fVar != null) {
            fVar.d();
        }
        this.f74884b = -1;
    }

    public void c() {
        this.f74886d = new f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r1.f74913d == r19) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int d(boolean r13, int r14, float[] r15, boolean r16, boolean r17, int r18, int r19) {
        /*
            r12 = this;
            r9 = r12
            r0 = r14
            r8 = r18
            r10 = r19
            monitor-enter(r12)
            android.opengl.GLES20.glGetError()     // Catch: java.lang.Throwable -> L79
            glide.a_.a_.f r1 = r9.f74886d     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L77
            r2 = r13
            r3 = r16
            r4 = r17
            r5 = r14
            r6 = r18
            r7 = r19
            int r11 = r1.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L79
            r9.f74884b = r11     // Catch: java.lang.Throwable -> L79
            r1 = -1
            if (r11 == r1) goto L33
            r1 = r12
            r2 = r13
            r3 = r16
            r4 = r17
            r5 = r14
            r6 = r18
            r7 = r19
            r8 = r11
            int r0 = r1.a(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L79
            return r0
        L33:
            if (r13 == 0) goto L75
            glide.a_.a_.k r1 = r9.f74888f     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L43
            glide.a_.a_.d r1 = r9.f74887e     // Catch: java.lang.Throwable -> L79
            int r2 = r1.f74912c     // Catch: java.lang.Throwable -> L79
            if (r2 != r8) goto L43
            int r1 = r1.f74913d     // Catch: java.lang.Throwable -> L79
            if (r1 == r10) goto L5c
        L43:
            r12.b()     // Catch: java.lang.Throwable -> L79
            glide.a_.a_.d r1 = new glide.a_.a_.d     // Catch: java.lang.Throwable -> L79
            r1.<init>(r8, r10)     // Catch: java.lang.Throwable -> L79
            r9.f74887e = r1     // Catch: java.lang.Throwable -> L79
            glide.a_.a_.k r1 = new glide.a_.a_.k     // Catch: java.lang.Throwable -> L79
            r2 = r16
            r3 = r17
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L79
            r9.f74888f = r1     // Catch: java.lang.Throwable -> L79
            r2 = 1
            r1.b(r2)     // Catch: java.lang.Throwable -> L79
        L5c:
            glide.a_.a_.d r1 = r9.f74887e     // Catch: java.lang.Throwable -> L79
            r1.b()     // Catch: java.lang.Throwable -> L79
            glide.a_.a_.k r1 = r9.f74888f     // Catch: java.lang.Throwable -> L79
            r1.d(r14)     // Catch: java.lang.Throwable -> L79
            r0 = 36160(0x8d40, float:5.0671E-41)
            r1 = 0
            android.opengl.GLES20.glBindFramebuffer(r0, r1)     // Catch: java.lang.Throwable -> L79
            glide.a_.a_.d r0 = r9.f74887e     // Catch: java.lang.Throwable -> L79
            int[] r0 = r0.f74911b     // Catch: java.lang.Throwable -> L79
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L79
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L79
            return r0
        L75:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L79
            return r0
        L77:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L79
            return r0
        L79:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L79
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.a_.a.d(boolean, int, float[], boolean, boolean, int, int):int");
    }

    public void e() {
        f fVar = this.f74886d;
        if (fVar != null) {
            fVar.d();
            this.f74886d = null;
        }
        d dVar = this.f74887e;
        if (dVar != null) {
            dVar.c();
            this.f74887e = null;
        }
        k kVar = this.f74888f;
        if (kVar != null) {
            kVar.c();
            this.f74888f = null;
        }
        i iVar = this.f74885c;
        if (iVar != null) {
            iVar.b();
            this.f74885c = null;
        }
        d dVar2 = this.f74883a;
        if (dVar2 != null) {
            dVar2.c();
            this.f74883a = null;
        }
        this.f74884b = -1;
    }

    public void f(int i2, float f2) {
        f fVar = this.f74886d;
        if (fVar != null) {
            fVar.b(f2);
        }
    }
}
