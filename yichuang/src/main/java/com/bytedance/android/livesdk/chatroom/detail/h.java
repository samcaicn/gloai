package com.bytedance.android.livesdk.chatroom.detail;

import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.detail.a;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;

/* compiled from: UserRoomFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends a {
    private final String a;

    public h(a.InterfaceC0059a interfaceC0059a, String str) {
        super((a.InterfaceC0059a) ZeusTransformUtils.wrapperContextForParams(interfaceC0059a, a.InterfaceC0059a.class, "com.byted.broadcast.lite"));
        this.a = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.a
    Observable<com.bytedance.android.live.network.response.d<Room>> c() {
        return ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).fetchUserRoom(this.a, "", "by_user_enter_prepare");
    }
}
