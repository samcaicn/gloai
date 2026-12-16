package n.a.a.f;

import java.io.File;
import n.a.a.d.f;
import n.a.a.d.h;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: UnzipUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d {
    public static void a(f fVar, File file, h hVar) {
        if (fVar == null) {
            throw new ZipException("cannot set file properties: file header is null");
        }
        if (file != null) {
            if (!e.a(file)) {
                throw new ZipException("cannot set file properties: file doesnot exist");
            }
            if (hVar == null) {
                c(fVar, file);
                if (hVar == null) {
                    b(fVar, file, true, true, true, true);
                    return;
                } else {
                    hVar.a();
                    throw null;
                }
            }
            hVar.b();
            throw null;
        }
        throw new ZipException("cannot set file properties: output file is null");
    }

    public static void b(f fVar, File file, boolean z, boolean z2, boolean z3, boolean z4) {
        if (fVar != null) {
            byte[] h2 = fVar.h();
            if (h2 == null) {
                return;
            }
            byte b = h2[0];
            if (b == 1) {
                if (z) {
                    e.B(file);
                    return;
                }
                return;
            }
            if (b != 2) {
                if (b == 3) {
                    if (z) {
                        e.B(file);
                    }
                    if (z2) {
                        e.A(file);
                        return;
                    }
                    return;
                }
                if (b != 18) {
                    if (b == 38) {
                        if (z) {
                            e.B(file);
                        }
                        if (z2) {
                            e.A(file);
                        }
                        if (z4) {
                            e.C(file);
                            return;
                        }
                        return;
                    }
                    if (b != 48) {
                        if (b != 50) {
                            switch (b) {
                                case 32:
                                    break;
                                case 33:
                                    if (z3) {
                                        e.z(file);
                                    }
                                    if (z) {
                                        e.B(file);
                                        return;
                                    }
                                    return;
                                case 34:
                                    break;
                                case 35:
                                    if (z3) {
                                        e.z(file);
                                    }
                                    if (z) {
                                        e.B(file);
                                    }
                                    if (z2) {
                                        e.A(file);
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        }
                        if (z3) {
                            e.z(file);
                        }
                        if (z2) {
                            e.A(file);
                            return;
                        }
                        return;
                    }
                    if (z3) {
                        e.z(file);
                        return;
                    }
                    return;
                }
            }
            if (z2) {
                e.A(file);
                return;
            }
            return;
        }
        throw new ZipException("invalid file header. cannot set file attributes");
    }

    public static void c(f fVar, File file) {
        if (fVar.n() > 0 && file.exists()) {
            file.setLastModified(e.h(fVar.n()));
        }
    }
}
