package com.bytedance.android.livesdk.feed.di;

import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerCategoryModuleFallback_ProvideDrawerCategoryServiceFactory implements Factory<IDrawerCategoryService> {
    private final DrawerCategoryModuleFallback module;

    public DrawerCategoryModuleFallback_ProvideDrawerCategoryServiceFactory(DrawerCategoryModuleFallback drawerCategoryModuleFallback) {
        this.module = drawerCategoryModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IDrawerCategoryService m240get() {
        return provideInstance(this.module);
    }

    public static IDrawerCategoryService provideInstance(DrawerCategoryModuleFallback drawerCategoryModuleFallback) {
        return proxyProvideDrawerCategoryService(drawerCategoryModuleFallback);
    }

    public static DrawerCategoryModuleFallback_ProvideDrawerCategoryServiceFactory create(DrawerCategoryModuleFallback drawerCategoryModuleFallback) {
        return new DrawerCategoryModuleFallback_ProvideDrawerCategoryServiceFactory(drawerCategoryModuleFallback);
    }

    public static IDrawerCategoryService proxyProvideDrawerCategoryService(DrawerCategoryModuleFallback drawerCategoryModuleFallback) {
        return (IDrawerCategoryService) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(drawerCategoryModuleFallback.a(), "Cannot return null from a non-@Nullable @Provides method"), IDrawerCategoryService.class, "com.byted.broadcast.lite");
    }
}
