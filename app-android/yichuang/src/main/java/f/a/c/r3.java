package f.a.c;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r3 {
    public List<i4> a = new ArrayList();

    public final void a(i4 i4Var) {
        if (i4Var == null) {
            s.k("addInputOnGPU error. input is null");
            return;
        }
        if (i4Var.b()) {
            s.k("addInputOnGPU error. input is release path is" + i4Var.a);
            return;
        }
        for (i4 i4Var2 : this.a) {
            s.c("release input is:" + i4Var.a);
            i4Var2.c();
        }
        this.a.clear();
        s.c("addInputOnGPU.input is:" + i4Var.a);
        this.a.add(i4Var);
    }
}
