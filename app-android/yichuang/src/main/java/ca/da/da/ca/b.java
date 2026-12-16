package ca.da.da.ca;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IDeviceidInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface b extends IInterface {

    /* compiled from: IDeviceidInterface.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends Binder implements b {

        /* compiled from: IDeviceidInterface.java */
        /* renamed from: ca.da.da.ca.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0016a implements b {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f404a;

            public C0016a(IBinder iBinder) {
                this.f404a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f404a;
            }
        }

        public static b a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, b.class)) {
                return (b) ZeusTransformUtils.preCheckCast(queryLocalInterface, b.class, "com.byted.broadcast.lite");
            }
            return new C0016a(iBinder2);
        }
    }
}
