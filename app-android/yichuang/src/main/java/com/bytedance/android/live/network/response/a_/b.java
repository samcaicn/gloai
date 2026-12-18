package com.bytedance.android.live.network.response.a_;

import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;

/* compiled from: ProtoResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {

    @SerializedName("header")
    public a a;

    @SerializedName("body")
    public byte[] b;

    public static b a(g gVar) throws IOException {
        b bVar = new b();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                break;
            }
            if (b == 1) {
                bVar.a = a.a(gVar);
            } else if (b == 2) {
                bVar.b = h.e(gVar);
            } else {
                h.f(gVar);
            }
        }
        gVar.a(a);
        if (bVar.a != null) {
            return bVar;
        }
        throw new IOException("Invalid protobuf data: response.header is null!");
    }

    private b() {
    }
}
