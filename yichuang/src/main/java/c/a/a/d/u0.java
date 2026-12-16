package c.a.a.d;

import android.util.Rational;
import androidx.camera.camera2.internal.FocusMeteringControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class u0 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ FocusMeteringAction b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Rational f17c;

    public /* synthetic */ u0(FocusMeteringControl focusMeteringControl, FocusMeteringAction focusMeteringAction, Rational rational) {
        this.a = focusMeteringControl;
        this.b = focusMeteringAction;
        this.f17c = rational;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.p(this.b, this.f17c, completer);
    }
}
