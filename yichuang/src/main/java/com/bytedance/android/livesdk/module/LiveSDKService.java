package com.bytedance.android.livesdk.module;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.f_.a;
import com.bytedance.android.live.liveinteract.api.f;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IDnsOptimizer;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.d;
import com.bytedance.android.live.room.g;
import com.bytedance.android.live.room.h;
import com.bytedance.android.live.room.j;
import com.bytedance.android.live.room.q;
import com.bytedance.android.livesdk.chatroom.end.LiveBroadcastEndActivity;
import com.bytedance.android.livesdk.chatroom.end.b;
import com.bytedance.android.livesdk.livebuild.LottiePlayService;
import com.bytedance.android.livesdk.utils.HorizontalImagePicker;
import com.bytedance.android.livesdk.utils.ac;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.MiniAppImagePicker;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveSDKService implements ILiveSDKService {
    private f mLinkCrossRoomWidget;
    private h mLiveCommerceService;
    private j mLottiePlayService;

    public LiveSDKService() {
        e.a((Class<LiveSDKService>) ILiveSDKService.class, this);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public g createLiveBroadcastEndFragment(boolean z) {
        return z ? new com.bytedance.android.livesdk.chatroom.end.g() : new b();
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public Class getLiveBroadcastEndActivity() {
        return LiveBroadcastEndActivity.class;
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public IDnsOptimizer dnsOptimizer() {
        return ((IPullStreamService) ZeusTransformUtils.preCheckCast(e.a(IPullStreamService.class), IPullStreamService.class, "com.byted.broadcast.lite")).getDnsOptimizer();
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public h liveCommerceService() {
        if (this.mLiveCommerceService == null) {
            this.mLiveCommerceService = new h() { // from class: com.bytedance.android.livesdk.module.LiveSDKService.1
            };
        }
        return this.mLiveCommerceService;
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public void handleRealNameConflict(Activity activity, int i, a aVar, Bundle bundle) {
        com.bytedance.android.livesdk.verify.b.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), i, aVar, bundle);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public void handleRealNameConflictWithoutDialog(Activity activity, int i, a aVar, Bundle bundle) {
        com.bytedance.android.livesdk.verify.b.b((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), i, aVar, bundle);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public d createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, d.b bVar, IEntranceContext iEntranceContext) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        d.b bVar2 = (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, "com.byted.broadcast.lite");
        IEntranceContext iEntranceContext2 = (IEntranceContext) ZeusTransformUtils.wrapperContextForParams(iEntranceContext, IEntranceContext.class, "com.byted.broadcast.lite");
        if ("miniapp_panel_cover".equals(str)) {
            return new be(activity2, fragment, str, i, i2, i3, i4, bVar2);
        }
        if ("tob_horizontal_cover".equals(str)) {
            return new aa(activity2, fragment, "cover", i, i2, i3, i4, bVar2);
        }
        return new ac(activity2, fragment, str, i, i2, i3, i4, bVar2, iEntranceContext2);
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public com.ss.ugc.live.b.a.c_.d getMessageManager(long j, boolean z, Context context) {
        return ba.a(j, z, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public q getXTSDKService() {
        return (q) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().h().a(q.class), q.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.room.ILiveSDKService
    public j getLottiePlayService() {
        if (this.mLottiePlayService == null) {
            this.mLottiePlayService = new LottiePlayService();
        }
        return this.mLottiePlayService;
    }
}
