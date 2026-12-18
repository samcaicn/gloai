package com.bytedance.android.monitor.lynx;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.entity.PvData;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.lynx.blank.BlankTimerTask;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.lynx.data.entity.LynxCommonData;
import com.bytedance.android.monitor.lynx.data.entity.LynxLifecycleData;
import com.bytedance.android.monitor.lynx.data.entity.LynxPerfData;
import com.bytedance.android.monitor.util.g;
import com.bytedance.android.monitor.util.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LynxViewLifeCycleDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/monitor/lynx/LynxViewLifeCycleDelegate;", "Lcom/bytedance/android/monitor/lynx/ILynxViewLifeCycleDelegate;", "()V", "count", "Ljava/util/concurrent/atomic/AtomicInteger;", "mLynxPerfData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxPerfData;", "checkBlankDetect", "", "view", "Lcom/lynx/tasm/LynxView;", "checkInitClickStart", "countAndReport", "getLifeCycleData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "getLynxSettingConfig", "Lcom/bytedance/android/monitor/setting/LynxSettingConfig;", "isEnable", "", "onDestroy", "onFirstLoadPerfReady", "lynxPerfData", "onFirstScreen", "onLoadSuccess", "onPageStart", "url", "", "onPageUpdate", "onReceivedError", "lynxNativeErrorData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData;", "onRuntimeReady", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxViewLifeCycleDelegate implements ILynxViewLifeCycleDelegate {
    private volatile AtomicInteger a = new AtomicInteger();
    private LynxPerfData b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxViewLifeCycleDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<ab> {
        final /* synthetic */ LynxView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LynxView lynxView) {
            super(0);
            this.a = lynxView;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            HybridMonitor.getInstance().wrapTouchTraceCallback((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.monitor.util.b.a((View) ZeusTransformUtils.preCheckCast(this.a, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.monitor.lynx.ILynxViewLifeCycleDelegate
    public void a(String str, LynxView lynxView) {
        l.d(lynxView, "view");
        if (g(lynxView)) {
            LynxCommonData d = LynxMonitor.a.a().getC().d(lynxView);
            if (d == null) {
                d = LynxMonitor.a.a().getC().e(lynxView);
            }
            d.k = Boolean.valueOf(d.a != null);
            if (d != null) {
                d.a = str;
                d.e = i.a();
                d.b = g.a();
            }
            ((LynxLifecycleData) ZeusTransformUtils.preCheckCast(LynxMonitor.a.a().getD().a(lynxView), LynxLifecycleData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(System.currentTimeMillis());
            LynxMonitor.a.a().a(lynxView, new PvData());
            e(lynxView);
            d(lynxView);
            LynxLifecycleData f = f(lynxView);
            if (Build.VERSION.SDK_INT >= 19 && f != null) {
                glide.a(lynxView.isAttachedToWindow());
            }
            if (lynxView.getVisibility() != 0 || f == null) {
                return;
            }
            glide.b(true);
        }
    }

    private final void d(LynxView lynxView) {
        MonitorExecutor.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(lynxView), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void e(LynxView lynxView) {
        LynxMonitorConfig a2 = LynxMonitor.a.a().getB().a(lynxView);
        if (a2 == null || !a2.getD() || !a().b || (!l.a(a2.getE(), "detect_when_detach"))) {
            return;
        }
        LynxCommonData d = LynxMonitor.a.a().getC().d(lynxView);
        String str = d != null ? d.b : null;
        if (lynxView != null) {
            lynxView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(new a(str, lynxView, a2), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: LynxViewLifeCycleDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/monitor/lynx/LynxViewLifeCycleDelegate$checkBlankDetect$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ String a;
        final /* synthetic */ LynxView b;
        final /* synthetic */ LynxMonitorConfig c;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
        }

        a(String str, LynxView lynxView, LynxMonitorConfig lynxMonitorConfig) {
            this.a = str;
            this.b = lynxView;
            this.c = lynxMonitorConfig;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            if (LynxMonitor.a.a().a(this.a, "blank")) {
                if (v != null) {
                    v.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            } else {
                BlankTimerTask blankTimerTask = new BlankTimerTask(this.b, this.c.getJ());
                blankTimerTask.a(true);
                blankTimerTask.run();
                if (v != null) {
                    v.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
    }

    @Override // com.bytedance.android.monitor.lynx.ILynxViewLifeCycleDelegate
    public void a(LynxView lynxView) {
        l.d(lynxView, "view");
        if (g(lynxView)) {
            LynxLifecycleData lynxLifecycleData = (LynxLifecycleData) ZeusTransformUtils.preCheckCast(LynxMonitor.a.a().getD().b(lynxView), LynxLifecycleData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lynxLifecycleData != null) {
                lynxLifecycleData.d(System.currentTimeMillis());
            }
            h(lynxView);
        }
    }

    @Override // com.bytedance.android.monitor.lynx.ILynxViewLifeCycleDelegate
    public void a(LynxPerfData lynxPerfData, LynxView lynxView) {
        l.d(lynxPerfData, "lynxPerfData");
        l.d(lynxView, "view");
        LynxCommonData d = LynxMonitor.a.a().getC().d(lynxView);
        if (d == null) {
            d = LynxMonitor.a.a().getC().e(lynxView);
        }
        JSONObject m = lynxPerfData.getM();
        if (m != null) {
            try {
                d.h = m.getJSONObject("timing").getLong("init_end");
            } catch (Exception unused) {
            }
        }
        if (g(lynxView)) {
            lynxPerfData.a(0);
            com.bytedance.android.monitor.h.b.b("LynxState", "lynx_state = 1");
            this.b = lynxPerfData;
            h(lynxView);
            LynxMonitor.a.a().b(lynxView, lynxPerfData);
        }
    }

    @Override // com.bytedance.android.monitor.lynx.ILynxViewLifeCycleDelegate
    public void b(LynxView lynxView) {
        l.d(lynxView, "view");
        LynxCommonData d = LynxMonitor.a.a().getC().d(lynxView);
        if (d == null) {
            d = LynxMonitor.a.a().getC().e(lynxView);
        }
        String pageVersion = lynxView.getPageVersion();
        l.b(pageVersion, "view.pageVersion");
        d.a(pageVersion);
        String str = d.b;
        if (g(lynxView)) {
            LynxLifecycleData f = f(lynxView);
            if (f != null) {
                glide.b(System.currentTimeMillis());
            }
            LynxMonitorConfig a2 = LynxMonitor.a.a().getB().a(lynxView);
            if (a2 == null || !a2.getD() || !a().b || (!l.a(a2.getE(), "detect_when_load_success")) || LynxMonitor.a.a().a(str, "blank")) {
                return;
            }
            BlankTimerTask blankTimerTask = new BlankTimerTask(lynxView, a2.getJ());
            blankTimerTask.a(true);
            new PthreadTimer("LynxViewLifeCycleDelegate").schedule((TimerTask) ZeusTransformUtils.preCheckCast(blankTimerTask, TimerTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 2000L);
        }
    }

    @Override // com.bytedance.android.monitor.lynx.ILynxViewLifeCycleDelegate
    public void c(LynxView lynxView) {
        l.d(lynxView, "view");
        if (g(lynxView)) {
            LynxLifecycleData f = f(lynxView);
            if (f != null) {
                glide.c(System.currentTimeMillis());
            }
            h(lynxView);
        }
    }

    private final LynxLifecycleData f(LynxView lynxView) {
        return (LynxLifecycleData) ZeusTransformUtils.preCheckCast(LynxMonitor.a.a().getD().b(lynxView), LynxLifecycleData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final boolean g(LynxView lynxView) {
        return LynxMonitor.a.a().a(lynxView);
    }

    private final com.bytedance.android.monitor.i.c a() {
        HybridMonitor hybridMonitor = HybridMonitor.getInstance();
        l.b(hybridMonitor, "HybridMonitor.getInstance()");
        com.bytedance.android.monitor.i.b settingManager = hybridMonitor.getSettingManager();
        l.b(settingManager, "HybridMonitor.getInstance().settingManager");
        com.bytedance.android.monitor.i.c c = settingManager.c();
        l.b(c, "HybridMonitor.getInstanc…settingManager.lynxConfig");
        return c;
    }

    private final void h(LynxView lynxView) {
        this.a.getAndIncrement();
        if (this.a.get() == 3) {
            LynxMonitor.a.a().a(lynxView, this.b);
            this.a.set(0);
        }
    }
}
