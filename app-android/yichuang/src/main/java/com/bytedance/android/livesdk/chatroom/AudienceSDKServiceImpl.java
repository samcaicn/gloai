package com.bytedance.android.livesdk.chatroom;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: AudienceSDKServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nH\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/AudienceSDKServiceImpl;", "Lcom/bytedance/android/livesdkapi/service/ILiveAudienceSDKService;", "()V", "createLiveRoomFragment", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRoomPageFragment;", "roomId", "", "bundle", "Landroid/os/Bundle;", "needPreLoadingClasses", "", "Ljava/lang/Class;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AudienceSDKServiceImpl implements ILiveAudienceSDKService {
    public AudienceSDKServiceImpl() {
        com.bytedance.android.live.m.e.a((Class<IService>) ILiveAudienceSDKService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public ILiveRoomPageFragment createLiveRoomFragment(long roomId, Bundle bundle) {
        g a = g.a(roomId, bundle);
        l.b(a, "LiveRoomFragment.newInstance(roomId, bundle)");
        return (ILiveRoomPageFragment) ZeusTransformUtils.preCheckCast(a, ILiveRoomPageFragment.class, "com.byted.broadcast.lite");
    }

    public List<Class<?>> needPreLoadingClasses() {
        return s.b(new Class[]{g.class, glide.class, com.bytedance.android.livesdk.chatroom.ui.a.class, com.bytedance.android.livesdk.chatroom.g_.a_.class, com.bytedance.android.livesdk.chatroom.g_.c.class});
    }
}
