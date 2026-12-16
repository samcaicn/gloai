package f.a.c;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class u1 implements Runnable {
    public /* synthetic */ List a;
    public /* synthetic */ r b;

    public u1(r rVar, List list) {
        this.b = rVar;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        List list2;
        p4 p4Var;
        List list3;
        list = this.b.B;
        list.clear();
        for (o oVar : this.a) {
            if (oVar != null) {
                p4Var = this.b.j;
                if (p4Var.j(oVar)) {
                    list3 = this.b.B;
                    list3.add(oVar);
                }
            }
        }
        StringBuilder sb = new StringBuilder("setOnPlayerOutLayers call . layer size:");
        list2 = this.b.B;
        sb.append(list2.size());
        s.c(sb.toString());
    }
}
