package com.bytedance.android.livesdk.chatroom.detail;

import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.detail.a;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;

/* compiled from: RoomStateFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends a {
    private final long a;
    private final String b;
    private boolean c;

    public g(a.InterfaceC0059a interfaceC0059a, long j, String str) {
        super((a.InterfaceC0059a) ZeusTransformUtils.wrapperContextForParams(interfaceC0059a, a.InterfaceC0059a.class, "com.byted.broadcast.lite"));
        this.c = false;
        this.a = j;
        this.b = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.a
    Observable<com.bytedance.android.live.network.response.d<Room>> c() {
        return ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getRoomInfoByScene(this.a, this.b);
    }

    public void d() {
        this.c = true;
        a();
    }

    public boolean e() {
        return this.c;
    }
}
