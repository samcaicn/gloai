package com.bytedance.android.livesdk.gift.guide.di;

import com.bytedance.android.livesdk.gift.platform.core.providers.CommentGiftGuideViewFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentModule_ProviderCommentGuideViewFactory implements Factory<CommentGiftGuideViewFactory> {
    private final CommentModule module;

    public CommentModule_ProviderCommentGuideViewFactory(CommentModule commentModule) {
        this.module = commentModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommentGiftGuideViewFactory m314get() {
        return provideInstance(this.module);
    }

    public static CommentGiftGuideViewFactory provideInstance(CommentModule commentModule) {
        return proxyProviderCommentGuideView(commentModule);
    }

    public static CommentModule_ProviderCommentGuideViewFactory create(CommentModule commentModule) {
        return new CommentModule_ProviderCommentGuideViewFactory(commentModule);
    }

    public static CommentGiftGuideViewFactory proxyProviderCommentGuideView(CommentModule commentModule) {
        return (CommentGiftGuideViewFactory) ZeusTransformUtils.preCheckCast(d.a(commentModule.a(), "Cannot return null from a non-@Nullable @Provides method"), CommentGiftGuideViewFactory.class, "com.byted.broadcast.lite");
    }
}
