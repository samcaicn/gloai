package com.baidu.tiny.yu;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.ZP.c;
import com.baidu.tiny.yu.b;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class a extends Handler {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Map map;
        super.handleMessage(message);
        if (message.what == 1) {
            Intent intent = (Intent) message.getData().getParcelable("intent");
            b.a aVar = (b.a) message.obj;
            map = b.a;
            c cVar = (c) map.get(aVar.a.c);
            if (cVar == null) {
                ab.yu.yu.ab.a.b(Tiny.TAG, "try start a non-exists plugin");
                return;
            }
            try {
                Service service = (Service) cVar.a().loadClass(aVar.b.a).newInstance();
                try {
                    b.b(service, cVar.l.b());
                    service.onCreate();
                } catch (Throwable th) {
                    ab.yu.yu.ab.a.b(Tiny.TAG, th.toString());
                }
                if (intent != null) {
                    service.onStartCommand(intent, 0, 0);
                } else {
                    ab.yu.yu.ab.a.b(Tiny.TAG, "pss.onStartCommand fail.");
                }
            } catch (Throwable th2) {
                ab.yu.yu.ab.a.b(Tiny.TAG, th2.toString());
            }
        }
    }
}
