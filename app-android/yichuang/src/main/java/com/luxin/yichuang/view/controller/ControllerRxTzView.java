package com.luxin.yichuang.view.controller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.event.ControlThemeInfoEvent;
import com.luxin.yichuang.service.ControllerService;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import glide.w_.a.m.i;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerRxTzView extends LinearLayout implements View.OnTouchListener {
    public Timer a;
    public Timer b;
    public int c;
    public boolean d;
    public int e;

    @BindView(R.id.fl_portrait_add)
    public FrameLayout flPortraitAdd;

    @BindView(R.id.fl_portrait_sub)
    public FrameLayout flPortraitSub;

    @BindView(R.id.iv_btn_bg_sound_change2)
    public ImageView ivBtnBgSoundChange2;

    @BindView(R.id.iv_btn_bg_sound_change3)
    public ImageView ivBtnBgSoundChange3;

    @BindView(R.id.iv_btn_green_live2)
    public ImageView ivBtnGreenLive2;

    @BindView(R.id.iv_btn_rx_reset2)
    public ImageView ivBtnRxReset2;

    @BindView(R.id.iv_btn_rx_switch4)
    public ImageView ivBtnRxSwitch4;

    @BindView(R.id.iv_portrait_bottom)
    public ImageView ivPortraitBottom;

    @BindView(R.id.iv_portrait_left)
    public ImageView ivPortraitLeft;

    @BindView(R.id.iv_portrait_right)
    public ImageView ivPortraitRight;

    @BindView(R.id.iv_portrait_switch)
    public ImageView ivPortraitSwitch;

    @BindView(R.id.iv_portrait_top)
    public ImageView ivPortraitTop;

    @BindView(R.id.iv_quick_actions2)
    public ImageView ivQuickActions2;

    @BindView(R.id.iv_rx_bottom_move)
    public ImageView ivRxBottomMove;

    @BindView(R.id.iv_rx_left_bottom)
    public ImageView ivRxLeftBottom;

    @BindView(R.id.iv_rx_left_move)
    public ImageView ivRxLeftMove;

    @BindView(R.id.iv_rx_left_top)
    public ImageView ivRxLeftTop;

    @BindView(R.id.iv_rx_right_bottom)
    public ImageView ivRxRightBottom;

    @BindView(R.id.iv_rx_right_move)
    public ImageView ivRxRightMove;

    @BindView(R.id.iv_rx_right_top)
    public ImageView ivRxRightTop;

    @BindView(R.id.iv_rx_top_move)
    public ImageView ivRxTopMove;

    @BindView(R.id.ll_btn_bg_sound_change2)
    public LinearLayout llBtnBgSoundChange2;

    @BindView(R.id.ll_btn_bg_sound_change3)
    public LinearLayout llBtnBgSoundChange3;

    @BindView(R.id.ll_btn_rx_fd)
    public LinearLayout llBtnRxFd;

    @BindView(R.id.ll_btn_rx_sx)
    public LinearLayout llBtnRxSx;

    @BindView(R.id.ll_del_rx_wz1)
    public LinearLayout llDelRxWz1;

    @BindView(R.id.ll_del_rx_wz2)
    public LinearLayout llDelRxWz2;

    @BindView(R.id.ll_go_rx_wz1)
    public LinearLayout llGoRxWz1;

    @BindView(R.id.ll_go_rx_wz2)
    public LinearLayout llGoRxWz2;

    @BindView(R.id.ll_portrait_bottom_move)
    public LinearLayout llPortraitBottomMove;

    @BindView(R.id.ll_portrait_change_container)
    public LinearLayout llPortraitChangeContainer;

    @BindView(R.id.ll_portrait_help)
    public LinearLayout llPortraitHelp;

    @BindView(R.id.ll_portrait_left_bottom_move)
    public LinearLayout llPortraitLeftBottomMove;

    @BindView(R.id.ll_portrait_left_move)
    public LinearLayout llPortraitLeftMove;

    @BindView(R.id.ll_portrait_left_top_move)
    public LinearLayout llPortraitLeftTopMove;

    @BindView(R.id.ll_portrait_new)
    public LinearLayout llPortraitNew;

    @BindView(R.id.ll_portrait_old)
    public LinearLayout llPortraitOld;

    @BindView(R.id.ll_portrait_right_bottom_move)
    public LinearLayout llPortraitRightBottomMove;

    @BindView(R.id.ll_portrait_right_move)
    public LinearLayout llPortraitRightMove;

    @BindView(R.id.ll_portrait_right_top_move)
    public LinearLayout llPortraitRightTopMove;

    @BindView(R.id.ll_portrait_top_move)
    public LinearLayout llPortraitTopMove;

    @BindView(R.id.ll_quick_actions_btn_container2)
    public LinearLayout llQuickActionsBtnContainer2;

    @BindView(R.id.ll_rx_save_container_left)
    public LinearLayout llRxSaveContainerLeft;

    @BindView(R.id.ll_rx_save_container_right)
    public LinearLayout llRxSaveContainerRight;

    @BindView(R.id.rl_tip)
    public RelativeLayout rlTip;

    @BindView(R.id.switch_rx_wz_follow_set)
    public Switch switchRxWzFollowSet;

    @BindView(R.id.switch_rx_wz_follow_set2)
    public Switch switchRxWzFollowSet2;

    @BindView(R.id.tkqZoomMoveGestureView)
    public YkqZoomMoveGestureView tkqZoomMoveGestureView;

    @BindView(R.id.tv_btn_bg_sound_change2)
    public TextView tvBtnBgSoundChange2;

    @BindView(R.id.tv_btn_bg_sound_change3)
    public TextView tvBtnBgSoundChange3;

    @BindView(R.id.tv_btn_blue_live)
    public TextView tvBtnBlueLive;

    @BindView(R.id.tv_btn_del_record_1)
    public TextView tvBtnDelRecord1;

    @BindView(R.id.tv_btn_del_record_2)
    public TextView tvBtnDelRecord2;

    @BindView(R.id.tv_btn_green_live)
    public TextView tvBtnGreenLive;

    @BindView(R.id.tv_btn_no_green_live)
    public TextView tvBtnNoGreenLive;

    @BindView(R.id.tv_btn_original_live)
    public TextView tvBtnOriginalLive;

    @BindView(R.id.tv_btn_quick_actions2)
    public TextView tvBtnQuickActions2;

    @BindView(R.id.tv_btn_record_1)
    public TextView tvBtnRecord1;

    @BindView(R.id.tv_btn_record_2)
    public TextView tvBtnRecord2;

    @BindView(R.id.tv_btn_reset_record_1)
    public TextView tvBtnResetRecord1;

    @BindView(R.id.tv_btn_reset_record_2)
    public TextView tvBtnResetRecord2;

    @BindView(R.id.tv_btn_rx_switch3)
    public TextView tvBtnRxSwitch3;

    @BindView(R.id.tv_btn_rx_switch4)
    public TextView tvBtnRxSwitch4;

    @BindView(R.id.tv_new_view)
    public TextView tvNewView;

    @BindView(R.id.tv_old_view)
    public TextView tvOldView;

    @BindView(R.id.tv_rx_wz_follow)
    public TextView tvRxWzFollow;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(R.id.tv_tz_cur_bg)
    public TextView tvTzCurBg;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnLongClickListener {
        public a(ControllerRxTzView controllerRxTzView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            n.W().V().E(13);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnLongClickListener {
        public b(ControllerRxTzView controllerRxTzView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            n.W().V().E(13);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                ControllerRxTzView.this.tvRxWzFollow.setText(z ? "已开" : "已关");
                ControllerRxTzView.this.g(z ? 700 : 701);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                ControllerRxTzView.this.tvRxWzFollow.setText(z ? "已开" : "已关");
                ControllerRxTzView.this.g(z ? 700 : 701);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                e eVar = e.this;
                ControllerRxTzView.this.h(eVar.a);
            }
        }

        public e(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControllerRxTzView.this.a != null) {
                ControllerRxTzView.this.a.cancel();
                ControllerRxTzView.this.a = null;
            }
            ControllerRxTzView.this.a = new Timer();
            ControllerRxTzView.this.a.schedule(new a(), 0L, 50L);
        }
    }

    public ControllerRxTzView(@NonNull Context context) {
        this(context, null);
    }

    public void a(ControlThemeInfoEvent controlThemeInfoEvent) {
        int bgSaveLocationType = controlThemeInfoEvent.getBgSaveLocationType();
        this.c = bgSaveLocationType;
        if (bgSaveLocationType == 0) {
            this.llRxSaveContainerLeft.setVisibility(8);
            this.llRxSaveContainerRight.setVisibility(8);
            this.tvBtnDelRecord1.setVisibility(4);
            this.tvBtnDelRecord2.setVisibility(4);
            this.llDelRxWz1.setVisibility(8);
            this.llGoRxWz1.setVisibility(8);
            this.llDelRxWz2.setVisibility(8);
            this.llGoRxWz2.setVisibility(8);
            return;
        }
        if (bgSaveLocationType == 1) {
            this.llRxSaveContainerLeft.setVisibility(0);
            this.llRxSaveContainerRight.setVisibility(0);
            this.tvBtnRecord1.setTextColor(Color.parseColor("#30AF50"));
            this.tvBtnRecord2.setTextColor(Color.parseColor("#ffff4f51"));
            this.tvBtnResetRecord1.setVisibility(0);
            this.tvBtnResetRecord2.setVisibility(4);
            this.tvBtnDelRecord1.setVisibility(0);
            this.tvBtnDelRecord2.setVisibility(4);
            this.llDelRxWz1.setVisibility(0);
            this.llGoRxWz1.setVisibility(0);
            this.llDelRxWz2.setVisibility(8);
            this.llGoRxWz2.setVisibility(8);
            return;
        }
        if (bgSaveLocationType == 2) {
            this.llRxSaveContainerLeft.setVisibility(0);
            this.llRxSaveContainerRight.setVisibility(0);
            this.tvBtnRecord1.setTextColor(Color.parseColor("#ffff4f51"));
            this.tvBtnRecord2.setTextColor(Color.parseColor("#ffff4f51"));
            this.tvBtnResetRecord1.setVisibility(4);
            this.tvBtnResetRecord2.setVisibility(4);
            this.tvBtnDelRecord1.setVisibility(4);
            this.tvBtnDelRecord2.setVisibility(4);
            this.llDelRxWz1.setVisibility(8);
            this.llGoRxWz1.setVisibility(8);
            this.llDelRxWz2.setVisibility(8);
            this.llGoRxWz2.setVisibility(8);
            return;
        }
        if (bgSaveLocationType == 3) {
            this.llRxSaveContainerLeft.setVisibility(0);
            this.llRxSaveContainerRight.setVisibility(0);
            this.tvBtnRecord1.setTextColor(Color.parseColor("#30AF50"));
            this.tvBtnRecord2.setTextColor(Color.parseColor("#30AF50"));
            this.tvBtnResetRecord1.setVisibility(0);
            this.tvBtnResetRecord2.setVisibility(0);
            this.tvBtnDelRecord1.setVisibility(0);
            this.tvBtnDelRecord2.setVisibility(0);
            this.llDelRxWz1.setVisibility(0);
            this.llGoRxWz1.setVisibility(0);
            this.llDelRxWz2.setVisibility(0);
            this.llGoRxWz2.setVisibility(0);
            return;
        }
        this.llRxSaveContainerLeft.setVisibility(0);
        this.llRxSaveContainerRight.setVisibility(0);
        this.tvBtnRecord1.setTextColor(Color.parseColor("#ffff4f51"));
        this.tvBtnRecord2.setTextColor(Color.parseColor("#30AF50"));
        this.tvBtnResetRecord1.setVisibility(4);
        this.tvBtnResetRecord2.setVisibility(0);
        this.tvBtnDelRecord1.setVisibility(4);
        this.tvBtnDelRecord2.setVisibility(0);
        this.llDelRxWz1.setVisibility(8);
        this.llGoRxWz1.setVisibility(8);
        this.llDelRxWz2.setVisibility(0);
        this.llGoRxWz2.setVisibility(0);
    }

    public final void f() {
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
            this.a = null;
        }
        Timer timer2 = this.b;
        if (timer2 != null) {
            timer2.cancel();
            this.b = null;
        }
    }

    public final void g(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void h(View view) {
        switch (view.getId()) {
            case R.id.fl_portrait_add /* 2131362239 */:
            case R.id.ll_btn_rx_fd /* 2131363039 */:
                g(210);
                return;
            case R.id.fl_portrait_sub /* 2131362241 */:
            case R.id.ll_btn_rx_sx /* 2131363046 */:
                g(211);
                return;
            case R.id.iv_rx_bottom_move /* 2131362695 */:
            case R.id.ll_portrait_bottom_move /* 2131363325 */:
                g(206);
                return;
            case R.id.iv_rx_left_bottom /* 2131362699 */:
            case R.id.ll_portrait_left_bottom_move /* 2131363329 */:
                g(203);
                return;
            case R.id.iv_rx_left_move /* 2131362701 */:
            case R.id.ll_portrait_left_move /* 2131363330 */:
                g(207);
                return;
            case R.id.iv_rx_left_top /* 2131362703 */:
            case R.id.ll_portrait_left_top_move /* 2131363331 */:
                g(201);
                return;
            case R.id.iv_rx_right_bottom /* 2131362705 */:
            case R.id.ll_portrait_right_bottom_move /* 2131363334 */:
                g(204);
                return;
            case R.id.iv_rx_right_move /* 2131362707 */:
            case R.id.ll_portrait_right_move /* 2131363335 */:
                g(208);
                return;
            case R.id.iv_rx_right_top /* 2131362709 */:
            case R.id.ll_portrait_right_top_move /* 2131363336 */:
                g(202);
                return;
            case R.id.iv_rx_top_move /* 2131362712 */:
            case R.id.ll_portrait_top_move /* 2131363337 */:
                g(205);
                return;
            default:
                return;
        }
    }

    public final void i(View view, MotionEvent motionEvent) {
        switch (view.getId()) {
            case R.id.ll_portrait_bottom_move /* 2131363325 */:
                this.ivPortraitBottom.setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_portrait_left_move /* 2131363330 */:
                this.ivPortraitLeft.setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_portrait_right_move /* 2131363335 */:
                this.ivPortraitRight.setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            case R.id.ll_portrait_top_move /* 2131363337 */:
                this.ivPortraitTop.setVisibility(motionEvent.getAction() != 0 ? 0 : 8);
                return;
            default:
                return;
        }
    }

    @OnClick({R.id.tv_old_view, R.id.tv_new_view, R.id.tv_back_portrait, R.id.tv_portrait_record_help, R.id.tv_btn_record_1, R.id.tv_btn_record_2, R.id.tv_btn_reset_record_1, R.id.tv_btn_reset_record_2, R.id.tv_btn_del_record_1, R.id.tv_btn_del_record_2, R.id.tv_portrait_release, R.id.fl_portrait_switch, R.id.fl_mirror_switch, R.id.ll_btn_fw_yx, R.id.ll_btn_bg_sound_change2, R.id.ll_btn_rx_ts, R.id.ll_btn_last_cj, R.id.ll_btn_next_cj, R.id.ll_pm_ql2, R.id.ll_btn_rx_reset2, R.id.ll_btn_green_live2, R.id.ll_btn_quick_actions, R.id.tv_btn_change_bg4, R.id.tv_btn_clean_pendant2, R.id.tv_btn_del_all_pendant2, R.id.ll_save_rx_wz1, R.id.ll_del_rx_wz1, R.id.ll_go_rx_wz1, R.id.ll_save_rx_wz2, R.id.ll_del_rx_wz2, R.id.ll_go_rx_wz2, R.id.ll_btn_rx_switch4, R.id.ll_btn_jx_kg, R.id.ll_btn_rx_qp, R.id.ll_btn_fw_yx2, R.id.ll_btn_bg_sound_change3, R.id.ll_btn_rx_ts2, R.id.ll_btn_last_cj2, R.id.ll_btn_next_cj2, R.id.ll_pm_ql3, R.id.ll_btn_hcj, R.id.ll_btn_gj_hide, R.id.ll_btn_gj_clean_all, R.id.ll_btn_rx_anim, R.id.tv_btn_original_live, R.id.tv_btn_green_live, R.id.tv_btn_blue_live, R.id.tv_btn_no_green_live, R.id.tv_tip_cancel, R.id.tv_tip_affirm})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_mirror_switch /* 2131362215 */:
            case R.id.ll_btn_jx_kg /* 2131363013 */:
                g(234);
                return;
            case R.id.fl_portrait_switch /* 2131362242 */:
            case R.id.ll_btn_rx_switch4 /* 2131363045 */:
                g(212);
                return;
            case R.id.ll_btn_bg_sound_change2 /* 2131362993 */:
            case R.id.ll_btn_bg_sound_change3 /* 2131362994 */:
                g(110);
                return;
            case R.id.ll_btn_fw_yx /* 2131363003 */:
            case R.id.ll_btn_fw_yx2 /* 2131363004 */:
                n.W().V().E(3);
                return;
            case R.id.ll_btn_gj_clean_all /* 2131363005 */:
            case R.id.tv_btn_del_all_pendant2 /* 2131364447 */:
                g(713);
                return;
            case R.id.ll_btn_gj_hide /* 2131363006 */:
            case R.id.tv_btn_clean_pendant2 /* 2131364438 */:
                g(617);
                return;
            case R.id.ll_btn_green_live2 /* 2131363010 */:
                int i = this.e;
                if (i == 0) {
                    g(114);
                    return;
                } else if (i == 1) {
                    g(113);
                    return;
                } else {
                    g(113);
                    return;
                }
            case R.id.ll_btn_hcj /* 2131363011 */:
            case R.id.tv_btn_change_bg4 /* 2131364427 */:
                n.W().V0("换场景");
                return;
            case R.id.ll_btn_last_cj /* 2131363018 */:
            case R.id.ll_btn_last_cj2 /* 2131363019 */:
                n.W().s0();
                return;
            case R.id.ll_btn_next_cj /* 2131363028 */:
            case R.id.ll_btn_next_cj2 /* 2131363029 */:
                n.W().u0();
                return;
            case R.id.ll_btn_quick_actions /* 2131363036 */:
                boolean z = !this.d;
                this.d = z;
                if (z) {
                    this.llQuickActionsBtnContainer2.setVisibility(0);
                    this.ivQuickActions2.setImageResource(R.drawable.ic_float_layers_sq);
                    this.tvBtnQuickActions2.setText("收起");
                    return;
                } else {
                    this.llQuickActionsBtnContainer2.setVisibility(8);
                    this.ivQuickActions2.setImageResource(R.drawable.ic_float_layers_zk);
                    this.tvBtnQuickActions2.setText("展开");
                    return;
                }
            case R.id.ll_btn_rx_anim /* 2131363038 */:
                n.W().V0("动画\n效果");
                return;
            case R.id.ll_btn_rx_qp /* 2131363041 */:
            case R.id.tv_portrait_release /* 2131365205 */:
                g(209);
                return;
            case R.id.ll_btn_rx_reset2 /* 2131363043 */:
                int i2 = this.e;
                if (i2 == 0) {
                    g(116);
                    return;
                } else if (i2 == 3) {
                    g(113);
                    return;
                } else {
                    g(113);
                    return;
                }
            case R.id.ll_btn_rx_ts /* 2131363047 */:
            case R.id.ll_btn_rx_ts2 /* 2131363048 */:
                n.W().V().E(15);
                return;
            case R.id.ll_del_rx_wz1 /* 2131363090 */:
            case R.id.tv_btn_del_record_1 /* 2131364448 */:
                this.rlTip.setVisibility(0);
                this.tvTipContent.setText("是否要删除进场位置1");
                return;
            case R.id.ll_del_rx_wz2 /* 2131363091 */:
            case R.id.tv_btn_del_record_2 /* 2131364449 */:
                this.rlTip.setVisibility(0);
                this.tvTipContent.setText("是否要删除进场位置2");
                return;
            case R.id.ll_go_rx_wz1 /* 2131363153 */:
            case R.id.tv_btn_reset_record_1 /* 2131364524 */:
                g(214);
                return;
            case R.id.ll_go_rx_wz2 /* 2131363154 */:
            case R.id.tv_btn_reset_record_2 /* 2131364525 */:
                g(314);
                return;
            case R.id.ll_pm_ql2 /* 2131363317 */:
            case R.id.ll_pm_ql3 /* 2131363318 */:
                g(100);
                return;
            case R.id.ll_save_rx_wz1 /* 2131363395 */:
            case R.id.tv_btn_record_1 /* 2131364516 */:
                g(213);
                return;
            case R.id.ll_save_rx_wz2 /* 2131363396 */:
            case R.id.tv_btn_record_2 /* 2131364517 */:
                g(313);
                return;
            case R.id.tv_back_portrait /* 2131364356 */:
                this.llPortraitHelp.setVisibility(8);
                this.llPortraitChangeContainer.setVisibility(0);
                return;
            case R.id.tv_btn_blue_live /* 2131364423 */:
                g(116);
                return;
            case R.id.tv_btn_green_live /* 2131364465 */:
                g(113);
                return;
            case R.id.tv_btn_no_green_live /* 2131364485 */:
                g(112);
                return;
            case R.id.tv_btn_original_live /* 2131364488 */:
                g(114);
                return;
            case R.id.tv_new_view /* 2131365060 */:
                this.llPortraitOld.setVisibility(8);
                this.llPortraitNew.setVisibility(0);
                this.tvOldView.setBackgroundResource(0);
                this.tvNewView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                i.k("ykq_rx_old_new_view_type", 0);
                return;
            case R.id.tv_old_view /* 2131365097 */:
                this.llPortraitOld.setVisibility(0);
                this.llPortraitNew.setVisibility(8);
                this.tvOldView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.tvNewView.setBackgroundResource(0);
                i.k("ykq_rx_old_new_view_type", 1);
                return;
            case R.id.tv_portrait_record_help /* 2131365204 */:
                this.llPortraitHelp.setVisibility(0);
                this.llPortraitChangeContainer.setVisibility(8);
                return;
            case R.id.tv_tip_affirm /* 2131365526 */:
                String charSequence = this.tvTipContent.getText().toString();
                if (!TextUtils.isEmpty(charSequence)) {
                    if (charSequence.contains("位置1")) {
                        g(215);
                    }
                    if (charSequence.contains("位置2")) {
                        g(315);
                    }
                }
                this.rlTip.setVisibility(8);
                return;
            case R.id.tv_tip_cancel /* 2131365527 */:
                this.rlTip.setVisibility(8);
                return;
            default:
                return;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            i(view, motionEvent);
            f();
            Timer timer = new Timer();
            this.b = timer;
            timer.schedule(new e(view), 200L);
            h(view);
        } else if (action == 1 || action == 3) {
            i(view, motionEvent);
            f();
        }
        return true;
    }

    public void setBgName(String str) {
        this.tvTzCurBg.setText("当前场景：" + str);
    }

    public void setLiveCmdEvent(w wVar) {
        int a2 = wVar.a();
        if (a2 == 116) {
            this.e = 3;
            this.ivBtnRxReset2.setImageResource(R.drawable.ic_float_koulan);
            this.tvBtnOriginalLive.setBackgroundResource(0);
            this.tvBtnGreenLive.setBackgroundResource(0);
            this.tvBtnBlueLive.setBackgroundResource(R.drawable.shape_4eb_r3);
            this.tvBtnNoGreenLive.setBackgroundResource(0);
            return;
        }
        if (a2 == 302) {
            this.ivBtnBgSoundChange2.setImageResource(R.drawable.ic_float_btn_bg_sound_open);
            this.tvBtnBgSoundChange2.setText("背景音开");
            this.tvBtnBgSoundChange2.setTextColor(Color.parseColor("#34C057"));
            this.ivBtnBgSoundChange3.setImageResource(R.drawable.ic_float_btn_bg_sound_open);
            this.tvBtnBgSoundChange3.setText("背景音开");
            this.tvBtnBgSoundChange3.setTextColor(Color.parseColor("#34C057"));
            return;
        }
        if (a2 == 303) {
            this.ivBtnBgSoundChange2.setImageResource(R.drawable.ic_float_btn_bg_sound_close);
            this.tvBtnBgSoundChange2.setText("背景音关");
            this.tvBtnBgSoundChange2.setTextColor(Color.parseColor("#E1E0E4"));
            this.ivBtnBgSoundChange3.setImageResource(R.drawable.ic_float_btn_bg_sound_close);
            this.tvBtnBgSoundChange3.setText("背景音关");
            this.tvBtnBgSoundChange3.setTextColor(Color.parseColor("#E1E0E4"));
            return;
        }
        if (a2 == 306) {
            this.ivPortraitSwitch.setImageResource(R.drawable.ic_float_btn_rx_open);
            this.tvBtnRxSwitch3.setText("人像显示");
            this.tvBtnRxSwitch3.setTextColor(Color.parseColor("#34C057"));
            this.ivBtnRxSwitch4.setImageResource(R.drawable.ic_float_btn_rx_open);
            this.tvBtnRxSwitch4.setText("人像显示");
            this.tvBtnRxSwitch4.setTextColor(Color.parseColor("#34C057"));
            return;
        }
        if (a2 == 307) {
            this.ivPortraitSwitch.setImageResource(R.drawable.ic_float_btn_rx_close);
            this.tvBtnRxSwitch3.setText("人像关闭");
            this.tvBtnRxSwitch3.setTextColor(Color.parseColor("#E1E0E4"));
            this.ivBtnRxSwitch4.setImageResource(R.drawable.ic_float_btn_rx_close);
            this.tvBtnRxSwitch4.setText("人像关闭");
            this.tvBtnRxSwitch4.setTextColor(Color.parseColor("#E1E0E4"));
            return;
        }
        if (a2 == 700) {
            this.tvRxWzFollow.setText("已开");
            this.switchRxWzFollowSet.setChecked(true);
            this.switchRxWzFollowSet2.setChecked(true);
            return;
        }
        if (a2 != 701) {
            switch (a2) {
                case 112:
                    this.e = 2;
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    return;
                case 113:
                    this.e = 0;
                    this.ivBtnRxReset2.setImageResource(R.drawable.ic_float_koulv);
                    this.ivBtnGreenLive2.setImageResource(R.drawable.ic_float_koulv);
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                case 114:
                    this.e = 1;
                    this.ivBtnGreenLive2.setImageResource(R.drawable.ic_float_btn_livemode_real);
                    this.tvBtnOriginalLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                default:
                    return;
            }
        }
        this.tvRxWzFollow.setText("已关");
        this.switchRxWzFollowSet.setChecked(false);
        this.switchRxWzFollowSet2.setChecked(false);
    }

    public ControllerRxTzView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ControllerRxTzView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = true;
        this.e = 0;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_rx_tz, (ViewGroup) this, true));
        this.llPortraitLeftTopMove.setOnTouchListener(this);
        this.llPortraitRightTopMove.setOnTouchListener(this);
        this.llPortraitLeftBottomMove.setOnTouchListener(this);
        this.llPortraitRightBottomMove.setOnTouchListener(this);
        this.llPortraitTopMove.setOnTouchListener(this);
        this.llPortraitBottomMove.setOnTouchListener(this);
        this.llPortraitLeftMove.setOnTouchListener(this);
        this.llPortraitRightMove.setOnTouchListener(this);
        this.flPortraitAdd.setOnTouchListener(this);
        this.flPortraitSub.setOnTouchListener(this);
        this.ivRxLeftTop.setOnTouchListener(this);
        this.ivRxRightTop.setOnTouchListener(this);
        this.ivRxLeftBottom.setOnTouchListener(this);
        this.ivRxRightBottom.setOnTouchListener(this);
        this.ivRxTopMove.setOnTouchListener(this);
        this.ivRxBottomMove.setOnTouchListener(this);
        this.ivRxLeftMove.setOnTouchListener(this);
        this.ivRxRightMove.setOnTouchListener(this);
        this.llBtnRxSx.setOnTouchListener(this);
        this.llBtnRxFd.setOnTouchListener(this);
        this.tkqZoomMoveGestureView.setSetRx(true);
        this.tkqZoomMoveGestureView.setTier("P");
        this.llBtnBgSoundChange2.setOnLongClickListener(new a(this));
        this.llBtnBgSoundChange3.setOnLongClickListener(new b(this));
        this.switchRxWzFollowSet.setOnCheckedChangeListener(new c());
        this.switchRxWzFollowSet2.setOnCheckedChangeListener(new d());
        if (i.d("ykq_rx_old_new_view_type", 0) == 0) {
            this.tvOldView.setBackgroundResource(0);
            this.tvNewView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
            this.llPortraitOld.setVisibility(8);
            this.llPortraitNew.setVisibility(0);
        } else {
            this.tvOldView.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
            this.tvNewView.setBackgroundResource(0);
            this.llPortraitOld.setVisibility(0);
            this.llPortraitNew.setVisibility(8);
        }
        this.rlTip.setVisibility(8);
    }
}
