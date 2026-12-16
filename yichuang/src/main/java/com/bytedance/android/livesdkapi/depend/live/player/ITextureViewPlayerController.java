package com.bytedance.android.livesdkapi.depend.live.player;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.IDependency;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import kotlin.Metadata;

/* compiled from: ITextureViewPlayerController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/live/player/ITextureViewPlayerController;", "Lcom/bytedance/android/livesdkapi/depend/IDependency;", "attachAlphaView", "", "container", "Landroid/view/ViewGroup;", "detachAlphaView", "getAlphaView", "Landroid/view/View;", "initialize", "owner", "Landroidx/lifecycle/LifecycleOwner;", "release", "removePlayerActionListener", "setPlayerActionListener", "listener", "Lcom/bytedance/android/livesdkapi/depend/live/gift/IPlayerActionListener;", "start", "filePath", "", "loop", "", "stop", "stopWhenSlideSwitch", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ITextureViewPlayerController extends IDependency {
    void attachAlphaView(ViewGroup container);

    void detachAlphaView(ViewGroup container);

    View getAlphaView();

    void initialize(LifecycleOwner owner);

    void release();

    void removePlayerActionListener();

    void setPlayerActionListener(IPlayerActionListener listener);

    void start(String filePath, boolean loop);

    void stop();

    void stopWhenSlideSwitch();
}
