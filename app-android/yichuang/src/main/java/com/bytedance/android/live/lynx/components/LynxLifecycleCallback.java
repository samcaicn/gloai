package com.bytedance.android.live.lynx.components;

import android.util.Log;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.k;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.j;
import com.lynx.tasm.m;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxLifecycleCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0016J\u001a\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LynxLifecycleCallback;", "", "()V", "logLynxLifecycle", "", "period", "", "onBeforeLynxInstanceCreated", "builder", "Lcom/lynx/tasm/LynxViewBuilder;", "onBeforeTemplateRender", "lynxView", "Lcom/lynx/tasm/LynxView;", IHostAction.BUNDLE_URL, "path", "onFirstLoadPerfReady", "metric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onLoadFailed", "message", "onLoadSuccess", "onLynxInstanceCreated", "onPageStart", "onPageUpdate", "onReceivedError", "error", "Lcom/lynx/tasm/LynxError;", "info", "onRelease", "onRuntimeReady", "onTemplateLoaded", "isOffline", "", "onUpdatePerfReady", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.components.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LynxLifecycleCallback {
    public static final a a = new a(null);

    public void a(m mVar) {
        l.d(mVar, "builder");
        a("on before lynx instance created");
    }

    public void a(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        a("on lynx instance created");
    }

    public void a(LynxView lynxView, String str, String str2) {
        l.d(lynxView, "lynxView");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "path");
        a("on before template render");
    }

    public void a(LynxView lynxView, boolean z) {
        l.d(lynxView, "lynxView");
        a("on template loaded");
    }

    public void a(LynxView lynxView, String str) {
        l.d(lynxView, "lynxView");
        a("on page start");
    }

    public void b(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        a("on runtime ready");
    }

    public void c(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        a("on load success");
    }

    public void c(LynxView lynxView, String str) {
        l.d(lynxView, "lynxView");
        a("on load failed");
    }

    public void d(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        a("on first screen");
    }

    public void a(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        a("on first load perf ready");
    }

    public void b(LynxView lynxView, String str) {
        l.d(lynxView, "lynxView");
        a("on received error");
    }

    public void a(LynxView lynxView, j jVar) {
        l.d(lynxView, "lynxView");
        a("on received error");
    }

    public void b(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        a("on update perf ready");
    }

    public void a() {
        a("on release");
    }

    private final void a(String str) {
        if (k.a()) {
            Log.i("Lynx-Lifecycle", str);
        }
    }

    /* compiled from: LynxLifecycleCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LynxLifecycleCallback$Companion;", "", "()V", "TAG", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
