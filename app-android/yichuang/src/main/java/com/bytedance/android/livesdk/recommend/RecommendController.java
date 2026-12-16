package com.bytedance.android.livesdk.recommend;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.recommend.IRecommendController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RecommendController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/recommend/RecommendController;", "Lcom/bytedance/android/livesdkapi/recommend/IRecommendController;", "()V", "needPersonalRecommend", "", "getNeedPersonalRecommend", "setNeedPersonalRecommend", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RecommendController implements IRecommendController {
    private boolean needPersonalRecommend;

    public RecommendController() {
        e.a(IRecommendController.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.needPersonalRecommend = true;
    }

    @Override // com.bytedance.android.livesdkapi.recommend.IRecommendController
    public boolean getNeedPersonalRecommend() {
        return this.needPersonalRecommend;
    }

    @Override // com.bytedance.android.livesdkapi.recommend.IRecommendController
    public void setNeedPersonalRecommend(boolean needPersonalRecommend) {
        this.needPersonalRecommend = needPersonalRecommend;
    }
}
