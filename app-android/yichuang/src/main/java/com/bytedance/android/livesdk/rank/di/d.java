package com.bytedance.android.livesdk.rank.di;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.livesdk.rank.RankService;
import com.bytedance.android.livesdk.rank.entrance.di.RankContextModule;
import com.bytedance.android.livesdk.rank.entrance.di.RankEntranceModule;
import dagger.BindsInstance;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _RankComponent.java */
@Component(modules = {RankEntranceModule.class, RankContextModule.class, HourRankModuleFallback.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface d {

    /* compiled from: _RankComponent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        d a();

        @BindsInstance
        a b(i iVar);
    }

    void a(RankService rankService);

    IRankContext b();
}
