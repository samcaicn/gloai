package com.bytedance.android.livesdk.feed;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;

/* compiled from: FragmentProviderImp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements com.bytedance.android.livesdk.feed.api.b {

    @Inject
    IDrawerCategoryService a = null;

    public e() {
        com.bytedance.android.livesdk.feed.di.a.a().a(this);
    }

    @Override // com.bytedance.android.livesdk.feed.api.b
    public Fragment a(IDrawerFeedAction iDrawerFeedAction, boolean z) {
        IDrawerCategoryService iDrawerCategoryService;
        IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
        if (z && (iDrawerCategoryService = this.a) != null) {
            return iDrawerCategoryService.a(iDrawerFeedAction2);
        }
        return com.bytedance.android.livesdk.feed.drawerfeed.e.a(iDrawerFeedAction2);
    }
}
