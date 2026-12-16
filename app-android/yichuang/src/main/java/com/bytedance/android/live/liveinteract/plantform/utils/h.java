package com.bytedance.android.live.liveinteract.plantform.utils;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.plantform.utils.h;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.j;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.utils.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import org.json.JSONObject;

/* compiled from: LottieResourceUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {

    /* compiled from: LottieResourceUtils.java */
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.g.h$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static class AnonymousClass1 extends g {
        final /* synthetic */ LifecycleOwner a;
        final /* synthetic */ LottieAnimationView b;

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(Throwable th) {
        }

        AnonymousClass1(LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView) {
            this.a = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.b = lottieAnimationView;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(long j, final String str) {
            ac acVar = (ac) ZeusTransformUtils.preCheckCast(Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$h$1$kk_rGGUALZFzH3S-gnsV2_94pqg
                public final void subscribe(SingleEmitter singleEmitter) {
                    h.AnonymousClass1.a(str, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(d.a(this.a)), ac.class, "com.byted.broadcast.lite");
            final LottieAnimationView lottieAnimationView = this.b;
            acVar.a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.g.-$$Lambda$h$1$MEN2wkmZPM5g0E-VyeB3FaGK8FE
                public final void accept(Object obj) {
                    h.AnonymousClass1.a(lottieAnimationView, (JSONObject) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(String str, SingleEmitter singleEmitter) throws Exception {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
            e.b a = e.a(str);
            singleEmitter2.onSuccess(new JSONObject(q.b(new File(a != null ? a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : null))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(LottieAnimationView lottieAnimationView, JSONObject jSONObject) throws Exception {
            j lottiePlayService = ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).getLottiePlayService();
            if (lottiePlayService != null) {
                lottiePlayService.startLotteryAnimation(jSONObject, lottieAnimationView);
            }
        }
    }

    public static void a(long j, LottieAnimationView lottieAnimationView, LifecycleOwner lifecycleOwner) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), lottieAnimationView);
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            return;
        }
        ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager().a(j, anonymousClass1, 2);
    }
}
