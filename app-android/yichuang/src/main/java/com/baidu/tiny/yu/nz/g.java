package com.baidu.tiny.yu.nz;

import android.content.Context;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.nz.e;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class g implements e.a {
    @Override // com.baidu.tiny.yu.nz.e.a
    public void a(List<com.baidu.tiny.yu.P.c> list) {
        List c;
        List unused = i.e = list;
        c = i.c((List<com.baidu.tiny.yu.P.c>) list);
        if (!c.isEmpty()) {
            ab.yu.yu.ab.a.c(Tiny.TAG, "need download plugins is : ");
            Iterator it = c.iterator();
            while (it.hasNext()) {
                ab.yu.yu.ab.a.c(Tiny.TAG, ((com.baidu.tiny.yu.P.c) it.next()).toString());
            }
            b.a((List<com.baidu.tiny.yu.P.c>) c);
            return;
        }
        i.a(true);
    }

    @Override // com.baidu.tiny.yu.nz.e.a
    public void a(int i) {
        Context context;
        Context context2;
        List list;
        StringBuilder sb;
        StringBuilder sb2;
        Context context3;
        List list2;
        com.baidu.tiny.yu.nz.yu.b bVar = com.baidu.tiny.yu.nz.yu.b.INSTANCE;
        context = i.d;
        bVar.a(context);
        try {
            context3 = i.d;
            List<com.baidu.tiny.yu.P.c> a = f.a(j.a(context3));
            list2 = i.f;
            list2.addAll(a);
        } catch (Exception e) {
            ab.yu.yu.ab.a.b(Tiny.TAG, e.toString());
        }
        context2 = i.d;
        List<com.baidu.tiny.yu.P.c> c = com.baidu.tiny.yu.ab.a.c(context2);
        list = i.f;
        i.b((List<com.baidu.tiny.yu.P.c>) c, (List<com.baidu.tiny.yu.P.c>) list);
        if (i != 200) {
            ab.yu.Hx.e a2 = ab.yu.Hx.e.a();
            sb2 = i.g;
            a2.c(sb2.toString(), "null");
        } else {
            ab.yu.Hx.e a3 = ab.yu.Hx.e.a();
            sb = i.g;
            a3.c(sb.toString(), "none");
        }
        i.a(true);
    }
}
