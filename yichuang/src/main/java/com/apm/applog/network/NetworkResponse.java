package com.apm.applog.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class NetworkResponse {
    public Map<String, String> headers;
    public byte[] responseBytes;
    public int statusCode;

    public NetworkResponse(int i, byte[] bArr) {
        this.statusCode = i;
        this.responseBytes = bArr;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public byte[] getResponseBytes() {
        return this.responseBytes;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public NetworkResponse(int i, Map<String, String> map, byte[] bArr) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.statusCode = i;
        this.headers = map2;
        this.responseBytes = bArr;
    }
}
