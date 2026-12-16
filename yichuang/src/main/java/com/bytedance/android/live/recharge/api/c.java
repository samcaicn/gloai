package com.bytedance.android.live.recharge.api;

import com.bytedance.android.live.recharge.model.ExchangeInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: IRechargeCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface c {
    void createCashExchangeOrder(HashMap<String, Long> hashMap, Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2);

    long getAvailableDiamonds();

    ExchangeInfo getExchangeInfo();

    boolean isDiamondAvailable(long j);

    Observable<ExchangeInfo> observeExchangeInfo();

    Observable<Long> observeWallet();

    void sync();

    void syncExchangeInfo();
}
