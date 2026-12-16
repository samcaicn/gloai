package com.bytedance.android.annie.service.monitor.hybrid;

import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.ICustomMonitor;
import com.bytedance.ies.web.jsbridge2.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IHybridMonitorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096\u0001J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0001J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0096\u0001¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/service/monitor/hybrid/HybridMonitorService;", "Lcom/bytedance/android/annie/service/monitor/hybrid/IHybridMonitorService;", "()V", "provideCommonLifecycleCallbacks", "", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "provideCustomMonitor", "Lcom/bytedance/android/annie/service/monitor/ICustomMonitor;", "provideJsbMonitorService", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.i.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridMonitorService implements IHybridMonitorService {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ IHybridMonitorService f1725a = (IHybridMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitorService.class), IHybridMonitorService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService
    public List<CommonLifecycle> a() {
        return this.f1725a.a();
    }

    @Override // com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService
    public List<s> b() {
        return this.f1725a.b();
    }

    @Override // com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitorService
    public ICustomMonitor c() {
        return this.f1725a.c();
    }
}
