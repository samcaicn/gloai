package n.a.a.a;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import n.a.a.c.g;
import n.a.a.d.f;
import n.a.a.d.i;
import n.a.a.d.j;
import n.a.a.d.l;
import n.a.a.g.d;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: HeaderWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public final byte[] a(List list) {
        if (list != null) {
            if (list.size() <= 0) {
                return null;
            }
            byte[] bArr = new byte[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                bArr[i2] = Byte.parseByte((String) list.get(i2));
            }
            return bArr;
        }
        throw new ZipException("input byte array list is null, cannot conver to byte array");
    }

    public final void b(byte[] bArr, List list) {
        if (list != null && bArr != null) {
            for (byte b : bArr) {
                list.add(Byte.toString(b));
            }
            return;
        }
        throw new ZipException("one of the input parameters is null, cannot copy byte array to array list");
    }

    public final int c(ArrayList arrayList, int i2) {
        if (arrayList != null) {
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (((f) arrayList.get(i4)).f() == i2) {
                    i3++;
                }
            }
            return i3;
        }
        throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
    }

    public void d(l lVar, OutputStream outputStream) {
        if (lVar != null && outputStream != null) {
            try {
                e(lVar, outputStream);
                long f2 = lVar.c().f();
                ArrayList arrayList = new ArrayList();
                int f3 = f(lVar, outputStream, arrayList);
                if (lVar.k()) {
                    if (lVar.h() == null) {
                        lVar.s(new j());
                    }
                    if (lVar.g() == null) {
                        lVar.r(new i());
                    }
                    lVar.g().e(f3 + f2);
                    if (outputStream instanceof g) {
                        lVar.g().d(((g) outputStream).c());
                        lVar.g().g(((g) outputStream).c() + 1);
                    } else {
                        lVar.g().d(0);
                        lVar.g().g(1);
                    }
                    l(lVar, outputStream, f3, f2, arrayList);
                    k(lVar, outputStream, arrayList);
                }
                g(lVar, outputStream, f3, f2, arrayList);
                m(lVar, outputStream, a(arrayList));
                return;
            } catch (ZipException e) {
                throw e;
            } catch (Exception e2) {
                throw new ZipException(e2);
            }
        }
        throw new ZipException("input parameters is null, cannot finalize zip file");
    }

    public final void e(l lVar, OutputStream outputStream) {
        int i2 = 0;
        try {
            if (outputStream instanceof g) {
                lVar.c().o(((g) outputStream).d());
                i2 = ((g) outputStream).c();
            }
            if (lVar.k()) {
                if (lVar.h() == null) {
                    lVar.s(new j());
                }
                if (lVar.g() == null) {
                    lVar.r(new i());
                }
                lVar.g().d(i2);
                lVar.g().g(i2 + 1);
            }
            lVar.c().m(i2);
            lVar.c().n(i2);
        } catch (IOException e) {
            throw new ZipException(e);
        }
    }

    public final int f(l lVar, OutputStream outputStream, List list) {
        if (lVar != null && outputStream != null) {
            if (lVar.b() == null || lVar.b().a() == null || lVar.b().a().size() <= 0) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < lVar.b().a().size(); i3++) {
                i2 += i(lVar, (f) lVar.b().a().get(i3), outputStream, list);
            }
            return i2;
        }
        throw new ZipException("input parameters is null, cannot write central directory");
    }

    public final void g(l lVar, OutputStream outputStream, int i2, long j2, List list) {
        if (lVar != null && outputStream != null) {
            try {
                byte[] bArr = new byte[2];
                byte[] bArr2 = new byte[4];
                byte[] bArr3 = new byte[8];
                d.j(bArr2, 0, (int) lVar.c().g());
                b(bArr2, list);
                d.l(bArr, 0, (short) lVar.c().d());
                b(bArr, list);
                d.l(bArr, 0, (short) lVar.c().e());
                b(bArr, list);
                if (lVar.b() != null && lVar.b().a() != null) {
                    int size = lVar.b().a().size();
                    d.l(bArr, 0, (short) (lVar.j() ? c(lVar.b().a(), lVar.c().d()) : size));
                    b(bArr, list);
                    d.l(bArr, 0, (short) size);
                    b(bArr, list);
                    d.j(bArr2, 0, i2);
                    b(bArr2, list);
                    if (j2 > 4294967295L) {
                        d.k(bArr3, 0, 4294967295L);
                        System.arraycopy(bArr3, 0, bArr2, 0, 4);
                        b(bArr2, list);
                    } else {
                        d.k(bArr3, 0, j2);
                        System.arraycopy(bArr3, 0, bArr2, 0, 4);
                        b(bArr2, list);
                    }
                    int c = lVar.c().a() != null ? lVar.c().c() : 0;
                    d.l(bArr, 0, (short) c);
                    b(bArr, list);
                    if (c > 0) {
                        b(lVar.c().b(), list);
                        return;
                    }
                    return;
                }
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            } catch (Exception e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("zip model or output stream is null, cannot write end of central directory record");
    }

    public int h(n.a.a.d.g gVar, OutputStream outputStream) {
        if (gVar != null && outputStream != null) {
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[4];
            d.j(bArr, 0, 134695760);
            b(bArr, arrayList);
            d.j(bArr, 0, (int) gVar.d());
            b(bArr, arrayList);
            long b = gVar.b();
            if (b >= 2147483647L) {
                b = 2147483647L;
            }
            d.j(bArr, 0, (int) b);
            b(bArr, arrayList);
            long o2 = gVar.o();
            d.j(bArr, 0, (int) (o2 < 2147483647L ? o2 : 2147483647L));
            b(bArr, arrayList);
            byte[] a = a(arrayList);
            outputStream.write(a);
            return a.length;
        }
        throw new ZipException("input parameters is null, cannot write extended local header");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d3, code lost:
    
        r4 = 20;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b7 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00df A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ff A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0119 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018e A[Catch: Exception -> 0x01d9, TRY_LEAVE, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0157 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0163 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017c A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0107 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7 A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf A[Catch: Exception -> 0x01d9, TryCatch #0 {Exception -> 0x01d9, blocks: (B:6:0x0009, B:8:0x006c, B:11:0x0079, B:12:0x00a2, B:14:0x00b7, B:19:0x00d9, B:21:0x00df, B:22:0x00e1, B:24:0x00ff, B:25:0x010a, B:27:0x0119, B:28:0x013d, B:31:0x0188, B:33:0x018e, B:39:0x0142, B:43:0x0157, B:44:0x0159, B:46:0x0163, B:48:0x017c, B:50:0x012a, B:51:0x0107, B:55:0x00d7, B:56:0x00bf, B:57:0x0095), top: B:5:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(n.a.a.d.l r19, n.a.a.d.f r20, java.io.OutputStream r21, java.util.List r22) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.a.a.a.b.i(n.a.a.d.l, n.a.a.d.f, java.io.OutputStream, java.util.List):int");
    }

    public int j(l lVar, n.a.a.d.g gVar, OutputStream outputStream) {
        boolean z;
        if (gVar != null) {
            try {
                ArrayList arrayList = new ArrayList();
                byte[] bArr = new byte[2];
                byte[] bArr2 = new byte[4];
                byte[] bArr3 = new byte[8];
                byte[] bArr4 = new byte[8];
                d.j(bArr2, 0, gVar.n());
                b(bArr2, arrayList);
                d.l(bArr, 0, (short) gVar.p());
                b(bArr, arrayList);
                b(gVar.j(), arrayList);
                d.l(bArr, 0, (short) gVar.c());
                b(bArr, arrayList);
                d.j(bArr2, 0, gVar.k());
                b(bArr2, arrayList);
                d.j(bArr2, 0, (int) gVar.d());
                b(bArr2, arrayList);
                if (gVar.o() + 50 >= 4294967295L) {
                    d.k(bArr3, 0, 4294967295L);
                    System.arraycopy(bArr3, 0, bArr2, 0, 4);
                    b(bArr2, arrayList);
                    b(bArr2, arrayList);
                    lVar.t(true);
                    gVar.M(true);
                    z = true;
                } else {
                    d.k(bArr3, 0, gVar.b());
                    System.arraycopy(bArr3, 0, bArr2, 0, 4);
                    b(bArr2, arrayList);
                    d.k(bArr3, 0, gVar.o());
                    System.arraycopy(bArr3, 0, bArr2, 0, 4);
                    b(bArr2, arrayList);
                    gVar.M(false);
                    z = false;
                }
                d.l(bArr, 0, (short) gVar.i());
                b(bArr, arrayList);
                int i2 = z ? 20 : 0;
                if (gVar.a() != null) {
                    i2 += 11;
                }
                d.l(bArr, 0, (short) i2);
                b(bArr, arrayList);
                if (e.v(lVar.d())) {
                    byte[] bytes = gVar.h().getBytes(lVar.d());
                    b(bytes, arrayList);
                    int length = bytes.length;
                } else {
                    b(e.e(gVar.h()), arrayList);
                    e.k(gVar.h());
                }
                if (z) {
                    d.l(bArr, 0, (short) 1);
                    b(bArr, arrayList);
                    d.l(bArr, 0, (short) 16);
                    b(bArr, arrayList);
                    d.k(bArr3, 0, gVar.o());
                    b(bArr3, arrayList);
                    b(bArr4, arrayList);
                }
                if (gVar.a() != null) {
                    n.a.a.d.a a = gVar.a();
                    d.l(bArr, 0, (short) a.d());
                    b(bArr, arrayList);
                    d.l(bArr, 0, (short) a.c());
                    b(bArr, arrayList);
                    d.l(bArr, 0, (short) a.f());
                    b(bArr, arrayList);
                    b(a.e().getBytes(), arrayList);
                    b(new byte[]{(byte) a.a()}, arrayList);
                    d.l(bArr, 0, (short) a.b());
                    b(bArr, arrayList);
                }
                byte[] a2 = a(arrayList);
                outputStream.write(a2);
                return a2.length;
            } catch (ZipException e) {
                throw e;
            } catch (Exception e2) {
                throw new ZipException(e2);
            }
        }
        throw new ZipException("input parameters are null, cannot write local file header");
    }

    public final void k(l lVar, OutputStream outputStream, List list) {
        if (lVar != null && outputStream != null) {
            try {
                byte[] bArr = new byte[4];
                byte[] bArr2 = new byte[8];
                d.j(bArr, 0, 117853008);
                b(bArr, list);
                d.j(bArr, 0, lVar.g().a());
                b(bArr, list);
                d.k(bArr2, 0, lVar.g().b());
                b(bArr2, list);
                d.j(bArr, 0, lVar.g().c());
                b(bArr, list);
                return;
            } catch (Exception e) {
                throw new ZipException(e);
            } catch (ZipException e2) {
                throw e2;
            }
        }
        throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory locator");
    }

    public final void l(l lVar, OutputStream outputStream, int i2, long j2, List list) {
        int i3;
        if (lVar != null && outputStream != null) {
            try {
                byte[] bArr = new byte[2];
                byte[] bArr2 = new byte[2];
                byte[] bArr3 = new byte[4];
                byte[] bArr4 = new byte[8];
                d.j(bArr3, 0, 101075792);
                b(bArr3, list);
                d.k(bArr4, 0, 44L);
                b(bArr4, list);
                if (lVar.b() != null && lVar.b().a() != null && lVar.b().a().size() > 0) {
                    d.l(bArr, 0, (short) ((f) lVar.b().a().get(0)).s());
                    b(bArr, list);
                    d.l(bArr, 0, (short) ((f) lVar.b().a().get(0)).t());
                    b(bArr, list);
                } else {
                    b(bArr2, list);
                    b(bArr2, list);
                }
                d.j(bArr3, 0, lVar.c().d());
                b(bArr3, list);
                d.j(bArr3, 0, lVar.c().e());
                b(bArr3, list);
                if (lVar.b() != null && lVar.b().a() != null) {
                    int size = lVar.b().a().size();
                    if (lVar.j()) {
                        c(lVar.b().a(), lVar.c().d());
                        i3 = 0;
                    } else {
                        i3 = size;
                    }
                    d.k(bArr4, 0, i3);
                    b(bArr4, list);
                    d.k(bArr4, 0, size);
                    b(bArr4, list);
                    d.k(bArr4, 0, i2);
                    b(bArr4, list);
                    d.k(bArr4, 0, j2);
                    b(bArr4, list);
                    return;
                }
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            } catch (ZipException e) {
                throw e;
            } catch (Exception e2) {
                throw new ZipException(e2);
            }
        }
        throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory record");
    }

    public final void m(l lVar, OutputStream outputStream, byte[] bArr) {
        if (bArr != null) {
            try {
                if ((outputStream instanceof g) && ((g) outputStream).a(bArr.length)) {
                    d(lVar, outputStream);
                    return;
                } else {
                    outputStream.write(bArr);
                    return;
                }
            } catch (IOException e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("invalid buff to write as zip headers");
    }
}
