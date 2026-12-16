package e.b.b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import e.b.b.d.a;
import e.b.b.w;

/* compiled from: SamsungOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v extends c<e.b.b.d.a> {

    /* compiled from: SamsungOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements w.b<e.b.b.d.a, String> {
        public a(v vVar) {
        }

        @Override // e.b.b.w.b
        public e.b.b.d.a a(IBinder iBinder) {
            return a.AbstractBinderC0011a.f(iBinder);
        }

        @Override // e.b.b.w.b
        public String a(e.b.b.d.a aVar) {
            return ((a.AbstractBinderC0011a.C0012a) aVar).a();
        }
    }

    public v() {
        super("com.samsung.android.deviceidservice");
    }

    @Override // e.b.b.c
    public w.b<e.b.b.d.a, String> c() {
        return new a(this);
    }

    @Override // e.b.b.c
    public Intent d(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        return intent;
    }
}
