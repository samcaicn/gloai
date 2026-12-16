package com.bytedance.android.livesdk.gift.platform.business.effect.player;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.platform.business.effect.a.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.player.ITextureViewPlayerController;
import com.bytedance.common.utility.Logger;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.live.alphaplayer.c;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LiveTextureViewPlayerController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J2\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\nH\u0016J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u000eH\u0016J\b\u0010,\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/effect/player/LiveTextureViewPlayerController;", "Lcom/bytedance/android/livesdkapi/depend/live/player/ITextureViewPlayerController;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alphaPlayerAction", "Lcom/ss/android/ugc/aweme/live/alphaplayer/listener/AlphaPlayerAction;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "playerActionListener", "Lcom/bytedance/android/livesdkapi/depend/live/gift/IPlayerActionListener;", "playerController", "Lcom/ss/android/ugc/aweme/live/alphaplayer/controller/IPlayerController;", "adjustLayout", "", "videoWidth", "", "videoHeight", "scaleType", "Lcom/ss/android/ugc/aweme/live/alphaplayer/model/DataSource$ScaleType;", "attachAlphaView", "container", "Landroid/view/ViewGroup;", "createPlayerController", "detachAlphaView", "getAlphaView", "Landroid/view/View;", "initialize", "release", "removePlayerActionListener", "resizeVideoSize", "viewWidth", "", "viewHeight", "originVideoWidth", "originVideoHeight", "setPlayerActionListener", "listener", "start", "filePath", "", "loop", "", "stop", "stopWhenSlideSwitch", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.effect.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveTextureViewPlayerController implements ITextureViewPlayerController {
    public static final a a = new a(null);
    private LifecycleOwner b;
    private IPlayerActionListener c;
    private com.ss.android.ugc.aweme.live.alphaplayer.controller.a d;
    private final com.ss.android.ugc.aweme.live.alphaplayer.a.a e = (com.ss.android.ugc.aweme.live.alphaplayer.a.a) ZeusTransformUtils.preCheckCast(new b(), com.ss.android.ugc.aweme.live.alphaplayer.a.a.class, "com.byted.broadcast.lite");
    private Context f;

    public LiveTextureViewPlayerController(Context context) {
        this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    /* compiled from: LiveTextureViewPlayerController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/effect/player/LiveTextureViewPlayerController$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.effect.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: LiveTextureViewPlayerController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\"\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/effect/player/LiveTextureViewPlayerController$alphaPlayerAction$1", "Lcom/ss/android/ugc/aweme/live/alphaplayer/listener/AlphaPlayerAction;", "endAction", "", "onVideoSizeChange", "videoWidth", "", "videoHeight", "scaleType", "Lcom/ss/android/ugc/aweme/live/alphaplayer/model/DataSource$ScaleType;", "startAction", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.effect.b.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements com.ss.android.ugc.aweme.live.alphaplayer.a.a {
        b() {
        }

        public void a(int i, int i2, a.d dVar) {
            LiveTextureViewPlayerController.this.a(i, i2, dVar);
            com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = LiveTextureViewPlayerController.this.d;
            View f = aVar != null ? aVar.f() : null;
            LiveTextureViewPlayerController.this.a(f != null ? f.getMeasuredWidth() : 0.0f, f != null ? f.getMeasuredHeight() : 0.0f, i, i2, dVar);
        }

        public void b() {
            IPlayerActionListener iPlayerActionListener = LiveTextureViewPlayerController.this.c;
            if (iPlayerActionListener != null) {
                iPlayerActionListener.onEnd();
            }
        }

        public void a() {
            IPlayerActionListener iPlayerActionListener = LiveTextureViewPlayerController.this.c;
            if (iPlayerActionListener != null) {
                iPlayerActionListener.onStart();
            }
        }
    }

    public void initialize(LifecycleOwner owner) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(owner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(lifecycleOwner, "owner");
        this.b = lifecycleOwner;
        a();
    }

    private final void a() {
        if (this.f == null || this.b == null) {
            Logger.e("LiveTextureViewPlayerController", "context or lifecycleOwner is null!");
            return;
        }
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.d();
        }
        c a2 = new c().a(this.f).a(this.b);
        l.b(a2, "configuration");
        a2.a(1);
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a a3 = com.ss.android.ugc.aweme.live.alphaplayer.controller.b.a(true, a2, (com.ss.android.ugc.aweme.live.alphaplayer.d.c) ZeusTransformUtils.preCheckCast(new com.ss.android.ugc.aweme.live.alphaplayer.d.b(), com.ss.android.ugc.aweme.live.alphaplayer.d.c.class, "com.byted.broadcast.lite"));
        this.d = a3;
        if (a3 != null) {
            a3.a(this.e);
        }
    }

    public void release() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.d();
        }
        this.b = (LifecycleOwner) ZeusTransformUtils.preCheckCast((Object) null, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.f = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public void attachAlphaView(ViewGroup container) {
        l.d(container, "container");
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.a(container);
        }
    }

    public void detachAlphaView(ViewGroup container) {
        l.d(container, "container");
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.b(container);
        }
    }

    public View getAlphaView() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    public void start(String filePath, boolean loop) {
        l.d(filePath, "filePath");
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            com.bytedance.android.live.core.b.a.b("LiveTextureViewPlayerController", "start() called with: playerController = [" + aVar + ']');
            String b2 = com.bytedance.android.livesdk.gift.platform.business.effect.c.b.b(com.bytedance.android.livesdk.gift.platform.business.effect.c.b.a(filePath));
            if (b2 != null) {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                    return;
                }
                com.bytedance.android.livesdk.gift.platform.business.effect.a.a aVar2 = (com.bytedance.android.livesdk.gift.platform.business.effect.a.a) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.effect.a.a.class, "com.byted.broadcast.lite");
                try {
                    aVar2 = (com.bytedance.android.livesdk.gift.platform.business.effect.a.a) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(b2, com.bytedance.android.livesdk.gift.platform.business.effect.a.a.class), com.bytedance.android.livesdk.gift.platform.business.effect.a.a.class, "com.byted.broadcast.lite");
                } catch (JsonSyntaxException e) {
                    com.bytedance.android.live.core.b.a.b("LiveTextureViewPlayerController", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
                if (aVar2 == null) {
                    return;
                }
                com.ss.android.ugc.aweme.live.alphaplayer.c.a aVar3 = new com.ss.android.ugc.aweme.live.alphaplayer.c.a();
                aVar3.a(loop);
                a.C0135a c0135a = aVar2.a;
                if (c0135a != null) {
                    a.b bVar = new a.b(filePath + File.separator + c0135a.a);
                    bVar.a(c0135a.b);
                    aVar3.a(bVar);
                }
                a.C0135a c0135a2 = aVar2.b;
                if (c0135a2 != null) {
                    a.b bVar2 = new a.b(filePath + File.separator + c0135a2.a);
                    bVar2.a(c0135a2.b);
                    aVar3.b(bVar2);
                }
                aVar.a(aVar3);
            }
        }
    }

    public void stopWhenSlideSwitch() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void setPlayerActionListener(IPlayerActionListener listener) {
        IPlayerActionListener iPlayerActionListener = (IPlayerActionListener) ZeusTransformUtils.wrapperContextForParams(listener, IPlayerActionListener.class, "com.byted.broadcast.lite");
        l.d(iPlayerActionListener, "listener");
        this.c = iPlayerActionListener;
    }

    public void removePlayerActionListener() {
        this.c = (IPlayerActionListener) ZeusTransformUtils.preCheckCast((Object) null, IPlayerActionListener.class, "com.byted.broadcast.lite");
    }

    public void stop() {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        if (aVar != null) {
            aVar.c();
        }
        IPlayerActionListener iPlayerActionListener = this.c;
        if (iPlayerActionListener != null) {
            iPlayerActionListener.onStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2, a.d dVar) {
        com.ss.android.ugc.aweme.live.alphaplayer.controller.a aVar = this.d;
        View f = aVar != null ? aVar.f() : null;
        if (f == null || f.getParent() == null || !ZeusTransformUtils.instanceOf(f.getParent(), FrameLayout.class)) {
            return;
        }
        ViewParent parent = f.getParent();
        if (parent == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(parent, FrameLayout.class, "com.byted.broadcast.lite");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        int b2 = an.b();
        int a2 = an.a();
        float f2 = i2 / i;
        if (dVar != null) {
            int i3 = e.a[dVar.ordinal()];
            if (i3 == 1) {
                if (a2 > b2 * f2) {
                    layoutParams2.width = b2;
                    layoutParams2.height = (int) (f2 * layoutParams2.width);
                } else {
                    layoutParams2.height = a2;
                    layoutParams2.width = (int) (layoutParams2.height / f2);
                }
                layoutParams2.gravity = 17;
            } else if (i3 == 2) {
                layoutParams2.width = b2;
                layoutParams2.height = a2;
                layoutParams2.gravity = 48;
            } else if (i3 == 3) {
                layoutParams2.width = b2;
                layoutParams2.height = (int) (f2 * layoutParams2.width);
                layoutParams2.gravity = 80;
            } else if (i3 == 4) {
                layoutParams2.height = a2;
                layoutParams2.width = (int) (layoutParams2.height / f2);
                layoutParams2.gravity = 8388611;
            } else if (i3 == 5) {
                layoutParams2.height = a2;
                layoutParams2.width = (int) (layoutParams2.height / f2);
                layoutParams2.gravity = 8388613;
            }
            frameLayout.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0065, code lost:
    
        if (r0 > r8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0072, code lost:
    
        if (r0 > r8) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0077, code lost:
    
        if (r0 > r8) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(float r6, float r7, float r8, float r9, com.ss.android.ugc.aweme.live.alphaplayer.c.a.d r10) {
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
            r2 = 0
            if (r10 != 0) goto L2e
            goto L88
        L2e:
            int[] r3 = com.bytedance.android.livesdk.gift.platform.business.effect.player.e.b
            int r10 = r10.ordinal()
            r10 = r3[r10]
            r3 = 2
            switch(r10) {
                case 1: goto L8a;
                case 2: goto L75;
                case 3: goto L70;
                case 4: goto L68;
                case 5: goto L63;
                case 6: goto L5a;
                case 7: goto L4f;
                case 8: goto L4c;
                case 9: goto L45;
                case 10: goto L42;
                case 11: goto L3c;
                default: goto L3a;
            }
        L3a:
            goto L88
        L3c:
            float r8 = r8 * r7
            float r6 = r6 - r8
            r2 = r6
            r6 = r8
            goto L8a
        L42:
            float r6 = r7 * r8
            goto L8a
        L45:
            float r8 = r6 / r8
            float r7 = r7 - r8
            r4 = r8
            r8 = r7
            r7 = r4
            goto L8b
        L4c:
            float r7 = r6 / r8
            goto L8a
        L4f:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L55
            float r6 = r6 - r9
            goto L85
        L55:
            float r7 = r7 - r1
            float r6 = (float) r3
            float r7 = r7 / r6
            r8 = r7
            goto L7f
        L5a:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L5f
            goto L79
        L5f:
            float r6 = r9 - r6
            float r6 = -r6
            goto L87
        L63:
            int r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r6 <= 0) goto L88
            goto L79
        L68:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L82
            float r6 = r1 - r7
            float r6 = -r6
            goto L7e
        L70:
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 <= 0) goto L82
            goto L88
        L75:
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L82
        L79:
            float r6 = r1 - r7
            float r6 = -r6
            float r7 = (float) r3
            float r6 = r6 / r7
        L7e:
            r8 = r6
        L7f:
            r6 = r9
            r7 = r1
            goto L8b
        L82:
            float r6 = r9 - r6
            float r6 = -r6
        L85:
            float r7 = (float) r3
            float r6 = r6 / r7
        L87:
            r2 = r6
        L88:
            r6 = r9
            r7 = r1
        L8a:
            r8 = 0
        L8b:
            com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener r9 = r5.c
            if (r9 == 0) goto L94
            if (r9 == 0) goto L94
            r9.updateTextEffectPosition(r6, r7, r2, r8)
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.player.LiveTextureViewPlayerController.a(float, float, float, float, com.ss.android.ugc.aweme.live.alphaplayer.c.a$d):void");
    }
}
