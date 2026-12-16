package com.ss.videoarch.strategy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IFunctionCalledByStrategyEngine {
    public static final int FUNCTION_PRE_CONNECTION = 1;

    <T> T callFunctionByKey(int i, T t);
}
