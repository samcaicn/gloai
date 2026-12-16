package com.bytedance.android.live.saas.middleware.vlog.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.apm.insight.log.ILog;
import com.apm.insight.log.VLog;
import com.apm.insight.log.VLogConfig;
import com.apmplus.sdk.cloudmessage.SDKCloudManager;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.monitor.MonitorContext2B;
import com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.applog.AppLog;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.monitor.cloudmessage.config.SDKIDynamicParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VLogDefaultImp.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u001c\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u001c\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J$\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010 \u001a\u00020\u000eH\u0002J$\u0010!\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J$\u0010#\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J1\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'H\u0016¢\u0006\u0002\u0010)J$\u0010*\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J.\u0010,\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010,\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010-\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010.\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010.\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010.\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/vlog/impl/VLogDefaultImp;", "Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "debug", "", "context", "Landroid/content/Context;", "aLogConfig", "Lcom/bytedance/android/live/saas/middleware/alog/ALogConfig;", "(ZLandroid/content/Context;Lcom/bytedance/android/live/saas/middleware/alog/ALogConfig;)V", "mContext", "mIsDebug", "vLog", "Lcom/apm/insight/log/ILog;", "bundle", "", "priority", "", "tag", "", "Landroid/os/Bundle;", "changeLevel", "level", "d", "msg", "destroy", "e", "tr", "", "flush", "forceLogSharding", "header", "i", "initVLog", "intent", "Landroid/content/Intent;", "json", "release", "stacktrace", "traceElements", "", "Ljava/lang/StackTraceElement;", "(ILjava/lang/String;[Ljava/lang/StackTraceElement;)V", "thread", "Ljava/lang/Thread;", "throwable", v.a, "w", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VLogDefaultImp implements ILogProtocol {
    private final Context mContext;
    private final boolean mIsDebug;
    private ILog vLog;

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void changeLevel(int level) {
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void destroy() {
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void forceLogSharding() {
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void release() {
    }

    public VLogDefaultImp(boolean z, Context context, ALogConfig aLogConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aLogConfig, "aLogConfig");
        this.mIsDebug = z;
        this.mContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        if (aLogConfig.isInitEnable()) {
            Log.e("live init", "VLogDefaultImp: init...");
            initVLog();
        } else {
            Log.e("live init", "VLogDefaultImp: init SKIP");
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, Throwable throwable) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.e(tag, String.valueOf(throwable));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void throwable(int priority, String tag, String msg, Throwable throwable) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.e(tag, String.valueOf(throwable));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.w(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, String msg, Throwable tr) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.w(tag, msg + ' ' + String.valueOf(tr));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void w(String tag, Throwable tr) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.w(tag, String.valueOf(tr));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void v(String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.v(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void flush() {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.syncFlush();
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void intent(int priority, String tag, Intent intent) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, String.valueOf(intent));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void json(int priority, String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void header(int priority, String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void thread(int priority, String tag, Thread thread) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, String.valueOf(thread));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void stacktrace(int priority, String tag, StackTraceElement[] traceElements) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, String.valueOf(traceElements));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void i(String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void bundle(int priority, String tag, Bundle bundle) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.i(tag, String.valueOf(bundle));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.e(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, String msg, Throwable tr) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.e(tag, msg);
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void e(String tag, Throwable tr) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.e(tag, String.valueOf(tr));
        }
    }

    @Override // com.bytedance.android.live.saas.middleware.alog.ILogProtocol
    public void d(String tag, String msg) {
        ILog iLog = this.vLog;
        if (iLog != null) {
            iLog.d(tag, msg);
        }
    }

    private final void initVLog() {
        VLogConfig.Builder builder = new VLogConfig.Builder(this.mContext);
        StringBuilder sb = new StringBuilder();
        Context context = this.mContext;
        sb.append(String.valueOf(context != null ? context.getFilesDir() : null));
        sb.append("/Vlog/");
        final String str = MonitorContext2B.sdkAppId;
        sb.append(MonitorContext2B.sdkAppId);
        VLog.createInstance(builder.setLogDirPath(sb.toString()).setMaxDirSize(5242880).setSubProcessMaxDirSizeRatio(0.1f).setLogFileExpDays(14).build(), MonitorContext2B.sdkAppId);
        final SDKCloudInitConfig.Builder builder2 = SDKCloudInitConfig.builder();
        builder2.aid(MonitorContext2B.sdkAppId);
        builder2.token("31948f5f745444afa3d1f2edddb2b413");
        builder2.context(this.mContext);
        builder2.debugMode(this.mIsDebug);
        builder2.channel(BDLiveSdk.getAppInfo().channel());
        builder2.updateVersionCode(String.valueOf(PluginInfoUtils.INSTANCE.getPluginVersionCode()));
        builder2.setDynamicParams((SDKIDynamicParams) ZeusTransformUtils.preCheckCast(new SDKIDynamicParams() { // from class: com.bytedance.android.live.saas.middleware.vlog.impl.VLogDefaultImp$initVLog$1
            public String getDid() {
                String did;
                IAppLog appLog = BDLiveSdk.appLog();
                return (appLog == null || (did = appLog.getDid()) == null) ? "" : did;
            }

            public String getUserId() {
                String userID = AppLog.getUserID();
                return userID != null ? userID : "";
            }
        }, SDKIDynamicParams.class, "com.byted.broadcast.lite"));
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.live.saas.middleware.vlog.impl.VLogDefaultImp$initVLog$2
            @Override // java.lang.Runnable
            public final void run() {
                SDKCloudManager.getInstance().init(builder2.build());
                VLogDefaultImp.this.vLog = (ILog) ZeusTransformUtils.wrapperContextForParams(VLog.getInstance(str), ILog.class, "com.byted.broadcast.lite");
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }
}
