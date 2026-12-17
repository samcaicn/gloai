package com.bytedance.android.livesdk.widget.gesture;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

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
    */
    public VolumeView(Context context, AttributeSet attributeSet, int i) {
        super(r10, r4, i, 0, 8, null);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.c = new int[]{ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_voice_mute, "drawable", "ttlive_ic_voice_mute"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_voice_small, "drawable", "ttlive_ic_voice_small"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_voice_medium, "drawable", "ttlive_ic_voice_medium"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_voice_large, "drawable", "ttlive_ic_voice_large")};
        this.e = 255.0f;
        Disposable subscribe = Completable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new Callable<Object>(this, context2) { // from class: com.bytedance.android.livesdk.widget.gesture.VolumeView.1
            final /* synthetic */ VolumeView a;
            final /* synthetic */ Context b;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.a = this;
                this.b = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public /* synthetic */ Object call() {
                return Boolean.valueOf(call());
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                VolumeView volumeView = this.a;
                Object systemService = this.b.getSystemService(LiveMode.SCENE_AUDIO);
                if (systemService != null) {
                    volumeView.d = (AudioManager) ZeusTransformUtils.preCheckCast(systemService, AudioManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.a.e = VolumeView.a(r0).getStreamMaxVolume(3);
                    VolumeView volumeView2 = this.a;
                    volumeView2.setStepValue(volumeView2.e / 10);
                    if (0.0f == this.a.getC()) {
                        this.a.setStepValue(1.0f);
                    }
                    VolumeView volumeView3 = this.a;
                    volumeView3.setCurrentValue(volumeView3.getSystemValue());
                    return 1;
                }
                throw new u("null cannot be cast to non-null type android.media.AudioManager");
            }
        }, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.android.livesdk.widget.gesture.VolumeView.2
            public final void run() {
            }
        }, Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.b());
        l.b(subscribe, "Completable.fromCallable…xUtil.getNoOpThrowable())");
        this.f = subscribe;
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
