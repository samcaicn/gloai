package com.bytedance.android.live.network.response.a_;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.io.IOException;

/* compiled from: ProtoHeader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public int a;
    public String b;
    public String c;
    public String d;
    public long e;
    public String f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(g gVar) throws IOException {
        a aVar = new a();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        aVar.a = (int) h.c(gVar);
                        break;
                    case 2:
                        aVar.b = h.d(gVar);
                        break;
                    case 3:
                        aVar.c = h.d(gVar);
                        break;
                    case 4:
                        aVar.d = h.d(gVar);
                        break;
                    case 5:
                        aVar.e = h.c(gVar);
                        break;
                    case 6:
                        aVar.f = h.d(gVar);
                        break;
                    default:
                        h.f(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                if (aVar.a == -1) {
                    throw new IOException("Invalid protobuf data: missing header.statusCode!");
                }
                if (aVar.e != -1) {
                    return aVar;
                }
                throw new IOException("Invalid protobuf data: missing header.now!");
            }
        }
    }

    private a() {
    }
}
