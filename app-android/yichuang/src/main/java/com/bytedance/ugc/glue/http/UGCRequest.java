package com.bytedance.ugc.glue.http;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCRequest<T> {
    public static final int CODE_EXCEPTION = -1;
    public static final int CODE_NOT_FOUND = 404;
    public static final int CODE_SUCESS = 200;
    public static final int CODE_UNKNOWN = 0;
    public static String HOST = "";
    public static String SCHEME = "https";
    public static boolean USE_GET_METHOD = false;
    private UGCCallback<T> callback;
    private UGCCallbackWithHeader<T> callbackWithHeader;
    protected String url;
    private final HashMap<String, String> getParams = new HashMap<>();
    private final HashMap<String, String> params = new HashMap<>();
    protected JSONObject jsonParams = null;
    protected String scheme = SCHEME;
    protected String host = HOST;
    protected boolean useGetMethod = USE_GET_METHOD;

    public void send() {
        UGCHttpService.send(this);
    }

    public void addGetParam(String str, Object obj) {
        if (obj != null) {
            this.getParams.put(str, String.valueOf(obj));
        }
    }

    public void addParam(String str, Object obj) {
        if (obj != null) {
            this.params.put(str, String.valueOf(obj));
        }
    }

    public String getScheme() {
        return this.scheme;
    }

    public String getHost() {
        return this.host;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isUseGetMethod() {
        return this.useGetMethod;
    }

    public HashMap<String, String> getGetParams() {
        return this.getParams;
    }

    public HashMap<String, String> getParams() {
        return this.params;
    }

    public JSONObject getJsonParams() {
        return this.jsonParams;
    }

    public UGCCallback<T> getCallback() {
        return this.callback;
    }

    public void setCallback(UGCCallback<T> uGCCallback) {
        this.callback = (UGCCallback) ZeusTransformUtils.wrapperContextForParams(uGCCallback, UGCCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public UGCCallbackWithHeader<T> getCallbackWithHeader() {
        return this.callbackWithHeader;
    }

    public void setCallbackWithHeader(UGCCallbackWithHeader<T> uGCCallbackWithHeader) {
        this.callbackWithHeader = (UGCCallbackWithHeader) ZeusTransformUtils.wrapperContextForParams(uGCCallbackWithHeader, UGCCallbackWithHeader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
