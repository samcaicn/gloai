package com.bytedance.android.livesdkapi.depend.live.gift;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.IDependency;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveGiftPlayController extends IDependency {
    void attachAlphaView(ViewGroup viewGroup);

    void detachAlphaView(ViewGroup viewGroup);

    View getAlphaView();

    String getPlayerType();

    void initialize(LifecycleOwner lifecycleOwner);

    boolean isPlaying();

    void release();

    void removeMonitor();

    void removePlayerActionListener();

    void setMonitor(IResultMonitor iResultMonitor);

    void setPlayerActionListener(IPlayerActionListener iPlayerActionListener);

    void start(String str, long j);

    void stopWhenSlideSwitch();
}
