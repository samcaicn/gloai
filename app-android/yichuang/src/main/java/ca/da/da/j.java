package ca.da.da;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import ca.da.da.ca.b;
import ca.da.da.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LenovoOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class j extends c<ca.da.da.ca.b> {
    public j() {
        super("com.zui.deviceidservice");
    }

    @Override // ca.da.da.c
    public v.b<ca.da.da.ca.b, String> a() {
        return new a(this);
    }

    @Override // ca.da.da.c
    public Intent c(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        return intent;
    }

    /* compiled from: LenovoOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements v.b<ca.da.da.ca.b, String> {
        public a(j jVar) {
        }

        @Override // ca.da.da.v.b
        public String a(ca.da.da.ca.b bVar) throws Exception {
            ca.da.da.ca.b bVar2 = (ca.da.da.ca.b) ZeusTransformUtils.preCheckCast(bVar, ca.da.da.ca.b.class, "com.byted.broadcast.lite");
            if (bVar2 == null) {
                return null;
            }
            b.a.C0016a c0016a = (b.a.C0016a) ZeusTransformUtils.preCheckCast(bVar2, b.a.C0016a.class, "com.byted.broadcast.lite");
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                c0016a.f404a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // ca.da.da.v.b
        public ca.da.da.ca.b a(IBinder iBinder) {
            return b.a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
        }
    }
}
