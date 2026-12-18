package com.bytedance.android.livesdk.al;

import com.bytedance.android.live.room.o;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: LiveInternalService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h implements e {
    private static volatile h a;

    @Override // com.bytedance.android.livesdk.al.e
    public Gson a() {
        return (Gson) ZeusTransformUtils.preCheckCast(g.a(Gson.class), Gson.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public com.bytedance.android.live.network.b b() {
        return com.bytedance.android.live.network.b_.a();
    }

    @Override // com.bytedance.android.livesdk.al.e
    public f c() {
        return (f) ZeusTransformUtils.preCheckCast(g.a(glide.class), glide.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public com.bytedance.android.livesdk.live.d.a d() {
        return (com.bytedance.android.livesdk.live.d.a) ZeusTransformUtils.preCheckCast(g.a(com.bytedance.android.livesdk.live.d.a_.class), com.bytedance.android.livesdk.live.d.a_.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public o e() {
        return (o) ZeusTransformUtils.preCheckCast(g.a(o.class), o.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public IBroadcastToolbarConfig f() {
        return (IBroadcastToolbarConfig) ZeusTransformUtils.preCheckCast(g.a(IBroadcastToolbarConfig.class), IBroadcastToolbarConfig.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public IInteractGameToolbarConfig g() {
        return (IInteractGameToolbarConfig) ZeusTransformUtils.preCheckCast(g.a(IInteractGameToolbarConfig.class), IInteractGameToolbarConfig.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public c h() {
        return (c) ZeusTransformUtils.preCheckCast(g.a(c.class), c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public com.bytedance.android.livesdk.schema.interfaces.b i() {
        return (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(g.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public ILiveRecordService j() {
        return (ILiveRecordService) ZeusTransformUtils.preCheckCast(g.a(ILiveRecordService.class), ILiveRecordService.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.e
    public void a(long j, String str, ICheckRoomStatusCallback iCheckRoomStatusCallback) {
        final ICheckRoomStatusCallback iCheckRoomStatusCallback2 = (ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, "com.byted.broadcast.lite");
        if (iCheckRoomStatusCallback2 == null) {
            return;
        }
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getRoomInfoByScene(j, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.al.-$$Lambda$h$N5N2HnUUjz6HtUKinYBka5zHKVQ
            public final void accept(Object obj) {
                h.a(iCheckRoomStatusCallback2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.al.-$$Lambda$h$5-i82L1AMFbWatlDWcKiJXzmieM
            public final void accept(Object obj) {
                h.a(iCheckRoomStatusCallback2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ICheckRoomStatusCallback iCheckRoomStatusCallback, com.bytedance.android.live.network.response.d dVar) throws Exception {
        ICheckRoomStatusCallback iCheckRoomStatusCallback2 = (ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, "com.byted.broadcast.lite");
        if (dVar == null || dVar.data == 0) {
            iCheckRoomStatusCallback2.onFailed();
        } else {
            iCheckRoomStatusCallback2.onSuccess(((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite")).getStatus() != 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ICheckRoomStatusCallback iCheckRoomStatusCallback, Throwable th) throws Exception {
        ((ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, "com.byted.broadcast.lite")).onFailed();
    }

    public static e k() {
        if (a == null) {
            synchronized (h.class) {
                if (a == null) {
                    a = new h();
                }
            }
        }
        return a;
    }
}
