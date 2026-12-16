package c.a.a.d;

import android.util.Rational;
import androidx.camera.camera2.internal.FocusMeteringControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class v0 implements Runnable {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FocusMeteringAction f18c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rational f19d;

    public /* synthetic */ v0(FocusMeteringControl focusMeteringControl, CallbackToFutureAdapter.Completer completer, FocusMeteringAction focusMeteringAction, Rational rational) {
        this.a = focusMeteringControl;
        this.b = completer;
        this.f18c = focusMeteringAction;
        this.f19d = rational;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.n(this.b, this.f18c, this.f19d);
    }
}
