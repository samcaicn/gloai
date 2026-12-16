package com.bytedance.android.livesdk.log;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ContextTraceLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003J\f\u0010\u000f\u001a\u00020\u0003*\u00020\u0003H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/log/ContextTraceLogger;", "", "tag", "", "contextPrefix", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "", "message", "e", "i", "t", "throwable", "", "w", "withContext", "livelogger_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ContextTraceLogger {
    private final String a;
    private final String b;

    public ContextTraceLogger(String str, String str2) {
        l.d(str, "tag");
        this.b = str;
        if (str2 == null) {
            str2 = '[' + Integer.toHexString(hashCode()) + ']';
        }
        this.a = str2;
    }

    private final String b(String str) {
        return this.a + ' ' + str;
    }

    public final void a(String str) {
        l.d(str, "message");
        j.b().a(this.b, b(str));
    }
}
