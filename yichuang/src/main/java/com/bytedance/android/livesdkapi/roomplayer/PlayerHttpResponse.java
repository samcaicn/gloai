package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.model.PlayerNameValuePair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PlayerHttpResponse {
    private byte[] body;
    private List<PlayerNameValuePair> headers;
    private String mimeType;
    private String reason;
    private int statusCode;
    private InputStream stream;
    private String url;

    public String getReason() {
        return this.reason;
    }

    public PlayerHttpResponse setReason(String str) {
        this.reason = str;
        return this;
    }

    public String header(String str) {
        for (int i = 0; i < this.headers.size(); i++) {
            if (str.equalsIgnoreCase(((PlayerNameValuePair) ZeusTransformUtils.preCheckCast(this.headers.get(i), PlayerNameValuePair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName())) {
                return ((PlayerNameValuePair) ZeusTransformUtils.preCheckCast(this.headers.get(i), PlayerNameValuePair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue();
            }
        }
        return null;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public PlayerHttpResponse setMimeType(String str) {
        this.mimeType = str;
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public PlayerHttpResponse setUrl(String str) {
        this.url = str;
        return this;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public PlayerHttpResponse setStatusCode(int i) {
        this.statusCode = i;
        return this;
    }

    public List<PlayerNameValuePair> getHeaders() {
        return this.headers;
    }

    public PlayerHttpResponse setHeaders(List<PlayerNameValuePair> list) {
        this.headers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public byte[] getBody() {
        return this.body;
    }

    public PlayerHttpResponse setBody(byte[] bArr) {
        this.body = bArr;
        return this;
    }

    public InputStream getStream() {
        return this.stream;
    }

    public PlayerHttpResponse setStream(InputStream inputStream) {
        this.stream = inputStream;
        return this;
    }
}
