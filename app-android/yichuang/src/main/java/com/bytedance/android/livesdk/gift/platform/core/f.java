package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.CommentGiftGuideViewFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuideDialogFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuidePresenterFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: GiftService_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class f implements dagger.b<GiftService> {
    public static void a(GiftService giftService, IGiftConfigFactory iGiftConfigFactory) {
        giftService.mGiftConfigFactory = (IGiftConfigFactory) ZeusTransformUtils.wrapperContextForParams(iGiftConfigFactory, IGiftConfigFactory.class, "com.byted.broadcast.lite");
    }

    public static void a(GiftService giftService, Map<String, ViewFactory> map) {
        giftService.mViewFactoryMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public static void a(GiftService giftService, GuideDialogFactory guideDialogFactory) {
        giftService.mGuideDialogFactory = (GuideDialogFactory) ZeusTransformUtils.wrapperContextForParams(guideDialogFactory, GuideDialogFactory.class, "com.byted.broadcast.lite");
    }

    public static void a(GiftService giftService, GuidePresenterFactory guidePresenterFactory) {
        giftService.mGuidePresenterFactory = (GuidePresenterFactory) ZeusTransformUtils.wrapperContextForParams(guidePresenterFactory, GuidePresenterFactory.class, "com.byted.broadcast.lite");
    }

    public static void a(GiftService giftService, CommentGiftGuideViewFactory commentGiftGuideViewFactory) {
        giftService.mCommentGiftGuideViewFactory = (CommentGiftGuideViewFactory) ZeusTransformUtils.wrapperContextForParams(commentGiftGuideViewFactory, CommentGiftGuideViewFactory.class, "com.byted.broadcast.lite");
    }
}
