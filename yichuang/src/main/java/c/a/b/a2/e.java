package c.a.b.a2;

import androidx.camera.core.impl.DeferrableSurface;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ DeferrableSurface a;
    public final /* synthetic */ String b;

    public /* synthetic */ e(DeferrableSurface deferrableSurface, String str) {
        this.a = deferrableSurface;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b);
    }
}
