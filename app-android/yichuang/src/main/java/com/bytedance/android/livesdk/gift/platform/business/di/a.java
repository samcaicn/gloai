package com.bytedance.android.livesdk.gift.platform.business.di;

import com.bytedance.android.livesdk.gift.banner.di.BannerGiftModule;
import com.bytedance.android.livesdk.gift.banner.di.BannerGiftModule_ProvideBannerGiftFactoryFactory;
import com.bytedance.android.livesdk.gift.banner.di.PopularCardGiftModule;
import com.bytedance.android.livesdk.gift.banner.di.PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory;
import com.bytedance.android.livesdk.gift.doodle.di.DoodleGiftModule;
import com.bytedance.android.livesdk.gift.doodle.di.DoodleGiftModule_ProvideDoodleGiftFactoryFactory;
import com.bytedance.android.livesdk.gift.doodle.di.DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory;
import com.bytedance.android.livesdk.gift.fastgift.di.FastGiftModule;
import com.bytedance.android.livesdk.gift.fastgift.di.FastGiftModule_ProvideFastGiftPluginFactoryFactory;
import com.bytedance.android.livesdk.gift.fastgift.di.FastGiftModule_ProvideFastGiftViewFactory;
import com.bytedance.android.livesdk.gift.guide.di.CommentModule;
import com.bytedance.android.livesdk.gift.guide.di.CommentModule_ProviderCommentGuideViewFactory;
import com.bytedance.android.livesdk.gift.guide.di.GuideModule;
import com.bytedance.android.livesdk.gift.guide.di.GuideModule_ProvideGuideDialogFactory;
import com.bytedance.android.livesdk.gift.guide.di.GuideModule_ProvideGuidePresenterFactory;
import com.bytedance.android.livesdk.gift.lynxbanner.di.LynxBannerModule;
import com.bytedance.android.livesdk.gift.lynxbanner.di.LynxBannerModule_ProvideLynxGiftFactoryFactory;
import com.bytedance.android.livesdk.gift.middleware.di.DouyinConfigModule;
import com.bytedance.android.livesdk.gift.middleware.di.DouyinConfigModule_ProvideConfigStoreFactory;
import com.bytedance.android.livesdk.gift.platform.business.GiftInternalServiceImpl;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory;
import com.bytedance.android.livesdk.gift.platform.core.GiftService;
import com.bytedance.android.livesdk.gift.platform.core.f;
import com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory;
import com.bytedance.android.livesdk.gift.redpacket.di.RedPacketGiftModule;
import com.bytedance.android.livesdk.gift.redpacket.di.RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory;
import com.bytedance.android.livesdk.message.model.af;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;
import java.util.Collections;
import java.util.Map;

