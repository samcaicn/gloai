package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.bn;
import com.bytedance.android.livesdk.message.model.bq;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.bv;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: LinkPkOperationalPlayPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r extends n<a> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private Room f5105a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5106b;
    private com.bytedance.ies.sdk.widgets.a e;
    private Disposable g;
    private int h = 10;
    private c f = c.h();

    /* compiled from: LinkPkOperationalPlayPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(int i);

        void a(int i, int i2);

        void a(long j);

        void a(Boolean bool);

        void b();

        void c();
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

    public r(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f5105a = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.e = aVar;
        this.f5106b = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1338998321:
                if (a2.equals("cmd_dispose_operational_play_invite_count_down")) {
                    c2 = 0;
                    break;
                }
                break;
            case -266660264:
                if (a2.equals("data_pk_operational_play_ready_time")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 2;
                    break;
                }
                break;
            case 1814065773:
                if (a2.equals("data_show_operational_play_invite_dialog")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1923789822:
                if (a2.equals("cmd_pk_operational_play_startup")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                a();
                return;
            case 1:
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(((Long) ZeusTransformUtils.preCheckCast(dVar.b(), Long.class, "com.byted.broadcast.lite")).longValue());
                return;
            case 2:
                c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite");
                if (fVar == c.f.OPERATIONAL_PLAY) {
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
                    return;
                } else {
                    if (fVar == c.f.OPERATIONAL_PLAY_OVER) {
                        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((Boolean) true);
                        return;
                    }
                    return;
                }
            case 3:
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_operational_play_invite_count_down", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue());
                return;
            case 4:
                c();
                return;
            default:
                return;
        }
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            this.f.x = false;
            if (this.f5106b && getViewInterface() != null) {
                ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b();
                a();
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bq.class)) {
            bq bqVar = (bq) ZeusTransformUtils.preCheckCast(bVar2, bq.class, "com.byted.broadcast.lite");
            if (bqVar.b == this.f.f4368c && getViewInterface() != null && bqVar.a == bq.a.c.ordinal()) {
                if (this.f.x) {
                    a();
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_no_support_being_invited, "string", "ttlive_interact_pk_operational_play_no_support_being_invited"));
                    return;
                } else {
                    this.f.y = true;
                    new Handler().postDelayed(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$r$Dt7kBSsFRfkhKM83QX4oCOBJedE
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.this.d();
                        }
                    }, 10000L);
                    ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(bqVar.a);
                    return;
                }
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bv.class)) {
            this.f.x = false;
            if (((bv) ZeusTransformUtils.preCheckCast(bVar2, bv.class, "com.byted.broadcast.lite")).a != this.f.f4368c || getViewInterface() == null) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_be_rejected_toast, "string", "ttlive_interact_pk_operational_play_be_rejected_toast"));
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b();
            a();
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bn.class) && ((bn) ZeusTransformUtils.preCheckCast(bVar2, bn.class, "com.byted.broadcast.lite")).a == this.f.f4368c && getViewInterface() != null) {
            this.f.y = false;
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_be_canceled_toast, "string", "ttlive_interact_pk_operational_play_be_canceled_toast"));
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f.y = false;
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_INVITE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_REJECT.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_CANCEL.getIntType(), this);
        }
        if (this.f != c.f4366a) {
            this.f.a("data_pk_state", this).a("data_pk_operational_play_ready_time", this).a("data_show_operational_play_invite_dialog", this).a("cmd_dispose_operational_play_invite_count_down", this);
            this.e.a("cmd_pk_operational_play_startup", this);
        }
    }

    public void detachView() {
        super.detachView();
        if (this.d != null) {
            this.d.a(this);
        }
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            this.g.dispose();
            this.e.a("data_operational_play_invite_count_down", 0);
        }
        this.f.a(this);
        this.e.a(this);
    }

    private void a() {
        Disposable disposable = this.g;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.g.dispose();
        this.e.a("data_operational_play_invite_count_down", 0);
        this.f.x = false;
    }

    private void c() {
        System.currentTimeMillis();
        ((y) ZeusTransformUtils.preCheckCast(((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).battleInvite(this.f.f4368c, false, bq.a.c.ordinal()).as(r()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$r$qZqdOdxyld9JwJEJOdtXVX4GtYY
            public final void accept(Object obj) {
                r.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$r$ZzljLRx1ObRIvnbCwyxJRqhZuQ4
            public final void accept(Object obj) {
                r.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.h = 10;
        this.g = com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$r$EQySLHCfe7Ga60jLcUKxoNWafic
            public final Object apply(Object obj) {
                Long b2;
                b2 = r.this.b((Long) obj);
                return b2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$r$hIr-l4lfi--qNYeHLKYi_Tl_gyc
            public final void accept(Object obj) {
                r.this.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long b(Long l) throws Exception {
        return Long.valueOf(this.h - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (l.longValue() >= 0) {
            this.e.a("data_operational_play_invite_count_down", Integer.valueOf(l.intValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        this.f.x = false;
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && !TextUtils.isEmpty(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c())) {
            au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        }
        a(th);
    }
}
