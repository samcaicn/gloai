package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.d;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.b;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: InteractDialogPKMatchPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e extends d.a {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f5049a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5050b;

    /* renamed from: c, reason: collision with root package name */
    private Room f5051c;

    public e(d.b bVar) {
        super(bVar);
        this.f5050b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r7) {
        /*
            r6 = this;
            com.bytedance.android.livesdk.ao.c r0 = com.bytedance.android.livesdk.ao.b.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = com.bytedance.android.livesdk.utils.br.b(r3)
            boolean r0 = r0.equals(r1)
            r1 = 0
            r3 = 1
            if (r0 == 0) goto L36
            com.bytedance.android.livesdk.ao.c r0 = com.bytedance.android.livesdk.ao.b.bd
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 > 0) goto L5e
            r0 = 0
            goto L5f
        L36:
            com.bytedance.android.livesdk.ao.c r0 = com.bytedance.android.livesdk.ao.b.k
            java.lang.Object r0 = r0.getValue()
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.bytedance.android.livesdk.ao.c r4 = com.bytedance.android.livesdk.ao.b.bd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.setValue(r0)
            com.bytedance.android.livesdk.ao.c r0 = com.bytedance.android.livesdk.ao.b.l
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r4 = com.bytedance.android.livesdk.utils.br.b(r4)
            r0.setValue(r4)
        L5e:
            r0 = 1
        L5f:
            if (r0 == 0) goto L69
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a()
            r0.a(r7)
            goto L90
        L69:
            V extends com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b$b r7 = r6.mView
            java.lang.Class<com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d$b> r8 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.b.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r8, r2)
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d$b r7 = (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.b) r7
            int r8 = com.byted.broadcast.lite.R.string.ttlive_live_interact_can_not_start_match_pk
            java.lang.String r0 = "string"
            java.lang.String r2 = "ttlive_live_interact_can_not_start_match_pk"
            int r8 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r8, r0, r2)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.bytedance.android.livesdk.ao.c r2 = com.bytedance.android.livesdk.ao.b.j
            java.lang.Object r2 = r2.getValue()
            r0[r1] = r2
            java.lang.String r8 = com.bytedance.android.live.core.utils.an.a(r8, r0)
            r7.a(r8)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.e.a(long):void");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.a
    public void a() {
        a.a().b();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.a
    public void b() {
        Disposable disposable = this.f5049a;
        if (disposable != null) {
            disposable.dispose();
            this.f5049a = null;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.a
    public void a(final Room room, long j, final String str, int i, final int i2) {
        if (this.f5050b) {
            return;
        }
        this.f5050b = true;
        this.f5051c = room;
        this.mDataHolder.j = i;
        this.mDataHolder.l = str;
        String str2 = null;
        if (room.getOwner() != null) {
            this.mDataHolder.e = room.getOwner().getId();
            str2 = room.getOwner().getId();
        }
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).inviteWithBattleOn(4, 4, room.getId(), j, str, i, this.mDataHolder.N, 0, i2, str2).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$e$p6EzkyjWzC4REskSbakac_pttsY
            public final void accept(Object obj) {
                e.this.a(i2, str, room, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$e$fOIgJYAHvznAg96uNlJu4h6mcqY
            public final void accept(Object obj) {
                e.this.a(room, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, String str, Room room, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.mDataHolder.n = ((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).b;
        this.mDataHolder.f4368c = ((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).a;
        ((d.b) ZeusTransformUtils.preCheckCast(this.mView, d.b.class, "com.byted.broadcast.lite")).a(this.f5051c, i);
        this.f5050b = false;
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "INVITE_BATTLE_SUCCEED");
        hashMap.put("vendor", Integer.valueOf(((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).b));
        hashMap.put("channel_id", Long.valueOf(((o) ZeusTransformUtils.preCheckCast(dVar.data, o.class, "com.byted.broadcast.lite")).a));
        j.b().a("ttlive_pk", hashMap);
        com.bytedance.android.live.liveinteract.api.c.d.a(str, room.getOwner().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, Throwable th) throws Exception {
        logThrowable(th);
        ((d.b) ZeusTransformUtils.preCheckCast(this.mView, d.b.class, "com.byted.broadcast.lite")).a(th);
        this.mDataHolder.g();
        this.f5050b = false;
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "INVITE_BATTLE_FAILED");
        hashMap.put("target_room_id", Long.valueOf(room.getId()));
        j.b().a("ttlive_pk", hashMap);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.d.a
    public boolean c() {
        Disposable disposable = this.f5049a;
        return (disposable == null || disposable.isDisposed()) ? false : true;
    }
}
