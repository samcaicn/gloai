package f.k.a.q;

import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements f.k.a.a {
    public final a a;
    public File b;

    /* renamed from: c, reason: collision with root package name */
    public RandomAccessFile f1418c;

    public b(File file, a aVar) {
        File file2;
        try {
            if (aVar != null) {
                this.a = aVar;
                d.b(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    file2 = new File(file.getParentFile(), file.getName() + ".download");
                }
                this.b = file2;
                this.f1418c = new RandomAccessFile(this.b, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e2) {
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e2);
        }
    }

    @Override // f.k.a.a
    public synchronized void a(byte[] bArr, int i) {
        try {
            if (!isCompleted()) {
                this.f1418c.seek(available());
                this.f1418c.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.b + " is completed!");
            }
        } catch (IOException e2) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f1418c, Integer.valueOf(bArr.length)), e2);
        }
    }

    @Override // f.k.a.a
    public synchronized long available() {
        try {
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading length of file " + this.b, e2);
        }
        return (int) this.f1418c.length();
    }

    @Override // f.k.a.a
    public synchronized int b(byte[] bArr, long j, int i) {
        try {
            this.f1418c.seek(j);
        } catch (IOException e2) {
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e2);
        }
        return this.f1418c.read(bArr, 0, i);
    }

    public final boolean c(File file) {
        return file.getName().endsWith(".download");
    }

    @Override // f.k.a.a
    public synchronized void close() {
        try {
            this.f1418c.close();
            this.a.a(this.b);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error closing file " + this.b, e2);
        }
    }

    @Override // f.k.a.a
    public synchronized void complete() {
        if (isCompleted()) {
            return;
        }
        close();
        File file = new File(this.b.getParentFile(), this.b.getName().substring(0, this.b.getName().length() - 9));
        if (this.b.renameTo(file)) {
            this.b = file;
            try {
                this.f1418c = new RandomAccessFile(this.b, "r");
                this.a.a(this.b);
                return;
            } catch (IOException e2) {
                throw new ProxyCacheException("Error opening " + this.b + " as disc cache", e2);
            }
        }
        throw new ProxyCacheException("Error renaming file " + this.b + " to " + file + " for completion!");
    }

    @Override // f.k.a.a
    public synchronized boolean isCompleted() {
        return !c(this.b);
    }
}
