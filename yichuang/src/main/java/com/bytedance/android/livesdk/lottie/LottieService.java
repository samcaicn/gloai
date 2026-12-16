package com.bytedance.android.livesdk.lottie;

import com.bytedance.android.live.m.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LottieService implements com.bytedance.android.live.g.a {
    public LottieService() {
        e.a((Class<LottieService>) com.bytedance.android.live.g.a.class, this);
    }

    public /* synthetic */ void lambda$tryStartLottieAnimation$0$LottieService(long j, boolean z, ObservableEmitter observableEmitter) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new LottieAnimationEvent(j, z, new ILottieAnimationCallback(this, (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.lottie.LottieService.1
            final /* synthetic */ ObservableEmitter a;
            final /* synthetic */ LottieService b;

            {
                ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(r4, ObservableEmitter.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = observableEmitter2;
            }

            @Override // com.bytedance.android.livesdk.lottie.ILottieAnimationCallback
            public void a() {
                this.a.onNext(0);
            }

            @Override // com.bytedance.android.livesdk.lottie.ILottieAnimationCallback
            public void b() {
                this.a.onNext(1);
            }

            @Override // com.bytedance.android.livesdk.lottie.ILottieAnimationCallback
            public void c() {
                this.a.onNext(2);
            }
        }));
    }

    public Observable<Integer> tryStartLottieAnimation(final long j, final boolean z) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.lottie.-$$Lambda$LottieService$uNj3GxYMoTPY3aqshBjNipfnQsg
            public final void subscribe(ObservableEmitter observableEmitter) {
                LottieService.this.lambda$tryStartLottieAnimation$0$LottieService(j, z, observableEmitter);
            }
        });
    }

    public void finishLottieAnimation() {
        com.bytedance.android.livesdk.ak.a.a().a(new FinishLottieAnimationEvent(true));
    }
}
