package ca.ea.ca;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MsaIdInterface.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IInterface {

    /* compiled from: MsaIdInterface.java */
    /* renamed from: ca.ea.ca.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractBinderC0019a extends Binder implements a {

        /* compiled from: MsaIdInterface.java */
        /* renamed from: ca.ea.ca.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0020a implements a {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f438a;

            public C0020a(IBinder iBinder) {
                this.f438a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f438a;
            }
        }

        public static a a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.bun.lib.MsaIdInterface");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, a.class)) {
                return (a) ZeusTransformUtils.preCheckCast(queryLocalInterface, a.class, "com.byted.broadcast.lite");
            }
            return new C0020a(iBinder2);
        }
    }
}
