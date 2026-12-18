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
import com.luxin.yichuang.adapter.FloatDialogPendantChangeLayersAdapter;
import com.luxin.yichuang.adapter.FloatDialogPendantChangeLayersAdapter2;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.FloatPendantChangeDialogLayersBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.d.j;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerGjTzView extends LinearLayout {
    public List<FloatPendantChangeDialogLayersBean> a;
    public Timer b;
    public Timer c;
    public PendantCustomEntity d;
    public List<FloatPendantChangeDialogLayersBean> e;

    /* renamed from: f, reason: collision with root package name */
    public List<FloatPendantChangeDialogLayersBean> f211f;
    public FloatDialogPendantChangeLayersAdapter g;
    public FloatDialogPendantChangeLayersAdapter2 h;
    public boolean i;

    @BindView(R.id.iv_pendant_switch)
    public ImageView ivPendantSwitch;

    @BindView(R.id.iv_pendant_switch2)
    public ImageView ivPendantSwitch2;

    @BindView(R.id.iv_pendant_voice)
    public ImageView ivPendantVoice;

    @BindView(R.id.iv_pendant_voice2)
    public ImageView ivPendantVoice2;
    public boolean j;

    @BindView(R.id.ll_gj_tier_set)
    public LinearLayout llGjTierSet;

    @BindView(R.id.ll_pendant_move_zoom_new)
    public LinearLayout llPendantMoveZoomNew;

    @BindView(R.id.ll_pendant_move_zoom_old)
    public LinearLayout llPendantMoveZoomOld;

    @BindView(R.id.ll_pendant_voice)
    public LinearLayout llPendantVoice;

    @BindView(R.id.ll_tz_set_tier)
    public LinearLayout llTzSetTier;

    @BindView(R.id.ll_voice_tz)
    public LinearLayout llVoiceTz;

    @BindView(R.id.rv_pendant_change_layers)
    public RecyclerView rvPendantChangeLayers;

    @BindView(R.id.rv_pendant_change_layers2)
    public RecyclerView rvPendantChangeLayers2;

    @BindView(R.id.tkqZoomMoveGestureView)
    public YkqZoomMoveGestureView tkqZoomMoveGestureView;

    @BindView(R.id.tv_gj_show_hide_txt)
    public TextView tvGjShowHideTxt;

    @BindView(R.id.tv_gj_size_txt)
    public TextView tvGjSizeTxt;

    @BindView(R.id.tv_gj_voice_txt)
    public TextView tvGjVoiceTxt;

    @BindView(R.id.tv_new_view)
    public TextView tvNewView;

    @BindView(R.id.tv_old_view)
    public TextView tvOldView;

    @BindView(R.id.tv_pendant_name)
    public TextView tvPendantName;

    @BindView(R.id.tv_pendant_set_bottom)
    public TextView tvPendantSetBottom;

    @BindView(R.id.tv_pendant_set_top)
    public TextView tvPendantSetTop;

    @BindView(R.id.tv_pendant_switch2)
    public TextView tvPendantSwitch2;

    @BindView(R.id.tv_pendant_voice2)
    public TextView tvPendantVoice2;

    @BindView(R.id.tv_tz_rx_bottom)
    public TextView tvTzRxBottom;

    @BindView(R.id.tv_tz_rx_top)
    public TextView tvTzRxTop;

    @BindView(R.id.tv_volume_num)
    public TextView tvVolumeNum;

    @BindView(R.id.tv_volume_num2)
    public TextView tvVolumeNum2;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ View a;

        /* renamed from: com.luxin.yichuang.view.controller.ControllerGjTzView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0132a extends TimerTask {
            public C0132a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                a aVar = a.this;
                ControllerGjTzView.this.h(aVar.a);
            }
        }

        public a(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControllerGjTzView.this.b != null) {
                ControllerGjTzView.this.b.cancel();
                ControllerGjTzView.this.b = null;
            }
            ControllerGjTzView.this.b = new Timer();
            ControllerGjTzView.this.b.schedule(new C0132a(), 0L, 50L);
        }
    }

    public ControllerGjTzView(@NonNull Context context) {
        this(context, null);
    }

    public final void d() {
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

    public void e() {
        this.ivPendantSwitch.setImageResource(R.drawable.sel_controller_pendant_switch_off2);
        this.ivPendantSwitch2.setImageResource(R.drawable.icon_gj_tz_hide);
        this.tvPendantSwitch2.setText("隐藏");
        this.tvPendantSwitch2.setTextColor(Color.parseColor("#FF4545"));
    }

    public final void f(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void g(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void h(View view) {
        switch (view.getId()) {
            case R.id.iv_gj_bottom_move /* 2131362507 */:
            case R.id.ll_pendant_bottom_move /* 2131363278 */:
                f(605);
                return;
            case R.id.iv_gj_left_bottom /* 2131362509 */:
            case R.id.ll_pendant_left_bottom_move /* 2131363284 */:
                f(602);
                return;
            case R.id.iv_gj_left_move /* 2131362510 */:
            case R.id.ll_pendant_left_move /* 2131363285 */:
                f(606);
                return;
            case R.id.iv_gj_left_top /* 2131362511 */:
            case R.id.ll_pendant_left_top_move /* 2131363286 */:
                f(600);
                return;
            case R.id.iv_gj_right_bottom /* 2131362512 */:
            case R.id.ll_pendant_right_bottom_move /* 2131363295 */:
                f(603);
                return;
            case R.id.iv_gj_right_move /* 2131362513 */:
            case R.id.ll_pendant_right_move /* 2131363296 */:
                f(607);
                return;
            case R.id.iv_gj_right_top /* 2131362514 */:
            case R.id.ll_pendant_right_top_move /* 2131363297 */:
                f(601);
                return;
            case R.id.iv_gj_top_move /* 2131362516 */:
            case R.id.ll_pendant_top_move /* 2131363304 */:
                f(604);
                return;
            case R.id.iv_pendant_add_size /* 2131362621 */:
            case R.id.ll_pendant_add_size /* 2131363277 */:
                f(609);
                return;
            case R.id.iv_pendant_sub_size /* 2131362634 */:
            case R.id.ll_pendant_sub_size /* 2131363302 */:
                f(610);
                return;
            default:
                return;
        }
    }

    public final void i(View view, MotionEvent motionEvent) {
        view.getId();
    }

    public void j(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity, int i) {
        this.d = pendantCustomEntity;
        setPendantStatus();
        if (list != null) {
            this.a.clear();
            this.a.addAll(list);
            this.rvPendantChangeLayers.setVisibility(0);
            this.rvPendantChangeLayers2.setVisibility(0);
            this.tvPendantSetTop.setVisibility(0);
            this.tvPendantSetBottom.setVisibility(0);
            this.e.clear();
            this.e.addAll(list);
            this.f211f.clear();
            this.f211f.addAll(list);
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean = null;
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 = null;
            for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean3 : this.f211f) {
                if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "G")) {
                    floatPendantChangeDialogLayersBean = floatPendantChangeDialogLayersBean3;
                }
                if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "H")) {
                    floatPendantChangeDialogLayersBean2 = floatPendantChangeDialogLayersBean3;
                }
            }
            if (floatPendantChangeDialogLayersBean != null) {
                this.f211f.remove(floatPendantChangeDialogLayersBean);
            }
            if (floatPendantChangeDialogLayersBean2 != null) {
                this.f211f.remove(floatPendantChangeDialogLayersBean2);
            }
            this.g.notifyDataSetChanged();
            this.h.notifyDataSetChanged();
            this.rvPendantChangeLayers.scrollToPosition(i);
            this.rvPendantChangeLayers2.scrollToPosition(i);
            return;
        }
        this.rvPendantChangeLayers.setVisibility(8);
        this.rvPendantChangeLayers2.setVisibility(8);
        this.tvPendantSetTop.setVisibility(8);
        this.tvPendantSetBottom.setVisibility(8);
    }

    public void k(PendantCustomEntity pendantCustomEntity) {
        this.d = pendantCustomEntity;
        setPendantStatus();
    }

    @OnClick({R.id.tv_old_view, R.id.tv_new_view, R.id.tv_pendant_set_top, R.id.tv_pendant_set_bottom, R.id.ll_pendant_qp, R.id.iv_pendant_switch, R.id.iv_pendant_voice, R.id.iv_pendant_sub_voice, R.id.iv_pendant_add_voice, R.id.tv_btn_pendant_change_save, R.id.tv_btn_pendant_change_close, R.id.tv_pendant_set_top2, R.id.tv_pendant_set_bottom2, R.id.ll_pendant_qp2, R.id.ll_pendant_switch, R.id.ll_pendant_voice_switch, R.id.fl_pendant_sub_voice, R.id.fl_pendant_add_voice, R.id.tv_btn_pendant_change_save2, R.id.tv_btn_pendant_change_close2, R.id.tv_tz_rx_top, R.id.tv_tz_rx_bottom})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        String str = "";
        switch (view.getId()) {
            case R.id.fl_pendant_add_voice /* 2131362228 */:
            case R.id.iv_pendant_add_voice /* 2131362622 */:
                PendantCustomEntity pendantCustomEntity = this.d;
                if (pendantCustomEntity != null) {
                    if (pendantCustomEntity.getVoiceNum().intValue() >= 100) {
                        this.d.setVoiceNum(100);
                        c.c().l(new j("当前已是最大音量"));
                        return;
                    } else {
                        f(618);
                        setPendantStatus();
                        return;
                    }
                }
                return;
            case R.id.fl_pendant_sub_voice /* 2131362231 */:
            case R.id.iv_pendant_sub_voice /* 2131362635 */:
                PendantCustomEntity pendantCustomEntity2 = this.d;
                if (pendantCustomEntity2 != null) {
                    if (pendantCustomEntity2.getVoiceNum().intValue() <= 0) {
                        this.d.setVoiceNum(0);
                        c.c().l(new j("当前已是最小音量"));
                        return;
                    } else {
                        f(619);
                        setPendantStatus();
                        return;
                    }
                }
                return;
            case R.id.iv_pendant_switch /* 2131362636 */:
            case R.id.ll_pendant_switch /* 2131363303 */:
                if (this.d != null) {
                    if (this.i) {
                        g(5 + glide.a(this.d));
                        PendantCustomEntity pendantCustomEntity3 = this.d;
                        pendantCustomEntity3.setSel(pendantCustomEntity3.isSel() ^ true);
                        return;
                    }
                    g("Z15" + this.d.getTier());
                    return;
                }
                return;
            case R.id.iv_pendant_voice /* 2131362640 */:
            case R.id.ll_pendant_voice_switch /* 2131363307 */:
                PendantCustomEntity pendantCustomEntity4 = this.d;
                if (pendantCustomEntity4 != null) {
                    pendantCustomEntity4.setIsOpenVoice(!pendantCustomEntity4.getIsOpenVoice());
                    f(620);
                    setPendantStatus();
                    return;
                }
                return;
            case R.id.ll_pendant_qp /* 2131363293 */:
            case R.id.ll_pendant_qp2 /* 2131363294 */:
                if (this.d != null) {
                    f(623);
                    setPendantStatus();
                    return;
                }
                return;
            case R.id.tv_btn_pendant_change_close /* 2131364492 */:
            case R.id.tv_btn_pendant_change_close2 /* 2131364493 */:
                n.W().V().m();
                return;
            case R.id.tv_btn_pendant_change_save /* 2131364494 */:
            case R.id.tv_btn_pendant_change_save2 /* 2131364495 */:
                f(622);
                if (this.i) {
                    c.c().l(new j("贴纸状态保存成功"));
                } else {
                    c.c().l(new j("挂件状态保存成功"));
                }
                n.W().V().m();
                return;
            case R.id.tv_new_view /* 2131365060 */:
                this.llPendantMoveZoomOld.setVisibility(8);
                this.llPendantMoveZoomNew.setVisibility(0);
                this.tvOldView.setBackgroundResource(0);
                this.tvNewView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                i.k("ykq_rx_old_new_view_type_gj", 0);
                return;
            case R.id.tv_old_view /* 2131365097 */:
                this.llPendantMoveZoomOld.setVisibility(0);
                this.llPendantMoveZoomNew.setVisibility(8);
                this.tvOldView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.tvNewView.setBackgroundResource(0);
                i.k("ykq_rx_old_new_view_type_gj", 1);
                return;
            case R.id.tv_pendant_set_bottom /* 2131365159 */:
            case R.id.tv_pendant_set_bottom2 /* 2131365160 */:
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
            case R.id.tv_pendant_set_top /* 2131365161 */:
            case R.id.tv_pendant_set_top2 /* 2131365162 */:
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
            case R.id.tv_tz_rx_bottom /* 2131365560 */:
                f(625);
                return;
            case R.id.tv_tz_rx_top /* 2131365561 */:
                f(624);
                return;
            default:
                return;
        }
    }

    @OnTouch({R.id.ll_pendant_left_top_move, R.id.ll_pendant_right_move, R.id.ll_pendant_left_move, R.id.ll_pendant_bottom_move, R.id.ll_pendant_top_move, R.id.ll_pendant_right_bottom_move, R.id.ll_pendant_left_bottom_move, R.id.ll_pendant_right_top_move, R.id.iv_pendant_add_size, R.id.iv_pendant_sub_size, R.id.iv_gj_left_top, R.id.iv_gj_right_top, R.id.iv_gj_left_bottom, R.id.iv_gj_right_bottom, R.id.iv_gj_top_move, R.id.iv_gj_bottom_move, R.id.iv_gj_left_move, R.id.iv_gj_right_move, R.id.ll_pendant_add_size, R.id.ll_pendant_sub_size})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            i(view, motionEvent);
            d();
            Timer timer = new Timer();
            this.c = timer;
            timer.schedule(new a(view), 200L);
            h(view);
        } else if (action == 1 || action == 3) {
            i(view, motionEvent);
            d();
        }
        return true;
    }

    public void setDialogLayersPendantChangeData(List<FloatPendantChangeDialogLayersBean> list, PendantCustomEntity pendantCustomEntity) {
        this.a.clear();
        this.a.addAll(list);
        this.d = pendantCustomEntity;
        setPendantStatus();
        this.e.clear();
        this.e.addAll(list);
        this.f211f.clear();
        this.f211f.addAll(list);
        FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean = null;
        FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 = null;
        for (FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean3 : this.f211f) {
            if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "G")) {
                floatPendantChangeDialogLayersBean = floatPendantChangeDialogLayersBean3;
            }
            if (TextUtils.equals(floatPendantChangeDialogLayersBean3.getLayers(), "H")) {
                floatPendantChangeDialogLayersBean2 = floatPendantChangeDialogLayersBean3;
            }
        }
        if (floatPendantChangeDialogLayersBean != null) {
            this.f211f.remove(floatPendantChangeDialogLayersBean);
        }
        if (floatPendantChangeDialogLayersBean2 != null) {
            this.f211f.remove(floatPendantChangeDialogLayersBean2);
        }
        this.g.notifyDataSetChanged();
        this.h.notifyDataSetChanged();
    }

    public void setPendantStatus() {
        PendantCustomEntity pendantCustomEntity = this.d;
        if (pendantCustomEntity != null) {
            this.tkqZoomMoveGestureView.setTier(pendantCustomEntity.getTier());
            boolean equals = TextUtils.equals(this.d.getTier(), "T1");
            this.i = equals;
            if (equals) {
                this.tvGjShowHideTxt.setText("贴纸\n显示\n隐藏");
                this.tvGjSizeTxt.setText("贴纸\n大小");
                this.tvGjVoiceTxt.setText("贴纸\n声音");
                this.llGjTierSet.setVisibility(8);
                this.llTzSetTier.setVisibility(0);
                this.j = true;
            } else {
                this.tvGjShowHideTxt.setText("挂件\n显示\n隐藏");
                this.tvGjSizeTxt.setText("挂件\n大小");
                this.tvGjVoiceTxt.setText("挂件\n声音");
                this.llGjTierSet.setVisibility(0);
                this.llTzSetTier.setVisibility(8);
            }
            this.tvPendantName.setText("当前选中：\n" + this.d.getPendantName());
            if (this.d.isSel() && this.j) {
                this.ivPendantSwitch.setImageResource(R.drawable.sel_controller_pendant_switch_on2);
                this.ivPendantSwitch2.setImageResource(R.drawable.icon_gj_tz_show);
                this.tvPendantSwitch2.setText("显示中");
                this.tvPendantSwitch2.setTextColor(Color.parseColor("#FFFFFF"));
            } else {
                this.ivPendantSwitch.setImageResource(R.drawable.sel_controller_pendant_switch_off2);
                this.ivPendantSwitch2.setImageResource(R.drawable.icon_gj_tz_hide);
                this.tvPendantSwitch2.setText("隐藏中");
                this.tvPendantSwitch2.setTextColor(Color.parseColor("#FF4545"));
            }
            if (this.d.getIsOpenVoice()) {
                this.ivPendantVoice.setImageResource(R.drawable.sel_controller_pendant_switch_on2);
                this.ivPendantVoice2.setImageResource(R.drawable.icon_gj_tz_voice_open);
                this.tvPendantVoice2.setText("声音");
                this.tvPendantVoice2.setTextColor(Color.parseColor("#FFFFFF"));
            } else {
                this.ivPendantVoice.setImageResource(R.drawable.sel_controller_pendant_switch_off2);
                this.ivPendantVoice2.setImageResource(R.drawable.icon_gj_tz_voice_close);
                this.tvPendantVoice2.setText("静音");
                this.tvPendantVoice2.setTextColor(Color.parseColor("#FF4545"));
            }
            boolean v = e.v(this.d.getPendantBgPath());
            this.llPendantVoice.setVisibility(v ? 0 : 8);
            this.llVoiceTz.setVisibility(v ? 0 : 8);
            if (v) {
                this.d.isPlay();
                glide.w_.a.m.a.b("aaat", "selPendantCustomEntity.getVoiceNum():" + this.d.getVoiceNum());
                this.tvVolumeNum.setText(this.d.getVoiceNum() + "");
                this.tvVolumeNum2.setText(this.d.getVoiceNum() + "");
            }
        }
    }

    public void setShowGjLayer(boolean z) {
        this.j = z;
        PendantCustomEntity pendantCustomEntity = this.d;
        if (pendantCustomEntity == null) {
            return;
        }
        if (pendantCustomEntity.isSel() && z) {
            this.ivPendantSwitch.setImageResource(R.drawable.sel_controller_pendant_switch_on2);
            this.ivPendantSwitch2.setImageResource(R.drawable.icon_gj_tz_show);
            this.tvPendantSwitch2.setText("显示中");
            this.tvPendantSwitch2.setTextColor(Color.parseColor("#FFFFFF"));
            return;
        }
        this.ivPendantSwitch.setImageResource(R.drawable.sel_controller_pendant_switch_off2);
        this.ivPendantSwitch2.setImageResource(R.drawable.icon_gj_tz_hide);
        this.tvPendantSwitch2.setText("隐藏中");
        this.tvPendantSwitch2.setTextColor(Color.parseColor("#FF4545"));
    }

    public void setTzShowRxTopOrBottom(int i) {
        if (i == 0) {
            this.tvTzRxTop.setBackgroundResource(R.drawable.shape_349efd_r4);
            this.tvTzRxBottom.setBackgroundResource(R.drawable.shape_6c6783_r4);
        } else {
            if (i != 1) {
                return;
            }
            this.tvTzRxTop.setBackgroundResource(R.drawable.shape_6c6783_r4);
            this.tvTzRxBottom.setBackgroundResource(R.drawable.shape_349efd_r4);
        }
    }

    public ControllerGjTzView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerGjTzView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_gj_tz, (ViewGroup) this, true));
        if (i.d("ykq_rx_old_new_view_type_gj", 0) == 0) {
            this.tvOldView.setBackgroundResource(0);
            this.tvNewView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
            this.llPendantMoveZoomOld.setVisibility(8);
            this.llPendantMoveZoomNew.setVisibility(0);
        } else {
            this.tvOldView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
            this.tvNewView.setBackgroundResource(0);
            this.llPendantMoveZoomOld.setVisibility(0);
            this.llPendantMoveZoomNew.setVisibility(8);
        }
        this.tkqZoomMoveGestureView.setSetRx(true);
        this.e = new ArrayList();
        this.rvPendantChangeLayers.setLayoutManager(new LinearLayoutManager(context));
        FloatDialogPendantChangeLayersAdapter floatDialogPendantChangeLayersAdapter = new FloatDialogPendantChangeLayersAdapter(this.e, context);
        this.g = floatDialogPendantChangeLayersAdapter;
        this.rvPendantChangeLayers.setAdapter(floatDialogPendantChangeLayersAdapter);
        this.f211f = new ArrayList();
        this.rvPendantChangeLayers2.setLayoutManager(new LinearLayoutManager(context));
        FloatDialogPendantChangeLayersAdapter2 floatDialogPendantChangeLayersAdapter2 = new FloatDialogPendantChangeLayersAdapter2(this.f211f, context);
        this.h = floatDialogPendantChangeLayersAdapter2;
        this.rvPendantChangeLayers2.setAdapter(floatDialogPendantChangeLayersAdapter2);
    }
}
