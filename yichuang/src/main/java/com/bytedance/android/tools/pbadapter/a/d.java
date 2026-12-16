package com.bytedance.android.tools.pbadapter.a;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ProtoDataSourceFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {

    /* compiled from: ProtoDataSourceFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(long j) throws IOException;

        boolean a() throws IOException;

        byte b() throws IOException;

        byte[] b(long j) throws IOException;

        int c() throws IOException;

        String c(long j) throws IOException;

        long d() throws IOException;
    }

    public static b a(byte[] bArr) {
        return new com.bytedance.android.tools.pbadapter.a.a(bArr);
    }

    public static b a(InputStream inputStream) {
        return new c(inputStream);
    }

    /* compiled from: ProtoDataSourceFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class a implements b {
        @Override // com.bytedance.android.tools.pbadapter.a.d.b
        public int c() throws IOException {
            return (b() & 255) | ((b() & 255) << 8) | ((b() & 255) << 16) | ((b() & 255) << 24);
        }

        @Override // com.bytedance.android.tools.pbadapter.a.d.b
        public long d() throws IOException {
            long j = 0;
            for (int i = 0; i < 8; i++) {
                j |= (255 & b()) << (i * 8);
            }
            return j;
        }
    }
}
