package com.bytedance.android.livesdkapi.depend.live.gift;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.IDependency;
import com.bytedance.android.livesdkapi.depend.live.player.ITextureViewPlayerController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveGiftPlayControllerManager extends IDependency {
    ITextureViewPlayerController createTextureViewPlayer(LifecycleOwner lifecycleOwner);

    ILiveGiftPlayController get(int i);

    ILiveGiftPlayController initialize(int i, LifecycleOwner lifecycleOwner);

    ILiveGiftPlayController initializeForPlay(int i, LifecycleOwner lifecycleOwner);

    void release(int i);
}
