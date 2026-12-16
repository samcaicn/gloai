package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.PushStreamService;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: _PushStreamComponent.java */
@Component(modules = {ToBPushStreamModule.class, InHousePushStreamModuleFallback.class})
@Singleton
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface f {
    void a(PushStreamService pushStreamService);
}
