package e.b.b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import e.b.b.o;
import e.b.b.w;
import e.c.a.a;

/* compiled from: CommonOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f extends c<e.c.a.a> {
    public f() {
        super("com.mdid.msa");
    }

    @Override // e.b.b.c, e.b.b.o
    public o.a a(Context context) {
        String packageName = context.getPackageName();
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return super.a(context);
    }

    @Override // e.b.b.c
    public w.b<e.c.a.a, String> c() {
        return new a(this);
    }

    @Override // e.b.b.c
    public Intent d(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
        return intent;
    }

    /* compiled from: CommonOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements w.b<e.c.a.a, String> {
        public a(f fVar) {
        }

        @Override // e.b.b.w.b
        public String a(e.c.a.a aVar) {
            e.c.a.a aVar2 = aVar;
            if (aVar2 == null) {
                return null;
            }
            a.AbstractBinderC0016a.C0017a c0017a = (a.AbstractBinderC0016a.C0017a) aVar2;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                c0017a.a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // e.b.b.w.b
        public e.c.a.a a(IBinder iBinder) {
            return a.AbstractBinderC0016a.f(iBinder);
        }
    }
}
