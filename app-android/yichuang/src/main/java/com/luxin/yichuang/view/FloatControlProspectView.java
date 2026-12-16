package com.luxin.yichuang.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.MainActivity;
import f.r.a.m.d;
import f.r.a.p.e0;
import f.w.a.b.c;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatControlProspectView extends FrameLayout {
    public Timer a;
    public Timer b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ View a;

        /* renamed from: com.luxin.yichuang.view.FloatControlProspectView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0130a extends TimerTask {
            public C0130a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                a aVar = a.this;
                FloatControlProspectView.this.f(aVar.a);
                f.w.a.m.a.c("ACTION_DOWN_timer.run");
            }
        }

        public a(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FloatControlProspectView.this.a = new Timer();
            FloatControlProspectView.this.a.schedule(new C0130a(), 0L, 50L);
        }
    }

    public FloatControlProspectView(@NonNull Context context) {
        super(context);
    }

    public final void d() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_control_prospect_view, (ViewGroup) this, true));
    }

    public final void e(int i) {
        f.w.a.m.a.c("sendMessage:" + i);
        d.e().l(i);
    }

    public final void f(View view) {
        int id = view.getId();
        if (id == 2131363126) {
            e(103);
        } else {
            if (id != 2131363128) {
                return;
            }
            e(102);
        }
    }

    public final void g(View view, MotionEvent motionEvent) {
        switch (view.getId()) {
            case R.id.ll_fore_down /* 2131363126 */:
                getRootView().findViewById(R.id.iv_fore_botton).setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_fore_up /* 2131363128 */:
                getRootView().findViewById(R.id.iv_fore_up).setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_next_scene /* 2131363250 */:
                getRootView().findViewById(R.id.iv_fore_right).setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_pre_scene /* 2131363338 */:
                getRootView().findViewById(R.id.iv_fore_left).setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            default:
                return;
        }
    }

    @OnClick({R.id.ll_fore_up, R.id.ll_fore_down, R.id.ll_pre_scene, R.id.ll_next_scene, R.id.ll_fore_switch, R.id.iv_prospect_volume_switch, R.id.iv_prospect_volume_add, R.id.iv_prospect_volume_sub})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_prospect_volume_add /* 2131362670 */:
                e(223);
                return;
            case R.id.iv_prospect_volume_sub /* 2131362671 */:
                e(224);
                return;
            case R.id.iv_prospect_volume_switch /* 2131362672 */:
                e(225);
                return;
            case R.id.ll_fore_down /* 2131363126 */:
                e(103);
                return;
            case R.id.ll_fore_switch /* 2131363127 */:
                e(111);
                return;
            case R.id.ll_fore_up /* 2131363128 */:
                e(102);
                return;
            case R.id.ll_next_scene /* 2131363250 */:
                e(105);
                return;
            case R.id.ll_pre_scene /* 2131363338 */:
                e(104);
                return;
            default:
                return;
        }
    }

    @OnTouch({R.id.ll_fore_up, R.id.ll_fore_down, R.id.ll_pre_scene, R.id.ll_next_scene})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            g(view, motionEvent);
            Timer timer = this.b;
            if (timer != null) {
                timer.cancel();
                this.b = null;
            }
            Timer timer2 = this.a;
            if (timer2 == null) {
                return false;
            }
            timer2.cancel();
            this.a = null;
            f.w.a.m.a.c("ACTION_UP_timer.cancel(),timer = null");
            return false;
        }
        e0.a(view.getContext(), 90);
        g(view, motionEvent);
        f.w.a.m.a.c("ACTION_DOWN");
        Timer timer3 = this.a;
        if (timer3 != null) {
            timer3.cancel();
            this.a = null;
            f.w.a.m.a.c("ACTION_DOWN_timer.cancel(),timer = null");
        }
        Timer timer4 = this.b;
        if (timer4 != null) {
            timer4.cancel();
            this.b = null;
        }
        Timer timer5 = new Timer();
        this.b = timer5;
        timer5.schedule(new a(view), 200L);
        f(view);
        return false;
    }

    public FloatControlProspectView() {
        super(c.i().h(MainActivity.class));
        d();
    }
}
