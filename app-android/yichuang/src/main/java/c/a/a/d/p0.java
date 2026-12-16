package c.a.a.d;

import androidx.camera.camera2.internal.FocusMeteringControl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class p0 implements Runnable {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ long b;

    public /* synthetic */ p0(FocusMeteringControl focusMeteringControl, long j) {
        this.a = focusMeteringControl;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l(this.b);
    }
}
