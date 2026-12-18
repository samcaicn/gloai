package com.bytedance.android.livesdk.chatroom.detail;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.livesdk.chatroom.model.o;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.IMessageListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: EnterRoomController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements WeakHandler.IHandler {
    private final WeakHandler a;
    private final a b;
    private final long c;
    private final String d;
    private final String e;
    private final String f;
    private final long g;
    private final int h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private boolean m;
    private final Queue<BaseMessage> n;
    private final IMessageListener o;
    private boolean p;
    private boolean q;
    private o r;

    /* compiled from: EnterRoomController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(int i, String str, String str2);

        void a(o oVar);
    }

    public b(a aVar, long j, String str, RoomEnterInfo roomEnterInfo) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.m = false;
        this.n = new LinkedList();
        this.o = new IMessageListener() { // from class: com.bytedance.android.livesdk.chatroom.detail.b.1
            public void onMessage(BaseMessage baseMessage) {
                b.this.n.offer(baseMessage);
            }
        };
        this.p = false;
        this.q = false;
        this.b = aVar2;
        this.c = j;
        this.d = roomEnterInfo.getI();
        this.e = roomEnterInfo.getA();
        this.a = new WeakHandler(Looper.getMainLooper(), this);
        this.f = str;
        this.j = roomEnterInfo.getB();
        this.k = roomEnterInfo.p();
        this.g = roomEnterInfo.getL();
        this.h = roomEnterInfo.getM();
        this.i = roomEnterInfo.q();
        this.l = roomEnterInfo.getP();
    }

    public void a() {
        if (this.q) {
            return;
        }
        this.p = false;
        this.q = true;
        com.bytedance.android.livesdk.chatroom.bl.e.a().a((Handler) this.a, this.c, this.d, this.e, this.f, this.k, this.g, this.h, this.i, this.l);
        this.n.clear();
    }

    public void b() {
        this.q = false;
        this.p = true;
        this.r = null;
        this.a.removeCallbacksAndMessages((Object) null);
        this.n.clear();
    }

    public o c() {
        return this.r;
    }

    public void d() {
        while (!this.n.isEmpty() && ba.a() != null) {
            ba.a().a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(this.n.poll(), com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"));
        }
    }

    public void handleMsg(Message message) {
        String str;
        if (message.what == 32 && !this.p) {
            a();
            return;
        }
        if (message.what == 4 && this.q) {
            if (ZeusTransformUtils.instanceOf(message.obj, com.bytedance.android.live.base.c_.b.class)) {
                com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(message.obj, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
                a(bVar.b(), bVar.a(), bVar.c());
                return;
            }
            if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
                a(0, message.obj.toString(), null);
                return;
            }
            if (!ZeusTransformUtils.instanceOf(message.obj, o.class) || ((o) ZeusTransformUtils.preCheckCast(message.obj, o.class, "com.byted.broadcast.lite")).a == null || !Room.isValid(((o) ZeusTransformUtils.preCheckCast(message.obj, o.class, "com.byted.broadcast.lite")).a)) {
                if (ZeusTransformUtils.instanceOf(message.obj, o.class)) {
                    str = ((o) ZeusTransformUtils.preCheckCast(message.obj, o.class, "com.byted.broadcast.lite")).a == null ? "room is null" : "invalid room data";
                } else {
                    str = "response unexpected";
                }
                a(0, str, null);
                return;
            }
            a((o) ZeusTransformUtils.preCheckCast(message.obj, o.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(int i, String str, String str2) {
        this.q = false;
        this.b.a(i, str, str2);
    }

    private void a(o oVar) {
        this.r = oVar;
        this.q = false;
        this.b.a(oVar);
    }

    public void e() {
        com.bytedance.android.livesdk.chatroom.bl.e.a().a((Handler) this.a);
    }
}
