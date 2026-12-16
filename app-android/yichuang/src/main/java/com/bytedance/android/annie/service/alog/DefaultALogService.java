package com.bytedance.android.annie.service.alog;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultALogService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/service/alog/DefaultALogService;", "Lcom/bytedance/android/annie/service/alog/IALogService;", "()V", "e", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "i", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DefaultALogService implements IALogService {
    @Override // com.bytedance.android.annie.service.alog.IALogService
    public void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
    }

    @Override // com.bytedance.android.annie.service.alog.IALogService
    public void a(String str, Throwable th) {
    }

    @Override // com.bytedance.android.annie.service.alog.IALogService
    public void b(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
    }
}
