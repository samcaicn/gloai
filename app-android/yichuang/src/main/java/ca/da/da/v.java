package ca.da.da;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CountDownLatch;

/* compiled from: ServiceBlockBinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class v<SERVICE, RESULT> {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f429a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f430b;

    /* renamed from: c, reason: collision with root package name */
    public final b<SERVICE, RESULT> f431c;
    public final Context d;

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        public final CountDownLatch f432a;

        /* renamed from: b, reason: collision with root package name */
        public final b<SERVICE, RESULT> f433b;

        /* renamed from: c, reason: collision with root package name */
        public SERVICE f434c;

        public a(v vVar, CountDownLatch countDownLatch, b<SERVICE, RESULT> bVar) {
            b<SERVICE, RESULT> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.f432a = countDownLatch;
            this.f433b = bVar2;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            String str = m.j;
            String str2 = "ServiceBlockBinder#onServiceConnected " + componentName;
            try {
                this.f434c = this.f433b.a(iBinder2);
                try {
                    this.f432a.countDown();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    String str3 = m.j;
                    try {
                        this.f432a.countDown();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } catch (Throwable th2) {
                    try {
                        this.f432a.countDown();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    throw th2;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            String str = m.j;
            String str2 = "ServiceBlockBinder#onServiceDisconnected" + componentName;
            try {
                this.f432a.countDown();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b<T, RESULT> {
        T a(IBinder iBinder);

        RESULT a(T t) throws Exception;
    }

    public v(Context context, Intent intent, b<SERVICE, RESULT> bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b<SERVICE, RESULT> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f430b = intent;
        this.f431c = bVar2;
        this.f429a = new CountDownLatch(1);
    }

    public RESULT a() {
        Throwable th;
        v<SERVICE, RESULT>.a aVar;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return null;
        }
        try {
            aVar = new a(this, this.f429a, this.f431c);
            ZeusTransformUtils.bindService(this.d, this.f430b, aVar, 1, "com.byted.broadcast.lite");
            this.f429a.await();
            try {
                return this.f431c.a((b<SERVICE, RESULT>) aVar.f434c);
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    a(aVar);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = null;
        }
    }

    public final void a(v<SERVICE, RESULT>.a aVar) {
        if (aVar != null) {
            try {
                ZeusTransformUtils.unbindService(this.d, aVar, "com.byted.broadcast.lite");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
