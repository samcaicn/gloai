package n.a.a.f;

import java.io.File;
import java.util.ArrayList;
import n.a.a.d.f;
import n.a.a.d.h;
import n.a.a.d.l;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: Unzip.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public l a;

    public b(l lVar) {
        if (lVar != null) {
            this.a = lVar;
            return;
        }
        throw new ZipException("ZipModel is null");
    }

    public final long b(ArrayList arrayList) {
        long b;
        if (arrayList != null) {
            long j2 = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                f fVar = (f) arrayList.get(i2);
                if (fVar.u() != null && fVar.u().d() > 0) {
                    b = fVar.u().a();
                } else {
                    b = fVar.b();
                }
                j2 += b;
            }
            return j2;
        }
        throw new ZipException("fileHeaders is null, cannot calculate total work");
    }

    public final void c(f fVar, String str, String str2) {
        if (fVar != null && e.v(str)) {
            String k2 = fVar.k();
            if (!e.v(str2)) {
                str2 = k2;
            }
            if (e.v(str2)) {
                StringBuffer stringBuffer = new StringBuffer(String.valueOf(str));
                stringBuffer.append(str2);
                try {
                    File file = new File(new File(stringBuffer.toString()).getParent());
                    if (file.exists()) {
                        return;
                    }
                    file.mkdirs();
                    return;
                } catch (Exception e) {
                    throw new ZipException(e);
                }
            }
            return;
        }
        throw new ZipException("Cannot check output directory structure...one of the parameters was null");
    }

    public void d(h hVar, String str, n.a.a.e.a aVar, boolean z) {
        n.a.a.d.b b = this.a.b();
        if (b != null && b.a() != null) {
            ArrayList a = b.a();
            aVar.h(1);
            aVar.l(b(a));
            aVar.k(1);
            if (z) {
                new a(this, "Zip4j", a, hVar, aVar, str).start();
                return;
            } else {
                e(a, hVar, aVar, str);
                return;
            }
        }
        throw new ZipException("invalid central directory in zipModel");
    }

    public final void e(ArrayList arrayList, h hVar, n.a.a.e.a aVar, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            f((f) arrayList.get(i2), str, hVar, null, aVar);
            if (aVar.f()) {
                aVar.j(3);
                aVar.k(0);
                return;
            }
        }
    }

    public final void f(f fVar, String str, h hVar, String str2, n.a.a.e.a aVar) {
        if (fVar != null) {
            try {
                aVar.i(fVar.k());
                String str3 = n.a.a.g.c.b;
                if (!str.endsWith(str3)) {
                    StringBuffer stringBuffer = new StringBuffer(String.valueOf(str));
                    stringBuffer.append(str3);
                    str = stringBuffer.toString();
                }
                if (fVar.v()) {
                    try {
                        String k2 = fVar.k();
                        if (e.v(k2)) {
                            StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(str));
                            stringBuffer2.append(k2);
                            File file = new File(stringBuffer2.toString());
                            if (file.exists()) {
                                return;
                            }
                            file.mkdirs();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        aVar.b(e);
                        throw new ZipException(e);
                    }
                }
                c(fVar, str, str2);
                try {
                    new c(this.a, fVar).t(aVar, str, str2, hVar);
                    return;
                } catch (Exception e2) {
                    aVar.b(e2);
                    throw new ZipException(e2);
                }
            } catch (Exception e3) {
                aVar.b(e3);
                throw new ZipException(e3);
            } catch (ZipException e4) {
                aVar.b(e4);
                throw e4;
            }
        }
        throw new ZipException("fileHeader is null");
    }
}
