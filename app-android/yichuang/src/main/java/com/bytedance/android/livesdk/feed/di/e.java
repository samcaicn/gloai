package com.bytedance.android.livesdk.feed.di;

import com.bytedance.android.livesdk.feed.drawercategory.di.DrawerCategoryModule;
import com.bytedance.android.livesdk.feed.preview.PreviewComponentProvider;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _FeedComponent.java */
@Component(modules = {com.bytedance.android.livesdk.feed.preview.di.a.class, DrawerCategoryModule.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface e {
    void a(com.bytedance.android.livesdk.feed.e eVar);

    void a(PreviewComponentProvider previewComponentProvider);

    void a(FeedUrlService feedUrlService);
}
