package com.bytedance.android.monitor.lynx.blank;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.blankcheck.UGCBlankViewCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxBlankDetect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect;", "", "()V", "defaultViewHandler", "Lcom/bytedance/android/monitor/lynx/blank/LynxViewChecker;", "asyncCheck", "", "view", "Landroid/view/View;", "type", "", "listener", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "setDefaultHandler", "handler", "Landroid/os/Handler;", "syncCheck", "LynxCheckListener", "LynxInfoListener", "OnLynxBlankCallback", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxBlankDetect {
    public static final LynxBlankDetect a = new LynxBlankDetect();
    private static final LynxViewChecker b = LynxViewChecker.a;

    /* compiled from: LynxBlankDetect.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "", "onDetectCost", "", "view", "Landroid/view/View;", "type", "", "collectDuration", "", "calculateDuration", "onDetectResult", "percent", "", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a(View view, String str, float f);

        void a(View view, String str, long j, long j2);
    }

    private LynxBlankDetect() {
    }

    public final void a(View view, String str, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(view, "view");
        l.d(str, "type");
        UGCBlankViewCheck.a.a(view, str, (r17 & 4) != 0 ? (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast((Object) null, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (UGCBlankViewCheck.a) ZeusTransformUtils.preCheckCast(b, UGCBlankViewCheck.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (r17 & 8) != 0 ? (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, (r17 & 16) != 0 ? (UGCBlankViewCheck.c) ZeusTransformUtils.preCheckCast((Object) null, UGCBlankViewCheck.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (UGCBlankViewCheck.c) ZeusTransformUtils.preCheckCast(new a(cVar2), UGCBlankViewCheck.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (r17 & 32) != 0 ? (UGCBlankViewCheck.d) ZeusTransformUtils.preCheckCast((Object) null, UGCBlankViewCheck.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (UGCBlankViewCheck.d) ZeusTransformUtils.preCheckCast(new b(view, cVar2), UGCBlankViewCheck.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LynxBlankDetect.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J:\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$LynxCheckListener;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "listener", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "(Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;)V", "onResult", "", "view", "Landroid/view/View;", "type", "", "total", "", "validate", "invalidate", "extras", "Lorg/json/JSONObject;", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends UGCBlankViewCheck.c {
        private final c a;

        public a(c cVar) {
            this.a = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.c
        public void a(View view, String str, int i, int i2, int i3, JSONObject jSONObject) {
            l.d(view, "view");
            l.d(str, "type");
            float f = (i2 * 1.0f) / i;
            try {
                c cVar = this.a;
                if (cVar != null) {
                    cVar.a(view, str, f);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: LynxBlankDetect.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$LynxInfoListener;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "view", "Landroid/view/View;", "listener", "Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;", "(Landroid/view/View;Lcom/bytedance/android/monitor/lynx/blank/LynxBlankDetect$OnLynxBlankCallback;)V", "calculateTime", "", "getCalculateTime", "()J", "setCalculateTime", "(J)V", "collectTime", "getCollectTime", "setCollectTime", "onDataCalculateFinish", "", "type", "", "timeMillis", "onDataCollectFinish", "report", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends UGCBlankViewCheck.d {
        private long a;
        private long b;
        private final View c;
        private final c d;

        public b(View view, c cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(view, "view");
            this.c = view;
            this.d = cVar2;
        }

        @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.d
        public void a(String str, long j) {
            l.d(str, "type");
            super.a(str, j);
            this.a = j;
            a(str);
        }

        @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.d
        public void b(String str, long j) {
            l.d(str, "type");
            super.b(str, j);
            this.b = j;
        }

        private final void a(String str) {
            try {
                c cVar = this.d;
                if (cVar != null) {
                    cVar.a(this.c, str, this.b, this.a);
                }
            } catch (Exception unused) {
            }
        }
    }
}
