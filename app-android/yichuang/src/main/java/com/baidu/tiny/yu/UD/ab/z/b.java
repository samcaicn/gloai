package com.baidu.tiny.yu.UD.ab.z;

import com.baidu.tiny.yu.UD.ab.Hx.c;
import com.baidu.tiny.yu.UD.ab.Hx.d;
import com.baidu.tiny.yu.UD.ab.Hx.e;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    public static Charset a = Charset.forName("UTF-8");

    public static String a(ByteBuffer byteBuffer, boolean z) {
        if (z) {
            a(byteBuffer);
            String str = new String(a.a(byteBuffer, a(byteBuffer)), a);
            a.a(byteBuffer);
            return str;
        }
        String b = a.b(byteBuffer, b(byteBuffer));
        a.c(byteBuffer);
        return b;
    }

    private static int b(ByteBuffer byteBuffer) {
        int c = a.c(byteBuffer);
        return (32768 & c) != 0 ? (((c & 32767) << 15) | 0) + a.c(byteBuffer) : c;
    }

    private static int a(ByteBuffer byteBuffer) {
        short a2 = a.a(byteBuffer);
        return (a2 & 128) != 0 ? (((a2 & 127) << 7) | 0) + a.a(byteBuffer) : a2;
    }

    public static d a(ByteBuffer byteBuffer, e eVar) {
        long position = byteBuffer.position();
        long[] jArr = new long[(int) eVar.e()];
        if (eVar.e() > 0) {
            for (int i = 0; i < eVar.e(); i++) {
                jArr[i] = a.b(byteBuffer);
            }
        }
        eVar.d();
        boolean z = (eVar.d() & 256) != 0;
        long f = (position + eVar.f()) - eVar.c();
        byteBuffer.position((int) f);
        com.baidu.tiny.yu.UD.ab.ab.b[] bVarArr = new com.baidu.tiny.yu.UD.ab.ab.b[jArr.length];
        for (int i2 = 0; i2 < jArr.length; i2++) {
            bVarArr[i2] = new com.baidu.tiny.yu.UD.ab.ab.b(i2, f + jArr[i2]);
        }
        String str = null;
        long j = -1;
        d dVar = new d((int) eVar.e());
        for (com.baidu.tiny.yu.UD.ab.ab.b bVar : bVarArr) {
            if (bVar.b() == j) {
                dVar.a(bVar.a(), str);
            } else {
                byteBuffer.position((int) bVar.b());
                j = bVar.b();
                str = a(byteBuffer, z);
                dVar.a(bVar.a(), str);
            }
        }
        byteBuffer.position((int) (position + eVar.a()));
        return dVar;
    }

    public static c a(ByteBuffer byteBuffer, d dVar) {
        a.c(byteBuffer);
        a.a(byteBuffer);
        return c.a(byteBuffer.getInt(), a.a(byteBuffer));
    }

    public static void a(int i, int i2) {
        if (i == i2) {
            return;
        }
        throw new com.baidu.tiny.yu.UD.ab.yu.a("Expect chunk type:" + Integer.toHexString(i) + ", but got:" + Integer.toHexString(i2));
    }
}
