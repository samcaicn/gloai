package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.r;
import com.bytedance.android.live.liveinteract.plantform.utils.m;
import com.bytedance.android.live.liveinteract.widget.widget.PkOperationalPlayBo3InfoLayout;
import com.bytedance.android.live.liveinteract.widget.widget.PkOperationalPlayBo3ReadyLayout;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMultipleMatchesUserInfo;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkPKOperationalPlayWidget extends LinkCrossRoomWidget.SubWidget implements r.a {
    r d;
    private boolean e;
    private Disposable f;
    private PkOperationalPlayBo3InfoLayout g;
    private PkOperationalPlayBo3ReadyLayout h;
    private SimpleDraweeView i;
    private com.bytedance.android.live.liveinteract.pk.a.b j;
    private com.bytedance.android.live.liveinteract.pk.a.a k;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    public LinkPKOperationalPlayWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
        this.e = true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.g = (PkOperationalPlayBo3InfoLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_operational_play_bo3_info, "id", "layout_operational_play_bo3_info")), PkOperationalPlayBo3InfoLayout.class, "com.byted.broadcast.lite");
        this.h = (PkOperationalPlayBo3ReadyLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_operational_play_bo3_ready, "id", "layout_operational_play_bo3_ready")), PkOperationalPlayBo3ReadyLayout.class, "com.byted.broadcast.lite");
        this.i = (SimpleDraweeView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), SimpleDraweeView.class, "com.byted.broadcast.lite");
        r rVar = new r(this.dataCenter);
        this.d = rVar;
        rVar.a((r.a) this);
    }

    public void onDestroy() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        r rVar = this.d;
        if (rVar != null) {
            rVar.detachView();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void a() {
        this.f4483a.a("cmd_pk_operational_play_start", (Object) 0);
        if (!this.f4485c && this.f4483a.ap && this.e) {
            d();
            if (this.f4483a.aH > 1) {
                a(false);
                return;
            }
            return;
        }
        b(this.f4483a.aH);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void a(Boolean bool) {
        if (bool.booleanValue()) {
            this.f4483a.a("cmd_pk_operational_play_over", (Object) 0);
        }
        a(true);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void a(long j) {
        this.e = false;
        if (this.f4485c) {
            int i = (int) j;
            final int i2 = i / 1000;
            int i3 = i % 1000;
            this.h.setVisibility(0);
            if (j > 0) {
                long j2 = i2 + 1;
                this.h.setCount(j2);
                Disposable disposable = this.f;
                if (disposable != null) {
                    disposable.dispose();
                    this.f = null;
                }
                this.f = com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(j2).delay(i3, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKOperationalPlayWidget$dBKxJj794EJP5PVEtK-_CvjKYmU
                    public final Object apply(Object obj) {
                        Long a2;
                        a2 = LinkPKOperationalPlayWidget.a(i2, (Long) obj);
                        return a2;
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKOperationalPlayWidget$CTvs7o6a40qYjI9vlZPASkbnEMM
                    public final void accept(Object obj) {
                        LinkPKOperationalPlayWidget.this.b((Long) obj);
                    }
                }, new $$Lambda$qV_wbtX4pPsLGvifpjJRPZ8zCs(this));
                return;
            }
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_operational_play_bo3_ready_toast, "string", "ttlive_interact_pk_operational_play_bo3_ready_toast"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        this.h.setCount(l.longValue());
        if (l.longValue() <= 0) {
            this.h.setVisibility(8);
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
                this.f = null;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void a(int i) {
        this.k = com.bytedance.android.live.liveinteract.pk.a.a.a.a(this.context, i, this.dataCenter);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void b() {
        com.bytedance.android.live.liveinteract.pk.a.b bVar = this.j;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.j.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void c() {
        com.bytedance.android.live.liveinteract.pk.a.a aVar = this.k;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.k.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.r.a
    public void a(int i, int i2) {
        this.j = com.bytedance.android.live.liveinteract.pk.a.b.a.a(this.context, i, i2);
    }

    private void d() {
        this.e = false;
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.width = an.a(375.0f);
        layoutParams.height = an.a(248.0f);
        this.i.setLayoutParams(layoutParams);
        m.a(this.i, (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_OPERATIONAL_PLAY_BO3_START_ANIM.getValue(), String.class, "com.byted.broadcast.lite"));
        this.i.setVisibility(0);
    }

    private void b(int i) {
        String str;
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.width = an.a(375.0f);
        layoutParams.height = an.a(248.0f);
        this.i.setLayoutParams(layoutParams);
        if (i == 1) {
            str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND1_ANIM.getValue(), String.class, "com.byted.broadcast.lite");
        } else if (i == 2) {
            str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND2_ANIM.getValue(), String.class, "com.byted.broadcast.lite");
        } else {
            str = i == 3 ? (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND3_ANIM.getValue(), String.class, "com.byted.broadcast.lite") : "";
        }
        m.a(this.i, str);
        this.i.setVisibility(0);
    }

    private void a(boolean z) {
        BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo;
        String id = this.f4484b != null ? this.f4484b.getOwner().getId() : "";
        BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo2 = null;
        if (this.f4483a.s != null) {
            battleMultipleMatchesUserInfo2 = (BattleMultipleMatchesUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.s.multipleMatches3.userInfoMap.get(id), BattleMultipleMatchesUserInfo.class, "com.byted.broadcast.lite");
            battleMultipleMatchesUserInfo = (BattleMultipleMatchesUserInfo) ZeusTransformUtils.preCheckCast(this.f4483a.s.multipleMatches3.userInfoMap.get(this.f4483a.e), BattleMultipleMatchesUserInfo.class, "com.byted.broadcast.lite");
        } else {
            battleMultipleMatchesUserInfo = null;
        }
        a(battleMultipleMatchesUserInfo2, battleMultipleMatchesUserInfo, z);
    }

    private void a(BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo, BattleMultipleMatchesUserInfo battleMultipleMatchesUserInfo2, boolean z) {
        this.g.a(battleMultipleMatchesUserInfo, battleMultipleMatchesUserInfo2);
        this.g.setVisibility(0);
        this.g.a(z);
        ((y) ZeusTransformUtils.preCheckCast(Observable.timer(1150L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKOperationalPlayWidget$sRV_32-YUqE0EEpuK2Pw0A3qUEk
            public final void accept(Object obj) {
                LinkPKOperationalPlayWidget.this.a((Long) obj);
            }
        }, new $$Lambda$qV_wbtX4pPsLGvifpjJRPZ8zCs(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        this.g.a();
    }
}
