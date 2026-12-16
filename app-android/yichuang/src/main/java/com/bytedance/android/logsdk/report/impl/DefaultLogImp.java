package com.bytedance.android.logsdk.report.impl;

import com.bytedance.android.logsdk.report.api.ITTLog;
import com.ss.alog.middleware.ALogService;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DefaultLogImp.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/logsdk/report/impl/DefaultLogImp;", "Lcom/bytedance/android/logsdk/report/api/ITTLog;", "()V", "d", "", "tag", "", "msg", "e", "throwable", "", "i", "v", "w", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.b.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultLogImp implements ITTLog {
    @Override // com.bytedance.android.logsdk.report.api.ITTLog
    public void a(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "msg");
        ALogService.vSafely(str, str2);
    }

    @Override // com.bytedance.android.logsdk.report.api.ITTLog
    public void b(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "msg");
        ALogService.dSafely(str, str2);
    }

    @Override // com.bytedance.android.logsdk.report.api.ITTLog
    public void c(String str, String str2) {
        l.d(str, "tag");
        l.d(str2, "msg");
        ALogService.iSafely(str, str2);
    }

    @Override // com.bytedance.android.logsdk.report.api.ITTLog
    public void d(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        ALogService.wSafely(tag, msg);
    }

    @Override // com.bytedance.android.logsdk.report.api.ITTLog
    public void e(String tag, String msg) {
        l.d(tag, "tag");
        l.d(msg, "msg");
        ALogService.eSafely(tag, msg);
    }
}
