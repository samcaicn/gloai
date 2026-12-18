package glide.a0.a;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.volcengine.zeus.plugin.PluginManager;
import glide.a0.a.g;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface m extends IInterface {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class a extends Binder implements m {

        /* renamed from: glide.a0.a.m$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class C0013a implements m {
            public static m b;
            public IBinder a;

            public C0013a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // glide.a0.a.m
            public final int a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.ServiceConnection");
                    if (!this.a.transact(2, obtain, obtain2, 0) && a.g() != null) {
                        return a.g().a();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // glide.a0.a.m
            public final void e(ComponentName componentName, IBinder iBinder) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.ServiceConnection");
                    if (componentName != null) {
                        obtain.writeInt(1);
                        componentName.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.a.transact(1, obtain, obtain2, 0) && a.g() != null) {
                        a.g().e(componentName, iBinder);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.volcengine.zeus.ServiceConnection");
        }

        public static m f(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.volcengine.zeus.ServiceConnection");
            if (queryLocalInterface != null && (queryLocalInterface instanceof m)) {
                return (m) queryLocalInterface;
            }
            return new C0013a(iBinder);
        }

        public static m g() {
            return C0013a.b;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface("com.volcengine.zeus.ServiceConnection");
                e(parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null, parcel.readStrongBinder());
                parcel2.writeNoException();
                return true;
            }
            if (i2 != 2) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString("com.volcengine.zeus.ServiceConnection");
                return true;
            }
            parcel.enforceInterface("com.volcengine.zeus.ServiceConnection");
            int a = a();
            parcel2.writeNoException();
            parcel2.writeInt(a);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c extends g.a {
        public static volatile c a;

        public static c h() {
            if (a == null) {
                synchronized (c.class) {
                    if (a == null) {
                        a = new c();
                    }
                }
            }
            return a;
        }

        @Override // glide.a0.a.g
        public final boolean a(String str) {
            return PluginManager.getInstance().checkPluginInstalled(str);
        }

        @Override // glide.a0.a.g
        public final int b(String str) {
            return PluginManager.getInstance().getPlugin(str).getVersion();
        }

        @Override // glide.a0.a.g
        public final boolean a(String str, String str2) {
            return PluginManager.getInstance().syncInstall(str, new File(str2));
        }
    }

    int a();

    void e(ComponentName componentName, IBinder iBinder);
}
