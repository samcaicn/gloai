package com.bytedance.android.livesdk.gift.platform.business.effect.player;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayController;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.gift.IResultMonitor;
import com.bytedance.common.utility.Logger;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.live.alphaplayer.c;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.controller.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: LiveGiftPlayController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements ILiveGiftPlayController {
    private Context a;
    private LifecycleOwner b;
    private IPlayerActionListener c;
    private IResultMonitor d;
    private a e;
    private final IHostPlugin f;
    private com.ss.android.ugc.aweme.live.alphaplayer.a.a g;
    private com.ss.android.ugc.aweme.live.alphaplayer.a.b h;

    public b(Context context, IHostPlugin iHostPlugin) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IHostPlugin iHostPlugin2 = (IHostPlugin) ZeusTransformUtils.wrapperContextForParams(iHostPlugin, IHostPlugin.class, "com.byted.broadcast.lite");
        this.g = new com.ss.android.ugc.aweme.live.alphaplayer.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.b.b.1
            public void a(int i, int i2, a.d dVar) {
                float f = i;
                float f2 = i2;
                b.this.a(f, f2, dVar);
                if (b.this.c != null) {
                    View f3 = b.this.e.f();
                    b.this.a(f3.getMeasuredWidth(), f3.getMeasuredHeight(), f, f2, dVar);
                }
            }

            public void a() {
                if (b.this.c != null) {
                    b.this.c.onStart();
                }
            }

            public void b() {
                if (b.this.c != null) {
                    b.this.c.onEnd();
                }
            }
        };
        this.h = new com.ss.android.ugc.aweme.live.alphaplayer.a.b() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.b.b.2
            public void a(boolean z, String str, int i, int i2, String str2) {
                if (b.this.d != null) {
                    b.this.d.monitor(z, str, i, i2, str2);
                }
            }

            public void a(String str, Exception exc) {
                com.bytedance.android.live.core.b.a.c("LiveGiftPlay", "create " + str + " failure, errorMsg: " + exc.toString());
                com.bytedance.android.live.core.b.a.a(6, "LiveGiftPlay", exc.getStackTrace());
            }
        };
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = iHostPlugin2;
    }

    public void initialize(LifecycleOwner lifecycleOwner) {
        this.b = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        a();
    }

    private void a() {
        if (this.a == null || this.b == null) {
            Logger.e("LiveGiftPlay", "context or lifecycleOwner is null!");
            return;
        }
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.e;
        if (aVar != null) {
            aVar.d();
        }
        c a = new c().a(this.a).a(this.b);
        f fVar = new f(this.a);
        com.bytedance.android.live.core.b.a.c("LiveGiftPlay", "use " + fVar.i());
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a a2 = com.ss.android.ugc.aweme.live.alphaplayer.controller.b.a(true, a, fVar);
        this.e = a2;
        a2.a(this.g);
        this.e.a(this.h);
    }

    public void attachAlphaView(ViewGroup viewGroup) {
        if (this.e != null) {
            com.bytedance.android.live.core.b.a.b("LiveGiftPlay", "attachAlphaView() called with: playerController = [" + this.e + "]");
            this.e.a(viewGroup);
        }
    }

    public void detachAlphaView(ViewGroup viewGroup) {
        if (this.e != null) {
            com.bytedance.android.live.core.b.a.b("LiveGiftPlay", "detachAlphaView() called with: playerController = [" + this.e + "]");
            this.e.b(viewGroup);
        }
    }

    public View getAlphaView() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.e;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    public String getPlayerType() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.e;
        return aVar != null ? aVar.g() : "unknown";
    }

    public void start(String str, long j) {
        if (this.e != null) {
            com.bytedance.android.live.core.b.a.b("LiveGiftPlay", "start() called with: playerController = [" + this.e + "]");
            String a = com.bytedance.android.livesdk.gift.platform.business.effect.c.b.a(str);
            String b = com.bytedance.android.livesdk.gift.platform.business.effect.c.b.b(a);
            if (b == null || b.isEmpty()) {
                boolean exists = new File(a).exists();
                IResultMonitor iResultMonitor = this.d;
                if (iResultMonitor != null) {
                    iResultMonitor.monitor(false, "", 0, 0, "configJson is null; exist:" + exists);
                    return;
                }
                return;
            }
            com.bytedance.android.livesdk.gift.platform.business.effect.a.a aVar = null;
            try {
                aVar = (com.bytedance.android.livesdk.gift.platform.business.effect.a.a) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(b, com.bytedance.android.livesdk.gift.platform.business.effect.a.a.class), com.bytedance.android.livesdk.gift.platform.business.effect.a.a.class, "com.byted.broadcast.lite");
            } catch (JsonSyntaxException e) {
                com.bytedance.android.live.core.b.a.b("LiveGiftPlay", e);
            }
            if (aVar == null) {
                IResultMonitor iResultMonitor2 = this.d;
                if (iResultMonitor2 != null) {
                    iResultMonitor2.monitor(false, "", 0, 0, "Gson convert failed: " + b.replaceAll("\\s", ""));
                    return;
                }
                return;
            }
            com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar2 = new com.ss.android.ugc.aweme.live.alphaplayer.c.a();
            aVar2.a(j);
            if (aVar.a != null) {
                aVar2.a(new a.b(str + File.separator + aVar.a.a).a(aVar.a.b).b(aVar.a.c).c(aVar.a.f).d(aVar.a.g).e(aVar.a.d).f(aVar.a.e).a(aVar.a.h).b(aVar.a.i));
            }
            if (aVar.b != null) {
                aVar2.b(new a.b(str + File.separator + aVar.b.a).a(aVar.b.b).b(aVar.b.c).c(aVar.b.f).d(aVar.b.g).e(aVar.b.d).f(aVar.b.e).a(aVar.b.h).b(aVar.b.i));
            }
            this.e.a(aVar2);
        }
    }

    public boolean isPlaying() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.e;
        return aVar != null && aVar.a();
    }

    public void stopWhenSlideSwitch() {
        if (this.e != null) {
            com.bytedance.android.live.core.b.a.b("LiveGiftPlay", "stopWhenSlideSwitch() called with: playerController = [" + this.e + "]");
            this.e.e();
        }
    }

    public void release() {
        if (this.e != null) {
            com.bytedance.android.live.core.b.a.b("LiveGiftPlay", "release() called with: playerController = [" + this.e + "]");
            this.e.a((com.ss.android.ugc.aweme.live.alphaplayer.a.a) null);
            this.e.a((com.ss.android.ugc.aweme.live.alphaplayer.a.b) null);
            this.e.d();
            this.e = null;
        }
        this.b = null;
        this.a = ZeusTransformUtils.wrapperContext((Object) null, "com.byted.broadcast.lite");
        this.c = null;
        this.d = null;
    }

    public void setPlayerActionListener(IPlayerActionListener iPlayerActionListener) {
        this.c = (IPlayerActionListener) ZeusTransformUtils.wrapperContextForParams(iPlayerActionListener, IPlayerActionListener.class, "com.byted.broadcast.lite");
    }

    public void setMonitor(IResultMonitor iResultMonitor) {
        this.d = (IResultMonitor) ZeusTransformUtils.wrapperContextForParams(iResultMonitor, IResultMonitor.class, "com.byted.broadcast.lite");
    }

    public void removePlayerActionListener() {
        this.c = null;
    }

    public void removeMonitor() {
        this.d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        if (r0 > r8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0071, code lost:
    
        if (r0 > r8) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0076, code lost:
    
        if (r0 > r8) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(float r6, float r7, float r8, float r9, com.ss.android.ugc.aweme.live.alphaplayer.c.a.d r10) {
        /*
            r5 = this;
            float r0 = r6 / r7
            float r8 = r8 / r9
            com.ss.android.ugc.aweme.live.alphaplayer.c.a$d r9 = com.ss.android.ugc.aweme.live.alphaplayer.c.a.d.c
            if (r10 == r9) goto L1d
            com.ss.android.ugc.aweme.live.alphaplayer.c.a$d r9 = com.ss.android.ugc.aweme.live.alphaplayer.c.a.d.d
            if (r10 == r9) goto L1d
            com.ss.android.ugc.aweme.live.alphaplayer.c.a$d r9 = com.ss.android.ugc.aweme.live.alphaplayer.c.a.d.e
            if (r10 == r9) goto L1d
            com.ss.android.ugc.aweme.live.alphaplayer.c.a$d r9 = com.ss.android.ugc.aweme.live.alphaplayer.c.a.d.g
            if (r10 == r9) goto L1d
            com.ss.android.ugc.aweme.live.alphaplayer.c.a$d r9 = com.ss.android.ugc.aweme.live.alphaplayer.c.a.d.f
            if (r10 != r9) goto L18
            goto L1d
        L18:
            int r9 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r9 <= 0) goto L21
            goto L26
        L1d:
            int r9 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r9 <= 0) goto L26
        L21:
            float r9 = r6 / r8
            r1 = r9
            r9 = r6
            goto L29
        L26:
            float r9 = r7 * r8
            r1 = r7
        L29:
            int[] r2 = com.bytedance.android.livesdk.gift.platform.business.effect.player.b.AnonymousClass3.a
            int r10 = r10.ordinal()
            r10 = r2[r10]
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 0
            switch(r10) {
                case 1: goto L39;
                case 2: goto L74;
                case 3: goto L6f;
                case 4: goto L67;
                case 5: goto L62;
                case 6: goto L59;
                case 7: goto L4f;
                case 8: goto L4c;
                case 9: goto L45;
                case 10: goto L42;
                case 11: goto L3c;
                default: goto L37;
            }
        L37:
            r6 = r9
            r7 = r1
        L39:
            r8 = 0
            goto L86
        L3c:
            float r8 = r8 * r7
            float r6 = r6 - r8
            r3 = r6
            r6 = r8
            goto L39
        L42:
            float r6 = r7 * r8
            goto L39
        L45:
            float r8 = r6 / r8
            float r7 = r7 - r8
            r4 = r8
            r8 = r7
            r7 = r4
            goto L86
        L4c:
            float r7 = r6 / r8
            goto L39
        L4f:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L55
            float r6 = r6 - r9
            goto L83
        L55:
            float r7 = r7 - r1
            float r7 = r7 / r2
            r8 = r7
            goto L7d
        L59:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L5e
            goto L78
        L5e:
            float r6 = r9 - r6
            float r6 = -r6
            goto L84
        L62:
            int r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r6 <= 0) goto L37
            goto L78
        L67:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L80
            float r6 = r1 - r7
            float r6 = -r6
            goto L7c
        L6f:
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 <= 0) goto L80
            goto L37
        L74:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L80
        L78:
            float r6 = r1 - r7
            float r6 = -r6
            float r6 = r6 / r2
        L7c:
            r8 = r6
        L7d:
            r6 = r9
            r7 = r1
            goto L86
        L80:
            float r6 = r9 - r6
            float r6 = -r6
        L83:
            float r6 = r6 / r2
        L84:
            r3 = r6
            goto L37
        L86:
            com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener r9 = r5.c
            if (r9 == 0) goto L8d
            r9.updateTextEffectPosition(r6, r7, r3, r8)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.player.b.a(float, float, float, float, com.ss.android.ugc.aweme.live.alphaplayer.c.a$d):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGiftPlayController.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.effect.b.b$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.d.values().length];
            a = iArr;
            try {
                iArr[a.d.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.d.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a.d.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.d.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[a.d.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[a.d.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[a.d.b.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[a.d.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[a.d.i.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[a.d.j.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[a.d.k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f, float f2, a.d dVar) {
        View f3 = this.e.f();
        if (f3 == null || f3.getParent() == null || !ZeusTransformUtils.instanceOf(f3.getParent(), FrameLayout.class)) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(f3.getParent(), FrameLayout.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(frameLayout.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        int b = an.b();
        int a = an.a();
        float f4 = f2 / f;
        switch (AnonymousClass3.a[dVar.ordinal()]) {
            case 7:
                if (a > b * f4) {
                    layoutParams.width = b;
                    layoutParams.height = (int) (f4 * layoutParams.width);
                } else {
                    layoutParams.height = a;
                    layoutParams.width = (int) (layoutParams.height / f4);
                }
                layoutParams.gravity = 17;
                break;
            case 8:
                layoutParams.width = b;
                layoutParams.height = (int) (f4 * layoutParams.width);
                layoutParams.gravity = 48;
                break;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                layoutParams.width = b;
                layoutParams.height = (int) (f4 * layoutParams.width);
                layoutParams.gravity = 80;
                break;
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                layoutParams.height = a;
                layoutParams.width = (int) (layoutParams.height / f4);
                layoutParams.gravity = 8388611;
                break;
            case 11:
                layoutParams.height = a;
                layoutParams.width = (int) (layoutParams.height / f4);
                layoutParams.gravity = 8388613;
                break;
            default:
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 17;
                break;
        }
        frameLayout.setLayoutParams(layoutParams);
    }
}
