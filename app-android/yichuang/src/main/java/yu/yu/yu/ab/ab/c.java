package yu.yu.yu.ab.ab;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import yu.yu.yu.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class c {
    public static Intent a;
    public static Context b;
    public static volatile yu.yu.yu.a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class a implements IBinder.DeathRecipient {
        public final IBinder a;
        public final ServiceConnection b;

        public a(IBinder iBinder, ServiceConnection serviceConnection) {
            this.a = iBinder;
            this.b = serviceConnection;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.a.unlinkToDeath(this, 0);
            c.b.unbindService(this.b);
            c.c = null;
            yu.yu.yu.ab.Hx.a a = yu.yu.yu.ab.Hx.a.a();
            a.b.postDelayed(new Runnable() { // from class: yu.yu.yu.ab.ab.-$$Lambda$qqMnn56RyLkCTSBWTJZrRir8j9A
                @Override // java.lang.Runnable
                public final void run() {
                    c.a(c.b, c.a);
                }
            }, 1000L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            c.c = a.AbstractBinderC0003a.a(iBinder);
            try {
                iBinder.linkToDeath(new a(iBinder, this), 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            yu.yu.yu.ab.d.a(5, "MqReport Disconnected");
        }
    }

    public static void a(Context context, Intent intent) {
        b = context;
        a = intent;
        intent.setPackage(context.getPackageName());
        a.setAction("com.baidu.action.mqreport.service");
        b.bindService(a, new b(), 1);
    }
}
