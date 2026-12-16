package com.bytedance.android.annie.service.alog;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.log.AnnieLog;
import com.bytedance.android.annie.log.BaseLogModel;
import com.bytedance.android.annie.log.LogLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ALogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/service/alog/ALogger;", "", "()V", "e", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "i", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ALogger {

    /* renamed from: a, reason: collision with root package name */
    public static final ALogger f1693a = new ALogger();

    private ALogger() {
    }

    public final void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        AnnieLog.f1429a.a(new BaseLogModel(str, LogLevel.ERROR, null, str2, 4, null));
    }

    public final void a(String str, Throwable th) {
        l.d(str, "tag");
        AnnieLog.f1429a.a(new BaseLogModel(str, LogLevel.ERROR, th, null, 8, null));
    }

    public final void b(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
        AnnieLog.f1429a.a(new BaseLogModel(str, LogLevel.INFO, null, str2, 4, null));
    }
}
