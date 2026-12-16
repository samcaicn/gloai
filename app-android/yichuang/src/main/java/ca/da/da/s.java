package ca.da.da;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OpenDeviceIdentifierService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface s extends IInterface {

    /* compiled from: OpenDeviceIdentifierService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends Binder implements s {

        /* compiled from: OpenDeviceIdentifierService.java */
        /* renamed from: ca.da.da.s$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0018a implements s {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f428a;

            public C0018a(IBinder iBinder) {
                this.f428a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f428a;
            }
        }

        public static s a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, s.class)) {
                return (s) ZeusTransformUtils.preCheckCast(queryLocalInterface, s.class, "com.byted.broadcast.lite");
            }
            return new C0018a(iBinder2);
        }
    }
}
