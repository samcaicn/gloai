package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MainDispatchers.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a \u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\b\u0010\u000b\u001a\u00020\fH\u0000\u001a\f\u0010\r\u001a\u00020\u0003*\u00020\u000eH\u0007\u001a\u001a\u0010\u000f\u001a\u00020\u000e*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0082D¢\u0006\b\n\u0000\u0012\u0004\b\u0004\u0010\u0005¨\u0006\u0013"}, d2 = {"FAST_SERVICE_LOADER_PROPERTY_NAME", "", "SUPPORT_MISSING", "", "SUPPORT_MISSING$annotations", "()V", "createMissingDispatcher", "Lkotlinx/coroutines/internal/MissingMainCoroutineDispatcher;", "cause", "", "errorHint", "throwMissingMainDispatcherException", "", "isMissing", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "tryCreateDispatcher", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "factories", "", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class m {
    private static final boolean a = true;

    public static final MainCoroutineDispatcher a(MainDispatcherFactory mainDispatcherFactory, List<? extends MainDispatcherFactory> list) {
        MainDispatcherFactory mainDispatcherFactory2 = (MainDispatcherFactory) ZeusTransformUtils.wrapperContextForParams(mainDispatcherFactory, MainDispatcherFactory.class, "com.byted.broadcast.lite");
        try {
            return mainDispatcherFactory2.createDispatcher((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            return (MainCoroutineDispatcher) ZeusTransformUtils.preCheckCast(a(th, mainDispatcherFactory2.hintOnError()), MainCoroutineDispatcher.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ MissingMainCoroutineDispatcher a(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        }
        return a(th, str);
    }

    private static final MissingMainCoroutineDispatcher a(Throwable th, String str) {
        if (a) {
            return new MissingMainCoroutineDispatcher(th, str);
        }
        if (th != null) {
            throw th;
        }
        a();
        throw null;
    }

    public static final Void a() {
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'"), Throwable.class, "com.byted.broadcast.lite"));
    }
}
