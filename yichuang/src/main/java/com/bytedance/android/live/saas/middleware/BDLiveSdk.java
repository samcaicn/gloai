package com.bytedance.android.live.saas.middleware;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.dy.saas.utuid.IUtUidStore;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.BaseFunction;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.console.Console;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.live.saas.middleware.sec.ISecSdk;
import com.bytedance.android.live.saas.middleware.store.IFileUtils;
import com.bytedance.android.live.saas.middleware.store.IMiddlewareSharedPref;
import com.bytedance.android.live.saas.middleware.store.SPHelper;
import com.bytedance.android.live.saas.middleware.store.StoreManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: BDLiveSdk.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0019\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u0002H\u001b\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u0001H\u001bH\u0007¢\u0006\u0002\u0010\u001fJ\n\u0010 \u001a\u0004\u0018\u00010!H\u0007J\b\u0010\"\u001a\u00020\u001aH\u0007J\b\u0010#\u001a\u00020$H\u0007J\n\u0010%\u001a\u0004\u0018\u00010&H\u0007J#\u0010'\u001a\u0004\u0018\u0001H\u001b\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001dH\u0007¢\u0006\u0002\u0010(J\n\u0010)\u001a\u0004\u0018\u00010*H\u0007J#\u0010+\u001a\u0004\u0018\u0001H\u001b\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001dH\u0007¢\u0006\u0002\u0010(J\n\u0010,\u001a\u0004\u0018\u00010-H\u0007J\n\u0010.\u001a\u0004\u0018\u00010/H\u0007J\n\u00100\u001a\u0004\u0018\u000101H\u0007J*\u00102\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00103\u001a\u000204H\u0007J\u0014\u00105\u001a\u0002062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\u0002\u001a\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdk;", "", "()V", "TAG", "", "<set-?>", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "appInfo", "appInfo$annotations", "getAppInfo", "()Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "context", "Landroid/content/Context;", "context$annotations", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "extFeatureMap", "", "functionList", "", "Lcom/bytedance/android/live/saas/middleware/base/BaseFunction;", "sdkConfig", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "addFeature", "", "T", "cls", "Ljava/lang/Class;", "inst", "(Ljava/lang/Class;Ljava/lang/Object;)V", "appLog", "Lcom/bytedance/android/live/saas/middleware/applog/IAppLog;", "doInitTask", "fileUtils", "Lcom/bytedance/android/live/saas/middleware/store/IFileUtils;", "getALog", "Lcom/bytedance/android/live/saas/middleware/alog/ILogProtocol;", "getFeature", "(Ljava/lang/Class;)Ljava/lang/Object;", "getHostPermission", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "getImp", "getMonitor", "Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "getSec", "Lcom/bytedance/android/live/saas/middleware/sec/ISecSdk;", "getUtUid", "Lcom/bytedance/android/dy/saas/utuid/IUtUidStore;", "initialize", "async", "", "sp", "Lcom/bytedance/android/live/saas/middleware/store/IMiddlewareSharedPref;", "tableName", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdk {
    public static final String TAG = "BDLiveSdk";
    public static Context context;
    public static final BDLiveSdk INSTANCE = new BDLiveSdk();
    private static IAppInfo appInfo = IAppInfo.INSTANCE.getSTUB();
    private static BDLiveSdkConfig sdkConfig = BDLiveSdkConfig.INSTANCE.getSTUB();
    private static List<BaseFunction<?, Object>> functionList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private static Map<Object, Object> extFeatureMap = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    @JvmStatic
    public static /* synthetic */ void appInfo$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void context$annotations() {
    }

    @JvmStatic
    public static final IMiddlewareSharedPref sp() {
        return sp$default(null, 1, null);
    }

    private BDLiveSdk() {
    }

    public static final IAppInfo getAppInfo() {
        return appInfo;
    }

    public static final Context getContext() {
        Context context2 = context;
        if (context2 == null) {
            l.c("context");
        }
        return context2;
    }

    public static final void setContext(Context context2) {
        Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
        l.d(context3, "<set-?>");
        context = context3;
    }

    public static /* synthetic */ void initialize$default(Context context2, BDLiveSdkConfig bDLiveSdkConfig, IAppInfo iAppInfo, boolean z, int i, Object obj) {
        Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
        IAppInfo iAppInfo2 = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(iAppInfo, IAppInfo.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            z = false;
        }
        initialize(context3, bDLiveSdkConfig, iAppInfo2, z);
    }

    @JvmStatic
    public static final void initialize(Context context2, BDLiveSdkConfig sdkConfig2, IAppInfo appInfo2, boolean async) {
        Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
        IAppInfo iAppInfo = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(appInfo2, IAppInfo.class, "com.byted.broadcast.lite");
        l.d(context3, "context");
        l.d(sdkConfig2, "sdkConfig");
        l.d(iAppInfo, "appInfo");
        context = context3;
        appInfo = iAppInfo;
        sdkConfig = sdkConfig2;
        Console.init(iAppInfo.isDebug());
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(sdkConfig2.getMTaskList(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            BaseFunction<?, Object> baseFunction = (BaseFunction) ZeusTransformUtils.preCheckCast(it.next(), BaseFunction.class, "com.byted.broadcast.lite");
            List<BaseFunction<?, Object>> list = functionList;
            if (baseFunction == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.saas.middleware.base.BaseFunction<*, kotlin.Any>");
            }
            list.add(baseFunction);
        }
    }

    @JvmStatic
    public static final void doInitTask() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(functionList, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            BaseFunction baseFunction = (BaseFunction) ZeusTransformUtils.preCheckCast(it.next(), BaseFunction.class, "com.byted.broadcast.lite");
            ISdkInitTask task = baseFunction.getTask();
            if (task != null) {
                Log.i(TAG, "doInitTask: " + task.getClass().getName());
                baseFunction.getMParams();
                Context context2 = context;
                if (context2 == null) {
                    l.c("context");
                }
                if (context2 == null) {
                    throw new u("null cannot be cast to non-null type android.app.Application");
                }
                Application application = (Application) ZeusTransformUtils.preCheckCast(context2, Application.class, "com.byted.broadcast.lite");
                Object mParams = baseFunction.getMParams();
                if (mParams == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Any");
                }
                task.init(application, mParams);
            }
        }
    }

    @JvmStatic
    public static final <T> void addFeature(Class<T> cls, T inst) {
        if (inst == null || cls == null) {
            return;
        }
        extFeatureMap.put(cls, inst);
    }

    @JvmStatic
    public static final <T> T getFeature(Class<T> cls) {
        l.d(cls, "cls");
        T t = (T) extFeatureMap.get(cls);
        if (t != null) {
            return t;
        }
        return null;
    }

    @JvmStatic
    public static final <T> T getImp(Class<T> cls) {
        l.d(cls, "cls");
        return (T) sdkConfig.getFunctionImp(cls);
    }

    @JvmStatic
    public static final IAppLog appLog() {
        return (IAppLog) ZeusTransformUtils.preCheckCast(sdkConfig.getFunctionImp(IAppLog.class), IAppLog.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final ILogProtocol getALog() {
        return (ILogProtocol) ZeusTransformUtils.preCheckCast(sdkConfig.getFunctionImp(ILogProtocol.class), ILogProtocol.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final IMonitorReport getMonitor() {
        return (IMonitorReport) ZeusTransformUtils.preCheckCast(sdkConfig.getFunctionImp(IMonitorReport.class), IMonitorReport.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final ISecSdk getSec() {
        return (ISecSdk) ZeusTransformUtils.preCheckCast(sdkConfig.getFunctionImp(ISecSdk.class), ISecSdk.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final d getUtUid() {
        return (d) ZeusTransformUtils.preCheckCast(sdkConfig.getFunctionImp(d.class), d.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final IFileUtils fileUtils() {
        return (IFileUtils) ZeusTransformUtils.preCheckCast(StoreManager.INSTANCE, IFileUtils.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ IMiddlewareSharedPref sp$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return sp(str);
    }

    @JvmStatic
    public static final IMiddlewareSharedPref sp(String tableName) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(tableName, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return (IMiddlewareSharedPref) ZeusTransformUtils.preCheckCast(SPHelper.INSTANCE.getDefaultSpHelper(), IMiddlewareSharedPref.class, "com.byted.broadcast.lite");
        }
        return (IMiddlewareSharedPref) ZeusTransformUtils.preCheckCast(new SPHelper(tableName), IMiddlewareSharedPref.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final IHostPermissionWrapper getHostPermission() {
        return sdkConfig.getHostPermission();
    }
}
