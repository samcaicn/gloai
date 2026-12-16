package e.b.b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import e.b.b.d.b;
import e.b.b.w;

/* compiled from: LenovoOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k extends c<e.b.b.d.b> {
    public k() {
        super("com.zui.deviceidservice");
    }

    @Override // e.b.b.c
    public w.b<e.b.b.d.b, String> c() {
        return new a(this);
    }

    @Override // e.b.b.c
    public Intent d(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        return intent;
    }

    /* compiled from: LenovoOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements w.b<e.b.b.d.b, String> {
        public a(k kVar) {
        }

        @Override // e.b.b.w.b
        public String a(e.b.b.d.b bVar) {
            e.b.b.d.b bVar2 = bVar;
            if (bVar2 == null) {
                return null;
            }
            b.a.C0013a c0013a = (b.a.C0013a) bVar2;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                c0013a.a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // e.b.b.w.b
        public e.b.b.d.b a(IBinder iBinder) {
            return b.a.f(iBinder);
        }
    }
}
