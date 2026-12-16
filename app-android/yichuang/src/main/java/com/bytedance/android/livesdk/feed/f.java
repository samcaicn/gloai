package com.bytedance.android.livesdk.feed;

import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FragmentProviderImp_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class f implements dagger.b<e> {
    public static void a(e eVar, IDrawerCategoryService iDrawerCategoryService) {
        eVar.a = (IDrawerCategoryService) ZeusTransformUtils.wrapperContextForParams(iDrawerCategoryService, IDrawerCategoryService.class, "com.byted.broadcast.lite");
    }
}
