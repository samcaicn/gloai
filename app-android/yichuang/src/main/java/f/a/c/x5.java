package f.a.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class x5 extends Handler implements i2, u6 {
    public WeakReference<n1> a;
    public /* synthetic */ n1 b;

    public x5(n1 n1Var, n1 n1Var2) {
        this.b = n1Var;
        this.a = new WeakReference<>(n1Var2);
    }

    @Override // f.a.c.u6
    public final void a() {
        if (this.b.s0()) {
            removeMessages(102);
            Message message = new Message();
            message.what = 102;
            sendMessage(message);
        }
    }

    @Override // f.a.c.u6
    public final void a(i4 i4Var) {
    }

    @Override // f.a.c.i2
    public final void b() {
        if (this.b.s0()) {
            removeMessages(102);
            Message message = new Message();
            message.what = 102;
            sendMessage(message);
        }
    }

    public final void c() {
        if (this.b.s0()) {
            removeMessages(103);
            Message message = new Message();
            message.what = 103;
            sendMessage(message);
            s.c(x5.class.getName() + "sendDrawOneFrame");
        }
    }

    public final void d() {
        if (this.b.s0()) {
            removeMessages(104);
            Message message = new Message();
            message.what = 104;
            sendMessage(message);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        n1 n1Var = this.a.get();
        if (n1Var == null) {
            s.k("RenderHandler.handleMessage: weak ref is null");
            return;
        }
        switch (i) {
            case 101:
                s.c(x5.class.getName() + " MSG_SHUTDOWN");
                Looper.myLooper().quit();
                return;
            case 102:
                try {
                    s.c(getClass().getName() + " MSG_UPDATE_TEX_IMAGE");
                    n1Var.n0();
                    return;
                } catch (Exception e2) {
                    s.e("ZSLiveRunnable::updateTexImageEvent catch exception ", e2);
                    return;
                }
            case 103:
                try {
                    s.c(getClass().getName() + " MSG_DRAW_ONE_FRAME");
                    n1.p(n1Var);
                    return;
                } catch (Exception e3) {
                    s.e("ZSLiveRunnable::draw one frame Event catch exception ", e3);
                    return;
                }
            case 104:
                try {
                    s.c(getClass().getName() + " MSG_RUN_GPU_THREAD");
                    n1Var.A();
                    return;
                } catch (Exception e4) {
                    s.e("ZSLiveRunnable::run on GPUEvent catch exception ", e4);
                    return;
                }
            default:
                return;
        }
    }
}
