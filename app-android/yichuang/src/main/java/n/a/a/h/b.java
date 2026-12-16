package n.a.a.h;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import n.a.a.d.d;
import n.a.a.d.f;
import n.a.a.d.l;
import n.a.a.d.m;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: ZipEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public l a;

    public b(l lVar) {
        if (lVar != null) {
            this.a = lVar;
            return;
        }
        throw new ZipException("zip model is null in ZipEngine constructor");
    }

    public void b(ArrayList arrayList, m mVar, n.a.a.e.a aVar, boolean z) {
        if (arrayList != null && mVar != null) {
            if (arrayList.size() > 0) {
                aVar.l(d(arrayList, mVar));
                aVar.h(0);
                aVar.k(1);
                aVar.j(1);
                if (z) {
                    new a(this, "Zip4j", arrayList, mVar, aVar).start();
                    return;
                } else {
                    g(arrayList, mVar, aVar);
                    return;
                }
            }
            throw new ZipException("no files to add");
        }
        throw new ZipException("one of the input parameters is null when adding files");
    }

    public void c(File file, m mVar, n.a.a.e.a aVar, boolean z) {
        String absolutePath;
        if (file != null && mVar != null) {
            if (e.b(file.getAbsolutePath())) {
                if (file.isDirectory()) {
                    if (e.c(file.getAbsolutePath())) {
                        if (mVar.m()) {
                            absolutePath = "";
                            if (file.getAbsolutePath() != null) {
                                if (file.getAbsoluteFile().getParentFile() != null) {
                                    absolutePath = file.getAbsoluteFile().getParentFile().getAbsolutePath();
                                }
                            } else if (file.getParentFile() != null) {
                                absolutePath = file.getParentFile().getAbsolutePath();
                            }
                        } else {
                            absolutePath = file.getAbsolutePath();
                        }
                        mVar.s(absolutePath);
                        ArrayList q2 = e.q(file, mVar.n());
                        if (mVar.m()) {
                            if (q2 == null) {
                                q2 = new ArrayList();
                            }
                            q2.add(file);
                        }
                        b(q2, mVar, aVar, z);
                        return;
                    }
                    StringBuffer stringBuffer = new StringBuffer("cannot read folder: ");
                    stringBuffer.append(file.getAbsolutePath());
                    throw new ZipException(stringBuffer.toString());
                }
                throw new ZipException("input file is not a folder, user addFileToZip method to add files");
            }
            throw new ZipException("input folder does not exist");
        }
        throw new ZipException("one of the input parameters is null, cannot add folder to zip");
    }

    public final long d(ArrayList arrayList, m mVar) {
        long o2;
        if (arrayList != null) {
            long j2 = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if ((arrayList.get(i2) instanceof File) && ((File) arrayList.get(i2)).exists()) {
                    if (mVar.l() && mVar.f() == 0) {
                        o2 = e.o((File) arrayList.get(i2)) * 2;
                    } else {
                        o2 = e.o((File) arrayList.get(i2));
                    }
                    j2 += o2;
                    if (this.a.b() != null && this.a.b().a() != null && this.a.b().a().size() > 0) {
                        f m2 = e.m(this.a, e.t(((File) arrayList.get(i2)).getAbsolutePath(), mVar.i(), mVar.e()));
                        if (m2 != null) {
                            j2 += e.o(new File(this.a.i())) - m2.b();
                        }
                    }
                }
            }
            return j2;
        }
        throw new ZipException("file list is null, cannot calculate total work");
    }

    public final void e(m mVar) {
        if (mVar != null) {
            if (mVar.d() != 0 && mVar.d() != 8) {
                throw new ZipException("unsupported compression type");
            }
            if (mVar.d() == 8 && mVar.c() < 0 && mVar.c() > 9) {
                throw new ZipException("invalid compression level. compression level dor deflate should be in the range of 0-9");
            }
            if (mVar.l()) {
                if (mVar.f() != 0 && mVar.f() != 99) {
                    throw new ZipException("unsupported encryption method");
                }
                if (mVar.h() == null || mVar.h().length <= 0) {
                    throw new ZipException("input password is empty or null");
                }
                return;
            }
            mVar.p(-1);
            mVar.u(-1);
            return;
        }
        throw new ZipException("cannot validate zip parameters");
    }

    public final d f() {
        d dVar = new d();
        dVar.p(101010256L);
        dVar.m(0);
        dVar.r(0);
        dVar.s(0);
        dVar.o(0L);
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(java.util.ArrayList r12, n.a.a.d.m r13, n.a.a.e.a r14) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.a.a.h.b.g(java.util.ArrayList, n.a.a.d.m, n.a.a.e.a):void");
    }

    public final RandomAccessFile h() {
        String i2 = this.a.i();
        if (e.v(i2)) {
            try {
                File file = new File(i2);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                return new RandomAccessFile(file, "rw");
            } catch (FileNotFoundException e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("invalid output path");
    }

    public final void i(ArrayList arrayList, m mVar, n.a.a.e.a aVar) {
        l lVar = this.a;
        if (lVar == null || lVar.b() == null || this.a.b().a() == null || this.a.b().a().size() <= 0) {
            return;
        }
        RandomAccessFile randomAccessFile = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                try {
                    f m2 = e.m(this.a, e.t(((File) arrayList.get(i2)).getAbsolutePath(), mVar.i(), mVar.e()));
                    if (m2 != null) {
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                            randomAccessFile = null;
                        }
                        n.a.a.g.a aVar2 = new n.a.a.g.a();
                        aVar.h(2);
                        HashMap c = aVar2.c(this.a, m2, aVar);
                        if (aVar.f()) {
                            aVar.j(3);
                            aVar.k(0);
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                    return;
                                } catch (IOException unused) {
                                    return;
                                }
                            }
                            return;
                        }
                        aVar.h(0);
                        if (randomAccessFile == null) {
                            randomAccessFile = h();
                            if (c != null && c.get("offsetCentralDir") != null) {
                                try {
                                    long parseLong = Long.parseLong((String) c.get("offsetCentralDir"));
                                    if (parseLong >= 0) {
                                        randomAccessFile.seek(parseLong);
                                    }
                                } catch (NumberFormatException unused2) {
                                    throw new ZipException("NumberFormatException while parsing offset central directory. Cannot update already existing file header");
                                } catch (Exception unused3) {
                                    throw new ZipException("Error while parsing offset central directory. Cannot update already existing file header");
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Throwable th) {
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                throw new ZipException(e);
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused5) {
            }
        }
    }
}
