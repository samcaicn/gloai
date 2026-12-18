package com.bytedance.android.livesdk;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: SettingsInstaller.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0003¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/SettingsInstaller;", "", "()V", "init", "", "application", "Landroid/content/Context;", "initWithChannel", "channel", "", "isLocalTest", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SettingsInstaller {
    public static final SettingsInstaller a = new SettingsInstaller();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingsInstaller.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/live/setting/LiveSettingConfigBuilder;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function1<com.bytedance.android.live.k.c, ab> {
        final /* synthetic */ Context a;
        final /* synthetic */ IMonitorReport b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, IMonitorReport iMonitorReport) {
            super(1);
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.b = iMonitorReport;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.live.k.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.k.c.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.live.k.c cVar) {
            kotlin.jvm.internal.l.d(cVar, "$receiver");
            cVar.a((com.bytedance.android.live.k.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.k.a() { // from class: com.bytedance.android.livesdk.o.a.1
                public boolean c() {
                    return true;
                }

                public boolean d() {
                    return false;
                }

                public Context getContext() {
                    return a.this.a;
                }

                public boolean a() {
                    return SettingsInstaller.a();
                }

                public e.a b() {
                    return new e.a(true, true, true, true, true);
                }

                public void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                    kotlin.jvm.internal.l.d(str, "serviceName");
                    IMonitorReport iMonitorReport = a.this.b;
                    if (iMonitorReport != null) {
                        iMonitorReport.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
                    }
                }

                public void a(String str, String str2) {
                    kotlin.jvm.internal.l.d(str, "tag");
                    com.bytedance.android.live.core.b_.a.c(str, str2);
                }

                public void b(String str, String str2) {
                    kotlin.jvm.internal.l.d(str, "tag");
                    com.bytedance.android.live.core.b_.a.e(str, str2);
                }

                public void a(String str, Throwable th) {
                    kotlin.jvm.internal.l.d(str, "tag");
                    kotlin.jvm.internal.l.d(th, "throwable");
                    com.bytedance.android.live.core.b_.a.b(str, th);
                }

                public void a(String str, String str2, Throwable th) {
                    kotlin.jvm.internal.l.d(str, "tag");
                    kotlin.jvm.internal.l.d(th, "throwable");
                    com.bytedance.android.live.core.b_.a.b(str, str2, th);
                }

                public void c(String str, String str2) {
                    kotlin.jvm.internal.l.d(str, "tag");
                    kotlin.jvm.internal.l.d(str2, "msg");
                    com.bytedance.android.live.core.b_.a.d(str, str2);
                }

                public void a(String str, Throwable th, String str2) {
                    IMonitorReport iMonitorReport = a.this.b;
                    if (iMonitorReport != null) {
                        iMonitorReport.ensureNotReachHere(th, str2);
                    }
                }
            }, com.bytedance.android.live.k.a.class, "com.byted.broadcast.lite"));
        }
    }

    private SettingsInstaller() {
    }

    public static final /* synthetic */ boolean a() {
        return b();
    }

    @JvmStatic
    public static final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "application");
        com.bytedance.android.live.k.e.a(com.bytedance.android.live.k.c.a.a((Function1) ZeusTransformUtils.preCheckCast(new a(context2, BDLiveSdk.getMonitor()), Function1.class, "com.byted.broadcast.lite")));
    }

    @JvmStatic
    private static final boolean b() {
        if (com.bytedance.android.live.m.e.a(IHostContext.class) == null) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…:class.java\n            )");
        return ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isLocalTest();
    }
}
