package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: TiffUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class g {
    private static final Class<?> a = g.class;

    public static int a(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    public static int b(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 90) {
            return 6;
        }
        if (i != 180) {
            return i != 270 ? 0 : 8;
        }
        return 3;
    }

    g() {
    }

    public static int a(InputStream inputStream, int i) throws IOException {
        a aVar = new a();
        int a2 = a(inputStream, i, aVar);
        int i2 = aVar.c - 8;
        if (a2 == 0 || i2 > a2) {
            return 0;
        }
        inputStream.skip(i2);
        return a(inputStream, a(inputStream, a2 - i2, aVar.a, 274), aVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TiffUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        boolean a;
        int b;
        int c;

        private a() {
        }
    }

    private static int a(InputStream inputStream, int i, a aVar) throws IOException {
        if (i <= 8) {
            return 0;
        }
        aVar.b = f.a(inputStream, 4, false);
        int i2 = i - 4;
        if (aVar.b != 1229531648 && aVar.b != 1296891946) {
            com.facebook.common.d.a.c(a, "Invalid TIFF header");
            return 0;
        }
        aVar.a = aVar.b == 1229531648;
        aVar.c = f.a(inputStream, 4, aVar.a);
        int i3 = i2 - 4;
        if (aVar.c >= 8 && aVar.c - 8 <= i3) {
            return i3;
        }
        com.facebook.common.d.a.c(a, "Invalid offset");
        return 0;
    }

    private static int a(InputStream inputStream, int i, boolean z, int i2) throws IOException {
        if (i < 14) {
            return 0;
        }
        int a2 = f.a(inputStream, 2, z);
        int i3 = i - 2;
        while (true) {
            int i4 = a2 - 1;
            if (a2 <= 0 || i3 < 12) {
                break;
            }
            int i5 = i3 - 2;
            if (f.a(inputStream, 2, z) == i2) {
                return i5;
            }
            inputStream.skip(10L);
            i3 = i5 - 10;
            a2 = i4;
        }
        return 0;
    }

    private static int a(InputStream inputStream, int i, boolean z) throws IOException {
        if (i < 10 || f.a(inputStream, 2, z) != 3 || f.a(inputStream, 4, z) != 1) {
            return 0;
        }
        int a2 = f.a(inputStream, 2, z);
        f.a(inputStream, 2, z);
        return a2;
    }
}
