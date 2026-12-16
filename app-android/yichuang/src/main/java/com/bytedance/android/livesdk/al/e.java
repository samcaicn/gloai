package com.bytedance.android.livesdk.al;

import com.bytedance.android.live.room.o;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.google.gson.Gson;

/* compiled from: ILiveInternalService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface e {
    Gson a();

    void a(long j, String str, ICheckRoomStatusCallback iCheckRoomStatusCallback);

    com.bytedance.android.live.network.b b();

    f c();

    com.bytedance.android.livesdk.live.d.a d();

    o e();

    IBroadcastToolbarConfig f();

    IInteractGameToolbarConfig g();

    c h();

    com.bytedance.android.livesdk.schema.interfaces.b i();

    ILiveRecordService j();
}
