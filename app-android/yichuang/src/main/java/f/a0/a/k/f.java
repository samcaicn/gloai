package f.a0.a.k;

import f.a0.a.z.j;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import jxl.biff.BaseCompoundFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f implements Closeable {
    public final FileInputStream a;
    public a b;
    public b[] c;
    public c[] d;
    public final Map<String, c> e = new HashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final byte[] a;
        public final int b;
        public final long c;
        public final long d;
        public final short e;

        /* renamed from: f, reason: collision with root package name */
        public final short f40f;

        /* renamed from: g, reason: collision with root package name */
        public final short f41g;

        /* renamed from: h, reason: collision with root package name */
        public final short f42h;

        /* renamed from: i, reason: collision with root package name */
        public final short f43i;

        public /* synthetic */ a(FileChannel fileChannel, byte b) {
            this(fileChannel);
        }

        public a(FileChannel fileChannel) {
            byte[] bArr = new byte[16];
            this.a = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] == Byte.MAX_VALUE && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70) {
                f.c(bArr[4], 2, "bad elf class: " + ((int) bArr[4]));
                f.c(bArr[5], 2, "bad elf data encoding: " + ((int) bArr[5]));
                ByteBuffer allocate = ByteBuffer.allocate(bArr[4] == 1 ? 36 : 48);
                allocate.order(bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
                f.L(fileChannel, allocate, "failed to read rest part of ehdr.");
                allocate.getShort();
                allocate.getShort();
                int i2 = allocate.getInt();
                this.b = i2;
                f.c(i2, 1, "bad elf version: " + i2);
                byte b = bArr[4];
                if (b == 1) {
                    allocate.getInt();
                    this.c = allocate.getInt();
                    this.d = allocate.getInt();
                } else if (b == 2) {
                    allocate.getLong();
                    this.c = allocate.getLong();
                    this.d = allocate.getLong();
                } else {
                    throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
                }
                allocate.getInt();
                allocate.getShort();
                this.e = allocate.getShort();
                this.f40f = allocate.getShort();
                this.f41g = allocate.getShort();
                this.f42h = allocate.getShort();
                this.f43i = allocate.getShort();
                return;
            }
            throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b {
        public /* synthetic */ b(ByteBuffer byteBuffer, int i2, byte b) {
            this(byteBuffer, i2);
        }

        public b(ByteBuffer byteBuffer, int i2) {
            if (i2 == 1) {
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                return;
            }
            if (i2 == 2) {
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getLong();
                byteBuffer.getLong();
                byteBuffer.getLong();
                byteBuffer.getLong();
                byteBuffer.getLong();
                byteBuffer.getLong();
                return;
            }
            throw new IOException("Unexpected elf class: ".concat(String.valueOf(i2)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class c {
        public final int a;
        public final long b;
        public final long c;
        public String d;

        public /* synthetic */ c(ByteBuffer byteBuffer, int i2, byte b) {
            this(byteBuffer, i2);
        }

        public c(ByteBuffer byteBuffer, int i2) {
            if (i2 == 1) {
                this.a = byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                this.b = byteBuffer.getInt();
                this.c = byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getInt();
            } else if (i2 == 2) {
                this.a = byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getLong();
                byteBuffer.getLong();
                this.b = byteBuffer.getLong();
                this.c = byteBuffer.getLong();
                byteBuffer.getInt();
                byteBuffer.getInt();
                byteBuffer.getLong();
                byteBuffer.getLong();
            } else {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i2)));
            }
            this.d = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(File file) {
        c[] cVarArr;
        this.b = null;
        this.c = null;
        this.d = null;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.a = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.b = new a(channel, 0 == true ? 1 : 0);
        ByteBuffer allocate = ByteBuffer.allocate(BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        allocate.limit(this.b.e);
        allocate.order(this.b.a[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        channel.position(this.b.c);
        this.c = new b[this.b.f40f];
        for (int i2 = 0; i2 < this.c.length; i2++) {
            L(channel, allocate, "failed to read phdr.");
            this.c[i2] = new b(allocate, this.b.a[4], objArr2 == true ? 1 : 0);
        }
        channel.position(this.b.d);
        allocate.limit(this.b.f41g);
        this.d = new c[this.b.f42h];
        int i3 = 0;
        while (true) {
            cVarArr = this.d;
            if (i3 >= cVarArr.length) {
                break;
            }
            L(channel, allocate, "failed to read shdr.");
            this.d[i3] = new c(allocate, this.b.a[4], objArr == true ? 1 : 0);
            i3++;
        }
        short s2 = this.b.f43i;
        if (s2 > 0) {
            c cVar = cVarArr[s2];
            ByteBuffer allocate2 = ByteBuffer.allocate((int) cVar.c);
            this.a.getChannel().position(cVar.b);
            L(this.a.getChannel(), allocate2, "failed to read section: " + cVar.d);
            for (c cVar2 : this.d) {
                allocate2.position(cVar2.a);
                String a2 = a(allocate2);
                cVar2.d = a2;
                this.e.put(a2, cVar2);
            }
        }
    }

    public static boolean K(File file) {
        try {
            j.b(new f(file));
            return true;
        } catch (IOException unused) {
            j.b(null);
            return false;
        } catch (Throwable th) {
            j.b(null);
            throw th;
        }
    }

    public static void L(FileChannel fileChannel, ByteBuffer byteBuffer, String str) {
        byteBuffer.rewind();
        int read = fileChannel.read(byteBuffer);
        if (read == byteBuffer.limit()) {
            byteBuffer.flip();
            return;
        }
        throw new IOException(str + " Rest bytes insufficient, expect to read " + byteBuffer.limit() + " bytes but only " + read + " bytes were read.");
    }

    public static String a(ByteBuffer byteBuffer) {
        byte[] array = byteBuffer.array();
        int position = byteBuffer.position();
        while (byteBuffer.hasRemaining() && array[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(array, position, (byteBuffer.position() - position) - 1, Charset.forName("ASCII"));
    }

    public static /* synthetic */ void c(int i2, int i3, String str) {
        if (i2 <= 0 || i2 > i3) {
            throw new IOException(str);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
        this.e.clear();
        this.c = null;
        this.d = null;
    }
}
