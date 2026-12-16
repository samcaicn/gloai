package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.t;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.utils.br;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkPKStealTowerWidget extends LinkCrossRoomWidget.SubWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, t.a {
    private static final int d = Color.parseColor("#ffee00");
    private boolean e;
    private t f;
    private ViewGroup g;
    private View h;
    private View i;
    private TextView j;
    private ProgressBar k;
    private ConstraintLayout.LayoutParams l;
    private ConstraintLayout.LayoutParams m;
    private ForegroundColorSpan n;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a<TextView> o;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b p;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("data_pk_steal_tower_state")) {
            if (dVar.b().equals(c.g.READY)) {
                c();
            } else if (dVar.b().equals(c.g.IN_PROCESS)) {
                d();
            } else if (dVar.b().equals(c.g.ENDED)) {
                e();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.e = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.g = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.layout_title, "id", "layout_title")), ViewGroup.class, "com.byted.broadcast.lite");
        this.h = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_steal_tower_attack, "id", "tv_steal_tower_attack"));
        this.i = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_steal_tower_defend, "id", "tv_steal_tower_defend"));
        this.j = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_steal_tower_time_down, "id", "tv_steal_tower_time_down")), TextView.class, "com.byted.broadcast.lite");
        this.k = (ProgressBar) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.progress_steal_tower_time_down, "id", "progress_steal_tower_time_down")), ProgressBar.class, "com.byted.broadcast.lite");
        this.l = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.h.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        this.m = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.i.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        a();
        t tVar = new t(this.dataCenter);
        this.f = tVar;
        tVar.a((t.a) this);
        this.f4483a.a("data_pk_steal_tower_state", this);
    }

    public void onDestroy() {
        this.f4483a.a(this);
        this.p.a();
        this.f.detachView();
        super.onDestroy();
    }

    private void a() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b bVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.d.b(this.f4483a, this.contentView);
        this.p = bVar;
        this.o = bVar.a(ZeusTransformUtils.mapRes(R.id.tv_steal_tower_result, "id", "tv_steal_tower_result")).a("data_pk_steal_tower_score", new a.b() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKStealTowerWidget$r5-Wu_Y8xQVk6qJPcqkdnDVFwPo
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.d.a.b
            public final void onChanged(View view, Object obj) {
                LinkPKStealTowerWidget.this.a((TextView) view, (Integer) obj);
            }
        }).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TextView textView, Integer num) {
        int length;
        int length2;
        String str;
        int i = this.f4483a.bq.e - this.f4483a.bq.d;
        if (this.f4483a.bq.f4394b) {
            str = String.valueOf(num) + "/" + String.valueOf(i);
            length = 0;
            length2 = String.valueOf(num).length() + 1;
        } else {
            String str2 = String.valueOf(i) + "/" + String.valueOf(num);
            length = String.valueOf(i).length();
            length2 = str2.length();
            str = str2;
        }
        if (this.n == null) {
            this.n = new ForegroundColorSpan(d);
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(this.n, length, length2, 33);
        ((TextView) ZeusTransformUtils.preCheckCast(this.o.b(), TextView.class, "com.byted.broadcast.lite")).setText(spannableString);
    }

    private void c() {
        this.g.setVisibility(8);
        this.k.setVisibility(0);
        this.j.setBackgroundResource(0);
        this.j.setVisibility(0);
        this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_steal_tower_attack, "drawable", "ttlive_ic_steal_tower_attack"));
        this.i.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_steal_tower_defend, "drawable", "ttlive_ic_steal_tower_defend"));
    }

    private void a(final View view, boolean z) {
        if (z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            view.startAnimation(alphaAnimation);
            view.setVisibility(0);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(200L);
        view.startAnimation(alphaAnimation2);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPKStealTowerWidget.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(8);
            }
        });
    }

    private void d() {
        int mapRes;
        int i;
        String str;
        int mapRes2;
        int i2;
        String str2;
        int i3;
        String str3;
        this.k.setVisibility(8);
        this.j.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_pk_steal_tower_time_down, "drawable", "ttlive_bg_live_pk_steal_tower_time_down"));
        a((View) this.o.b(), true);
        a(this.i, true);
        a(this.h, true);
        boolean z = this.f4483a.bq.f4394b;
        this.h.setLayoutParams(z ? this.l : this.m);
        this.i.setLayoutParams(z ? this.m : this.l);
        int i4 = this.f4483a.bq.g;
        if (i4 == 1) {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_first_time, "string", "ttlive_live_interact_steal_tower_first_time");
            if (this.e) {
                i = R.string.ttlive_live_interact_steal_tower_push_anchor_first;
                str = "ttlive_live_interact_steal_tower_push_anchor_first";
            } else {
                i = R.string.ttlive_live_interact_steal_tower_push_audience_first;
                str = "ttlive_live_interact_steal_tower_push_audience_first";
            }
            mapRes2 = ZeusTransformUtils.mapRes(i, "string", str);
        } else if (i4 == 2) {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_second_time, "string", "ttlive_live_interact_steal_tower_second_time");
            if (this.e) {
                i2 = R.string.ttlive_live_interact_steal_tower_push_anchor_second;
                str2 = "ttlive_live_interact_steal_tower_push_anchor_second";
            } else {
                i2 = R.string.ttlive_live_interact_steal_tower_push_audience_second;
                str2 = "ttlive_live_interact_steal_tower_push_audience_second";
            }
            mapRes2 = ZeusTransformUtils.mapRes(i2, "string", str2);
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_third_time, "string", "ttlive_live_interact_steal_tower_third_time");
            if (this.e) {
                i3 = R.string.ttlive_live_interact_steal_tower_push_anchor_third;
                str3 = "ttlive_live_interact_steal_tower_push_anchor_third";
            } else {
                i3 = R.string.ttlive_live_interact_steal_tower_push_audience_third;
                str3 = "ttlive_live_interact_steal_tower_push_audience_third";
            }
            mapRes2 = ZeusTransformUtils.mapRes(i3, "string", str3);
        }
        au.a(mapRes);
        this.f.a(an.a(mapRes2));
    }

    private void e() {
        this.g.setVisibility(0);
        this.j.setVisibility(8);
        if (this.f4483a.bq.f) {
            ((TextView) ZeusTransformUtils.preCheckCast(this.o.b(), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_succeed, "string", "ttlive_live_interact_steal_tower_succeed"));
            this.i.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_steal_tower_defend_failed, "drawable", "ttlive_ic_steal_tower_defend_failed"));
        } else {
            ((TextView) ZeusTransformUtils.preCheckCast(this.o.b(), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_failed, "string", "ttlive_live_interact_steal_tower_failed"));
            this.h.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_steal_tower_attack_failed, "drawable", "ttlive_ic_steal_tower_attack_failed"));
        }
        Observable.timer(this.f4483a.bq.f ? 3000L : PushUIConfigWrapper.dismissTime, TimeUnit.MILLISECONDS).compose(getAutoUnbindTransformer()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkPKStealTowerWidget$OsH44IwJCk48kHbwJtCNriokQw4
            public final void accept(Object obj) {
                LinkPKStealTowerWidget.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$qtMuz1kiTFw0Ar6XJ0oQWRAf9v4
            public final void accept(Object obj) {
                LinkPKStealTowerWidget.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a((View) this.o.b(), false);
        a(this.i, false);
        a(this.h, false);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.t.a
    public void a(int i) {
        this.j.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_about_to_time_down, "string", "ttlive_live_interact_steal_tower_about_to_time_down"), br.a(i)));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.t.a
    public void a(int i, int i2) {
        if (this.k.getMax() != i2) {
            this.k.setMax(i2);
        }
        this.k.setProgress(i);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.t.a
    public void b(int i) {
        this.j.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_steal_tower_time, "string", "ttlive_live_interact_steal_tower_time"), br.a(i)));
    }
}
