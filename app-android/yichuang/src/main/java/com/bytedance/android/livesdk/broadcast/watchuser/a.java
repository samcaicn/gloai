package com.bytedance.android.livesdk.broadcast.watchuser;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.message.model.ee;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.z;
import com.bytedance.android.livesdk.rank.e;
import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: WatchUserPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<e> implements WeakHandler.IHandler, g {
    private boolean b;
    private boolean e;
    private Pair<Integer, String> f;
    private WeakHandler a = new WeakHandler(Looper.getMainLooper(), this);
    private long g = 0;
    private long h = 0;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(e eVar) {
        a2((e) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(eVar, j.class, "com.byted.broadcast.lite"), e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((e) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), e.class, "com.byted.broadcast.lite"));
    }

    public void a(long j, String str, int i) {
        if (this.b) {
            return;
        }
        this.b = true;
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).roomManager().a(this.a, j, str, i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        this.a = new WeakHandler(Looper.getMainLooper(), this);
        this.b = false;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void a(Pair<Integer, String> pair) {
        this.f = pair;
    }

    public void handleMsg(Message message) {
        int i = message.what;
        if (getViewInterface() != null && i == 24) {
            if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
                ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a((Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(message.obj, b.class)) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(message.obj, b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar.data, CurrentRankListResponse.class)) {
                    CurrentRankListResponse currentRankListResponse = (CurrentRankListResponse) ZeusTransformUtils.preCheckCast(bVar.data, CurrentRankListResponse.class, "com.byted.broadcast.lite");
                    int i2 = (int) currentRankListResponse.total;
                    boolean z = i2 == 0 && currentRankListResponse.ranks != null && currentRankListResponse.ranks.size() > 0;
                    if (!z) {
                        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).updateGameMsgViewUserCount(i2);
                    }
                    if (this.f != null && this.e) {
                        ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(((Integer) ZeusTransformUtils.preCheckCast(this.f.first, Integer.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(this.f.second, String.class, "com.byted.broadcast.lite"));
                    } else if (!z) {
                        ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(i2, currentRankListResponse.userCountStr);
                    }
                    ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(currentRankListResponse.seats, currentRankListResponse.ranks);
                }
            }
            this.b = false;
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(e eVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.USER_SEQ.getIntType(), this);
            this.d.a(MessageType.ROOM_STATS.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        int i;
        String str;
        String str2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, i.class)) {
            return;
        }
        int i2 = AnonymousClass1.a[((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType().ordinal()];
        if (i2 == 1) {
            if (ZeusTransformUtils.instanceOf(bVar2, ee.class)) {
                ee eeVar = (ee) ZeusTransformUtils.preCheckCast(bVar2, ee.class, "com.byted.broadcast.lite");
                if (this.e) {
                    i = (int) eeVar.f;
                    str = eeVar.g;
                    str2 = eeVar.j;
                } else {
                    i = (int) eeVar.a;
                    str = eeVar.h;
                    str2 = eeVar.i;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                if (i >= 0 || str2.length() > 0) {
                    ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).updateGameMsgViewUserCount(i);
                    ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(i, str, str2);
                }
                if (eeVar.b != null || i >= 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (!CollectionUtils.isEmpty(eeVar.d)) {
                        Iterator<z> it = eeVar.d.iterator();
                        while (it.hasNext()) {
                            z zVar = (z) ZeusTransformUtils.preCheckCast(it.next(), z.class, "com.byted.broadcast.lite");
                            if (zVar != null) {
                                com.bytedance.android.livesdk.rank.model.a aVar = new com.bytedance.android.livesdk.rank.model.a();
                                aVar.b = zVar.a;
                                aVar.c = zVar.b;
                                aVar.d = (int) zVar.c;
                                aVar.f = zVar.d;
                                aVar.g = zVar.e;
                                arrayList2.add(aVar);
                            }
                        }
                    }
                    if (!CollectionUtils.isEmpty(eeVar.b)) {
                        Iterator<z> it2 = eeVar.b.iterator();
                        while (it2.hasNext()) {
                            z zVar2 = (z) ZeusTransformUtils.preCheckCast(it2.next(), z.class, "com.byted.broadcast.lite");
                            if (zVar2 != null) {
                                com.bytedance.android.livesdk.rank.model.a aVar2 = new com.bytedance.android.livesdk.rank.model.a();
                                aVar2.b = zVar2.a;
                                aVar2.c = zVar2.b;
                                aVar2.d = (int) zVar2.c;
                                aVar2.f = zVar2.d;
                                aVar2.g = zVar2.e;
                                arrayList.add(aVar2);
                            }
                        }
                    }
                    ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(arrayList2, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 2 && ZeusTransformUtils.instanceOf(bVar2, RoomStatsMessage.class) && a() && getViewInterface() != null) {
            a((RoomStatsMessage) ZeusTransformUtils.preCheckCast(bVar2, RoomStatsMessage.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: WatchUserPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.broadcast.watchuser.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.USER_SEQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MessageType.ROOM_STATS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private boolean a() {
        return u.a();
    }

    private void a(RoomStatsMessage roomStatsMessage) {
        com.bytedance.android.live.core.b_.a.c("WatchUserPresenter", "RoomStatsMessage : " + roomStatsMessage.displayMiddle);
        if (roomStatsMessage.displayVersion > this.h) {
            this.h = roomStatsMessage.displayVersion;
            ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(roomStatsMessage.is_hidden, roomStatsMessage.displayValue, roomStatsMessage.displayMiddle, roomStatsMessage.displayLong, roomStatsMessage.h);
        } else if (roomStatsMessage.displayVersion == this.h) {
            if (!roomStatsMessage.f) {
                ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(roomStatsMessage.is_hidden, roomStatsMessage.displayValue, roomStatsMessage.displayMiddle, roomStatsMessage.displayLong, roomStatsMessage.h);
            } else if (roomStatsMessage.displayValue >= this.g) {
                this.g = roomStatsMessage.displayValue;
                ((e) ZeusTransformUtils.preCheckCast(getViewInterface(), e.class, "com.byted.broadcast.lite")).a(roomStatsMessage.is_hidden, roomStatsMessage.displayValue, roomStatsMessage.displayMiddle, roomStatsMessage.displayLong, roomStatsMessage.h);
            }
        }
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).updateGameMsgViewUserCount(roomStatsMessage.total);
    }
}
