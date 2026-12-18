package com.mob.commons.a_;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mob.commons.c;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobHandlerThread;
import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class l implements Handler.Callback {
    private static l a = new l();
    private Handler b;

    private l() {
        String str;
        if (TextUtils.isEmpty("M-")) {
            str = null;
        } else {
            str = z.a + a("004?gdidilig");
        }
        this.b = MobHandlerThread.newHandler(str, this);
    }

    public static l a() {
        return a;
    }

    public Handler b() {
        return this.b;
    }

    public Looper c() {
        Handler handler = this.b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    public boolean d(long j, Runnable runnable) {
        return b(1005, j, runnable);
    }

    public void e(long j, Runnable runnable) {
        if (this.b.hasMessages(1007)) {
            return;
        }
        b(1007, j, runnable);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        c cVar;
        try {
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        if (!com.mob.commons.b_.d()) {
            Message obtain = Message.obtain();
            obtain.copyFrom(message);
            this.b.sendMessageDelayed(obtain, 60000L);
            return false;
        }
        int i = message.what;
        if (i != 1003 && i != 1004 && i != 1006) {
            if (i == 1002) {
                c.b bVar = (c.b) message.obj;
                if (bVar != null) {
                    if (!bVar.a) {
                        bVar.a = true;
                    }
                    z.d.execute(bVar);
                    int i2 = message.arg1;
                    Message obtain2 = Message.obtain();
                    obtain2.what = 1002;
                    obtain2.obj = bVar;
                    obtain2.arg1 = i2;
                    a(obtain2, i2 * 1000);
                }
            } else {
                if (i != 1005 && i != 1007) {
                    if ((i >= 10000 || i < -10000) && (cVar = (c) message.obj) != null) {
                        cVar.h();
                    }
                }
                Runnable runnable = (Runnable) message.obj;
                if (runnable != null) {
                    z.c.execute(runnable);
                }
            }
            return false;
        }
        Runnable runnable2 = (Runnable) message.obj;
        if (runnable2 != null) {
            z.d.execute(runnable2);
        }
        return false;
    }

    public <T extends c> void a(long j, T t, int i) {
        int a2 = a((l) t);
        if (i == 1) {
            this.b.removeMessages(a2);
        } else if (i == 2 && this.b.hasMessages(a2)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = a2;
        obtain.obj = t;
        a(obtain, j * 1000);
    }

    public boolean b(long j, Runnable runnable) {
        return a(1004, j * 1000, runnable);
    }

    public void d() {
        this.b.removeMessages(1002);
    }

    private boolean b(int i, long j, Runnable runnable) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = runnable;
        a(obtain, j);
        return true;
    }

    public boolean c(long j, Runnable runnable) {
        return a(1006, j * 1000, runnable);
    }

    public boolean a(long j, Runnable runnable) {
        return a(1003, j * 1000, runnable);
    }

    public void a(long j, int i, c.b bVar) {
        Message obtain = Message.obtain();
        obtain.what = 1002;
        obtain.arg1 = i;
        obtain.obj = bVar;
        a(obtain, j * 1000);
    }

    private boolean a(int i, long j, Runnable runnable) {
        if (this.b.hasMessages(i)) {
            return false;
        }
        b(i, j, runnable);
        return true;
    }

    private <T extends c> int a(T t) {
        int k = t.k();
        return k > 0 ? k + 10000 : k - 10000;
    }

    private void a(Message message, long j) {
        if (j > 0) {
            this.b.sendMessageDelayed(message, j);
        } else {
            this.b.sendMessage(message);
        }
    }

    public static String a(String str) {
        return v.a(str, 100);
    }
}
