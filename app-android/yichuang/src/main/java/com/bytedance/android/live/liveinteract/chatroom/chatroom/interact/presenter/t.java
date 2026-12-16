package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.bs;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a.b;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: LinkPkStealTowerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class t extends n<a> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private static final int[][] f5110a = {new int[]{120, 10}, new int[]{300, 25}, new int[]{600, 50}, new int[]{900, 75}};

    /* renamed from: b, reason: collision with root package name */
    private boolean f5111b;
    private Room e;
    private boolean h;
    private c j;
    private Disposable k;
    private Disposable l;
    private Disposable m;
    private Disposable n;
    private int f = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private int g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private int i = 0;

    /* compiled from: LinkPkStealTowerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a(int i);

        void a(int i, int i2);

        void b(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public t(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f5111b = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.e = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.BATTLE_MODE.getIntType(), this);
        }
        c h = c.h();
        this.j = h;
        h.a("data_pk_steal_tower_state", c.g.DISABLED);
        if (this.j != c.f4366a) {
            this.j.b("data_pk_current_room_interact_info", this).b("data_pk_state", this);
        }
        if (this.f5111b) {
            this.j.b("data_pk_time_left", this);
        }
        i();
    }

    public void detachView() {
        super.detachView();
        f();
        this.j.a(this);
    }

    public void a(d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1692693464:
                if (a2.equals("data_pk_current_room_interact_info")) {
                    c2 = 0;
                    break;
                }
                break;
            case -717118025:
                if (a2.equals("data_pk_anchor_score")) {
                    c2 = 1;
                    break;
                }
                break;
            case -471511460:
                if (a2.equals("data_pk_guest_score")) {
                    c2 = 2;
                    break;
                }
                break;
            case 208701290:
                if (a2.equals("data_pk_time_left")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                a((com.bytedance.android.live.network.response.d<RoomLinkInfo>) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                return;
            case 1:
                g();
                return;
            case 2:
                h();
                return;
            case 3:
                if (this.j.j - ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue() == this.f && a(((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue()) && this.d != null) {
                    this.d.a(MessageType.LINK_MIC.getIntType(), this);
                    return;
                }
                return;
            case 4:
                if (!dVar.b().equals(c.f.PENAL) || this.d == null) {
                    return;
                }
                this.d.b(MessageType.LINK_MIC.getIntType(), this);
                return;
            default:
                return;
        }
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bs.class)) {
            bs bsVar = (bs) ZeusTransformUtils.preCheckCast(bVar2, bs.class, "com.byted.broadcast.lite");
            if (bsVar.a != 1 || bsVar.b == null) {
                return;
            }
            this.j.bq.f4394b = TextUtils.equals(this.e.getOwner().getId(), bsVar.b.f);
            this.j.bq.e = bsVar.b.e;
            this.j.bq.d = bsVar.b.d;
            this.j.bq.g = bsVar.b.j;
            this.j.bq.f4395c = bsVar.b.c;
            this.j.bq.f4393a = bsVar.b.a;
            a(((bs) ZeusTransformUtils.preCheckCast(bVar2, bs.class, "com.byted.broadcast.lite")).timestamp);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            br brVar = (br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite");
            if (brVar.b == null || brVar.b.mode != 1 || brVar.b.stealTowerData == null) {
                return;
            }
            a(brVar.b.stealTowerData);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class) && ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType() == 202) {
            a(((Integer) ZeusTransformUtils.preCheckCast(this.j.e("data_pk_time_left"), Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    private void a(long j) {
        if (getViewInterface() == null) {
            return;
        }
        if (this.d != null) {
            this.d.b(MessageType.LINK_MIC.getIntType(), this);
        }
        int i = this.f + this.g + this.j.bq.f4395c + 5;
        this.f = i;
        if (i + this.j.bq.f4395c + 5 >= this.j.j || this.j.bq.g >= 3) {
            this.f = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        this.j.bq.h = false;
        this.j.a("data_pk_battle_mode", (Object) 1);
        b(j);
        if (this.f5111b) {
            h.a().a("start_backdoor", new Object[]{new s().a("live_detail").b("live_function"), c.h().l(), Room.class});
        }
    }

    private void b(long j) {
        if (getViewInterface() == null) {
            return;
        }
        long j2 = this.j.bq.f4393a - j;
        final int i = ((int) j2) / 1000;
        int i2 = (int) (j2 % 1000);
        this.j.a("data_pk_steal_tower_state", c.g.READY);
        int i3 = i + 1;
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(i3);
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(1, 1);
        if (j2 <= 0) {
            Disposable disposable = this.k;
            if (disposable != null) {
                disposable.dispose();
                this.k = null;
            }
            Disposable disposable2 = this.l;
            if (disposable2 != null) {
                disposable2.dispose();
                this.l = null;
            }
            c(j);
            return;
        }
        Disposable disposable3 = this.k;
        if (disposable3 != null) {
            disposable3.dispose();
            this.k = null;
        }
        Disposable disposable4 = this.l;
        if (disposable4 != null) {
            disposable4.dispose();
            this.l = null;
        }
        this.k = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(i3).delay(i2, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$6DzfbPxwL1y2KIdBJ5SvbkrS9CY
            public final Object apply(Object obj) {
                Long c2;
                c2 = t.c(i, (Long) obj);
                return c2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$z-N_Vm7U14MRUO-3mTXVHXo6kkM
            public final void accept(Object obj) {
                t.this.d((Long) obj);
            }
        }, new $$Lambda$k96WiujD8EEItZoiebPyF1JIi1s(this));
        final int i4 = ((i * 1000) / 50) + 1;
        this.l = com.bytedance.android.livesdk.utils.c.b.a(0L, 50L, TimeUnit.MILLISECONDS).take(i4).compose(((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).getAutoUnbindTransformer()).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$YXG6V5osvj23rRtYCyOrW8Lwa4A
            public final Object apply(Object obj) {
                Long b2;
                b2 = t.b(i4, (Long) obj);
                return b2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$ZlDsrc2RxUQBX9rbEzO50Nc9ttI
            public final void accept(Object obj) {
                t.this.c((Long) obj);
            }
        }, new $$Lambda$k96WiujD8EEItZoiebPyF1JIi1s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long c(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Long l) throws Exception {
        if (getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(l.intValue());
        if (l.longValue() <= 0) {
            c(this.j.bq.f4393a);
            this.k.dispose();
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long b(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Long l) throws Exception {
        if (getViewInterface() == null) {
            return;
        }
        if (l.longValue() <= 0) {
            this.l.dispose();
            this.l = null;
        } else {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(l.intValue() * 50, 5000);
        }
    }

    private void c(long j) {
        if (getViewInterface() == null) {
            return;
        }
        long j2 = (this.j.bq.f4393a - j) + (this.j.bq.f4395c * 1000);
        final int i = ((int) j2) / 1000;
        int i2 = (int) (j2 % 1000);
        this.j.a("data_pk_steal_tower_state", c.g.IN_PROCESS);
        int i3 = i + 1;
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(i3);
        if (d()) {
            return;
        }
        this.j.b("data_pk_anchor_score", this, true).b("data_pk_guest_score", this, true);
        if (j2 < 0) {
            Disposable disposable = this.m;
            if (disposable != null) {
                disposable.dispose();
                this.m = null;
            }
            a();
            return;
        }
        Disposable disposable2 = this.m;
        if (disposable2 != null) {
            disposable2.dispose();
            this.m = null;
        }
        this.m = ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(i3).delay(i2, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$XEn_pdwoP14VPATKNjq6qxA1AyY
            public final Object apply(Object obj) {
                Long a2;
                a2 = t.a(i, (Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$Nz4a9OsP7Te8xG7ZUwqLFXB_6tk
            public final void accept(Object obj) {
                t.this.b((Long) obj);
            }
        }, new $$Lambda$k96WiujD8EEItZoiebPyF1JIi1s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        if (getViewInterface() == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(l.intValue());
        if (l.longValue() <= 0) {
            a();
        }
    }

    private void a() {
        if (getViewInterface() == null || this.h) {
            return;
        }
        this.h = true;
        Disposable disposable = this.m;
        if (disposable != null) {
            disposable.dispose();
            this.m = null;
        }
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).finishMode(1, this.j.f4368c).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$bFgdh5GPnEyK-iCxOpuyFzobfHU
            public final void accept(Object obj) {
                t.this.c((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$lRomKCqNclWKa27gmpz3wSUf6Q4
            public final void accept(Object obj) {
                t.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (dVar.data != null && ((com.bytedance.android.live.liveinteract.api.data.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.api.data.b.class, "com.byted.broadcast.lite")).f4447a != null && ((com.bytedance.android.live.liveinteract.api.data.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.api.data.b.class, "com.byted.broadcast.lite")).f4447a.stealTowerData != null && ((com.bytedance.android.live.liveinteract.api.data.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.api.data.b.class, "com.byted.broadcast.lite")).f4447a.stealTowerData.mIsFinished) {
            this.h = false;
            a((com.bytedance.android.live.liveinteract.api.data.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.liveinteract.api.data.b.class, "com.byted.broadcast.lite"));
        } else {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        a(th);
        c();
    }

    private void a(com.bytedance.android.live.liveinteract.api.data.b bVar) {
        this.j.a("data_pk_steal_tower_state", c.g.ENDED).c("data_pk_anchor_score", this).c("data_pk_guest_score", this);
        f();
        if (getViewInterface() == null || bVar == null || bVar.f4447a == null || bVar.f4447a.stealTowerData == null || bVar.f4448b == null) {
            this.j.bq.f = false;
            this.j.bq.h = true;
            this.j.a("data_pk_battle_mode", (Object) 0);
            return;
        }
        this.j.bq.f = bVar.f4447a.stealTowerData.mIsAttackerWon != 0;
        this.j.a("data_pk_steal_tower_score", Integer.valueOf(e())).a("data_pk_battle_mode", 0);
        if (this.j.bq.f) {
            this.j.a("cmd_pk_finish", (Object) 0);
        }
        if (this.f5111b && this.j.bq.f) {
            h.a().a("backdoor_success", new Object[]{new s().a("live_detail").b("live_function"), c.h().l(), Room.class});
        }
    }

    private void c() {
        if (getViewInterface() == null) {
            return;
        }
        if (this.i <= 5) {
            Disposable disposable = this.n;
            if (disposable != null) {
                disposable.dispose();
                this.n = null;
            }
            this.n = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$xF-tT1KrpTNYky_5znMG_uvZSHk
                public final void accept(Object obj) {
                    t.this.a((Long) obj);
                }
            }, new $$Lambda$k96WiujD8EEItZoiebPyF1JIi1s(this));
            this.i++;
            return;
        }
        this.h = false;
        a((com.bytedance.android.live.liveinteract.api.data.b) null);
        Disposable disposable2 = this.n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        this.h = false;
        a();
    }

    private boolean d() {
        if (e() >= this.j.bq.e - this.j.bq.d) {
            a();
        }
        return e() >= this.j.bq.e - this.j.bq.d;
    }

    private int e() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.j.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.j.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        return this.j.bq.f4394b ? (intValue - intValue2) - this.j.bq.d : (intValue2 - intValue) - this.j.bq.d;
    }

    private void f() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.m;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.n;
        if (disposable4 != null) {
            disposable4.dispose();
        }
    }

    private void a(com.bytedance.android.live.network.response.d<RoomLinkInfo> dVar) {
        RoomLinkInfo roomLinkInfo = (RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar.data, RoomLinkInfo.class, "com.byted.broadcast.lite");
        if (roomLinkInfo.battleMode == null || roomLinkInfo.battleMode.mode != 1 || roomLinkInfo.battleMode.stealTowerData == null || roomLinkInfo.battleMode.stealTowerData.mStartTime <= 0 || roomLinkInfo.battleMode.stealTowerData.mIsFinished) {
            return;
        }
        a(dVar.extra.now);
    }

    private void a(BattleMode.StealTowerData stealTowerData) {
        this.f = stealTowerData.mTriggerTime;
    }

    private void g() {
        if (getViewInterface() == null) {
            return;
        }
        this.j.a("data_pk_steal_tower_score", Integer.valueOf(e()));
        d();
    }

    private void h() {
        if (getViewInterface() == null) {
            return;
        }
        this.j.a("data_pk_steal_tower_score", Integer.valueOf(e()));
        d();
    }

    public void a(String str) {
        eb a2 = com.bytedance.android.livesdk.chatroom.bl.b.a(this.e.getId(), (ImageModel) null, "", 3, str, "#FF8533", this.f5111b ? "cmd_pk_mvp_show_list" : "5", "");
        a2.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_push, "drawable", "ttlive_ic_pk_push"));
        if (this.d != null) {
            this.d.a(a2, true);
        }
    }

    private boolean a(int i) {
        if (((c.f) ZeusTransformUtils.preCheckCast(this.j.e("data_pk_state"), c.f.class, "com.byted.broadcast.lite")) != c.f.PK || i <= this.j.bq.f4395c + 5 + 5) {
            return false;
        }
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).startMode(1, this.j.f4368c).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$t$eExSVxktvJsgfLdNPl4f-0G7mc0
            public final void accept(Object obj) {
                t.b((com.bytedance.android.live.network.response.d) obj);
            }
        }, new $$Lambda$k96WiujD8EEItZoiebPyF1JIi1s(this));
        return true;
    }

    private void i() {
        for (int[] iArr : f5110a) {
            if (iArr[0] == this.j.j) {
                this.g = iArr[1];
                return;
            }
        }
    }
}
