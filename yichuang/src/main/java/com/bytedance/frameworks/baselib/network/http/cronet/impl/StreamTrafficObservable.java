package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StreamTrafficObservable extends Observable {
    public static final String STREAM_CONTENTTYPE = "content_type";
    public static final String STREAM_RECEIVEDBYTES = "received_bytes";
    public static final String STREAM_REQUESTLOG = "request_log";
    public static final String STREAM_SENTBYTES = "sent_bytes";
    public static final String STREAM_URL = "url";
    private static volatile StreamTrafficObservable sInstance;

    public static StreamTrafficObservable inst() {
        if (sInstance == null) {
            synchronized (StreamTrafficObservable.class) {
                if (sInstance == null) {
                    sInstance = new StreamTrafficObservable();
                }
            }
        }
        return sInstance;
    }

    private void notifyTrafficChangedObservers(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        setChanged();
        notifyObservers(map2);
    }

    public void onStreamTrafficChanged(String str, long j, long j2, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put(STREAM_SENTBYTES, Long.valueOf(j));
        hashMap.put(STREAM_RECEIVEDBYTES, Long.valueOf(j2));
        hashMap.put(STREAM_CONTENTTYPE, str2);
        hashMap.put(STREAM_REQUESTLOG, str3);
        notifyTrafficChangedObservers(hashMap);
    }
}
