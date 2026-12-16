package com.bytedance.android.monitorV2.webview;

import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.dataprocessor.IDataProcessor;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.webview.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: WebNativeDataProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0010H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/WebNativeDataProcessor;", "Lcom/bytedance/android/monitorV2/dataprocessor/IDataProcessor;", "navigationDataManager", "Lcom/bytedance/android/monitorV2/webview/NavigationDataManager;", "(Lcom/bytedance/android/monitorV2/webview/NavigationDataManager;)V", "getNavigationDataManager", "()Lcom/bytedance/android/monitorV2/webview/NavigationDataManager;", "setNavigationDataManager", "process", "", "data", "", "processCommonEvent", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "processCustomEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WebNativeDataProcessor implements IDataProcessor {
    private NavigationDataManager a;

    public WebNativeDataProcessor(NavigationDataManager navigationDataManager) {
        kotlin.jvm.internal.l.d(navigationDataManager, "navigationDataManager");
        this.a = navigationDataManager;
    }

    @Override // com.bytedance.android.monitorV2.dataprocessor.IDataProcessor
    public void a(Object obj) {
        kotlin.jvm.internal.l.d(obj, "data");
        if (ZeusTransformUtils.instanceOf(obj, CommonEvent.class)) {
            a((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (ZeusTransformUtils.instanceOf(obj, CustomEvent.class)) {
            a((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void a(CommonEvent commonEvent) {
        commonEvent.b(com.bytedance.android.monitorV2.util.f.c(commonEvent.getE(), this.a.getD()));
        commonEvent.f().put("jsb_bid", this.a.getC());
        Map<String, Object> f = commonEvent.f();
        c.a a = this.a.getT().a();
        f.put("config_bid", a != null ? a.f : null);
        DataReporter dataReporter = DataReporter.a;
        c.a a2 = this.a.getT().a();
        dataReporter.a(commonEvent, a2 != null ? a2.c : null);
    }

    private final void a(CustomEvent customEvent) {
        c.a a = this.a.getT().a();
        String str = a != null ? a.g : null;
        String u = this.a.getU();
        com.bytedance.android.monitorV2.entity.c a2 = customEvent.getA();
        JSONObject h = a2 != null ? a2.h() : null;
        JSONObject d = this.a.getD();
        com.bytedance.android.monitorV2.util.f.a(h, "virtual_aid", str);
        com.bytedance.android.monitorV2.util.f.a(h, "platform", 0);
        com.bytedance.android.monitorV2.webview.b.b.b e = this.a.getE();
        JSONObject a3 = e != null ? e.a() : null;
        ContainerCommon j = this.a.getT().j();
        JSONObject a4 = j != null ? j.a() : null;
        com.bytedance.android.monitorV2.entity.c a5 = customEvent.getA();
        if (a5 != null) {
            a5.a(u);
        }
        com.bytedance.android.monitorV2.entity.c a6 = customEvent.getA();
        if (a6 != null) {
            a6.a(a3);
        }
        com.bytedance.android.monitorV2.entity.c a7 = customEvent.getA();
        if (a7 != null) {
            a7.c(d);
        }
        com.bytedance.android.monitorV2.entity.c a8 = customEvent.getA();
        if (a8 != null) {
            a8.b(a4);
        }
        customEvent.f().put("jsb_bid", this.a.getC());
        Map<String, Object> f = customEvent.f();
        c.a a9 = this.a.getT().a();
        f.put("config_bid", a9 != null ? a9.f : null);
        DataReporter.a.a(customEvent);
    }
}
