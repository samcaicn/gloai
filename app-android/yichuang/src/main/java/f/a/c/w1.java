package f.a.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class w1 extends Handler implements i2 {
    public WeakReference<r> a;
    public final /* synthetic */ r b;

    public w1(r rVar, r rVar2) {
        this.b = rVar;
        this.a = new WeakReference<>(rVar2);
    }

    public final void a() {
        boolean z;
        z = this.b.V;
        if (z) {
            return;
        }
        removeMessages(3);
        sendMessageAtFrontOfQueue(obtainMessage(3));
    }

    @Override // f.a.c.i2
    public final void b() {
        synchronized (this) {
            if (this.b.b0() && !hasMessages(2)) {
                sendMessage(obtainMessage(2));
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        r rVar = this.a.get();
        if (rVar == null) {
            s.k("RenderHandler.handleMessage: weak ref is null");
            return;
        }
        s.c(w1.class.getName() + " handleMessage receive one message what is " + i);
        if (i == 1) {
            Looper.myLooper().quit();
            return;
        }
        if (i == 2) {
            try {
                rVar.M();
                return;
            } catch (Exception e2) {
                s.e("LSOLayerRenderRunnable::updateTexImageEvent catch exception ", e2);
                return;
            }
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            rVar.h();
        } else {
            try {
                r.l0(rVar);
            } catch (Exception e3) {
                s.e("LSOLayerRenderRunnable::drawOneFrameEvent catch exception ", e3);
            }
        }
    }
}
