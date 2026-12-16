package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.live.base.model.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HttpResponse {
    private byte[] body;
    private List<e> headers;
    private String mimeType;
    private String reason;
    private int statusCode;
    private InputStream stream;
    private String url;

    public String getReason() {
        return this.reason;
    }

    public HttpResponse setReason(String str) {
        this.reason = str;
        return this;
    }

    public String header(String str) {
        for (int i = 0; i < this.headers.size(); i++) {
            if (str.equalsIgnoreCase(((e) ZeusTransformUtils.preCheckCast(this.headers.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a())) {
                return ((e) ZeusTransformUtils.preCheckCast(this.headers.get(i), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            }
        }
        return null;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public HttpResponse setMimeType(String str) {
        this.mimeType = str;
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public HttpResponse setUrl(String str) {
        this.url = str;
        return this;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpResponse setStatusCode(int i) {
        this.statusCode = i;
        return this;
    }

    public List<e> getHeaders() {
        return this.headers;
    }

    public HttpResponse setHeaders(List<e> list) {
        this.headers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public byte[] getBody() {
        return this.body;
    }

    public HttpResponse setBody(byte[] bArr) {
        this.body = bArr;
        return this;
    }

    public InputStream getStream() {
        return this.stream;
    }

    public HttpResponse setStream(InputStream inputStream) {
        this.stream = inputStream;
        return this;
    }
}
