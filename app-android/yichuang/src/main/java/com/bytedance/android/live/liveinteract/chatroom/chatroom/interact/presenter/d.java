package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.text.TextUtils;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.e;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.model.interact.g;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdk.utils.c.b;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: InteractDialogPKMatchInvitePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends e.a {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f5047a;

    /* renamed from: b, reason: collision with root package name */
    private a f5048b;

    public d(e.b bVar, a aVar) {
        super(bVar);
        this.f5048b = aVar;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.e.a
    public void a(final int i) {
        this.f5047a = ((y) ZeusTransformUtils.preCheckCast(b.a(0L, 1L, TimeUnit.SECONDS).take(i + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$d$E4UyO-zAg1XOc_Dsws4uYojuQHQ
            public final Object apply(Object obj) {
                Long a2;
                a2 = d.a(i, (Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$d$KRbbnpr80bqIqX2qEqIRi2W10Pg
            public final void accept(Object obj) {
                d.this.a((Long) obj);
            }
        }, new $$Lambda$YgMS3R0Gz7FJBFEBvBvIbvr6A8(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        ((e.b) ZeusTransformUtils.preCheckCast(this.mView, e.b.class, "com.byted.broadcast.lite")).a(l.intValue());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.e.a
    public void a() {
        Disposable disposable = this.f5047a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.e.a
    public void a(final int i, final long j, long j2, String str, String str2) {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).reply(j, j2, i, !this.mDataHolder.e.isEmpty() ? this.mDataHolder.e : str, str2).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$d$lKId4l4SiA4DpQLSHyPPs-EXEB4
            public final void accept(Object obj) {
                d.this.a(i, j, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$d$riBHp4_HJyL-8sbqnmy7wY_dKfo
            public final void accept(Object obj) {
                d.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        g gVar = (g) ZeusTransformUtils.preCheckCast(dVar.data, g.class, "com.byted.broadcast.lite");
        if (i == 1) {
            if (TextUtils.isEmpty(gVar.g)) {
                this.mDataHolder.o = String.valueOf(gVar.b);
            } else {
                this.mDataHolder.o = gVar.g;
            }
            this.mDataHolder.K = gVar.d;
            this.mDataHolder.L = gVar.f;
            if (this.f5048b != null) {
                if (this.mDataHolder.N == 2) {
                    this.f5048b.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(1));
                } else {
                    this.f5048b.a("cmd_pk_state_change", new u(4));
                }
            }
        } else {
            this.mDataHolder.g();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_name", "REPLY_SUCCEED");
        hashMap.put("content", gVar);
        hashMap.put("accesskey", gVar.a);
        hashMap.put("link_mic_id", Integer.valueOf(gVar.b));
        hashMap.put("confluence_type", Integer.valueOf(((g) ZeusTransformUtils.preCheckCast(dVar.data, g.class, "com.byted.broadcast.lite")).d));
        hashMap.put("rtc_ext_info", gVar.f);
        hashMap.put("channel_id", Long.valueOf(j));
        hashMap.put("app_id", gVar.e);
        j.b().a("ttlive_pk", hashMap);
        com.bytedance.android.live.liveinteract.api.c.d.a(this.mDataHolder.l, String.valueOf(i), String.valueOf(dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        logThrowable(th);
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
            Integer.valueOf(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b());
        } else {
            th.toString();
        }
        this.mDataHolder.g();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.e.a
    public void a(long j, long j2, String str, long j3, String str2) {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).cancel(j, j3, str, str2, 0, 0, "cancel_in_gaming").as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$d$sudj3m5MBtiA3CMEUJuv1HVPNLY
            public final void accept(Object obj) {
                d.this.a((d) obj);
            }
        }, new $$Lambda$YgMS3R0Gz7FJBFEBvBvIbvr6A8(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.mDataHolder.g();
    }
}
