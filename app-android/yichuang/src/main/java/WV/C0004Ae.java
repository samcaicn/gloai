package WV;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.clearcut.internal.BatchedLogErrorParcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ae, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0004Ae extends AbstractC0406Pr implements InterfaceC2002ue {
    public static final /* synthetic */ int m = 0;
    public final SR l;

    static {
        new AtomicBoolean(false);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [WV.L2, java.lang.Object] */
    public C0004Ae(Context context, SR sr) {
        super(context, AbstractC1128h.k, InterfaceC2284z2.a, new C0380Or(new Object(), Looper.getMainLooper()));
        this.l = sr;
    }

    public final void d(BatchedLogErrorParcelable batchedLogErrorParcelable) {
        if (batchedLogErrorParcelable.a.isEmpty()) {
            new ET().l(Status.e);
            return;
        }
        C1927tT b = C1927tT.b();
        b.d = new C2194xe(this, batchedLogErrorParcelable);
        b.b = new Feature[]{AbstractC0505Tm.a};
        b.a = false;
        b(2, b.a());
    }
}
