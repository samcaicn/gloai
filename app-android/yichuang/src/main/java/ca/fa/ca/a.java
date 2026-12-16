package ca.fa.ca;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IOpenID.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IInterface {

    /* compiled from: IOpenID.java */
    /* renamed from: ca.fa.ca.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractBinderC0021a extends Binder implements a {

        /* compiled from: IOpenID.java */
        /* renamed from: ca.fa.ca.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static class C0022a implements a {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f439a;

            public C0022a(IBinder iBinder) {
                this.f439a = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f439a;
            }
        }

        public static a a(IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite");
            if (iBinder2 == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.heytap.openid.IOpenID");
            if (queryLocalInterface != null && ZeusTransformUtils.instanceOf(queryLocalInterface, a.class)) {
                return (a) ZeusTransformUtils.preCheckCast(queryLocalInterface, a.class, "com.byted.broadcast.lite");
            }
            return new C0022a(iBinder2);
        }
    }
}
