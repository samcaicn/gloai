package c.a.d;

import android.view.Surface;
import androidx.camera.view.TextureViewImplementation;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class r implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ TextureViewImplementation a;
    public final /* synthetic */ Surface b;

    public /* synthetic */ r(TextureViewImplementation textureViewImplementation, Surface surface) {
        this.a = textureViewImplementation;
        this.b = surface;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.d(this.b, completer);
    }
}
