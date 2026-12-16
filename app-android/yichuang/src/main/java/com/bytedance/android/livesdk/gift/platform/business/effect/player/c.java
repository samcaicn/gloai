package com.bytedance.android.livesdk.gift.platform.business.effect.player;

import android.content.Context;
import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayController;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.depend.live.player.ITextureViewPlayerController;
import com.bytedance.android.livesdkapi.model.GiftPlayerAutoReleaseSwitch;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveGiftPlayControllerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements ILiveGiftPlayControllerManager {
    private static SparseArray<ILiveGiftPlayController> c = new SparseArray<>(2);
    private static int d;
    private static c e;
    private final IHostPlugin a;
    private Context b;

    public static c a() {
        if (e == null) {
            e = new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (IHostPlugin) ZeusTransformUtils.preCheckCast(e.a(IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite"));
        }
        return e;
    }

    private c(Context context, IHostPlugin iHostPlugin) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IHostPlugin iHostPlugin2 = (IHostPlugin) ZeusTransformUtils.wrapperContextForParams(iHostPlugin, IHostPlugin.class, "com.byted.broadcast.lite");
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.a = iHostPlugin2;
    }

    public ILiveGiftPlayController initialize(int i, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        int i2 = d;
        if (i == i2 && get(i2) != null) {
            return get(d);
        }
        if (((GiftPlayerAutoReleaseSwitch) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_PLAYER_AUTO_RELEASE_SWITCH.getValue(), GiftPlayerAutoReleaseSwitch.class, "com.byted.broadcast.lite")).enable) {
            return null;
        }
        d = i;
        b bVar = new b(this.b, this.a);
        bVar.initialize(lifecycleOwner2);
        c.put(i, bVar);
        a.c("GiftCtlManager", "create new player " + i);
        return bVar;
    }

    public ILiveGiftPlayController initializeForPlay(int i, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        int i2 = d;
        if (i == i2 && get(i2) != null) {
            return get(d);
        }
        d = i;
        b bVar = new b(this.b, this.a);
        bVar.initialize(lifecycleOwner2);
        c.put(i, bVar);
        a.c("GiftCtlManager", "create new player " + i);
        return bVar;
    }

    public ILiveGiftPlayController get(int i) {
        return (ILiveGiftPlayController) ZeusTransformUtils.preCheckCast(c.get(i), ILiveGiftPlayController.class, "com.byted.broadcast.lite");
    }

    public ITextureViewPlayerController createTextureViewPlayer(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        LiveTextureViewPlayerController liveTextureViewPlayerController = new LiveTextureViewPlayerController(this.b);
        liveTextureViewPlayerController.initialize(lifecycleOwner2);
        return liveTextureViewPlayerController;
    }

    public boolean b() {
        return c.get(d) != null;
    }

    public void release(int i) {
        ILiveGiftPlayController iLiveGiftPlayController = (ILiveGiftPlayController) ZeusTransformUtils.preCheckCast(c.get(i), ILiveGiftPlayController.class, "com.byted.broadcast.lite");
        a.b("GiftCtlManager", "manager release() called with [" + iLiveGiftPlayController + "]");
        if (iLiveGiftPlayController == null) {
            return;
        }
        iLiveGiftPlayController.release();
        c.remove(i);
        a.c("GiftCtlManager", "release player " + i);
    }
}
