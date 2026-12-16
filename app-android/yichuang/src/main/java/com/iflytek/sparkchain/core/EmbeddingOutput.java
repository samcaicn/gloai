package com.iflytek.sparkchain.core;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface EmbeddingOutput {
    int getErrCode();

    String getErrMsg();

    String getRaw();

    ArrayList<Float> getResultArray();

    String getSid();
}
