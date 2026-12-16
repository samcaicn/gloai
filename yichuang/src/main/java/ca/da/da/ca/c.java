package ca.da.da.ca;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IDidAidlInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface c extends IInterface {

    /* compiled from: IDidAidlInterface.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends Binder implements c {

        /* compiled from: IDidAidlInterface.java */
        /* renamed from: ca.da.da.ca.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0017a implements c {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f405a;

            public C0017a(IBinder iBinder) {
                this.f405a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f405a;
            }
        }

        public static c a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, c.class)) {
                return (c) ZeusTransformUtils.preCheckCast(queryLocalInterface, c.class, "com.byted.broadcast.lite");
            }
            return new C0017a(iBinder2);
        }
    }
}
