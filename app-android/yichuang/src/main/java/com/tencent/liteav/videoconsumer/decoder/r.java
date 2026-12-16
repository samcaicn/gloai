package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.util.LiteavLog;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class r {
    private boolean a = false;

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[(bArr.length * 3) / 2];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            if (i < bArr.length - 2 && bArr[i] == 0) {
                int i3 = i + 1;
                if (bArr[i3] == 0) {
                    int i4 = i + 2;
                    if (bArr[i4] <= 3) {
                        int i5 = i2 + 1;
                        bArr2[i2] = bArr[i];
                        int i6 = i5 + 1;
                        bArr2[i5] = bArr[i3];
                        i2 = i6 + 1;
                        bArr2[i6] = 3;
                        i = i4;
                    }
                }
            }
            bArr2[i2] = bArr[i];
            i++;
            i2++;
        }
        if (i2 == bArr.length) {
            return bArr;
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }

    public final byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        q qVar = new q(inputStream, byteArrayOutputStream);
        qVar.b(8);
        int a = (int) qVar.a();
        qVar.b(8);
        qVar.a();
        qVar.d();
        boolean z = false;
        if (a == 100 || a == 110 || a == 122 || a == 144) {
            if (qVar.c() == 3) {
                qVar.b(1);
            }
            qVar.d();
            qVar.d();
            qVar.b(1);
            if (qVar.a(true)) {
                for (int i = 0; i < 8; i++) {
                    if (qVar.a(true)) {
                        if (i < 6) {
                            qVar.c(16);
                        } else {
                            qVar.c(64);
                        }
                    }
                }
            }
        }
        qVar.d();
        int c = qVar.c();
        if (c == 0) {
            qVar.d();
        } else if (c == 1) {
            qVar.b(1);
            qVar.d();
            qVar.d();
            int c2 = qVar.c();
            for (int i2 = 0; i2 < c2; i2++) {
                StringBuilder sb = new StringBuilder("SPS: offsetForRefFrame [");
                sb.append(i2);
                sb.append("]");
                qVar.d();
            }
        }
        qVar.c();
        qVar.b(1);
        qVar.d();
        qVar.d();
        if (!qVar.a(true)) {
            qVar.b(1);
        }
        qVar.b(1);
        if (qVar.a(true)) {
            qVar.d();
            qVar.d();
            qVar.d();
            qVar.d();
        }
        if (qVar.a(false)) {
            qVar.b(true);
            if (qVar.a(true) && ((int) qVar.a()) == 255) {
                qVar.b(16);
                qVar.b(16);
            }
            if (qVar.a(true)) {
                qVar.b(1);
            }
            if (qVar.a(true)) {
                qVar.b(3);
                qVar.b(1);
                if (qVar.a(true)) {
                    qVar.b(8);
                    qVar.b(8);
                    qVar.b(8);
                }
            }
            if (qVar.a(true)) {
                qVar.d();
                qVar.d();
            }
            if (qVar.a(true)) {
                qVar.b(32);
                qVar.b(32);
                qVar.b(1);
            }
            boolean a2 = qVar.a(true);
            if (a2) {
                a(qVar);
            }
            boolean a3 = qVar.a(true);
            if (a3) {
                a(qVar);
            }
            if (a2 || a3) {
                qVar.b(1);
            }
            qVar.b(1);
            if (qVar.a(false)) {
                qVar.b(true);
                qVar.a(true);
                qVar.d();
                qVar.d();
                qVar.d();
                qVar.d();
                qVar.d();
                if (!this.a) {
                    LiteavLog.w("H264SPSModifier", "decode: do not add max_dec_frame_buffering when it is ".concat(String.valueOf(qVar.b())));
                    this.a = true;
                }
            } else {
                qVar.b(true);
                qVar.b(true);
                qVar.d(0);
                qVar.d(0);
                qVar.d(10);
                qVar.d(10);
                qVar.d(0);
                qVar.d(1);
                if (!this.a) {
                    LiteavLog.w("H264SPSModifier", "decode: add max_dec_frame_buffering 1 when it is no exist");
                    this.a = true;
                }
                z = true;
            }
            if (!z) {
                return null;
            }
        } else {
            qVar.b(true);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(false);
            qVar.b(true);
            qVar.b(true);
            qVar.d(0);
            qVar.d(0);
            qVar.d(10);
            qVar.d(10);
            qVar.d(0);
            qVar.d(1);
            if (!this.a) {
                LiteavLog.w("H264SPSModifier", "decode: add max_dec_frame_buffering 1 when vui is no exist");
                this.a = true;
            }
        }
        qVar.e();
        return byteArrayOutputStream.toByteArray();
    }

    private static void a(q qVar) {
        int c = qVar.c();
        qVar.a(4);
        qVar.a(4);
        for (int i = 0; i <= c; i++) {
            qVar.d();
            qVar.d();
            qVar.a(1);
        }
        qVar.a(5);
        qVar.a(5);
        qVar.a(5);
        qVar.a(5);
    }
}
