package com.bytedance.android.tools.pbadapter.a;

import java.io.IOException;

/* compiled from: ProtoScalarTypeDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    public static boolean a(g gVar) throws IOException {
        int f = gVar.f();
        if (f == 0) {
            return false;
        }
        if (f == 1) {
            return true;
        }
        throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(f)));
    }

    public static int b(g gVar) throws IOException {
        return gVar.f();
    }

    public static long c(g gVar) throws IOException {
        return gVar.g();
    }

    public static String d(g gVar) throws IOException {
        return gVar.e();
    }

    public static byte[] e(g gVar) throws IOException {
        return gVar.d();
    }

    public static void f(g gVar) throws IOException {
        int c = gVar.c();
        if (c == 0) {
            gVar.g();
            return;
        }
        if (c == 1) {
            gVar.i();
        } else if (c == 2) {
            gVar.d();
        } else {
            if (c == 5) {
                gVar.h();
                return;
            }
            throw new IllegalStateException("Unexpected field encoding found!");
        }
    }
}
