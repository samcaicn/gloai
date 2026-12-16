package n.a.a.f;

import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.zip.CRC32;
import n.a.a.c.h;
import n.a.a.d.f;
import n.a.a.d.g;
import n.a.a.d.l;
import n.a.a.g.e;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: UnzipEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c {
    public l a;
    public f b;
    public int c = 0;
    public g d;
    public n.a.a.b.c e;

    /* renamed from: f, reason: collision with root package name */
    public CRC32 f211f;

    public c(l lVar, f fVar) {
        if (lVar != null && fVar != null) {
            this.a = lVar;
            this.b = fVar;
            this.f211f = new CRC32();
            return;
        }
        throw new ZipException("Invalid parameters passed to StoreUnzip. One or more of the parameters were null");
    }

    public final int a(n.a.a.d.a aVar) {
        if (aVar != null) {
            int a = aVar.a();
            if (a == 1) {
                return 8;
            }
            if (a == 2) {
                return 12;
            }
            if (a == 3) {
                return 16;
            }
            throw new ZipException("unable to determine salt length: invalid aes key strength");
        }
        throw new ZipException("unable to determine salt length: AESExtraDataRecord is null");
    }

    public void b() {
        f fVar = this.b;
        if (fVar != null) {
            if (fVar.g() != 99) {
                if ((this.f211f.getValue() & 4294967295L) != this.b.d()) {
                    StringBuffer stringBuffer = new StringBuffer("invalid CRC for file: ");
                    stringBuffer.append(this.b.k());
                    String stringBuffer2 = stringBuffer.toString();
                    if (this.d.q() && this.d.e() == 0) {
                        StringBuffer stringBuffer3 = new StringBuffer(String.valueOf(stringBuffer2));
                        stringBuffer3.append(" - Wrong Password?");
                        stringBuffer2 = stringBuffer3.toString();
                    }
                    throw new ZipException(stringBuffer2);
                }
                return;
            }
            n.a.a.b.c cVar = this.e;
            if (cVar == null || !(cVar instanceof n.a.a.b.a)) {
                return;
            }
            byte[] c = ((n.a.a.b.a) cVar).c();
            byte[] f2 = ((n.a.a.b.a) this.e).f();
            byte[] bArr = new byte[10];
            if (f2 != null) {
                System.arraycopy(c, 0, bArr, 0, 10);
                if (Arrays.equals(bArr, f2)) {
                    return;
                }
                StringBuffer stringBuffer4 = new StringBuffer("invalid CRC (MAC) for file: ");
                stringBuffer4.append(this.b.k());
                throw new ZipException(stringBuffer4.toString());
            }
            StringBuffer stringBuffer5 = new StringBuffer("CRC (MAC) check failed for ");
            stringBuffer5.append(this.b.k());
            throw new ZipException(stringBuffer5.toString());
        }
    }

    public final boolean c() {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile d = d();
                if (d == null) {
                    d = new RandomAccessFile(new File(this.a.i()), "r");
                }
                g n2 = new n.a.a.a.a(d).n(this.b);
                this.d = n2;
                if (n2 != null) {
                    if (n2.c() != this.b.c()) {
                        if (d == null) {
                            return false;
                        }
                        try {
                            d.close();
                            return false;
                        } catch (IOException | Exception unused) {
                            return false;
                        }
                    }
                    if (d == null) {
                        return true;
                    }
                    try {
                        d.close();
                        return true;
                    } catch (IOException | Exception unused2) {
                        return true;
                    }
                }
                throw new ZipException("error reading local file header. Is this a valid zip file?");
            } catch (FileNotFoundException e) {
                throw new ZipException(e);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    randomAccessFile.close();
                } catch (IOException | Exception unused3) {
                }
            }
            throw th;
        }
    }

    public final RandomAccessFile d() {
        String stringBuffer;
        if (!this.a.j()) {
            return null;
        }
        int f2 = this.b.f();
        int i2 = f2 + 1;
        this.c = i2;
        String i3 = this.a.i();
        if (f2 == this.a.c().d()) {
            stringBuffer = this.a.i();
        } else if (f2 >= 9) {
            StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(i3.substring(0, i3.lastIndexOf(DefaultDnsRecordDecoder.ROOT))));
            stringBuffer2.append(".z");
            stringBuffer2.append(i2);
            stringBuffer = stringBuffer2.toString();
        } else {
            StringBuffer stringBuffer3 = new StringBuffer(String.valueOf(i3.substring(0, i3.lastIndexOf(DefaultDnsRecordDecoder.ROOT))));
            stringBuffer3.append(".z0");
            stringBuffer3.append(i2);
            stringBuffer = stringBuffer3.toString();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(stringBuffer, "r");
            if (this.c == 1) {
                randomAccessFile.read(new byte[4]);
                if (n.a.a.g.d.e(r0, 0) != 134695760) {
                    throw new ZipException("invalid first part split file signature");
                }
            }
            return randomAccessFile;
        } catch (FileNotFoundException e) {
            throw new ZipException(e);
        } catch (IOException e2) {
            throw new ZipException(e2);
        }
    }

    public final void e(InputStream inputStream, OutputStream outputStream) {
        if (inputStream != null) {
            try {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    if (e.v(e.getMessage()) && e.getMessage().indexOf(" - Wrong Password?") >= 0) {
                        throw new ZipException(e.getMessage());
                    }
                    return;
                }
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        }
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (IOException unused2) {
        }
    }

    public final RandomAccessFile f(String str) {
        l lVar = this.a;
        if (lVar != null && e.v(lVar.i())) {
            try {
                if (this.a.j()) {
                    return d();
                }
                return new RandomAccessFile(new File(this.a.i()), str);
            } catch (FileNotFoundException e) {
                throw new ZipException(e);
            } catch (Exception e2) {
                throw new ZipException(e2);
            }
        }
        throw new ZipException("input parameter is null in getFilePointer");
    }

    public final byte[] g(RandomAccessFile randomAccessFile) {
        try {
            byte[] bArr = new byte[2];
            randomAccessFile.read(bArr);
            return bArr;
        } catch (IOException e) {
            throw new ZipException(e);
        }
    }

    public final byte[] h(RandomAccessFile randomAccessFile) {
        if (this.d.a() == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[a(this.d.a())];
            randomAccessFile.seek(this.d.l());
            randomAccessFile.read(bArr);
            return bArr;
        } catch (IOException e) {
            throw new ZipException(e);
        }
    }

    public n.a.a.b.c i() {
        return this.e;
    }

    public f j() {
        return this.b;
    }

    public h k() {
        long j2;
        if (this.b != null) {
            RandomAccessFile randomAccessFile = null;
            try {
                RandomAccessFile f2 = f("r");
                if (c()) {
                    q(f2);
                    long b = this.d.b();
                    long l2 = this.d.l();
                    if (this.d.q()) {
                        if (this.d.e() == 99) {
                            if (this.e instanceof n.a.a.b.a) {
                                b -= (((n.a.a.b.a) r5).e() + ((n.a.a.b.a) this.e).d()) + 10;
                                j2 = ((n.a.a.b.a) this.e).e() + ((n.a.a.b.a) this.e).d();
                            } else {
                                StringBuffer stringBuffer = new StringBuffer("invalid decryptor when trying to calculate compressed size for AES encrypted file: ");
                                stringBuffer.append(this.b.k());
                                throw new ZipException(stringBuffer.toString());
                            }
                        } else if (this.d.e() == 0) {
                            j2 = 12;
                            b -= 12;
                        }
                        l2 += j2;
                    }
                    long j3 = b;
                    long j4 = l2;
                    int c = this.b.c();
                    if (this.b.g() == 99) {
                        if (this.b.a() != null) {
                            c = this.b.a().b();
                        } else {
                            StringBuffer stringBuffer2 = new StringBuffer("AESExtraDataRecord does not exist for AES encrypted file: ");
                            stringBuffer2.append(this.b.k());
                            throw new ZipException(stringBuffer2.toString());
                        }
                    }
                    f2.seek(j4);
                    if (c == 0) {
                        return new h(new n.a.a.c.f(f2, j4, j3, this));
                    }
                    if (c == 8) {
                        return new h(new n.a.a.c.e(f2, j4, j3, this));
                    }
                    throw new ZipException("compression type not supported");
                }
                throw new ZipException("local header and file header do not match");
            } catch (ZipException e) {
                if (0 != 0) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            } catch (Exception e2) {
                if (0 != 0) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw new ZipException(e2);
            }
        }
        throw new ZipException("file header is null, cannot get inputstream");
    }

    public g l() {
        return this.d;
    }

    public final String m(String str, String str2) {
        if (!e.v(str2)) {
            str2 = this.b.k();
        }
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(str));
        stringBuffer.append(System.getProperty("file.separator"));
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public final FileOutputStream n(String str, String str2) {
        if (e.v(str)) {
            try {
                File file = new File(m(str, str2));
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                if (file.exists()) {
                    file.delete();
                }
                return new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("invalid output path");
    }

    public final byte[] o(RandomAccessFile randomAccessFile) {
        try {
            byte[] bArr = new byte[12];
            randomAccessFile.seek(this.d.l());
            randomAccessFile.read(bArr, 0, 12);
            return bArr;
        } catch (IOException e) {
            throw new ZipException(e);
        } catch (Exception e2) {
            throw new ZipException(e2);
        }
    }

    public l p() {
        return this.a;
    }

    public final void q(RandomAccessFile randomAccessFile) {
        if (this.d != null) {
            try {
                r(randomAccessFile);
                return;
            } catch (Exception e) {
                throw new ZipException(e);
            } catch (ZipException e2) {
                throw e2;
            }
        }
        throw new ZipException("local file header is null, cannot initialize input stream");
    }

    public final void r(RandomAccessFile randomAccessFile) {
        g gVar = this.d;
        if (gVar != null) {
            if (gVar.q()) {
                if (this.d.e() == 0) {
                    this.e = new n.a.a.b.f(this.b, o(randomAccessFile));
                    return;
                } else {
                    if (this.d.e() == 99) {
                        this.e = new n.a.a.b.a(this.d, h(randomAccessFile), g(randomAccessFile));
                        return;
                    }
                    throw new ZipException("unsupported encryption method");
                }
            }
            return;
        }
        throw new ZipException("local file header is null, cannot init decrypter");
    }

    public RandomAccessFile s() {
        String stringBuffer;
        String i2 = this.a.i();
        if (this.c == this.a.c().d()) {
            stringBuffer = this.a.i();
        } else if (this.c >= 9) {
            StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(i2.substring(0, i2.lastIndexOf(DefaultDnsRecordDecoder.ROOT))));
            stringBuffer2.append(".z");
            stringBuffer2.append(this.c + 1);
            stringBuffer = stringBuffer2.toString();
        } else {
            StringBuffer stringBuffer3 = new StringBuffer(String.valueOf(i2.substring(0, i2.lastIndexOf(DefaultDnsRecordDecoder.ROOT))));
            stringBuffer3.append(".z0");
            stringBuffer3.append(this.c + 1);
            stringBuffer = stringBuffer3.toString();
        }
        this.c++;
        try {
            if (e.b(stringBuffer)) {
                return new RandomAccessFile(stringBuffer, "r");
            }
            StringBuffer stringBuffer4 = new StringBuffer("zip split file does not exist: ");
            stringBuffer4.append(stringBuffer);
            throw new IOException(stringBuffer4.toString());
        } catch (ZipException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [n.a.a.f.c] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void t(n.a.a.e.a aVar, String str, String str2, n.a.a.d.h hVar) {
        byte[] bArr;
        h k2;
        if (this.a != null && this.b != null && e.v(str)) {
            h hVar2 = null;
            try {
                try {
                    bArr = new byte[4096];
                    k2 = k();
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    FileOutputStream n2 = n(str, str2);
                    do {
                        int read = k2.read(bArr);
                        if (read == -1) {
                            e(k2, n2);
                            d.a(this.b, new File(m(str, str2)), hVar);
                            e(k2, n2);
                            return;
                        }
                        n2.write(bArr, 0, read);
                        aVar.m(read);
                    } while (!aVar.f());
                    aVar.j(3);
                    aVar.k(0);
                    e(k2, n2);
                } catch (IOException e) {
                    e = e;
                    throw new ZipException(e);
                } catch (Exception e2) {
                    e = e2;
                    throw new ZipException(e);
                } catch (Throwable th2) {
                    th = th2;
                    str = 0;
                    hVar2 = k2;
                    e(hVar2, str);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            } catch (Throwable th3) {
                th = th3;
                str = 0;
            }
        } else {
            throw new ZipException("Invalid parameters passed during unzipping file. One or more of the parameters were null");
        }
    }

    public void u(int i2) {
        this.f211f.update(i2);
    }

    public void v(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            this.f211f.update(bArr, i2, i3);
        }
    }
}
