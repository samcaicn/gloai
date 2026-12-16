package com.bytedance.android.livesdk.widget.gesture;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VolumeView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/VolumeView;", "Lcom/bytedance/android/livesdk/widget/gesture/IndicatorView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleInt", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ICON_ARRAY", "", "audioManager", "Landroid/media/AudioManager;", "disposable", "Lio/reactivex/disposables/Disposable;", "maxValue", "", "getIconArray", "getMaxValue", "getMinValue", "getSystemValue", "onDetachedFromWindow", "", "setValue", "value", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VolumeView extends IndicatorView {
    public static final a a = new a(null);
    private final int[] c;
    private AudioManager d;
    private float e;
    private Disposable f;

    public VolumeView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 4, null);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getMinValue() {
        return 0.0f;
    }

    public static final /* synthetic */ AudioManager a(VolumeView volumeView) {
        AudioManager audioManager = volumeView.d;
        if (audioManager == null) {
            l.c("audioManager");
        }
        return audioManager;
    }

    public /* synthetic */ VolumeView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VolumeView(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            android.content.Context r10 = (android.content.Context) r10
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            r4 = r11
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r11 = "context"
            kotlin.jvm.internal.l.d(r10, r11)
            r6 = 0
            r7 = 8
            r8 = 0
            r2 = r9
            r3 = r10
            r5 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r11 = 4
            int[] r11 = new int[r11]
            int r12 = com.byted.broadcast.lite.R.drawable.ttlive_ic_voice_mute
            java.lang.String r0 = "drawable"
            java.lang.String r2 = "ttlive_ic_voice_mute"
            int r12 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r12, r0, r2)
            r2 = 0
            r11[r2] = r12
            int r12 = com.byted.broadcast.lite.R.drawable.ttlive_ic_voice_small
            java.lang.String r2 = "ttlive_ic_voice_small"
            int r12 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r12, r0, r2)
            r2 = 1
            r11[r2] = r12
            int r12 = com.byted.broadcast.lite.R.drawable.ttlive_ic_voice_medium
            java.lang.String r2 = "ttlive_ic_voice_medium"
            int r12 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r12, r0, r2)
            r2 = 2
            r11[r2] = r12
            int r12 = com.byted.broadcast.lite.R.drawable.ttlive_ic_voice_large
            java.lang.String r2 = "ttlive_ic_voice_large"
            int r12 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r12, r0, r2)
            r0 = 3
            r11[r0] = r12
            r9.c = r11
            r11 = 1132396544(0x437f0000, float:255.0)
            r9.e = r11
            com.bytedance.android.livesdk.widget.gesture.VolumeView$1 r11 = new com.bytedance.android.livesdk.widget.gesture.VolumeView$1
            r11.<init>(r9, r10)
            java.lang.Class<java.util.concurrent.Callable> r10 = java.util.concurrent.Callable.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r10, r1)
            java.util.concurrent.Callable r10 = (java.util.concurrent.Callable) r10
            io.reactivex.Completable r10 = io.reactivex.Completable.fromCallable(r10)
            io.reactivex.Scheduler r11 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Completable r10 = r10.subscribeOn(r11)
            io.reactivex.Scheduler r11 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Completable r10 = r10.observeOn(r11)
            com.bytedance.android.livesdk.widget.gesture.VolumeView$2 r11 = new io.reactivex.functions.Action() { // from class: com.bytedance.android.livesdk.widget.gesture.VolumeView.2
                static {
                    /*
                        com.bytedance.android.livesdk.widget.gesture.VolumeView$2 r0 = new com.bytedance.android.livesdk.widget.gesture.VolumeView$2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.widget.gesture.VolumeView$2) com.bytedance.android.livesdk.widget.gesture.VolumeView.2.a com.bytedance.android.livesdk.widget.gesture.VolumeView$2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.VolumeView.AnonymousClass2.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.VolumeView.AnonymousClass2.<init>():void");
                }

                public final void run() {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.VolumeView.AnonymousClass2.run():void");
                }
            }
            java.lang.Class<io.reactivex.functions.Action> r12 = io.reactivex.functions.Action.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r12, r1)
            io.reactivex.functions.Action r11 = (io.reactivex.functions.Action) r11
            io.reactivex.functions.Consumer r12 = com.bytedance.android.live.core.rxutils.j.b()
            io.reactivex.disposables.Disposable r10 = r10.subscribe(r11, r12)
            java.lang.String r11 = "Completable.fromCallable…xUtil.getNoOpThrowable())"
            kotlin.jvm.internal.l.b(r10, r11)
            r9.f = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.VolumeView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: VolumeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/VolumeView$Companion;", "", "()V", "TAG", "", "VOLUME_MAX_VALUE", "", "VOLUME_MIN_VALUE", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f.isDisposed()) {
            return;
        }
        this.f.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public void setValue(float value) {
        int i = (int) value;
        Logger.d("VolumeView", "setValue, newValue=" + i);
        try {
            AudioManager audioManager = this.d;
            if (audioManager == null) {
                l.c("audioManager");
            }
            audioManager.setStreamVolume(3, i, 8);
        } catch (Throwable th) {
            Logger.d("VolumeView", "setValue, fail due to " + th.getMessage());
        }
        b(i);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    /* renamed from: getMaxValue, reason: from getter */
    public float getE() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    public float getSystemValue() {
        if (this.d == null) {
            l.c("audioManager");
        }
        return r0.getStreamVolume(3);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IndicatorView
    /* renamed from: getIconArray, reason: from getter */
    public int[] getC() {
        return this.c;
    }
}
