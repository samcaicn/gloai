package com.bytedance.ugc.glue.http;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class UGCSimpleRequestWithHeader<T> extends UGCRequest<T> implements UGCCallbackWithHeader<T> {
    public UGCSimpleRequestWithHeader() {
        setCallbackWithHeader(this);
    }
}
