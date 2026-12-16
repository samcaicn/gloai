package com.bytedance.applog;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CompressResult {
    private byte[] data;
    private int encodeType = -1;
    private Map<String, String> headers;

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public int getEncodeType() {
        return this.encodeType;
    }

    public void setEncodeType(int i) {
        this.encodeType = i;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static CompressResult origin(byte[] bArr) {
        CompressResult compressResult = new CompressResult();
        compressResult.setData(bArr);
        compressResult.setEncodeType(-1);
        return compressResult;
    }
}
