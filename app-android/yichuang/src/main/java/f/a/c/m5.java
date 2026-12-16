package f.a.c;

import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m5 extends TimerTask {
    public /* synthetic */ n1 a;

    public m5(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        x5 x5Var;
        AtomicBoolean atomicBoolean;
        long j;
        x5 x5Var2;
        x5Var = this.a.i;
        if (x5Var != null) {
            atomicBoolean = n1.M0;
            if (atomicBoolean.get()) {
                StringBuilder sb = new StringBuilder();
                sb.append(m5.class.getName());
                sb.append(" timer send draw one frame cmd frameIntervalMs is :");
                j = this.a.b0;
                sb.append(j);
                s.c(sb.toString());
                x5Var2 = this.a.i;
                x5Var2.c();
            }
        }
    }
}
