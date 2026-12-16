package com.bytedance.android.livesdk.feed.dislike;

import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.network.response.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/* compiled from: ItemDislikeRepository.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private DislikeApi a;

    public a(DislikeApi dislikeApi) {
        this.a = (DislikeApi) ZeusTransformUtils.wrapperContextForParams(dislikeApi, DislikeApi.class, "com.byted.broadcast.lite");
    }

    public Observable<DislikeResult> a(long j, String str, String str2, String str3, String str4, String str5) {
        return this.a.dislikeRoomForDouyin(j, str, str2, str3, str4, str5, 1).map(new Function() { // from class: com.bytedance.android.livesdk.feed.dislike.-$$Lambda$a$w-DevYlOmcVCSETDOuv8Dz0m3hk
            public final Object apply(Object obj) {
                DislikeResult a;
                a = a.a((d) obj);
                return a;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DislikeResult a(d dVar) throws Exception {
        return (DislikeResult) ZeusTransformUtils.preCheckCast(dVar.data, DislikeResult.class, "com.byted.broadcast.lite");
    }
}
