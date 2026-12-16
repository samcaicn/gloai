package com.bytedance.android.live.saas.middleware.vlog;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.alog.impl.DebugInfoLog;
import com.bytedance.android.live.saas.middleware.alog.impl.ImportantLog;
import com.bytedance.android.live.saas.middleware.console.Console;
import com.bytedance.android.live.saas.middleware.vlog.impl.VLogDefaultImp;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: BDLiveVLogSDK2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ \u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/vlog/BDLiveVLogSDK2B;", "", "()V", "TAG", "", "isInternalInit", "", "mLogUtil", "Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "getMLogUtil", "()Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "setMLogUtil", "(Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;)V", "getProp", "key", "aLogService", "init", "", "context", "Landroid/content/Context;", "debug", "aLogConfig", "Lcom/bytedance/android/live/saas/middleware/alog/ALogConfig;", "initALog", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveVLogSDK2B {
    public static final BDLiveVLogSDK2B INSTANCE = new BDLiveVLogSDK2B();
    public static final String TAG = "BDLiveALogSDK";
    private static volatile boolean isInternalInit;
    private static ILogProtocol mLogUtil;

    private BDLiveVLogSDK2B() {
    }

    public final ILogProtocol getMLogUtil() {
        return mLogUtil;
    }

    public final void setMLogUtil(ILogProtocol iLogProtocol) {
        mLogUtil = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(iLogProtocol, ILogProtocol.class, "com.byted.broadcast.lite");
    }

    public final void init(Context context, boolean debug, ALogConfig aLogConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aLogConfig, "aLogConfig");
        ILogProtocol iLogProtocol = (ILogProtocol) ZeusTransformUtils.preCheckCast(new ImportantLog((ILogProtocol) ZeusTransformUtils.preCheckCast(new VLogDefaultImp(debug, context2, aLogConfig), ILogProtocol.class, "com.byted.broadcast.lite")), ILogProtocol.class, "com.byted.broadcast.lite");
        if (l.a(getProp("debug.ttlive.debug.enable", iLogProtocol), "true")) {
            iLogProtocol = (ILogProtocol) ZeusTransformUtils.preCheckCast(new DebugInfoLog(iLogProtocol), ILogProtocol.class, "com.byted.broadcast.lite");
        }
        initALog(iLogProtocol);
    }

    private final void initALog(ILogProtocol aLogService) {
        ILogProtocol iLogProtocol = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(aLogService, ILogProtocol.class, "com.byted.broadcast.lite");
        synchronized (Boolean.valueOf(isInternalInit)) {
            if (!isInternalInit) {
                mLogUtil = iLogProtocol;
                isInternalInit = true;
                Console.i(TAG, "ALog init success");
            }
            ab abVar = ab.a;
        }
    }

    public final String getProp(String key, ILogProtocol aLogService) {
        ILogProtocol iLogProtocol = (ILogProtocol) ZeusTransformUtils.wrapperContextForParams(aLogService, ILogProtocol.class, "com.byted.broadcast.lite");
        l.d(key, "key");
        l.d(iLogProtocol, "aLogService");
        String str = "";
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            Object invoke = forName.getDeclaredMethod("get", String.class).invoke(forName, key);
            if (invoke == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite");
            try {
                iLogProtocol.d(TAG, "key is:" + key + " prop is: " + str2);
                return str2;
            } catch (Exception e) {
                e = e;
                str = str2;
                iLogProtocol.e(TAG, "read the content of build.prop exception.", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                return str;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
