package com.bytedance.android.livesdk.rank.di;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.livesdk.rank.RankService;
import com.bytedance.android.livesdk.rank.di.d;
import com.bytedance.android.livesdk.rank.entrance.di.RankContextModule;
import com.bytedance.android.livesdk.rank.entrance.di.RankContextModule_ProvideRankContextFactory;
import com.bytedance.android.livesdk.rank.entrance.di.RankEntranceModule;
import com.bytedance.android.livesdk.rank.entrance.di.RankEntranceModule_ProvideRankEntranceClassFactory;
import com.bytedance.android.livesdk.rank.entrance.di.RankEntranceModule_ProvideVerRankEntranceClassFactory;
import com.bytedance.android.livesdk.rank.l;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Dagger_RankComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a implements d {
    private HourRankModuleFallback a;
    private RankEntranceModule b;
    private RankContextModule c;
    private i d;

    private a(C0008a c0008a) {
        a(c0008a);
    }

    public static d.a a() {
        return new C0008a();
    }

    private void a(C0008a c0008a) {
        this.a = c0008a.a;
        this.b = c0008a.b;
        this.c = c0008a.c;
        this.d = c0008a.d;
    }

    @Override // com.bytedance.android.livesdk.rank.di.d
    public void a(RankService rankService) {
        b(rankService);
    }

    @Override // com.bytedance.android.livesdk.rank.di.d
    public IRankContext b() {
        return RankContextModule_ProvideRankContextFactory.proxyProvideRankContext(this.c, this.d);
    }

    private RankService b(RankService rankService) {
        l.a(rankService, HourRankModuleFallback_ProvideDailyRankClassFactory.proxyProvideDailyRankClass(this.a));
        l.b(rankService, RankEntranceModule_ProvideRankEntranceClassFactory.proxyProvideRankEntranceClass(this.b));
        l.c(rankService, RankEntranceModule_ProvideVerRankEntranceClassFactory.proxyProvideVerRankEntranceClass(this.b));
        return rankService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Dagger_RankComponent.java */
    /* renamed from: com.bytedance.android.livesdk.rank.di.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0008a implements d.a {
        private HourRankModuleFallback a;
        private RankEntranceModule b;
        private RankContextModule c;
        private i d;

        private C0008a() {
        }

        @Override // com.bytedance.android.livesdk.rank.di.d.a
        public d a() {
            if (this.a == null) {
                this.a = new HourRankModuleFallback();
            }
            if (this.b == null) {
                this.b = new RankEntranceModule();
            }
            if (this.c == null) {
                this.c = new RankContextModule();
            }
            if (this.d == null) {
                throw new IllegalStateException(i.class.getCanonicalName() + " must be set");
            }
            return new a(this);
        }

        @Override // com.bytedance.android.livesdk.rank.di.d.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0008a b(i iVar) {
            this.d = (i) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(iVar), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }
    }
}
