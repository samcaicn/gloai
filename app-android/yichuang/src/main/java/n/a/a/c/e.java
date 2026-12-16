package n.a.a.c;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Objects;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import jxl.biff.BaseCompoundFile;

/* compiled from: InflaterInputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e extends f {

    /* renamed from: k, reason: collision with root package name */
    public Inflater f151k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f152l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f153m;

    /* renamed from: n, reason: collision with root package name */
    public n.a.a.f.c f154n;

    /* renamed from: o, reason: collision with root package name */
    public long f155o;

    /* renamed from: p, reason: collision with root package name */
    public long f156p;

    public e(RandomAccessFile randomAccessFile, long j2, long j3, n.a.a.f.c cVar) {
        super(randomAccessFile, j2, j3, cVar);
        this.f153m = new byte[1];
        this.f151k = new Inflater(true);
        this.f152l = new byte[4096];
        this.f154n = cVar;
        this.f155o = 0L;
        this.f156p = cVar.j().r();
    }

    @Override // n.a.a.c.f, n.a.a.c.a
    public n.a.a.f.c a() {
        return super.a();
    }

    @Override // n.a.a.c.f, n.a.a.c.a, java.io.InputStream
    public int available() {
        return !this.f151k.finished() ? 1 : 0;
    }

    @Override // n.a.a.c.f, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f151k.end();
        super.close();
    }

    public final void d() {
        byte[] bArr = this.f152l;
        int read = super.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f151k.setInput(this.f152l, 0, read);
            return;
        }
        throw new EOFException("Unexpected end of ZLIB input stream");
    }

    @Override // n.a.a.c.f, n.a.a.c.a, java.io.InputStream
    public int read() {
        if (read(this.f153m, 0, 1) == -1) {
            return -1;
        }
        return this.f153m[0] & 255;
    }

    @Override // n.a.a.c.f, java.io.InputStream
    public long skip(long j2) {
        if (j2 >= 0) {
            int min = (int) Math.min(j2, 2147483647L);
            byte[] bArr = new byte[BaseCompoundFile.BIG_BLOCK_SIZE];
            int i2 = 0;
            while (i2 < min) {
                int i3 = min - i2;
                if (i3 > 512) {
                    i3 = BaseCompoundFile.BIG_BLOCK_SIZE;
                }
                int read = read(bArr, 0, i3);
                if (read == -1) {
                    break;
                }
                i2 += read;
            }
            return i2;
        }
        throw new IllegalArgumentException("negative skip length");
    }

    @Override // n.a.a.c.f, java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "input buffer is null");
        return read(bArr, 0, bArr.length);
    }

    @Override // n.a.a.c.f, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "input buffer is null");
        if (i2 < 0 || i3 < 0 || i3 > bArr.length - i2) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == 0) {
            return 0;
        }
        try {
            if (this.f155o >= this.f156p) {
                return -1;
            }
            while (true) {
                int inflate = this.f151k.inflate(bArr, i2, i3);
                if (inflate != 0) {
                    this.f155o += inflate;
                    return inflate;
                }
                if (this.f151k.finished() || this.f151k.needsDictionary()) {
                    break;
                }
                if (this.f151k.needsInput()) {
                    d();
                }
            }
            return -1;
        } catch (DataFormatException e) {
            String message = e.getMessage() != null ? e.getMessage() : "Invalid ZLIB data format";
            n.a.a.f.c cVar = this.f154n;
            if (cVar != null && cVar.l().q() && this.f154n.l().e() == 0) {
                StringBuffer stringBuffer = new StringBuffer(String.valueOf(message));
                stringBuffer.append(" - Wrong Password?");
                message = stringBuffer.toString();
            }
            throw new IOException(message);
        }
    }
}
