package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.livesdkapi.base.Observer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface InteractStateMonitor {
    public static final int IDLE = 0;
    public static final int ONLINE = 2;
    public static final int WAITING = 1;

    void addObserver(Observer<Integer> observer);

    int getState();

    void removeObserver(Observer<Integer> observer);
}
