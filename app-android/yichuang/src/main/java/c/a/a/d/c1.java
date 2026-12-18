package c.a.a.d;

import androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class c1 implements AsyncFunction {
    public final /* synthetic */ SynchronizedCaptureSessionBaseImpl a;
    public final /* synthetic */ List b;

    public /* synthetic */ c1(SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl, List list) {
        this.a = synchronizedCaptureSessionBaseImpl;
        this.b = list;
    }

    public final glide.m_.b.a.a.a apply(Object obj) {
        return this.a.j(this.b, (List) obj);
    }
}
