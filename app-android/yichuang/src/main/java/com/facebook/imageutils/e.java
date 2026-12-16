package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: JfifUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static boolean d(int i) {
        switch (i) {
            case 192:
            case 193:
            case 194:
            case 195:
            case 197:
            case 198:
            case 199:
            case 201:
            case 202:
            case 203:
            case 205:
            case 206:
            case 207:
                return true;
            case 196:
            case 200:
            case 204:
            default:
                return false;
        }
    }

    public static int a(int i) {
        return g.a(i);
    }

    public static int b(int i) {
        return g.b(i);
    }

    public static int a(InputStream inputStream) {
        try {
            int b = b(inputStream);
            if (b == 0) {
                return 0;
            }
            return g.a(inputStream, b);
        } catch (IOException unused) {
            return 0;
        }
    }

    public static int c(int i) {
        return Math.abs(360 - i) % 360;
    }

    public static boolean a(InputStream inputStream, int i) throws IOException {
        com.facebook.common.internal.h.a(inputStream);
        while (f.a(inputStream, 1, false) == 255) {
            int i2 = 255;
            while (i2 == 255) {
                i2 = f.a(inputStream, 1, false);
            }
            if ((i != 192 || !d(i2)) && i2 != i) {
                if (i2 != 216 && i2 != 1) {
                    if (i2 == 217 || i2 == 218) {
                        break;
                    }
                    inputStream.skip(f.a(inputStream, 2, false) - 2);
                }
            } else {
                return true;
            }
        }
        return false;
    }

    private static int b(InputStream inputStream) throws IOException {
        int a;
        if (a(inputStream, 225) && (a = f.a(inputStream, 2, false) - 2) > 6) {
            int a2 = f.a(inputStream, 4, false);
            int a3 = f.a(inputStream, 2, false);
            int i = (a - 4) - 2;
            if (a2 == 1165519206 && a3 == 0) {
                return i;
            }
        }
        return 0;
    }
}
