package com.bytedance.android.livesdk.di;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.livesdk.audiencerecord.BacktrackModuleFactory;
import com.bytedance.android.livesdk.audiencerecord.BacktrackProvider;
import com.bytedance.android.livesdk.broadcast.di.OpenBroadcastModule;
import com.bytedance.android.livesdk.broadcast.di.OpenBroadcastModule_ProvideOpenBroadcastServiceFactory;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView;
import com.bytedance.android.livesdk.chatroom.ui.ab;
import com.bytedance.android.livesdk.chatroom.ui.y;
import com.bytedance.android.livesdk.push.di.PushComponent_ProvidePushServiceFactory;
import com.bytedance.android.livesdk.wminigame.IWMiniGameService;
import com.bytedance.android.livesdk.wminigame.WMiniGameProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;

/* compiled from: Dagger_RoomComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class b implements k {
    private RoomManageModuleFallback a;
    private javax.inject.a<IWMiniGameService> b;
    private javax.inject.a<BacktrackModuleFactory> c;
    private javax.inject.a<ILivePushWrapper> d;
    private javax.inject.a<com.bytedance.android.livesdk.w.a> e;
    private javax.inject.a<com.bytedance.android.livesdk.z.a> f;

    private b(a aVar) {
        a(aVar);
    }

    public static k a() {
        return new a().a();
    }

    private void a(a aVar) {
        this.a = aVar.a;
        this.b = DoubleCheck.provider(WMiniGameModuleFallback_ProvideWMiniGameServiceFactory.create(aVar.b));
        this.c = DoubleCheck.provider(BacktrackModuleFallback_ProvideDummyBacktrackFactoryFactory.create(aVar.c));
        this.d = DoubleCheck.provider(PushComponent_ProvidePushServiceFactory.create(aVar.d));
        this.e = DoubleCheck.provider(MessageBoxModule_ProvideMessageBoxServiceFactory.create(aVar.e));
        this.f = DoubleCheck.provider(OpenBroadcastModule_ProvideOpenBroadcastServiceFactory.create(aVar.f));
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(LiveProfileManageViewPager liveProfileManageViewPager) {
        b(liveProfileManageViewPager);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(LiveProfileSettingView liveProfileSettingView) {
        b(liveProfileSettingView);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(WMiniGameProvider wMiniGameProvider) {
        b(wMiniGameProvider);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(BacktrackProvider backtrackProvider) {
        b(backtrackProvider);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(com.bytedance.android.livesdk.push.b bVar) {
        b(bVar);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(com.bytedance.android.livesdk.w.b bVar) {
        b(bVar);
    }

    @Override // com.bytedance.android.livesdk.di.k
    public void a(com.bytedance.android.livesdk.z.b bVar) {
        b(bVar);
    }

    private LiveProfileManageViewPager b(LiveProfileManageViewPager liveProfileManageViewPager) {
        y.a(liveProfileManageViewPager, RoomManageModuleFallback_ProvideDummyManageViewFactoryFactory.proxyProvideDummyManageViewFactory(this.a));
        return liveProfileManageViewPager;
    }

    private LiveProfileSettingView b(LiveProfileSettingView liveProfileSettingView) {
        ab.a(liveProfileSettingView, RoomManageModuleFallback_ProvideDummyBlockControllerFactoryFactory.proxyProvideDummyBlockControllerFactory(this.a));
        return liveProfileSettingView;
    }

    private WMiniGameProvider b(WMiniGameProvider wMiniGameProvider) {
        com.bytedance.android.livesdk.wminigame.c.a(wMiniGameProvider, (IWMiniGameService) ZeusTransformUtils.preCheckCast(this.b.get(), IWMiniGameService.class, "com.byted.broadcast.lite"));
        return wMiniGameProvider;
    }

    private BacktrackProvider b(BacktrackProvider backtrackProvider) {
        com.bytedance.android.livesdk.audiencerecord.c.a(backtrackProvider, (BacktrackModuleFactory) ZeusTransformUtils.preCheckCast(this.c.get(), BacktrackModuleFactory.class, "com.byted.broadcast.lite"));
        return backtrackProvider;
    }

    private com.bytedance.android.livesdk.push.b b(com.bytedance.android.livesdk.push.b bVar) {
        com.bytedance.android.livesdk.push.c.a(bVar, (ILivePushWrapper) ZeusTransformUtils.preCheckCast(this.d.get(), ILivePushWrapper.class, "com.byted.broadcast.lite"));
        return bVar;
    }

    private com.bytedance.android.livesdk.w.b b(com.bytedance.android.livesdk.w.b bVar) {
        com.bytedance.android.livesdk.w.c.a(bVar, (com.bytedance.android.livesdk.w.a) ZeusTransformUtils.preCheckCast(this.e.get(), com.bytedance.android.livesdk.w.a.class, "com.byted.broadcast.lite"));
        return bVar;
    }

    private com.bytedance.android.livesdk.z.b b(com.bytedance.android.livesdk.z.b bVar) {
        com.bytedance.android.livesdk.z.c.a(bVar, (com.bytedance.android.livesdk.z.a) ZeusTransformUtils.preCheckCast(this.f.get(), com.bytedance.android.livesdk.z.a.class, "com.byted.broadcast.lite"));
        return bVar;
    }

    /* compiled from: Dagger_RoomComponent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private RoomManageModuleFallback a;
        private WMiniGameModuleFallback b;
        private BacktrackModuleFallback c;
        private com.bytedance.android.livesdk.push.di.a d;
        private MessageBoxModule e;
        private OpenBroadcastModule f;

        private a() {
        }

        public k a() {
            if (this.a == null) {
                this.a = new RoomManageModuleFallback();
            }
            if (this.b == null) {
                this.b = new WMiniGameModuleFallback();
            }
            if (this.c == null) {
                this.c = new BacktrackModuleFallback();
            }
            if (this.d == null) {
                this.d = new com.bytedance.android.livesdk.push.di.a();
            }
            if (this.e == null) {
                this.e = new MessageBoxModule();
            }
            if (this.f == null) {
                this.f = new OpenBroadcastModule();
            }
            return new b(this);
        }
    }
}
