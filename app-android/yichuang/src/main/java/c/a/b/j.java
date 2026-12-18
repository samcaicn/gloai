package c.a.b;

import android.content.Context;
import androidx.camera.core.CameraX;
import androidx.camera.core.impl.utils.futures.AsyncFunction;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j implements AsyncFunction {
    public final /* synthetic */ CameraX a;
    public final /* synthetic */ Context b;

    public /* synthetic */ j(CameraX cameraX, Context context) {
        this.a = cameraX;
        this.b = context;
    }

    public final glide.m_.b.a.a.a apply(Object obj) {
        return CameraX.j(this.a, this.b, (Void) obj);
    }
}
