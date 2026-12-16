package com.bytedance.android.livesdk.feed.drawercategory.di;

import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerCategoryModule_ProvideDrawerCategoryServiceFactory implements Factory<IDrawerCategoryService> {
    private final DrawerCategoryModule module;

    public DrawerCategoryModule_ProvideDrawerCategoryServiceFactory(DrawerCategoryModule drawerCategoryModule) {
        this.module = drawerCategoryModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IDrawerCategoryService m244get() {
        return provideInstance(this.module);
    }

    public static IDrawerCategoryService provideInstance(DrawerCategoryModule drawerCategoryModule) {
        return proxyProvideDrawerCategoryService(drawerCategoryModule);
    }

    public static DrawerCategoryModule_ProvideDrawerCategoryServiceFactory create(DrawerCategoryModule drawerCategoryModule) {
        return new DrawerCategoryModule_ProvideDrawerCategoryServiceFactory(drawerCategoryModule);
    }

    public static IDrawerCategoryService proxyProvideDrawerCategoryService(DrawerCategoryModule drawerCategoryModule) {
        return (IDrawerCategoryService) ZeusTransformUtils.preCheckCast(d.a(drawerCategoryModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IDrawerCategoryService.class, "com.byted.broadcast.lite");
    }
}
