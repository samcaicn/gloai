package com.bytedance.android.live.room;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveSDKService extends IService {
    d createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, d.b bVar, IEntranceContext iEntranceContext);

    g createLiveBroadcastEndFragment(boolean z);

    IDnsOptimizer dnsOptimizer();

    Class getLiveBroadcastEndActivity();

    j getLottiePlayService();

    com.ss.ugc.live.b.a.c_.d getMessageManager(long j, boolean z, Context context);

    q getXTSDKService();

    void handleRealNameConflict(Activity activity, int i, com.bytedance.android.live.base.model.f_.a aVar, Bundle bundle);

    void handleRealNameConflictWithoutDialog(Activity activity, int i, com.bytedance.android.live.base.model.f_.a aVar, Bundle bundle);

    h liveCommerceService();
}
