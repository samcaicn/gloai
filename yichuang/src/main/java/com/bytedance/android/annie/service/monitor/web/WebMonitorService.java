package com.bytedance.android.annie.service.monitor.web;

import android.view.View;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.ies.web.jsbridge2.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IWebMonitorService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JU\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096\u0001J\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0096\u0001J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012H\u0096\u0001¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/service/monitor/web/WebMonitorService;", "Lcom/bytedance/android/annie/service/monitor/web/IWebMonitorService;", "()V", "provideCustomReport", "", "webView", "Landroid/view/View;", "eventType", "", "url", "category", "Lorg/json/JSONObject;", "metric", "extra", "common", "canSample", "", "provideJsbMonitors", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "view", "provideLifecycleCallbacks", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.i.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebMonitorService implements IWebMonitorService {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ IWebMonitorService f1729a = (IWebMonitorService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IWebMonitorService.class), IWebMonitorService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.service.monitor.web.IWebMonitorService
    public List<IBaseLifecycleCallback> a() {
        return this.f1729a.a();
    }

    @Override // com.bytedance.android.annie.service.monitor.web.IWebMonitorService
    public List<s> a(View view) {
        l.d(view, "view");
        return this.f1729a.a(view);
    }
}
