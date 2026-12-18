package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatDialogPendantChangeLayersAdapter2;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.FloatPendantChangeDialogLayersBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.view.controller.YkqZoomMoveGestureView;
import glide.r_.a.d.j;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerDjwTzView extends LinearLayout {
    public final List<FloatPendantChangeDialogLayersBean> a;
    public Timer b;
    public Timer c;
    public final List<FloatPendantChangeDialogLayersBean> d;
    public final FloatDialogPendantChangeLayersAdapter2 e;

    /* renamed from: f, reason: collision with root package name */
    public int f207f;
    public boolean g;

    @BindView(R.id.iv_switch2)
    public ImageView ivSwitch2;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;

    @BindView(R.id.rl_tip)
    public RelativeLayout rlTip;

    @BindView(R.id.rv_change_layers2)
    public RecyclerView rvChangeLayers2;

    @BindView(R.id.tkqZoomMoveGestureView)
    public YkqZoomMoveGestureView tkqZoomMoveGestureView;

    @BindView(R.id.tv_djw_tier_name)
    public TextView tvDjwTierName;

    @BindView(R.id.tv_switch2)
    public TextView tvSwitch2;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements YkqZoomMoveGestureView.c {
        public a() {
        }

        @Override // com.luxin.yichuang.view.controller.YkqZoomMoveGestureView.c
        public void a() {
            ControllerDjwTzView.this.g = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RadioGroup.OnCheckedChangeListener {
        public b() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                int i2 = 1;
                ControllerDjwTzView.this.g = true;
                switch (i) {
                    case R.id.rb_kh /* 2131363730 */:
                        i2 = 2;
                        ControllerDjwTzView.this.h(914);
                        break;
                    case R.id.rb_kl /* 2131363732 */:
                        ControllerDjwTzView.this.h(912);
                        i2 = 0;
                        break;
                    case R.id.rb_klan /* 2131363734 */:
                        ControllerDjwTzView.this.h(913);
                        break;
                    case R.id.rb_kt_off /* 2131363743 */:
                        i2 = 3;
                        ControllerDjwTzView.this.h(915);
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                ControllerDjwTzView.this.i("Z13" + i2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c cVar = c.this;
                ControllerDjwTzView.this.j(cVar.a);
            }
        }

        public c(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControllerDjwTzView.this.b != null) {
                ControllerDjwTzView.this.b.cancel();
                ControllerDjwTzView.this.b = null;
            }
            ControllerDjwTzView.this.b = new Timer();
            ControllerDjwTzView.this.b.schedule(new a(), 0L, 50L);
        }
    }

    public ControllerDjwTzView(@NonNull Context context) {
        this(context, null);
    }

    public final void g() {
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
        Timer timer2 = this.c;
        if (timer2 != null) {
            timer2.cancel();
            this.c = null;
        }
    }

    public final void h(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void i(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void j(View view) {
        this.g = true;
        switch (view.getId()) {
            case R.id.iv_bottom_move /* 2131362380 */:
                h(903);
                return;
            case R.id.iv_left_bottom /* 2131362570 */:
                h(932);
                return;
            case R.id.iv_left_move /* 2131362572 */:
                h(904);
                return;
            case R.id.iv_left_top /* 2131362573 */:
                h(930);
                return;
            case R.id.iv_right_bottom /* 2131362692 */:
                h(933);
                return;
            case R.id.iv_right_move /* 2131362693 */:
                h(905);
                return;
            case R.id.iv_right_top /* 2131362694 */:
                h(931);
                return;
            case R.id.iv_top_move /* 2131362843 */:
                h(902);
                return;
            case R.id.ll_add_size /* 2131362947 */:
                h(900);
                return;
            case R.id.ll_sub_size /* 2131363465 */:
                h(901);
                return;
            default:
                return;
        }
    }

    public final void k(View view, MotionEvent motionEvent) {
        view.getId();
    }

    public void l(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity, int i) {
        if (list != null) {
            this.a.clear();
            this.a.addAll(list);
            this.rvChangeLayers2.setVisibility(0);
            this.d.clear();
            this.d.addAll(list);
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean = null;
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 = null;
            for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean3 : this.d) {
                if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "G")) {
                    floatPendantChangeDialogLayersBean = floatPendantChangeDialogLayersBean3;
                }
                if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "H")) {
                    floatPendantChangeDialogLayersBean2 = floatPendantChangeDialogLayersBean3;
                }
            }
            if (floatPendantChangeDialogLayersBean != null) {
                this.d.remove(floatPendantChangeDialogLayersBean);
            }
            if (floatPendantChangeDialogLayersBean2 != null) {
                this.d.remove(floatPendantChangeDialogLayersBean2);
            }
            this.e.notifyDataSetChanged();
            this.rvChangeLayers2.scrollToPosition(i);
            return;
        }
        this.rvChangeLayers2.setVisibility(8);
    }

    @OnClick({R.id.tv_dk_djw, R.id.tv_set_top2, R.id.tv_set_bottom2, R.id.ll_init_position, R.id.ll_qp2, R.id.ll_switch, R.id.tv_btn_change_save2, R.id.tv_btn_change_close2, R.id.tv_tip_cancel, R.id.tv_tip_affirm})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        String str = "";
        switch (view.getId()) {
            case R.id.ll_init_position /* 2131363174 */:
                this.g = true;
                i("Z139");
                return;
            case R.id.ll_qp2 /* 2131363353 */:
                this.g = true;
                h(906);
                return;
            case R.id.ll_switch /* 2131363467 */:
                this.g = true;
                if (this.f207f == 500) {
                    h(502);
                    i("Z136");
                    return;
                } else {
                    h(500);
                    i("Z135");
                    return;
                }
            case R.id.tv_btn_change_close2 /* 2131364428 */:
                if (this.g) {
                    this.rlTip.setVisibility(0);
                    return;
                } else {
                    n.W().V().m();
                    return;
                }
            case R.id.tv_btn_change_save2 /* 2131364434 */:
                this.g = false;
                i("Z138");
                q.a.a.c.c().l(new j("保存成功"));
                n.W().V().m();
                return;
            case R.id.tv_dk_djw /* 2131364735 */:
                h(521);
                return;
            case R.id.tv_set_bottom2 /* 2131365341 */:
                ArrayList arrayList = new ArrayList();
                for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean : this.a) {
                    if ("PABCUVWD".contains(floatPendantChangeDialogLayersBean.getLayers())) {
                        arrayList.add(floatPendantChangeDialogLayersBean.getLayers());
                    }
                    if (floatPendantChangeDialogLayersBean.isSel) {
                        str = floatPendantChangeDialogLayersBean.getLayers();
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                n.W().K0(arrayList, str, false);
                return;
            case R.id.tv_set_top2 /* 2131365351 */:
                ArrayList arrayList2 = new ArrayList();
                for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 : this.a) {
                    if ("PABCUVWD".contains(floatPendantChangeDialogLayersBean2.getLayers())) {
                        arrayList2.add(floatPendantChangeDialogLayersBean2.getLayers());
                    }
                    if (floatPendantChangeDialogLayersBean2.isSel) {
                        str = floatPendantChangeDialogLayersBean2.getLayers();
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                n.W().K0(arrayList2, str, true);
                return;
            case R.id.tv_tip_affirm /* 2131365526 */:
                i("Z138");
                q.a.a.c.c().l(new j("保存成功"));
                this.g = false;
                this.rlTip.setVisibility(8);
                n.W().V().m();
                return;
            case R.id.tv_tip_cancel /* 2131365527 */:
                this.rlTip.setVisibility(8);
                n.W().V().m();
                i("Z137");
                this.g = false;
                return;
            default:
                return;
        }
    }

    @OnTouch({R.id.iv_left_top, R.id.iv_right_top, R.id.iv_left_bottom, R.id.iv_right_bottom, R.id.iv_top_move, R.id.iv_bottom_move, R.id.iv_left_move, R.id.iv_right_move, R.id.ll_add_size, R.id.ll_sub_size})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            k(view, motionEvent);
            g();
            Timer timer = new Timer();
            this.c = timer;
            timer.schedule(new c(view), 200L);
            j(view);
        } else if (action == 1 || action == 3) {
            k(view, motionEvent);
            g();
        }
        return true;
    }

    public void setDialogLayersPendantChangeData(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity) {
        this.a.clear();
        this.a.addAll(list);
        this.d.clear();
        this.d.addAll(list);
        FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean = null;
        FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 = null;
        for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean3 : this.d) {
            if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "G")) {
                floatPendantChangeDialogLayersBean = floatPendantChangeDialogLayersBean3;
            }
            if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "H")) {
                floatPendantChangeDialogLayersBean2 = floatPendantChangeDialogLayersBean3;
            }
        }
        if (floatPendantChangeDialogLayersBean != null) {
            this.d.remove(floatPendantChangeDialogLayersBean);
        }
        if (floatPendantChangeDialogLayersBean2 != null) {
            this.d.remove(floatPendantChangeDialogLayersBean2);
        }
        this.e.notifyDataSetChanged();
    }

    public void setDjwKtMode(int i) {
        glide.w_.a.m.a.b("aaxx", "djwKtMode:" + i);
        if (i == 0) {
            this.rgKtSel.check(R.id.rb_kl);
            return;
        }
        if (i == 1) {
            this.rgKtSel.check(R.id.rb_klan);
            return;
        }
        if (i == 2) {
            this.rgKtSel.check(R.id.rb_kh);
        } else if (i == 3) {
            this.rgKtSel.check(R.id.rb_kt_off);
        } else {
            if (i != 4) {
                return;
            }
            this.rgKtSel.check(0);
        }
    }

    public void setDjwMode(int i) {
        this.f207f = i;
        if (i == 500) {
            this.ivSwitch2.setImageResource(R.drawable.icon_djw_item_hide);
            this.tvSwitch2.setTextColor(Color.parseColor("#FF4545"));
            this.tvSwitch2.setText("隐藏中");
        } else {
            this.ivSwitch2.setImageResource(R.drawable.icon_djw_item_show);
            this.tvSwitch2.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvSwitch2.setText("显示中");
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.tvDjwTierName.setText(d0.a("D") + "-多机位投屏设置");
        }
    }

    public ControllerDjwTzView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerDjwTzView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_djw_tz, (ViewGroup) this, true));
        this.tkqZoomMoveGestureView.setSetRx(true);
        this.tkqZoomMoveGestureView.setTier("D");
        this.tkqZoomMoveGestureView.setOnZoomOrMoveListener(new a());
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.rvChangeLayers2.setLayoutManager(new LinearLayoutManager(context));
        FloatDialogPendantChangeLayersAdapter2 floatDialogPendantChangeLayersAdapter2 = new FloatDialogPendantChangeLayersAdapter2(arrayList, context);
        this.e = floatDialogPendantChangeLayersAdapter2;
        this.rvChangeLayers2.setAdapter(floatDialogPendantChangeLayersAdapter2);
        this.rlTip.setVisibility(8);
        this.rgKtSel.setOnCheckedChangeListener(new b());
    }
}
