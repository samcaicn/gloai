package com.bytedance.android.livesdk.feed.tab;

import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.b;

/* compiled from: FeedUrlService_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements b<FeedUrlService> {
    public static void a(FeedUrlService feedUrlService, IDrawerCategoryService iDrawerCategoryService) {
        feedUrlService.drawerCategoryService = (IDrawerCategoryService) ZeusTransformUtils.wrapperContextForParams(iDrawerCategoryService, IDrawerCategoryService.class, "com.byted.broadcast.lite");
    }
}
