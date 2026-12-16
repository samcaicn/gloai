package com.bytedance.android.live.effect.view;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.u;

/* compiled from: EffectLiveCameraActivityProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bJ\b\u0010\r\u001a\u00020\nH\u0014J\b\u0010\u000e\u001a\u00020\nH\u0014J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\u0014\u0010\u0011\u001a\u00020\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLiveCameraActivityProxy;", "Lcom/bytedance/android/live/effect/view/LiveEffectActivityProxy;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroid/support/v4/app/FragmentActivity;)V", "rxBusSubscribe", "Lio/reactivex/disposables/Disposable;", "touchEventFun", "Lkotlin/Function1;", "Lcom/bytedance/android/live/effect/gesture/LiveTouchEvent;", "", "bindTouchEvent", "touch", "onCreate", "onDestroy", "onEvent", NotificationCompat.CATEGORY_EVENT, "register", "clazz", "Ljava/lang/Class;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectLiveCameraActivityProxy extends LiveEffectActivityProxy {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f4162a;

    /* renamed from: c, reason: collision with root package name */
    private Function1<? super com.bytedance.android.live.effect.g.a, ab> f4163c;

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onCreate() {
        super.onCreate();
        a(com.bytedance.android.live.effect.g.a.class);
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.f4162a;
        if (disposable != null) {
            disposable.isDisposed();
        }
        Disposable disposable2 = this.f4162a;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.effect.g.a aVar) {
        Function1<? super com.bytedance.android.live.effect.g.a, ab> function1 = this.f4163c;
        if (function1 != null) {
            function1.invoke(aVar);
        }
    }

    private final void a(Class<?> cls) {
        this.f4162a = com.bytedance.android.livesdk.ak.a.a().a(cls).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EffectLiveCameraActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<Object> {
        a() {
        }

        public final void accept(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.effect.g.a.class)) {
                EffectLiveCameraActivityProxy effectLiveCameraActivityProxy = EffectLiveCameraActivityProxy.this;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.gesture.LiveTouchEvent");
                }
                effectLiveCameraActivityProxy.a((com.bytedance.android.live.effect.g.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.g.a.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
