package WV;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Km, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0272Km {
    public static long a(byte[] bArr) {
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length >= 0 && length <= bArr2.length) {
            char c = '/';
            char c2 = 0;
            long j = -5435081209227447693L;
            long j2 = -4348849565147123417L;
            if (length <= 32) {
                if (length <= 16) {
                    if (length >= 8) {
                        long j3 = (length * 2) - 7286425919675154353L;
                        long d = d(bArr2, 0) - 7286425919675154353L;
                        long d2 = d(bArr2, length - 8);
                        return b((Long.rotateRight(d2, 37) * j3) + d, (Long.rotateRight(d, 25) + d2) * j3, j3);
                    }
                    if (length >= 4) {
                        return b(length + ((c(bArr2, 0) & 4294967295L) << 3), c(bArr2, length - 4) & 4294967295L, (length * 2) - 7286425919675154353L);
                    }
                    if (length <= 0) {
                        return -7286425919675154353L;
                    }
                    byte b = bArr2[0];
                    byte b2 = bArr2[length >> 1];
                    long j4 = ((length + ((bArr2[length - 1] & 255) << 2)) * (-4348849565147123417L)) ^ (((b & 255) + ((b2 & 255) << 8)) * (-7286425919675154353L));
                    return (j4 ^ (j4 >>> 47)) * (-7286425919675154353L);
                }
                long j5 = (length * 2) - 7286425919675154353L;
                long d3 = d(bArr2, 0) * (-5435081209227447693L);
                long d4 = d(bArr2, 8);
                long d5 = d(bArr2, length - 8) * j5;
                return b(Long.rotateRight(d5, 30) + Long.rotateRight(d3 + d4, 43) + (d(bArr2, length - 16) * (-7286425919675154353L)), Long.rotateRight(d4 - 7286425919675154353L, 18) + d3 + d5, j5);
            }
            if (length <= 64) {
                long j6 = (length * 2) - 7286425919675154353L;
                long d6 = d(bArr2, 0) * (-7286425919675154353L);
                long d7 = d(bArr2, 8);
                long d8 = d(bArr2, length - 8) * j6;
                long rotateRight = Long.rotateRight(d8, 30) + Long.rotateRight(d6 + d7, 43) + (d(bArr2, length - 16) * (-7286425919675154353L));
                long b3 = b(rotateRight, Long.rotateRight(d7 - 7286425919675154353L, 18) + d6 + d8, j6);
                long d9 = d(bArr2, 16) * j6;
                long d10 = d(bArr2, 24);
                long d11 = (d(bArr2, length - 32) + rotateRight) * j6;
                return b(Long.rotateRight(d11, 30) + Long.rotateRight(d9 + d10, 43) + ((d(bArr2, length - 24) + b3) * j6), Long.rotateRight(d10 + d6, 18) + d9 + d11, j6);
            }
            long[] jArr = new long[2];
            long[] jArr2 = new long[2];
            long d12 = d(bArr2, 0) + 95310865018149119L;
            char c3 = 1;
            int i = length - 1;
            int i2 = (i / 64) * 64;
            int i3 = i & 63;
            int i4 = i2 + i3;
            int i5 = i4 - 63;
            long j7 = 1390051526045402406L;
            long j8 = 2480279821605975764L;
            int i6 = i3;
            int i7 = 0;
            while (true) {
                char c4 = c;
                char c5 = c2;
                long rotateRight2 = Long.rotateRight(d(bArr2, i7 + 8) + d12 + j8 + jArr[c2], 37) * j;
                long j9 = j;
                char c6 = c3;
                long rotateRight3 = Long.rotateRight(d(bArr2, i7 + 48) + j8 + jArr[c3], 42) * j9;
                long j10 = rotateRight2 ^ jArr2[c6];
                long d13 = d(bArr2, i7 + 40) + jArr[c5] + rotateRight3;
                d12 = Long.rotateRight(j7 + jArr2[c5], 33) * j9;
                long j11 = j2;
                int i8 = i6;
                int i9 = i2;
                e(bArr2, i7, jArr[c6] * j9, j10 + jArr2[c5], jArr);
                int i10 = i7;
                long[] jArr3 = jArr;
                e(bArr2, i10 + 32, d12 + jArr2[c6], d(bArr2, i10 + 16) + d13, jArr2);
                i7 = i10 + 64;
                if (i7 == i9) {
                    long j12 = ((255 & j10) << c6) + j9;
                    long j13 = jArr2[c5] + i8;
                    jArr2[c5] = j13;
                    long j14 = jArr3[c5] + j13;
                    jArr3[c5] = j14;
                    jArr2[c5] = jArr2[c5] + j14;
                    long rotateRight4 = Long.rotateRight(d(bArr2, i4 - 55) + d12 + d13 + jArr3[c5], 37) * j12;
                    long rotateRight5 = Long.rotateRight(d(bArr2, i4 - 15) + d13 + jArr3[c6], 42) * j12;
                    long j15 = rotateRight4 ^ (jArr2[c6] * 9);
                    long d14 = d(bArr2, i4 - 23) + (jArr3[c5] * 9) + rotateRight5;
                    long rotateRight6 = Long.rotateRight(j10 + jArr2[c5], 33) * j12;
                    e(bArr2, i5, jArr3[c6] * j12, jArr2[c5] + j15, jArr3);
                    e(bArr2, i4 - 31, jArr2[c6] + rotateRight6, d(bArr2, i4 - 47) + d14, jArr2);
                    return b((((d14 >>> c4) ^ d14) * j11) + b(jArr3[c5], jArr2[c5], j12) + j15, b(jArr3[c6], jArr2[c6], j12) + rotateRight6, j12);
                }
                i6 = i8;
                j2 = j11;
                bArr2 = bArr;
                j7 = j10;
                i2 = i9;
                c = c4;
                c2 = c5;
                jArr = jArr3;
                c3 = c6;
                j8 = d13;
                j = j9;
            }
        } else {
            throw new IndexOutOfBoundsException(AbstractC0657Zi.a(length, "Out of bound index with offput: 0 and length: "));
        }
    }

    public static long b(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    public static int c(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long d(byte[] bArr, int i) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i, 8);
        wrap.order(ByteOrder.LITTLE_ENDIAN);
        return wrap.getLong();
    }

    public static void e(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long d = d(bArr, i);
        long d2 = d(bArr, i + 8);
        long d3 = d(bArr, i + 16);
        long d4 = d(bArr, i + 24);
        long j3 = j + d;
        long j4 = d2 + j3 + d3;
        long rotateRight = Long.rotateRight(j4, 44) + Long.rotateRight(j2 + j3 + d4, 21);
        jArr[0] = j4 + d4;
        jArr[1] = rotateRight + j3;
    }
}
