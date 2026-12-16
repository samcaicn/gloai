package com.bytedance.android.livesdk.utils.ntp;

import android.os.SystemClock;
import android.util.Log;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;

/* compiled from: SntpClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class c {
    private long a;
    private long b;
    private long c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SntpClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends Exception {
        a(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str, int i) {
        try {
            return a(InetAddress.getByName(str), 123, i);
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("SntpClient", e.toString());
            Log.d("SntpClient", "request time failed: " + e);
            return false;
        }
    }

    private boolean a(InetAddress inetAddress, int i, int i2) {
        DatagramSocket datagramSocket;
        DatagramSocket datagramSocket2 = null;
        try {
            try {
                datagramSocket = new DatagramSocket();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            datagramSocket.setSoTimeout(i2);
            byte[] bArr = new byte[48];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, inetAddress, i);
            bArr[0] = 27;
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            a(bArr, 40, currentTimeMillis);
            datagramSocket.send(datagramPacket);
            datagramSocket.receive(new DatagramPacket(bArr, 48));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            long j = elapsedRealtime2 - elapsedRealtime;
            long j2 = currentTimeMillis + j;
            byte b = (byte) ((bArr[0] >> 6) & 3);
            byte b2 = (byte) (bArr[0] & 7);
            int i3 = bArr[1] & 255;
            long b3 = b(bArr, 24);
            long b4 = b(bArr, 32);
            long b5 = b(bArr, 40);
            a(b, b2, i3, b5);
            long j3 = j - (b5 - b4);
            long j4 = ((b4 - b3) + (b5 - j2)) / 2;
            Log.d("SntpClient", "round trip: " + j3 + "ms, clock offset: " + j4 + "ms");
            this.a = j2 + j4;
            this.b = elapsedRealtime2;
            this.c = j3;
            datagramSocket.close();
            return true;
        } catch (Exception e2) {
            e = e2;
            datagramSocket2 = datagramSocket;
            com.bytedance.android.live.core.b.a.e("SntpClient", e.toString());
            Log.d("SntpClient", "request time failed: " + e);
            if (datagramSocket2 == null) {
                return false;
            }
            datagramSocket2.close();
            return false;
        } catch (Throwable th2) {
            th = th2;
            datagramSocket2 = datagramSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return this.c;
    }

    private static void a(byte b, byte b2, int i, long j) throws a {
        if (b == 3) {
            throw new a("unsynchronized server");
        }
        if (b2 != 4 && b2 != 5) {
            throw new a("untrusted mode: " + ((int) b2));
        }
        if (i != 0 && i <= 15) {
            if (j == 0) {
                throw new a("zero transmitTime");
            }
        } else {
            throw new a("untrusted stratum: " + i);
        }
    }

    private long a(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128) {
            i2 = (i2 & RoomErrorKt.ERROR_CODE_SECRET_USER) + RoomErrorKt.ERROR_CODE_TEEN_MODE;
        }
        if ((i3 & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128) {
            i3 = (i3 & RoomErrorKt.ERROR_CODE_SECRET_USER) + RoomErrorKt.ERROR_CODE_TEEN_MODE;
        }
        if ((i4 & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128) {
            i4 = (i4 & RoomErrorKt.ERROR_CODE_SECRET_USER) + RoomErrorKt.ERROR_CODE_TEEN_MODE;
        }
        if ((i5 & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 128) {
            i5 = (i5 & RoomErrorKt.ERROR_CODE_SECRET_USER) + RoomErrorKt.ERROR_CODE_TEEN_MODE;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    private long b(byte[] bArr, int i) {
        long a2 = a(bArr, i);
        long a3 = a(bArr, i + 4);
        if (a2 == 0 && a3 == 0) {
            return 0L;
        }
        return ((a2 - 2208988800L) * 1000) + ((a3 * 1000) / 4294967296L);
    }

    private void a(byte[] bArr, int i, long j) {
        if (j == 0) {
            Arrays.fill(bArr, i, i + 8, (byte) 0);
            return;
        }
        long j2 = j / 1000;
        long j3 = j - (j2 * 1000);
        long j4 = j2 + 2208988800L;
        int i2 = i + 1;
        bArr[i] = (byte) (j4 >> 24);
        int i3 = i2 + 1;
        bArr[i2] = (byte) (j4 >> 16);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (j4 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (j4 >> 0);
        long j5 = (j3 * 4294967296L) / 1000;
        int i6 = i5 + 1;
        bArr[i5] = (byte) (j5 >> 24);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (j5 >> 16);
        bArr[i7] = (byte) (j5 >> 8);
        bArr[i7 + 1] = (byte) (Math.random() * 255.0d);
    }
}
