package com.bytedance.android.livesdk.barrage;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DiggAnimationControllers.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController;", "Lcom/bytedance/android/livesdk/barrage/BaseController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;)V", "getInitializer", "()Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;", "setDiggCount", "", "diggCount", "", "Initializer", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.barrage.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class OthersDiggAnimationController extends BaseController {
    private final a a;

    /* compiled from: DiggAnimationControllers.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/livesdk/barrage/OthersDiggAnimationController$Initializer;", "", "provideAnimationController", "Lcom/bytedance/android/livesdk/barrage/IAnimationController;", "livebarrage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.barrage.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        IAnimationController a();
    }

    /* renamed from: a, reason: from getter */
    public final a getA() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OthersDiggAnimationController(a aVar) {
        super(null);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "initializer");
        this.a = aVar2;
    }
}
