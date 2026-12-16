package c.a.logger;

import c.a.concurrent.SharedReference;
import c.a.concurrent.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: Logger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\"\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lbytekn/foundation/logger/Logger;", "", "()V", "SDK_TAG", "", "value", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "platformLogger", "Lbytekn/foundation/concurrent/SharedReference;", "Lbytekn/foundation/logger/ILogger;", "d", "", "tag", "message", "e", "exception", "", "getTagWithSDK", "setLogger", "logger", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Logger {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f280a = new Logger();

    /* renamed from: b, reason: collision with root package name */
    private static SharedReference<ILogger> f281b = new SharedReference<>(new PlatformLogger());

    private Logger() {
    }

    public final boolean a() {
        return ((ILogger) ZeusTransformUtils.preCheckCast(f281b.a(), ILogger.class, "com.byted.broadcast.lite")).getF282a();
    }

    public final void a(ILogger iLogger) {
        ILogger iLogger2 = (ILogger) ZeusTransformUtils.wrapperContextForParams(iLogger, ILogger.class, "com.byted.broadcast.lite");
        l.d(iLogger2, "logger");
        c.a(f281b, iLogger2);
    }

    public final void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "message");
        if (a()) {
            ((ILogger) ZeusTransformUtils.preCheckCast(f281b.a(), ILogger.class, "com.byted.broadcast.lite")).a(a(str), str2);
        }
    }

    public static /* synthetic */ void a(Logger logger, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        }
        logger.a(str, str2, th);
    }

    public final void a(String str, String str2, Throwable th) {
        l.d(str, "tag");
        l.d(str2, "message");
        if (th != null) {
            ((ILogger) ZeusTransformUtils.preCheckCast(f281b.a(), ILogger.class, "com.byted.broadcast.lite")).a(f280a.a(str), str2, th);
        } else {
            ((ILogger) ZeusTransformUtils.preCheckCast(f281b.a(), ILogger.class, "com.byted.broadcast.lite")).b(((Logger) ZeusTransformUtils.preCheckCast(this, Logger.class, "com.byted.broadcast.lite")).a(str), str2);
        }
    }

    private final String a(String str) {
        return "EPKN.-" + str;
    }
}
