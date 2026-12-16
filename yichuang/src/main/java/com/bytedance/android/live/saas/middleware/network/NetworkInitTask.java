package com.bytedance.android.live.saas.middleware.network;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.base.ISdkInitTask;
import com.bytedance.android.live.saas.middleware.network.imp.TTNetDepend;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ttnet.ITTNetDepend;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NetworkInitTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/network/NetworkInitTask;", "Lcom/bytedance/android/live/saas/middleware/base/ISdkInitTask;", "Lcom/bytedance/android/live/saas/middleware/network/NetworkConfig;", "()V", "mApiProcessHook", "Lcom/bytedance/frameworks/baselib/network/http/NetworkParams$ApiProcessHook;", "Lcom/bytedance/ttnet/http/HttpRequestInfo;", "mMonitorProcessHook", "Lcom/bytedance/frameworks/baselib/network/http/NetworkParams$MonitorProcessHook;", "init", "", "app", "Landroid/app/Application;", "params", "unInit", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkInitTask implements ISdkInitTask<NetworkConfig> {
    private final NetworkParams.ApiProcessHook<HttpRequestInfo> mApiProcessHook = (NetworkParams.ApiProcessHook) ZeusTransformUtils.preCheckCast(new NetworkParams.ApiProcessHook<HttpRequestInfo>() { // from class: com.bytedance.android.live.saas.middleware.network.NetworkInitTask$mApiProcessHook$1
        public String addRequestVertifyParams(String url, boolean isAddCommonParam, Object... extra) {
            l.d(url, IHostAction.BUNDLE_URL);
            l.d(extra, "extra");
            return url;
        }

        public void handleApiError(String url, Throwable e, long time, HttpRequestInfo info) {
            l.d(url, IHostAction.BUNDLE_URL);
            l.d(e, "e");
        }

        public void handleApiOk(String url, long time, HttpRequestInfo info) {
            l.d(url, IHostAction.BUNDLE_URL);
        }

        public /* synthetic */ void handleApiError(String str, Throwable th, long j, BaseHttpRequestInfo baseHttpRequestInfo) {
            handleApiError(str, th, j, (HttpRequestInfo) ZeusTransformUtils.preCheckCast(baseHttpRequestInfo, HttpRequestInfo.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void handleApiOk(String str, long j, BaseHttpRequestInfo baseHttpRequestInfo) {
            handleApiOk(str, j, (HttpRequestInfo) ZeusTransformUtils.preCheckCast(baseHttpRequestInfo, HttpRequestInfo.class, "com.byted.broadcast.lite"));
        }

        public String addCommonParams(String url, boolean isApi) {
            l.d(url, IHostAction.BUNDLE_URL);
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog != null) {
                return appLog.addCommonParams(url, isApi);
            }
            return null;
        }

        public void putCommonParams(Map<String, String> params, boolean isApi) {
            Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
            l.d(map, "params");
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog != null) {
                appLog.putCommonParams(map, isApi);
            }
        }

        public void onTryInit() {
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog != null) {
                appLog.tryWaitDeviceInit();
            }
        }

        public Map<String, String> getCommonParamsByLevel(int level) {
            return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }, NetworkParams.ApiProcessHook.class, "com.byted.broadcast.lite");
    private final NetworkParams.MonitorProcessHook<HttpRequestInfo> mMonitorProcessHook = (NetworkParams.MonitorProcessHook) ZeusTransformUtils.preCheckCast(new NetworkParams.MonitorProcessHook<HttpRequestInfo>() { // from class: com.bytedance.android.live.saas.middleware.network.NetworkInitTask$mMonitorProcessHook$1
        public void monitorApiError(long duration, long sendTime, String url, String traceCode, HttpRequestInfo info, Throwable e) {
            l.d(url, IHostAction.BUNDLE_URL);
            l.d(e, "e");
        }

        public void monitorApiOk(long duration, long sendTime, String url, String traceCode, HttpRequestInfo info) {
            l.d(url, IHostAction.BUNDLE_URL);
        }

        public /* synthetic */ void monitorApiError(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
            monitorApiError(j, j2, str, str2, (HttpRequestInfo) ZeusTransformUtils.preCheckCast(baseHttpRequestInfo, HttpRequestInfo.class, "com.byted.broadcast.lite"), th);
        }

        public /* synthetic */ void monitorApiOk(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo) {
            monitorApiOk(j, j2, str, str2, (HttpRequestInfo) ZeusTransformUtils.preCheckCast(baseHttpRequestInfo, HttpRequestInfo.class, "com.byted.broadcast.lite"));
        }
    }, NetworkParams.MonitorProcessHook.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public void unInit() {
    }

    @Override // com.bytedance.android.live.saas.middleware.base.ISdkInitTask
    public /* synthetic */ void init(Application application, NetworkConfig networkConfig) {
        init2((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite"), (NetworkConfig) ZeusTransformUtils.preCheckCast(networkConfig, NetworkConfig.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: init, reason: avoid collision after fix types in other method */
    public void init2(Application app, NetworkConfig params) {
        Application application = (Application) ZeusTransformUtils.wrapperContextForParams(app, Application.class, "com.byted.broadcast.lite");
        l.d(application, "app");
        l.d(params, "params");
        if (params.getBypassOfflineCheck()) {
            TTNetInit.setBypassOfflineCheck(true);
        }
        TTNetInit.setTTNetDepend((ITTNetDepend) ZeusTransformUtils.preCheckCast(TTNetDepend.inst(), ITTNetDepend.class, "com.byted.broadcast.lite"));
        TTNetInit.tryInitTTNet((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), application, this.mApiProcessHook, this.mMonitorProcessHook, (NetworkParams.CommandListener) null, true, new boolean[0]);
    }
}
