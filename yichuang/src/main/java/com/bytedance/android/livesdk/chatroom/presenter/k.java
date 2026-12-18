package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: RoomPushPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class k extends n<a> implements com.ss.ugc.live.b.a.c_.g {
    private Queue<eb> a;
    private long b;
    private boolean e;
    private String f;

    /* compiled from: RoomPushPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(eb ebVar);

        boolean b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        eb ebVar;
        if (getViewInterface() == null || ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b() || (ebVar = (eb) ZeusTransformUtils.preCheckCast(this.a.poll(), eb.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(ebVar);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((k) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        this.e = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.b = ((Long) ZeusTransformUtils.preCheckCast(this.c.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue();
        if (ZeusTransformUtils.instanceOf(this.c.e("data_room"), Room.class)) {
            this.f = ((Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite")).getOwnerUserId();
        }
        if (this.d != null) {
            this.d.a(MessageType.ROOM_PUSH.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        Queue<eb> queue = this.a;
        if (queue != null) {
            queue.clear();
        }
        if (this.d != null) {
            this.d.a(this);
        }
        super.detachView();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, eb.class)) {
            eb ebVar = (eb) ZeusTransformUtils.preCheckCast(bVar2, eb.class, "com.byted.broadcast.lite");
            if (ebVar.getBaseMessage() == null || ebVar.getBaseMessage().roomId != this.b) {
                return;
            }
            if (this.a == null) {
                this.a = new ArrayDeque();
            }
            this.a.offer(ebVar);
            a();
        }
    }
}
