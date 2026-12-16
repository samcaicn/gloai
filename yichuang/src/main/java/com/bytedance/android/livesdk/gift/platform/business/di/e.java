package com.bytedance.android.livesdk.gift.platform.business.di;

import com.bytedance.android.livesdk.gift.banner.di.BannerGiftModule;
import com.bytedance.android.livesdk.gift.banner.di.PopularCardGiftModule;
import com.bytedance.android.livesdk.gift.defaultbanner.di.NormalBannerModule;
import com.bytedance.android.livesdk.gift.doodle.di.DoodleGiftModule;
import com.bytedance.android.livesdk.gift.fastgift.di.FastGiftModule;
import com.bytedance.android.livesdk.gift.guide.di.CommentModule;
import com.bytedance.android.livesdk.gift.guide.di.GuideModule;
import com.bytedance.android.livesdk.gift.lynxbanner.di.LynxBannerModule;
import com.bytedance.android.livesdk.gift.middleware.di.DouyinConfigModule;
import com.bytedance.android.livesdk.gift.platform.business.GiftInternalServiceImpl;
import com.bytedance.android.livesdk.gift.platform.core.GiftService;
import com.bytedance.android.livesdk.gift.portal.di.PortalGiftModule;
import com.bytedance.android.livesdk.gift.redpacket.di.RedPacketGiftModule;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _GiftComponent.java */
@Component(modules = {DoodleGiftModule.class, FastGiftModule.class, PortalGiftModule.class, LynxBannerModule.class, CommentModule.class, GuideModule.class, NormalBannerModule.class, RedPacketGiftModule.class, BannerGiftModule.class, PopularCardGiftModule.class, DouyinConfigModule.class, GiftDummyModule.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface e {
    void a(GiftInternalServiceImpl giftInternalServiceImpl);

    void a(GiftService giftService);

    void a(com.bytedance.android.livesdk.gift.platform.core.b.b bVar);
}
