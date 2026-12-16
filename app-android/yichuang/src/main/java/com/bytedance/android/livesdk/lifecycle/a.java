package com.bytedance.android.livesdk.lifecycle;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.business.ILiveRoomProvider;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleConsumer;

/* compiled from: ILifeCycleAware.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a extends IService {
    void interceptPreEnterRoom(String str, Runnable runnable, ILiveLifecycleConsumer<Throwable> iLiveLifecycleConsumer);

    void onEndSession(String str);

    void onEnterLiveRoomSuccess(Fragment fragment, String str, String str2, ILiveRoomProvider iLiveRoomProvider);

    void onInteractionFragmentDestroy(String str);
}
