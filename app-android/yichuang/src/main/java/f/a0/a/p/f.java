package f.a0.a.p;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.FileDescriptor;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class f {
    public static final byte[] a = new byte[8];

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public final byte[] a;

        public a(ByteBuffer byteBuffer, byte[] bArr) {
            this.a = bArr;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b implements i {
        public int a;
        public final ByteBuffer b;
        public final MessageDigest c;
        public final byte[] d;
        public final byte[] e;

        public /* synthetic */ b(byte[] bArr, ByteBuffer byteBuffer, byte b) {
            this(bArr, byteBuffer);
        }

        @Override // f.a0.a.p.i
        public final void a(ByteBuffer byteBuffer) {
            byteBuffer.position();
            int remaining = byteBuffer.remaining();
            while (remaining > 0) {
                int min = Math.min(remaining, 4096 - this.a);
                byteBuffer.limit(byteBuffer.position() + min);
                this.c.update(byteBuffer);
                remaining -= min;
                int i2 = this.a + min;
                this.a = i2;
                if (i2 == 4096) {
                    MessageDigest messageDigest = this.c;
                    byte[] bArr = this.d;
                    messageDigest.digest(bArr, 0, bArr.length);
                    this.b.put(this.d);
                    this.c.update(this.e);
                    this.a = 0;
                }
            }
        }

        public final void b() {
            if (this.a == 0) {
                return;
            }
            throw new IllegalStateException("Buffer is not empty: " + this.a);
        }

        public final void c() {
            int position = this.b.position() % 4096;
            if (position == 0) {
                return;
            }
            this.b.put(ByteBuffer.allocate(4096 - position));
        }

        public b(byte[] bArr, ByteBuffer byteBuffer) {
            this.d = new byte[32];
            this.e = bArr;
            this.b = byteBuffer.slice();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.c = messageDigest;
            messageDigest.update(bArr);
            this.a = 0;
        }
    }

    public static a a(RandomAccessFile randomAccessFile, l lVar, h hVar) {
        int[] f2 = f(randomAccessFile.length() - (lVar.c - lVar.b));
        int i2 = f2[f2.length - 1];
        int i3 = i2 + 4096;
        ByteBuffer a2 = hVar.a(i3);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        a2.order(byteOrder);
        ByteBuffer b2 = b(a2, 0, i2);
        int i4 = i2 + 64;
        ByteBuffer b3 = b(a2, i2, i4);
        ByteBuffer b4 = b(a2, i4, i3);
        byte[] bArr = new byte[32];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.order(byteOrder);
        long j2 = lVar.b;
        if (j2 % 4096 == 0) {
            long j3 = lVar.c;
            if ((j3 - j2) % 4096 == 0) {
                long j4 = j3 - j2;
                int[] f3 = f(randomAccessFile.length() - j4);
                if (b2 != null) {
                    byte[] e = e(randomAccessFile, lVar, a, f3, b2);
                    if (wrap != null) {
                        wrap.put(e);
                        wrap.flip();
                    }
                }
                if (b3 != null) {
                    b3.order(byteOrder);
                    long length = randomAccessFile.length();
                    byte[] bArr2 = a;
                    if (bArr2.length == 8) {
                        b3.put("TrueBrew".getBytes());
                        b3.put((byte) 1);
                        b3.put((byte) 0);
                        b3.put(BinaryMemcacheOpcodes.GETK);
                        b3.put((byte) 7);
                        b3.putShort((short) 1);
                        b3.putShort((short) 1);
                        b3.putInt(0);
                        b3.putInt(0);
                        b3.putLong(length);
                        b3.put((byte) 2);
                        b3.put((byte) 0);
                        b3.put(bArr2);
                        d(b3, 22);
                        b3.flip();
                    } else {
                        throw new IllegalArgumentException("salt is not 8 bytes long");
                    }
                }
                if (b4 != null) {
                    b4.order(byteOrder);
                    long j5 = lVar.b;
                    long j6 = lVar.d;
                    b4.putInt(24);
                    b4.putShort((short) 1);
                    d(b4, 2);
                    b4.putLong(j5);
                    b4.putLong(j4);
                    b4.putInt(20);
                    b4.putShort((short) 2);
                    d(b4, 2);
                    b4.putLong(j6 + 16);
                    b4.putInt(h(j5));
                    d(b4, 4);
                    b4.flip();
                }
                a2.position(i4 + b4.limit());
                a2.putInt(b4.limit() + 64 + 4);
                a2.flip();
                return new a(a2, bArr);
            }
            throw new IllegalArgumentException("Size of APK Signing Block is not a multiple of 4096: " + (lVar.c - lVar.b));
        }
        throw new IllegalArgumentException("APK Signing Block does not start at the page  boundary: " + lVar.b);
    }

    public static ByteBuffer b(ByteBuffer byteBuffer, int i2, int i3) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(0);
        duplicate.limit(i3);
        duplicate.position(i2);
        return duplicate.slice();
    }

    public static void c(i iVar, j jVar, int i2) {
        long a2 = jVar.a();
        long j2 = 0;
        while (a2 > 0) {
            int min = (int) Math.min(a2, i2);
            jVar.a(iVar, j2, min);
            long j3 = min;
            j2 += j3;
            a2 -= j3;
        }
    }

    public static void d(ByteBuffer byteBuffer, int i2) {
        byteBuffer.position(byteBuffer.position() + i2);
    }

    public static byte[] e(RandomAccessFile randomAccessFile, l lVar, byte[] bArr, int[] iArr, ByteBuffer byteBuffer) {
        byte b2 = 0;
        b bVar = new b(bArr, b(byteBuffer, iArr[iArr.length - 2], iArr[iArr.length - 1]), b2);
        c(bVar, new k(randomAccessFile.getFD(), 0L, lVar.b), 1048576);
        long j2 = lVar.d + 16;
        FileDescriptor fd = randomAccessFile.getFD();
        long j3 = lVar.c;
        c(bVar, new k(fd, j3, j2 - j3), 1048576);
        ByteBuffer order = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(h(lVar.b));
        order.flip();
        bVar.a(order);
        long j4 = j2 + 4;
        c(bVar, new k(randomAccessFile.getFD(), j4, randomAccessFile.length() - j4), 1048576);
        int length = (int) (randomAccessFile.length() % 4096);
        if (length != 0) {
            bVar.a(ByteBuffer.allocate(4096 - length));
        }
        bVar.b();
        bVar.c();
        for (int length2 = iArr.length - 3; length2 >= 0; length2--) {
            int i2 = length2 + 1;
            ByteBuffer b3 = b(byteBuffer, iArr[i2], iArr[length2 + 2]);
            ByteBuffer b4 = b(byteBuffer, iArr[length2], iArr[i2]);
            g gVar = new g(b3);
            b bVar2 = new b(bArr, b4, b2);
            c(bVar2, gVar, 4096);
            bVar2.b();
            bVar2.c();
        }
        byte[] bArr2 = new byte[32];
        b bVar3 = new b(bArr, ByteBuffer.wrap(bArr2), b2);
        bVar3.a(b(byteBuffer, 0, 4096));
        bVar3.b();
        return bArr2;
    }

    public static int[] f(long j2) {
        ArrayList arrayList = new ArrayList();
        do {
            j2 = g(j2) * 32;
            arrayList.add(Long.valueOf(g(j2) * 4096));
        } while (j2 > 4096);
        int[] iArr = new int[arrayList.size() + 1];
        int i2 = 0;
        iArr[0] = 0;
        while (i2 < arrayList.size()) {
            int i3 = i2 + 1;
            iArr[i3] = iArr[i2] + h(((Long) arrayList.get((arrayList.size() - i2) - 1)).longValue());
            i2 = i3;
        }
        return iArr;
    }

    public static long g(long j2) {
        return ((j2 + 4096) - 1) / 4096;
    }

    public static int h(long j2) {
        int i2 = (int) j2;
        if (i2 == j2) {
            return i2;
        }
        throw new ArithmeticException("integer overflow");
    }
}
