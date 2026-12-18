package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.text.TextUtils;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.h;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d;
import com.bytedance.android.live.liveinteract.plantform.a.j;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.network.b_;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.g_.a_.w;
import com.bytedance.android.livesdk.chatroom.g_.a_.z;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: InteractDialogPKUserListPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i extends h.b {

    /* renamed from: a, reason: collision with root package name */
    private d.a f5066a;

    /* renamed from: b, reason: collision with root package name */
    private Room f5067b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5068c;
    private Disposable d;
    private long e;
    private String f;
    private t g;
    private e h;

    /* compiled from: InteractDialogPKUserListPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        Default,
        Nearby,
        Acceptable;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public i(h.c cVar) {
        super(cVar);
        this.f5068c = false;
        this.e = 0L;
        this.f = "";
        this.h = new e() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.i.1
            public void a(Room room, o oVar, int i, long j) {
                if (i.this.mView != null) {
                    ((h.c) ZeusTransformUtils.preCheckCast(i.this.mView, h.c.class, "com.byted.broadcast.lite")).a(room);
                }
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a(room, null, i.this.f5066a);
                i.this.f5068c = false;
            }

            public void b(Throwable th, long j) {
                i.this.logThrowable(th);
                if (i.this.mView != null) {
                    ((h.c) ZeusTransformUtils.preCheckCast(i.this.mView, h.c.class, "com.byted.broadcast.lite")).a(i.this.f5067b, th);
                }
                com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.a(i.this.f5067b, th, i.this.f5066a);
                i.this.f5068c = false;
            }
        };
        if (j.e.a() != null) {
            this.g = j.e.a().h();
        }
        t tVar = this.g;
        if (tVar != null) {
            tVar.a(this.h);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.b
    public void a(int i, final boolean z, final boolean z2, final int i2) {
        System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).searchRankRecommendRivals(1, this.f, this.mDataHolder.ar.a(System.currentTimeMillis(), z), i2).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$i$BD9A_7bZidelJAbNTuEFm9rI_9M
            public final void accept(Object obj) {
                i.this.a(z, z2, i2, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$i$aC41y09Es1ueQRIitZTczqME1Yk
            public final void accept(Object obj) {
                i.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, boolean z2, int i, com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (this.mView == 0 || dVar.data == null) {
            return;
        }
        ((h.c) ZeusTransformUtils.preCheckCast(this.mView, h.c.class, "com.byted.broadcast.lite")).a((w) ZeusTransformUtils.preCheckCast(dVar.data, w.class, "com.byted.broadcast.lite"), z, z2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        logThrowable(th);
        if (this.mView == 0) {
            return;
        }
        ((h.c) ZeusTransformUtils.preCheckCast(this.mView, h.c.class, "com.byted.broadcast.lite")).a(th);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.b
    public void a(z zVar) {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        long j = zVar.b;
        this.e = j;
        if (j <= 0) {
            return;
        }
        this.d = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(this.e + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$i$UfycHwRTck4QA_1N62rYd6pgI0E
            public final Object apply(Object obj) {
                Long b2;
                b2 = i.this.b((Long) obj);
                return b2;
            }
        }).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$i$B1PhtF9hcvoPmBpsJ1LULqAA9lI
            public final void accept(Object obj) {
                i.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long b(Long l) throws Exception {
        return Long.valueOf(this.e - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (this.mView != 0) {
            ((h.c) ZeusTransformUtils.preCheckCast(this.mView, h.c.class, "com.byted.broadcast.lite")).a(l.longValue());
        }
        if (this.e < 0) {
            this.d.dispose();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.b
    public void a(Room room, long j, String str, int i, int i2, u uVar, int i3, d.a aVar) {
        c.h().c(1);
        if (this.f5068c) {
            return;
        }
        this.f5067b = room;
        this.f5068c = true;
        this.f5066a = aVar;
        this.mDataHolder.ar.a(true);
        this.mDataHolder.am = room;
        this.mDataHolder.ae = uVar;
        this.mDataHolder.af = i3;
        t tVar = this.g;
        if (tVar != null) {
            tVar.a(j, room.getId(), i2, 0, room.getOwner().getSecUid(), room, str, i, 0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.h.b
    public void a(long j, long j2, Room room) {
        String secUid = room.getOwner() != null ? room.getOwner().getSecUid() : null;
        if (TextUtils.isEmpty(secUid)) {
            secUid = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a(room.getOwnerUserId());
        }
        String str = secUid;
        if (j.e.a() == null || j.e.a().h() == null) {
            return;
        }
        j.e.a().h().a(j2, room.getId(), room.getOwnerUserId(), str, 0, "click_item_cancel");
    }

    public void detach() {
        super.detach();
        t tVar = this.g;
        if (tVar != null) {
            tVar.b(this.h);
        }
    }
}
