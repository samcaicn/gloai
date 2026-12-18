package com.bytedance.android.livesdk.gift.platform.core;

import android.os.SystemClock;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.w;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.gift.platform.airdropgift.AirdropGiftController;
import com.bytedance.android.livesdk.gift.platform.core.api.GiftRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.SendGiftUtils;
import com.bytedance.android.livesdk.message.model.ar;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bc;
import com.bytedance.android.livesdk.message.model.eo;
import com.bytedance.android.livesdk.message.model.l;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

/* compiled from: GiftPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends n<a> implements com.ss.ugc.live.b.a.c_.g {
    private Disposable a;
    private Room b;
    private boolean e;
    private boolean f;
    private boolean g;
    private AirdropGiftController h;

    /* compiled from: GiftPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(com.bytedance.android.livesdk.gift.model.j jVar);

        void a(bb bbVar, boolean z);

        void a(com.bytedance.android.livesdk.message.model.c cVar);

        void a(eo eoVar);

        void b(Throwable th);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(a aVar) {
        super.a((e) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.d != null) {
            this.d.a(MessageType.GIFT_UPDATE.getIntType(), this);
            this.d.a(MessageType.GIFT.getIntType(), this);
            this.d.a(MessageType.FREE_CELL_GIFT_MESSAGE.getIntType(), this);
            this.d.a(MessageType.ASSET_MESSAGE.getIntType(), this);
            this.d.a(MessageType.BINDING_GIFT_MESSAGE.getIntType(), this);
            this.d.a(MessageType.TOOLBAR_ITEM_MESSAGE.getIntType(), this);
        }
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            this.a.dispose();
        }
        this.a = com.bytedance.android.livesdk.ak.a.a().a(HorizontalPlayEvent.class).subscribe(new Consumer<HorizontalPlayEvent>() { // from class: com.bytedance.android.livesdk.gift.platform.core.e.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((HorizontalPlayEvent) ZeusTransformUtils.preCheckCast(obj, HorizontalPlayEvent.class, "com.byted.broadcast.lite"));
            }

            public void a(HorizontalPlayEvent horizontalPlayEvent) throws Exception {
                e.this.a(horizontalPlayEvent);
            }
        });
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bc.class)) {
            bc bcVar = (bc) ZeusTransformUtils.preCheckCast(bVar2, bc.class, "com.byted.broadcast.lite");
            a(bcVar.a(), bcVar);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite"), !this.f && this.e);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ar.class)) {
            bb a2 = ar.a((ar) ZeusTransformUtils.preCheckCast(bVar2, ar.class, "com.byted.broadcast.lite"), false);
            if (a2 != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(a2, !this.f && this.e);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.c.class)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, l.class)) {
            l lVar = (l) ZeusTransformUtils.preCheckCast(bVar2, l.class, "com.byted.broadcast.lite");
            if (lVar.a != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(lVar.a, !this.f && this.e);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, eo.class)) {
            b((eo) ZeusTransformUtils.preCheckCast(bVar2, eo.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(eo eoVar) {
        if (getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(eoVar);
    }

    public void a(HorizontalPlayEvent horizontalPlayEvent) {
        if (horizontalPlayEvent.what == 3) {
            this.e = true;
        } else if (horizontalPlayEvent.what == 4) {
            this.e = false;
        }
    }

    private void a(int i, bc bcVar) {
        if (this.b == null) {
            return;
        }
        if (i == 1) {
            GiftManager inst = GiftManager.inst();
            long id = this.b.getId();
            boolean z = this.g;
            Room room = this.b;
            inst.syncGiftList(null, id, 5, z, (room == null || room.getOwner() == null) ? "" : this.b.getOwner().getId());
        } else if (i == 2) {
            com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects").a(5, this.g);
        }
        com.bytedance.android.livesdk.gift.util.f.a(new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        Disposable disposable = this.a;
        if (disposable != null && !disposable.isDisposed()) {
            this.a.dispose();
        }
        AirdropGiftController airdropGiftController = this.h;
        if (airdropGiftController != null) {
            airdropGiftController.a();
        }
        super.detachView();
    }

    public void a(String str, final long j, User user, int i, final String str2) {
        String id;
        if (GiftManager.inst().findGiftById(j) == null || this.b == null) {
            return;
        }
        final long uptimeMillis = SystemClock.uptimeMillis();
        int d = com.bytedance.android.livesdk.gift.util.a.b() != null ? com.bytedance.android.livesdk.gift.util.a.b().d() : 1;
        GiftRetrofitApi giftRetrofitApi = (GiftRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GiftRetrofitApi.class), GiftRetrofitApi.class, "com.byted.broadcast.lite");
        long id2 = this.b.getId();
        if (user != null) {
            id = user.getId();
        } else {
            Room room = this.b;
            id = (room == null || room.getOwner() == null) ? "" : this.b.getOwner().getId();
        }
        giftRetrofitApi.send(j, id2, id, i, 0, d, this.b.getId()).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$e$ToBcjGaJb6WpeCAZQiYEteQ_vzc
            public final void accept(Object obj) {
                e.this.a(j, uptimeMillis, str2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.-$$Lambda$e$DTZRh1nsTrBYrCJNs2feAq9Ug84
            public final void accept(Object obj) {
                e.this.a(j, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, long j2, String str, com.bytedance.android.live.network.response.d dVar) throws Exception {
        Room room = this.b;
        h.a(j, room != null ? room.getId() : 0L, dVar.logId, SystemClock.uptimeMillis() - j2);
        if (getViewInterface() == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.model.j jVar = (com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite");
        jVar.a = dVar.logId;
        if (jVar != null) {
            jVar.x = str;
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.gift.model.j) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.gift.model.j.class, "com.byted.broadcast.lite"));
        } else {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(new com.bytedance.android.live.core.gift.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Throwable th) throws Exception {
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(th);
        }
        Room room = this.b;
        h.a(j, room != null ? room.getId() : 0L, th);
    }

    public void a(bb bbVar) {
        if (bbVar == null) {
            return;
        }
        SendGiftUtils.a.a(this.d, bbVar.i(), this.b, this.g);
    }

    private void b(final eo eoVar) {
        Text text;
        if (eoVar == null || (text = eoVar.e.c) == null || Lists.isEmpty(com.bytedance.android.livesdk.chatroom.textmessage.e.b(text))) {
            return;
        }
        new w().a(com.bytedance.android.livesdk.chatroom.textmessage.e.b(text), new w.a() { // from class: com.bytedance.android.livesdk.gift.platform.core.e.2
            public void a() {
                e.this.a(eoVar);
            }

            public void b() {
                e.this.a(eoVar);
            }

            public void c() {
                e.this.a(eoVar);
            }
        });
    }
}
