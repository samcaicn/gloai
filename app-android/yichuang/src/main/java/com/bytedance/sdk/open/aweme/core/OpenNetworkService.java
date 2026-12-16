package com.bytedance.sdk.open.aweme.core;

import com.bytedance.sdk.open.aweme.core.net.IOpenHostNetCall;
import com.bytedance.sdk.open.aweme.core.net.OpenHostRequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenNetworkService extends IOpenService {
    IOpenHostNetCall newCall(OpenHostRequest openHostRequest);
}
