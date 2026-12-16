package com.bytedance.android.annie.service.monitor;

import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.web.WebBusinessLifecycleCallback;
import com.bytedance.android.annie.monitor.AnnieHybridJsbMonitor;
import com.bytedance.android.annie.monitor.ISendLogProvider;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.hybrid.HybridMonitorService;
import com.bytedance.android.annie.service.monitor.lynx.LynxMonitorService;
import com.bytedance.android.annie.service.monitor.web.WebMonitorService;
import com.bytedance.android.annie.service.sendlog.ISendLogService;
import com.bytedance.ies.web.jsbridge2.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MonitorInjectHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0006J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u001c\u001a\u00020\u001d¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/annie/service/monitor/MonitorInjectHelper;", "", "()V", "provideAutoCustomReport", "", "view", "Landroid/view/View;", "eventType", "", "url", "category", "Lorg/json/JSONObject;", "metric", "extra", "common", "canSample", "", "provideCommonJsbMonitors", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "provideCommonLifecycleCallbacks", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "provideLynxJsbMonitors", "lynxView", "provideLynxLifecycleCallbacks", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "provideWebJsbMonitors", "provideWebLifecycleCallbacks", "context", "Landroid/content/Context;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.i.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MonitorInjectHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final MonitorInjectHelper f1728a = new MonitorInjectHelper();

    private MonitorInjectHelper() {
    }

    public final List<CommonLifecycle> a() {
        return new HybridMonitorService().a();
    }

    /* compiled from: MonitorInjectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/annie/service/monitor/MonitorInjectHelper$provideCommonJsbMonitors$1", "Lcom/bytedance/android/annie/monitor/ISendLogProvider;", "sendLog", "", "eventName", "", "extra", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.i.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements ISendLogProvider {
        a() {
        }

        @Override // com.bytedance.android.annie.monitor.ISendLogProvider
        public void a(String str, Map<String, String> map) {
            Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "eventName");
            if (map2 != null) {
                ((ISendLogService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ISendLogService.class), ISendLogService.class, "com.byted.broadcast.lite")).a(str, map2);
            }
        }
    }

    public final List<s> b() {
        List<s> c2 = kotlin.collections.s.c(new s[]{(s) ZeusTransformUtils.preCheckCast(new AnnieHybridJsbMonitor((ISendLogProvider) ZeusTransformUtils.preCheckCast(new a(), ISendLogProvider.class, "com.byted.broadcast.lite")), s.class, "com.byted.broadcast.lite")});
        c2.addAll((Collection) ZeusTransformUtils.preCheckCast(new HybridMonitorService().b(), Collection.class, "com.byted.broadcast.lite"));
        return c2;
    }

    public final List<IBaseLifecycleCallback> a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        List<IBaseLifecycleCallback> c2 = kotlin.collections.s.c(new IBaseLifecycleCallback[]{(IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(new WebBusinessLifecycleCallback(context2), IBaseLifecycleCallback.class, "com.byted.broadcast.lite")});
        c2.addAll((Collection) ZeusTransformUtils.preCheckCast(new WebMonitorService().a(), Collection.class, "com.byted.broadcast.lite"));
        return c2;
    }

    public final List<s> a(View view) {
        l.d(view, "view");
        return new WebMonitorService().a(view);
    }

    public final List<IBaseLifecycleCallback> c() {
        return new LynxMonitorService().a();
    }

    public final List<s> b(View view) {
        l.d(view, "lynxView");
        return new LynxMonitorService().a(view);
    }
}
