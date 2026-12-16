package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CronetIOException extends IOException {
    private BaseHttpRequestInfo requestInfo;
    private int statusCode;
    private String traceCode;

    public CronetIOException(Exception exc, BaseHttpRequestInfo baseHttpRequestInfo, String str) {
        super(exc.getMessage(), exc.getCause());
        this.requestInfo = baseHttpRequestInfo;
        this.traceCode = str;
        if (ZeusTransformUtils.instanceOf(exc, HttpResponseException.class)) {
            this.statusCode = ((HttpResponseException) ZeusTransformUtils.preCheckCast(exc, HttpResponseException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getStatusCode();
        }
    }

    public BaseHttpRequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public String getRequestLog() {
        return this.requestInfo.requestLog;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getTraceCode() {
        return this.traceCode;
    }
}
