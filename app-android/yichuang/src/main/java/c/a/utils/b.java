package c.a.utils;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommonExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u00060\u0002j\u0002`\u0003¨\u0006\u0006"}, d2 = {"getStackTraceString", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "printStackTraceKN", "", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    public static final String a(Exception exc) {
        l.d(exc, "$this$getStackTraceString");
        String stackTraceString = Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
        l.b(stackTraceString, "Log.getStackTraceString(this)");
        return stackTraceString;
    }
}
