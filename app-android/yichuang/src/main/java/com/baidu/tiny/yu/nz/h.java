package com.baidu.tiny.yu.nz;

import android.content.Context;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import com.baidu.tiny.yu.nz.b;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class h implements b.InterfaceC0002b {
    @Override // com.baidu.tiny.yu.nz.b.InterfaceC0002b
    public void a(boolean z, String str, com.baidu.tiny.yu.P.c cVar) {
        Context context;
        Context context2;
        StringBuilder sb;
        ab.yu.yu.ab.a.c(Tiny.TAG, "onPluginDownload " + cVar.toString());
        if (!ab.yu.Vb.a.b(cVar.c + "+" + cVar.b) && !ab.yu.Vb.a.a()) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "the pkg:" + cVar.c + " has been extractPlugin fused");
            return;
        }
        try {
            ab.yu.yu.ab.a.c(Tiny.TAG, "extractPlugin plugin in ui thread");
            context = i.d;
            if (!com.baidu.tiny.yu.b.a(context, new File(b.a(cVar.c)), cVar)) {
                ab.yu.yu.ab.a.d(Tiny.TAG, "install failed");
            }
            if (!e.f) {
                context2 = i.d;
                if ((com.baidu.tiny.yu.b.a(context2, cVar) ? cVar : null) != null) {
                    sb = i.h;
                    sb.append(cVar.a);
                    sb.append("+");
                    sb.append(cVar.b);
                    sb.append(";");
                    ab.yu.yu.ab.a.c(Tiny.TAG, "install success");
                    for (c.b bVar : cVar.d) {
                        if (bVar.d) {
                            ab.yu.yu.ab.a.c(Tiny.TAG, "this entry is auto, so start the entry.");
                            i.b(cVar, bVar);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cVar.a);
                            sb2.append("doPlugin finish");
                            ab.yu.yu.ab.a.c(Tiny.TAG, sb2.toString());
                        }
                    }
                    return;
                }
                ab.yu.yu.ab.a.c(Tiny.TAG, "install failed");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(cVar.a);
                sb3.append("+");
                sb3.append(cVar.b);
                ab.yu.Vb.a.d(sb3.toString());
                return;
            }
            ab.yu.yu.ab.a.c(Tiny.TAG, "is a routine update, only install(extractPlugin)");
        } catch (Exception e) {
            ab.yu.yu.ab.a.b(Tiny.TAG, e.toString());
        }
    }

    @Override // com.baidu.tiny.yu.nz.b.InterfaceC0002b
    public void a() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        if (!e.f) {
            sb = i.h;
            if (sb.length() > 0) {
                ab.yu.Hx.e a = ab.yu.Hx.e.a();
                sb2 = i.g;
                String sb4 = sb2.toString();
                sb3 = i.h;
                a.d(sb4, sb3.toString());
            }
            i.a(true);
            return;
        }
        ab.yu.yu.ab.a.c(Tiny.TAG, "isRoutineQuery true");
    }
}
