package com.iflytek.sparkchain.core.chain.qa;

import com.iflytek.sparkchain.core.chain.base.ChainResult;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface KnowBotResult extends ChainResult {
    String getMsg();

    String getResult();

    int getStatus();

    Object getUserContext();
}
