package com.bytedance.frameworks.baselib.network.dispatcher;

import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DelayedApiThread extends ApiThread {
    public DelayedApiThread(String str, IRequest.Priority priority, int i) {
        super(str, priority);
        this.mDelayTime = i;
    }
}
