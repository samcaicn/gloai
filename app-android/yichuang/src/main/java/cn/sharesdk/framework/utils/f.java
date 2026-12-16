package cn.sharesdk.framework.utils;

import android.os.Handler;
import android.os.Message;
import com.mob.tools.MobHandlerThread;

/* compiled from: SSDKHandlerThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class f implements Handler.Callback {
    public final Handler a = MobHandlerThread.newHandler(this);

    public void a(int i, int i2, Object obj) {
        Message message = new Message();
        message.what = -1;
        message.arg1 = i;
        message.arg2 = i2;
        message.obj = obj;
        this.a.sendMessage(message);
    }

    public void a(Message message) {
    }

    public abstract void b(Message message);

    public void c() {
        a(0, 0, null);
    }

    public void c(Message message) {
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == -2) {
            c(message);
            return false;
        }
        if (i != -1) {
            b(message);
            return false;
        }
        a(message);
        return false;
    }
}
