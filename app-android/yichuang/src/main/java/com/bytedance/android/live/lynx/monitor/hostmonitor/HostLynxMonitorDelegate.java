package com.bytedance.android.live.lynx.monitor.hostmonitor;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.d.c;
import com.bytedance.android.monitor.lynx.b;
import com.bytedance.android.monitor.lynx.c.a.g;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: HostLynxMonitorDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0006H\u0016JV\u0010\"\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010)\u001a\u00020*H\u0016J2\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00101\u001a\u000202H\u0016J\u0018\u00103\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00104\u001a\u000205H\u0016¨\u00066"}, d2 = {"Lcom/bytedance/android/live/lynx/monitor/hostmonitor/HostLynxMonitorDelegate;", "Lcom/bytedance/android/live/lynx/monitor/hostmonitor/IHostLynxMonitorDelegate;", "()V", "addContext", "", "view", "Lcom/lynx/tasm/LynxView;", "key", "", "value", "lynxErrorToMonitorErrorData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData;", "lynxError", "Lcom/lynx/tasm/LynxError;", "onFirstLoadPerfReady", "lynxPerfMetric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onLoadSuccess", "onPageStart", IHostAction.BUNDLE_URL, "onPageUpdate", "onReceiveError", "onReceivedError", "onRuntimeReady", "perfMetricToMonitorPerfData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxPerfData;", "perfMetric", "registerLynxModule", "Lcom/bytedance/android/live/lynx/monitor/hostmonitor/IHostLynxMonitorDelegate$RegisterLynxModuleHelper;", "build", "Lcom/lynx/tasm/LynxViewBuilder;", "registerLynxMonitor", "lynxView", "reportCustom", "eventType", "category", "Lorg/json/JSONObject;", "metric", "extra", "common", "canSample", "", "reportFetchJsbError", "method", "statusCode", "", "message", "reportJsbErrorInfo", "jsbError", "Lcom/bytedance/android/monitor/entity/JsbErrorData;", "reportJsbInfo", "jsbInfo", "Lcom/bytedance/android/monitor/entity/JsbInfoData;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.f.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HostLynxMonitorDelegate implements IHostLynxMonitorDelegate {
    public static final HostLynxMonitorDelegate a = new HostLynxMonitorDelegate();

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void a(LynxView lynxView) {
        l.d(lynxView, "lynxView");
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void b(String str, LynxView lynxView) {
        l.d(lynxView, "view");
    }

    private HostLynxMonitorDelegate() {
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void a(String str, LynxView lynxView) {
        l.d(lynxView, "view");
        b.a.a().d().a(str, lynxView);
    }

    /* compiled from: HostLynxMonitorDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/lynx/monitor/hostmonitor/HostLynxMonitorDelegate$registerLynxModule$helper$1", "Lcom/bytedance/android/live/lynx/monitor/hostmonitor/IHostLynxMonitorDelegate$RegisterLynxModuleHelper;", "setLynxView", "", "view", "Lcom/lynx/tasm/LynxView;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.f.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostLynxMonitorDelegate.a {
        final /* synthetic */ com.bytedance.android.monitor.lynx.jsb.a a;

        a(com.bytedance.android.monitor.lynx.jsb.a aVar) {
            this.a = aVar;
        }

        @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate.a
        public void a(LynxView lynxView) {
            l.d(lynxView, "view");
            this.a.a(lynxView);
        }
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public IHostLynxMonitorDelegate.a a(m mVar) {
        l.d(mVar, "build");
        com.bytedance.android.monitor.lynx.jsb.a aVar = new com.bytedance.android.monitor.lynx.jsb.a();
        a aVar2 = new a(aVar);
        mVar.a("hybridMonitor", LynxMonitorModule.class, aVar);
        return (IHostLynxMonitorDelegate.a) ZeusTransformUtils.preCheckCast(aVar2, IHostLynxMonitorDelegate.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void b(LynxView lynxView) {
        l.d(lynxView, "view");
        b.a.a().d().a(lynxView);
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void a(LynxPerfMetric lynxPerfMetric, LynxView lynxView) {
        l.d(lynxView, "view");
        if (lynxPerfMetric != null) {
            b.a.a().d().a(a.a(lynxPerfMetric), lynxView);
        }
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void c(LynxView lynxView) {
        l.d(lynxView, "view");
        b.a.a().d().b(lynxView);
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void d(LynxView lynxView) {
        l.d(lynxView, "view");
        b.a.a().d().c(lynxView);
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void a(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LYNX_CUSTOM_REPORT_ADD_BIZ;
        l.b(settingKey, "LiveConfigSettingKeys.LYNX_CUSTOM_REPORT_ADD_BIZ");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LY…STOM_REPORT_ADD_BIZ.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            HybridMonitor hybridMonitor = HybridMonitor.getInstance();
            c.a b = new c.a(str).b("webcast");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
            hybridMonitor.customReport(b.a(charSequence == null || charSequence.length() == 0 ? lynxView != null ? lynxView.getTemplateUrl() : null : str2).a(jSONObject).b(jSONObject2).c(jSONObject3).e(jSONObject4 != null ? jSONObject4 : new JSONObject()).a(z).a((com.bytedance.android.monitor.webview.a) null).a());
            return;
        }
        b.a.a().a(lynxView, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, z);
    }

    @Override // com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate
    public void a(LynxView lynxView, String str, String str2, int i, String str3) {
        l.d(lynxView, "view");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "method");
        com.bytedance.android.monitor.lynx.c.a.c cVar = new com.bytedance.android.monitor.lynx.c.a.c();
        cVar.b(str);
        cVar.a(str2);
        cVar.a(i);
        cVar.c(str3);
        b.a.a().a(lynxView, cVar);
    }

    private final g a(LynxPerfMetric lynxPerfMetric) {
        g gVar = new g();
        gVar.a(lynxPerfMetric.getFirsPageLayout());
        gVar.b(lynxPerfMetric.getFirsPageLayout());
        gVar.c(lynxPerfMetric.getTti());
        gVar.d(lynxPerfMetric.getLayout());
        gVar.e(lynxPerfMetric.getDiffRootCreate());
        gVar.f(lynxPerfMetric.getDiffSameRoot());
        gVar.g(lynxPerfMetric.getTasmEndDecodeFinishLoadTemplate());
        gVar.h(lynxPerfMetric.getTasmBinaryDecode());
        gVar.i(lynxPerfMetric.getTasmFinishLoadTemplate());
        gVar.j(lynxPerfMetric.getRenderPage());
        gVar.b(lynxPerfMetric.toJSONObject());
        return gVar;
    }
}
