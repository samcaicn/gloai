package com.bytedance.android.annie.service.monitor.hybrid;

import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.ies.web.jsbridge2.s;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IHybridMonitorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/monitor/hybrid/IHybridMonitorService;", "Lcom/bytedance/android/annie/service/IAnnieService;", "provideCommonLifecycleCallbacks", "", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "provideCustomMonitor", "Lcom/bytedance/android/annie/service/monitor/ICustomMonitor;", "provideJsbMonitorService", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.i.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IHybridMonitorService extends IAnnieService {
    List<CommonLifecycle> a();

    List<s> b();

    ICustomMonitor c();
}
