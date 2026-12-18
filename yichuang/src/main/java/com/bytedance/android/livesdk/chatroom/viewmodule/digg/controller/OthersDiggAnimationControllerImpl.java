package com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller;

import com.bytedance.android.live.core.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.barrage.OthersDiggAnimationController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.random.d;

/* compiled from: OthersDiggAnimationControllerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/OthersDiggAnimationControllerImpl;", "Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;)V", "intervalDisposable", "Lio/reactivex/disposables/Disposable;", "remainDiggCount", "", "setDiggCount", "", "diggCount", "stopPolling", "unload", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OthersDiggAnimationControllerImpl extends OthersDiggAnimationController {
    private Disposable a;
    private int b;

    /* compiled from: OthersDiggAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<Long> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            if (OthersDiggAnimationControllerImpl.this.b <= 0) {
                OthersDiggAnimationControllerImpl.this.e();
                return;
            }
            int a = OthersDiggAnimationControllerImpl.this.b > 1 ? d.a_.a(1, Math.min(4, OthersDiggAnimationControllerImpl.this.b)) : 1;
            OthersDiggAnimationControllerImpl.this.b -= a;
            for (int i = 0; i < a; i++) {
                OthersDiggAnimationControllerImpl.this.getA().a().a();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OthersDiggAnimationControllerImpl(com.bytedance.android.livesdk.barrage.OthersDiggAnimationController.a r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.barrage.g$a> r0 = com.bytedance.android.livesdk.barrage.OthersDiggAnimationController.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.barrage.g$a r3 = (com.bytedance.android.livesdk.barrage.OthersDiggAnimationController.a) r3
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.OthersDiggAnimationControllerImpl.<init>(com.bytedance.android.livesdk.barrage.g$a):void");
    }

    public void a(int i) {
        e();
        this.b = i;
        this.a = g.a.a(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void c() {
        e();
    }
}
