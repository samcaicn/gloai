package com.android.ttcjpaysdk.base.network;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.network.okhttp.CJPayHSHttpProvider;
import com.android.ttcjpaysdk.base.network.okhttp.CJPayHSHttpService;
import com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback;
import com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest;
import com.android.ttcjpaysdk.base.network.okhttp.CJPayHSInterceptorManager;
import com.android.ttcjpaysdk.base.network.ttnet.CJPayOKHttpRequest;
import com.android.ttcjpaysdk.base.network.ttnet.CJPayTTNetApi;
import com.android.ttcjpaysdk.base.network.ttnet.CJPayTTNetInterceptorManager;
import com.android.ttcjpaysdk.base.network.ttnet.CJPayTTNetRequest;
import com.android.ttcjpaysdk.base.network.ttnet.CJPayTTNetService;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayLoginService;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedString;
import com.ss.android.common.applog.NetUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.e_;
import glide.f_;
import glide.s_;
import glide.u_;
import glide.x_;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayNetworkManager {
    public static final String LoginErrorCode = "PP0010";
    private static final int MAX_LENGTH = 1048576;
    private static final int MAX_RETRY_COUNT = 3;
    private static final int NET_ERROR_CODE = -99;
    private static final String NET_ERROR_MESSAGE = "Network error, please try again";
    private static final int NET_FAILED_WITH_THROWABLE_MSG = -1;
    private static final String TAG = "CJPayNetworkManager";
    private static HandlerThread handlerThread;
    private static Handler workerHandler;
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static boolean isUsingTTNet = true;

    static /* synthetic */ List access$400(Map map) {
        return generateHeaderList((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void access$600(String str, ICJPayCallback iCJPayCallback, JSONObject jSONObject) {
        checkInMainThread(str, (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), jSONObject);
    }

    static /* synthetic */ void access$700(String str, ICJPayCallback iCJPayCallback, JSONObject jSONObject, ac acVar) {
        checkInMainThread(str, (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), jSONObject, acVar);
    }

    static /* synthetic */ void access$800(ICJPayDownloadFileCallback iCJPayDownloadFileCallback) {
        handleDownloadFailure((ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite"));
    }

    static {
        HandlerThread handlerThread2 = new HandlerThread(TAG);
        handlerThread = handlerThread2;
        handlerThread2.start();
        workerHandler = new Handler(handlerThread.getLooper());
    }

    public static void setUsingTTNet(boolean z) {
        isUsingTTNet = z;
    }

    public static ICJPayRequest postForm(String str, Map<String, String> map, Map<String, String> map2, ICJPayCallback iCJPayCallback) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        try {
            CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.network");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            addCommonHeaderParams(map4);
            String url = getUrl(str);
            if (isUsingTTNet) {
                return postFormTTNet(url, map3, map4, iCJPayCallback2);
            }
            return postFormOKHttp(url, map3, map4, iCJPayCallback2);
        } catch (Exception unused) {
            if (iCJPayCallback2 != null) {
                iCJPayCallback2.onFailure(generateFailureInfo(str));
            }
            return null;
        }
    }

    public static <T> ICJPayRequest postForm(String str, Map<String, String> map, Map<String, String> map2, ICJPayNetWorkCallback<T> iCJPayNetWorkCallback) {
        return postForm(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayNetWorkCallback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"), null);
    }

    public static <T> ICJPayRequest postForm(String str, Map<String, String> map, Map<String, String> map2, ICJPayNetWorkCallback<T> iCJPayNetWorkCallback, ICJPayParserCallback iCJPayParserCallback) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayNetWorkCallback iCJPayNetWorkCallback2 = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayNetWorkCallback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        ICJPayParserCallback iCJPayParserCallback2 = (ICJPayParserCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayParserCallback, ICJPayParserCallback.class, "com.byted.broadcast.lite");
        try {
            CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.network");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            addCommonHeaderParams(map4);
            String url = getUrl(str);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iCJPayNetWorkCallback2, iCJPayParserCallback2);
            if (isUsingTTNet) {
                return postFormTTNet(url, map3, map4, anonymousClass1);
            }
            return postFormOKHttp(url, map3, map4, anonymousClass1);
        } catch (Exception unused) {
            if (iCJPayNetWorkCallback2 != null) {
                iCJPayNetWorkCallback2.onFailure("-99", "Network error, please try again");
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass1 implements ICJPayCallback {
        final /* synthetic */ ICJPayNetWorkCallback val$networkCallback;
        final /* synthetic */ ICJPayParserCallback val$payParserCallback;

        AnonymousClass1(ICJPayNetWorkCallback iCJPayNetWorkCallback, ICJPayParserCallback iCJPayParserCallback) {
            ICJPayNetWorkCallback iCJPayNetWorkCallback2 = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayNetWorkCallback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
            ICJPayParserCallback iCJPayParserCallback2 = (ICJPayParserCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayParserCallback, ICJPayParserCallback.class, "com.byted.broadcast.lite");
            this.val$networkCallback = iCJPayNetWorkCallback2;
            this.val$payParserCallback = iCJPayParserCallback2;
        }

        @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
        public void onResponse(final JSONObject jSONObject) {
            try {
                if (jSONObject.has("error_code")) {
                    this.val$networkCallback.onFailure("-99", "Network error, please try again");
                    return;
                }
                final JSONObject optJSONObject = jSONObject.optJSONObject("response");
                if (optJSONObject == null) {
                    final Class cls = (Class) ZeusTransformUtils.preCheckCast(((ParameterizedType) ZeusTransformUtils.preCheckCast((ParameterizedType) ZeusTransformUtils.preCheckCast(this.val$networkCallback.getClass().getGenericInterfaces()[0], ParameterizedType.class, "com.byted.broadcast.lite"), ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments()[0], Class.class, "com.byted.broadcast.lite");
                    ICJPayParserCallback iCJPayParserCallback = this.val$payParserCallback;
                    if (iCJPayParserCallback != null) {
                        iCJPayParserCallback.onParseStart();
                    }
                    CJPayNetworkManager.workerHandler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            final CJPayObject fromJson = CJPayJsonParser.fromJson(jSONObject, (Class<CJPayObject>) cls);
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (AnonymousClass1.this.val$payParserCallback != null) {
                                        AnonymousClass1.this.val$payParserCallback.onParseEnd();
                                    }
                                    AnonymousClass1.this.val$networkCallback.onSuccess(fromJson);
                                }
                            });
                        }
                    });
                    return;
                }
                final Class cls2 = (Class) ZeusTransformUtils.preCheckCast(((ParameterizedType) ZeusTransformUtils.preCheckCast((ParameterizedType) ZeusTransformUtils.preCheckCast(this.val$networkCallback.getClass().getGenericInterfaces()[0], ParameterizedType.class, "com.byted.broadcast.lite"), ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments()[0], Class.class, "com.byted.broadcast.lite");
                ICJPayParserCallback iCJPayParserCallback2 = this.val$payParserCallback;
                if (iCJPayParserCallback2 != null) {
                    iCJPayParserCallback2.onParseStart();
                }
                CJPayNetworkManager.workerHandler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        final CJPayObject fromJson = CJPayJsonParser.fromJson(optJSONObject, (Class<CJPayObject>) cls2);
                        CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AnonymousClass1.this.val$payParserCallback != null) {
                                    AnonymousClass1.this.val$payParserCallback.onParseEnd();
                                }
                                AnonymousClass1.this.val$networkCallback.onSuccess(fromJson);
                            }
                        });
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                this.val$networkCallback.onFailure("-99", "Network error, please try again");
            }
        }

        @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
        public void onFailure(JSONObject jSONObject) {
            this.val$networkCallback.onFailure("-99", "Network error, please try again");
        }
    }

    public static ICJPayRequest postJson(String str, Map<String, String> map, Map<String, String> map2, String str2, ICJPayCallback iCJPayCallback) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        try {
            CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.network");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            addCommonHeaderParams(map4);
            String url = getUrl(str);
            if (isUsingTTNet) {
                return postJsonTTNet(url, map3, map4, new TypedString(str2), str2, iCJPayCallback2);
            }
            return postJsonOKHttp(url, map4, str2, iCJPayCallback2);
        } catch (Exception unused) {
            if (iCJPayCallback2 != null) {
                iCJPayCallback2.onFailure(generateFailureInfo(str));
            }
            return null;
        }
    }

    public static ICJPayRequest get(String str, Map<String, String> map, ICJPayCallback iCJPayCallback) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        try {
            CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.network");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            addCommonHeaderParams(map2);
            String url = getUrl(str);
            if (isUsingTTNet) {
                return getTTNet(url, map2, iCJPayCallback2);
            }
            return getOKHttp(url, map2, iCJPayCallback2);
        } catch (Exception unused) {
            if (iCJPayCallback2 != null) {
                iCJPayCallback2.onFailure(generateFailureInfo(str));
            }
            return null;
        }
    }

    public static void downloadFile(String str, ICJPayDownloadFileCallback iCJPayDownloadFileCallback) {
        downloadFile(str, (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite"), false);
    }

    public static void downloadFile(String str, ICJPayDownloadFileCallback iCJPayDownloadFileCallback, boolean z) {
        ICJPayDownloadFileCallback iCJPayDownloadFileCallback2 = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
        CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.network");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (isUsingTTNet) {
                downloadFileTTNet(str, iCJPayDownloadFileCallback2, z);
            } else {
                downloadFileOKHttp(str, iCJPayDownloadFileCallback2, z);
            }
        } catch (Exception unused) {
            if (iCJPayDownloadFileCallback2 != null) {
                iCJPayDownloadFileCallback2.onFailure();
            }
        }
    }

    public static ICJPayRequest postMultipartTTNet(String str, Map<String, String> map, Map<String, String> map2, byte[] bArr, ICJPayCallback iCJPayCallback) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) ZeusTransformUtils.preCheckCast(CJPayTTNetService.createRetrofitService(str, CJPayTTNetApi.class), CJPayTTNetApi.class, "com.byted.broadcast.lite");
        addCommonHeaderParams(map4);
        if (cJPayTTNetApi == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("img_data", new TypedByteArray("application/octet-stream", bArr, new String[0]));
        Call<String> postMultiPart = cJPayTTNetApi.postMultiPart(1048576, str, map3, generateHeaderList(map4), linkedHashMap);
        postMultiPart.enqueue(new Callback<String>(iCJPayCallback2, str) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.2
            final /* synthetic */ String val$baseUrl;
            final /* synthetic */ ICJPayCallback val$callback;

            {
                this.val$callback = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback2, ICJPayCallback.class, "com.byted.broadcast.lite");
                this.val$baseUrl = str;
            }

            public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                ICJPayCallback iCJPayCallback3 = this.val$callback;
                if (iCJPayCallback3 != null) {
                    try {
                        iCJPayCallback3.onResponse(new JSONObject((String) ZeusTransformUtils.preCheckCast(ssResponse.body(), String.class, "com.byted.broadcast.lite")));
                    } catch (JSONException unused) {
                        this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl));
                    }
                }
            }

            public void onFailure(Call<String> call, Throwable th) {
                ICJPayCallback iCJPayCallback3 = this.val$callback;
                if (iCJPayCallback3 != null) {
                    iCJPayCallback3.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl));
                }
            }
        });
        return new CJPayTTNetRequest(postMultiPart);
    }

    private static ICJPayRequest postJsonTTNet(String str, Map<String, String> map, Map<String, String> map2, TypedString typedString, String str2, ICJPayCallback iCJPayCallback) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) ZeusTransformUtils.preCheckCast(CJPayTTNetService.createRetrofitService(str, CJPayTTNetApi.class), CJPayTTNetApi.class, "com.byted.broadcast.lite");
        if (cJPayTTNetApi == null) {
            return null;
        }
        if (map4 != null) {
            map4.put("Content-Type", "application/json");
        }
        Call<String> postBody = cJPayTTNetApi.postBody(1048576, str, map3, typedString, generateHeaderList(map4));
        postBody.enqueue(new AnonymousClass3(iCJPayCallback2, str2, map4, cJPayTTNetApi, str, map3, typedString));
        return new CJPayTTNetRequest(postBody);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass3 implements Callback<String> {
        Callback<String> callbackThis;
        private int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ TypedString val$body;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$headerMap;
        final /* synthetic */ CJPayTTNetApi val$netWorkApi;
        final /* synthetic */ Map val$queryMap;
        final /* synthetic */ String val$rawParams;

        AnonymousClass3(ICJPayCallback iCJPayCallback, String str, Map map, CJPayTTNetApi cJPayTTNetApi, String str2, Map map2, TypedString typedString) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            CJPayTTNetApi cJPayTTNetApi2 = (CJPayTTNetApi) ZeusTransformUtils.wrapperContextForParams(cJPayTTNetApi, CJPayTTNetApi.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$rawParams = str;
            this.val$headerMap = map3;
            this.val$netWorkApi = cJPayTTNetApi2;
            this.val$baseUrl = str2;
            this.val$queryMap = map4;
            this.val$body = typedString;
            this.retryCount = 0;
            this.callbackThis = this;
        }

        static /* synthetic */ int access$308(AnonymousClass3 anonymousClass3) {
            int i = anonymousClass3.retryCount;
            anonymousClass3.retryCount = i + 1;
            return i;
        }

        /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$3$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ SsResponse val$response;

            AnonymousClass1(SsResponse ssResponse) {
                this.val$response = ssResponse;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    final JSONObject jSONObject = new JSONObject((String) ZeusTransformUtils.preCheckCast(this.val$response.body(), String.class, "com.byted.broadcast.lite"));
                    try {
                        JSONObject optJSONObject = jSONObject.optJSONObject("response");
                        if (!CJPayNetworkManager.isNeedNoSenseLogin(optJSONObject.optString("code", ""))) {
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass3.this.val$callback.onResponse(jSONObject);
                                }
                            });
                        } else if (AnonymousClass3.this.retryCount >= 2) {
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass3.this.val$callback.onResponse(jSONObject);
                                }
                            });
                        } else {
                            AnonymousClass3.access$308(AnonymousClass3.this);
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("pass_params").optJSONObject("ext");
                            String optString = optJSONObject2.optString("merchantId", "");
                            String optString2 = optJSONObject2.optString("merchantAppId", "");
                            String optString3 = optJSONObject2.optString("tagAid", "");
                            String optString4 = optJSONObject2.optString("loginMode", "");
                            String optString5 = optJSONObject2.optString("loginExt", "");
                            JSONObject jSONObject2 = new JSONObject(AnonymousClass3.this.val$rawParams);
                            String optString6 = jSONObject2.optString("method");
                            String optString7 = jSONObject2.optString("method");
                            String str = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(AnonymousClass3.this.val$headerMap.get("x-from"), CharSequence.class, "com.byted.broadcast.lite")) ? "native" : "h5";
                            AnonymousClass3.this.val$headerMap.remove("x-from");
                            ((ICJPayLoginService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayLoginService.class), ICJPayLoginService.class, "com.byted.broadcast.lite")).senselessLogin(CJPayHostInfo.applicationContext, optString, optString2, CJPayHostInfo.did, CJPayHostInfo.aid, optString3, optString4, optString5, optString6, str, optString7, new ITTCJPayCallback() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.1
                                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                public void onResponse(JSONObject jSONObject3) {
                                    if (jSONObject3.optInt("code") != 0) {
                                        CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AnonymousClass3.this.val$callback.onResponse(jSONObject);
                                            }
                                        });
                                    } else {
                                        AnonymousClass3.this.val$netWorkApi.postBody(1048576, AnonymousClass3.this.val$baseUrl, AnonymousClass3.this.val$queryMap, AnonymousClass3.this.val$body, CJPayNetworkManager.access$400(AnonymousClass3.this.val$headerMap)).enqueue(AnonymousClass3.this.callbackThis);
                                    }
                                }

                                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                public void onFailure(JSONObject jSONObject3) {
                                    CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass3.this.val$callback.onResponse(jSONObject);
                                        }
                                    });
                                }
                            });
                        }
                    } catch (Exception unused) {
                        CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.4
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass3.this.val$callback.onResponse(jSONObject);
                            }
                        });
                    }
                } catch (JSONException unused2) {
                    CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.3.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3.this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(AnonymousClass3.this.val$baseUrl, AnonymousClass1.this.val$response.code(), (String) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.val$response.body(), String.class, "com.byted.broadcast.lite")));
                        }
                    });
                }
            }
        }

        public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new AnonymousClass1(ssResponse));
            }
        }

        public void onFailure(Call<String> call, Throwable th) {
            ICJPayCallback iCJPayCallback = this.val$callback;
            if (iCJPayCallback != null) {
                if (th != null) {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl, -1, th.getMessage()));
                } else {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass4 extends CJPayHSINetCallback {
        private int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ String val$body;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$headerMap;

        AnonymousClass4(ICJPayCallback iCJPayCallback, String str, Map map, String str2) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$body = str;
            this.val$headerMap = map2;
            this.val$baseUrl = str2;
            this.retryCount = 0;
        }

        static /* synthetic */ int access$508(AnonymousClass4 anonymousClass4) {
            int i = anonymousClass4.retryCount;
            anonymousClass4.retryCount = i + 1;
            return i;
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleResponse(String str, CJPayHSINetRequest cJPayHSINetRequest, ac acVar) {
            CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new Runnable(this, str, cJPayHSINetRequest2, acVar) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.4.1
                    final /* synthetic */ AnonymousClass4 this$0;
                    final /* synthetic */ String val$content;
                    final /* synthetic */ CJPayHSINetRequest val$req;
                    final /* synthetic */ ac val$response;

                    {
                        CJPayHSINetRequest cJPayHSINetRequest3 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest2, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$req = cJPayHSINetRequest3;
                        this.val$response = acVar;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final JSONObject jSONObject = new JSONObject(this.val$content);
                            try {
                                JSONObject optJSONObject = jSONObject.optJSONObject("response");
                                if (CJPayNetworkManager.isNeedNoSenseLogin(optJSONObject.optString("code", ""))) {
                                    if (this.this$0.retryCount < 2) {
                                        AnonymousClass4.access$508(this.this$0);
                                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("pass_params").optJSONObject("ext");
                                        String optString = optJSONObject2.optString("merchantId", "");
                                        String optString2 = optJSONObject2.optString("merchantAppId", "");
                                        String optString3 = optJSONObject2.optString("tagAid", "");
                                        String optString4 = optJSONObject2.optString("loginMode", "");
                                        String optString5 = optJSONObject2.optString("loginExt", "");
                                        JSONObject jSONObject2 = new JSONObject(this.this$0.val$body);
                                        String optString6 = jSONObject2.optString("method");
                                        String optString7 = jSONObject2.optString("method");
                                        String str2 = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.this$0.val$headerMap.get("x-from"), CharSequence.class, "com.byted.broadcast.lite")) ? "native" : "h5";
                                        this.this$0.val$headerMap.remove("x-from");
                                        ((ICJPayLoginService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayLoginService.class), ICJPayLoginService.class, "com.byted.broadcast.lite")).senselessLogin(CJPayHostInfo.applicationContext, optString, optString2, CJPayHostInfo.did, CJPayHostInfo.aid, optString3, optString4, optString5, optString6, str2, optString7, new ITTCJPayCallback() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.4.1.1
                                            @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                            public void onResponse(JSONObject jSONObject3) {
                                                if (jSONObject3.optInt("code") == 0) {
                                                    AnonymousClass1.this.val$req.execute(false, true);
                                                } else {
                                                    CJPayNetworkManager.access$600(AnonymousClass1.this.this$0.val$baseUrl, AnonymousClass1.this.this$0.val$callback, jSONObject);
                                                }
                                            }

                                            @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                            public void onFailure(JSONObject jSONObject3) {
                                                CJPayNetworkManager.access$600(AnonymousClass1.this.this$0.val$baseUrl, AnonymousClass1.this.this$0.val$callback, jSONObject);
                                            }
                                        });
                                    } else {
                                        CJPayNetworkManager.access$600(this.this$0.val$baseUrl, this.this$0.val$callback, jSONObject);
                                    }
                                } else {
                                    CJPayNetworkManager.access$600(this.this$0.val$baseUrl, this.this$0.val$callback, jSONObject);
                                }
                            } catch (Exception unused) {
                                CJPayNetworkManager.access$700(this.this$0.val$baseUrl, this.this$0.val$callback, jSONObject, this.val$response);
                            }
                        } catch (JSONException unused2) {
                            CJPayNetworkManager.access$700(this.this$0.val$baseUrl, this.this$0.val$callback, null, this.val$response);
                        }
                    }
                });
            }
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleFailure(CJPayHSINetRequest cJPayHSINetRequest) {
            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.4.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass4.this.val$callback != null) {
                        AnonymousClass4.this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(AnonymousClass4.this.val$baseUrl));
                    }
                }
            });
        }
    }

    private static ICJPayRequest postJsonOKHttp(String str, Map<String, String> map, String str2, ICJPayCallback iCJPayCallback) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        try {
            CJPayHSHttpService.newHttpRequest().setResponse(new AnonymousClass4(iCJPayCallback2, str2, map2, str)).batchRun(false).setJsonData(new JSONObject(str2)).setHeaderParams(map2).setUrl(str).build().execute(false, true);
            return null;
        } catch (JSONException unused) {
            if (iCJPayCallback2 == null) {
                return null;
            }
            iCJPayCallback2.onFailure(generateFailureInfo(str));
            return null;
        }
    }

    private static void downloadFileTTNet(String str, ICJPayDownloadFileCallback iCJPayDownloadFileCallback, boolean z) {
        ICJPayDownloadFileCallback iCJPayDownloadFileCallback2 = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
        Uri parse = Uri.parse(str);
        if (parse == null) {
            if (iCJPayDownloadFileCallback2 != null) {
                iCJPayDownloadFileCallback2.onFailure();
                return;
            }
            return;
        }
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) ZeusTransformUtils.preCheckCast(CJPayTTNetService.createRetrofitService(parse.getScheme() + "://" + parse.getHost(), CJPayTTNetApi.class), CJPayTTNetApi.class, "com.byted.broadcast.lite");
        if (cJPayTTNetApi != null) {
            cJPayTTNetApi.downloadFile(str).enqueue(new Callback<TypedInput>(z, iCJPayDownloadFileCallback2) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.5
                final /* synthetic */ ICJPayDownloadFileCallback val$callback;
                final /* synthetic */ boolean val$isCallbackInAsyncThread;

                {
                    this.val$callback = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback2, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
                }

                public void onResponse(Call<TypedInput> call, final SsResponse<TypedInput> ssResponse) {
                    if (this.val$isCallbackInAsyncThread && CJPayNetworkManager.workerHandler != null) {
                        CJPayNetworkManager.workerHandler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AnonymousClass5.this.val$callback != null) {
                                    try {
                                        SsResponse ssResponse2 = ssResponse;
                                        if (ssResponse2 != null && ssResponse2.body() != null) {
                                            InputStream in = ((TypedInput) ZeusTransformUtils.preCheckCast(ssResponse.body(), TypedInput.class, "com.byted.broadcast.lite")).in();
                                            if (in != null) {
                                                AnonymousClass5.this.val$callback.onResponse(in);
                                            }
                                        } else {
                                            AnonymousClass5.this.val$callback.onFailure();
                                        }
                                    } catch (Exception unused) {
                                        AnonymousClass5.this.val$callback.onFailure();
                                    }
                                }
                            }
                        });
                        return;
                    }
                    if (this.val$callback != null) {
                        if (ssResponse != null) {
                            try {
                                if (ssResponse.body() != null) {
                                    InputStream in = ((TypedInput) ZeusTransformUtils.preCheckCast(ssResponse.body(), TypedInput.class, "com.byted.broadcast.lite")).in();
                                    if (in != null) {
                                        this.val$callback.onResponse(in);
                                    }
                                }
                            } catch (Exception unused) {
                                this.val$callback.onFailure();
                                return;
                            }
                        }
                        this.val$callback.onFailure();
                    }
                }

                public void onFailure(Call<TypedInput> call, Throwable th) {
                    th.printStackTrace();
                    ICJPayDownloadFileCallback iCJPayDownloadFileCallback3 = this.val$callback;
                    if (iCJPayDownloadFileCallback3 != null) {
                        iCJPayDownloadFileCallback3.onFailure();
                    }
                }
            });
        }
    }

    private static void downloadFileOKHttp(String str, ICJPayDownloadFileCallback iCJPayDownloadFileCallback, boolean z) {
        ICJPayDownloadFileCallback iCJPayDownloadFileCallback2 = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            handleDownloadFailure(iCJPayDownloadFileCallback2);
            return;
        }
        x okHttpClient = CJPayHSHttpProvider.getInstance().getOkHttpClient();
        if (okHttpClient != null) {
            try {
                okHttpClient.a(new aa.a().a(str).c()).a(new f(iCJPayDownloadFileCallback2, z) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.6
                    final /* synthetic */ ICJPayDownloadFileCallback val$callback;
                    final /* synthetic */ boolean val$isCallbackInAsyncThread;

                    {
                        this.val$callback = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback2, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
                        this.val$isCallbackInAsyncThread = z;
                    }

                    public void onFailure(e eVar, IOException iOException) {
                        CJPayNetworkManager.access$800(this.val$callback);
                    }

                    public void onResponse(e eVar, final ac acVar) {
                        if (!this.val$isCallbackInAsyncThread) {
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (AnonymousClass6.this.val$callback != null) {
                                        if (acVar.h() != null) {
                                            AnonymousClass6.this.val$callback.onResponse(acVar.h().d());
                                        } else {
                                            AnonymousClass6.this.val$callback.onFailure();
                                        }
                                    }
                                }
                            });
                        } else if (this.val$callback != null) {
                            if (acVar.h() != null) {
                                this.val$callback.onResponse(acVar.h().d());
                            } else {
                                this.val$callback.onFailure();
                            }
                        }
                    }
                });
                return;
            } catch (Exception unused) {
                handleDownloadFailure(iCJPayDownloadFileCallback2);
                return;
            }
        }
        handleDownloadFailure(iCJPayDownloadFileCallback2);
    }

    private static void handleDownloadFailure(ICJPayDownloadFileCallback iCJPayDownloadFileCallback) {
        handler.post(new Runnable((ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayDownloadFileCallback, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite")) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.7
            final /* synthetic */ ICJPayDownloadFileCallback val$callback;

            {
                this.val$callback = (ICJPayDownloadFileCallback) ZeusTransformUtils.wrapperContextForParams(r3, ICJPayDownloadFileCallback.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public void run() {
                ICJPayDownloadFileCallback iCJPayDownloadFileCallback2 = this.val$callback;
                if (iCJPayDownloadFileCallback2 != null) {
                    iCJPayDownloadFileCallback2.onFailure();
                }
            }
        });
    }

    private static ICJPayRequest postFormTTNet(String str, Map<String, String> map, Map<String, String> map2, ICJPayCallback iCJPayCallback) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) ZeusTransformUtils.preCheckCast(CJPayTTNetService.createRetrofitService(str, CJPayTTNetApi.class), CJPayTTNetApi.class, "com.byted.broadcast.lite");
        if (cJPayTTNetApi == null) {
            return null;
        }
        Call<String> doPost = cJPayTTNetApi.doPost(1048576, str, null, map3, generateHeaderList(map4));
        doPost.enqueue(new AnonymousClass8(iCJPayCallback2, map3, map4, cJPayTTNetApi, str));
        return new CJPayTTNetRequest(doPost);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass8 implements Callback<String> {
        private final Callback<String> callbackThis;
        private int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$fieldMap;
        final /* synthetic */ Map val$headerMap;
        final /* synthetic */ CJPayTTNetApi val$netWorkApi;

        AnonymousClass8(ICJPayCallback iCJPayCallback, Map map, Map map2, CJPayTTNetApi cJPayTTNetApi, String str) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            CJPayTTNetApi cJPayTTNetApi2 = (CJPayTTNetApi) ZeusTransformUtils.wrapperContextForParams(cJPayTTNetApi, CJPayTTNetApi.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$fieldMap = map3;
            this.val$headerMap = map4;
            this.val$netWorkApi = cJPayTTNetApi2;
            this.val$baseUrl = str;
            this.retryCount = 0;
            this.callbackThis = this;
        }

        static /* synthetic */ int access$908(AnonymousClass8 anonymousClass8) {
            int i = anonymousClass8.retryCount;
            anonymousClass8.retryCount = i + 1;
            return i;
        }

        /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$8$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ SsResponse val$response;

            AnonymousClass1(SsResponse ssResponse) {
                this.val$response = ssResponse;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    final JSONObject jSONObject = new JSONObject((String) ZeusTransformUtils.preCheckCast(this.val$response.body(), String.class, "com.byted.broadcast.lite"));
                    try {
                        JSONObject optJSONObject = jSONObject.optJSONObject("response");
                        if (!CJPayNetworkManager.isNeedNoSenseLogin(optJSONObject.optString("code", ""))) {
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass8.this.val$callback.onResponse(jSONObject);
                                }
                            });
                        } else if (AnonymousClass8.this.retryCount >= 2) {
                            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass8.this.val$callback.onResponse(jSONObject);
                                }
                            });
                        } else {
                            AnonymousClass8.access$908(AnonymousClass8.this);
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("pass_params").optJSONObject("ext");
                            String optString = optJSONObject2.optString("merchantId", "");
                            String optString2 = optJSONObject2.optString("merchantAppId", "");
                            String optString3 = optJSONObject2.optString("tagAid", "");
                            String optString4 = optJSONObject2.optString("loginMode", "");
                            String optString5 = optJSONObject2.optString("loginExt", "");
                            String str = (String) ZeusTransformUtils.preCheckCast(AnonymousClass8.this.val$fieldMap.get("method"), String.class, "com.byted.broadcast.lite");
                            String str2 = (String) ZeusTransformUtils.preCheckCast(AnonymousClass8.this.val$fieldMap.get("method"), String.class, "com.byted.broadcast.lite");
                            String str3 = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(AnonymousClass8.this.val$headerMap.get("x-from"), CharSequence.class, "com.byted.broadcast.lite")) ? "native" : "h5";
                            AnonymousClass8.this.val$headerMap.remove("x-from");
                            ((ICJPayLoginService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayLoginService.class), ICJPayLoginService.class, "com.byted.broadcast.lite")).senselessLogin(CJPayHostInfo.applicationContext, optString, optString2, CJPayHostInfo.did, CJPayHostInfo.aid, optString3, optString4, optString5, str, str3, str2, new ITTCJPayCallback() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.1
                                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                public void onResponse(JSONObject jSONObject2) {
                                    if (jSONObject2.optInt("code") != 0) {
                                        CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AnonymousClass8.this.val$callback.onResponse(jSONObject);
                                            }
                                        });
                                    } else {
                                        AnonymousClass8.this.val$netWorkApi.doPost(1048576, AnonymousClass8.this.val$baseUrl, null, AnonymousClass8.this.val$fieldMap, CJPayNetworkManager.access$400(AnonymousClass8.this.val$headerMap)).enqueue(AnonymousClass8.this.callbackThis);
                                    }
                                }

                                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                                public void onFailure(JSONObject jSONObject2) {
                                    CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass8.this.val$callback.onResponse(jSONObject);
                                        }
                                    });
                                }
                            });
                        }
                    } catch (Exception unused) {
                        CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.4
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass8.this.val$callback.onResponse(jSONObject);
                            }
                        });
                    }
                } catch (JSONException unused2) {
                    CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.8.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass8.this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(AnonymousClass8.this.val$baseUrl, AnonymousClass1.this.val$response.code(), (String) ZeusTransformUtils.preCheckCast(AnonymousClass1.this.val$response.body(), String.class, "com.byted.broadcast.lite")));
                        }
                    });
                }
            }
        }

        public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new AnonymousClass1(ssResponse));
            }
        }

        public void onFailure(Call<String> call, Throwable th) {
            ICJPayCallback iCJPayCallback = this.val$callback;
            if (iCJPayCallback != null) {
                if (th != null) {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl, -1, th.getMessage()));
                } else {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl, -99, ""));
                }
            }
        }
    }

    private static String getUrl(String str) {
        try {
            return NetUtil.addCommonParams(str, false);
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass9 extends CJPayHSINetCallback {
        public int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$fieldMap;
        final /* synthetic */ Map val$headerMap;

        AnonymousClass9(ICJPayCallback iCJPayCallback, Map map, Map map2, String str) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$fieldMap = map3;
            this.val$headerMap = map4;
            this.val$baseUrl = str;
            this.retryCount = 0;
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleResponse(String str, CJPayHSINetRequest cJPayHSINetRequest, ac acVar) {
            CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new Runnable(this, str, cJPayHSINetRequest2) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.9.1
                    final /* synthetic */ AnonymousClass9 this$0;
                    final /* synthetic */ String val$content;
                    final /* synthetic */ CJPayHSINetRequest val$req;

                    {
                        CJPayHSINetRequest cJPayHSINetRequest3 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest2, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$req = cJPayHSINetRequest3;
                    }

                    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x00e2
                        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
                        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
                        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
                        */
                    @Override // java.lang.Runnable
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 251
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass9.AnonymousClass1.run():void");
                    }
                });
            }
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleFailure(CJPayHSINetRequest cJPayHSINetRequest) {
            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.9.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass9.this.val$callback != null) {
                        Log.e(CJPayNetworkManager.TAG, "postFormOKHttp, onFailure");
                        AnonymousClass9.this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(AnonymousClass9.this.val$baseUrl));
                    }
                }
            });
        }
    }

    private static ICJPayRequest postFormOKHttp(String str, Map<String, String> map, Map<String, String> map2, ICJPayCallback iCJPayCallback) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, String> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        CJPayHSINetRequest build = CJPayHSHttpService.newHttpRequest().setResponse(new AnonymousClass9((ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), map3, map4, str)).batchRun(false).setData(map3).setUrl(str).setHeaderParams(map4).build();
        build.execute(false);
        return new CJPayOKHttpRequest(build.getCall());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass10 extends CJPayHSINetCallback {
        private int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$headerMap;

        AnonymousClass10(ICJPayCallback iCJPayCallback, String str, Map map) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$baseUrl = str;
            this.val$headerMap = map2;
            this.retryCount = 0;
        }

        static /* synthetic */ int access$1108(AnonymousClass10 anonymousClass10) {
            int i = anonymousClass10.retryCount;
            anonymousClass10.retryCount = i + 1;
            return i;
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleResponse(String str, CJPayHSINetRequest cJPayHSINetRequest, ac acVar) {
            CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new Runnable(this, str, cJPayHSINetRequest2) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.10.1
                    final /* synthetic */ AnonymousClass10 this$0;
                    final /* synthetic */ String val$content;
                    final /* synthetic */ CJPayHSINetRequest val$req;

                    {
                        CJPayHSINetRequest cJPayHSINetRequest3 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest2, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$req = cJPayHSINetRequest3;
                    }

                    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x00c7
                        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
                        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
                        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
                        */
                    @Override // java.lang.Runnable
                    public void run() {
                        /*
                            r20 = this;
                            r0 = r20
                            java.lang.String r1 = "com.byted.broadcast.lite"
                            java.lang.String r2 = "x-from"
                            java.lang.String r3 = ""
                            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ld3
                            java.lang.String r5 = r0.val$content     // Catch: org.json.JSONException -> Ld3
                            r4.<init>(r5)     // Catch: org.json.JSONException -> Ld3
                            java.lang.String r5 = "response"
                            org.json.JSONObject r5 = r4.optJSONObject(r5)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "code"
                            java.lang.String r6 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            boolean r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$200(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            if (r6 == 0) goto Lbb
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r6 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            int r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass10.access$1100(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            r7 = 2
                            if (r6 >= r7) goto Laf
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r6 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass10.access$1108(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "pass_params"
                            org.json.JSONObject r5 = r5.optJSONObject(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "ext"
                            org.json.JSONObject r5 = r5.optJSONObject(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "merchantId"
                            java.lang.String r9 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "merchantAppId"
                            java.lang.String r10 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "tagAid"
                            java.lang.String r13 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "loginMode"
                            java.lang.String r14 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r6 = "loginExt"
                            java.lang.String r15 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r3 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r3 = r3.val$baseUrl     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r5 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r5 = r5.val$baseUrl     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r6 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.util.Map r6 = r6.val$headerMap     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.Object r6 = r6.get(r2)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.Class<java.lang.CharSequence> r7 = java.lang.CharSequence.class
                            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            if (r6 == 0) goto L7c
                            java.lang.String r6 = "native"
                            goto L7e
                        L7c:
                            java.lang.String r6 = "h5"
                        L7e:
                            r17 = r6
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r6 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.util.Map r6 = r6.val$headerMap     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            r6.remove(r2)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.service.CJPayServiceManager r2 = com.android.ttcjpaysdk.base.service.CJPayServiceManager.getInstance()     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.Class<com.android.ttcjpaysdk.base.service.ICJPayLoginService> r6 = com.android.ttcjpaysdk.base.service.ICJPayLoginService.class
                            com.android.ttcjpaysdk.base.service.ICJPayService r2 = r2.getIService(r6)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.Class<com.android.ttcjpaysdk.base.service.ICJPayLoginService> r6 = com.android.ttcjpaysdk.base.service.ICJPayLoginService.class
                            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r6, r1)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            r7 = r1
                            com.android.ttcjpaysdk.base.service.ICJPayLoginService r7 = (com.android.ttcjpaysdk.base.service.ICJPayLoginService) r7     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            android.content.Context r8 = com.android.ttcjpaysdk.base.CJPayHostInfo.applicationContext     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r11 = com.android.ttcjpaysdk.base.CJPayHostInfo.did     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r12 = com.android.ttcjpaysdk.base.CJPayHostInfo.aid     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10$1$1 r1 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10$1$1     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            r1.<init>()     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            r16 = r3
                            r18 = r5
                            r19 = r1
                            r7.senselessLogin(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            goto Ldf
                        Laf:
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r1 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r1 = r1.val$baseUrl     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r2 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.ICJPayCallback r2 = r2.val$callback     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$600(r1, r2, r4)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            goto Ldf
                        Lbb:
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r1 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            java.lang.String r1 = r1.val$baseUrl     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r2 = r0.this$0     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.ICJPayCallback r2 = r2.val$callback     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$600(r1, r2, r4)     // Catch: java.lang.Exception -> Lc7 org.json.JSONException -> Ld3
                            goto Ldf
                        Lc7:
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r1 = r0.this$0     // Catch: org.json.JSONException -> Ld3
                            java.lang.String r1 = r1.val$baseUrl     // Catch: org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r2 = r0.this$0     // Catch: org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.ICJPayCallback r2 = r2.val$callback     // Catch: org.json.JSONException -> Ld3
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$600(r1, r2, r4)     // Catch: org.json.JSONException -> Ld3
                            goto Ldf
                        Ld3:
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r1 = r0.this$0
                            java.lang.String r1 = r1.val$baseUrl
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager$10 r2 = r0.this$0
                            com.android.ttcjpaysdk.base.network.ICJPayCallback r2 = r2.val$callback
                            r3 = 0
                            com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$600(r1, r2, r3)
                        Ldf:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass10.AnonymousClass1.run():void");
                    }
                });
            }
        }

        @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
        public void handleFailure(CJPayHSINetRequest cJPayHSINetRequest) {
            CJPayNetworkManager.handler.post(new Runnable() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.10.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass10.this.val$callback != null) {
                        Log.e(CJPayNetworkManager.TAG, "postFormOKHttp, onFailure");
                        AnonymousClass10.this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(AnonymousClass10.this.val$baseUrl));
                    }
                }
            });
        }
    }

    private static ICJPayRequest getOKHttp(String str, Map<String, String> map, ICJPayCallback iCJPayCallback) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        CJPayHSINetRequest buildGetRequest = CJPayHSHttpService.newHttpRequest().setResponse(new AnonymousClass10((ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), str, map2)).setUrl(str).setHeaderParams(map2).buildGetRequest();
        buildGetRequest.executeGetRequest();
        return new CJPayOKHttpRequest(buildGetRequest.getCall());
    }

    private static ICJPayRequest getTTNet(String str, Map<String, String> map, ICJPayCallback iCJPayCallback) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) ZeusTransformUtils.preCheckCast(CJPayTTNetService.createRetrofitService(str, CJPayTTNetApi.class), CJPayTTNetApi.class, "com.byted.broadcast.lite");
        if (cJPayTTNetApi == null) {
            return null;
        }
        Call<String> doGet = cJPayTTNetApi.doGet(1048576, false, str, null, generateHeaderList(map2));
        doGet.enqueue(new AnonymousClass11(iCJPayCallback2, str, map2, cJPayTTNetApi));
        return new CJPayTTNetRequest(doGet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass11 implements Callback<String> {
        Callback<String> callbackThis;
        private int retryCount;
        final /* synthetic */ String val$baseUrl;
        final /* synthetic */ ICJPayCallback val$callback;
        final /* synthetic */ Map val$headerMap;
        final /* synthetic */ CJPayTTNetApi val$netWorkApi;

        AnonymousClass11(ICJPayCallback iCJPayCallback, String str, Map map, CJPayTTNetApi cJPayTTNetApi) {
            ICJPayCallback iCJPayCallback2 = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            CJPayTTNetApi cJPayTTNetApi2 = (CJPayTTNetApi) ZeusTransformUtils.wrapperContextForParams(cJPayTTNetApi, CJPayTTNetApi.class, "com.byted.broadcast.lite");
            this.val$callback = iCJPayCallback2;
            this.val$baseUrl = str;
            this.val$headerMap = map2;
            this.val$netWorkApi = cJPayTTNetApi2;
            this.retryCount = 0;
            this.callbackThis = this;
        }

        static /* synthetic */ int access$1208(AnonymousClass11 anonymousClass11) {
            int i = anonymousClass11.retryCount;
            anonymousClass11.retryCount = i + 1;
            return i;
        }

        public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
            if (this.val$callback != null) {
                CJPayNetworkManager.workerHandler.post(new AnonymousClass1(ssResponse));
            }
        }

        /* renamed from: com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ SsResponse val$response;

            AnonymousClass1(SsResponse ssResponse) {
                this.val$response = ssResponse;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x00d5
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
                	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r20 = this;
                    r0 = r20
                    java.lang.String r1 = "x-from"
                    java.lang.String r2 = "com.byted.broadcast.lite"
                    java.lang.String r3 = ""
                    org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le2
                    com.bytedance.retrofit2.SsResponse r5 = r0.val$response     // Catch: org.json.JSONException -> Le2
                    java.lang.Object r5 = r5.body()     // Catch: org.json.JSONException -> Le2
                    java.lang.Class<java.lang.String> r6 = java.lang.String.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r2)     // Catch: org.json.JSONException -> Le2
                    java.lang.String r5 = (java.lang.String) r5     // Catch: org.json.JSONException -> Le2
                    r4.<init>(r5)     // Catch: org.json.JSONException -> Le2
                    java.lang.String r5 = "response"
                    org.json.JSONObject r5 = r4.optJSONObject(r5)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "code"
                    java.lang.String r6 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    boolean r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$200(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    if (r6 == 0) goto Lc8
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    int r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.access$1200(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r7 = 2
                    if (r6 >= r7) goto Lbb
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.access$1208(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "pass_params"
                    org.json.JSONObject r5 = r5.optJSONObject(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "ext"
                    org.json.JSONObject r5 = r5.optJSONObject(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "merchantId"
                    java.lang.String r9 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "merchantAppId"
                    java.lang.String r10 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "tagAid"
                    java.lang.String r13 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "loginMode"
                    java.lang.String r14 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r6 = "loginExt"
                    java.lang.String r15 = r5.optString(r6, r3)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r3 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r3 = r3.val$baseUrl     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r5 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r5 = r5.val$baseUrl     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.util.Map r6 = r6.val$headerMap     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.Object r6 = r6.get(r1)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.Class<java.lang.CharSequence> r7 = java.lang.CharSequence.class
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r2)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    if (r6 == 0) goto L88
                    java.lang.String r6 = "native"
                    goto L8a
                L88:
                    java.lang.String r6 = "h5"
                L8a:
                    r17 = r6
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11 r6 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.this     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.util.Map r6 = r6.val$headerMap     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r6.remove(r1)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.service.CJPayServiceManager r1 = com.android.ttcjpaysdk.base.service.CJPayServiceManager.getInstance()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.Class<com.android.ttcjpaysdk.base.service.ICJPayLoginService> r6 = com.android.ttcjpaysdk.base.service.ICJPayLoginService.class
                    com.android.ttcjpaysdk.base.service.ICJPayService r1 = r1.getIService(r6)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.Class<com.android.ttcjpaysdk.base.service.ICJPayLoginService> r6 = com.android.ttcjpaysdk.base.service.ICJPayLoginService.class
                    java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r6, r2)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r7 = r1
                    com.android.ttcjpaysdk.base.service.ICJPayLoginService r7 = (com.android.ttcjpaysdk.base.service.ICJPayLoginService) r7     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    android.content.Context r8 = com.android.ttcjpaysdk.base.CJPayHostInfo.applicationContext     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r11 = com.android.ttcjpaysdk.base.CJPayHostInfo.did     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    java.lang.String r12 = com.android.ttcjpaysdk.base.CJPayHostInfo.aid     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$1 r1 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$1     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r1.<init>()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r16 = r3
                    r18 = r5
                    r19 = r1
                    r7.senselessLogin(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    goto Lee
                Lbb:
                    android.os.Handler r1 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$000()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$2 r2 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$2     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r2.<init>()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r1.post(r2)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    goto Lee
                Lc8:
                    android.os.Handler r1 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$000()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$3 r2 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$3     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r2.<init>()     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    r1.post(r2)     // Catch: java.lang.Exception -> Ld5 org.json.JSONException -> Le2
                    goto Lee
                Ld5:
                    android.os.Handler r1 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$000()     // Catch: org.json.JSONException -> Le2
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$4 r2 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$4     // Catch: org.json.JSONException -> Le2
                    r2.<init>()     // Catch: org.json.JSONException -> Le2
                    r1.post(r2)     // Catch: org.json.JSONException -> Le2
                    goto Lee
                Le2:
                    android.os.Handler r1 = com.android.ttcjpaysdk.base.network.CJPayNetworkManager.access$000()
                    com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$5 r2 = new com.android.ttcjpaysdk.base.network.CJPayNetworkManager$11$1$5
                    r2.<init>()
                    r1.post(r2)
                Lee:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.AnonymousClass11.AnonymousClass1.run():void");
            }
        }

        public void onFailure(Call<String> call, Throwable th) {
            ICJPayCallback iCJPayCallback = this.val$callback;
            if (iCJPayCallback != null) {
                if (th != null) {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl, -1, th.getMessage()));
                } else {
                    iCJPayCallback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$baseUrl, -99, ""));
                }
            }
        }
    }

    private static List<Header> generateHeaderList(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                arrayList.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }
        arrayList.add(new Header("CJPAY_NETWORK", "TTNet"));
        return arrayList;
    }

    public static JSONObject generateFailureInfo(String str) {
        return generateFailureInfo(str, -99, "Network error, please try again");
    }

    public static JSONObject generateFailureInfo(String str, int i, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        logNetworkError(str, i, str2);
        return jSONObject;
    }

    public static void addInterceptor(String str, ICJPayInterceptor iCJPayInterceptor) {
        ICJPayInterceptor iCJPayInterceptor2 = (ICJPayInterceptor) ZeusTransformUtils.wrapperContextForParams(iCJPayInterceptor, ICJPayInterceptor.class, "com.byted.broadcast.lite");
        try {
            if (isUsingTTNet) {
                CJPayTTNetInterceptorManager.addTTNetInterceptor(str, generateTTNetInterceptor(iCJPayInterceptor2));
            } else {
                CJPayHSInterceptorManager.addOKHttpInterceptor(str, generateOKHttpInterceptor(iCJPayInterceptor2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void addTTNetInterceptor(Interceptor interceptor) {
        CJPayTTNetInterceptorManager.addTTNetInterceptor("from_app", (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, "com.byted.broadcast.lite"));
    }

    private static Interceptor generateTTNetInterceptor(ICJPayInterceptor iCJPayInterceptor) {
        return new Interceptor((ICJPayInterceptor) ZeusTransformUtils.wrapperContextForParams(iCJPayInterceptor, ICJPayInterceptor.class, "com.byted.broadcast.lite")) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.12
            final /* synthetic */ ICJPayInterceptor val$interceptor;

            {
                this.val$interceptor = (ICJPayInterceptor) ZeusTransformUtils.wrapperContextForParams(r3, ICJPayInterceptor.class, "com.byted.broadcast.lite");
            }

            public SsResponse intercept(Interceptor.Chain chain) throws Exception {
                Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, "com.byted.broadcast.lite");
                final SsResponse proceed = chain2.proceed(chain2.request());
                this.val$interceptor.intercept(new ICJPayResponse() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.12.1
                    @Override // com.android.ttcjpaysdk.base.network.ICJPayResponse
                    public List<ICJPayHeader> headers() {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = proceed.headers().iterator();
                        while (it.hasNext()) {
                            final Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                            arrayList.add(new ICJPayHeader() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.12.1.1
                                @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                public String getName() {
                                    return header.getName();
                                }

                                @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                public String getValue() {
                                    return header.getValue();
                                }
                            });
                        }
                        return arrayList;
                    }
                });
                return proceed;
            }
        };
    }

    private static u generateOKHttpInterceptor(ICJPayInterceptor iCJPayInterceptor) {
        return new u((ICJPayInterceptor) ZeusTransformUtils.wrapperContextForParams(iCJPayInterceptor, ICJPayInterceptor.class, "com.byted.broadcast.lite")) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.13
            final /* synthetic */ ICJPayInterceptor val$interceptor;

            {
                this.val$interceptor = (ICJPayInterceptor) ZeusTransformUtils.wrapperContextForParams(r3, ICJPayInterceptor.class, "com.byted.broadcast.lite");
            }

            public ac intercept(u.a aVar) throws IOException {
                u.a aVar2 = (u.a) ZeusTransformUtils.wrapperContextForParams(aVar, u.a.class, "com.byted.broadcast.lite");
                final ac a2 = aVar2.a(aVar2.a());
                this.val$interceptor.intercept(new ICJPayResponse() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.13.1
                    @Override // com.android.ttcjpaysdk.base.network.ICJPayResponse
                    public List<ICJPayHeader> headers() {
                        ArrayList arrayList = new ArrayList();
                        final s g = a2.g();
                        for (final int i = 0; i < g.a(); i++) {
                            arrayList.add(new ICJPayHeader() { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.13.1.1
                                @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                public String getName() {
                                    return g.a(i);
                                }

                                @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                public String getValue() {
                                    return g.b(i);
                                }
                            });
                        }
                        return arrayList;
                    }
                });
                return a2;
            }
        };
    }

    private static void addCommonHeaderParams(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return;
        }
        map2.put("x-native-devinfo", CJPayParamsUtils.buildDevInfoHeaderParams());
        map2.put("X-Cjpay-Sdk-Info", CJPayParamsUtils.buildSdkInfoHeaderParams());
        if (TextUtils.isEmpty(CJPayHostInfo.boeEnv)) {
            return;
        }
        map2.put("X-TT-ENV", CJPayHostInfo.boeEnv);
    }

    private static void checkInMainThread(String str, ICJPayCallback iCJPayCallback, JSONObject jSONObject) {
        checkInMainThread(str, (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), jSONObject, null);
    }

    private static void checkInMainThread(String str, ICJPayCallback iCJPayCallback, JSONObject jSONObject, ac acVar) {
        handler.post(new Runnable(jSONObject, acVar, (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"), str) { // from class: com.android.ttcjpaysdk.base.network.CJPayNetworkManager.14
            final /* synthetic */ ICJPayCallback val$callback;
            final /* synthetic */ JSONObject val$content;
            final /* synthetic */ ac val$response;
            final /* synthetic */ String val$url;

            {
                this.val$callback = (ICJPayCallback) ZeusTransformUtils.wrapperContextForParams(r5, ICJPayCallback.class, "com.byted.broadcast.lite");
                this.val$url = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = this.val$content;
                if (jSONObject2 == null) {
                    ac acVar2 = this.val$response;
                    if (acVar2 != null) {
                        this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$url, acVar2.c(), this.val$response.e()));
                        return;
                    } else {
                        this.val$callback.onFailure(CJPayNetworkManager.generateFailureInfo(this.val$url));
                        return;
                    }
                }
                this.val$callback.onResponse(jSONObject2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNeedNoSenseLogin(String str) {
        return LoginErrorCode.equals(str);
    }

    public static void logNetworkError(String str, int i, String str2) {
        JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams("", "");
        try {
            commonLogParams.put("url", str);
            commonLogParams.put("error_code", i);
            commonLogParams.put("error_msg", str2);
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_network_error", commonLogParams);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_network_error", commonLogParams);
        } catch (Exception unused) {
        }
    }
}
