package com.bytedance.frameworks.baselib.network.http;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseHttpRequestInfo<T extends BaseRequestContext> {
    public static final int HTTP_CLIENT_TYPE_CRONET = 0;
    public static final int HTTP_CLIENT_TYPE_OK3 = 1;
    public static final String KEY_COOKIE = "cookie";
    public static final String KEY_EXCEPTION = "ex";
    public static final String KEY_HTTP_CLIENT = "hc";
    public static final String KEY_HTTP_CLIENT_VERSION = "hcv";
    public static final String KEY_USER_AGENT = "ua";
    private static ICreate sCreate = new ICreate() { // from class: com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo.1
        @Override // com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo.ICreate
        public BaseHttpRequestInfo create() {
            return new BaseHttpRequestInfo();
        }
    };
    public long appLevelRequestStart;
    public long beforeAllInterceptors;
    public long completeReadResponse;
    public long connectTime;
    public long dnsTime;
    public JSONObject extraInfo;
    public boolean isSocketReused;
    public long nativePostTaskStartTime;
    public long nativeRequestStartTime;
    public long nativeWaitContext;
    public long pushTime;
    public long receiveTime;
    public long receivedByteCount;
    public int recycleCount;
    public String remoteIp;
    public T reqContext;
    public long requestEnd;
    public String requestHeaders;
    public String requestLog;
    public long requestStart;
    public long responseBack;
    public String responseHeaders;
    public long retryAttempts;
    public long sendTime;
    public long sentByteCount;
    public long sslTime;
    public long totalTime;
    public long ttfbMs;
    public int httpClientType = -1;
    public int fallbackReason = -1;
    public String fallbackMessage = "";
    public boolean downloadFile = false;
    public boolean executeTuringCallback = false;
    public long turingCallbackDuration = -1;
    public boolean bdTuringRetry = false;
    public volatile AtomicBoolean hasReportStreamingApiAll = new AtomicBoolean(false);
    public String contentType = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ICreate {
        BaseHttpRequestInfo create();
    }

    public static BaseHttpRequestInfo createHttpRequestInfo() {
        return sCreate.create();
    }

    public static void setCreate(ICreate iCreate) {
        ICreate iCreate2 = (ICreate) ZeusTransformUtils.wrapperContextForParams(iCreate, ICreate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iCreate2 != null) {
            sCreate = iCreate2;
        }
    }
}
