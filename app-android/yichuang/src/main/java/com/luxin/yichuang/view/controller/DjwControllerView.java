package com.luxin.yichuang.view.controller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.service.ControllerService;
import glide.r_.a.d.q;
import glide.r_.a.d.w;
import glide.r_.a.n.d;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.Timer;
import java.util.TimerTask;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DjwControllerView extends FrameLayout implements View.OnTouchListener {
    public ControllerService a;
    public int b;
    public int c;
    public Timer d;
    public Timer e;

    /* renamed from: f, reason: collision with root package name */
    public final GradientDrawable f222f;
    public final GradientDrawable g;
    public boolean h;
    public boolean i;

    @BindView(R.id.iv_btn_bg_sound_change)
    public ImageView ivBtnBgSoundChange;

    @BindView(R.id.iv_btn_search_float)
    public ImageView ivBtnSearchFloat;

    @BindView(R.id.iv_djw_bottom)
    public ImageView ivDjwBottom;

    @BindView(R.id.iv_djw_left)
    public ImageView ivDjwLeft;

    @BindView(R.id.iv_djw_right)
    public ImageView ivDjwRight;

    @BindView(R.id.iv_djw_top)
    public ImageView ivDjwTop;

    @BindView(R.id.iv_quick_actions)
    public ImageView ivQuickActions;

    @BindView(R.id.ll_btn_quick_actions)
    public LinearLayout llBtnQuickActions;

    @BindView(R.id.ll_djw_camera_setting)
    public LinearLayout llDjwCameraSetting;

    @BindView(R.id.ll_djw_connect_success)
    public LinearLayout llDjwConnectSuccess;

    @BindView(R.id.ll_djw_no_connect)
    public LinearLayout llDjwNoConnect;

    @BindView(R.id.ll_kl_mode)
    public LinearLayout llKlMode;

    @BindView(R.id.ll_open_gl)
    public LinearLayout llOpenGl;

    @BindView(R.id.ll_quick_actions_btn_container)
    public LinearLayout llQuickActionsBtnContainer;

    @BindView(R.id.ll_tp_type_sel_pop)
    public LinearLayout llTpTypeSelPop;

    @BindView(R.id.switch_kl_mode)
    public Switch switchKlMode;

    @BindView(R.id.tv_btn_bg_sound_change)
    public TextView tvBtnBgSoundChange;

    @BindView(R.id.tv_btn_blue_live)
    public TextView tvBtnBlueLive;

    @BindView(R.id.tv_btn_green_live)
    public TextView tvBtnGreenLive;

    @BindView(R.id.tv_btn_no_green_live)
    public TextView tvBtnNoGreenLive;

    @BindView(R.id.tv_btn_original_live)
    public TextView tvBtnOriginalLive;

    @BindView(R.id.tv_btn_quick_actions)
    public TextView tvBtnQuickActions;

    @BindView(R.id.tv_btn_search_float)
    public TextView tvBtnSearchFloat;

    @BindView(R.id.tv_djw_bottom_move)
    public TextView tvDjwBottomMove;

    @BindView(R.id.tv_djw_dpi_360p)
    public TextView tvDjwDpi360p;

    @BindView(R.id.tv_djw_dpi_540p)
    public TextView tvDjwDpi540p;

    @BindView(R.id.tv_djw_dpi_720p)
    public TextView tvDjwDpi720p;

    @BindView(R.id.tv_djw_frame_hide)
    public TextView tvDjwFrameHide;

    @BindView(R.id.tv_djw_frame_show)
    public TextView tvDjwFrameShow;

    @BindView(R.id.tv_djw_hp_sp)
    public TextView tvDjwHpSp;

    @BindView(R.id.tv_djw_layer_zoom_in)
    public TextView tvDjwLayerZoomIn;

    @BindView(R.id.tv_djw_layer_zoom_out)
    public TextView tvDjwLayerZoomOut;

    @BindView(R.id.tv_djw_left_move)
    public TextView tvDjwLeftMove;

    @BindView(R.id.tv_djw_mode_camera)
    public TextView tvDjwModeCamera;

    @BindView(R.id.tv_djw_mode_screen)
    public TextView tvDjwModeScreen;

    @BindView(R.id.tv_djw_portrait_switch)
    public TextView tvDjwPortraitSwitch;

    @BindView(R.id.tv_djw_release)
    public TextView tvDjwRelease;

    @BindView(R.id.tv_djw_right_move)
    public TextView tvDjwRightMove;

    @BindView(R.id.tv_djw_top_move)
    public TextView tvDjwTopMove;

    @BindView(R.id.tv_djw_zoom_in)
    public TextView tvDjwZoomIn;

    @BindView(R.id.tv_djw_zoom_out)
    public TextView tvDjwZoomOut;

    @BindView(R.id.tv_hide_show_djw)
    public TextView tvHideShowDjw;

    @BindView(R.id.tv_no_connect)
    public TextView tvNoConnect;

    @BindView(R.id.tv_save_location)
    public TextView tvSaveLocation;

    @BindView(R.id.tv_save_location_2)
    public TextView tvSaveLocation2;

    @BindView(R.id.tv_skip_location)
    public TextView tvSkipLocation;

    @BindView(R.id.tv_start_connect)
    public TextView tvStartConnect;

    @BindView(R.id.tv_tier_bottom)
    public TextView tvTierBottom;

    @BindView(R.id.tv_tier_top)
    public TextView tvTierTop;

    @BindView(R.id.tv_tp_sel_phone_home)
    public TextView tvTpSelPhoneHome;

    @BindView(R.id.tv_djw_kh)
    public TextView tv_djw_kh;

    @BindView(R.id.tv_djw_kl)
    public TextView tv_djw_kl;

    @BindView(R.id.tv_djw_klan)
    public TextView tv_djw_klan;

    @BindView(R.id.tv_djw_kt_off)
    public TextView tv_djw_kt_off;

    @BindView(R.id.view_phone_home_page_line)
    public View viewPhoneHomePageLine;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ View a;

        /* renamed from: com.luxin.yichuang.view.controller.DjwControllerView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0133a extends TimerTask {
            public C0133a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                a aVar = a.this;
                DjwControllerView.this.h(aVar.a);
            }
        }

        public a(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (DjwControllerView.this.d != null) {
                DjwControllerView.this.d.cancel();
                DjwControllerView.this.d = null;
            }
            DjwControllerView.this.d = new Timer();
            DjwControllerView.this.d.schedule(new C0133a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
    }

    public DjwControllerView(Context context) {
        this(context, null);
    }

    private void setDjwMode(int i) {
        glide.w_.a.m.a.a("selDjwMode:" + i);
        this.c = i;
        this.llDjwNoConnect.setVisibility(8);
        this.llDjwConnectSuccess.setVisibility(0);
        if (d.v) {
            this.llOpenGl.setVisibility(0);
        }
        switch (i) {
            case 500:
                this.tvHideShowDjw.setText("显示\n机位");
                break;
            case 501:
                this.tvHideShowDjw.setText("隐藏\n机位");
                this.b = 501;
                this.tvDjwModeCamera.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.tvDjwModeScreen.setBackgroundResource(0);
                this.llDjwCameraSetting.setVisibility(0);
                this.tvDjwZoomIn.setVisibility(0);
                this.tvDjwZoomOut.setVisibility(0);
                this.llDjwConnectSuccess.setVisibility(0);
                if (d.v) {
                    this.llOpenGl.setVisibility(0);
                    break;
                }
                break;
            case 502:
                this.tvHideShowDjw.setText("隐藏\n机位");
                this.b = 502;
                this.tvDjwModeCamera.setBackgroundResource(0);
                this.tvDjwModeScreen.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llDjwCameraSetting.setVisibility(8);
                this.llDjwConnectSuccess.setVisibility(0);
                if (d.v) {
                    this.llOpenGl.setVisibility(0);
                    break;
                }
                break;
        }
        c.c().l(new q(6));
    }

    public final void d() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        Timer timer2 = this.e;
        if (timer2 != null) {
            timer2.cancel();
            this.e = null;
        }
    }

    public final void e() {
        this.tv_djw_kt_off.setBackgroundResource(0);
        this.tv_djw_kl.setBackgroundResource(0);
        this.tv_djw_klan.setBackgroundResource(0);
        this.tv_djw_kh.setBackgroundResource(0);
    }

    public final void f(int i) {
        this.llDjwNoConnect.setVisibility(8);
        this.llDjwConnectSuccess.setVisibility(0);
        switch (i) {
            case 509:
                this.tvDjwDpi720p.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.tvDjwDpi540p.setBackgroundResource(0);
                this.tvDjwDpi360p.setBackgroundResource(0);
                return;
            case 510:
                this.tvDjwDpi720p.setBackgroundResource(0);
                this.tvDjwDpi540p.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.tvDjwDpi360p.setBackgroundResource(0);
                return;
            case 511:
                this.tvDjwDpi720p.setBackgroundResource(0);
                this.tvDjwDpi540p.setBackgroundResource(0);
                this.tvDjwDpi360p.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                return;
            default:
                return;
        }
    }

    public final void g(int i) {
        ControllerService controllerService = this.a;
        if (controllerService != null) {
            controllerService.E(i);
        }
    }

    public final void h(View view) {
        if (this.c == 500) {
            return;
        }
        switch (view.getId()) {
            case R.id.tv_djw_bottom_move /* 2131364700 */:
                g(903);
                return;
            case R.id.tv_djw_layer_zoom_in /* 2131364719 */:
                g(900);
                return;
            case R.id.tv_djw_layer_zoom_out /* 2131364720 */:
                g(901);
                return;
            case R.id.tv_djw_left_move /* 2131364721 */:
                g(904);
                return;
            case R.id.tv_djw_right_move /* 2131364726 */:
                g(905);
                return;
            case R.id.tv_djw_top_move /* 2131364731 */:
                g(902);
                return;
            case R.id.tv_djw_zoom_in /* 2131364733 */:
                g(507);
                return;
            case R.id.tv_djw_zoom_out /* 2131364734 */:
                g(508);
                return;
            default:
                return;
        }
    }

    public final void i(View view, boolean z) {
        switch (view.getId()) {
            case R.id.tv_djw_bottom_move /* 2131364700 */:
                this.ivDjwBottom.setVisibility(z ? 8 : 0);
                return;
            case R.id.tv_djw_layer_zoom_in /* 2131364719 */:
                this.tvDjwLayerZoomIn.setBackground(z ? this.f222f : this.g);
                return;
            case R.id.tv_djw_layer_zoom_out /* 2131364720 */:
                this.tvDjwLayerZoomOut.setBackground(z ? this.f222f : this.g);
                return;
            case R.id.tv_djw_left_move /* 2131364721 */:
                this.ivDjwLeft.setVisibility(z ? 8 : 0);
                return;
            case R.id.tv_djw_right_move /* 2131364726 */:
                this.ivDjwRight.setVisibility(z ? 8 : 0);
                return;
            case R.id.tv_djw_top_move /* 2131364731 */:
                this.ivDjwTop.setVisibility(z ? 8 : 0);
                return;
            case R.id.tv_djw_zoom_in /* 2131364733 */:
                this.tvDjwZoomIn.setBackground(z ? this.f222f : this.g);
                return;
            case R.id.tv_djw_zoom_out /* 2131364734 */:
                this.tvDjwZoomOut.setBackground(z ? this.f222f : this.g);
                return;
            default:
                return;
        }
    }

    @OnClick({R.id.tv_change_bg, R.id.tv_dk_djw, R.id.tv_pendant_adjust, R.id.tv_btn_change_rx, R.id.tv_start_connect, R.id.tv_hide_show_djw, R.id.tv_djw_mode_camera, R.id.tv_djw_mode_screen, R.id.tv_djw_portrait_switch, R.id.tv_djw_yc_home, R.id.tv_djw_release, R.id.tv_djw_dpi_720p, R.id.tv_djw_kt_off, R.id.tv_djw_kl, R.id.tv_djw_klan, R.id.tv_djw_kh, R.id.tv_djw_dpi_540p, R.id.tv_djw_dpi_360p, R.id.tv_save_location, R.id.tv_save_location_2, R.id.tv_skip_location, R.id.tv_skip_location_2, R.id.tv_djw_frame_show, R.id.tv_djw_frame_hide, R.id.tv_tier_top, R.id.tv_tier_bottom, R.id.tv_jx, R.id.ll_btn_rx_switch, R.id.ll_hm_db, R.id.ll_btn_change_cj, R.id.ll_btn_goto_position1, R.id.ll_btn_goto_position2, R.id.ll_gd_pp, R.id.ll_btn_last_theme, R.id.ll_pm_ql, R.id.ll_btn_bg_sound_change, R.id.ll_btn_search_float, R.id.ll_btn_quick_actions, R.id.tv_btn_original_live, R.id.tv_btn_green_live, R.id.tv_btn_blue_live, R.id.tv_btn_no_green_live, R.id.tv_skip_cj_set, R.id.tv_djw_hp_sp, R.id.fl_tp_sel_type, R.id.tv_tp_sel_djw, R.id.tv_tp_sel_yc_sy, R.id.tv_tp_sel_phone_home})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_tp_sel_type /* 2131362283 */:
                if (this.llTpTypeSelPop.getVisibility() == 0) {
                    this.llTpTypeSelPop.setVisibility(8);
                    return;
                } else {
                    if (this.llTpTypeSelPop.getVisibility() == 8) {
                        this.llTpTypeSelPop.setVisibility(0);
                        return;
                    }
                    return;
                }
            case R.id.ll_btn_bg_sound_change /* 2131362992 */:
                g(110);
                return;
            case R.id.ll_btn_change_cj /* 2131362997 */:
            case R.id.tv_change_bg /* 2131364584 */:
                n.W().V0("换场景");
                return;
            case R.id.ll_btn_goto_position1 /* 2131363007 */:
                n.W().s0();
                return;
            case R.id.ll_btn_goto_position2 /* 2131363008 */:
                n.W().u0();
                return;
            case R.id.ll_btn_last_theme /* 2131363021 */:
                n.W().V().E(14);
                return;
            case R.id.ll_btn_quick_actions /* 2131363036 */:
                boolean z = !this.h;
                this.h = z;
                if (z) {
                    this.llQuickActionsBtnContainer.setVisibility(0);
                    this.ivQuickActions.setImageResource(R.drawable.ic_float_layers_sq);
                    this.tvBtnQuickActions.setText("收起");
                    return;
                } else {
                    this.llQuickActionsBtnContainer.setVisibility(8);
                    this.ivQuickActions.setImageResource(R.drawable.ic_float_layers_zk);
                    this.tvBtnQuickActions.setText("展开");
                    return;
                }
            case R.id.ll_btn_rx_switch /* 2131363044 */:
                n.W().V().E(3);
                return;
            case R.id.ll_btn_search_float /* 2131363050 */:
                g(216);
                return;
            case R.id.ll_gd_pp /* 2131363146 */:
                n.W().T0();
                return;
            case R.id.ll_hm_db /* 2131363168 */:
                g(233);
                return;
            case R.id.ll_pm_ql /* 2131363316 */:
                g(100);
                return;
            case R.id.tv_btn_blue_live /* 2131364423 */:
                g(116);
                return;
            case R.id.tv_btn_change_rx /* 2131364432 */:
                n.W().V0("人像\n调整");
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
            case R.id.tv_djw_dpi_360p /* 2131364705 */:
                g(511);
                return;
            case R.id.tv_djw_dpi_540p /* 2131364706 */:
                g(510);
                return;
            case R.id.tv_djw_dpi_720p /* 2131364707 */:
                g(509);
                return;
            case R.id.tv_djw_frame_hide /* 2131364708 */:
                g(518);
                return;
            case R.id.tv_djw_frame_show /* 2131364709 */:
                g(517);
                return;
            case R.id.tv_djw_hp_sp /* 2131364711 */:
                if (this.i) {
                    g(936);
                    return;
                } else {
                    g(937);
                    return;
                }
            case R.id.tv_djw_kh /* 2131364714 */:
                g(914);
                return;
            case R.id.tv_djw_kl /* 2131364715 */:
                g(912);
                return;
            case R.id.tv_djw_klan /* 2131364716 */:
                g(913);
                return;
            case R.id.tv_djw_kt_off /* 2131364718 */:
                g(915);
                return;
            case R.id.tv_djw_mode_screen /* 2131364723 */:
                g(502);
                return;
            case R.id.tv_djw_portrait_switch /* 2131364724 */:
                g(212);
                return;
            case R.id.tv_djw_release /* 2131364725 */:
                g(906);
                return;
            case R.id.tv_djw_yc_home /* 2131364732 */:
            case R.id.tv_dk_djw /* 2131364735 */:
                g(521);
                return;
            case R.id.tv_hide_show_djw /* 2131364878 */:
                if (this.c == 500) {
                    if (this.b == 502) {
                        g(502);
                        return;
                    }
                    return;
                }
                g(500);
                return;
            case R.id.tv_jx /* 2131364932 */:
                g(921);
                return;
            case R.id.tv_pendant_adjust /* 2131365139 */:
                n.W().V0("场景\n调整");
                return;
            case R.id.tv_save_location /* 2131365285 */:
                g(512);
                return;
            case R.id.tv_save_location_2 /* 2131365287 */:
                g(514);
                return;
            case R.id.tv_skip_cj_set /* 2131365388 */:
                n.W().V0("场景\n调整");
                return;
            case R.id.tv_skip_location /* 2131365393 */:
                g(513);
                return;
            case R.id.tv_skip_location_2 /* 2131365394 */:
                g(515);
                return;
            case R.id.tv_start_connect /* 2131365411 */:
                g(503);
                return;
            case R.id.tv_tier_bottom /* 2131365507 */:
                g(520);
                return;
            case R.id.tv_tier_top /* 2131365517 */:
                g(519);
                return;
            case R.id.tv_tp_sel_djw /* 2131365544 */:
                g(938);
                this.llTpTypeSelPop.setVisibility(8);
                return;
            case R.id.tv_tp_sel_phone_home /* 2131365545 */:
                g(940);
                this.llTpTypeSelPop.setVisibility(8);
                return;
            case R.id.tv_tp_sel_yc_sy /* 2131365546 */:
                g(939);
                this.llTpTypeSelPop.setVisibility(8);
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        glide.w_.a.m.a.b("ddd", "DjwControllerView_onDetachedFromWindow");
        setLiveCmdEvent(new w(506));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            i(view, true);
            d();
            Timer timer = new Timer();
            this.e = timer;
            timer.schedule(new a(view), 200L);
            h(view);
        } else if (action == 1 || action == 3) {
            i(view, false);
            d();
        }
        return true;
    }

    public void setLiveCmdEvent(w wVar) {
        int a2 = wVar.a();
        if (a2 == 116) {
            this.tvBtnOriginalLive.setBackgroundResource(0);
            this.tvBtnGreenLive.setBackgroundResource(0);
            this.tvBtnBlueLive.setBackgroundResource(R.drawable.shape_4eb_r3);
            this.tvBtnNoGreenLive.setBackgroundResource(0);
            return;
        }
        if (a2 == 506) {
            this.tvNoConnect.setTextColor(getResources().getColor(R.color.bg_F94F4F));
            this.tvNoConnect.setText("当前未连接多机位");
            this.llDjwNoConnect.setVisibility(0);
            this.llDjwConnectSuccess.setVisibility(8);
            this.llOpenGl.setVisibility(8);
            c.c().l(new q(7));
            return;
        }
        if (a2 == 517) {
            this.tvDjwFrameShow.setTextColor(Color.parseColor("#ff30af50"));
            this.tvDjwFrameHide.setTextColor(glide.w_.a.m.c.p(2131099969));
            return;
        }
        if (a2 == 518) {
            this.tvDjwFrameShow.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.tvDjwFrameHide.setTextColor(Color.parseColor("#ff30af50"));
            return;
        }
        if (a2 == 519) {
            this.tvTierTop.setTextColor(Color.parseColor("#ff30af50"));
            this.tvTierBottom.setTextColor(glide.w_.a.m.c.p(2131099969));
            return;
        }
        if (a2 == 520) {
            this.tvTierTop.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.tvTierBottom.setTextColor(Color.parseColor("#ff30af50"));
            return;
        }
        if (a2 != 523) {
            if (a2 != 941) {
                if (a2 == 302) {
                    this.ivBtnBgSoundChange.setImageResource(R.drawable.ic_float_btn_bg_sound_open);
                    this.tvBtnBgSoundChange.setText("背景音开");
                    this.tvBtnBgSoundChange.setTextColor(Color.parseColor("#34C057"));
                    return;
                }
                if (a2 == 303) {
                    this.ivBtnBgSoundChange.setImageResource(R.drawable.ic_float_btn_bg_sound_close);
                    this.tvBtnBgSoundChange.setText("背景音关");
                    this.tvBtnBgSoundChange.setTextColor(Color.parseColor("#E1E0E4"));
                    return;
                }
                if (a2 == 306) {
                    this.tvDjwPortraitSwitch.setText("隐藏\n人像");
                    return;
                }
                if (a2 == 307) {
                    this.tvDjwPortraitSwitch.setText("显示\n人像");
                    return;
                }
                if (a2 == 310) {
                    this.ivBtnSearchFloat.setImageResource(R.drawable.icon_locus_anim_stop_all);
                    this.tvBtnSearchFloat.setText("背景暂停");
                    return;
                }
                if (a2 == 311) {
                    this.ivBtnSearchFloat.setImageResource(R.drawable.icon_locus_anim_play_all);
                    this.tvBtnSearchFloat.setText("背景播放");
                    return;
                }
                if (a2 == 907) {
                    this.viewPhoneHomePageLine.setVisibility(8);
                    this.tvTpSelPhoneHome.setVisibility(8);
                    return;
                }
                if (a2 != 908) {
                    switch (a2) {
                        case 112:
                            this.tvBtnOriginalLive.setBackgroundResource(0);
                            this.tvBtnGreenLive.setBackgroundResource(0);
                            this.tvBtnBlueLive.setBackgroundResource(0);
                            this.tvBtnNoGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                            return;
                        case 113:
                            this.tvBtnOriginalLive.setBackgroundResource(0);
                            this.tvBtnGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                            this.tvBtnBlueLive.setBackgroundResource(0);
                            this.tvBtnNoGreenLive.setBackgroundResource(0);
                            return;
                        case 114:
                            this.tvBtnOriginalLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                            this.tvBtnGreenLive.setBackgroundResource(0);
                            this.tvBtnBlueLive.setBackgroundResource(0);
                            this.tvBtnNoGreenLive.setBackgroundResource(0);
                            return;
                        default:
                            switch (a2) {
                                case 500:
                                    setDjwMode(500);
                                    return;
                                case 501:
                                    setDjwMode(501);
                                    return;
                                case 502:
                                    setDjwMode(502);
                                    return;
                                default:
                                    switch (a2) {
                                        case 509:
                                            f(509);
                                            return;
                                        case 510:
                                            f(510);
                                            return;
                                        case 511:
                                            f(511);
                                            return;
                                        default:
                                            switch (a2) {
                                                case 912:
                                                    e();
                                                    this.tv_djw_kl.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                                                    return;
                                                case 913:
                                                    e();
                                                    this.tv_djw_klan.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                                                    return;
                                                case 914:
                                                    e();
                                                    this.tv_djw_kh.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                                                    return;
                                                case 915:
                                                    break;
                                                default:
                                                    switch (a2) {
                                                        case 934:
                                                            if (this.llDjwConnectSuccess.getVisibility() == 0) {
                                                                this.llOpenGl.setVisibility(0);
                                                                return;
                                                            }
                                                            return;
                                                        case 935:
                                                            this.llOpenGl.setVisibility(8);
                                                            return;
                                                        case 936:
                                                            this.i = false;
                                                            this.tvDjwHpSp.setText("机位\n横屏");
                                                            return;
                                                        case 937:
                                                            this.i = true;
                                                            this.tvDjwHpSp.setText("机位\n竖屏");
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                            }
                                    }
                            }
                    }
                } else {
                    this.viewPhoneHomePageLine.setVisibility(0);
                    this.tvTpSelPhoneHome.setVisibility(0);
                    return;
                }
            }
            e();
            this.tv_djw_kt_off.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            return;
        }
        this.tvTierTop.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.tvTierBottom.setTextColor(glide.w_.a.m.c.p(2131099969));
    }

    public void setService(ControllerService controllerService) {
        this.a = controllerService;
    }

    public void setShowTipCallback(b bVar) {
    }

    public void setShowView(boolean z) {
    }

    public DjwControllerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public DjwControllerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 501;
        this.h = false;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.layout_djw_controller, (ViewGroup) this, true));
        this.llTpTypeSelPop.setVisibility(8);
        this.viewPhoneHomePageLine.setVisibility(8);
        this.tvTpSelPhoneHome.setVisibility(8);
        this.tvDjwZoomIn.setOnTouchListener(this);
        this.tvDjwZoomOut.setOnTouchListener(this);
        this.tvDjwLayerZoomIn.setOnTouchListener(this);
        this.tvDjwLayerZoomOut.setOnTouchListener(this);
        this.tvDjwTopMove.setOnTouchListener(this);
        this.tvDjwBottomMove.setOnTouchListener(this);
        this.tvDjwLeftMove.setOnTouchListener(this);
        this.tvDjwRightMove.setOnTouchListener(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f222f = gradientDrawable;
        gradientDrawable.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable.setColor(Color.parseColor("#2D2744"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.g = gradientDrawable2;
        gradientDrawable2.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable2.setColor(Color.parseColor("#3A325B"));
        this.llDjwNoConnect.setVisibility(0);
        this.llDjwConnectSuccess.setVisibility(8);
        this.llOpenGl.setVisibility(8);
        this.llQuickActionsBtnContainer.setVisibility(8);
        this.ivQuickActions.setImageResource(R.drawable.ic_float_layers_zk);
        this.tvBtnQuickActions.setText("展开");
    }
}
