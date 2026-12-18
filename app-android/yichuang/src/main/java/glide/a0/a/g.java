package glide.a0.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface g extends IInterface {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface b {
        void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c {
        public static volatile c b = null;
        public static String c = "request_finish";
        public static String d = "download_start";
        public static String e = "download_finish";

        /* renamed from: f, reason: collision with root package name */
        public static String f19f = "install_start";

        /* renamed from: g, reason: collision with root package name */
        public static String f20g = "install_finish";

        /* renamed from: h, reason: collision with root package name */
        public static String f21h = "7z_unzip_finish";

        /* renamed from: i, reason: collision with root package name */
        public static String f22i = "load_start";

        /* renamed from: j, reason: collision with root package name */
        public static String f23j = "load_finish";

        /* renamed from: k, reason: collision with root package name */
        public static String f24k = "rm_entry_finish";
        public final List<b> a = new ArrayList();

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class a {
            public static int A = 50000;
            public static int a = 1;
            public static int b = 2;
            public static int c = -1;
            public static int d = -2;
            public static int e = 12001;

            /* renamed from: f, reason: collision with root package name */
            public static int f25f = 12002;

            /* renamed from: g, reason: collision with root package name */
            public static int f26g = 12003;

            /* renamed from: h, reason: collision with root package name */
            public static int f27h = 12004;

            /* renamed from: i, reason: collision with root package name */
            public static int f28i = 20000;

            /* renamed from: j, reason: collision with root package name */
            public static int f29j = 21000;

            /* renamed from: k, reason: collision with root package name */
            public static int f30k = 22000;

            /* renamed from: l, reason: collision with root package name */
            public static int f31l = 22001;

            /* renamed from: m, reason: collision with root package name */
            public static int f32m = 22002;

            /* renamed from: n, reason: collision with root package name */
            public static int f33n = 30000;

            /* renamed from: o, reason: collision with root package name */
            public static int f34o = 31000;

            /* renamed from: p, reason: collision with root package name */
            public static int f35p = 32000;

            /* renamed from: q, reason: collision with root package name */
            public static int f36q = 32001;

            /* renamed from: r, reason: collision with root package name */
            public static int f37r = 32002;

            /* renamed from: s, reason: collision with root package name */
            public static int f38s = 32003;

            /* renamed from: t, reason: collision with root package name */
            public static int f39t = 32004;
            public static int u = 32006;
            public static int v = 32007;
            public static int w = 32008;
            public static int x = 40000;
            public static int y = 41000;
            public static int z = 42000;
        }

        public static c a() {
            if (b == null) {
                synchronized (c.class) {
                    b = new c();
                }
            }
            return b;
        }

        public final void b(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            synchronized (this.a) {
                Iterator<b> it = this.a.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(str, jSONObject, jSONObject2, jSONObject3);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    boolean a(String str);

    boolean a(String str, String str2);

    int b(String str);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class a extends Binder implements g {
        public a() {
            attachInterface(this, "com.volcengine.zeus.IPackageManager");
        }

        public static g f() {
            return C0009a.b;
        }

        public static g g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.volcengine.zeus.IPackageManager");
            if (queryLocalInterface != null && (queryLocalInterface instanceof g)) {
                return (g) queryLocalInterface;
            }
            return new C0009a(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface("com.volcengine.zeus.IPackageManager");
                boolean a = a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(a ? 1 : 0);
                return true;
            }
            if (i2 == 2) {
                parcel.enforceInterface("com.volcengine.zeus.IPackageManager");
                int b = b(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(b);
                return true;
            }
            if (i2 != 3) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString("com.volcengine.zeus.IPackageManager");
                return true;
            }
            parcel.enforceInterface("com.volcengine.zeus.IPackageManager");
            boolean a2 = a(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(a2 ? 1 : 0);
            return true;
        }

        /* renamed from: glide.a0.a.g$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class C0009a implements g {
            public static g b;
            public IBinder a;

            public C0009a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // glide.a0.a.g
            public final boolean a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IPackageManager");
                    obtain.writeString(str);
                    if (!this.a.transact(1, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().a(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // glide.a0.a.g
            public final int b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IPackageManager");
                    obtain.writeString(str);
                    if (!this.a.transact(2, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().b(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // glide.a0.a.g
            public final boolean a(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IPackageManager");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.a.transact(3, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().a(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
