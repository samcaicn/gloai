package n.a.a.a;

import java.io.File;
import n.a.a.d.f;
import n.a.a.d.h;
import n.a.a.d.l;
import n.a.a.d.m;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: ZipFile.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c {
    public String a;
    public int b;
    public l c;
    public n.a.a.e.a d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public String f115f;

    public c(String str) {
        this(new File(str));
    }

    public void a(File file, m mVar) {
        if (file == null) {
            throw new ZipException("input path is null, cannot add folder to zip file");
        }
        if (mVar != null) {
            b(file, mVar, true);
            return;
        }
        throw new ZipException("input parameters are null, cannot add folder to zip file");
    }

    public final void b(File file, m mVar, boolean z) {
        d();
        l lVar = this.c;
        if (lVar != null) {
            if (z && lVar.j()) {
                throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
            }
            new n.a.a.h.b(this.c).c(file, mVar, this.d, this.e);
            return;
        }
        throw new ZipException("internal error: zip model is null");
    }

    public void c(String str, m mVar) {
        if (e.v(str)) {
            a(new File(str), mVar);
            return;
        }
        throw new ZipException("input path is null or empty, cannot add folder to zip file");
    }

    public final void d() {
        if (this.c == null) {
            if (e.b(this.a)) {
                i();
            } else {
                e();
            }
        }
    }

    public final void e() {
        l lVar = new l();
        this.c = lVar;
        lVar.u(this.a);
        this.c.n(this.f115f);
    }

    public void f(String str) {
        g(str, null);
    }

    public void g(String str, h hVar) {
        if (e.v(str)) {
            if (e.d(str)) {
                if (this.c == null) {
                    i();
                }
                if (this.c != null) {
                    if (this.d.e() != 1) {
                        new n.a.a.f.b(this.c).d(hVar, str, this.d, this.e);
                        return;
                    }
                    throw new ZipException("invalid operation - Zip4j is in busy state");
                }
                throw new ZipException("Internal error occurred when extracting zip file");
            }
            throw new ZipException("invalid output path");
        }
        throw new ZipException("output path is null or invalid");
    }

    public n.a.a.e.a h() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            r5 = this;
            java.lang.String r0 = r5.a
            boolean r0 = n.a.a.g.e.b(r0)
            if (r0 == 0) goto L68
            java.lang.String r0 = r5.a
            boolean r0 = n.a.a.g.e.c(r0)
            if (r0 == 0) goto L60
            int r0 = r5.b
            r1 = 2
            if (r0 != r1) goto L58
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L47
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L47
            java.lang.String r3 = r5.a     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L47
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L47
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L42 java.io.FileNotFoundException -> L47
            n.a.a.d.l r0 = r5.c     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            if (r0 != 0) goto L3c
            n.a.a.a.a r0 = new n.a.a.a.a     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            r0.<init>(r1)     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            java.lang.String r2 = r5.f115f     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            n.a.a.d.l r0 = r0.c(r2)     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            r5.c = r0     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            if (r0 == 0) goto L3c
            java.lang.String r2 = r5.a     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
            r0.u(r2)     // Catch: java.io.FileNotFoundException -> L40 java.lang.Throwable -> L51
        L3c:
            r1.close()     // Catch: java.io.IOException -> L3f
        L3f:
            return
        L40:
            r0 = move-exception
            goto L4b
        L42:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L52
        L47:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L4b:
            net.lingala.zip4j.exception.ZipException r2 = new net.lingala.zip4j.exception.ZipException     // Catch: java.lang.Throwable -> L51
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L51
            throw r2     // Catch: java.lang.Throwable -> L51
        L51:
            r0 = move-exception
        L52:
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.io.IOException -> L57
        L57:
            throw r0
        L58:
            net.lingala.zip4j.exception.ZipException r0 = new net.lingala.zip4j.exception.ZipException
            java.lang.String r1 = "Invalid mode"
            r0.<init>(r1)
            throw r0
        L60:
            net.lingala.zip4j.exception.ZipException r0 = new net.lingala.zip4j.exception.ZipException
            java.lang.String r1 = "no read access for the input zip file"
            r0.<init>(r1)
            throw r0
        L68:
            net.lingala.zip4j.exception.ZipException r0 = new net.lingala.zip4j.exception.ZipException
            java.lang.String r1 = "zip file does not exist"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n.a.a.a.c.i():void");
    }

    public void j(String str) {
        if (e.v(str)) {
            if (e.w(str)) {
                this.f115f = str;
                return;
            } else {
                StringBuffer stringBuffer = new StringBuffer("unsupported charset: ");
                stringBuffer.append(str);
                throw new ZipException(stringBuffer.toString());
            }
        }
        throw new ZipException("null or empty charset name");
    }

    public void k(String str) {
        if (e.v(str)) {
            l(str.toCharArray());
            return;
        }
        throw null;
    }

    public void l(char[] cArr) {
        if (this.c == null) {
            i();
            if (this.c == null) {
                throw new ZipException("Zip Model is null");
            }
        }
        if (this.c.b() != null && this.c.b().a() != null) {
            for (int i2 = 0; i2 < this.c.b().a().size(); i2++) {
                if (this.c.b().a().get(i2) != null && ((f) this.c.b().a().get(i2)).w()) {
                    ((f) this.c.b().a().get(i2)).T(cArr);
                }
            }
            return;
        }
        throw new ZipException("invalid zip file");
    }

    public c(File file) {
        if (file != null) {
            this.a = file.getPath();
            this.b = 2;
            this.d = new n.a.a.e.a();
            this.e = false;
            return;
        }
        throw new ZipException("Input zip file parameter is not null", 1);
    }
}
