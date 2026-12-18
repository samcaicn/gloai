package com.luxin.yichuang.pop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FixedPointAdapter;
import com.luxin.yichuang.adapter.LocusAdapter;
import com.luxin.yichuang.adapter.LocusAnimPendantAdapter;
import com.luxin.yichuang.adapter.LocusAnimTierAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.pop.LocusAllPop;
import com.luxin.yichuang.pop.LocusSaveTipPop;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.pop.TipPop;
import glide.a_.c_.m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAnimPop extends BasePopupWindow {
    public final LocusAnimPendantAdapter A;
    public boolean A0;
    public String B;
    public boolean B0;
    public BgBean C;
    public boolean C0;
    public final LocusAnimTierAdapter D;
    public boolean D0;
    public final List<PendantTierBean> E;
    public boolean E0;
    public h1 F;
    public boolean F0;
    public g1 G;
    public String G0;
    public boolean H;
    public String H0;
    public boolean I;
    public long I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public boolean N0;
    public boolean O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public boolean T;
    public boolean T0;
    public boolean U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public int W;
    public boolean W0;
    public int X;
    public LocusEntity X0;
    public int Y;
    public List<BgBean.locusAnimBean> Y0;
    public int Z;
    public boolean Z0;
    public int a0;
    public float a1;
    public int b0;
    public float b1;
    public int c0;
    public long c1;
    public int d0;
    public Timer e0;
    public Timer f0;

    @BindView(R.id.fl_gui_ji)
    public FrameLayout flGuiJi;

    @BindView(R.id.fl_tier_editing)
    public LinearLayout flTierEditing;
    public Timer g0;
    public Timer h0;
    public Timer i0;

    @BindView(R.id.iv_anim_on_off)
    public ImageView ivAnimOnOff;

    @BindView(R.id.iv_locus_help)
    public ImageView ivLocusHelp;

    @BindView(R.id.iv_show_locus)
    public ImageView ivShowLocus;
    public Timer j0;
    public boolean k;
    public Timer k0;
    public TemplateEntity l;
    public final List<BgBean.locusAnimBean> l0;

    @BindView(R.id.ll_all_move)
    public LinearLayout llAllMove;

    @BindView(R.id.ll_anim_on_off)
    public LinearLayout llAnimOnOff;

    @BindView(R.id.ll_fixed_point_data)
    public LinearLayout llFixedPointData;

    @BindView(R.id.ll_follow)
    public LinearLayout llFollow;

    @BindView(R.id.ll_last_tag)
    public LinearLayout llLastTag;

    @BindView(R.id.ll_locus_data)
    public LinearLayout llLocusData;

    @BindView(R.id.ll_mp)
    public LinearLayout llMp;

    @BindView(R.id.ll_next_tag)
    public LinearLayout llNextTag;

    @BindView(R.id.ll_root_view)
    public LinearLayout llRootView;

    @BindView(R.id.ll_sel_fixed_point)
    public LinearLayout llSelFixedPoint;

    @BindView(R.id.ll_sel_locus)
    public LinearLayout llSelLocus;

    @BindView(R.id.ll_tag_init)
    public LinearLayout llTagInit;
    public LSOLayerTouchViewCustom m;
    public final List<BgBean.locusAnimBean> m0;
    public LSOSegmentLiveTest n;
    public final List<BgBean.locusAnimBean> n0;
    public int o;
    public final List<BgBean.locusAnimBean> o0;
    public PendantView p;
    public final List<BgBean.locusAnimBean> p0;
    public final LocusAdapter q;
    public final List<BgBean.locusAnimBean> q0;
    public final List<BgBean.locusAnimBean> r;
    public final List<BgBean.locusAnimBean> r0;

    @BindView(R.id.rv_fixed_point)
    public RecyclerView rvFixedPoint;

    @BindView(R.id.rv_locus)
    public RecyclerView rvLocus;

    @BindView(R.id.rv_pendant)
    public RecyclerView rvPendant;

    @BindView(R.id.rv_tier)
    public RecyclerView rvTier;
    public final FixedPointAdapter s;
    public int s0;

    @BindView(R.id.seek_bar_locus_time)
    public SeekBar seekBarLocusTime;

    @BindView(R.id.switch_anim_loop)
    public Switch switchAnimLoop;

    @BindView(R.id.switch_set_default_anim)
    public Switch switchSetDefaultAnim;
    public boolean t;
    public int t0;

    @BindView(R.id.tv_all_move)
    public TextView tvAllMove;

    @BindView(R.id.tv_anim_loop)
    public TextView tvAnimLoop;

    @BindView(R.id.tv_anim_loop_txt)
    public TextView tvAnimLoopTxt;

    @BindView(R.id.tv_anim_on_off)
    public TextView tvAnimOnOff;

    @BindView(R.id.tv_edit_tier)
    public TextView tvEditTier;

    @BindView(R.id.tv_fixed_point)
    public TextView tvFixedPoint;

    @BindView(R.id.tv_fold)
    public TextView tvFold;

    @BindView(2131364882)
    public TextView tvHint;

    @BindView(R.id.tv_locus)
    public TextView tvLocus;

    @BindView(R.id.tv_locus_name_or_pendant_name)
    public TextView tvLocusNameOrPendantName;

    @BindView(R.id.tv_locus_save_mb)
    public TextView tvLocusSaveMb;

    @BindView(R.id.tv_play_all)
    public TextView tvPlayAll;

    @BindView(R.id.tv_rename)
    public TextView tvRename;

    @BindView(R.id.tv_save)
    public TextView tvSave;

    @BindView(R.id.tv_sel_locus)
    public TextView tvSelLocus;

    @BindView(R.id.tv_set_rx_anim)
    public TextView tvSetRxAnim;

    @BindView(R.id.tv_tag_change)
    public TextView tvTagChange;

    @BindView(R.id.tv_tag_delete)
    public TextView tvTagDelete;

    @BindView(R.id.tv_tag_play)
    public TextView tvTagPlay;

    @BindView(R.id.tv_tag_reset)
    public TextView tvTagReset;

    @BindView(R.id.tv_tag_time)
    public TextView tvTagTime;
    public int u;
    public int u0;
    public boolean v;
    public int v0;

    @BindView(R.id.view_fixed_point)
    public View viewFixedPoint;

    @BindView(R.id.view_locus)
    public View viewLocus;
    public boolean w;
    public int w0;
    public final Handler x;
    public int x0;
    public boolean y;
    public int y0;
    public final List<BgBean.RelevancePendantBean> z;
    public boolean z0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable drawable;
            Drawable drawable2;
            Drawable drawable3;
            Drawable drawable4;
            Drawable drawable5;
            Drawable drawable6;
            Drawable drawable7;
            if (LocusAnimPop.this.i() == null) {
                return;
            }
            LocusAnimPop.this.k2();
            String str = LocusAnimPop.this.B;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case 65:
                    if (str.equals("A")) {
                        c = 0;
                        break;
                    }
                    break;
                case 66:
                    if (str.equals("B")) {
                        c = 1;
                        break;
                    }
                    break;
                case 67:
                    if (str.equals("C")) {
                        c = 2;
                        break;
                    }
                    break;
                case 80:
                    if (str.equals("P")) {
                        c = 3;
                        break;
                    }
                    break;
                case 85:
                    if (str.equals("U")) {
                        c = 4;
                        break;
                    }
                    break;
                case 86:
                    if (str.equals("V")) {
                        c = 5;
                        break;
                    }
                    break;
                case 87:
                    if (str.equals("W")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    if (LocusAnimPop.this.X == 1) {
                        drawable = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable, null, null);
                    LocusAnimPop locusAnimPop = LocusAnimPop.this;
                    locusAnimPop.q3(locusAnimPop.X != 1 ? 336 : 335);
                    break;
                case 1:
                    if (LocusAnimPop.this.Y == 1) {
                        drawable2 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable2 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable2, null, null);
                    LocusAnimPop locusAnimPop2 = LocusAnimPop.this;
                    locusAnimPop2.q3(locusAnimPop2.Y != 1 ? 336 : 335);
                    break;
                case 2:
                    if (LocusAnimPop.this.Z == 1) {
                        drawable3 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable3 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable3.setBounds(0, 0, drawable3.getMinimumWidth(), drawable3.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable3, null, null);
                    LocusAnimPop locusAnimPop3 = LocusAnimPop.this;
                    locusAnimPop3.q3(locusAnimPop3.Z != 1 ? 336 : 335);
                    break;
                case 3:
                    if (LocusAnimPop.this.W == 1) {
                        drawable4 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable4 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable4.setBounds(0, 0, drawable4.getMinimumWidth(), drawable4.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable4, null, null);
                    LocusAnimPop locusAnimPop4 = LocusAnimPop.this;
                    locusAnimPop4.q3(locusAnimPop4.W != 1 ? 336 : 335);
                    break;
                case 4:
                    if (LocusAnimPop.this.a0 == 1) {
                        drawable5 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable5 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable5.setBounds(0, 0, drawable5.getMinimumWidth(), drawable5.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable5, null, null);
                    LocusAnimPop locusAnimPop5 = LocusAnimPop.this;
                    locusAnimPop5.q3(locusAnimPop5.a0 != 1 ? 336 : 335);
                    break;
                case 5:
                    if (LocusAnimPop.this.b0 == 1) {
                        drawable6 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable6 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable6.setBounds(0, 0, drawable6.getMinimumWidth(), drawable6.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable6, null, null);
                    LocusAnimPop locusAnimPop6 = LocusAnimPop.this;
                    locusAnimPop6.q3(locusAnimPop6.b0 != 1 ? 336 : 335);
                    break;
                case 6:
                    if (LocusAnimPop.this.c0 == 1) {
                        drawable7 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_play);
                        LocusAnimPop.this.tvTagPlay.setText("暂停播放");
                    } else {
                        drawable7 = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play);
                        LocusAnimPop.this.tvTagPlay.setText("播放轨迹");
                    }
                    drawable7.setBounds(0, 0, drawable7.getMinimumWidth(), drawable7.getMinimumHeight());
                    LocusAnimPop.this.tvTagPlay.setCompoundDrawables(null, drawable7, null, null);
                    LocusAnimPop locusAnimPop7 = LocusAnimPop.this;
                    locusAnimPop7.q3(locusAnimPop7.c0 != 1 ? 336 : 335);
                    break;
            }
            LocusAnimPop.this.u3();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 extends TypeToken<List<BgBean>> {
        public a0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a1 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f40f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a1 a1Var = a1.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (a1Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public a1(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f40f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f40f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "W")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.c0 = 0;
                    LocusAnimPop.this.T1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.O = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.O = false;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable drawable;
            LocusAnimPop locusAnimPop = LocusAnimPop.this;
            if (locusAnimPop.tvPlayAll == null) {
                return;
            }
            if (locusAnimPop.d0 == 0) {
                if (LocusAnimPop.this.i() == null) {
                    return;
                }
                drawable = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_play_btn);
                LocusAnimPop.this.tvPlayAll.setText("播放全场轨迹");
            } else if (LocusAnimPop.this.d0 != 1) {
                drawable = null;
            } else {
                if (LocusAnimPop.this.i() == null) {
                    return;
                }
                drawable = LocusAnimPop.this.i().getResources().getDrawable(R.drawable.icon_locus_anim_stop_btn);
                LocusAnimPop.this.tvPlayAll.setText("暂停全场轨迹");
            }
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            LocusAnimPop.this.tvPlayAll.setCompoundDrawables(drawable, null, null, null);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 extends TypeToken<List<BgBean.locusAnimBean>> {
        public b0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b1 implements glide.i_.a.a.a.g.d {
        public b1() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            LocusAnimPop locusAnimPop = LocusAnimPop.this;
            locusAnimPop.T3(((PendantTierBean) locusAnimPop.D.getItem(i)).getTierName());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean.locusAnimBean>> {
        public c(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c0 extends TypeToken<List<BgBean.locusAnimBean>> {
        public c0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c1 implements CompoundButton.OnCheckedChangeListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(c1 c1Var) {
            }
        }

        public c1() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (LocusAnimPop.this.X0 != null) {
                    LocusAnimPop.this.X0.setIsLoop(z);
                } else {
                    TemplateEntity B = glide.r_.a.n.g.s.i().B(LocusAnimPop.this.l.getId());
                    if (B != null) {
                        List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a(this).getType());
                        if (list.size() > LocusAnimPop.this.o) {
                            BgBean bgBean = (BgBean) list.get(LocusAnimPop.this.o);
                            if (!TextUtils.equals(LocusAnimPop.this.B, "P")) {
                                PendantCustomEntity j = glide.r_.a.n.d.j(LocusAnimPop.this.B);
                                Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    BgBean.RelevancePendantBean next = it.next();
                                    if (j != null && j.getId().longValue() == next.getId()) {
                                        next.setLoopLocusAnim(z);
                                        break;
                                    }
                                }
                                Iterator<BgBean.RelevancePendantBean> it2 = LocusAnimPop.this.C.getRelevancePendantBeanList().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    BgBean.RelevancePendantBean next2 = it2.next();
                                    if (j != null && j.getId().longValue() == next2.getId()) {
                                        next2.setLoopLocusAnim(z);
                                        break;
                                    }
                                }
                                String str = LocusAnimPop.this.B;
                                str.hashCode();
                                char c = 65535;
                                switch (str.hashCode()) {
                                    case 65:
                                        if (str.equals("A")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 66:
                                        if (str.equals("B")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                    case 67:
                                        if (str.equals("C")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                    case 85:
                                        if (str.equals("U")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 86:
                                        if (str.equals("V")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                    case 87:
                                        if (str.equals("W")) {
                                            c = 5;
                                            break;
                                        }
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        LocusAnimPop.this.R0 = z;
                                        break;
                                    case 1:
                                        LocusAnimPop.this.S0 = z;
                                        break;
                                    case 2:
                                        LocusAnimPop.this.T0 = z;
                                        break;
                                    case 3:
                                        LocusAnimPop.this.U0 = z;
                                        break;
                                    case 4:
                                        LocusAnimPop.this.V0 = z;
                                        break;
                                    case 5:
                                        LocusAnimPop.this.W0 = z;
                                        break;
                                }
                            } else {
                                bgBean.setLoopLocusAnim(z);
                                LocusAnimPop.this.C.setLoopLocusAnim(z);
                                LocusAnimPop.this.Q0 = z;
                            }
                            LocusAnimPop.this.l = glide.r_.a.n.g.s.i().F(bgBean);
                            q.a.a.c.c().l(new glide.r_.a.d.p("sel_pop_bgbean_refresh"));
                            if (LocusAnimPop.this.p != null) {
                                LocusAnimPop.this.p.P(glide.r_.a.n.g.s.i().A(LocusAnimPop.this.C.getThemeId()));
                                LocusAnimPop.this.p.N(LocusAnimPop.this.l, 2);
                            }
                        }
                    }
                }
                LocusAnimPop.this.q.b(z);
                LocusAnimPop.this.q.notifyDataSetChanged();
                LocusAnimPop.this.X1();
                LocusAnimPop.this.q3(z ? 343 : 344);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean.locusAnimBean>> {
        public d(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d0 extends TypeToken<List<BgBean>> {
        public d0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d1 implements CompoundButton.OnCheckedChangeListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(d1 d1Var) {
            }
        }

        public d1() {
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onCheckedChanged(android.widget.CompoundButton r14, boolean r15) {
            /*
                r13 = this;
                boolean r14 = r14.isPressed()
                if (r14 != 0) goto L7
                return
            L7:
                glide.r_.a.n.g.s r14 = glide.r_.a.n.g.s.i()
                com.luxin.yichuang.pop.LocusAnimPop r0 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.template.db.entity.TemplateEntity r0 = com.luxin.yichuang.pop.LocusAnimPop.w1(r0)
                java.lang.Long r0 = r0.getId()
                com.luxin.yichuang.template.db.entity.TemplateEntity r14 = r14.B(r0)
                if (r14 == 0) goto L103
                r0 = 0
                com.google.gson.Gson r1 = glide.w_.a.m.f.c()
                java.lang.String r14 = r14.getBgBeanJson()
                com.luxin.yichuang.pop.LocusAnimPop$d1$a r2 = new com.luxin.yichuang.pop.LocusAnimPop$d1$a
                r2.<init>(r13)
                java.lang.reflect.Type r2 = r2.getType()
                java.lang.Object r14 = r1.fromJson(r14, r2)
                java.util.List r14 = (java.util.List) r14
                int r1 = r14.size()
                com.luxin.yichuang.pop.LocusAnimPop r2 = com.luxin.yichuang.pop.LocusAnimPop.this
                int r2 = com.luxin.yichuang.pop.LocusAnimPop.G1(r2)
                if (r1 <= r2) goto L103
                com.luxin.yichuang.pop.LocusAnimPop r1 = com.luxin.yichuang.pop.LocusAnimPop.this
                int r1 = com.luxin.yichuang.pop.LocusAnimPop.G1(r1)
                java.lang.Object r14 = r14.get(r1)
                com.luxin.yichuang.template.db.entity.BgBean r14 = (com.luxin.yichuang.template.db.entity.BgBean) r14
                com.luxin.yichuang.pop.LocusAnimPop r1 = com.luxin.yichuang.pop.LocusAnimPop.this
                java.lang.String r1 = com.luxin.yichuang.pop.LocusAnimPop.e0(r1)
                java.lang.String r2 = "P"
                boolean r1 = android.text.TextUtils.equals(r1, r2)
                java.lang.String r2 = "use_locus_anim"
                java.lang.String r3 = "no_animation"
                r4 = 1
                r5 = 2
                if (r1 == 0) goto L72
                java.util.List r1 = r14.getLocusAnimBeanList()
                int r1 = r1.size()
                if (r1 < r5) goto Lb4
                if (r15 == 0) goto L6c
                goto L6d
            L6c:
                r2 = r3
            L6d:
                r14.setrXtransitionsSel(r2)
            L70:
                r0 = 1
                goto Lb4
            L72:
                com.luxin.yichuang.pop.LocusAnimPop r1 = com.luxin.yichuang.pop.LocusAnimPop.this
                java.lang.String r1 = com.luxin.yichuang.pop.LocusAnimPop.e0(r1)
                com.luxin.yichuang.template.db.entity.PendantCustomEntity r1 = glide.r_.a.n.d.j(r1)
                if (r1 == 0) goto Lb4
                java.util.List r6 = r14.getRelevancePendantBeanList()
                java.util.Iterator r6 = r6.iterator()
            L86:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto Lb4
                java.lang.Object r7 = r6.next()
                com.luxin.yichuang.template.db.entity.BgBean$RelevancePendantBean r7 = (com.luxin.yichuang.template.db.entity.BgBean.RelevancePendantBean) r7
                java.lang.Long r8 = r1.getId()
                long r8 = r8.longValue()
                long r10 = r7.getId()
                int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r12 != 0) goto L86
                java.util.List r1 = r7.getLocusAnimBeanList()
                int r1 = r1.size()
                if (r1 < r5) goto Lb4
                if (r15 == 0) goto Laf
                goto Lb0
            Laf:
                r2 = r3
            Lb0:
                r7.setTransitionsSel(r2)
                goto L70
            Lb4:
                if (r0 == 0) goto L103
                com.luxin.yichuang.pop.LocusAnimPop r15 = com.luxin.yichuang.pop.LocusAnimPop.this
                glide.r_.a.n.g.s r0 = glide.r_.a.n.g.s.i()
                com.luxin.yichuang.template.db.entity.TemplateEntity r14 = r0.F(r14)
                com.luxin.yichuang.pop.LocusAnimPop.y1(r15, r14)
                q.a.a.c r14 = q.a.a.c.c()
                glide.r_.a.d.p r15 = new glide.r_.a.d.p
                java.lang.String r0 = "sel_pop_bgbean_refresh"
                r15.<init>(r0)
                r14.l(r15)
                com.luxin.yichuang.pop.LocusAnimPop r14 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.view.PendantView r14 = com.luxin.yichuang.pop.LocusAnimPop.s0(r14)
                if (r14 == 0) goto L103
                com.luxin.yichuang.pop.LocusAnimPop r14 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.view.PendantView r14 = com.luxin.yichuang.pop.LocusAnimPop.s0(r14)
                glide.r_.a.n.g.s r15 = glide.r_.a.n.g.s.i()
                com.luxin.yichuang.pop.LocusAnimPop r0 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.template.db.entity.BgBean r0 = com.luxin.yichuang.pop.LocusAnimPop.H1(r0)
                long r0 = r0.getThemeId()
                com.luxin.yichuang.template.db.entity.TemplateEntity r15 = r15.A(r0)
                r14.P(r15)
                com.luxin.yichuang.pop.LocusAnimPop r14 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.view.PendantView r14 = com.luxin.yichuang.pop.LocusAnimPop.s0(r14)
                com.luxin.yichuang.pop.LocusAnimPop r15 = com.luxin.yichuang.pop.LocusAnimPop.this
                com.luxin.yichuang.template.db.entity.TemplateEntity r15 = com.luxin.yichuang.pop.LocusAnimPop.w1(r15)
                r14.N(r15, r5)
            L103:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.d1.onCheckedChanged(android.widget.CompoundButton, boolean):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TypeToken<List<BgBean.locusAnimBean>> {
        public e(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f41f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ List l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.b3(locusAnimPop.C, true);
            }
        }

        public e0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, List list, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f41f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = list;
            this.m = fArr;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
        
            if (r5 < r12) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
        @Override // java.util.TimerTask, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 496
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.e0.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e1 extends TypeToken<List<BgBean.locusAnimBean>> {
        public e1(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<BgBean.locusAnimBean>> {
        public f(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f42f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ List l;
        public final /* synthetic */ boolean m;
        public final /* synthetic */ float[] n;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f0 f0Var = f0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (f0Var.m) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public f0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, List list, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f42f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = list;
            this.m = z;
            this.n = fArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
        @Override // java.util.TimerTask, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 353
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.f0.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f1 extends TypeToken<List<BgBean.locusAnimBean>> {
        public f1(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<BgBean.locusAnimBean>> {
        public g(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g0 implements View.OnTouchListener {
        public g0(LocusAnimPop locusAnimPop) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g1 {
        String a();

        boolean b(String str);

        void c(List<BgBean.locusAnimBean> list, String str, boolean z);

        void d(LocusEntity locusEntity);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<BgBean>> {
        public h(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h0 extends TypeToken<List<BgBean>> {
        public h0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h1 {
        void a(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<BgBean.locusAnimBean>> {
        public i(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i0 implements Runnable {
        public i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LocusAnimPop.this.i() == null) {
                return;
            }
            LocusAnimPop.this.u3();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<BgBean.locusAnimBean>> {
        public j(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j0 extends TypeToken<List<BgBean.locusAnimBean>> {
        public j0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.b {
        public k() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            switch (view.getId()) {
                case R.id.tv_anim_time /* 2131364342 */:
                    if (LocusAnimPop.this.e2() != i) {
                        LocusAnimPop locusAnimPop = LocusAnimPop.this;
                        locusAnimPop.o3(i, 1, locusAnimPop.B);
                        glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
                        if (((BgBean.locusAnimBean) LocusAnimPop.this.r.get(i)).isSelTag()) {
                            yVar.l(i);
                        } else {
                            yVar.l(-1);
                        }
                        q.a.a.c.c().l(yVar);
                    }
                    LocusAnimPop.this.tvTagTime.performClick();
                    return;
                case R.id.tv_anim_time_end /* 2131364343 */:
                    if (LocusAnimPop.this.e2() != 0) {
                        LocusAnimPop locusAnimPop2 = LocusAnimPop.this;
                        locusAnimPop2.o3(0, 1, locusAnimPop2.B);
                        glide.r_.a.d.y yVar2 = new glide.r_.a.d.y(2);
                        if (((BgBean.locusAnimBean) LocusAnimPop.this.r.get(i)).isSelTag()) {
                            yVar2.l(i);
                        } else {
                            yVar2.l(-1);
                        }
                        q.a.a.c.c().l(yVar2);
                    }
                    LocusAnimPop.this.tvTagTime.performClick();
                    return;
                case R.id.tv_start /* 2131365409 */:
                case R.id.tv_tag /* 2131365428 */:
                    LocusAnimPop locusAnimPop3 = LocusAnimPop.this;
                    locusAnimPop3.o3(i, 1, locusAnimPop3.B);
                    glide.r_.a.d.y yVar3 = new glide.r_.a.d.y(2);
                    if (((BgBean.locusAnimBean) LocusAnimPop.this.r.get(i)).isSelTag()) {
                        yVar3.l(i);
                    } else {
                        yVar3.l(-1);
                    }
                    q.a.a.c.c().l(yVar3);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k0 extends TypeToken<List<BgBean>> {
        public k0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends TypeToken<List<BgBean.locusAnimBean>> {
        public l(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l0 extends TypeToken<List<BgBean.locusAnimBean>> {
        public l0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends TypeToken<List<BgBean.locusAnimBean>> {
        public m(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m0 extends TypeToken<List<BgBean.locusAnimBean>> {
        public m0(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n extends TypeToken<List<BgBean>> {
        public n(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n0 implements Runnable {
        public final /* synthetic */ int a;

        public n0(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocusAnimPop locusAnimPop = LocusAnimPop.this;
            if (locusAnimPop.tvTagPlay == null) {
                return;
            }
            locusAnimPop.q.notifyDataSetChanged();
            LocusAnimPop.this.rvLocus.scrollToPosition(this.a);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.a);
            q.a.a.c.c().l(yVar);
            LocusAnimPop.this.p3();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.w_.a.i.b.a {
        public final /* synthetic */ LocusSaveAsPop a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean.locusAnimBean>> {
            public a(o oVar) {
            }
        }

        public o(LocusSaveAsPop locusSaveAsPop) {
            this.a = locusSaveAsPop;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String a2 = this.a.a();
            if (LocusAnimPop.this.G.b(a2)) {
                List<BgBean.locusAnimBean> list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(LocusAnimPop.this.r), new a(this).getType());
                Iterator<BgBean.locusAnimBean> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setSelTag(false);
                }
                LocusAnimPop.this.G.c(list, a2, LocusAnimPop.this.switchAnimLoop.isChecked());
                this.a.dismiss();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f43f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.W2(locusAnimPop.C, true);
            }
        }

        public o0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f43f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.X != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f43f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "A")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.N1();
                try {
                    if (LocusAnimPop.this.m0.size() > 0) {
                        LocusAnimPop.this.m0.remove(0);
                    }
                    if (LocusAnimPop.this.m0.size() <= 0) {
                        LocusAnimPop.this.X = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.R0 && !LocusAnimPop.this.Q) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("A");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("A");
                    LocusAnimPop.g1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.m0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.M2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.X = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("A");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements LocusAllPop.d {
        public p() {
        }

        @Override // com.luxin.yichuang.pop.LocusAllPop.d
        public void a(LocusEntity locusEntity) {
            LocusAnimPop.this.llRootView.setVisibility(0);
            LocusAnimPop.this.Y1(locusEntity);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f44f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.Y2(locusAnimPop.C, true);
            }
        }

        public p0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f44f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.Y != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f44f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "B")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.O1();
                try {
                    if (LocusAnimPop.this.n0.size() > 0) {
                        LocusAnimPop.this.n0.remove(0);
                    }
                    if (LocusAnimPop.this.n0.size() <= 0) {
                        LocusAnimPop.this.Y = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.S0 && !LocusAnimPop.this.R) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("B");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("B");
                    LocusAnimPop.j1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.n0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.N2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.Y = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("B");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        public q(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                glide.w_.a.m.b.f("轨迹名称不能为空");
                return;
            }
            boolean z = !a.equals(LocusAnimPop.this.X0.getLocusAnimName());
            Iterator<LocusEntity> it = glide.r_.a.n.g.k.c().g().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getLocusAnimName(), a)) {
                    glide.w_.a.m.b.f("轨迹名称已经存在");
                    return;
                }
            }
            if (!z) {
                this.a.dismiss();
                return;
            }
            LocusAnimPop.this.X0.setLocusAnimName(a);
            LocusAnimPop.this.tvLocusNameOrPendantName.setText(a);
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f45f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.d3(locusAnimPop.C, true);
            }
        }

        public q0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f45f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.a0 != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f45f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "U")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.R1();
                try {
                    if (LocusAnimPop.this.p0.size() > 0) {
                        LocusAnimPop.this.p0.remove(0);
                    }
                    if (LocusAnimPop.this.p0.size() <= 0) {
                        LocusAnimPop.this.a0 = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.U0 && !LocusAnimPop.this.T) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("U");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("U");
                    LocusAnimPop.n1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.p0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.P2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.a0 = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("U");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements glide.w_.a.i.b.a {
        public r() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LocusAnimPop.this.D3(true);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r0 implements glide.i_.a.a.a.g.d {
        public r0() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            LocusAnimPop locusAnimPop = LocusAnimPop.this;
            locusAnimPop.n3((BgBean.RelevancePendantBean) locusAnimPop.A.getItem(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends TypeToken<List<BgBean.locusAnimBean>> {
        public s(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f46f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.e3(locusAnimPop.C, true);
            }
        }

        public s0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f46f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.b0 != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f46f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "V")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.S1();
                try {
                    if (LocusAnimPop.this.q0.size() > 0) {
                        LocusAnimPop.this.q0.remove(0);
                    }
                    if (LocusAnimPop.this.q0.size() <= 0) {
                        LocusAnimPop.this.b0 = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.V0 && !LocusAnimPop.this.U) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("V");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("V");
                    LocusAnimPop.q1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.q0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.Q2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.b0 = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("V");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements LocusSaveTipPop.a {
        public t() {
        }

        @Override // com.luxin.yichuang.pop.LocusSaveTipPop.a
        public void a(int i) {
            if (i == 2131365090) {
                LocusAnimPop.this.T2();
                if (LocusAnimPop.this.X0 != null) {
                    LocusAnimPop.this.f();
                    return;
                }
                return;
            }
            if (i != 2131365580) {
                return;
            }
            LocusAnimPop.this.C.setLoopLocusAnim(LocusAnimPop.this.X0.getIsLoop());
            LocusAnimPop.this.i3(true);
            if (LocusAnimPop.this.X0 != null) {
                LocusAnimPop.this.f();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f47f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.f3(locusAnimPop.C, true);
            }
        }

        public t0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f47f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.c0 != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f47f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "W")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.T1();
                try {
                    if (LocusAnimPop.this.r0.size() > 0) {
                        LocusAnimPop.this.r0.remove(0);
                    }
                    if (LocusAnimPop.this.r0.size() <= 0) {
                        LocusAnimPop.this.c0 = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.W0 && !LocusAnimPop.this.V) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("W");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("W");
                    LocusAnimPop.t1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.r0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.R2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.c0 = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("W");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements View.OnClickListener {
        public final /* synthetic */ BgBean.locusAnimBean a;

        public u(BgBean.locusAnimBean locusanimbean) {
            this.a = locusanimbean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = (String) view.getTag();
            if (TextUtils.isEmpty(str)) {
                glide.w_.a.m.b.f("请输入时长");
                return;
            }
            float parseFloat = Float.parseFloat(str);
            if (parseFloat > 30.0f) {
                glide.w_.a.m.b.f("最多输入30秒");
                return;
            }
            this.a.setAnimTime(parseFloat);
            this.a.setCreateTime(System.currentTimeMillis());
            LocusAnimPop.this.q.notifyDataSetChanged();
            LocusAnimPop.this.h3();
            LocusAnimPop.this.v = true;
            LocusAnimPop.this.q3(340);
            LocusAnimPop.this.X1();
            LocusAnimPop.this.g3();
            LocusAnimPop.this.p3();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f48f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float[] l;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                    seekBar.setProgress(seekBar.getProgress() + 15);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.Z2(locusAnimPop.C, true);
            }
        }

        public u0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f48f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var;
            if (LocusAnimPop.this.Z != 1 || (m1Var = this.a) == null) {
                return;
            }
            float I = m1Var.I() + this.b;
            float H = this.a.H() + this.c;
            float O = this.a.O() + this.d;
            float P = this.a.P() + this.e;
            float Q = this.a.Q();
            float f2 = this.f48f;
            float f3 = Q + f2;
            float f4 = this.b;
            if (f4 > 0.0f) {
                float f5 = this.g;
                if (I > f5 || H > this.h) {
                    H = this.h;
                    I = f5;
                }
            }
            if (f4 < 0.0f) {
                float f6 = this.g;
                if (I < f6 || H < this.h) {
                    H = this.h;
                    I = f6;
                }
            }
            float f7 = this.d;
            if (f7 > 0.0f) {
                float f8 = this.i;
                if (O > f8) {
                    O = f8;
                }
            }
            float f9 = this.e;
            if (f9 > 0.0f) {
                float f10 = this.j;
                if (P > f10) {
                    P = f10;
                }
            }
            if (f7 < 0.0f) {
                float f11 = this.i;
                if (O < f11) {
                    O = f11;
                }
            }
            if (f9 < 0.0f) {
                float f12 = this.j;
                if (P < f12) {
                    P = f12;
                }
            }
            if (f2 > 0.0f) {
                float f13 = this.k;
                if (f3 > f13) {
                    f3 = f13;
                }
            }
            if (f2 < 0.0f) {
                float f14 = this.k;
                if (f3 < f14) {
                    f3 = f14;
                }
            }
            this.a.B0(f3);
            this.a.D0(I, H);
            this.a.k0(O, P);
            if (TextUtils.equals(LocusAnimPop.this.B, "C")) {
                LocusAnimPop.this.x.post(new a());
            }
            float[] fArr = this.l;
            fArr[0] = fArr[0] - 15.0f;
            if (fArr[0] <= 0.0f) {
                LocusAnimPop.this.P1();
                try {
                    if (LocusAnimPop.this.o0.size() > 0) {
                        LocusAnimPop.this.o0.remove(0);
                    }
                    if (LocusAnimPop.this.o0.size() <= 0) {
                        LocusAnimPop.this.Z = 0;
                        LocusAnimPop.this.J3();
                        if (LocusAnimPop.this.T0 && !LocusAnimPop.this.S) {
                            LocusAnimPop.this.x.post(new b());
                            return;
                        } else {
                            LocusAnimPop.this.W3();
                            LocusAnimPop.this.a3("C");
                            return;
                        }
                    }
                    LocusAnimPop.this.c3("C");
                    LocusAnimPop.x1(LocusAnimPop.this);
                    float I2 = this.a.I();
                    float R = this.a.R();
                    float O2 = this.a.O();
                    float P2 = this.a.P();
                    float Q2 = this.a.Q();
                    BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) LocusAnimPop.this.o0.get(0);
                    LocusAnimPop.this.U1(locusanimbean);
                    LocusAnimPop.this.O2(locusanimbean.getAnimTimeLong(), this.a, I2, R, O2, P2, Q2, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                } catch (Exception unused) {
                    LocusAnimPop.this.Z = 0;
                    LocusAnimPop.this.J3();
                    LocusAnimPop.this.a3("C");
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements glide.i_.a.a.a.g.b {
        public v() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id == 2131362266 || id == 2131362770) {
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                locusAnimPop.o3(i, 2, locusAnimPop.B);
                glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
                if (((BgBean.locusAnimBean) LocusAnimPop.this.r.get(i)).isSelTag()) {
                    yVar.l(i);
                } else {
                    yVar.l(-1);
                }
                q.a.a.c.c().l(yVar);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f49f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v0 v0Var = v0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (v0Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public v0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f49f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f49f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "A")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.X = 0;
                    LocusAnimPop.this.N1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.J = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.J = false;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements glide.w_.a.i.b.a {
        public w() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LocusAnimPop.this.c4();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f50f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                w0 w0Var = w0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (w0Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public w0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f50f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f50f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "B")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.Y = 0;
                    LocusAnimPop.this.O1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.K = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.K = false;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements glide.w_.a.i.b.a {
        public x() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LocusAnimPop.this.M1();
            LocusAnimPop.this.r.clear();
            LocusAnimPop.this.q.notifyDataSetChanged();
            LocusAnimPop.this.g3();
            LocusAnimPop.this.h3();
            LocusAnimPop.this.v = true;
            LocusAnimPop.this.q3(340);
            LocusAnimPop.this.p3();
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(3);
            yVar.j(LocusAnimPop.this.r);
            yVar.l(-1);
            q.a.a.c.c().l(yVar);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f51f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                x0 x0Var = x0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (x0Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public x0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f51f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f51f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "C")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.Z = 0;
                    LocusAnimPop.this.P1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.L = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.L = false;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y extends TypeToken<List<BgBean.locusAnimBean>> {
        public y(LocusAnimPop locusAnimPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f52f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                y0 y0Var = y0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (y0Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public y0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f52f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f52f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "U")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.a0 = 0;
                    LocusAnimPop.this.R1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.M = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.M = false;
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements glide.w_.a.i.b.a {
        public z() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LocusAnimPop.this.tvSave.performClick();
            if (LocusAnimPop.this.X0 == null) {
                LocusAnimPop.this.f();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            LocusAnimPop.this.T2();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z0 extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f53f;
        public final /* synthetic */ float g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ float[] m;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                z0 z0Var = z0.this;
                LocusAnimPop locusAnimPop = LocusAnimPop.this;
                if (locusAnimPop.tvTagPlay != null) {
                    if (z0Var.l) {
                        locusAnimPop.seekBarLocusTime.setProgress(r0.getProgress() - 15);
                    } else {
                        SeekBar seekBar = locusAnimPop.seekBarLocusTime;
                        seekBar.setProgress(seekBar.getProgress() + 15);
                    }
                }
            }
        }

        public z0(m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, float[] fArr) {
            this.a = m1Var;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f53f = f6;
            this.g = f7;
            this.h = f8;
            this.i = f9;
            this.j = f10;
            this.k = f11;
            this.l = z;
            this.m = fArr;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float I = m1Var.I() + this.b;
                float H = this.a.H() + this.c;
                float O = this.a.O() + this.d;
                float P = this.a.P() + this.e;
                float Q = this.a.Q();
                float f2 = this.f53f;
                float f3 = Q + f2;
                float f4 = this.b;
                if (f4 > 0.0f) {
                    float f5 = this.g;
                    if (I > f5 || H > this.h) {
                        H = this.h;
                        I = f5;
                    }
                }
                if (f4 < 0.0f) {
                    float f6 = this.g;
                    if (I < f6 || H < this.h) {
                        H = this.h;
                        I = f6;
                    }
                }
                float f7 = this.d;
                if (f7 > 0.0f) {
                    float f8 = this.i;
                    if (O > f8) {
                        O = f8;
                    }
                }
                float f9 = this.e;
                if (f9 > 0.0f) {
                    float f10 = this.j;
                    if (P > f10) {
                        P = f10;
                    }
                }
                if (f7 < 0.0f) {
                    float f11 = this.i;
                    if (O < f11) {
                        O = f11;
                    }
                }
                if (f9 < 0.0f) {
                    float f12 = this.j;
                    if (P < f12) {
                        P = f12;
                    }
                }
                if (f2 > 0.0f) {
                    float f13 = this.k;
                    if (f3 > f13) {
                        f3 = f13;
                    }
                }
                if (f2 < 0.0f) {
                    float f14 = this.k;
                    if (f3 < f14) {
                        f3 = f14;
                    }
                }
                this.a.B0(f3);
                this.a.D0(I, H);
                this.a.k0(O, P);
                if (TextUtils.equals(LocusAnimPop.this.B, "V")) {
                    LocusAnimPop.this.x.post(new a());
                }
                float[] fArr = this.m;
                fArr[0] = fArr[0] - 15.0f;
                if (fArr[0] <= 0.0f) {
                    LocusAnimPop.this.b0 = 0;
                    LocusAnimPop.this.S1();
                    try {
                        this.a.D0(this.g, this.h);
                        this.a.k0(this.i, this.j);
                        this.a.B0(this.k);
                        LocusAnimPop.this.N = false;
                        LocusAnimPop.this.W3();
                    } catch (Exception unused) {
                        LocusAnimPop.this.N = false;
                    }
                }
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public LocusAnimPop(Context context) {
        super(context);
        this.k = false;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        this.t = true;
        this.y = false;
        ArrayList arrayList2 = new ArrayList();
        this.z = arrayList2;
        this.B = "P";
        ArrayList arrayList3 = new ArrayList();
        this.E = arrayList3;
        this.H = true;
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.z0 = true;
        this.A0 = true;
        this.B0 = true;
        this.C0 = true;
        this.D0 = true;
        this.E0 = true;
        this.F0 = true;
        this.G0 = "";
        this.I0 = -2L;
        this.Y0 = new ArrayList();
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.tvLocus.setTextColor(glide.w_.a.m.c.p(2131099838));
        this.viewLocus.setVisibility(0);
        this.tvFixedPoint.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.viewFixedPoint.setVisibility(4);
        this.llLocusData.setVisibility(0);
        this.llFixedPointData.setVisibility(8);
        LocusAdapter locusAdapter = new LocusAdapter(arrayList);
        this.q = locusAdapter;
        locusAdapter.addChildClickViewIds(new int[]{R.id.tv_tag, R.id.tv_start, R.id.tv_anim_time, R.id.tv_anim_time_end});
        locusAdapter.setOnItemChildClickListener(new k());
        this.rvLocus.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvLocus.setAdapter(locusAdapter);
        FixedPointAdapter fixedPointAdapter = new FixedPointAdapter(arrayList);
        this.s = fixedPointAdapter;
        fixedPointAdapter.addChildClickViewIds(new int[]{R.id.fl_tag_name, R.id.iv_tag});
        fixedPointAdapter.setOnItemChildClickListener(new v());
        this.rvFixedPoint.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvFixedPoint.setAdapter(fixedPointAdapter);
        this.seekBarLocusTime.setOnTouchListener(new g0(this));
        this.x = ((BaseActivity) i()).m();
        LocusAnimPendantAdapter locusAnimPendantAdapter = new LocusAnimPendantAdapter(arrayList2);
        this.A = locusAnimPendantAdapter;
        locusAnimPendantAdapter.setOnItemClickListener(new r0());
        this.rvPendant.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvPendant.setAdapter(locusAnimPendantAdapter);
        LocusAnimTierAdapter locusAnimTierAdapter = new LocusAnimTierAdapter(R.layout.item_locus_anim_tier, arrayList3);
        this.D = locusAnimTierAdapter;
        locusAnimTierAdapter.d(this.B);
        locusAnimTierAdapter.setOnItemClickListener(new b1());
        this.rvTier.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        this.rvTier.setAdapter(locusAnimTierAdapter);
        this.switchAnimLoop.setOnCheckedChangeListener(new c1());
        this.switchSetDefaultAnim.setOnCheckedChangeListener(new d1());
    }

    public static /* synthetic */ int X0(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.s0;
        locusAnimPop.s0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int g1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.t0;
        locusAnimPop.t0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int j1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.u0;
        locusAnimPop.u0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int n1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.w0;
        locusAnimPop.w0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int q1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.x0;
        locusAnimPop.x0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int t1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.y0;
        locusAnimPop.y0 = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int x1(LocusAnimPop locusAnimPop) {
        int i2 = locusAnimPop.v0;
        locusAnimPop.v0 = i2 + 1;
        return i2;
    }

    public final void A2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("V")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("V");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "V")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.x0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.x0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.x0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "V")) {
                    this.r.get(this.x0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.x0 = 0;
            } else {
                this.x0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.x0 == 0) {
                if (TextUtils.equals(this.B, "V")) {
                    this.r.get(this.x0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.x0 = 0;
                if (TextUtils.equals(this.B, "V")) {
                    this.r.get(this.x0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.x0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "V")) {
                    this.r.get(this.x0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.x0 = 0;
            } else {
                this.x0 = i6 + 1;
            }
        }
        this.b0 = 0;
        if (TextUtils.equals(this.B, "V")) {
            int i7 = this.x0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.x0).setSelTag(false);
                int i8 = this.x0 - 1;
                this.x0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.x0).setSelTag(false);
                int i9 = this.x0 + 1;
                this.x0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.x0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.x0);
            q.a.a.c.c().l(yVar);
        }
        S1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.x0);
        m1 l2 = glide.r_.a.p.x.l("V");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.x0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.E0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "V")) {
                h3();
            }
            W3();
        } else {
            K2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    public void A3(TemplateEntity templateEntity, BgBean bgBean, int i2) {
        glide.w_.a.m.a.b("aatt", "轨迹——setData");
        M1();
        this.l = templateEntity;
        this.o = i2;
        this.C = bgBean;
        this.E.clear();
        this.H0 = bgBean.getTierRelation();
        this.flTierEditing.setVisibility(0);
        if (!templateEntity.getFinalIsYanBo()) {
            this.H0 = "P";
            this.flTierEditing.setVisibility(8);
        }
        for (String str : glide.r_.a.p.d0.d(this.H0)) {
            PendantTierBean pendantTierBean = new PendantTierBean();
            pendantTierBean.setTierName(str);
            this.E.add(pendantTierBean);
        }
        this.D.d(this.B);
        this.D.notifyDataSetChanged();
        Iterator<BgBean.locusAnimBean> it = bgBean.getLocusAnimBeanList().iterator();
        while (it.hasNext()) {
            it.next().setSelTag(false);
        }
        Iterator<BgBean.RelevancePendantBean> it2 = bgBean.getRelevancePendantBeanList().iterator();
        while (it2.hasNext()) {
            Iterator<BgBean.locusAnimBean> it3 = it2.next().getLocusAnimBeanList().iterator();
            while (it3.hasNext()) {
                it3.next().setSelTag(false);
            }
        }
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        U3();
        l3();
    }

    public final void B2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("W")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("W");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "W")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.y0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.y0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.y0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "W")) {
                    this.r.get(this.y0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.y0 = 0;
            } else {
                this.y0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.y0 == 0) {
                if (TextUtils.equals(this.B, "W")) {
                    this.r.get(this.y0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.y0 = 0;
                if (TextUtils.equals(this.B, "W")) {
                    this.r.get(this.y0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.y0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "W")) {
                    this.r.get(this.y0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.y0 = 0;
            } else {
                this.y0 = i6 + 1;
            }
        }
        this.c0 = 0;
        if (TextUtils.equals(this.B, "W")) {
            int i7 = this.y0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.y0).setSelTag(false);
                int i8 = this.y0 - 1;
                this.y0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.y0).setSelTag(false);
                int i9 = this.y0 + 1;
                this.y0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.y0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.y0);
            q.a.a.c.c().l(yVar);
        }
        T1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.y0);
        m1 l2 = glide.r_.a.p.x.l("W");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.y0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.F0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "W")) {
                h3();
            }
            W3();
        } else {
            L2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    public void B3(TemplateEntity templateEntity, BgBean bgBean, int i2) {
        this.l = templateEntity;
        this.o = i2;
        this.C = bgBean;
        if (o()) {
            if (TextUtils.equals("P", this.B)) {
                bgBean.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new c(this).getType()));
            }
            g3();
        }
    }

    public final void C2(String str, boolean z2) {
        boolean z3 = this.t;
        if (z2) {
            z3 = false;
        }
        if (z3 || TextUtils.equals(str, "all")) {
            y2(0);
            v2(0);
            w2(0);
            x2(0);
            z2(0);
            A2(0);
            B2(0);
            return;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                v2(0);
                return;
            case 1:
                w2(0);
                return;
            case 2:
                x2(0);
                return;
            case 3:
                y2(0);
                return;
            case 4:
                z2(0);
                return;
            case 5:
                A2(0);
                return;
            case 6:
                B2(0);
                return;
            default:
                return;
        }
    }

    public void C3(String str) {
        this.B = str;
        this.D.d(str);
    }

    public void D2() {
        m1 l2;
        if (TextUtils.equals("P", this.B)) {
            l2 = this.n.getCameraLayer();
        } else {
            l2 = glide.r_.a.p.x.l(this.B);
            if (l2 == null) {
                glide.w_.a.m.b.f("请先选择挂件");
                return;
            }
        }
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null) {
            lSOLayerTouchViewCustom.i0(true, l2);
        }
    }

    public final void D3(boolean z2) {
        String w2 = glide.r_.a.n.d.w(this.C.getFollowInfo(), this.B, z2 ? 1 : 0);
        if (!TextUtils.isEmpty(w2)) {
            this.C.setFollowInfo(w2);
            glide.r_.a.n.g.s.i().F(this.C);
            q.a.a.c.c().l(new glide.r_.a.d.p("sel_pop_bgbean_refresh"));
        }
        glide.r_.a.n.d.q(this.C.getFollowInfo());
        if (glide.r_.a.n.d.u(this.B)) {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel);
        } else {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel_un);
        }
        PendantView pendantView = this.p;
        if (pendantView != null) {
            pendantView.Q();
        }
    }

    public void E2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        Q1();
        List<m1> j3 = glide.r_.a.p.x.j();
        this.e0 = new Timer();
        this.e0.schedule(new e0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, j3, new float[]{f12}), 0L, 15L);
    }

    public final void E3(boolean z2) {
        TextView textView = this.tvAnimLoop;
        if (textView == null) {
            return;
        }
        if (z2) {
            textView.setText("轨迹循环播放已开启");
            this.tvAnimLoop.setBackgroundResource(R.drawable.shape_locus_anim_loop_on2);
            this.switchAnimLoop.setChecked(true);
        } else {
            textView.setText("轨迹循环播放已关闭");
            this.tvAnimLoop.setBackgroundResource(R.drawable.shape_locus_anim_loop_off);
            this.switchAnimLoop.setChecked(false);
        }
        this.q.b(z2);
        q3(z2 ? 343 : 344);
    }

    public void F2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.I = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.W = 0;
        Q1();
        this.e0 = new Timer();
        this.e0.schedule(new f0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, glide.r_.a.p.x.j(), z2, new float[]{f12}), 0L, 15L);
    }

    public void F3(LocusEntity locusEntity) {
        this.X0 = locusEntity;
        if (locusEntity != null) {
            this.B = "P";
            this.tvPlayAll.setVisibility(8);
            this.tvLocusNameOrPendantName.setText(locusEntity.getLocusAnimName());
            this.r.clear();
            if (!TextUtils.isEmpty(locusEntity.getLocusBeanListJson())) {
                this.r.addAll((List) glide.w_.a.m.f.c().fromJson(locusEntity.getLocusBeanListJson(), new d(this).getType()));
            }
            E3(this.X0.getIsLoop());
            p3();
        }
    }

    public void G2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.J = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.X = 0;
        N1();
        this.f0 = new Timer();
        this.f0.schedule(new v0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public void G3(g1 g1Var) {
        this.G = g1Var;
    }

    public void H2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.K = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.Y = 0;
        O1();
        this.g0 = new Timer();
        this.g0.schedule(new w0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public void H3(h1 h1Var) {
        this.F = h1Var;
    }

    public void I2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.L = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.Z = 0;
        P1();
        this.h0 = new Timer();
        this.h0.schedule(new x0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public void I3(PendantView pendantView) {
        this.p = pendantView;
    }

    public void J2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.M = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.a0 = 0;
        R1();
        this.i0 = new Timer();
        this.i0.schedule(new y0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public final void J3() {
        this.x.post(new a());
    }

    public final void K1() {
        if (this.H) {
            this.llAnimOnOff.setBackgroundResource(R.drawable.sel_click_pendant_adjust_bg_22);
            this.ivAnimOnOff.setImageResource(R.drawable.icon_locus_anim_on);
            this.tvAnimOnOff.setText("已开动画");
        } else {
            this.llAnimOnOff.setBackgroundResource(R.drawable.sel_click_pendant_adjust_bg2_22);
            this.ivAnimOnOff.setImageResource(R.drawable.icon_locus_anim_off);
            this.tvAnimOnOff.setText("已关动画");
        }
        q3(this.H ? 337 : 338);
        u3();
    }

    public void K2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.N = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.b0 = 0;
        S1();
        this.j0 = new Timer();
        this.j0.schedule(new z0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public void K3(boolean z2) {
        this.Q = z2;
    }

    public final void L1(BgBean.locusAnimBean locusanimbean) {
        boolean z2;
        String str = "位置" + this.u;
        Iterator<BgBean.locusAnimBean> it = this.r.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (TextUtils.equals(it.next().getTagName(), str)) {
                z2 = true;
                break;
            }
        }
        if (!z2) {
            locusanimbean.setTagName(str);
        } else {
            this.u++;
            L1(locusanimbean);
        }
    }

    public void L2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z2) {
        this.O = true;
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        this.c0 = 0;
        T1();
        this.k0 = new Timer();
        this.k0.schedule(new a1(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, z2, new float[]{f12}), 0L, 15L);
    }

    public void L3(boolean z2) {
        this.R = z2;
    }

    public void M1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        Q1();
        N1();
        O1();
        P1();
        R1();
        S1();
        T1();
    }

    public void M2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        N1();
        this.f0 = new Timer();
        this.f0.schedule(new o0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void M3(boolean z2) {
        this.S = z2;
    }

    public void N1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.f0;
        if (timer != null) {
            timer.cancel();
            this.f0 = null;
        }
    }

    public void N2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        O1();
        this.g0 = new Timer();
        this.g0.schedule(new p0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void N3(boolean z2) {
        this.P = z2;
    }

    public void O1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.g0;
        if (timer != null) {
            timer.cancel();
            this.g0 = null;
        }
    }

    public void O2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        P1();
        this.h0 = new Timer();
        this.h0.schedule(new u0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void O3(boolean z2) {
        this.T = z2;
    }

    public void P1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.h0;
        if (timer != null) {
            timer.cancel();
            this.h0 = null;
        }
    }

    public void P2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        R1();
        this.i0 = new Timer();
        this.i0.schedule(new q0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void P3(boolean z2) {
        this.U = z2;
    }

    public void Q1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.e0;
        if (timer != null) {
            timer.cancel();
            this.e0 = null;
        }
    }

    public void Q2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        S1();
        this.j0 = new Timer();
        this.j0.schedule(new s0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void Q3(boolean z2) {
        this.V = z2;
    }

    public void R1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.i0;
        if (timer != null) {
            timer.cancel();
            this.i0 = null;
        }
    }

    public void R2(long j2, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12 = (float) j2;
        float f13 = f12 / 15.0f;
        if (f13 == 0.0f) {
            f13 = 1.0f;
        }
        T1();
        this.k0 = new Timer();
        this.k0.schedule(new t0(m1Var, (f7 - f2) / f13, (f8 - f3) / f13, (f9 - f4) / f13, (f10 - f5) / f13, (f11 - f6) / f13, f7, f8, f9, f10, f11, new float[]{f12}), 0L, 15L);
    }

    public void R3(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.n = lSOSegmentLiveTest;
    }

    public void S1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.j0;
        if (timer != null) {
            timer.cancel();
            this.j0 = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0068, code lost:
    
        if (r4.equals("A") == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S2(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = r3.t
            r1 = 0
            if (r5 == 0) goto L6
            r0 = 0
        L6:
            r5 = 2
            if (r0 != 0) goto L8b
            java.lang.String r0 = "all"
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L13
            goto L8b
        L13:
            r4.hashCode()
            r0 = -1
            int r2 = r4.hashCode()
            switch(r2) {
                case 65: goto L62;
                case 66: goto L57;
                case 67: goto L4c;
                case 80: goto L41;
                case 85: goto L36;
                case 86: goto L2b;
                case 87: goto L20;
                default: goto L1e;
            }
        L1e:
            r1 = -1
            goto L6b
        L20:
            java.lang.String r1 = "W"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L29
            goto L1e
        L29:
            r1 = 6
            goto L6b
        L2b:
            java.lang.String r1 = "V"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L34
            goto L1e
        L34:
            r1 = 5
            goto L6b
        L36:
            java.lang.String r1 = "U"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L3f
            goto L1e
        L3f:
            r1 = 4
            goto L6b
        L41:
            java.lang.String r1 = "P"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L4a
            goto L1e
        L4a:
            r1 = 3
            goto L6b
        L4c:
            java.lang.String r1 = "C"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L55
            goto L1e
        L55:
            r1 = 2
            goto L6b
        L57:
            java.lang.String r1 = "B"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L60
            goto L1e
        L60:
            r1 = 1
            goto L6b
        L62:
            java.lang.String r2 = "A"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L6b
            goto L1e
        L6b:
            switch(r1) {
                case 0: goto L87;
                case 1: goto L83;
                case 2: goto L7f;
                case 3: goto L7b;
                case 4: goto L77;
                case 5: goto L73;
                case 6: goto L6f;
                default: goto L6e;
            }
        L6e:
            goto La0
        L6f:
            r3.B2(r5)
            goto La0
        L73:
            r3.A2(r5)
            goto La0
        L77:
            r3.z2(r5)
            goto La0
        L7b:
            r3.y2(r5)
            goto La0
        L7f:
            r3.x2(r5)
            goto La0
        L83:
            r3.w2(r5)
            goto La0
        L87:
            r3.v2(r5)
            goto La0
        L8b:
            r3.y2(r5)
            r3.v2(r5)
            r3.w2(r5)
            r3.x2(r5)
            r3.z2(r5)
            r3.A2(r5)
            r3.B2(r5)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.S2(java.lang.String, boolean):void");
    }

    public void S3(LSOLayerTouchViewCustom lSOLayerTouchViewCustom) {
        this.m = lSOLayerTouchViewCustom;
    }

    public void T1() {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = this.m;
        if (lSOLayerTouchViewCustom != null && !glide.r_.a.n.d.d) {
            lSOLayerTouchViewCustom.X();
        }
        J3();
        Timer timer = this.k0;
        if (timer != null) {
            timer.cancel();
            this.k0 = null;
        }
    }

    public void T2() {
        this.X0 = null;
        M1();
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.l.getId());
        if (B != null) {
            this.C = (BgBean) ((List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new a0(this).getType())).get(this.o);
            this.v = false;
            q3(339);
            h3();
            U3();
        }
        f();
    }

    public void T3(String str) {
        if (TextUtils.equals(this.B, str) || h2()) {
            return;
        }
        if (!TextUtils.equals("P", this.B)) {
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (this.I0 == next.getId()) {
                    next.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new f1(this).getType()));
                    this.I0 = -2L;
                    break;
                }
            }
        } else {
            this.C.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new e1(this).getType()));
        }
        this.B = str;
        this.D.d(str);
        this.D.notifyDataSetChanged();
        U3();
        if (this.F != null && o()) {
            this.F.a(this.B);
        }
        J3();
    }

    public final void U1(BgBean.locusAnimBean locusanimbean) {
        float centerX = locusanimbean.getCenterX(false);
        float centerY = locusanimbean.getCenterY(false);
        float layerWidth = locusanimbean.getLayerWidth(false);
        float layerHeight = locusanimbean.getLayerHeight(false);
        if (!glide.r_.a.g.a.a) {
            List<Float> c2 = glide.r_.a.g.a.c(glide.w_.a.m.c.y(), glide.w_.a.m.c.x(), glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX, centerY, true);
            centerX = c2.get(1).floatValue();
            centerY = c2.get(2).floatValue();
            layerWidth *= c2.get(0).floatValue();
            layerHeight *= c2.get(0).floatValue();
        }
        locusanimbean.setCenterX2(centerX);
        locusanimbean.setCenterY2(centerY);
        locusanimbean.setLayerWidth2(layerWidth);
        locusanimbean.setLayerHeight2(layerHeight);
    }

    public void U2() {
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.l.getId());
        if (B != null) {
            if (TextUtils.equals(this.B, "P")) {
                if (!this.Z0) {
                    List list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.r), new g(this).getType());
                    this.Y0.clear();
                    this.Y0.addAll(list);
                }
                BgBean bgBean = (BgBean) ((List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new h(this).getType())).get(this.o);
                this.C = bgBean;
                E3(bgBean.isLoopLocusAnim());
                List<BgBean.locusAnimBean> list2 = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.Y0), new i(this).getType());
                this.C.setLocusAnimBeanList(list2);
                this.r.clear();
                this.r.addAll(list2);
                if (this.Z0) {
                    this.v = false;
                }
            }
            this.s0 = -1;
            this.W = 0;
            q3(339);
            h3();
            U3();
            Q1();
            if (this.X0 == null) {
                r3("E36-0");
            }
            this.Z0 = false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0244, code lost:
    
        if (r0.equals("C") == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U3() {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.U3():void");
    }

    public void V1(boolean z2) {
        this.J0 = z2;
        this.K0 = z2;
        this.L0 = z2;
        this.M0 = z2;
        this.N0 = z2;
        this.O0 = z2;
        this.P0 = z2;
    }

    public void V2() {
        String str = this.B;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.Q = false;
                W2(this.C, true);
                return;
            case 1:
                this.R = false;
                Y2(this.C, true);
                return;
            case 2:
                this.S = false;
                Z2(this.C, true);
                return;
            case 3:
                this.P = false;
                b3(this.C, true);
                return;
            case 4:
                this.T = false;
                d3(this.C, true);
                return;
            case 5:
                this.U = false;
                e3(this.C, true);
                return;
            case 6:
                this.V = false;
                f3(this.C, true);
                return;
            default:
                return;
        }
    }

    public void V3(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        float parseFloat = Float.parseFloat(str);
        m1 f2 = f2();
        if (parseFloat == 0.0f) {
            this.a1 = f2.I();
            this.b1 = f2.H();
            return;
        }
        float f3 = this.a1 * parseFloat;
        float f4 = this.b1 * parseFloat;
        if (f3 <= 100.0f || f4 <= 100.0f) {
            return;
        }
        float I = f2.I();
        float H = f2.H();
        float O = f2.O();
        float P = f2.P();
        f2.D0(f3, f4);
        if (TextUtils.equals(this.B, "P")) {
            glide.r_.a.p.x.w(I, H, f2.I(), f2.H(), O, P, f2.O(), f2.P(), glide.r_.a.p.x.j());
        }
    }

    public final void W1() {
        if (!this.v) {
            if (this.X0 != null) {
                T2();
                return;
            } else {
                f();
                return;
            }
        }
        TipPop tipPop = new TipPop(i());
        tipPop.s0();
        tipPop.l0("你有修改的轨迹未保存，是否保存本次修改？");
        tipPop.i0("保存");
        tipPop.j0("不保存");
        tipPop.p0(new z());
        tipPop.a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void W2(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("A")) {
            a3("A");
            return;
        }
        int i2 = this.X;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("A");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    arrayList.addAll(next.getLocusAnimBeanList());
                    this.R0 = next.isLoopLocusAnim();
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("A");
                return;
            }
            if (this.t0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.t0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.t0) {
                this.t0 = -1;
            }
            this.m0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.t0) {
                    this.m0.add(arrayList.get(i4));
                }
            }
            if (this.m0.size() == 0) {
                a3("A");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("A");
            if (l2 != null) {
                c3("A");
                h3();
                if (!TextUtils.equals(this.B, "A")) {
                    this.t0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.m0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.R0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.t0 == 0) {
                    animTimeLong = 0;
                }
                if (this.K0) {
                    this.K0 = false;
                    if (this.t0 == 0) {
                        animTimeLong = 0;
                    }
                }
                M2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.X = 1;
            }
        } else if (i2 == 1) {
            this.X = 2;
        } else if (i2 == 2) {
            this.X = 1;
        }
        J3();
    }

    public final void W3() {
        q.a.a.c.c().l(new glide.r_.a.d.y(6));
    }

    public final void X1() {
        glide.r_.a.d.y yVar = new glide.r_.a.d.y(3);
        yVar.j(this.r);
        yVar.l(e2());
        q.a.a.c.c().l(yVar);
        q3(340);
    }

    public final void X2() {
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        int i2 = this.d0;
        if (i2 == 0) {
            if (this.W != 1) {
                b3(this.C, false);
            }
            if (this.X != 1) {
                W2(this.C, false);
            }
            if (this.Y != 1) {
                Y2(this.C, false);
            }
            if (this.Z != 1) {
                Z2(this.C, false);
            }
            if (this.a0 != 1) {
                d3(this.C, false);
            }
            if (this.b0 != 1) {
                e3(this.C, false);
            }
            if (this.c0 != 1) {
                f3(this.C, false);
            }
            if (this.W == 1 || this.X == 1 || this.Y == 1 || this.Z == 1 || this.a0 == 1 || this.b0 == 1 || this.c0 == 1) {
                this.d0 = 1;
                q3(345);
            } else if (this.w) {
                v3("请先添加标记点");
            } else {
                glide.w_.a.m.b.f("请先添加标记点");
            }
        } else if (i2 == 1) {
            this.d0 = 0;
            if (this.W == 1) {
                b3(this.C, false);
            }
            if (this.X == 1) {
                W2(this.C, false);
            }
            if (this.Y == 1) {
                Y2(this.C, false);
            }
            if (this.Z == 1) {
                Z2(this.C, false);
            }
            if (this.a0 != 1) {
                d3(this.C, false);
            }
            if (this.b0 != 1) {
                e3(this.C, false);
            }
            if (this.c0 != 1) {
                f3(this.C, false);
            }
        }
        y3();
    }

    public final void X3() {
        glide.r_.a.d.y yVar = new glide.r_.a.d.y(4);
        if (this.y) {
            this.ivShowLocus.setImageResource(R.drawable.icon_show_locus);
            yVar.j(this.r);
            yVar.l(e2());
        } else {
            this.ivShowLocus.setImageResource(R.drawable.icon_hide_locus);
        }
        yVar.k(this.y);
        q.a.a.c.c().l(yVar);
        q3(this.y ? 341 : 342);
    }

    public void Y1(LocusEntity locusEntity) {
        if (locusEntity == null) {
            U2();
            return;
        }
        this.v = true;
        if (TextUtils.isEmpty(locusEntity.getLocusBeanListJson())) {
            return;
        }
        this.Z0 = false;
        List<BgBean.locusAnimBean> list = (List) glide.w_.a.m.f.c().fromJson(locusEntity.getLocusBeanListJson(), new j(this).getType());
        if (TextUtils.equals(this.B, "P")) {
            this.r.clear();
            this.r.addAll(list);
        }
        this.C.setLoopLocusAnim(locusEntity.getIsLoop());
        E3(this.C.isLoopLocusAnim());
        this.C.setLocusAnimBeanList(list);
        this.s0 = -1;
        this.W = 0;
        U3();
        if (this.F != null && o()) {
            this.F.a(this.B);
        }
        J3();
        X3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Y2(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("B")) {
            a3("B");
            return;
        }
        int i2 = this.Y;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("B");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    this.S0 = next.isLoopLocusAnim();
                    arrayList.addAll(next.getLocusAnimBeanList());
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("B");
                return;
            }
            if (this.u0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.u0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.u0) {
                this.u0 = -1;
            }
            this.n0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.u0) {
                    this.n0.add(arrayList.get(i4));
                }
            }
            if (this.n0.size() == 0) {
                a3("B");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("B");
            if (l2 != null) {
                c3("B");
                h3();
                if (!TextUtils.equals(this.B, "B")) {
                    this.u0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.n0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.S0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.u0 == 0) {
                    animTimeLong = 0;
                }
                if (this.L0) {
                    this.L0 = false;
                    if (this.u0 == 0) {
                        animTimeLong = 0;
                    }
                }
                N2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.Y = 1;
            }
        } else if (i2 == 1) {
            this.Y = 2;
        } else if (i2 == 2) {
            this.Y = 1;
        }
        J3();
    }

    public final void Y3() {
        if (this.d0 != 1) {
            if (this.w) {
                v3("请先添加标记");
            } else {
                glide.w_.a.m.b.f("请先添加标记");
            }
        }
        this.w = false;
    }

    public void Z1() {
        M1();
        q.a.a.c.c().r(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z2(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("C")) {
            a3("C");
            return;
        }
        int i2 = this.Z;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("C");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    this.T0 = next.isLoopLocusAnim();
                    arrayList.addAll(next.getLocusAnimBeanList());
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("C");
                return;
            }
            if (this.v0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.v0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.v0) {
                this.v0 = -1;
            }
            this.o0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.v0) {
                    this.o0.add(arrayList.get(i4));
                }
            }
            if (this.o0.size() == 0) {
                a3("C");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("C");
            if (l2 != null) {
                c3("C");
                h3();
                if (!TextUtils.equals(this.B, "C")) {
                    this.v0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.o0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.T0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.v0 == 0) {
                    animTimeLong = 0;
                }
                if (this.M0) {
                    this.M0 = false;
                    if (this.v0 == 0) {
                        animTimeLong = 0;
                    }
                }
                O2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.Z = 1;
            }
        } else if (i2 == 1) {
            this.Z = 2;
        } else if (i2 == 2) {
            this.Z = 1;
        }
        J3();
    }

    public void Z3(m1 m1Var) {
        List<BgBean.locusAnimBean> locusAnimBeanList = this.C.getLocusAnimBeanList();
        if (locusAnimBeanList.size() == 0) {
            return;
        }
        BgBean.locusAnimBean locusanimbean = locusAnimBeanList.get(0);
        U1(locusanimbean);
        float I = m1Var.I();
        float H = m1Var.H();
        float O = m1Var.O();
        float P = m1Var.P();
        float Q = m1Var.Q();
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        m1Var.D0(layerWidth, layerHeight);
        m1Var.k0(centerX, centerY);
        m1Var.B0(locusanimbean.getLayerRotation());
        glide.r_.a.p.x.v(I, H, layerWidth, layerHeight, O, P, centerX, centerY, Q, layerRotation, glide.r_.a.p.x.j());
    }

    public void a0() {
        super.a0();
        boolean z2 = false;
        V1(false);
        h1 h1Var = this.F;
        if (h1Var != null) {
            h1Var.a(this.B);
        }
        U3();
        this.y = true;
        X3();
        if (TextUtils.equals(this.B, "P") && this.X0 == null) {
            this.llMp.getLayoutParams().width = glide.w_.a.m.c.y() - glide.w_.a.m.c.i(30.0f);
            this.llMp.requestLayout();
            this.tvLocusSaveMb.setVisibility(0);
            z2 = true;
        }
        if (!z2) {
            this.llMp.getLayoutParams().width = glide.w_.a.m.c.y();
            this.llMp.requestLayout();
            this.tvLocusSaveMb.setVisibility(8);
        }
        this.D.d(this.B);
        this.D.notifyDataSetChanged();
    }

    public List<BgBean.locusAnimBean> a2() {
        return this.r;
    }

    public final synchronized void a3(String str) {
        if (TextUtils.equals("P", str) && this.P) {
            if (!this.Q && !this.R && !this.S && !this.T && !this.U && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.P = false;
        }
        if (this.X0 == null && TextUtils.equals("P", str)) {
            q.a.a.c.c().l(new glide.r_.a.d.y(14));
            r3("E36-0");
        }
        if (TextUtils.equals("A", str) && this.Q) {
            if (!this.P && !this.R && !this.S && !this.T && !this.U && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.Q = false;
        }
        if (TextUtils.equals("B", str) && this.R) {
            if (!this.P && !this.Q && !this.S && !this.T && !this.U && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.R = false;
        }
        if (TextUtils.equals("C", str) && this.S) {
            if (!this.P && !this.Q && !this.R && !this.T && !this.U && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.S = false;
        }
        if (TextUtils.equals("U", str) && this.T) {
            if (!this.P && !this.Q && !this.R && !this.S && !this.U && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.T = false;
        }
        if (TextUtils.equals("V", str) && this.U) {
            if (!this.P && !this.Q && !this.R && !this.S && !this.T && !this.V) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.U = false;
        }
        if (TextUtils.equals("W", str) && this.V) {
            if (!this.P && !this.Q && !this.R && !this.S && !this.T && !this.U) {
                q.a.a.c.c().l(new glide.r_.a.d.y(7));
            }
            this.V = false;
        }
    }

    public final void a4(BgBean.locusAnimBean locusanimbean, String str) {
        U1(locusanimbean);
        if (!TextUtils.equals("P", str)) {
            m1 l2 = glide.r_.a.p.x.l(str);
            if (l2 != null) {
                l2.D0(locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight());
                l2.k0(locusanimbean.getCenterX(), locusanimbean.getCenterY());
                l2.B0(locusanimbean.getLayerRotation());
                return;
            }
            return;
        }
        m1 k2 = glide.r_.a.p.x.k();
        List<m1> j2 = glide.r_.a.p.x.j();
        float I = k2.I();
        float H = k2.H();
        float O = k2.O();
        float P = k2.P();
        float Q = k2.Q();
        k2.D0(locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight());
        k2.k0(locusanimbean.getCenterX(), locusanimbean.getCenterY());
        k2.B0(locusanimbean.getLayerRotation());
        glide.r_.a.p.x.v(I, H, k2.I(), k2.H(), O, P, locusanimbean.getCenterX(), locusanimbean.getCenterY(), Q, locusanimbean.getLayerRotation(), j2);
    }

    public View b() {
        View e2 = e(R.layout.pop_locus_anim);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public String b2() {
        return this.B;
    }

    public void b3(BgBean bgBean, boolean z2) {
        int i2 = this.W;
        if (i2 == 0) {
            List<BgBean.locusAnimBean> locusAnimBeanList = this.C.getLocusAnimBeanList();
            this.Q0 = this.C.isLoopLocusAnim();
            if (locusAnimBeanList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("P");
                return;
            }
            if (this.s0 == -1) {
                for (int i3 = 0; i3 < locusAnimBeanList.size(); i3++) {
                    if (locusAnimBeanList.get(i3).isSelTag()) {
                        this.s0 = i3;
                    }
                }
            }
            glide.w_.a.m.a.b("aaat", "playP_selIndexP:" + this.s0);
            if (locusAnimBeanList.size() - 1 <= this.s0) {
                this.s0 = -1;
            }
            this.l0.clear();
            for (int i4 = 0; i4 < locusAnimBeanList.size(); i4++) {
                if (i4 > this.s0) {
                    this.l0.add(locusAnimBeanList.get(i4));
                }
            }
            if (this.l0.size() == 0) {
                a3("P");
                return;
            }
            m1 k2 = glide.r_.a.p.x.k();
            if (k2 != null) {
                float I = k2.I();
                float R = k2.R();
                float O = k2.O();
                float P = k2.P();
                float Q = k2.Q();
                glide.w_.a.m.a.b("aaee", "selIndexP:" + this.s0);
                c3("P");
                h3();
                glide.w_.a.m.a.b("aaee", "selIndexP:" + this.s0);
                if (!TextUtils.equals(this.B, "P")) {
                    this.s0++;
                }
                BgBean.locusAnimBean locusanimbean = this.l0.get(0);
                glide.w_.a.m.a.b("aaee", "selIndexP:" + this.s0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.Q0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.s0 == 0) {
                    animTimeLong = 0;
                }
                if (this.J0) {
                    this.J0 = false;
                    if (this.s0 == 0) {
                        animTimeLong = 0;
                    }
                }
                E2(animTimeLong, k2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.W = 1;
            }
        } else if (i2 == 1) {
            this.W = 2;
        } else if (i2 == 2) {
            this.W = 1;
        }
        J3();
    }

    public void b4() {
        m1 l2;
        int e2 = e2();
        if (e2 == -1) {
            return;
        }
        M1();
        if (TextUtils.equals("P", this.B)) {
            l2 = this.n.getCameraLayer();
        } else {
            l2 = glide.r_.a.p.x.l(this.B);
            if (l2 == null) {
                glide.w_.a.m.b.f("请先选择挂件");
                return;
            }
        }
        BgBean.locusAnimBean locusanimbean = this.r.get(e2);
        float layerRotation = locusanimbean.getLayerRotation();
        j3(locusanimbean, l2);
        float layerRotation2 = locusanimbean.getLayerRotation();
        this.w = false;
        this.v = true;
        q3(340);
        if (TextUtils.equals("P", this.B)) {
            this.C.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new y(this).getType()));
        }
        g3();
        if (o()) {
            this.m.v0(this.B);
        }
        if (layerRotation != layerRotation2) {
            X1();
            glide.w_.a.m.a.b("aaat", "旋转数据变化");
        }
    }

    public boolean c2() {
        return this.v;
    }

    public final synchronized void c3(String str) {
        if (TextUtils.equals(this.B, str)) {
            int e2 = e2();
            if (this.r.size() - 1 == e2) {
                e2 = -1;
            }
            Iterator<BgBean.locusAnimBean> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().setSelTag(false);
            }
            int i2 = e2 + 1;
            this.r.get(i2).setSelTag(true);
            this.x.post(new n0(i2));
        }
    }

    public final void c4() {
        int e2 = e2();
        if (e2 == -1) {
            if (this.w) {
                v3("请选中标记点后在操作");
            } else {
                glide.w_.a.m.b.f("请选中标记点后在操作");
            }
            this.w = false;
            return;
        }
        M1();
        this.r.remove(this.r.get(e2));
        if (e2 == 0 && this.r.size() > 0) {
            this.r.get(0).setAnimTime(0.0f);
        }
        this.q.notifyDataSetChanged();
        g3();
        h3();
        this.v = true;
        q3(340);
        p3();
        glide.r_.a.d.y yVar = new glide.r_.a.d.y(3);
        yVar.j(this.r);
        yVar.l(-1);
        q.a.a.c.c().l(yVar);
    }

    public boolean d2() {
        String str = this.B;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return this.R0;
            case 1:
                return this.S0;
            case 2:
                return this.T0;
            case 3:
                return this.Q0;
            case 4:
                return this.U0;
            case 5:
                return this.V0;
            case 6:
                return this.W0;
            default:
                return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d3(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("U")) {
            a3("U");
            return;
        }
        int i2 = this.a0;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("U");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    this.U0 = next.isLoopLocusAnim();
                    arrayList.addAll(next.getLocusAnimBeanList());
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("U");
                return;
            }
            if (this.w0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.w0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.w0) {
                this.w0 = -1;
            }
            this.p0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.w0) {
                    this.p0.add(arrayList.get(i4));
                }
            }
            if (this.p0.size() == 0) {
                a3("U");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("U");
            if (l2 != null) {
                c3("U");
                h3();
                if (!TextUtils.equals(this.B, "U")) {
                    this.w0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.p0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.U0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.w0 == 0) {
                    animTimeLong = 0;
                }
                if (this.N0) {
                    this.N0 = false;
                    if (this.w0 == 0) {
                        animTimeLong = 0;
                    }
                }
                P2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.a0 = 1;
            }
        } else if (i2 == 1) {
            this.a0 = 2;
        } else if (i2 == 2) {
            this.a0 = 1;
        }
        J3();
    }

    public final void d4(boolean z2) {
        if (this.r.size() == 0) {
            return;
        }
        if (!z2) {
            TipPop tipPop = new TipPop(i());
            tipPop.l0("是否确认清除所有标记点?");
            tipPop.p0(new x());
            tipPop.a0();
            return;
        }
        M1();
        this.r.clear();
        this.q.notifyDataSetChanged();
        g3();
        h3();
        this.v = true;
        q3(340);
        p3();
        glide.r_.a.d.y yVar = new glide.r_.a.d.y(3);
        yVar.j(this.r);
        yVar.l(-1);
        q.a.a.c.c().l(yVar);
    }

    public int e2() {
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (this.r.get(i2).isSelTag()) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e3(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("V")) {
            a3("V");
            return;
        }
        int i2 = this.b0;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("V");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    this.V0 = next.isLoopLocusAnim();
                    arrayList.addAll(next.getLocusAnimBeanList());
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("V");
                return;
            }
            if (this.x0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.x0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.x0) {
                this.x0 = -1;
            }
            this.q0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.x0) {
                    this.q0.add(arrayList.get(i4));
                }
            }
            if (this.q0.size() == 0) {
                a3("V");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("V");
            if (l2 != null) {
                c3("V");
                h3();
                if (!TextUtils.equals(this.B, "V")) {
                    this.x0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.q0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.V0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.x0 == 0) {
                    animTimeLong = 0;
                }
                if (this.O0) {
                    this.O0 = false;
                    if (this.x0 == 0) {
                        animTimeLong = 0;
                    }
                }
                Q2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.b0 = 1;
            }
        } else if (i2 == 1) {
            this.b0 = 2;
        } else if (i2 == 2) {
            this.b0 = 1;
        }
        J3();
    }

    public void e4(LocusEntity locusEntity) {
        if (locusEntity == null || TextUtils.isEmpty(locusEntity.getLocusBeanListJson())) {
            return;
        }
        if (TextUtils.equals(this.B, "P")) {
            List list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.r), new e(this).getType());
            this.Y0.clear();
            this.Y0.addAll(list);
        }
        this.C.setLoopLocusAnim(locusEntity.getIsLoop());
        List<BgBean.locusAnimBean> list2 = (List) glide.w_.a.m.f.c().fromJson(locusEntity.getLocusBeanListJson(), new f(this).getType());
        this.Z0 = true;
        this.C.setLocusAnimBeanList(list2);
        if (TextUtils.equals(this.B, "P")) {
            this.r.clear();
            this.r.addAll(list2);
        }
        this.s0 = -1;
        this.W = 0;
        b3(null, false);
        r3("E36-" + locusEntity.getId());
    }

    public void f() {
        this.X0 = null;
        l3();
        this.y = false;
        X3();
        super.f();
        this.tvPlayAll.setVisibility(0);
        if (this.W != 1) {
            Q1();
        }
        if (this.X != 1) {
            N1();
        }
        if (this.Y != 1) {
            O1();
        }
        if (this.Z != 1) {
            P1();
        }
        if (this.a0 != 1) {
            R1();
        }
        if (this.b0 != 1) {
            S1();
        }
        if (this.c0 != 1) {
            T1();
        }
    }

    public m1 f2() {
        return TextUtils.equals(this.B, "P") ? this.n.getCameraLayer() : glide.r_.a.p.x.l(this.B);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f3(BgBean bgBean, boolean z2) {
        if (this.W == 1 && glide.r_.a.n.d.u("W")) {
            a3("W");
            return;
        }
        int i2 = this.c0;
        if (i2 == 0) {
            PendantCustomEntity j2 = glide.r_.a.n.d.j("W");
            ArrayList arrayList = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (j2 != null && j2.getId().longValue() == next.getId()) {
                    this.W0 = next.isLoopLocusAnim();
                    arrayList.addAll(next.getLocusAnimBeanList());
                    break;
                }
            }
            if (arrayList.size() == 0) {
                if (z2) {
                    Y3();
                }
                a3("W");
                return;
            }
            if (this.y0 == -1) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((BgBean.locusAnimBean) arrayList.get(i3)).isSelTag()) {
                        this.y0 = i3;
                    }
                }
            }
            if (arrayList.size() - 1 <= this.y0) {
                this.y0 = -1;
            }
            this.r0.clear();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                if (i4 > this.y0) {
                    this.r0.add(arrayList.get(i4));
                }
            }
            if (this.r0.size() == 0) {
                a3("W");
                return;
            }
            m1 l2 = glide.r_.a.p.x.l("W");
            if (l2 != null) {
                c3("W");
                h3();
                if (!TextUtils.equals(this.B, "W")) {
                    this.y0++;
                }
                float I = l2.I();
                float R = l2.R();
                float O = l2.O();
                float P = l2.P();
                float Q = l2.Q();
                BgBean.locusAnimBean locusanimbean = this.r0.get(0);
                U1(locusanimbean);
                long animTimeLong = locusanimbean.getAnimTimeLong();
                if (this.W0) {
                    if (animTimeLong == 0) {
                        animTimeLong = 1000;
                    }
                } else if (this.y0 == 0) {
                    animTimeLong = 0;
                }
                if (this.P0) {
                    this.P0 = false;
                    if (this.y0 == 0) {
                        animTimeLong = 0;
                    }
                }
                R2(animTimeLong, l2, I, R, O, P, Q, locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight(), locusanimbean.getCenterX(), locusanimbean.getCenterY(), locusanimbean.getLayerRotation());
                this.c0 = 1;
            }
        } else if (i2 == 1) {
            this.c0 = 2;
        } else if (i2 == 2) {
            this.c0 = 1;
        }
        J3();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0068, code lost:
    
        if (r4.equals("A") == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g2(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = r3.t
            r1 = 0
            if (r5 == 0) goto L6
            r0 = 0
        L6:
            r5 = 1
            if (r0 != 0) goto L8b
            java.lang.String r0 = "all"
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 == 0) goto L13
            goto L8b
        L13:
            r4.hashCode()
            r0 = -1
            int r2 = r4.hashCode()
            switch(r2) {
                case 65: goto L62;
                case 66: goto L57;
                case 67: goto L4c;
                case 80: goto L41;
                case 85: goto L36;
                case 86: goto L2b;
                case 87: goto L20;
                default: goto L1e;
            }
        L1e:
            r1 = -1
            goto L6b
        L20:
            java.lang.String r1 = "W"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L29
            goto L1e
        L29:
            r1 = 6
            goto L6b
        L2b:
            java.lang.String r1 = "V"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L34
            goto L1e
        L34:
            r1 = 5
            goto L6b
        L36:
            java.lang.String r1 = "U"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L3f
            goto L1e
        L3f:
            r1 = 4
            goto L6b
        L41:
            java.lang.String r1 = "P"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L4a
            goto L1e
        L4a:
            r1 = 3
            goto L6b
        L4c:
            java.lang.String r1 = "C"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L55
            goto L1e
        L55:
            r1 = 2
            goto L6b
        L57:
            java.lang.String r1 = "B"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L60
            goto L1e
        L60:
            r1 = 1
            goto L6b
        L62:
            java.lang.String r2 = "A"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L6b
            goto L1e
        L6b:
            switch(r1) {
                case 0: goto L87;
                case 1: goto L83;
                case 2: goto L7f;
                case 3: goto L7b;
                case 4: goto L77;
                case 5: goto L73;
                case 6: goto L6f;
                default: goto L6e;
            }
        L6e:
            goto La0
        L6f:
            r3.B2(r5)
            goto La0
        L73:
            r3.A2(r5)
            goto La0
        L77:
            r3.z2(r5)
            goto La0
        L7b:
            r3.y2(r5)
            goto La0
        L7f:
            r3.x2(r5)
            goto La0
        L83:
            r3.w2(r5)
            goto La0
        L87:
            r3.v2(r5)
            goto La0
        L8b:
            r3.y2(r5)
            r3.v2(r5)
            r3.w2(r5)
            r3.x2(r5)
            r3.z2(r5)
            r3.A2(r5)
            r3.B2(r5)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.g2(java.lang.String, boolean):void");
    }

    public final void g3() {
        if (TextUtils.equals("P", this.B)) {
            return;
        }
        PendantCustomEntity j2 = glide.r_.a.n.d.j(this.B);
        List<BgBean.locusAnimBean> list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new m(this).getType());
        this.r.clear();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j2 != null && j2.getId().longValue() == next.getId()) {
                next.setLocusAnimBeanList(list);
                this.r.addAll(next.getLocusAnimBeanList());
                this.I0 = next.getId();
                break;
            }
        }
        this.z.clear();
        for (BgBean.RelevancePendantBean relevancePendantBean : this.C.getRelevancePendantBeanList()) {
            if (TextUtils.equals(relevancePendantBean.getTier(), this.B)) {
                this.z.add(relevancePendantBean);
            }
        }
        this.A.notifyDataSetChanged();
    }

    public final boolean h2() {
        if (System.currentTimeMillis() - this.c1 < 600) {
            return true;
        }
        this.c1 = System.currentTimeMillis();
        return false;
    }

    public final void h3() {
        int e2 = e2();
        String str = this.B;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                this.t0 = e2;
                break;
            case 1:
                this.u0 = e2;
                break;
            case 2:
                this.v0 = e2;
                break;
            case 3:
                this.s0 = e2;
                break;
            case 4:
                this.w0 = e2;
                break;
            case 5:
                this.x0 = e2;
                break;
            case 6:
                this.y0 = e2;
                break;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.r.size(); i4++) {
            BgBean.locusAnimBean locusanimbean = this.r.get(i4);
            i2 = (int) (i2 + locusanimbean.getAnimTimeLong());
            if (i4 <= e2) {
                i3 = (int) (i3 + locusanimbean.getAnimTimeLong());
            }
        }
        glide.w_.a.m.a.b("aatt", "max:" + i2 + ",Progress:" + i3);
        this.seekBarLocusTime.setMax(i2);
        this.seekBarLocusTime.setProgress(i3);
        if (this.k) {
            return;
        }
        if (this.r.size() > 0) {
            this.tvHint.setVisibility(8);
            this.rvFixedPoint.setVisibility(0);
            return;
        }
        if (TextUtils.equals("P", this.B)) {
            this.tvHint.setText("人像未设置轨迹");
            if (this.X0 != null) {
                this.tvHint.setText("模板未设置轨迹");
            }
        } else {
            this.tvHint.setText("挂件未设置轨迹");
        }
        if (!TextUtils.equals("P", this.B)) {
            glide.r_.a.n.d.j(this.B);
        }
        this.tvHint.setVisibility(0);
        this.rvFixedPoint.setVisibility(8);
    }

    public void i2() {
        if (glide.r_.a.n.d.u(this.B)) {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel);
        } else {
            this.llFollow.setBackgroundResource(R.drawable.shape_gs_sel_un);
        }
    }

    public void i3(boolean z2) {
        boolean z3;
        M1();
        if (!this.v) {
            if (z2) {
                if (this.w) {
                    v3("保存成功");
                    return;
                } else {
                    glide.w_.a.m.b.f("保存成功");
                    return;
                }
            }
            return;
        }
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.l.getId());
        if (B != null) {
            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new d0(this).getType());
            if (this.C.getLocusAnimBeanList().size() < 2) {
                if (TextUtils.equals(this.C.getrXtransitionsSel(), "use_locus_anim")) {
                    this.C.setrXtransitionsSel("no_animation");
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.tvSetRxAnim.setVisibility(8);
                this.switchSetDefaultAnim.setVisibility(8);
            } else if (TextUtils.equals(this.B, "P")) {
                z3 = !TextUtils.equals(this.C.getrXtransitionsSel(), "use_locus_anim");
                if (this.switchSetDefaultAnim.isChecked()) {
                    this.C.setrXtransitionsSel("use_locus_anim");
                }
                if (this.X0 == null) {
                    this.tvSetRxAnim.setVisibility(0);
                    this.switchSetDefaultAnim.setVisibility(0);
                }
            } else {
                z3 = false;
            }
            for (BgBean.RelevancePendantBean relevancePendantBean : this.C.getRelevancePendantBeanList()) {
                if (relevancePendantBean.getLocusAnimBeanList().size() < 2) {
                    if (TextUtils.equals(relevancePendantBean.getTransitionsSel(), "use_locus_anim")) {
                        relevancePendantBean.setTransitionsSel("no_animation");
                        z3 = true;
                    }
                } else if (!TextUtils.equals(this.B, "P")) {
                    if (!TextUtils.equals(relevancePendantBean.getTransitionsSel(), "use_locus_anim")) {
                        z3 = true;
                    }
                    if (this.switchSetDefaultAnim.isChecked()) {
                        relevancePendantBean.setTransitionsSel("use_locus_anim");
                    }
                    if (this.X0 == null) {
                        this.tvSetRxAnim.setVisibility(0);
                        this.switchSetDefaultAnim.setVisibility(0);
                    }
                }
            }
            list.remove(this.o);
            list.add(this.o, this.C);
            B.setBgBeanJson(glide.w_.a.m.f.a(list));
            glide.r_.a.n.g.s.i().H(B);
            this.l = B;
            PendantView pendantView = this.p;
            if (pendantView != null) {
                pendantView.u(B);
                if (z3) {
                    this.p.L(this.l, true);
                }
            }
            if (z2) {
                if (this.w) {
                    v3("保存成功");
                } else {
                    glide.w_.a.m.b.f("保存成功");
                }
            }
            this.w = false;
            p3();
            this.v = false;
            q3(339);
        }
    }

    public boolean j2() {
        StringBuilder sb = new StringBuilder();
        sb.append("isHaveLocus:");
        boolean z2 = false;
        sb.append(false);
        glide.w_.a.m.a.b("aaax", sb.toString());
        TemplateEntity B = glide.r_.a.n.g.s.i().B(this.l.getId());
        if (B != null) {
            List list = (List) glide.w_.a.m.f.c().fromJson(B.getBgBeanJson(), new n(this).getType());
            int size = list.size();
            int i2 = this.o;
            if (size > i2 && ((BgBean) list.get(i2)).getLocusAnimBeanList().size() >= 2) {
                z2 = true;
            }
            glide.w_.a.m.a.b("aaax", "bgBeanList.size():" + list.size());
            glide.w_.a.m.a.b("aaax", "selBgPosition:" + this.o);
        }
        glide.w_.a.m.a.b("aaax", "return isHaveLocus:" + z2);
        return z2;
    }

    public final void j3(BgBean.locusAnimBean locusanimbean, m1 m1Var) {
        float O = m1Var.O();
        float P = m1Var.P();
        float I = m1Var.I();
        float H = m1Var.H();
        glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_centerX:" + O);
        glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_centerY:" + P);
        glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_layerWidth:" + I);
        glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_layerHeight:" + H);
        glide.w_.a.m.a.b("aaax", "lsoCamLayer.getRotation():" + m1Var.Q());
        if (!glide.r_.a.g.a.a) {
            int y2 = glide.w_.a.m.c.y();
            glide.w_.a.m.c.x();
            if (glide.r_.a.g.a.c > 0.0f) {
                List<Float> b2 = glide.r_.a.g.a.b(y2, glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O, P);
                O = b2.get(1).floatValue();
                P = b2.get(2).floatValue();
                I *= b2.get(0).floatValue();
                H *= b2.get(0).floatValue();
                glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_修改_centerX:" + O);
                glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_修改_centerY:" + P);
                glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_修改_layerWidth:" + I);
                glide.w_.a.m.a.b("aaax", "locusPop_saveFullScreenPosition_修改_layerHeight:" + H);
            }
        }
        locusanimbean.setCenterX(O);
        locusanimbean.setCenterY(P);
        locusanimbean.setLayerWidth(I);
        locusanimbean.setLayerHeight(H);
        locusanimbean.setCenterX2(O);
        locusanimbean.setCenterY2(P);
        locusanimbean.setLayerWidth2(I);
        locusanimbean.setLayerHeight2(H);
        locusanimbean.setLayerRotation(m1Var.Q());
    }

    public final synchronized void k2() {
        if (this.W != 1 && this.X != 1 && this.Y != 1 && this.Z != 1 && this.a0 != 1 && this.b0 != 1 && this.c0 != 1) {
            this.d0 = 0;
            y3();
        }
    }

    public final void k3() {
        this.tvLocus.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.viewLocus.setVisibility(4);
        this.tvFixedPoint.setTextColor(glide.w_.a.m.c.p(2131099838));
        this.viewFixedPoint.setVisibility(0);
        this.llLocusData.setVisibility(8);
        this.llFixedPointData.setVisibility(0);
        q3(this.viewLocus.getVisibility() == 0 ? 332 : 333);
    }

    public boolean l2() {
        return this.P || this.Q || this.R || this.S || this.T || this.U || this.V;
    }

    public final void l3() {
        Iterator<BgBean.locusAnimBean> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().setSelTag(false);
        }
        this.q.notifyDataSetChanged();
    }

    public boolean m2() {
        return this.W == 1 || this.X == 1 || this.Y == 1 || this.Z == 1 || this.a0 == 1 || this.b0 == 1 || this.c0 == 1 || u2();
    }

    public final void m3() {
        this.tvLocus.setTextColor(glide.w_.a.m.c.p(2131099838));
        this.viewLocus.setVisibility(0);
        this.tvFixedPoint.setTextColor(glide.w_.a.m.c.p(2131099969));
        this.viewFixedPoint.setVisibility(4);
        this.llLocusData.setVisibility(0);
        this.llFixedPointData.setVisibility(8);
        q3(this.viewLocus.getVisibility() == 0 ? 332 : 333);
    }

    public boolean n2() {
        return this.X == 1 || this.J;
    }

    public final void n3(BgBean.RelevancePendantBean relevancePendantBean) {
        if (h2() || this.p == null) {
            return;
        }
        if (m2()) {
            glide.w_.a.m.b.f("请播放完动画后在操作挂件");
            return;
        }
        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) glide.w_.a.m.f.b(glide.w_.a.m.f.a(relevancePendantBean), PendantCustomEntity.class);
        pendantCustomEntity.setRelevance(true);
        this.p.k(pendantCustomEntity, glide.r_.a.n.d.j(relevancePendantBean.getTier()));
    }

    public boolean o2() {
        return this.Y == 1 || this.K;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void o3(int i2, int i3, String str) {
        char c2;
        char c3;
        Iterator<BgBean.RelevancePendantBean> it;
        if (u2()) {
            return;
        }
        M1();
        str.hashCode();
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                if (this.t0 != i2) {
                    this.t0 = i2;
                    break;
                } else {
                    this.t0 = -1;
                    break;
                }
            case 1:
                if (this.u0 != i2) {
                    this.u0 = i2;
                    break;
                } else {
                    this.u0 = -1;
                    break;
                }
            case 2:
                if (this.v0 != i2) {
                    this.v0 = i2;
                    break;
                } else {
                    this.v0 = -1;
                    break;
                }
            case 3:
                if (this.s0 != i2) {
                    this.s0 = i2;
                    break;
                } else {
                    this.s0 = -1;
                    break;
                }
            case 4:
                if (this.w0 != i2) {
                    this.w0 = i2;
                    break;
                } else {
                    this.w0 = -1;
                    break;
                }
            case 5:
                if (this.x0 != i2) {
                    this.x0 = i2;
                    break;
                } else {
                    this.x0 = -1;
                    break;
                }
            case 6:
                if (this.y0 != i2) {
                    this.y0 = i2;
                    break;
                } else {
                    this.y0 = -1;
                    break;
                }
        }
        if (!TextUtils.equals(this.B, str)) {
            List<BgBean.locusAnimBean> locusAnimBeanList = this.C.getLocusAnimBeanList();
            PendantCustomEntity j2 = glide.r_.a.n.d.j("A");
            ArrayList arrayList = new ArrayList();
            PendantCustomEntity j3 = glide.r_.a.n.d.j("B");
            ArrayList arrayList2 = new ArrayList();
            PendantCustomEntity j4 = glide.r_.a.n.d.j("C");
            ArrayList arrayList3 = new ArrayList();
            PendantCustomEntity j5 = glide.r_.a.n.d.j("U");
            ArrayList arrayList4 = new ArrayList();
            PendantCustomEntity j6 = glide.r_.a.n.d.j("V");
            ArrayList arrayList5 = new ArrayList();
            PendantCustomEntity j7 = glide.r_.a.n.d.j("W");
            ArrayList arrayList6 = new ArrayList();
            Iterator<BgBean.RelevancePendantBean> it2 = this.C.getRelevancePendantBeanList().iterator();
            while (it2.hasNext()) {
                BgBean.RelevancePendantBean next = it2.next();
                if (j2 == null || j2.getId().longValue() != next.getId()) {
                    it = it2;
                } else {
                    it = it2;
                    arrayList.addAll(next.getLocusAnimBeanList());
                }
                if (j3 != null && j3.getId().longValue() == next.getId()) {
                    arrayList2.addAll(next.getLocusAnimBeanList());
                }
                if (j4 != null && j4.getId().longValue() == next.getId()) {
                    arrayList3.addAll(next.getLocusAnimBeanList());
                }
                if (j5 != null && j5.getId().longValue() == next.getId()) {
                    arrayList4.addAll(next.getLocusAnimBeanList());
                }
                if (j6 != null && j6.getId().longValue() == next.getId()) {
                    arrayList5.addAll(next.getLocusAnimBeanList());
                }
                if (j7 != null && j7.getId().longValue() == next.getId()) {
                    arrayList6.addAll(next.getLocusAnimBeanList());
                }
                it2 = it;
            }
            BgBean.locusAnimBean locusanimbean = null;
            str.hashCode();
            switch (str.hashCode()) {
                case 65:
                    if (str.equals("A")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 66:
                    if (str.equals("B")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 67:
                    if (str.equals("C")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 80:
                    if (str.equals("P")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 85:
                    if (str.equals("U")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 86:
                    if (str.equals("V")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 87:
                    if (str.equals("W")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                    int i4 = this.t0;
                    if (i4 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList.get(i4);
                        break;
                    }
                    break;
                case 1:
                    int i5 = this.u0;
                    if (i5 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList2.get(i5);
                        break;
                    }
                    break;
                case 2:
                    int i6 = this.v0;
                    if (i6 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList3.get(i6);
                        break;
                    }
                    break;
                case 3:
                    int i7 = this.s0;
                    if (i7 != -1) {
                        locusanimbean = locusAnimBeanList.get(i7);
                        break;
                    }
                    break;
                case 4:
                    int i8 = this.w0;
                    if (i8 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList4.get(i8);
                        break;
                    }
                    break;
                case 5:
                    int i9 = this.x0;
                    if (i9 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList5.get(i9);
                        break;
                    }
                    break;
                case 6:
                    int i10 = this.y0;
                    if (i10 != -1) {
                        locusanimbean = (BgBean.locusAnimBean) arrayList6.get(i10);
                        break;
                    }
                    break;
            }
            if (locusanimbean != null) {
                a4(locusanimbean, str);
            }
        } else {
            if (i3 == 4 && i2 == e2()) {
                a4(this.r.get(i2), str);
                return;
            }
            BgBean.locusAnimBean locusanimbean2 = (BgBean.locusAnimBean) this.q.getItem(i2);
            boolean isSelTag = locusanimbean2.isSelTag();
            Iterator<BgBean.locusAnimBean> it3 = this.r.iterator();
            while (it3.hasNext()) {
                it3.next().setSelTag(false);
            }
            locusanimbean2.setSelTag(!isSelTag);
            if (locusanimbean2.isSelTag()) {
                a4(locusanimbean2, str);
            }
            this.q.notifyDataSetChanged();
            if (i3 == 1) {
                this.rvFixedPoint.scrollToPosition(i2);
            } else if (i3 == 2) {
                this.rvLocus.scrollToPosition(i2);
            } else if (i3 == 3 || i3 == 4) {
                this.rvFixedPoint.scrollToPosition(i2);
                this.rvLocus.scrollToPosition(i2);
            }
            h3();
        }
        u3();
    }

    @OnClick({R.id.iv_locus_help, R.id.ll_sel_locus, R.id.ll_sel_fixed_point, R.id.tv_fold, R.id.tv_save, R.id.tv_close, R.id.tv_tag, R.id.tv_tag_copy, R.id.tv_tag_time, R.id.tv_tag_play, R.id.tv_tag_change, R.id.tv_tag_reset, R.id.tv_tag_delete, R.id.tv_tag_insert, R.id.tv_locus_save_mb, R.id.ll_anim_on_off, R.id.ll_last_tag, R.id.ll_tag_init, R.id.ll_next_tag, R.id.iv_show_locus, R.id.tv_play_all, R.id.ll_all_move, R.id.tv_anim_loop, R.id.iv_help, R.id.ll_follow, R.id.tv_rename, R.id.tv_sel_locus})
    public void onClick(View view) {
        m1 l2;
        switch (view.getId()) {
            case R.id.iv_help /* 2131362526 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.e);
                break;
            case R.id.iv_locus_help /* 2131362576 */:
                glide.r_.a.p.h0.a.c((BaseActivity) i(), "ydgj_help");
                break;
            case R.id.iv_show_locus /* 2131362740 */:
                this.y = !this.y;
                X3();
                break;
            case R.id.ll_all_move /* 2131362956 */:
                this.t = !this.t;
                w3();
                break;
            case R.id.ll_anim_on_off /* 2131362963 */:
                boolean z2 = !this.H;
                this.H = z2;
                if (z2) {
                    this.z0 = true;
                    this.A0 = true;
                    this.B0 = true;
                    this.C0 = true;
                    this.D0 = true;
                    this.E0 = true;
                    this.F0 = true;
                } else {
                    this.z0 = false;
                    this.A0 = false;
                    this.B0 = false;
                    this.C0 = false;
                    this.D0 = false;
                    this.E0 = false;
                    this.F0 = false;
                }
                K1();
                break;
            case R.id.ll_follow /* 2131363124 */:
                if (!(!glide.r_.a.n.d.u(this.B))) {
                    D3(false);
                    glide.w_.a.m.b.f("已取消本层挂件跟随人像");
                    break;
                } else {
                    if (!glide.w_.a.b.b.s()) {
                        glide.r_.a.g.e.d(glide.r_.a.g.e.b0);
                        return;
                    }
                    TipPop tipPop = new TipPop(i());
                    tipPop.q0("挂件跟随人像的联动设置");
                    tipPop.l0("您确认跟随后 本层的挂件 会跟随人像 的位置和大小一起变化。\n\n常用于设计 人的行动道具或出场特效，比如 天使的翅膀，飞毯、风火轮等。\n\n当人像移动或有人像动画或飞行轨迹 时产生效果。");
                    tipPop.i0("跟随人像联动");
                    tipPop.t0(2.0f);
                    tipPop.p0(new r());
                    tipPop.a0();
                    break;
                }
            case R.id.ll_last_tag /* 2131363204 */:
                C2(this.B, false);
                break;
            case R.id.ll_next_tag /* 2131363251 */:
                S2(this.B, false);
                break;
            case R.id.ll_sel_fixed_point /* 2131363416 */:
                k3();
                break;
            case R.id.ll_sel_locus /* 2131363422 */:
                m3();
                break;
            case R.id.ll_tag_init /* 2131363469 */:
                g2(this.B, false);
                break;
            case R.id.tv_close /* 2131364615 */:
                W1();
                break;
            case R.id.tv_fold /* 2131364787 */:
                if (this.k) {
                    if (this.r.size() > 0) {
                        this.rvFixedPoint.setVisibility(0);
                    } else {
                        this.rvFixedPoint.setVisibility(8);
                    }
                    this.flGuiJi.setVisibility(0);
                    this.ivShowLocus.setVisibility(0);
                    this.flTierEditing.setVisibility(0);
                    this.tvFold.setText("收起");
                } else {
                    this.flGuiJi.setVisibility(8);
                    this.rvFixedPoint.setVisibility(8);
                    this.ivShowLocus.setVisibility(8);
                    this.ivLocusHelp.setVisibility(8);
                    this.rvTier.setVisibility(8);
                    this.flTierEditing.setVisibility(8);
                    this.rvPendant.setVisibility(8);
                    this.tvFold.setText("展开");
                }
                this.k = !this.k;
                break;
            case R.id.tv_locus_save_mb /* 2131364995 */:
                if (this.r.size() >= 2) {
                    if (this.G != null) {
                        LocusSaveAsPop locusSaveAsPop = new LocusSaveAsPop(i());
                        locusSaveAsPop.c(new o(locusSaveAsPop));
                        locusSaveAsPop.show();
                        locusSaveAsPop.b(this.G.a());
                        break;
                    }
                } else {
                    glide.w_.a.m.b.f("至少需要两个点才可以另存为轨迹模板");
                    return;
                }
                break;
            case R.id.tv_play_all /* 2131365181 */:
                X2();
                break;
            case R.id.tv_rename /* 2131365249 */:
                if (this.X0 != null) {
                    InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(i());
                    inputMarqueeDialog.h(new q(inputMarqueeDialog));
                    inputMarqueeDialog.show();
                    inputMarqueeDialog.s("改名字");
                    inputMarqueeDialog.m(this.X0.getLocusAnimName());
                    inputMarqueeDialog.k("请输入轨迹名称");
                    inputMarqueeDialog.j();
                    break;
                } else {
                    return;
                }
            case R.id.tv_save /* 2131365280 */:
                if (TextUtils.equals(this.B, "P") && this.X0 != null) {
                    List list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.r), new s(this).getType());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((BgBean.locusAnimBean) it.next()).setSelTag(false);
                    }
                    this.X0.setLocusBeanListJson(glide.w_.a.m.f.a(list));
                    g1 g1Var = this.G;
                    if (g1Var != null) {
                        g1Var.d(this.X0);
                    }
                    if (j2()) {
                        LocusSaveTipPop locusSaveTipPop = new LocusSaveTipPop(i());
                        locusSaveTipPop.f0(this.X0.getLocusAnimName());
                        locusSaveTipPop.e0(new t());
                        locusSaveTipPop.a0();
                        return;
                    }
                    this.C.setLoopLocusAnim(this.X0.getIsLoop());
                    i3(true);
                    if (this.X0 != null) {
                        f();
                        return;
                    }
                    return;
                }
                i3(true);
                break;
            case R.id.tv_sel_locus /* 2131365321 */:
                glide.r_.a.d.y yVar = new glide.r_.a.d.y(4);
                yVar.k(false);
                q.a.a.c.c().l(yVar);
                this.llRootView.setVisibility(8);
                LocusAllPop locusAllPop = new LocusAllPop(i(), true);
                locusAllPop.z0(this);
                locusAllPop.A0(new p());
                locusAllPop.a0();
                break;
            case R.id.tv_tag /* 2131365428 */:
                M1();
                if (TextUtils.equals("P", this.B)) {
                    l2 = this.n.getCameraLayer();
                } else {
                    l2 = glide.r_.a.p.x.l(this.B);
                    if (l2 == null) {
                        glide.w_.a.m.b.f("请先选择挂件");
                        return;
                    }
                }
                BgBean.locusAnimBean locusanimbean = new BgBean.locusAnimBean();
                j3(locusanimbean, l2);
                this.u = this.r.size() + 1;
                L1(locusanimbean);
                if (this.r.size() > 0) {
                    locusanimbean.setAnimTime(1.0f);
                }
                locusanimbean.setCreateTime(System.currentTimeMillis());
                int e2 = e2();
                if (e2 == -1) {
                    this.r.add(locusanimbean);
                } else {
                    this.r.add(e2 + 1, locusanimbean);
                }
                Iterator<BgBean.locusAnimBean> it2 = this.r.iterator();
                while (it2.hasNext()) {
                    it2.next().setSelTag(false);
                }
                locusanimbean.setSelTag(true);
                this.q.notifyDataSetChanged();
                h3();
                this.v = true;
                q3(340);
                X1();
                g3();
                p3();
                break;
            case R.id.tv_tag_change /* 2131365429 */:
                b4();
                break;
            case R.id.tv_tag_copy /* 2131365430 */:
                if (e2() != -1) {
                    M1();
                    BgBean.locusAnimBean locusanimbean2 = (BgBean.locusAnimBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.r.get(e2())), BgBean.locusAnimBean.class);
                    this.u = this.r.size() + 1;
                    L1(locusanimbean2);
                    locusanimbean2.setCreateTime(System.currentTimeMillis());
                    if (locusanimbean2.getAnimTime() == 0.0f) {
                        locusanimbean2.setAnimTime(1.0f);
                    }
                    this.r.add(locusanimbean2);
                    Iterator<BgBean.locusAnimBean> it3 = this.r.iterator();
                    while (it3.hasNext()) {
                        it3.next().setSelTag(false);
                    }
                    locusanimbean2.setSelTag(true);
                    this.q.notifyDataSetChanged();
                    h3();
                    this.v = true;
                    q3(340);
                    X1();
                    g3();
                    p3();
                    break;
                } else {
                    if (this.w) {
                        v3("请选中标记点后在操作");
                    } else {
                        glide.w_.a.m.b.f("请选中标记点后在操作");
                    }
                    this.w = false;
                    return;
                }
            case R.id.tv_tag_delete /* 2131365432 */:
                int e22 = e2();
                if (e22 != -1) {
                    String str = "【" + e22 + "】";
                    String str2 = "您确定要删除当前选中的标记点" + str + "吗？";
                    int indexOf = str2.indexOf(str);
                    SpannableString spannableString = new SpannableString(str2);
                    spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf, str.length() + indexOf, 17);
                    TipPop tipPop2 = new TipPop(i());
                    tipPop2.l0(spannableString);
                    tipPop2.p0(new w());
                    tipPop2.a0();
                    break;
                } else {
                    glide.w_.a.m.b.f("请选中标记点后在操作");
                    return;
                }
            case R.id.tv_tag_play /* 2131365437 */:
                V2();
                break;
            case R.id.tv_tag_reset /* 2131365439 */:
                d4(false);
                break;
            case R.id.tv_tag_time /* 2131365442 */:
                if (e2() != -1) {
                    M1();
                    BgBean.locusAnimBean locusanimbean3 = this.r.get(e2());
                    LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(i());
                    locusSetTimeDialog.h(0);
                    locusSetTimeDialog.g(new u(locusanimbean3));
                    locusSetTimeDialog.show();
                    float animTime = locusanimbean3.getAnimTime();
                    String valueOf = String.valueOf(animTime);
                    if (animTime >= 1.0f) {
                        valueOf = String.valueOf((int) animTime);
                    }
                    locusSetTimeDialog.m(valueOf);
                    break;
                } else {
                    if (this.w) {
                        v3("请选中标记点后在操作");
                    } else {
                        glide.w_.a.m.b.f("请选中标记点后在操作");
                    }
                    this.w = false;
                    return;
                }
        }
        this.w = false;
    }

    public boolean p2() {
        return this.Z == 1 || this.L;
    }

    public void p3() {
        String a2;
        this.C.setYanBo(this.l.getFinalIsYanBo());
        this.C.setSelTier(this.B);
        this.C.setLocusBgTier(this.H0);
        if (!TextUtils.equals("P", this.B)) {
            Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BgBean.RelevancePendantBean next = it.next();
                if (this.I0 == next.getId()) {
                    next.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new m0(this).getType()));
                    break;
                }
            }
        } else {
            this.C.setLocusAnimBeanList((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new l0(this).getType()));
            this.Q0 = this.C.isLoopLocusAnim();
        }
        for (int i2 = 0; i2 < this.C.getLocusAnimBeanList().size(); i2++) {
            this.C.getLocusAnimBeanList().get(i2).setSelTag(false);
            if (i2 == this.s0) {
                this.C.getLocusAnimBeanList().get(i2).setSelTag(true);
            }
        }
        PendantCustomEntity j2 = glide.r_.a.n.d.j("A");
        PendantCustomEntity j3 = glide.r_.a.n.d.j("B");
        PendantCustomEntity j4 = glide.r_.a.n.d.j("C");
        PendantCustomEntity j5 = glide.r_.a.n.d.j("U");
        PendantCustomEntity j6 = glide.r_.a.n.d.j("V");
        PendantCustomEntity j7 = glide.r_.a.n.d.j("W");
        for (BgBean.RelevancePendantBean relevancePendantBean : this.C.getRelevancePendantBeanList()) {
            relevancePendantBean.setSel(false);
            Iterator<PendantCustomEntity> it2 = glide.r_.a.n.d.g().iterator();
            while (it2.hasNext()) {
                if (relevancePendantBean.getId() == it2.next().getId().longValue()) {
                    relevancePendantBean.setSel(true);
                    glide.w_.a.m.a.b("aatt", "pendantBean.getPendantName():" + relevancePendantBean.getPendantName());
                }
            }
            if (j2 != null && j2.getId().longValue() == relevancePendantBean.getId()) {
                this.R0 = relevancePendantBean.isLoopLocusAnim();
                for (int i3 = 0; i3 < relevancePendantBean.getLocusAnimBeanList().size(); i3++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i3).setSelTag(false);
                    if (i3 == this.t0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i3).setSelTag(true);
                    }
                }
            }
            if (j3 != null && j3.getId().longValue() == relevancePendantBean.getId()) {
                this.S0 = relevancePendantBean.isLoopLocusAnim();
                for (int i4 = 0; i4 < relevancePendantBean.getLocusAnimBeanList().size(); i4++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i4).setSelTag(false);
                    if (i4 == this.u0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i4).setSelTag(true);
                    }
                }
            }
            if (j4 != null && j4.getId().longValue() == relevancePendantBean.getId()) {
                this.T0 = relevancePendantBean.isLoopLocusAnim();
                for (int i5 = 0; i5 < relevancePendantBean.getLocusAnimBeanList().size(); i5++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i5).setSelTag(false);
                    if (i5 == this.v0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i5).setSelTag(true);
                    }
                }
            }
            if (j5 != null && j5.getId().longValue() == relevancePendantBean.getId()) {
                this.U0 = relevancePendantBean.isLoopLocusAnim();
                for (int i6 = 0; i6 < relevancePendantBean.getLocusAnimBeanList().size(); i6++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i6).setSelTag(false);
                    if (i6 == this.w0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i6).setSelTag(true);
                    }
                }
            }
            if (j6 != null && j6.getId().longValue() == relevancePendantBean.getId()) {
                this.V0 = relevancePendantBean.isLoopLocusAnim();
                for (int i7 = 0; i7 < relevancePendantBean.getLocusAnimBeanList().size(); i7++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i7).setSelTag(false);
                    if (i7 == this.x0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i7).setSelTag(true);
                    }
                }
            }
            if (j7 != null && j7.getId().longValue() == relevancePendantBean.getId()) {
                this.W0 = relevancePendantBean.isLoopLocusAnim();
                for (int i8 = 0; i8 < relevancePendantBean.getLocusAnimBeanList().size(); i8++) {
                    relevancePendantBean.getLocusAnimBeanList().get(i8).setSelTag(false);
                    if (i8 == this.y0) {
                        relevancePendantBean.getLocusAnimBeanList().get(i8).setSelTag(true);
                    }
                }
            }
        }
        String s2 = glide.r_.a.n.d.s(this.C.getPendantTierShowHideInfo());
        if (TextUtils.equals(s2, this.C.getPendantTierShowHideInfo())) {
            a2 = glide.w_.a.m.f.a(this.C);
        } else {
            BgBean bgBean = (BgBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.a(this.C), BgBean.class);
            bgBean.setPendantTierShowHideInfo(s2);
            a2 = glide.w_.a.m.f.a(bgBean);
        }
        r3('D' + a2);
        glide.t_.a.f.f("aatt").f("selBgBean:" + a2);
    }

    public boolean q2() {
        return this.W == 1 || this.I;
    }

    public synchronized void q3(int i2) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.C(i2);
            glide.w_.a.m.a.a("sendMessageToClient_message:" + i2);
        }
    }

    public boolean r2() {
        return this.a0 == 1 || this.M;
    }

    public synchronized void r3(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.D(str);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void refreshFollow(glide.r_.a.d.p pVar) {
        if (pVar.a().equals("follow_change")) {
            i2();
        }
    }

    public boolean s2() {
        return this.b0 == 1 || this.N;
    }

    public final PendantCustomEntity s3() {
        PendantCustomEntity j2 = glide.r_.a.n.d.j(this.B);
        if (j2 != null) {
            glide.w_.a.m.a.b("aatt", "entity.isRelevance():" + j2.isRelevance());
            glide.r_.a.d.k kVar = new glide.r_.a.d.k(-1);
            kVar.e(glide.w_.a.m.f.a(j2));
            kVar.f(2);
            q.a.a.c.c().l(kVar);
        }
        return j2;
    }

    public boolean t2() {
        return this.c0 == 1 || this.O;
    }

    public void t3() {
        String str = this.B;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 3;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 4;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 5;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                q3(this.X != 1 ? 336 : 335);
                break;
            case 1:
                q3(this.Y != 1 ? 336 : 335);
                break;
            case 2:
                q3(this.Z != 1 ? 336 : 335);
                break;
            case 3:
                q3(this.W != 1 ? 336 : 335);
                break;
            case 4:
                q3(this.a0 != 1 ? 336 : 335);
                break;
            case 5:
                q3(this.b0 != 1 ? 336 : 335);
                break;
            case 6:
                q3(this.c0 != 1 ? 336 : 335);
                break;
        }
        q3(this.H ? 337 : 338);
        q3(this.viewLocus.getVisibility() == 0 ? 332 : 333);
        q3(339);
        q3(this.y ? 341 : 342);
        p3();
        u3();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tierPendantChangeEvent(glide.r_.a.d.v0 v0Var) {
        if (v0Var.a() == 0) {
            if (this.F != null && o()) {
                this.F.a(this.B);
            }
            glide.w_.a.m.a.b("aatt", "event.getPendantTier():" + v0Var.c());
            if (TextUtils.equals(v0Var.c(), this.B)) {
                this.A.notifyDataSetChanged();
                PendantCustomEntity j2 = glide.r_.a.n.d.j(this.B);
                if (j2 != null) {
                    this.r.clear();
                    Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BgBean.RelevancePendantBean next = it.next();
                        if (j2.getId().longValue() == next.getId()) {
                            this.r.addAll((List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(next.getLocusAnimBeanList()), new b0(this).getType()));
                            this.I0 = next.getId();
                            break;
                        }
                    }
                    l3();
                    h3();
                    X1();
                    p3();
                } else {
                    List<BgBean.locusAnimBean> list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.r), new c0(this).getType());
                    Iterator<BgBean.RelevancePendantBean> it2 = this.C.getRelevancePendantBeanList().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        BgBean.RelevancePendantBean next2 = it2.next();
                        if (this.I0 == next2.getId()) {
                            next2.setLocusAnimBeanList(list);
                            this.I0 = -2L;
                            break;
                        }
                    }
                    this.r.clear();
                    l3();
                    h3();
                    X1();
                    p3();
                }
            } else {
                p3();
            }
            E3(d2());
        }
    }

    public final boolean u2() {
        return this.I || this.J || this.K || this.L || this.M || this.N || this.O;
    }

    public void u3() {
        LSOSegmentLiveTest lSOSegmentLiveTest = this.n;
        if (lSOSegmentLiveTest == null || lSOSegmentLiveTest.getCameraLayer() == null) {
            return;
        }
        boolean z2 = this.n.getCameraLayer().W() == 0;
        StringBuilder sb = new StringBuilder();
        sb.append(this.z0);
        sb.append("_");
        sb.append(z2);
        sb.append("_");
        sb.append(this.W == 1);
        sb.append("_");
        sb.append(this.s0);
        String sb2 = sb.toString();
        PendantCustomEntity j2 = glide.r_.a.n.d.j("A");
        PendantCustomEntity j3 = glide.r_.a.n.d.j("B");
        PendantCustomEntity j4 = glide.r_.a.n.d.j("C");
        PendantCustomEntity j5 = glide.r_.a.n.d.j("U");
        PendantCustomEntity j6 = glide.r_.a.n.d.j("V");
        PendantCustomEntity j7 = glide.r_.a.n.d.j("W");
        boolean isOpenVoice = j2 != null ? j2.getIsOpenVoice() : false;
        boolean isOpenVoice2 = j3 != null ? j3.getIsOpenVoice() : false;
        boolean isOpenVoice3 = j4 != null ? j4.getIsOpenVoice() : false;
        boolean isOpenVoice4 = j5 != null ? j5.getIsOpenVoice() : false;
        boolean isOpenVoice5 = j6 != null ? j6.getIsOpenVoice() : false;
        boolean isOpenVoice6 = j7 != null ? j7.getIsOpenVoice() : false;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("&");
        sb3.append(glide.r_.a.n.d.u("A"));
        sb3.append("_");
        sb3.append(isOpenVoice);
        sb3.append("_");
        sb3.append(this.A0);
        sb3.append("_");
        sb3.append(this.X == 1);
        sb3.append("_");
        sb3.append(this.t0);
        String sb4 = sb3.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append("&");
        sb5.append(glide.r_.a.n.d.u("B"));
        sb5.append("_");
        sb5.append(isOpenVoice2);
        sb5.append("_");
        sb5.append(this.B0);
        sb5.append("_");
        sb5.append(this.Y == 1);
        sb5.append("_");
        sb5.append(this.u0);
        String sb6 = sb5.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append("&");
        sb7.append(glide.r_.a.n.d.u("C"));
        sb7.append("_");
        sb7.append(isOpenVoice3);
        sb7.append("_");
        sb7.append(this.C0);
        sb7.append("_");
        sb7.append(this.Z == 1);
        sb7.append("_");
        sb7.append(this.v0);
        String sb8 = sb7.toString();
        StringBuilder sb9 = new StringBuilder();
        sb9.append("&");
        sb9.append(glide.r_.a.n.d.u("U"));
        sb9.append("_");
        sb9.append(isOpenVoice4);
        sb9.append("_");
        sb9.append(this.D0);
        sb9.append("_");
        sb9.append(this.a0 == 1);
        sb9.append("_");
        sb9.append(this.w0);
        String sb10 = sb9.toString();
        StringBuilder sb11 = new StringBuilder();
        sb11.append("&");
        sb11.append(glide.r_.a.n.d.u("V"));
        sb11.append("_");
        sb11.append(isOpenVoice5);
        sb11.append("_");
        sb11.append(this.E0);
        sb11.append("_");
        sb11.append(this.b0 == 1);
        sb11.append("_");
        sb11.append(this.x0);
        String sb12 = sb11.toString();
        StringBuilder sb13 = new StringBuilder();
        sb13.append("&");
        sb13.append(glide.r_.a.n.d.u("W"));
        sb13.append("_");
        sb13.append(isOpenVoice6);
        sb13.append("_");
        sb13.append(this.F0);
        sb13.append("_");
        sb13.append(this.c0 == 1);
        sb13.append("_");
        sb13.append(this.y0);
        String str = sb2 + sb4 + sb6 + sb8 + sb10 + sb12 + sb13.toString();
        if (TextUtils.equals(this.G0, str)) {
            return;
        }
        this.G0 = str;
        r3('F' + str);
    }

    public final void v2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("A")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("A");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "A")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.t0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.t0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.t0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "A")) {
                    this.r.get(this.t0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.t0 = 0;
            } else {
                this.t0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.t0 == 0) {
                if (TextUtils.equals(this.B, "A")) {
                    this.r.get(this.t0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.t0 = 0;
                if (TextUtils.equals(this.B, "A")) {
                    this.r.get(this.t0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.t0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "A")) {
                    this.r.get(this.t0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.t0 = 0;
            } else {
                this.t0 = i6 + 1;
            }
        }
        this.X = 0;
        if (TextUtils.equals(this.B, "A")) {
            int i7 = this.t0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.t0).setSelTag(false);
                int i8 = this.t0 - 1;
                this.t0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.t0).setSelTag(false);
                int i9 = this.t0 + 1;
                this.t0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.t0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.t0);
            q.a.a.c.c().l(yVar);
        }
        N1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.t0);
        m1 l2 = glide.r_.a.p.x.l("A");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.t0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.A0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "A")) {
                h3();
            }
            W3();
        } else {
            G2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    public synchronized void v3(String str) {
        ControllerService s2 = ((MyApp) CommonApp.e()).s();
        if (s2 != null && s2.v() == 1 && s2.x() == 3) {
            s2.G(str);
        }
    }

    public final void w2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("B")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("B");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "B")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.u0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.u0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.u0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "B")) {
                    this.r.get(this.u0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.u0 = 0;
            } else {
                this.u0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.u0 == 0) {
                if (TextUtils.equals(this.B, "B")) {
                    this.r.get(this.u0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.u0 = 0;
                if (TextUtils.equals(this.B, "B")) {
                    this.r.get(this.u0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.u0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "B")) {
                    this.r.get(this.u0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.u0 = 0;
            } else {
                this.u0 = i6 + 1;
            }
        }
        this.Y = 0;
        if (TextUtils.equals(this.B, "B")) {
            int i7 = this.u0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.u0).setSelTag(false);
                int i8 = this.u0 - 1;
                this.u0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.u0).setSelTag(false);
                int i9 = this.u0 + 1;
                this.u0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.u0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.u0);
            q.a.a.c.c().l(yVar);
        }
        O1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.u0);
        m1 l2 = glide.r_.a.p.x.l("B");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.u0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.B0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "B")) {
                h3();
            }
            W3();
        } else {
            H2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    public final void w3() {
        if (this.t) {
            this.llAllMove.setBackgroundResource(R.drawable.sel_click_pendant_adjust_bg_22);
            this.tvAllMove.setText("已开全局飞行");
        } else {
            this.llAllMove.setBackgroundResource(R.drawable.sel_click_pendant_adjust_bg2_22);
            this.tvAllMove.setText("已关全局飞行");
        }
    }

    public final void x2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("C")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("C");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "C")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.v0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.v0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.v0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "C")) {
                    this.r.get(this.v0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.v0 = 0;
            } else {
                this.v0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.v0 == 0) {
                if (TextUtils.equals(this.B, "C")) {
                    this.r.get(this.v0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.v0 = 0;
                if (TextUtils.equals(this.B, "C")) {
                    this.r.get(this.v0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.v0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "C")) {
                    this.r.get(this.v0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.v0 = 0;
            } else {
                this.v0 = i6 + 1;
            }
        }
        this.Z = 0;
        if (TextUtils.equals(this.B, "C")) {
            int i7 = this.v0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.v0).setSelTag(false);
                int i8 = this.v0 - 1;
                this.v0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.v0).setSelTag(false);
                int i9 = this.v0 + 1;
                this.v0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.v0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.v0);
            q.a.a.c.c().l(yVar);
        }
        P1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.v0);
        m1 l2 = glide.r_.a.p.x.l("C");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.v0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.C0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "C")) {
                h3();
            }
            W3();
        } else {
            I2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    public void x3(String str) {
        char c2;
        Iterator<String> it;
        PendantTierBean pendantTierBean;
        char c3;
        String str2 = !this.l.getFinalIsYanBo() ? "P" : str;
        if (!TextUtils.equals(this.H0, str2)) {
            this.H0 = str2;
        }
        Iterator<PendantTierBean> it2 = this.E.iterator();
        PendantTierBean pendantTierBean2 = null;
        PendantTierBean pendantTierBean3 = null;
        PendantTierBean pendantTierBean4 = null;
        PendantTierBean pendantTierBean5 = null;
        PendantTierBean pendantTierBean6 = null;
        PendantTierBean pendantTierBean7 = null;
        PendantTierBean pendantTierBean8 = null;
        while (true) {
            PendantTierBean pendantTierBean9 = pendantTierBean3;
            if (!it2.hasNext()) {
                List<String> d2 = glide.r_.a.p.d0.d(this.H0);
                this.E.clear();
                Iterator<String> it3 = d2.iterator();
                while (it3.hasNext()) {
                    String next = it3.next();
                    next.hashCode();
                    switch (next.hashCode()) {
                        case 65:
                            if (next.equals("A")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 66:
                            if (next.equals("B")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 67:
                            if (next.equals("C")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 80:
                            if (next.equals("P")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 85:
                            if (next.equals("U")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 86:
                            if (next.equals("V")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case 87:
                            if (next.equals("W")) {
                                c2 = 6;
                                break;
                            }
                            break;
                    }
                    c2 = 65535;
                    switch (c2) {
                        case 0:
                            if (pendantTierBean9 != null) {
                                it = it3;
                                pendantTierBean = pendantTierBean9;
                                this.E.add(pendantTierBean);
                                continue;
                            }
                            break;
                        case 1:
                            if (pendantTierBean4 != null) {
                                this.E.add(pendantTierBean4);
                                break;
                            }
                            break;
                        case 2:
                            if (pendantTierBean5 != null) {
                                this.E.add(pendantTierBean5);
                                break;
                            }
                            break;
                        case 3:
                            if (pendantTierBean2 != null) {
                                this.E.add(pendantTierBean2);
                                break;
                            }
                            break;
                        case 4:
                            if (pendantTierBean6 != null) {
                                this.E.add(pendantTierBean6);
                                break;
                            }
                            break;
                        case 5:
                            if (pendantTierBean7 != null) {
                                this.E.add(pendantTierBean7);
                                break;
                            }
                            break;
                        case 6:
                            if (pendantTierBean8 != null) {
                                this.E.add(pendantTierBean8);
                                break;
                            }
                            break;
                    }
                    it = it3;
                    pendantTierBean = pendantTierBean9;
                    pendantTierBean9 = pendantTierBean;
                    it3 = it;
                }
                this.D.notifyDataSetChanged();
                p3();
                return;
            }
            PendantTierBean next2 = it2.next();
            Iterator<PendantTierBean> it4 = it2;
            String tierName = next2.getTierName();
            tierName.hashCode();
            switch (tierName.hashCode()) {
                case 65:
                    if (tierName.equals("A")) {
                        c3 = 0;
                        break;
                    }
                    break;
                case 66:
                    if (tierName.equals("B")) {
                        c3 = 1;
                        break;
                    }
                    break;
                case 67:
                    if (tierName.equals("C")) {
                        c3 = 2;
                        break;
                    }
                    break;
                case 80:
                    if (tierName.equals("P")) {
                        c3 = 3;
                        break;
                    }
                    break;
                case 85:
                    if (tierName.equals("U")) {
                        c3 = 4;
                        break;
                    }
                    break;
                case 86:
                    if (tierName.equals("V")) {
                        c3 = 5;
                        break;
                    }
                    break;
                case 87:
                    if (tierName.equals("W")) {
                        c3 = 6;
                        break;
                    }
                    break;
            }
            c3 = 65535;
            switch (c3) {
                case 0:
                    pendantTierBean3 = next2;
                    continue;
                case 1:
                    pendantTierBean4 = next2;
                    break;
                case 2:
                    pendantTierBean5 = next2;
                    break;
                case 3:
                    pendantTierBean2 = next2;
                    break;
                case 4:
                    pendantTierBean6 = next2;
                    break;
                case 5:
                    pendantTierBean7 = next2;
                    break;
                case 6:
                    pendantTierBean8 = next2;
                    break;
            }
            pendantTierBean3 = pendantTierBean9;
            it2 = it4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y2(int r33) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.y2(int):void");
    }

    public final void y3() {
        this.x.post(new b());
    }

    public final void z2(int i2) {
        long j2;
        if (this.I && glide.r_.a.n.d.u("U")) {
            return;
        }
        PendantCustomEntity j3 = glide.r_.a.n.d.j("U");
        ArrayList arrayList = new ArrayList();
        Iterator<BgBean.RelevancePendantBean> it = this.C.getRelevancePendantBeanList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BgBean.RelevancePendantBean next = it.next();
            if (j3 != null && j3.getId().longValue() == next.getId()) {
                arrayList.addAll(next.getLocusAnimBeanList());
                break;
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (TextUtils.equals(this.B, "U")) {
            for (int i3 = 0; i3 < this.r.size(); i3++) {
                this.r.get(i3).setSelTag(false);
            }
        }
        if (this.w0 == -1) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                if (((BgBean.locusAnimBean) arrayList.get(i4)).isSelTag()) {
                    this.w0 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i2 == 0) {
            int i5 = this.w0;
            if (i5 == 0) {
                if (TextUtils.equals(this.B, "U")) {
                    this.r.get(this.w0).setSelTag(true);
                    return;
                }
                return;
            } else if (i5 == -1) {
                this.w0 = 0;
            } else {
                this.w0 = i5 - 1;
            }
        } else if (i2 == 1) {
            if (this.w0 == 0) {
                if (TextUtils.equals(this.B, "U")) {
                    this.r.get(this.w0).setSelTag(true);
                    return;
                }
                return;
            } else {
                this.w0 = 0;
                if (TextUtils.equals(this.B, "U")) {
                    this.r.get(this.w0).setSelTag(true);
                }
            }
        } else if (i2 == 2) {
            int size = arrayList.size() - 1;
            int i6 = this.w0;
            if (size == i6) {
                if (TextUtils.equals(this.B, "U")) {
                    this.r.get(this.w0).setSelTag(true);
                    return;
                }
                return;
            } else if (i6 == -1) {
                this.w0 = 0;
            } else {
                this.w0 = i6 + 1;
            }
        }
        this.a0 = 0;
        if (TextUtils.equals(this.B, "U")) {
            int i7 = this.w0;
            if (i7 <= 0) {
                this.r.get(i7).setSelTag(true);
                h3();
            } else if (i2 == 0) {
                this.r.get(i7 + 1).setSelTag(true);
                h3();
                this.r.get(this.w0).setSelTag(false);
                int i8 = this.w0 - 1;
                this.w0 = i8;
                this.r.get(i8).setSelTag(true);
            } else if (i2 == 2) {
                this.r.get(i7 - 1).setSelTag(true);
                h3();
                this.r.get(this.w0).setSelTag(false);
                int i9 = this.w0 + 1;
                this.w0 = i9;
                this.r.get(i9).setSelTag(true);
            }
            this.q.notifyDataSetChanged();
            this.rvLocus.scrollToPosition(this.w0);
            glide.r_.a.d.y yVar = new glide.r_.a.d.y(2);
            yVar.l(this.w0);
            q.a.a.c.c().l(yVar);
        }
        R1();
        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) arrayList.get(this.w0);
        m1 l2 = glide.r_.a.p.x.l("U");
        if (l2 == null) {
            return;
        }
        float I = l2.I();
        float R = l2.R();
        float O = l2.O();
        float P = l2.P();
        float Q = l2.Q();
        long animTimeLong = locusanimbean.getAnimTimeLong();
        if (i2 == 0) {
            int size2 = arrayList.size();
            int i10 = this.w0;
            j2 = animTimeLong;
            if (size2 > i10 + 1) {
                j2 = ((BgBean.locusAnimBean) arrayList.get(i10 + 1)).getAnimTimeLong();
            }
        } else {
            j2 = animTimeLong;
        }
        U1(locusanimbean);
        float layerWidth = locusanimbean.getLayerWidth();
        float layerHeight = locusanimbean.getLayerHeight();
        float centerX = locusanimbean.getCenterX();
        float centerY = locusanimbean.getCenterY();
        float layerRotation = locusanimbean.getLayerRotation();
        if (!this.D0 || j2 == 0) {
            l2.D0(layerWidth, layerHeight);
            l2.k0(centerX, centerY);
            l2.B0(layerRotation);
            if (TextUtils.equals(this.B, "U")) {
                h3();
            }
            W3();
        } else {
            J2(j2, l2, I, R, O, P, Q, layerWidth, layerHeight, centerX, centerY, layerRotation, i2 == 0);
        }
        u3();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x088b, code lost:
    
        if (r2.equals("C") == false) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0a2e, code lost:
    
        if (r2.equals("C") == false) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012b, code lost:
    
        if (r4.equals("B") == false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z3(glide.r_.a.d.k r22) {
        /*
            Method dump skipped, instructions count: 3220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.pop.LocusAnimPop.z3(glide.r_.a.d.k):void");
    }
}