/* compiled from: Dagger_GiftComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements e {
    private DoodleGiftModule a;
    private FastGiftModule b;
    private LynxBannerModule c;
    private RedPacketGiftModule d;
    private BannerGiftModule e;
    private PopularCardGiftModule f;
    private GuideModule g;
    private CommentModule h;
    private javax.inject.a<IGiftConfigFactory> i;

    private a(C0116a c0116a) {
        a(c0116a);
    }

    public static e a() {
        return new C0116a().a();
    }

    private Map<GiftPluginType, IGiftPlugin.a> b() {
        return dagger.internal.b.a(6).a(GiftPluginType.TYPE_GIFT_DOODLE, DoodleGiftModule_ProvideDoodleGiftFactoryFactory.proxyProvideDoodleGiftFactory(this.a)).a(GiftPluginType.TYPE_FAST_GIFT, FastGiftModule_ProvideFastGiftPluginFactoryFactory.proxyProvideFastGiftPluginFactory(this.b)).a(GiftPluginType.TYPE_LYNX_BANNER, LynxBannerModule_ProvideLynxGiftFactoryFactory.proxyProvideLynxGiftFactory(this.c)).a(GiftPluginType.TYPE_RED_PACKET, RedPacketGiftModule_ProvideRedPacketGiftFactoryFactory.proxyProvideRedPacketGiftFactory(this.d)).a(GiftPluginType.TYPE_BANNER, BannerGiftModule_ProvideBannerGiftFactoryFactory.proxyProvideBannerGiftFactory(this.e)).a(GiftPluginType.TYPE_PROP_POPULAR_CARD, PopularCardGiftModule_ProvidePopularCardGiftFactoryFactory.proxyProvidePopularCardGiftFactory(this.f)).a();
    }

    private Map<String, ViewFactory> c() {
        return Collections.singletonMap("fast_gift", FastGiftModule_ProvideFastGiftViewFactory.proxyProvideFastGiftView(this.b));
    }

    private Map<Class<?>, com.bytedance.android.livesdk.message.c> d() {
        return Collections.singletonMap(af.class, DoodleGiftModule_ProvideDoodleGiftMessageInterceptorFactory.proxyProvideDoodleGiftMessageInterceptor(this.a));
    }

    private void a(C0116a c0116a) {
        this.a = c0116a.a;
        this.b = c0116a.b;
        this.c = c0116a.c;
        this.d = c0116a.d;
        this.e = c0116a.e;
        this.f = c0116a.f;
        this.i = DoubleCheck.provider(DouyinConfigModule_ProvideConfigStoreFactory.create(c0116a.g));
        this.g = c0116a.h;
        this.h = c0116a.i;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.di.e
    public void a(GiftInternalServiceImpl giftInternalServiceImpl) {
        b(giftInternalServiceImpl);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.di.e
    public void a(GiftService giftService) {
        b(giftService);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.di.e
    public void a(com.bytedance.android.livesdk.gift.platform.core.b.b bVar) {
        b(bVar);
    }

    private GiftInternalServiceImpl b(GiftInternalServiceImpl giftInternalServiceImpl) {
        com.bytedance.android.livesdk.gift.platform.business.c.a(giftInternalServiceImpl, b());
        return giftInternalServiceImpl;
    }

    private GiftService b(GiftService giftService) {
        f.a(giftService, (IGiftConfigFactory) ZeusTransformUtils.preCheckCast(this.i.get(), IGiftConfigFactory.class, "com.byted.broadcast.lite"));
        f.a(giftService, c());
        f.a(giftService, GuideModule_ProvideGuideDialogFactory.proxyProvideGuideDialog(this.g));
        f.a(giftService, GuideModule_ProvideGuidePresenterFactory.proxyProvideGuidePresenter(this.g));
        f.a(giftService, CommentModule_ProviderCommentGuideViewFactory.proxyProviderCommentGuideView(this.h));
        return giftService;
    }

    private com.bytedance.android.livesdk.gift.platform.core.b.b b(com.bytedance.android.livesdk.gift.platform.core.b.b bVar) {
        com.bytedance.android.livesdk.gift.platform.core.b.c.a(bVar, d());
        return bVar;
    }

    /* compiled from: Dagger_GiftComponent.java */
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.di.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0116a {
        private DoodleGiftModule a;
        private FastGiftModule b;
        private LynxBannerModule c;
        private RedPacketGiftModule d;
        private BannerGiftModule e;
        private PopularCardGiftModule f;
        private DouyinConfigModule g;
        private GuideModule h;
        private CommentModule i;

        private C0116a() {
        }

        public e a() {
            if (this.a == null) {
                this.a = new DoodleGiftModule();
            }
            if (this.b == null) {
                this.b = new FastGiftModule();
            }
            if (this.c == null) {
                this.c = new LynxBannerModule();
            }
            if (this.d == null) {
                this.d = new RedPacketGiftModule();
            }
            if (this.e == null) {
                this.e = new BannerGiftModule();
            }
            if (this.f == null) {
                this.f = new PopularCardGiftModule();
            }
            if (this.g == null) {
                this.g = new DouyinConfigModule();
            }
            if (this.h == null) {
                this.h = new GuideModule();
            }
            if (this.i == null) {
                this.i = new CommentModule();
            }
            return new a(this);
        }
    }
}
