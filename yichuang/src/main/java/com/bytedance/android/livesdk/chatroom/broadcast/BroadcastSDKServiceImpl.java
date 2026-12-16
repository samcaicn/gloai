package com.bytedance.android.livesdk.chatroom.broadcast;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveBgBroadcastFragment;
import com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: BroadcastSDKServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/broadcast/BroadcastSDKServiceImpl;", "Lcom/bytedance/android/livesdkapi/service/ILiveBroadcastSDKService;", "()V", "createBgBroadcastFragment", "Lcom/bytedance/android/livesdkapi/depend/model/broadcast/ILiveBgBroadcastFragment;", "bundle", "Landroid/os/Bundle;", "createLiveBroadcastFragment", "Landroidx/fragment/app/Fragment;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BroadcastSDKServiceImpl implements ILiveBroadcastSDKService {
    public BroadcastSDKServiceImpl() {
        e.a((Class<IService>) ILiveBroadcastSDKService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public Fragment createLiveBroadcastFragment(Bundle bundle) {
        return LiveBroadcastShellFragment.a.a(bundle);
    }

    public ILiveBgBroadcastFragment createBgBroadcastFragment(Bundle bundle) {
        return LiveBgBroadcastShellFragment.a.a(bundle);
    }
}
