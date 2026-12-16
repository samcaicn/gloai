package ca.da.da;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import ca.da.da.ca.a;
import ca.da.da.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SamsungOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class u extends c<ca.da.da.ca.a> {

    /* compiled from: SamsungOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements v.b<ca.da.da.ca.a, String> {
        public a(u uVar) {
        }

        @Override // ca.da.da.v.b
        public ca.da.da.ca.a a(IBinder iBinder) {
            return a.AbstractBinderC0014a.a((IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, "com.byted.broadcast.lite"));
        }

        @Override // ca.da.da.v.b
        public String a(ca.da.da.ca.a aVar) throws Exception {
            return ((a.AbstractBinderC0014a.C0015a) ZeusTransformUtils.preCheckCast(aVar, a.AbstractBinderC0014a.C0015a.class, "com.byted.broadcast.lite")).a();
        }
    }

    public u() {
        super("com.samsung.android.deviceidservice");
    }

    @Override // ca.da.da.c
    public v.b<ca.da.da.ca.a, String> a() {
        return new a(this);
    }

    @Override // ca.da.da.c
    public Intent c(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        return intent;
    }
}
