package q.d.b.e.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import q.d.b.e.a.a;

/* compiled from: OpenDeviceId.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public static String e = "OpenDeviceId library";

    /* renamed from: f, reason: collision with root package name */
    public static boolean f611f;
    public q.d.b.e.a.a b;
    public ServiceConnection c;
    public Context a = null;
    public b d = null;

    /* compiled from: OpenDeviceId.java */
    /* renamed from: q.d.b.e.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class ServiceConnectionC0052a implements ServiceConnection {
        public ServiceConnectionC0052a() {
        }

        @Override // android.content.ServiceConnection
        public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.this.b = a.AbstractBinderC0050a.f(iBinder);
            if (a.this.d != null) {
                a.this.d.a("Deviceid Service Connected", a.this);
            }
            a.this.e("Service onServiceConnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            a.this.b = null;
            a.this.e("Service onServiceDisconnected");
        }
    }

    /* compiled from: OpenDeviceId.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface b<T> {
        void a(T t2, a aVar);
    }

    public int a(Context context, b<String> bVar) {
        Objects.requireNonNull(context, "Context can not be null.");
        this.a = context;
        this.d = bVar;
        this.c = new ServiceConnectionC0052a();
        Intent intent = new Intent();
        intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
        if (this.a.bindService(intent, this.c, 1)) {
            e("bindService Successful!");
            return 1;
        }
        e("bindService Failed!");
        return -1;
    }

    public String b() {
        if (this.a != null) {
            try {
                q.d.b.e.a.a aVar = this.b;
                if (aVar != null) {
                    return aVar.a();
                }
                return null;
            } catch (RemoteException e2) {
                g("getOAID error, RemoteException!");
                e2.printStackTrace();
                return null;
            }
        }
        g("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    public final void e(String str) {
        if (f611f) {
            Log.i(e, str);
        }
    }

    public final void g(String str) {
        if (f611f) {
            Log.e(e, str);
        }
    }

    public boolean h() {
        try {
            if (this.b == null) {
                return false;
            }
            e("Device support opendeviceid");
            return this.b.c();
        } catch (RemoteException unused) {
            g("isSupport error, RemoteException!");
            return false;
        }
    }
}
