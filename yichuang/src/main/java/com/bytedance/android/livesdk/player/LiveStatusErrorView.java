package com.bytedance.android.livesdk.player;

import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.livepullstream.api.ILiveStatusErrorView;
import com.bytedance.android.livesdk.player.utils.LivePlayerResUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LiveStatusErrorView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0000H\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveStatusErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/bytedance/android/live/livepullstream/api/ILiveStatusErrorView;", "context", "Landroid/content/Context;", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;)V", "background", "Lcom/facebook/drawee/view/SimpleDraweeView;", "description", "Landroid/widget/TextView;", "hideTextScene", "", "icon", "Landroid/widget/ImageView;", "lastHeight", "", "lastWidth", "getScene", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", AppConstants.BUNDLE_TITLE, "adjustLayoutParams", "", "width", "height", "topMargin", "adjustRatio", "getView", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.w, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveStatusErrorView extends ConstraintLayout implements ILiveStatusErrorView {
    public static final a a = new a(null);
    private static final int j = LivePlayerResUtils.a.a(169.0f);
    private static final int k = LivePlayerResUtils.a.a(130.0f);
    private final SimpleDraweeView b;
    private final ImageView c;
    private final TextView d;
    private final TextView e;
    private int f;
    private int g;
    private List<? extends ILivePlayerScene> h;
    private final ILivePlayerScene i;

    /* renamed from: getView, reason: collision with other method in class */
    public LiveStatusErrorView m6getView() {
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveStatusErrorView(android.content.Context r4, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene r5) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LiveStatusErrorView.<init>(android.content.Context, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene):void");
    }

    /* renamed from: getScene, reason: from getter */
    public final ILivePlayerScene getI() {
        return this.i;
    }

    public /* synthetic */ View getView() {
        return (View) ZeusTransformUtils.preCheckCast(m6getView(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LiveStatusErrorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveStatusErrorView$Companion;", "", "()V", "ICON_HEIGHT", "", "ICON_WIDTH", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.w$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        if (this.f == getWidth() && this.g == getHeight()) {
            return;
        }
        if (kotlin.collections.s.a((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.i)) {
            this.d.setVisibility(8);
            this.e.setVisibility(8);
            this.c.setScaleX(0.6f);
            this.c.setScaleY(0.6f);
            if (kotlin.jvm.internal.l.a(this.i, LivePlayerScene.INSTANCE.getPROFILE_PREVIEW())) {
                this.c.setVisibility(8);
                return;
            } else {
                this.c.setVisibility(0);
                return;
            }
        }
        if (getWidth() > 0 && (getWidth() < j || getHeight() < k * 2)) {
            this.c.setScaleX(0.7f);
            this.c.setScaleY(0.7f);
            this.d.setScaleX(0.7f);
            this.d.setScaleY(0.7f);
            this.e.setScaleX(0.7f);
            this.e.setScaleY(0.7f);
        }
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        this.f = getWidth();
        this.g = getHeight();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a();
    }

    public void adjustLayoutParams(int width, int height, int topMargin) {
        Log.d("LiveStatusErrorView", "adjustLayoutParams width : " + width + " , height : " + height + " , topMargin : " + topMargin);
        int b2 = width > LivePlayerResUtils.b() ? LivePlayerResUtils.b() : width;
        if (width > height) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b2, height);
            layoutParams.topMargin = topMargin;
            kotlin.ab abVar = kotlin.ab.a;
            setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        post((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LiveStatusErrorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.w$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveStatusErrorView.this.c.setScaleX(0.7f);
            LiveStatusErrorView.this.c.setScaleY(0.7f);
            LiveStatusErrorView.this.d.setScaleX(0.7f);
            LiveStatusErrorView.this.d.setScaleY(0.7f);
            LiveStatusErrorView.this.e.setScaleX(0.7f);
            LiveStatusErrorView.this.e.setScaleY(0.7f);
        }
    }

    /* compiled from: LiveStatusErrorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.w$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveStatusErrorView.this.c.setScaleX(1.0f);
            LiveStatusErrorView.this.c.setScaleY(1.0f);
            LiveStatusErrorView.this.d.setScaleX(1.0f);
            LiveStatusErrorView.this.d.setScaleY(1.0f);
            LiveStatusErrorView.this.e.setScaleX(1.0f);
            LiveStatusErrorView.this.e.setScaleY(1.0f);
        }
    }
}
