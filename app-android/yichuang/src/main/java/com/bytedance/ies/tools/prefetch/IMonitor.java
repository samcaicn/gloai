package com.bytedance.ies.tools.prefetch;

import com.bytedance.applog.server.Api;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import kotlin.Metadata;

/* compiled from: Interfaces.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J(\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/IMonitor;", "", "onConfigLoaded", "", "succeed", "", "errorMsg", "", "onDataFetched", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", Api.KEY_DURATION, "", "hitState", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess$HitState;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IMonitor {
    void a(PrefetchRequest prefetchRequest, long j, boolean z, PrefetchProcess.b bVar);

    void a(boolean z, String str);
}
