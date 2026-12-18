package com.bytedance.android.livesdk.feed.tab;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.bytedance.android.livesdk.feed.k_.f;
import com.bytedance.android.livesdk.feed.tab.b.c;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FeedUrlService implements IHostFeed {

    @Inject
    IDrawerCategoryService drawerCategoryService = null;

    public FeedUrlService() {
        com.bytedance.android.livesdk.feed.di.a.a().a(this);
        e.a((Class<FeedUrlService>) IHostFeed.class, this);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Map<String, Object> getFeedTab(long j) {
        List<f> d = c.a().d();
        HashMap hashMap = new HashMap();
        if (Lists.isEmpty(d)) {
            return hashMap;
        }
        f fVar = null;
        Iterator<f> it = d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f fVar2 = (f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, "com.byted.broadcast.lite");
            if (fVar2 != null && fVar2.h() == j) {
                fVar = fVar2;
                break;
            }
        }
        if (fVar == null) {
            fVar = (f) ZeusTransformUtils.preCheckCast(d.get(0), glide.class, "com.byted.broadcast.lite");
        }
        if (fVar != null) {
            hashMap.put(IHostFeed.KEY_FEED_URL, fVar.c());
            hashMap.put(IHostFeed.KEY_FEED_STYLE, Integer.valueOf(fVar.d()));
        }
        return hashMap;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public Fragment createDrawerFeedFragment(IDrawerFeedAction iDrawerFeedAction, boolean z) {
        return new com.bytedance.android.livesdk.feed.e().a((IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite"), z);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostFeed
    public boolean shouldDrawerMultiTab() {
        IDrawerCategoryService iDrawerCategoryService = this.drawerCategoryService;
        return iDrawerCategoryService != null && iDrawerCategoryService.a();
    }
}
