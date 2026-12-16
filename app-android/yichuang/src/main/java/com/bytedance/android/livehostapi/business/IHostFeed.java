package com.bytedance.android.livehostapi.business;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostFeed extends IService {
    public static final String KEY_FEED_STYLE = "feed_style";
    public static final String KEY_FEED_URL = "feed_url";

    Fragment createDrawerFeedFragment(IDrawerFeedAction iDrawerFeedAction, boolean z);

    Map<String, Object> getFeedTab(long j);

    boolean shouldDrawerMultiTab();
}
