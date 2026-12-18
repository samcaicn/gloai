package com.bytedance.android.livesdk.gift.platform.business.effect.player;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.t;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.effect.c.e;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayController;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.gift.IResultMonitor;
import com.bytedance.android.livesdkapi.model.GiftPlayerAutoReleaseSwitch;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GiftPlayerLifecycleController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private Context a;
    private FrameLayout b;
    private IPlayerActionListener c;
    private IResultMonitor d;
    private ILiveGiftPlayController e;
    private long f;
    private InterfaceC0136a g;
    private Runnable h;
    private boolean i;
    private long j;
    private long k;
    private long l;

    /* compiled from: GiftPlayerLifecycleController.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.effect.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0136a {
        boolean a();
    }

    public a(Context context, FrameLayout frameLayout, IPlayerActionListener iPlayerActionListener, InterfaceC0136a interfaceC0136a, IResultMonitor iResultMonitor) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IPlayerActionListener iPlayerActionListener2 = (IPlayerActionListener) ZeusTransformUtils.wrapperContextForParams(iPlayerActionListener, IPlayerActionListener.class, "com.byted.broadcast.lite");
        InterfaceC0136a interfaceC0136a2 = (InterfaceC0136a) ZeusTransformUtils.wrapperContextForParams(interfaceC0136a, InterfaceC0136a.class, "com.byted.broadcast.lite");
        IResultMonitor iResultMonitor2 = (IResultMonitor) ZeusTransformUtils.wrapperContextForParams(iResultMonitor, IResultMonitor.class, "com.byted.broadcast.lite");
        this.f = 15000L;
        this.h = new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.b.-$$Lambda$a$VmdQAinnVw_YgbDfozD0OodsNWU
            @Override // java.lang.Runnable
            public final void run() {
                a.this.d();
            }
        };
        this.i = true;
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.b = frameLayout;
        this.d = iResultMonitor2;
        this.g = interfaceC0136a2;
        this.c = new IPlayerActionListener(this, iPlayerActionListener2) { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.b.a.1
            final /* synthetic */ IPlayerActionListener a;
            final /* synthetic */ a b;

            {
                IPlayerActionListener iPlayerActionListener3 = (IPlayerActionListener) ZeusTransformUtils.wrapperContextForParams(iPlayerActionListener2, IPlayerActionListener.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = iPlayerActionListener3;
            }

            public void updateTextEffectPosition(float f, float f2, float f3, float f4) {
                IPlayerActionListener iPlayerActionListener3 = this.a;
                if (iPlayerActionListener3 != null) {
                    iPlayerActionListener3.updateTextEffectPosition(f, f2, f3, f4);
                }
            }

            public void onStart() {
                this.b.i = false;
                IPlayerActionListener iPlayerActionListener3 = this.a;
                if (iPlayerActionListener3 != null) {
                    iPlayerActionListener3.onStart();
                }
            }

            public void onStop() {
                this.b.i = true;
                IPlayerActionListener iPlayerActionListener3 = this.a;
                if (iPlayerActionListener3 != null) {
                    iPlayerActionListener3.onStop();
                }
                e.a(e.a.playcontroller_end, this.b.j, this.b.k, this.b.l);
                this.b.f();
            }

            public void onEnd() {
                this.b.i = true;
                IPlayerActionListener iPlayerActionListener3 = this.a;
                if (iPlayerActionListener3 != null) {
                    iPlayerActionListener3.onEnd();
                }
                this.b.f();
                e.a(e.a.playcontroller_end, this.b.j, this.b.k, this.b.l);
            }
        };
    }

    public void a(String str, long j, long j2, long j3) {
        t.a().removeCallbacks(this.h);
        ILiveGiftPlayController c = c();
        if (c == null) {
            com.bytedance.android.live.core.b_.a.c("GiftCtlManager", "play gift video fail, because player is null.");
            return;
        }
        this.j = j;
        this.k = j2;
        this.l = j3;
        e.a(e.a.playcontroller_start, this.j, this.k, this.l);
        c.start(str, j);
    }

    private ILiveGiftPlayController c() {
        ViewGroup viewGroup;
        if (this.e == null) {
            ILiveGiftPlayController iLiveGiftPlayController = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).giftPlayControllerManager().get(this.a.hashCode());
            this.e = iLiveGiftPlayController;
            if (iLiveGiftPlayController == null && ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class)) {
                this.e = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).giftPlayControllerManager().initializeForPlay(this.a.hashCode(), (FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite"));
            }
            ILiveGiftPlayController iLiveGiftPlayController2 = this.e;
            if (iLiveGiftPlayController2 == null) {
                return null;
            }
            iLiveGiftPlayController2.setPlayerActionListener(this.c);
            this.e.setMonitor(this.d);
            View alphaView = this.e.getAlphaView();
            if (alphaView != null && (viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(alphaView.getParent(), ViewGroup.class, "com.byted.broadcast.lite")) != null) {
                viewGroup.removeView(alphaView);
            }
            this.e.attachAlphaView(this.b);
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        boolean e = e();
        ILiveGiftPlayController iLiveGiftPlayController = this.e;
        boolean z = iLiveGiftPlayController != null && iLiveGiftPlayController.isPlaying();
        com.bytedance.android.live.core.b_.a.b("GiftCtlManager", "timer start :message = " + e + ", media-playing = " + z + ", playEnd = " + this.i);
        if (e || z || !this.i) {
            f();
        } else {
            a();
        }
    }

    private boolean e() {
        InterfaceC0136a interfaceC0136a = this.g;
        if (interfaceC0136a != null) {
            return interfaceC0136a.a();
        }
        return false;
    }

    public void a() {
        com.bytedance.android.live.core.b_.a.a(3, "GiftCtlManager", Thread.currentThread().getStackTrace());
        com.bytedance.android.live.core.b_.a.b("GiftCtlManager", "controller release() called with [" + this.e + "]");
        ILiveGiftPlayController iLiveGiftPlayController = this.e;
        if (iLiveGiftPlayController != null) {
            iLiveGiftPlayController.stopWhenSlideSwitch();
            this.e.removePlayerActionListener();
            this.e.removeMonitor();
            this.e.detachAlphaView(this.b);
        }
        this.e = null;
        c.a().release(this.a.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (((GiftPlayerAutoReleaseSwitch) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_PLAYER_AUTO_RELEASE_SWITCH.getValue(), GiftPlayerAutoReleaseSwitch.class, "com.byted.broadcast.lite")).enable) {
            t.a().removeCallbacks(this.h);
            long j = ((GiftPlayerAutoReleaseSwitch) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_PLAYER_AUTO_RELEASE_SWITCH.getValue(), GiftPlayerAutoReleaseSwitch.class, "com.byted.broadcast.lite")).aliveDuration;
            Handler a = t.a();
            Runnable runnable = this.h;
            if (j <= 0) {
                j = this.f;
            }
            a.postDelayed(runnable, j);
        }
    }

    public void a(boolean z) {
        ILiveGiftPlayController iLiveGiftPlayController = this.e;
        if (iLiveGiftPlayController != null) {
            if (z) {
                iLiveGiftPlayController.attachAlphaView(this.b);
            } else {
                iLiveGiftPlayController.detachAlphaView(this.b);
            }
        }
    }

    public String b() {
        ILiveGiftPlayController iLiveGiftPlayController = this.e;
        return iLiveGiftPlayController != null ? iLiveGiftPlayController.getPlayerType() : "unknown";
    }
}
