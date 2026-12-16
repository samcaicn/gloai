package f.a.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m extends Handler {
    public final WeakReference<l> a;
    public /* synthetic */ l b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(l lVar, l lVar2, Looper looper) {
        super(looper);
        this.b = lVar;
        this.a = new WeakReference<>(lVar2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        l lVar = this.a.get();
        if (lVar == null) {
            s.d(" unhandled events. error");
            return;
        }
        if (this.b.b.get()) {
            return;
        }
        obtainMessage();
        int i = message.what;
        if (i == 308) {
            int i2 = message.arg1;
            q0 q0Var = lVar.f485e;
            if (q0Var != null) {
                q0Var.a(i2);
                return;
            }
            return;
        }
        if (i == 3100) {
            l0 l0Var = lVar.f486f;
            if (l0Var != null) {
                l0Var.a();
                return;
            }
            return;
        }
        if (i == 3105) {
            t0 t0Var = lVar.f484d;
            if (t0Var != null) {
                t0Var.a(lVar.f483c);
                return;
            }
            return;
        }
        if (i == 3102) {
            int i3 = message.arg1;
            return;
        }
        if (i == 3103) {
            Object obj = message.obj;
        } else if (i == 3107) {
            Object obj2 = message.obj;
        } else {
            if (i != 3108) {
                return;
            }
            Object obj3 = message.obj;
        }
    }
}
