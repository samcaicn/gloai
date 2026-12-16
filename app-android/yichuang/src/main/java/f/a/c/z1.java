package f.a.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class z1 extends Handler {
    public z1(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        p0 p0Var;
        p0 p0Var2;
        if (message.what != 604) {
            return;
        }
        p0Var = s.b;
        if (p0Var != null) {
            p0Var2 = s.b;
            p0Var2.a(message.arg1, (String) message.obj);
        }
    }
}
