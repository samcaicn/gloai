package glide.o_.b;

import java.lang.ref.SoftReference;

/* compiled from: CancelRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a extends SoftReference<d<?>> implements Runnable {
    public a(d dVar) {
        super(dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        d<?> dVar = get();
        if (dVar == null || !dVar.g()) {
            return;
        }
        dVar.a();
    }
}
