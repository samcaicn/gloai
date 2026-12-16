package io.reactivex;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface FlowableConverter<T, R> {
    R apply(Flowable<T> flowable);
}
