package com.ss.android.ugc.effectmanager.knadapt;

import c.a.e.a;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: KNLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/ss/android/ugc/effectmanager/knadapt/KNLogger;", "Lbytekn/foundation/logger/ILogger;", "()V", "value", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "logDebug", "", "tag", "", "message", "logError", "exception", "", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class KNLogger implements a {
    public static final KNLogger a = new KNLogger();

    private KNLogger() {
    }

    public boolean a() {
        return EPLog.a.a();
    }

    public void a(String tag, String message) {
        l.d(tag, "tag");
        l.d(message, "message");
        EPLog.a(tag, message);
    }

    public void b(String tag, String message) {
        l.d(tag, "tag");
        l.d(message, "message");
        EPLog.b(tag, message);
    }

    public void a(String tag, String message, Throwable exception) {
        l.d(tag, "tag");
        l.d(message, "message");
        l.d(exception, "exception");
        EPLog.a(tag, message, exception);
    }
}
