package ca.da.da;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import ca.da.da.ca.c;
import ca.da.da.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ASUSOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a extends c<ca.da.da.ca.c> {
    public a() {
        super("com.asus.msa.SupplementaryDID");
    }

    @Override // ca.da.da.c
    public v.b<ca.da.da.ca.c, String> a() {
        return new C0013a(this);
    }

    @Override // ca.da.da.c
    public Intent c(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        return intent;
    }

    /* compiled from: ASUSOaidImpl.java */
    /* renamed from: ca.da.da.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class C0013a implements v.b<ca.da.da.ca.c, String> {
        public C0013a(a aVar) {
        }

        @Override // ca.da.da.v.b
        public String a(ca.da.da.ca.c cVar) throws Exception {
            ca.da.da.ca.c cVar2 = (ca.da.da.ca.c) ZeusTransformUtils.preCheckCast(cVar, ca.da.da.ca.c.class, "com.byted.broadcast.lite");
            if (cVar2 == null) {
                return null;
            }
            c.a.C0017a c0017a = (c.a.C0017a) ZeusTransformUtils.preCheckCast(cVar2, c.a.C0017a.class, "com.byted.broadcast.lite");
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                c0017a.f405a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // ca.da.da.v.b
        public ca.da.da.ca.c a(IBinder iBinder) {
            return c.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
        }
    }
}
