package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.Result;

/* compiled from: FastServiceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"ANDROID_DETECTED", "", "getANDROID_DETECTED", "()Z", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class f {
    private static final boolean a;

    static {
        Object f2;
        try {
            Result.a aVar = Result.a;
            f2 = Result.f(ZeusTransformUtils.forName("android.os.Build", "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(kotlin.p.a(th));
        }
        a = Result.a(f2);
    }

    public static final boolean a() {
        return a;
    }
}
