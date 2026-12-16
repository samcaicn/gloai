package c.a.logger;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PlatformLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lbytekn/foundation/logger/PlatformLogger;", "Lbytekn/foundation/logger/ILogger;", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "logDebug", "", "tag", "", "message", "logError", "exception", "", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PlatformLogger implements ILogger {

    /* renamed from: a, reason: collision with root package name */
    private boolean f282a;

    @Override // c.a.logger.ILogger
    /* renamed from: a, reason: from getter */
    public boolean getF282a() {
        return this.f282a;
    }

    @Override // c.a.logger.ILogger
    public void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "message");
        if (getF282a()) {
            Log.d(str, str2);
        }
    }

    @Override // c.a.logger.ILogger
    public void b(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "message");
        Log.e(str, str2);
    }

    @Override // c.a.logger.ILogger
    public void a(String str, String str2, Throwable th) {
        l.d(str, "tag");
        l.d(str2, "message");
        l.d(th, "exception");
        Log.e(str, str2, th);
    }
}
