package com.bytedance.android.live.saas.middleware;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.n;

/* compiled from: BDLiveSdkSubject.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R1\u0010\u0003\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkSubject;", "", "()V", "idSubject", "Lio/reactivex/subjects/PublishSubject;", "Lkotlin/Pair;", "", "getIdSubject", "()Lio/reactivex/subjects/PublishSubject;", "idSubject$delegate", "Lkotlin/Lazy;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkSubject {
    public static final BDLiveSdkSubject INSTANCE = new BDLiveSdkSubject();
    private static final g idSubject$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(BDLiveSdkSubject$idSubject$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    public final PublishSubject<n<String, String>> getIdSubject() {
        return (PublishSubject) ZeusTransformUtils.preCheckCast(idSubject$delegate.a(), PublishSubject.class, "com.byted.broadcast.lite");
    }

    private BDLiveSdkSubject() {
    }
}
