package com.bytedance.applog.util;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.CompressResult;
import com.bytedance.applog.ILogCompressor;
import com.bytedance.applog.compress.CompressManager;
import com.bytedance.applog.compress.CompressRecord;
import com.bytedance.applog.compress.ICompressReporter;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultCompress implements ILogCompressor {
    private final AppLogInstance appLogInstance;
    private final CompressManager manager;
    private final ConfigManager sConfig;

    public DefaultCompress(final AppLogInstance appLogInstance, ConfigManager configManager) {
        this.appLogInstance = appLogInstance;
        this.sConfig = configManager;
        this.manager = new CompressManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), AppLogHelper.getInstanceSpName(appLogInstance, CompressManager.DEFAULT_SP_NAME), new ICompressReporter() { // from class: com.bytedance.applog.util.DefaultCompress.1
            @Override // com.bytedance.applog.compress.ICompressReporter
            public void reportEvent(String str, JSONObject jSONObject) {
                appLogInstance.onEventV3(str, jSONObject);
            }
        }, appLogInstance.getLogger());
    }

    @Override // com.bytedance.applog.ILogCompressor
    public CompressResult compress(byte[] bArr) {
        CompressResult compressResult = new CompressResult();
        CompressRecord compressRecord = new CompressRecord();
        compressResult.setData(this.manager.compress(bArr, this.sConfig.getEncodeType(), compressRecord));
        compressResult.setEncodeType(compressRecord.encodeType);
        HashMap hashMap = new HashMap(4);
        if (compressRecord.encodeType == 0) {
            hashMap.put("log-encode-type", "gzip");
            hashMap.put("Content-Encoding", "gzip");
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=b");
        } else if (compressRecord.encodeType == 1 || compressRecord.encodeType == 2) {
            hashMap.put("log-encode-type", MagicNumber.ZSTD);
            hashMap.put("log-encode-token", String.valueOf(0));
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=b");
        } else if (compressRecord.encodeType == -1) {
            hashMap.put(UrlUtils.CONTENT_TYPE, "application/json;charset=utf-8");
        }
        compressResult.setHeaders(hashMap);
        return compressResult;
    }
}
