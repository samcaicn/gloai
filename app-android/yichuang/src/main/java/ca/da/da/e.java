package ca.da.da;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import ca.da.da.n;
import ca.da.da.v;
import ca.ea.ca.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CommonOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e extends c<ca.ea.ca.a> {
    public e() {
        super("com.mdid.msa");
    }

    @Override // ca.da.da.c, ca.da.da.n
    public n.a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String packageName = context2.getPackageName();
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", packageName);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            ZeusTransformUtils.startService(context2, intent, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.a(context2);
    }

    @Override // ca.da.da.c
    public Intent c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", context2.getPackageName());
        return intent;
    }

    @Override // ca.da.da.c
    public v.b<ca.ea.ca.a, String> a() {
        return new a(this);
    }

    /* compiled from: CommonOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements v.b<ca.ea.ca.a, String> {
        public a(e eVar) {
        }

        @Override // ca.da.da.v.b
        public String a(ca.ea.ca.a aVar) throws Exception {
            ca.ea.ca.a aVar2 = (ca.ea.ca.a) ZeusTransformUtils.preCheckCast(aVar, ca.ea.ca.a.class, "com.byted.broadcast.lite");
            if (aVar2 == null) {
                return null;
            }
            a.AbstractBinderC0019a.C0020a c0020a = (a.AbstractBinderC0019a.C0020a) ZeusTransformUtils.preCheckCast(aVar2, a.AbstractBinderC0019a.C0020a.class, "com.byted.broadcast.lite");
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                c0020a.f438a.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // ca.da.da.v.b
        public ca.ea.ca.a a(IBinder iBinder) {
            return a.AbstractBinderC0019a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
        }
    }
}
