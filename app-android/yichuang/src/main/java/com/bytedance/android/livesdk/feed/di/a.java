package com.bytedance.android.livesdk.feed.di;

import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.bytedance.android.livesdk.feed.drawercategory.di.DrawerCategoryModule;
import com.bytedance.android.livesdk.feed.drawercategory.di.DrawerCategoryModule_ProvideDrawerCategoryServiceFactory;
import com.bytedance.android.livesdk.feed.f;
import com.bytedance.android.livesdk.feed.preview.PreviewComponentProvider;
import com.bytedance.android.livesdk.feed.preview.di.FeedPreviewModule_ProvidePreviewFactoryFactory;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;

/* compiled from: Dagger_FeedComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements e {
    private com.bytedance.android.livesdk.feed.preview.di.a a;
    private javax.inject.a<IDrawerCategoryService> b;

    private a(C0100a c0100a) {
        a(c0100a);
    }

    public static e a() {
        return new C0100a().a();
    }

    private void a(C0100a c0100a) {
        this.a = c0100a.a;
        this.b = DoubleCheck.provider(DrawerCategoryModule_ProvideDrawerCategoryServiceFactory.create(c0100a.b));
    }

    @Override // com.bytedance.android.livesdk.feed.di.e
    public void a(PreviewComponentProvider previewComponentProvider) {
        b(previewComponentProvider);
    }

    @Override // com.bytedance.android.livesdk.feed.di.e
    public void a(FeedUrlService feedUrlService) {
        b(feedUrlService);
    }

    @Override // com.bytedance.android.livesdk.feed.di.e
    public void a(com.bytedance.android.livesdk.feed.e eVar) {
        b(eVar);
    }

    private PreviewComponentProvider b(PreviewComponentProvider previewComponentProvider) {
        com.bytedance.android.livesdk.feed.preview.e.a(previewComponentProvider, FeedPreviewModule_ProvidePreviewFactoryFactory.proxyProvidePreviewFactory(this.a));
        return previewComponentProvider;
    }

    private FeedUrlService b(FeedUrlService feedUrlService) {
        com.bytedance.android.livesdk.feed.tab.a.a(feedUrlService, (IDrawerCategoryService) ZeusTransformUtils.preCheckCast(this.b.get(), IDrawerCategoryService.class, "com.byted.broadcast.lite"));
        return feedUrlService;
    }

    private com.bytedance.android.livesdk.feed.e b(com.bytedance.android.livesdk.feed.e eVar) {
        f.a(eVar, (IDrawerCategoryService) ZeusTransformUtils.preCheckCast(this.b.get(), IDrawerCategoryService.class, "com.byted.broadcast.lite"));
        return eVar;
    }

    /* compiled from: Dagger_FeedComponent.java */
    /* renamed from: com.bytedance.android.livesdk.feed.di.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0100a {
        private com.bytedance.android.livesdk.feed.preview.di.a a;
        private DrawerCategoryModule b;

        private C0100a() {
        }

        public e a() {
            if (this.a == null) {
                this.a = new com.bytedance.android.livesdk.feed.preview.di.a();
            }
            if (this.b == null) {
                this.b = new DrawerCategoryModule();
            }
            return new a(this);
        }
    }
}
