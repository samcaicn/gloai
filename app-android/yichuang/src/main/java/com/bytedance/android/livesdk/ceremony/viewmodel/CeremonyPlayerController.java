package com.bytedance.android.livesdk.ceremony.viewmodel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.player.ITextureViewPlayerController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CeremonyPlayerController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0010J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController;", "", "()V", "ceremonyPlayActionListener", "Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;", "getCeremonyPlayActionListener", "()Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;", "setCeremonyPlayActionListener", "(Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;)V", "listener", "Lcom/bytedance/android/livesdkapi/depend/live/gift/IPlayerActionListener;", "playerController", "Lcom/bytedance/android/livesdkapi/depend/live/player/ITextureViewPlayerController;", "videoContainer", "Landroid/widget/FrameLayout;", "create", "", "context", "Landroid/content/Context;", "release", "start", "filePath", "", "loop", "", "stop", "CeremonyPlayActionListener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ceremony.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CeremonyPlayerController {
    private FrameLayout a;
    private ITextureViewPlayerController b;
    private IPlayerActionListener c = (IPlayerActionListener) ZeusTransformUtils.preCheckCast(new b(), IPlayerActionListener.class, "com.byted.broadcast.lite");
    private a d;

    /* compiled from: CeremonyPlayerController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J(\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$CeremonyPlayActionListener;", "", "onEnd", "", "onStop", "updateTextEffect", "videoWidth", "", "videoHeight", "xOffset", "yOffset", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void a(float f, float f2, float f3, float f4);

        void b();
    }

    /* compiled from: CeremonyPlayerController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/ceremony/viewmodel/CeremonyPlayerController$listener$1", "Lcom/bytedance/android/livesdkapi/depend/live/gift/IPlayerActionListener;", "onEnd", "", "onStart", "onStop", "updateTextEffectPosition", "videoWidth", "", "videoHeight", "xOffset", "yOffset", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IPlayerActionListener {
        public void onStart() {
        }

        b() {
        }

        public void updateTextEffectPosition(float videoWidth, float videoHeight, float xOffset, float yOffset) {
            a d = CeremonyPlayerController.this.getD();
            if (d != null) {
                d.a(videoWidth, videoHeight, xOffset, yOffset);
            }
        }

        public void onStop() {
            a d = CeremonyPlayerController.this.getD();
            if (d != null) {
                d.a();
            }
        }

        public void onEnd() {
            a d = CeremonyPlayerController.this.getD();
            if (d != null) {
                d.b();
            }
        }
    }

    /* renamed from: a, reason: from getter */
    public final a getD() {
        return this.d;
    }

    public final void a(a aVar) {
        this.d = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public final void a(Context context) {
        ITextureViewPlayerController iTextureViewPlayerController;
        View alphaView;
        ViewParent parent;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (this.b == null && ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            ITextureViewPlayerController createTextureViewPlayer = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).giftPlayControllerManager().createTextureViewPlayer((LifecycleOwner) ZeusTransformUtils.preCheckCast(context2, LifecycleOwner.class, "com.byted.broadcast.lite"));
            this.b = createTextureViewPlayer;
            if (createTextureViewPlayer != null) {
                createTextureViewPlayer.setPlayerActionListener(this.c);
            }
            ITextureViewPlayerController iTextureViewPlayerController2 = this.b;
            if (iTextureViewPlayerController2 != null && (alphaView = iTextureViewPlayerController2.getAlphaView()) != null && (parent = alphaView.getParent()) != null) {
                if (parent == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                ITextureViewPlayerController iTextureViewPlayerController3 = this.b;
                viewGroup.removeView(iTextureViewPlayerController3 != null ? iTextureViewPlayerController3.getAlphaView() : null);
            }
            FrameLayout frameLayout = this.a;
            if (frameLayout == null || (iTextureViewPlayerController = this.b) == null) {
                return;
            }
            iTextureViewPlayerController.attachAlphaView((ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(Context context, FrameLayout frameLayout, String str, boolean z) {
        View alphaView;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(frameLayout, "videoContainer");
        l.d(str, "filePath");
        this.a = frameLayout;
        a(context2);
        ITextureViewPlayerController iTextureViewPlayerController = this.b;
        if (iTextureViewPlayerController == null || (alphaView = iTextureViewPlayerController.getAlphaView()) == null) {
            return;
        }
        alphaView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new c(str, z), Runnable.class, "com.byted.broadcast.lite"), 1000L);
    }

    /* compiled from: CeremonyPlayerController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ceremony.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        c(String str, boolean z) {
            this.b = str;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ITextureViewPlayerController iTextureViewPlayerController = CeremonyPlayerController.this.b;
            if (iTextureViewPlayerController != null) {
                iTextureViewPlayerController.start(this.b, this.c);
            }
        }
    }

    public final void b() {
        ITextureViewPlayerController iTextureViewPlayerController = this.b;
        if (iTextureViewPlayerController != null) {
            iTextureViewPlayerController.stop();
        }
    }

    public final void c() {
        ITextureViewPlayerController iTextureViewPlayerController;
        ITextureViewPlayerController iTextureViewPlayerController2 = this.b;
        if (iTextureViewPlayerController2 != null) {
            iTextureViewPlayerController2.removePlayerActionListener();
        }
        FrameLayout frameLayout = this.a;
        if (frameLayout != null && (iTextureViewPlayerController = this.b) != null) {
            iTextureViewPlayerController.detachAlphaView((ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite"));
        }
        ITextureViewPlayerController iTextureViewPlayerController3 = this.b;
        if (iTextureViewPlayerController3 != null) {
            iTextureViewPlayerController3.release();
        }
        this.a = (FrameLayout) ZeusTransformUtils.preCheckCast((Object) null, FrameLayout.class, "com.byted.broadcast.lite");
        this.b = (ITextureViewPlayerController) ZeusTransformUtils.preCheckCast((Object) null, ITextureViewPlayerController.class, "com.byted.broadcast.lite");
    }
}
