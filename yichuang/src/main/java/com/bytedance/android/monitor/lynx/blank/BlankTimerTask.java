package com.bytedance.android.monitor.lynx.blank;

import android.view.View;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.blank.LynxBlankDetect;
import com.bytedance.android.monitor.lynx.blank.a;
import com.bytedance.android.monitor.lynx.data.entity.LynxBlankData;
import com.bytedance.android.monitor.lynx.data.entity.LynxCommonData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BlankTimerTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/BlankTimerTask;", "Ljava/util/TimerTask;", "view", "Lcom/lynx/tasm/LynxView;", "callback", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "(Lcom/lynx/tasm/LynxView;Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "enableRecord", "", "getEnableRecord", "()Z", "setEnableRecord", "(Z)V", "outputValue", "", "run", "", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BlankTimerTask extends TimerTask {
    private final String a;
    private boolean b;
    private double c;
    private final LynxView d;
    private LynxBlankDetect.c e;

    public BlankTimerTask(LynxView lynxView, LynxBlankDetect.c cVar) {
        LynxBlankDetect.c cVar2 = (LynxBlankDetect.c) ZeusTransformUtils.wrapperContextForParams(cVar, LynxBlankDetect.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(lynxView, "view");
        this.d = lynxView;
        this.e = cVar2;
        this.a = "BlankTimerTask";
        this.b = true;
        this.c = 0.05d;
    }

    public final void a(boolean z) {
        this.b = z;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.d.getWidth() == 0 || this.d.getHeight() == 0) {
            return;
        }
        if (a()) {
            LynxViewBlankRecoder.a.a(this.d);
        }
        LynxCommonData d = LynxMonitor.a.a().getC().d(this.d);
        LynxMonitor.a.a().b(d != null ? d.b : null, "blank");
        LynxBlankDetect.a.a((View) ZeusTransformUtils.preCheckCast(this.d, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "", (LynxBlankDetect.c) ZeusTransformUtils.preCheckCast(new a(System.currentTimeMillis()), LynxBlankDetect.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: BlankTimerTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"com/bytedance/android/monitor/lynx/blank/BlankTimerTask$run$1", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "blankData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxBlankData;", "getBlankData", "()Lcom/bytedance/android/monitor/lynx/data/entity/LynxBlankData;", "setBlankData", "(Lcom/bytedance/android/monitor/lynx/data/entity/LynxBlankData;)V", "onDetectCost", "", "view", "Landroid/view/View;", "type", "", "collectDuration", "", "calculateDuration", "onDetectResult", "aView", "percent", "", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements LynxBlankDetect.c {
        final /* synthetic */ long b;
        private LynxBlankData c = new LynxBlankData();

        a(long j) {
            this.b = j;
        }

        @Override // com.bytedance.android.monitor.lynx.blank.LynxBlankDetect.c
        public void a(View view, String str, float f) {
            List<a.C0023a> list;
            l.d(view, "aView");
            l.d(str, "type");
            this.c.a(f);
            this.c.a(view.getHeight());
            this.c.b(view.getWidth());
            this.c.c(kotlin.b_.a.a(view.getAlpha() * 100));
            LynxBlankData lynxBlankData = this.c;
            com.bytedance.android.monitor.lynx.blank.a aVar = (com.bytedance.android.monitor.lynx.blank.a) ZeusTransformUtils.preCheckCast(LynxViewBlankRecoder.a.a().get((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.android.monitor.lynx.blank.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            lynxBlankData.d((aVar == null || (list = aVar.g) == null) ? 0 : list.size());
            if (HybridMonitor.isDebuggable() || f < BlankTimerTask.this.c) {
                LynxViewBlankRecoder.a.a(BlankTimerTask.this.d, f);
                LynxViewBlankRecoder.a.b(BlankTimerTask.this.d);
            }
            LynxBlankDetect.c cVar = BlankTimerTask.this.e;
            if (cVar != null) {
                cVar.a(view, str, f);
            }
        }

        @Override // com.bytedance.android.monitor.lynx.blank.LynxBlankDetect.c
        public void a(View view, String str, long j, long j2) {
            l.d(view, "view");
            l.d(str, "type");
            this.c.a(System.currentTimeMillis() - this.b);
            this.c.b(j);
            this.c.c(j2);
            LynxMonitor.a.a().a((LynxView) ZeusTransformUtils.preCheckCast(view, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c);
            LynxBlankDetect.c cVar = BlankTimerTask.this.e;
            if (cVar != null) {
                cVar.a(view, str, j, j2);
            }
        }
    }

    private final boolean a() {
        return this.b || HybridMonitor.isDebuggable();
    }
}
