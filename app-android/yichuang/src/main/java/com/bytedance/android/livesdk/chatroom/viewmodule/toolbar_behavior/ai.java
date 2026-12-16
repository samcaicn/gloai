package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.eq;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.RecreationItem;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: ToolbarTurnTableBehaviorV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ai extends ac {
    private View h;
    private TextView i;
    private eq j;
    private Disposable k;

    public ai(RecreationItem recreationItem) {
        super(recreationItem);
    }

    public void a(eq eqVar) {
        this.j = eqVar;
        i();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        super.a(view, aVar);
        j();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void a() {
        super.a();
        g();
    }

    private void g() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_turn_table_burst, "layout", "ttlive_view_turn_table_burst"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(this.a, RelativeLayout.class)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(8, ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
            ((RelativeLayout) ZeusTransformUtils.preCheckCast(this.a, RelativeLayout.class, "com.byted.broadcast.lite")).addView(inflate, layoutParams);
            this.h = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.burst_container, "id", "burst_container"));
            this.i = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.burst_value, "id", "burst_value")), TextView.class, "com.byted.broadcast.lite");
            UIUtils.setViewVisibility(this.h, 8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void b() {
        if (h()) {
            i();
        } else {
            a(this.g.getIconUrl());
        }
    }

    private boolean h() {
        eq eqVar = this.j;
        return (eqVar == null || eqVar.c() == null || this.j.c().getUrls() == null || this.j.c().getUrls().isEmpty() || this.j.a() <= 0) ? false : true;
    }

    private void i() {
        if (h() && this.a != null && f()) {
            a(this.j.c());
            this.i.setText(r.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_turn_table_burst_multiple, "string", "ttlive_turn_table_burst_multiple")), new Object[]{String.valueOf(this.j.b())}));
            UIUtils.setViewVisibility(this.h, 0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.h, "scaleX", 0.0f, 1.0f).setDuration(480L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.b, "scaleX", 0.0f, 1.0f, 0.64f, 1.0f, 0.64f, 1.0f).setDuration(2400L);
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.b, "scaleY", 0.0f, 1.0f, 0.64f, 1.0f, 0.64f, 1.0f).setDuration(2400L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(duration, duration2, duration3);
            animatorSet.start();
            Disposable disposable = this.k;
            if (disposable != null && !disposable.isDisposed()) {
                this.k.dispose();
            }
            this.k = Observable.timer(this.j.a(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$ai$f5LOsGbBInjJOS1XBjhDuQDh980
                public final void accept(Object obj) {
                    ai.this.a((Long) obj);
                }
            }, j.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a(this.g.getIconUrl());
        UIUtils.setViewVisibility(this.h, 8);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, android.view.View.OnClickListener
    public void onClick(View view) {
        if (TTLiveSDKContext.getHostService().g().a(h.g)) {
            return;
        }
        super.onClick(view);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void c() {
        c("livesdk_turntable_icon_click");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        super.b(view, aVar);
        Disposable disposable = this.k;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.k.dispose();
    }

    private void j() {
        c("livesdk_turntable_icon_show");
    }

    private void c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "click");
        boolean h = h();
        String str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        hashMap.put("is_bonus", h ? String.valueOf(this.j.d()) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (h()) {
            str2 = String.valueOf(this.j.b());
        }
        hashMap.put("bonus_probability", str2);
        com.bytedance.android.livesdk.u.h.a().a(str, hashMap, new Object[]{Room.class, s.class});
    }
}
