package com.bytedance.frameworks.baselib.network.dispatcher;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRequestQueue {
    void add(ApiThread apiThread);

    void add(IApiTask iApiTask);

    void addDownload(ApiThread apiThread);

    void addDownload(IApiTask iApiTask);
}
