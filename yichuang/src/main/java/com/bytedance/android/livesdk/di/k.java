package com.bytedance.android.livesdk.di;

import com.bytedance.android.livesdk.audiencerecord.BacktrackProvider;
import com.bytedance.android.livesdk.broadcast.di.OpenBroadcastModule;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView;
import com.bytedance.android.livesdk.wminigame.WMiniGameProvider;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _RoomComponent.java */
@Component(modules = {OpenBroadcastModule.class, MessageBoxModule.class, com.bytedance.android.livesdk.push.di.a.class, RoomManageModuleFallback.class, WMiniGameModuleFallback.class, BacktrackModuleFallback.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface k {
    void a(WMiniGameProvider wMiniGameProvider);

    void a(LiveProfileManageViewPager liveProfileManageViewPager);

    void a(LiveProfileSettingView liveProfileSettingView);

    void a(BacktrackProvider backtrackProvider);

    void a(com.bytedance.android.livesdk.push.b bVar);

    void a(com.bytedance.android.livesdk.w.b bVar);

    void a(com.bytedance.android.livesdk.z.b bVar);
}
