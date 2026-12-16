package com.bytedance.android.live.g;

import com.bytedance.android.live.base.IService;
import io.reactivex.Observable;

/* compiled from: ILottieService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IService {
    void finishLottieAnimation();

    Observable<Integer> tryStartLottieAnimation(long j, boolean z);
}
