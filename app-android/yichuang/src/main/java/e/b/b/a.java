package e.b.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import e.b.b.d.c;
import e.b.b.w;

/* compiled from: ASUSOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a extends c<e.b.b.d.c> {
    public a() {
        super("com.asus.msa.SupplementaryDID");
    }

    @Override // e.b.b.c
    public w.b<e.b.b.d.c, String> c() {
        return new C0010a(this);
    }

    @Override // e.b.b.c
    public Intent d(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        return intent;
    }

    /* compiled from: ASUSOaidImpl.java */
    /* renamed from: e.b.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0010a implements w.b<e.b.b.d.c, String> {
        public C0010a(a aVar) {
        }

        @Override // e.b.b.w.b
        public String a(e.b.b.d.c cVar) {
            e.b.b.d.c cVar2 = cVar;
            if (cVar2 == null) {
                return null;
            }
            c.a.C0014a c0014a = (c.a.C0014a) cVar2;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                c0014a.a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // e.b.b.w.b
        public e.b.b.d.c a(IBinder iBinder) {
            return c.a.f(iBinder);
        }
    }
}
