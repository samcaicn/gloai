package n.a.a.c;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: SplitOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g extends OutputStream {
    public RandomAccessFile a;
    public long b;
    public File c;
    public File d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public long f162f;

    public g(File file) {
        this(file, -1L);
    }

    public long K() {
        return this.b;
    }

    public boolean L(int i2) {
        if (i2 >= 0) {
            long j2 = this.b;
            return j2 < 65536 || this.f162f + ((long) i2) <= j2;
        }
        throw new ZipException("negative buffersize for isBuffSizeFitForCurrSplitFile");
    }

    public final boolean M(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            int e = n.a.a.g.d.e(bArr, 0);
            long[] i2 = n.a.a.g.e.i();
            if (i2 != null && i2.length > 0) {
                for (int i3 = 0; i3 < i2.length; i3++) {
                    if (i2[i3] != 134695760 && i2[i3] == e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean N() {
        return this.b != -1;
    }

    public void O(long j2) {
        this.a.seek(j2);
    }

    public final void P() {
        File file;
        try {
            String u = n.a.a.g.e.u(this.d.getName());
            String absolutePath = this.c.getAbsolutePath();
            if (this.e < 9) {
                StringBuffer stringBuffer = new StringBuffer(String.valueOf(this.d.getParent()));
                stringBuffer.append(System.getProperty("file.separator"));
                stringBuffer.append(u);
                stringBuffer.append(".z0");
                stringBuffer.append(this.e + 1);
                file = new File(stringBuffer.toString());
            } else {
                StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(this.d.getParent()));
                stringBuffer2.append(System.getProperty("file.separator"));
                stringBuffer2.append(u);
                stringBuffer2.append(".z");
                stringBuffer2.append(this.e + 1);
                file = new File(stringBuffer2.toString());
            }
            this.a.close();
            if (!file.exists()) {
                if (this.c.renameTo(file)) {
                    this.c = new File(absolutePath);
                    this.a = new RandomAccessFile(this.c, "rw");
                    this.e++;
                    return;
                }
                throw new IOException("cannot rename newly created split file");
            }
            StringBuffer stringBuffer3 = new StringBuffer("split file: ");
            stringBuffer3.append(file.getName());
            stringBuffer3.append(" already exists in the current directory, cannot rename this file");
            throw new IOException(stringBuffer3.toString());
        } catch (ZipException e) {
            throw new IOException(e.getMessage());
        }
    }

    public boolean a(int i2) {
        if (i2 >= 0) {
            if (L(i2)) {
                return false;
            }
            try {
                P();
                this.f162f = 0L;
                return true;
            } catch (IOException e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("negative buffersize for checkBuffSizeAndStartNextSplitFile");
    }

    public int c() {
        return this.e;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        RandomAccessFile randomAccessFile = this.a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    public long d() {
        return this.a.getFilePointer();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        write(new byte[]{(byte) i2}, 0, 1);
    }

    public g(File file, long j2) {
        if (j2 >= 0 && j2 < 65536) {
            throw new ZipException("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.a = new RandomAccessFile(file, "rw");
        this.b = j2;
        this.d = file;
        this.c = file;
        this.e = 0;
        this.f162f = 0L;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        if (i3 <= 0) {
            return;
        }
        long j2 = this.b;
        if (j2 == -1) {
            this.a.write(bArr, i2, i3);
            this.f162f += i3;
            return;
        }
        if (j2 >= 65536) {
            long j3 = this.f162f;
            if (j3 >= j2) {
                P();
                this.a.write(bArr, i2, i3);
                this.f162f = i3;
                return;
            }
            long j4 = i3;
            if (j3 + j4 > j2) {
                if (M(bArr)) {
                    P();
                    this.a.write(bArr, i2, i3);
                    this.f162f = j4;
                    return;
                }
                this.a.write(bArr, i2, (int) (this.b - this.f162f));
                P();
                RandomAccessFile randomAccessFile = this.a;
                long j5 = this.b;
                long j6 = this.f162f;
                randomAccessFile.write(bArr, i2 + ((int) (j5 - j6)), (int) (j4 - (j5 - j6)));
                this.f162f = j4 - (this.b - this.f162f);
                return;
            }
            this.a.write(bArr, i2, i3);
            this.f162f += j4;
            return;
        }
        throw new IOException("split length less than minimum allowed split length of 65536 Bytes");
    }
}
