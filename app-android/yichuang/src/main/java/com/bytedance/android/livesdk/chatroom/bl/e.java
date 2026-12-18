package com.bytedance.android.livesdk.chatroom.bl;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.room.l;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.MultiRoomInfo;
import com.bytedance.android.livesdk.chatroom.model.o;
import com.bytedance.android.livesdk.chatroom.utils.t;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.LiveActivityHelper;
import com.bytedance.android.livesdk.utils.x;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.RoomPreloader;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* compiled from: RoomManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements l {
    private static e a = new e();
    private boolean b = TTLiveSDKContext.getHostService().g().d();

    private Room a(Room room) {
        return room;
    }

    private e() {
    }

    public static e a() {
        return a;
    }

    public void a(Handler handler, String str, String str2, LiveMode liveMode, int i, long j, boolean z, int i2) {
        a(handler, str, str2, liveMode, i, j, z, i2, 0, 0);
    }

    public void a(final Handler handler, String str, String str2, LiveMode liveMode, int i, long j, boolean z, final int i2, int i3, int i4) {
        HashMap<String, String> a2 = new x().a(IHostAction.BUNDLE_TITLE, str).a("cover_uri", str2).a("game", j != 0 ? String.valueOf(j) : "").a("tags", i != -1 ? String.valueOf(i) : "").a();
        a2.put("live_agreement", String.valueOf(i3));
        if (liveMode == LiveMode.AUDIO) {
            a2.put("live_audio", String.valueOf(1));
        } else if (liveMode == LiveMode.THIRD_PARTY) {
            a2.put("third_party", String.valueOf(1));
        } else if (liveMode == LiveMode.SCREEN_RECORD) {
            a2.put("screen_shot", String.valueOf(1));
            a2.put("orientation", String.valueOf(i4));
        }
        if (z) {
            a2.put("has_commerce_goods", String.valueOf(true));
        }
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).createRoom(a2).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$T_TWAWcjtooJbQPxisqMaGkZ1ek
            public final void accept(Object obj) {
                e.a(handler, i2, (com.bytedance.android.live.network.response.e) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$kRK_Qmx42XjIIjOatX4mWj8AiE8
            public final void accept(Object obj) {
                e.c(handler, i2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, int i, com.bytedance.android.live.network.response.e eVar) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(i);
            obtainMessage.obj = (Room) ZeusTransformUtils.preCheckCast(eVar.b, Room.class, "com.byted.broadcast.lite");
            handler.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Handler handler, int i, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(i);
            obtainMessage.obj = th;
            handler.sendMessage(obtainMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(final android.os.Handler r15, final long r16, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, long r22, int r24, java.lang.String r25, java.lang.String r26) {
        /*
            r14 = this;
            r0 = r14
            r1 = r15
            r12 = r16
            com.bytedance.android.livesdk.log.h r2 = com.bytedance.android.livesdk.log.h.a()
            java.lang.Class<com.bytedance.android.livesdk.log.model.s> r3 = com.bytedance.android.livesdk.log.model.s.class
            com.bytedance.android.livesdk.log.filter.i r2 = r2.a(r3)
            java.lang.String r3 = "com.byted.broadcast.lite"
            if (r2 == 0) goto L30
            java.util.Map r2 = r2.a()
            if (r2 == 0) goto L30
            java.lang.String r4 = "video_point_type"
            java.lang.Object r2 = r2.get(r4)
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            boolean r4 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            if (r4 == 0) goto L30
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            java.lang.String r2 = (java.lang.String) r2
            goto L32
        L30:
            java.lang.String r2 = ""
        L32:
            com.bytedance.android.livesdk.utils.x r4 = new com.bytedance.android.livesdk.utils.x
            r4.<init>()
            java.lang.String r5 = "common_label_list"
            r6 = r20
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r5, r6)
            java.lang.String r5 = "enter_source"
            r6 = r21
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r5, r6)
            java.lang.String r5 = "request_id"
            r6 = r18
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r5, r6)
            java.lang.String r5 = "enter_type"
            r6 = r19
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r5, r6)
            java.lang.String r5 = java.lang.String.valueOf(r24)
            java.lang.String r6 = "scenario"
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r6, r5)
            java.lang.String r5 = "live_reason"
            r6 = r25
            com.bytedance.android.livesdk.utils.x r4 = r4.a(r5, r6)
            java.lang.String r5 = "enter_source_extra"
            com.bytedance.android.livesdk.utils.x r2 = r4.a(r5, r2)
            java.lang.String r4 = "cps_track"
            r5 = r26
            com.bytedance.android.livesdk.utils.x r2 = r2.a(r4, r5)
            com.bytedance.android.livesdk.utils.LiveActivityHelper r4 = com.bytedance.android.livesdk.utils.LiveActivityHelper.a
            java.lang.String r4 = r4.a()
            java.lang.String r5 = "enter_from_tob"
            com.bytedance.android.livesdk.utils.x r2 = r2.a(r5, r4)
            java.util.HashMap r11 = r2.a()
            com.bytedance.android.livesdk.al.d r2 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            com.bytedance.android.livesdk.user.f r2 = r2.g()
            boolean r2 = r2.d()
            if (r2 == 0) goto L98
            r4 = 1
            goto L9a
        L98:
            r4 = 0
        L9a:
            r7 = r4
            com.bytedance.android.livesdk.al.e r2 = com.bytedance.android.livesdk.al.h.k()
            com.bytedance.android.live.network.b r2 = r2.b()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi> r4 = com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi.class
            java.lang.Object r2 = r2.a(r4)
            java.lang.Class<com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi> r4 = com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi r2 = (com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi) r2
            r5 = 1
            r3 = r16
            r9 = r22
            io.reactivex.Observable r2 = r2.enterRoom(r3, r5, r7, r9, r11)
            com.bytedance.android.live.core.rxutils.f r3 = com.bytedance.android.live.core.rxutils.j.a()
            io.reactivex.Observable r2 = r2.compose(r3)
            com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$B4JF3cJjPySN-fgUrHU4JctnN98 r3 = new com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$B4JF3cJjPySN-fgUrHU4JctnN98
            r3.<init>()
            com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$1OCJUG19A8RjS8vMQXnFCFL8vD0 r4 = new com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$1OCJUG19A8RjS8vMQXnFCFL8vD0
            r4.<init>()
            r2.subscribe(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.bl.e.a(android.os.Handler, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Handler handler, long j, com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (handler != null) {
            o oVar = new o();
            oVar.a = (Room) ZeusTransformUtils.preCheckCast(bVar.data, Room.class, "com.byted.broadcast.lite");
            if (oVar.a == null || oVar.a.getId() == 0) {
                oVar.a = RoomPreloader.getInstance().getRoom(j);
            }
            oVar.b = (EnterRoomExtra) ZeusTransformUtils.preCheckCast(bVar.extra, EnterRoomExtra.class, "com.byted.broadcast.lite");
            if (oVar.a != null) {
                oVar.a.nowTime = ((EnterRoomExtra) ZeusTransformUtils.preCheckCast(bVar.extra, EnterRoomExtra.class, "com.byted.broadcast.lite")).now / 1000;
                oVar.a.originalRoomId = j + "";
            }
            oVar.a = a(oVar.a);
            this.b = TTLiveSDKContext.getHostService().g().d();
            Message obtainMessage = handler.obtainMessage(4);
            obtainMessage.obj = oVar;
            handler.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Handler handler, long j, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(4);
            Room room = RoomPreloader.getInstance().getRoom(j);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.a_.a.a.c.class) && room != null) {
                com.bytedance.android.live.a_.a.a.c cVar = (com.bytedance.android.live.a_.a.a.c) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.a_.a.a.c.class, "com.byted.broadcast.lite");
                if (cVar.a() == null || cVar.a().extra == 0 || cVar.a().statusCode != 0) {
                    obtainMessage.obj = th;
                } else {
                    o oVar = new o();
                    com.bytedance.android.live.network.response.b a2 = cVar.a();
                    oVar.a = room;
                    oVar.b = (EnterRoomExtra) ZeusTransformUtils.preCheckCast(a2.extra, EnterRoomExtra.class, "com.byted.broadcast.lite");
                    if (oVar.a != null) {
                        oVar.a.nowTime = ((EnterRoomExtra) ZeusTransformUtils.preCheckCast(a2.extra, EnterRoomExtra.class, "com.byted.broadcast.lite")).now / 1000;
                    }
                    this.b = TTLiveSDKContext.getHostService().g().d();
                    obtainMessage.obj = oVar;
                }
            } else {
                obtainMessage.obj = th;
            }
            handler.sendMessage(obtainMessage);
        }
    }

    public Observable<com.bytedance.android.live.network.response.b<Room, EnterRoomExtra>> a(long j, String str, String str2, String str3, String str4) {
        String str5 = str4;
        if ("draw".equals(str2) && "live_detail-hourly_rank".equals(str5)) {
            str5 = str5 + str2;
        }
        return ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).enterRoom(j, 1L, TTLiveSDKContext.getHostService().g().d() ? 1L : 0L, 0L, new x().a("common_label_list", str3).a("enter_source", str5).a("request_id", str).a("enter_type", str2).a("enter_from_tob", ag.a.a()).a());
    }

    public Observable<com.bytedance.android.live.network.response.d<MultiRoomInfo>> a(long[] jArr) {
        StringBuilder sb = new StringBuilder();
        if (jArr != null) {
            for (int i = 0; i < jArr.length; i++) {
                sb.append(jArr[i]);
                if (jArr.length - 1 != i) {
                    sb.append(",");
                }
            }
        }
        return ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getMultipleRoomInfo(sb.toString(), "pre_load_for_enter").compose(j.a());
    }

    public void a(Handler handler, long j) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).leaveRoom(j).compose(j.a()).subscribe(j.c(), j.b());
    }

    public void a(final Handler handler, long j, long j2, boolean z, final int i) {
        ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendPlayingPing(j, z ? 1 : 0).compose(j.a()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(1L).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$cCDj7Qt6KVwNFlfSDLZ0MKIXKmY
            public final void accept(Object obj) {
                e.a(handler, i, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$9zWQw_VPLOV0MPUeGLyUQrIJv6I
            public final void accept(Object obj) {
                e.b(handler, i, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, int i, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(i);
            obtainMessage.obj = dVar.data;
            handler.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Handler handler, int i, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(i);
            obtainMessage.obj = th;
            handler.sendMessage(obtainMessage);
        }
    }

    public void b(Handler handler, final long j, final String str, int i) {
        com.bytedance.ies.d.a_.a.a().a(handler, new Callable() { // from class: com.bytedance.android.livesdk.chatroom.bl.e.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                return d.a(j, str);
            }
        }, i);
    }

    public void a(Handler handler, long j, int i, int i2) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendShare(j, new x().a("target_id", String.valueOf(i)).a("share_type", String.valueOf(i2)).a()).compose(j.a()).subscribe(j.c(), j.b());
    }

    @Override // com.bytedance.android.live.room.l
    public void a(final Handler handler, long j, String str, final int i) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getUserRankContent(j, new x().a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)).a("rank_type", String.valueOf(i)).a("anchor_open_id", str).a("anchor_union_id", TTLiveSDKContext.getHostService().g().a().getUnionId()).a()).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$MiHD4SNIqRYz0Z5JhV0yZd4pFvc
            public final void accept(Object obj) {
                e.a(handler, i, (com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$qvjqp8gBq1_V3Sw9o3NwE42OFeM
            public final void accept(Object obj) {
                e.a(handler, i, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, int i, com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(24);
            obtainMessage.obj = bVar;
            handler.sendMessage(obtainMessage);
            t.a().a(i, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, int i, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(24);
            obtainMessage.obj = th;
            handler.sendMessage(obtainMessage);
            t.a().a(i, th);
        }
    }

    public void a(final Handler handler, long j, String str, String str2) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).sendDecorationText(new x().a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(j)).a("open_id", str).a("deco_text", String.valueOf(str2)).a()).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$5ZphtMy7S6j3ZmIohY4ZHCS0o1U
            public final void accept(Object obj) {
                e.b(handler, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$8QcDYHFL5tgItFuDeE8BKq1I-j8
            public final void accept(Object obj) {
                e.b(handler, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Handler handler, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(26);
            obtainMessage.obj = dVar.data;
            handler.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Handler handler, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(26);
            obtainMessage.obj = th;
            handler.sendMessage(obtainMessage);
        }
    }

    public void a(final Handler handler) {
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).finishRoomAbnormal().compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$85IiFUVmRS5aNys-kgonGsNHzy4
            public final void accept(Object obj) {
                e.a(handler, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$e$ntjIhhp_KX-33Z8pe5naEfHlwlA
            public final void accept(Object obj) {
                e.a(handler, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Handler handler, Throwable th) throws Exception {
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage(32);
            obtainMessage.obj = th;
            handler.sendMessage(obtainMessage);
        }
    }

    public Observable<com.bytedance.android.live.network.response.d<Room>> a(long j, String str) {
        return ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getRoomInfoByScene(j, str);
    }
}
