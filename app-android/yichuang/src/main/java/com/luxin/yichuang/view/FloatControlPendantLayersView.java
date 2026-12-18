package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatDialogAllPendantAdapter;
import com.luxin.yichuang.adapter.FloatDialogRelevancePendantAdapter;
import com.luxin.yichuang.adapter.FloatPendantLayersAdapter;
import com.luxin.yichuang.adapter.LsShowBgAdapter;
import com.luxin.yichuang.adapter.LsShowThemeAdapter;
import com.luxin.yichuang.adapter.PendantBatchClassifyTabAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.FloatPendantChangeDialogLayersBean;
import com.luxin.yichuang.bean.LiveUseVipBean;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.event.ControlThemeInfoEvent;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatControlPendantLayersView extends FrameLayout {
    public LsShowBgAdapter A;
    public CountDownTimer B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public Context a;
    public BgBean b;
    public List<PendantTierBean> c;
    public FloatPendantLayersAdapter d;
    public Timer e;

    /* renamed from: f, reason: collision with root package name */
    public int f174f;

    @BindView(R.id.fl_btn_bg_prompt)
    public FrameLayout flBtnBgPrompt;
    public List<BgBean.RelevancePendantBean> g;
    public List<PendantCustomEntity> h;
    public FloatDialogAllPendantAdapter i;

    @BindView(R.id.iv_btn_bg_auto_play_float)
    public ImageView ivBtnBgAutoPlayFloat;

    @BindView(R.id.iv_btn_bg_sound_change)
    public ImageView ivBtnBgSoundChange;

    @BindView(R.id.iv_btn_foreground_sound_switch)
    public ImageView ivBtnForegroundSoundSwitch;

    @BindView(R.id.iv_btn_green_live)
    public ImageView ivBtnGreenLive;

    @BindView(R.id.iv_btn_rx_reset)
    public ImageView ivBtnRxReset;

    @BindView(R.id.iv_btn_search_float)
    public ImageView ivBtnSearchFloat;

    @BindView(R.id.iv_foreground_switch)
    public ImageView ivForegroundSwitch;

    @BindView(R.id.iv_ls_tag)
    public ImageView ivLsTag;

    @BindView(R.id.iv_pendant_lock_switch)
    public ImageView ivPendantLockSwitch;

    @BindView(R.id.iv_quick_actions)
    public ImageView ivQuickActions;

    @BindView(R.id.iv_split_arrow)
    public ImageView ivSplitArrow;

    @BindView(R.id.iv_zbj_lp)
    public ImageView ivZbjLp;
    public FloatDialogRelevancePendantAdapter j;
    public List<FloatPendantChangeDialogLayersBean> k;
    public int l;

    @BindView(R.id.ll_all_pendant)
    public LinearLayout llAllPendant;

    @BindView(R.id.ll_all_tab_container)
    public LinearLayout llAllTabContainer;

    @BindView(R.id.ll_auto_play_bg_root2)
    public LinearLayout llAutoPlayBgRoot2;

    @BindView(R.id.ll_btn_bg_auto_play_float)
    public LinearLayout llBtnBgAutoPlayFloat;

    @BindView(R.id.ll_btn_bg_auto_play_float1)
    public LinearLayout llBtnBgAutoPlayFloat1;

    @BindView(R.id.ll_btn_bg_sound_change)
    public LinearLayout llBtnBgSoundChange;

    @BindView(R.id.ll_btn_foreground_sound_switch)
    public LinearLayout llBtnForegroundSoundSwitch;

    @BindView(R.id.ll_btn_goto_position1)
    public LinearLayout llBtnGotoPosition1;

    @BindView(R.id.ll_btn_goto_position2)
    public LinearLayout llBtnGotoPosition2;

    @BindView(R.id.ll_btn_green_live)
    public LinearLayout llBtnGreenLive;

    @BindView(R.id.ll_btn_last_theme)
    public LinearLayout llBtnLastTheme;

    @BindView(R.id.ll_btn_next_theme)
    public LinearLayout llBtnNextTheme;

    @BindView(R.id.ll_btn_quick_actions)
    public LinearLayout llBtnQuickActions;

    @BindView(R.id.ll_btn_rx_reset)
    public LinearLayout llBtnRxReset;

    @BindView(R.id.ll_btn_rx_switch)
    public LinearLayout llBtnRxSwitch;

    @BindView(R.id.ll_btn_search_float)
    public LinearLayout llBtnSearchFloat;

    @BindView(R.id.ll_foreground_switch)
    public LinearLayout llForegroundSwitch;

    @BindView(R.id.ll_gd_pp)
    public LinearLayout llGdPp;

    @BindView(R.id.ll_ls_show)
    public LinearLayout llLsShow;

    @BindView(R.id.ll_pendant_lock)
    public LinearLayout llPendantLock;

    @BindView(R.id.ll_pendant_lock_switch)
    public LinearLayout llPendantLockSwitch;

    @BindView(R.id.ll_quick_actions_btn_container)
    public LinearLayout llQuickActionsBtnContainer;

    @BindView(R.id.ll_relevance_and_all_pendant_dialog)
    public LinearLayout llRelevanceAndAllPendantDialog;

    @BindView(R.id.ll_relevance_tab_container)
    public LinearLayout llRelevanceTabContainer;

    @BindView(R.id.ll_sc_bh)
    public LinearLayout llScBh;

    @BindView(R.id.ll_show_locus_view)
    public LinearLayout llShowLocusView;
    public String m;
    public List<PendantTierBean> n;
    public boolean o;
    public boolean p;
    public TemplateEntity q;
    public TextView r;

    @BindView(R.id.rv_all_pendant)
    public RecyclerView rvAllPendant;

    @BindView(R.id.rv_classify_title)
    public RecyclerView rvClassifyTitle;

    @BindView(R.id.rv_layers)
    public RecyclerView rvLayers;

    @BindView(R.id.rv_relevance_pendant)
    public RecyclerView rvRelevancePendant;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;

    @BindView(R.id.rv_zt_bg)
    public RecyclerView rvZtBg;
    public PendantBatchClassifyTabAdapter s;
    public List<PendantClassifyEntity> t;

    @BindView(R.id.tv_add_pendant_to_tier)
    public TextView tvAddPendantToTier;

    @BindView(R.id.tv_bg_name)
    public TextView tvBgName;

    @BindView(R.id.tv_btn_all_pendant)
    public TextView tvBtnAllPendant;

    @BindView(R.id.tv_btn_bg_auto_play_float)
    public TextView tvBtnBgAutoPlayFloat;

    @BindView(R.id.tv_btn_bg_pause)
    public TextView tvBtnBgPause;

    @BindView(R.id.tv_btn_bg_sound_change)
    public TextView tvBtnBgSoundChange;

    @BindView(R.id.tv_btn_bg_auto_play_float1)
    public TextView tvBtnBgSutoPlayFloat1;

    @BindView(R.id.tv_btn_blue_live)
    public TextView tvBtnBlueLive;

    @BindView(R.id.tv_btn_change_bg3)
    public TextView tvBtnChangeBg3;

    @BindView(R.id.tv_btn_clean_pendant)
    public TextView tvBtnCleanPendant;

    @BindView(R.id.tv_btn_del_all_pendant)
    public TextView tvBtnDelAllPendant;

    @BindView(R.id.tv_btn_foreground_sound_switch)
    public TextView tvBtnForegroundSoundSwitch;

    @BindView(R.id.tv_btn_green_live)
    public TextView tvBtnGreenLive;

    @BindView(R.id.tv_btn_no_green_live)
    public TextView tvBtnNoGreenLive;

    @BindView(R.id.tv_btn_original_live)
    public TextView tvBtnOriginalLive;

    @BindView(R.id.tv_btn_pendant_lock)
    public TextView tvBtnPendantLock;

    @BindView(R.id.tv_btn_pendant_lock_un)
    public TextView tvBtnPendantLockUn;

    @BindView(R.id.tv_btn_quick_actions)
    public TextView tvBtnQuickActions;

    @BindView(R.id.tv_btn_relevance_and_all_pendant_close)
    public TextView tvBtnRelevanceAndAllPendantClose;

    @BindView(R.id.tv_btn_relevance_pendant)
    public TextView tvBtnRelevancePendant;

    @BindView(R.id.tv_btn_rx_reset)
    public TextView tvBtnRxReset;

    @BindView(R.id.tv_btn_search_float)
    public TextView tvBtnSearchFloat;

    @BindView(R.id.tv_btn_show_yqm)
    public TextView tvBtnShowYqm;

    @BindView(R.id.tv_current_bg_desc)
    public TextView tvCurrentBgDesc;

    @BindView(R.id.tv_foreground_switch)
    public TextView tvForegroundSwitch;

    @BindView(R.id.tv_last_theme_bg_counts_desc)
    public TextView tvLastBgNum;

    @BindView(R.id.tv_ls_tag)
    public TextView tvLsTag;

    @BindView(R.id.tv_next_theme_bg_counts_desc)
    public TextView tvNextBgNum;

    @BindView(R.id.tv_pendant_lock_switch)
    public TextView tvPendantLockSwitch;

    @BindView(R.id.tv_refresh_slt)
    public TextView tvRefreshSlt;

    @BindView(R.id.tv_sc_bh)
    public TextView tvScBh;

    @BindView(R.id.tv_toast)
    public TextView tvToast;

    @BindView(R.id.tv_zbj_lp)
    public TextView tvZbjLp;
    public int u;
    public List<PendantCustomEntity> v;

    @BindView(R.id.view_btn_all_pendant)
    public View viewBtnAllPendant;

    @BindView(R.id.view_btn_relevance_pendant)
    public View viewBtnRelevancePendant;
    public List<PendantCustomEntity> w;
    public List<BgBean.RelevancePendantBean> x;
    public String y;
    public LsShowThemeAdapter z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnLongClickListener {
        public a(FloatControlPendantLayersView floatControlPendantLayersView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            e0.a(CommonApp.e(), 90);
            glide.r_.a.p.n.W().V().E(9);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnLongClickListener {
        public b(FloatControlPendantLayersView floatControlPendantLayersView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            e0.a(CommonApp.e(), 90);
            glide.r_.a.p.n.W().V().E(9);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(FloatControlPendantLayersView.this.a, 90);
            PendantClassifyEntity pendantClassifyEntity = (PendantClassifyEntity) FloatControlPendantLayersView.this.t.get(i);
            if (pendantClassifyEntity.isSel()) {
                return;
            }
            ((PendantClassifyEntity) FloatControlPendantLayersView.this.t.get(FloatControlPendantLayersView.this.u)).setSel(false);
            pendantClassifyEntity.setSel(true);
            FloatControlPendantLayersView.this.u = i;
            FloatControlPendantLayersView floatControlPendantLayersView = FloatControlPendantLayersView.this;
            floatControlPendantLayersView.G(floatControlPendantLayersView.u);
            FloatControlPendantLayersView.this.s.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<Long>> {
        public d(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<LiveUseVipBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            FloatControlPendantLayersView.this.J("请求会员信息失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveUseVipBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                return;
            }
            boolean z = baseObjectResponse.getData().getVip() == 1;
            boolean z2 = baseObjectResponse.getData().getVipType2() == 1;
            boolean z3 = baseObjectResponse.getData().getVipType2() == 3;
            boolean z4 = baseObjectResponse.getData().getVipType2() == 5;
            boolean z5 = baseObjectResponse.getData().getVipType2() == 6;
            boolean z6 = baseObjectResponse.getData().getIsTimeOut() == 0;
            boolean z7 = baseObjectResponse.getData().getTiYanOut() == 0;
            glide.w_.a.b.b.a = z;
            glide.w_.a.b.b.b = z2;
            glide.w_.a.b.b.c = z4;
            glide.w_.a.b.b.d = z5;
            glide.w_.a.b.b.e = z3;
            glide.w_.a.b.b.f416f = z6;
            glide.w_.a.b.b.g = z7;
            glide.w_.a.b.b.h = baseObjectResponse.getData().getDaoruTimeOutTy();
            glide.w_.a.b.b.i = baseObjectResponse.getData().getDaoruTimeOutPt();
            if (z || z4) {
                FloatControlPendantLayersView.this.H(246);
            } else {
                q.a.a.c.c().l(new glide.r_.a.d.j("挂件全锁需要直播端账号开通SVIP才可以操作！"));
            }
            glide.w_.a.m.a.b("aaat", "遥控端请求，是否超级会员：" + z + "，是否特供会员：" + z4 + "，是否特惠会员：" + z2 + "，是否特邀会员：" + z3 + "，是否在体验期：" + z6);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<PendantCustomEntity>> {
        public f(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TypeToken<List<PendantCustomEntity>> {
        public g(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends TypeToken<List<PendantClassifyEntity>> {
        public h(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TypeToken<List<PendantTierBean>> {
        public i(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends TypeToken<List<PendantTierBean>> {
        public j(FloatControlPendantLayersView floatControlPendantLayersView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.b {
        public k(FloatControlPendantLayersView floatControlPendantLayersView) {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            int id = view.getId();
            if (id == 2131363184) {
                glide.r_.a.p.n.W().Q(i, true);
            } else {
                if (id != 2131363414) {
                    return;
                }
                glide.r_.a.p.n.W().Q(i, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends CountDownTimer {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j, long j2, long j3, long j4) {
            super(j, j2);
            this.a = j3;
            this.b = j4;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            FloatControlPendantLayersView.this.B();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            String j2 = glide.w_.a.m.j.j((this.a - j) + this.b);
            if (FloatControlPendantLayersView.this.tvZbjLp == null || TextUtils.isEmpty(j2)) {
                return;
            }
            FloatControlPendantLayersView.this.tvZbjLp.setText(j2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatControlPendantLayersView.this.c == null || FloatControlPendantLayersView.this.c.size() <= 0) {
                return;
            }
            ((PendantTierBean) FloatControlPendantLayersView.this.c.get(FloatControlPendantLayersView.this.c.size() - 1)).setForegroundSwitchOpen(true);
            FloatControlPendantLayersView.this.d.notifyItemChanged(FloatControlPendantLayersView.this.c.size() - 1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatControlPendantLayersView.this.c == null || FloatControlPendantLayersView.this.c.size() <= 0) {
                return;
            }
            ((PendantTierBean) FloatControlPendantLayersView.this.c.get(FloatControlPendantLayersView.this.c.size() - 1)).setForegroundSwitchOpen(false);
            FloatControlPendantLayersView.this.d.notifyItemChanged(FloatControlPendantLayersView.this.c.size() - 1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatControlPendantLayersView.this.c == null || FloatControlPendantLayersView.this.c.size() <= 0) {
                return;
            }
            ((PendantTierBean) FloatControlPendantLayersView.this.c.get(FloatControlPendantLayersView.this.c.size() - 1)).setForegroundSoundOpen(true);
            FloatControlPendantLayersView.this.d.notifyItemChanged(FloatControlPendantLayersView.this.c.size() - 1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatControlPendantLayersView.this.c == null || FloatControlPendantLayersView.this.c.size() <= 0) {
                return;
            }
            ((PendantTierBean) FloatControlPendantLayersView.this.c.get(FloatControlPendantLayersView.this.c.size() - 1)).setForegroundSoundOpen(false);
            FloatControlPendantLayersView.this.d.notifyItemChanged(FloatControlPendantLayersView.this.c.size() - 1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements Runnable {
        public final /* synthetic */ int a;

        public q(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatControlPendantLayersView.this.rvZt.smoothScrollToPosition(this.a);
            FloatControlPendantLayersView floatControlPendantLayersView = FloatControlPendantLayersView.this;
            floatControlPendantLayersView.A(floatControlPendantLayersView.rvZt);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r implements Runnable {
        public final /* synthetic */ int a;

        public r(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatControlPendantLayersView.this.rvZtBg.smoothScrollToPosition(this.a);
            FloatControlPendantLayersView floatControlPendantLayersView = FloatControlPendantLayersView.this;
            floatControlPendantLayersView.A(floatControlPendantLayersView.rvZtBg);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends RecyclerView.OnScrollListener {
        public s() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            FloatControlPendantLayersView.this.A(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements glide.i_.a.a.a.g.b {
        public t() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            int id = view.getId();
            if (id == 2131362237) {
                FloatControlPendantLayersView.this.H(216);
            } else {
                if (id != 2131363184) {
                    return;
                }
                glide.r_.a.p.n.W().P(i);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u extends RecyclerView.OnScrollListener {
        public u() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            FloatControlPendantLayersView.this.A(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements glide.i_.a.a.a.g.b {
        public v() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            FloatControlPendantLayersView floatControlPendantLayersView = FloatControlPendantLayersView.this;
            floatControlPendantLayersView.y = ((PendantTierBean) floatControlPendantLayersView.c.get(i)).getTierName();
            switch (view.getId()) {
                case R.id.fl_btn_foreground_change /* 2131362157 */:
                    glide.r_.a.p.n.W().P0();
                    return;
                case R.id.fl_btn_foreground_sound_switch /* 2131362158 */:
                    FloatControlPendantLayersView.this.H(225);
                    return;
                case R.id.fl_tp_type_sel_pop /* 2131362284 */:
                    FloatControlPendantLayersView.this.d.q(false);
                    FloatControlPendantLayersView.this.d.notifyItemChanged(i);
                    return;
                case R.id.iv_djw_bottom /* 2131362433 */:
                case R.id.iv_pendant_front /* 2131362628 */:
                case R.id.iv_portrait_front /* 2131362663 */:
                    ArrayList arrayList = new ArrayList();
                    String tierName = ((PendantTierBean) FloatControlPendantLayersView.this.d.getItem(i)).getTierName();
                    for (PendantTierBean pendantTierBean : FloatControlPendantLayersView.this.c) {
                        if ("PABCUVWD".contains(pendantTierBean.getTierName())) {
                            arrayList.add(pendantTierBean.getTierName());
                        }
                    }
                    if (TextUtils.isEmpty(tierName)) {
                        return;
                    }
                    glide.r_.a.p.n.W().K0(arrayList, tierName, false);
                    return;
                case R.id.iv_djw_top /* 2131362447 */:
                case R.id.iv_pendant_behind /* 2131362624 */:
                case R.id.iv_portrait_behind /* 2131362661 */:
                    ArrayList arrayList2 = new ArrayList();
                    String tierName2 = ((PendantTierBean) FloatControlPendantLayersView.this.d.getItem(i)).getTierName();
                    for (PendantTierBean pendantTierBean2 : FloatControlPendantLayersView.this.c) {
                        if ("PABCUVWD".contains(pendantTierBean2.getTierName())) {
                            arrayList2.add(pendantTierBean2.getTierName());
                        }
                    }
                    if (TextUtils.isEmpty(tierName2)) {
                        return;
                    }
                    glide.r_.a.p.n.W().K0(arrayList2, tierName2, true);
                    return;
                case R.id.ll_frame_state /* 2131363135 */:
                    FloatControlPendantLayersView floatControlPendantLayersView2 = FloatControlPendantLayersView.this;
                    floatControlPendantLayersView2.H(floatControlPendantLayersView2.C ? 518 : 517);
                    return;
                case R.id.ll_show_state /* 2131363450 */:
                    if (FloatControlPendantLayersView.this.D == 500) {
                        FloatControlPendantLayersView.this.H(502);
                        return;
                    } else {
                        FloatControlPendantLayersView.this.H(500);
                        return;
                    }
                case R.id.ll_tz /* 2131363512 */:
                case R.id.tv_btn_change_pendant /* 2131364431 */:
                    PendantCustomEntity usePendantCustomEntity = ((PendantTierBean) FloatControlPendantLayersView.this.c.get(i)).getUsePendantCustomEntity();
                    if (usePendantCustomEntity != null && usePendantCustomEntity.isSel()) {
                        int i2 = 0;
                        for (int i3 = 0; i3 < FloatControlPendantLayersView.this.k.size(); i3++) {
                            if (!((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i3)).getLayers().equals(((PendantTierBean) FloatControlPendantLayersView.this.c.get(i)).getTierName())) {
                                ((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i3)).setSel(false);
                            } else {
                                FloatControlPendantLayersView floatControlPendantLayersView3 = FloatControlPendantLayersView.this;
                                floatControlPendantLayersView3.m = ((PendantTierBean) floatControlPendantLayersView3.c.get(i)).getTierName();
                                ((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i3)).setSel(true);
                                i2 = i3;
                            }
                        }
                        FloatControlPendantLayersView.this.I(6 + glide.w_.a.m.f.a(usePendantCustomEntity));
                        glide.r_.a.p.n.W().V().setShowGjLayer(((PendantTierBean) FloatControlPendantLayersView.this.c.get(i)).isShowGjLayer());
                        glide.r_.a.p.n.W().V().B(FloatControlPendantLayersView.this.k, usePendantCustomEntity, i2);
                        return;
                    }
                    FloatControlPendantLayersView.this.J("没有使用中的挂件");
                    return;
                case R.id.tv_btn_add_layers_pendant /* 2131364409 */:
                case R.id.tv_btn_replace_pendant /* 2131364522 */:
                    FloatControlPendantLayersView.this.l = i;
                    FloatControlPendantLayersView.this.i.d(FloatControlPendantLayersView.this.y);
                    FloatControlPendantLayersView.this.i.c(FloatControlPendantLayersView.this.x);
                    FloatControlPendantLayersView.this.i.notifyDataSetChanged();
                    if (FloatControlPendantLayersView.this.q != null && FloatControlPendantLayersView.this.q.getIsYanBo()) {
                        if (FloatControlPendantLayersView.this.r != null) {
                            FloatControlPendantLayersView.this.r.setText("当前场景" + d0.a(FloatControlPendantLayersView.this.y) + "没有关联挂件，请在直播端关联挂件");
                        }
                        FloatControlPendantLayersView.this.g.clear();
                        for (BgBean.RelevancePendantBean relevancePendantBean : FloatControlPendantLayersView.this.x) {
                            if (TextUtils.equals(FloatControlPendantLayersView.this.y, relevancePendantBean.getTier())) {
                                FloatControlPendantLayersView.this.g.add(relevancePendantBean);
                            }
                        }
                        FloatControlPendantLayersView.this.j.notifyDataSetChanged();
                        FloatControlPendantLayersView.this.C(1);
                        FloatControlPendantLayersView.this.llRelevanceAndAllPendantDialog.setVisibility(0);
                        return;
                    }
                    FloatControlPendantLayersView.this.llRelevanceAndAllPendantDialog.setVisibility(0);
                    FloatControlPendantLayersView.this.C(1);
                    return;
                case R.id.tv_btn_foreground_replace /* 2131364455 */:
                    glide.r_.a.p.n.W().V().C(FloatControlPendantLayersView.this.b.getProductBeanList());
                    return;
                case R.id.tv_btn_foreground_switch /* 2131364459 */:
                    FloatControlPendantLayersView.this.H(111);
                    return;
                case R.id.tv_btn_portrait_change /* 2131364503 */:
                    glide.r_.a.p.n.W().U0();
                    return;
                case R.id.tv_btn_portrait_greenlive /* 2131364504 */:
                    if (glide.w_.a.b.b.a) {
                        FloatControlPendantLayersView.this.I("E3-P");
                        return;
                    } else {
                        q.a.a.c.c().l(new glide.r_.a.d.j("飞行轨迹功能需要直播端账号开通SVIP才可以使用！"));
                        return;
                    }
                case R.id.tv_btn_portrait_reset /* 2131364505 */:
                    FloatControlPendantLayersView.this.H(209);
                    return;
                case R.id.tv_btn_portrait_switch /* 2131364506 */:
                    FloatControlPendantLayersView.this.H(212);
                    return;
                case R.id.tv_btn_portrait_to_position1 /* 2131364507 */:
                    FloatControlPendantLayersView.this.H(214);
                    return;
                case R.id.tv_btn_portrait_to_position2 /* 2131364508 */:
                    FloatControlPendantLayersView.this.H(314);
                    return;
                case R.id.tv_btn_replace_pendant_yan_bo /* 2131364523 */:
                    FloatControlPendantLayersView.this.l = i;
                    FloatControlPendantLayersView.this.i.d(FloatControlPendantLayersView.this.y);
                    FloatControlPendantLayersView.this.i.c(FloatControlPendantLayersView.this.x);
                    FloatControlPendantLayersView.this.i.notifyDataSetChanged();
                    if (FloatControlPendantLayersView.this.q == null || !FloatControlPendantLayersView.this.q.getIsYanBo()) {
                        return;
                    }
                    String tierName3 = ((PendantTierBean) FloatControlPendantLayersView.this.c.get(i)).getTierName();
                    if (FloatControlPendantLayersView.this.r != null) {
                        FloatControlPendantLayersView.this.r.setText("当前场景" + d0.a(tierName3) + "没有关联挂件，请在直播端关联挂件");
                    }
                    FloatControlPendantLayersView.this.g.clear();
                    for (BgBean.RelevancePendantBean relevancePendantBean2 : FloatControlPendantLayersView.this.x) {
                        if (TextUtils.equals(FloatControlPendantLayersView.this.y, relevancePendantBean2.getTier())) {
                            FloatControlPendantLayersView.this.g.add(relevancePendantBean2);
                        }
                    }
                    FloatControlPendantLayersView.this.j.notifyDataSetChanged();
                    FloatControlPendantLayersView.this.C(1);
                    FloatControlPendantLayersView.this.llRelevanceAndAllPendantDialog.setVisibility(0);
                    return;
                case R.id.tv_btn_track_start /* 2131364547 */:
                    if (glide.w_.a.b.b.a) {
                        FloatControlPendantLayersView.this.I("E8-0-P");
                        return;
                    } else {
                        q.a.a.c.c().l(new glide.r_.a.d.j("飞行轨迹功能需要直播端账号开通SVIP才可以使用！"));
                        return;
                    }
                case R.id.tv_djw_set /* 2131364728 */:
                    int i4 = 0;
                    for (int i5 = 0; i5 < FloatControlPendantLayersView.this.k.size(); i5++) {
                        if (!((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i5)).getLayers().equals(((PendantTierBean) FloatControlPendantLayersView.this.c.get(i)).getTierName())) {
                            ((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i5)).setSel(false);
                        } else {
                            FloatControlPendantLayersView floatControlPendantLayersView4 = FloatControlPendantLayersView.this;
                            floatControlPendantLayersView4.m = ((PendantTierBean) floatControlPendantLayersView4.c.get(i)).getTierName();
                            ((FloatPendantChangeDialogLayersBean) FloatControlPendantLayersView.this.k.get(i5)).setSel(true);
                            i4 = i5;
                        }
                    }
                    glide.r_.a.p.n.W().V().B(FloatControlPendantLayersView.this.k, null, i4);
                    return;
                case R.id.tv_start_connect /* 2131365411 */:
                    FloatControlPendantLayersView.this.H(503);
                    return;
                case R.id.tv_tp_jm_sel /* 2131365543 */:
                    FloatControlPendantLayersView.this.d.q(true);
                    FloatControlPendantLayersView.this.d.notifyItemChanged(i);
                    return;
                case R.id.tv_tp_sel_djw /* 2131365544 */:
                    FloatControlPendantLayersView.this.H(938);
                    FloatControlPendantLayersView.this.d.q(false);
                    FloatControlPendantLayersView.this.d.notifyItemChanged(i);
                    return;
                case R.id.tv_tp_sel_phone_home /* 2131365545 */:
                    FloatControlPendantLayersView.this.H(940);
                    FloatControlPendantLayersView.this.d.q(false);
                    FloatControlPendantLayersView.this.d.notifyItemChanged(i);
                    return;
                case R.id.tv_tp_sel_yc_sy /* 2131365546 */:
                    FloatControlPendantLayersView.this.H(939);
                    FloatControlPendantLayersView.this.d.q(false);
                    FloatControlPendantLayersView.this.d.notifyItemChanged(i);
                    return;
                case R.id.view_gj_scbh /* 2131365768 */:
                case R.id.view_rx_scbh /* 2131365802 */:
                    FloatControlPendantLayersView floatControlPendantLayersView5 = FloatControlPendantLayersView.this;
                    floatControlPendantLayersView5.J(glide.r_.a.p.z.c(floatControlPendantLayersView5.b));
                    return;
                case R.id.view_no_permission /* 2131365783 */:
                case R.id.view_no_permission2 /* 2131365784 */:
                    FloatControlPendantLayersView.this.J("多图层限时体验已到期！请先在直播端开通SVIP！");
                    return;
                case R.id.view_no_permission_djw /* 2131365785 */:
                    q.a.a.c.c().l(new glide.r_.a.d.j("多机位功能需要直播端账号开通SVIP才可以使用！"));
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class w implements glide.i_.a.a.a.g.b {
        public w() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            glide.r_.a.p.n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson((BgBean.RelevancePendantBean) FloatControlPendantLayersView.this.g.get(i)), PendantCustomEntity.class));
            FloatControlPendantLayersView.this.llRelevanceAndAllPendantDialog.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x implements glide.i_.a.a.a.g.b {
        public x() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (((PendantCustomEntity) FloatControlPendantLayersView.this.i.getItem(i)).isSel()) {
                return;
            }
            e0.a(view.getContext(), 90);
            String tierName = ((PendantTierBean) FloatControlPendantLayersView.this.c.get(FloatControlPendantLayersView.this.l)).getTierName();
            PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) FloatControlPendantLayersView.this.i.getItem(i);
            pendantCustomEntity.setTier(tierName);
            glide.r_.a.p.n.W().A0(pendantCustomEntity);
            FloatControlPendantLayersView.this.llRelevanceAndAllPendantDialog.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y implements View.OnLongClickListener {
        public y(FloatControlPendantLayersView floatControlPendantLayersView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            e0.a(CommonApp.e(), 90);
            glide.r_.a.p.n.W().V().E(13);
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z implements View.OnLongClickListener {
        public z(FloatControlPendantLayersView floatControlPendantLayersView) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            e0.a(CommonApp.e(), 90);
            glide.r_.a.p.n.W().V().E(13);
            return true;
        }
    }

    public FloatControlPendantLayersView(@NonNull Context context) {
        super(context);
        this.c = new ArrayList();
        this.f174f = 0;
        this.l = 0;
        this.m = "";
        this.n = new ArrayList();
        this.o = true;
        this.u = 0;
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.a = context;
        E();
    }

    public final void A(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.13999999f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    public final void B() {
        CountDownTimer countDownTimer = this.B;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.B = null;
        }
    }

    public void C(int i2) {
        if (this.p) {
            i2 = 0;
        } else {
            this.llAllTabContainer.setVisibility(0);
        }
        TemplateEntity templateEntity = this.q;
        if (templateEntity != null && templateEntity.getIsYanBo()) {
            this.llRelevanceTabContainer.setVisibility(0);
        } else {
            this.llRelevanceTabContainer.setVisibility(8);
        }
        this.tvAddPendantToTier.setText("在" + d0.a(this.y) + "添加挂件");
        this.tvBtnRelevancePendant.setText(d0.b(this.y) + "关联挂件");
        if (i2 == 0) {
            this.tvBtnRelevancePendant.setTextColor(glide.w_.a.m.c.p(2131099814));
            this.viewBtnRelevancePendant.setVisibility(0);
            this.tvBtnAllPendant.setTextColor(glide.w_.a.m.c.p(2131099978));
            this.viewBtnAllPendant.setVisibility(8);
            this.rvRelevancePendant.setVisibility(0);
            this.llAllPendant.setVisibility(8);
            return;
        }
        this.tvBtnRelevancePendant.setTextColor(glide.w_.a.m.c.p(2131099978));
        this.viewBtnRelevancePendant.setVisibility(8);
        this.tvBtnAllPendant.setTextColor(glide.w_.a.m.c.p(2131099814));
        this.viewBtnAllPendant.setVisibility(0);
        this.rvRelevancePendant.setVisibility(8);
        this.llAllPendant.setVisibility(0);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void ControlThemeInfoEvent(ControlThemeInfoEvent controlThemeInfoEvent) {
        controlThemeInfoEvent.getBgSaveLocationType();
    }

    public final void D() {
        this.rvZt.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        LsShowThemeAdapter lsShowThemeAdapter = new LsShowThemeAdapter(new ArrayList(), this.a);
        this.z = lsShowThemeAdapter;
        lsShowThemeAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container, R.id.ll_sel_cj});
        this.z.setOnItemChildClickListener(new k(this));
        this.rvZt.setAdapter(this.z);
        new PagerSnapHelper().attachToRecyclerView(this.rvZt);
        this.rvZt.addOnScrollListener(new s());
        this.rvZtBg.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        LsShowBgAdapter lsShowBgAdapter = new LsShowBgAdapter(new ArrayList(), this.a);
        this.A = lsShowBgAdapter;
        lsShowBgAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container, R.id.fl_play});
        this.A.setOnItemChildClickListener(new t());
        this.rvZtBg.setAdapter(this.A);
        new PagerSnapHelper().attachToRecyclerView(this.rvZtBg);
        this.rvZtBg.addOnScrollListener(new u());
        this.rvLayers.setLayoutManager(new LinearLayoutManager(this.a));
        FloatPendantLayersAdapter floatPendantLayersAdapter = new FloatPendantLayersAdapter(this.c, this.a);
        this.d = floatPendantLayersAdapter;
        floatPendantLayersAdapter.addChildClickViewIds(new int[]{R.id.tv_btn_track_start, R.id.ll_tz, R.id.tv_btn_foreground_replace, R.id.fl_btn_foreground_sound_switch, R.id.tv_btn_foreground_switch, R.id.fl_btn_foreground_change, R.id.tv_btn_portrait_to_position1, R.id.tv_btn_portrait_to_position2, R.id.tv_btn_portrait_switch, R.id.tv_btn_portrait_greenlive, R.id.iv_portrait_behind, R.id.iv_pendant_behind, R.id.iv_portrait_front, R.id.iv_pendant_front, R.id.tv_btn_replace_pendant, R.id.tv_btn_add_layers_pendant, R.id.tv_btn_change_pendant, R.id.tv_btn_portrait_reset, R.id.tv_btn_portrait_change, R.id.view_no_permission, R.id.view_no_permission2, R.id.tv_btn_replace_pendant_yan_bo, R.id.view_gj_scbh, R.id.view_rx_scbh, R.id.iv_djw_top, R.id.iv_djw_bottom, R.id.ll_frame_state, R.id.ll_show_state, R.id.tv_djw_set, R.id.view_no_permission_djw, R.id.tv_start_connect, R.id.tv_tp_jm_sel, R.id.fl_tp_type_sel_pop, R.id.tv_tp_sel_djw, R.id.tv_tp_sel_yc_sy, R.id.tv_tp_sel_phone_home});
        this.rvLayers.getItemAnimator().setSupportsChangeAnimations(false);
        this.d.setOnItemChildClickListener(new v());
        this.rvLayers.setAdapter(this.d);
        this.g = new ArrayList();
        this.rvRelevancePendant.setLayoutManager(new GridLayoutManager(this.a, 3));
        FloatDialogRelevancePendantAdapter floatDialogRelevancePendantAdapter = new FloatDialogRelevancePendantAdapter(this.g, this.a);
        this.j = floatDialogRelevancePendantAdapter;
        floatDialogRelevancePendantAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        View inflate = View.inflate(this.a, R.layout.empty_view_flaot_dialog_relevance_pendant, null);
        this.r = (TextView) inflate.findViewById(2131364696);
        this.j.setEmptyView(inflate);
        this.j.setOnItemChildClickListener(new w());
        this.rvRelevancePendant.setAdapter(this.j);
        this.v = new ArrayList();
        this.rvAllPendant.setLayoutManager(new GridLayoutManager(this.a, 2));
        FloatDialogAllPendantAdapter floatDialogAllPendantAdapter = new FloatDialogAllPendantAdapter(this.v, this.a);
        this.i = floatDialogAllPendantAdapter;
        floatDialogAllPendantAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        this.i.setOnItemChildClickListener(new x());
        this.rvAllPendant.setAdapter(this.i);
        this.k = new ArrayList();
        C(0);
        this.tvBtnBgSoundChange.setOnLongClickListener(new y(this));
        this.llBtnBgSoundChange.setOnLongClickListener(new z(this));
        this.tvBtnForegroundSoundSwitch.setOnLongClickListener(new a(this));
        this.llBtnForegroundSoundSwitch.setOnLongClickListener(new b(this));
        this.t = new ArrayList();
        this.rvClassifyTitle.setLayoutManager(new LinearLayoutManager(this.a));
        PendantBatchClassifyTabAdapter pendantBatchClassifyTabAdapter = new PendantBatchClassifyTabAdapter(this.t);
        this.s = pendantBatchClassifyTabAdapter;
        this.rvClassifyTitle.setAdapter(pendantBatchClassifyTabAdapter);
        this.s.addChildClickViewIds(new int[]{R.id.rl_root_view});
        this.s.setOnItemChildClickListener(new c());
        this.h = new ArrayList();
    }

    public final void E() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_control_pendent_layers_view, (ViewGroup) this, true));
        D();
    }

    public final void F() {
        FloatPendantLayersAdapter floatPendantLayersAdapter = this.d;
        if (floatPendantLayersAdapter != null) {
            int i2 = 0;
            Iterator it = floatPendantLayersAdapter.getData().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((PendantTierBean) it.next()).getTierName(), "D")) {
                    this.d.notifyItemChanged(i2);
                    return;
                }
                i2++;
            }
        }
    }

    public void G(int i2) {
        this.v.clear();
        if (i2 == 0) {
            this.v.addAll(this.h);
        } else {
            List list = (List) glide.w_.a.m.f.c().fromJson(this.t.get(i2).getPendantClassifyListIdsJson(), new d(this).getType());
            if (list != null && list.size() > 0) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= this.h.size()) {
                            break;
                        }
                        if (((Long) list.get(i3)).equals(this.h.get(i4).getId())) {
                            this.v.add(this.h.get(i4));
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        this.i.notifyDataSetChanged();
    }

    public final void H(int i2) {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null) {
            s2.E(i2);
        }
    }

    public final void I(String str) {
        ControllerService s2 = MyApp.q().s();
        if (s2 != null) {
            s2.F(str);
        }
    }

    public void J(String str) {
        q.a.a.c.c().l(new glide.r_.a.d.j(str));
        Timer timer = this.e;
        if (timer != null) {
            timer.cancel();
            this.e = null;
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void LiveCmdEvent(glide.r_.a.d.w wVar) {
        PendantTierBean pendantTierBean;
        boolean z2;
        String c2 = wVar.c();
        if (wVar.d() == 1 && !TextUtils.isEmpty(c2) && !TextUtils.isEmpty(c2)) {
            this.h.clear();
            this.h.addAll((Collection) glide.w_.a.m.f.c().fromJson(c2, new f(this).getType()));
            if (this.h.size() > 0) {
                this.h.remove(0);
            }
            this.w.clear();
            for (PendantCustomEntity pendantCustomEntity : this.h) {
                if (pendantCustomEntity.isSel()) {
                    this.w.add(pendantCustomEntity);
                }
            }
            for (PendantCustomEntity pendantCustomEntity2 : this.w) {
                for (BgBean.RelevancePendantBean relevancePendantBean : this.g) {
                    relevancePendantBean.setSel(false);
                    if (relevancePendantBean.getId() == pendantCustomEntity2.getId().longValue()) {
                        relevancePendantBean.setSel(true);
                    }
                }
            }
            this.j.notifyDataSetChanged();
            G(this.u);
        }
        if (wVar.d() == 28 && !TextUtils.isEmpty(c2)) {
            this.w.clear();
            this.w.addAll((Collection) glide.w_.a.m.f.c().fromJson(c2, new g(this).getType()));
            for (PendantCustomEntity pendantCustomEntity3 : this.h) {
                pendantCustomEntity3.setSel(false);
                for (PendantCustomEntity pendantCustomEntity4 : this.w) {
                    if (pendantCustomEntity3.getId() != null && pendantCustomEntity4.getId() != null && pendantCustomEntity3.getId().equals(pendantCustomEntity4.getId())) {
                        pendantCustomEntity3.setSel(true);
                    }
                }
            }
            for (BgBean.RelevancePendantBean relevancePendantBean2 : this.g) {
                relevancePendantBean2.setSel(false);
                Iterator<PendantCustomEntity> it = this.w.iterator();
                while (it.hasNext()) {
                    if (relevancePendantBean2.getId() == it.next().getId().longValue()) {
                        relevancePendantBean2.setSel(true);
                    }
                }
            }
            this.i.notifyDataSetChanged();
            this.j.notifyDataSetChanged();
        }
        if (wVar.d() == 12 && !TextUtils.isEmpty(c2)) {
            List<PendantClassifyEntity> list = (List) glide.w_.a.m.f.c().fromJson(c2, new h(this).getType());
            if (list == null) {
                list = new ArrayList();
            }
            PendantClassifyEntity pendantClassifyEntity = new PendantClassifyEntity();
            pendantClassifyEntity.setPendantClassifyName("全部挂件");
            this.t.clear();
            this.t.add(pendantClassifyEntity);
            for (PendantClassifyEntity pendantClassifyEntity2 : list) {
                if (pendantClassifyEntity2.getType() == 0) {
                    this.t.add(pendantClassifyEntity2);
                }
            }
            if (this.t.size() <= this.u) {
                this.u = 0;
            }
            this.t.get(this.u).setSel(true);
            this.s.notifyDataSetChanged();
            G(this.u);
        }
        if (wVar.d() == 40 && !TextUtils.isEmpty(c2)) {
            String[] split = c2.split("_");
            if (split.length == 2) {
                String str = split[0];
                String str2 = split[1];
                Iterator<PendantTierBean> it2 = this.c.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    PendantTierBean next = it2.next();
                    if (!TextUtils.equals(next.getTierName(), str2)) {
                        i2++;
                    } else if (TextUtils.equals("1", str)) {
                        next.setShowGjLayer(true);
                        if (TextUtils.equals(this.m, str2)) {
                            glide.r_.a.p.n.W().V().setShowGjLayer(true);
                        }
                    } else if (TextUtils.equals("2", str)) {
                        next.setShowGjLayer(false);
                        if (TextUtils.equals(this.m, str2)) {
                            glide.r_.a.p.n.W().V().setShowGjLayer(false);
                        }
                    }
                }
                this.d.notifyItemChanged(i2);
            }
        }
        if (wVar.d() == 8 && !TextUtils.isEmpty(c2)) {
            glide.t_.a.f.f("testyyy").f(c2);
            List<PendantTierBean> list2 = (List) glide.w_.a.m.f.c().fromJson(c2, new i(this).getType());
            if (list2 == null || list2.size() == 0) {
                return;
            }
            List list3 = (List) glide.w_.a.m.f.c().fromJson(c2, new j(this).getType());
            this.n.clear();
            this.n.addAll(list3);
            this.x.clear();
            String str3 = "";
            for (PendantTierBean pendantTierBean2 : list2) {
                this.x.addAll(pendantTierBean2.getRelevancePedantList());
                if (pendantTierBean2.getUsePendantCustomEntity() != null) {
                    BgBean.RelevancePendantBean relevancePendantBean3 = (BgBean.RelevancePendantBean) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(pendantTierBean2.getUsePendantCustomEntity()), BgBean.RelevancePendantBean.class);
                    List<BgBean.RelevancePendantBean> relevancePedantList = pendantTierBean2.getRelevancePedantList();
                    if (relevancePedantList.size() == 0) {
                        relevancePedantList.add(relevancePendantBean3);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= relevancePedantList.size()) {
                                z2 = false;
                                break;
                            } else {
                                if (relevancePedantList.get(i3).getId() == pendantTierBean2.getUsePendantCustomEntity().getId().longValue()) {
                                    z2 = true;
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (!z2) {
                            relevancePedantList.clear();
                            relevancePedantList.add(relevancePendantBean3);
                        }
                    }
                } else {
                    pendantTierBean2.getRelevancePedantList().clear();
                }
                str3 = str3 + pendantTierBean2.getTierName();
            }
            FloatDialogAllPendantAdapter floatDialogAllPendantAdapter = this.i;
            if (floatDialogAllPendantAdapter != null) {
                floatDialogAllPendantAdapter.c(this.x);
            }
            if (this.c.size() > 0) {
                pendantTierBean = null;
                for (PendantTierBean pendantTierBean3 : this.c) {
                    if (pendantTierBean3.getTierName().equals("P")) {
                        pendantTierBean = pendantTierBean3;
                    } else {
                        pendantTierBean3.getTierName().equals("F");
                    }
                }
            } else {
                pendantTierBean = null;
            }
            if (pendantTierBean != null) {
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    if (((PendantTierBean) list2.get(i4)).getTierName().equals("P")) {
                        list2.set(i4, pendantTierBean);
                    }
                }
            }
            this.c.clear();
            this.c.addAll(list2);
            PendantTierBean pendantTierBean4 = (PendantTierBean) list3.get(0);
            if (TextUtils.isEmpty(pendantTierBean4.getRefreshTier()) || pendantTierBean4.getRefreshTier().equals("P")) {
                this.d.notifyDataSetChanged();
            } else {
                int i5 = 0;
                while (true) {
                    if (i5 >= this.c.size()) {
                        break;
                    }
                    if (this.c.get(i5).getTierName().equals(pendantTierBean4.getRefreshTier())) {
                        this.d.notifyItemChanged(i5);
                        break;
                    }
                    i5++;
                }
            }
            glide.t_.a.f.f("testyyy").f("新" + glide.w_.a.m.f.a(this.c));
            this.k.clear();
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean = new FloatPendantChangeDialogLayersBean();
            floatPendantChangeDialogLayersBean.setLayers("G");
            this.k.add(floatPendantChangeDialogLayersBean);
            for (int i6 = 0; i6 < this.c.size(); i6++) {
                FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean2 = new FloatPendantChangeDialogLayersBean();
                floatPendantChangeDialogLayersBean2.setLayers(this.c.get(i6).getTierName());
                this.k.add(floatPendantChangeDialogLayersBean2);
            }
            FloatPendantChangeDialogLayersBean floatPendantChangeDialogLayersBean3 = new FloatPendantChangeDialogLayersBean();
            floatPendantChangeDialogLayersBean3.setLayers("H");
            this.k.add(floatPendantChangeDialogLayersBean3);
            if (!TextUtils.isEmpty(this.m)) {
                for (int i7 = 0; i7 < this.k.size(); i7++) {
                    if (this.k.get(i7).getLayers().equals(this.m)) {
                        this.k.get(i7).setSel(true);
                    } else {
                        this.k.get(i7).setSel(false);
                    }
                }
                PendantCustomEntity pendantCustomEntity5 = null;
                boolean z3 = false;
                for (PendantTierBean pendantTierBean5 : this.c) {
                    if (pendantTierBean5.getTierName().equals(this.m)) {
                        pendantCustomEntity5 = pendantTierBean5.getUsePendantCustomEntity();
                        z3 = pendantTierBean5.isShowGjLayer();
                    }
                }
                glide.r_.a.p.n.W().V().setShowGjLayer(z3);
                if (pendantCustomEntity5 != null) {
                    glide.r_.a.p.n.W().V().setDialogLayersPendantChangeData(this.k, pendantCustomEntity5);
                } else if (TextUtils.equals(this.m, "D")) {
                    glide.r_.a.p.n.W().V().setDialogLayersPendantChangeData(this.k, null);
                }
            }
        }
        if (wVar.d() == 21 && !TextUtils.isEmpty(c2)) {
            this.tvZbjLp.setText("录屏");
            String[] split2 = c2.split("_");
            B();
            if (split2.length >= 2) {
                int parseInt = Integer.parseInt(split2[0]);
                long parseLong = Long.parseLong(split2[1]);
                if (parseInt == 0) {
                    this.ivZbjLp.setImageResource(R.drawable.icon_yjq_lp_stop);
                } else if (parseInt == 1) {
                    this.ivZbjLp.setImageResource(R.drawable.icon_yjq_lp_start);
                    l lVar = new l(18000000L, 1000L, 18000000L, parseLong);
                    this.B = lVar;
                    lVar.start();
                }
            }
        }
        int a2 = wVar.a();
        if (a2 == 116) {
            if (this.b == null) {
                return;
            }
            this.tvBgName.setText("有蓝幕 1层-背景:" + this.b.getBgName());
            this.f174f = 3;
            int i8 = 0;
            while (true) {
                if (i8 >= this.c.size()) {
                    break;
                }
                if (this.c.get(i8).getTierName().equals("P")) {
                    this.c.get(i8).setGreenLiveStatus(this.f174f);
                    this.d.notifyItemChanged(i8);
                    break;
                }
                i8++;
            }
            this.ivBtnRxReset.setImageResource(R.drawable.ic_float_koulan);
            this.ivBtnRxReset.setImageResource(R.drawable.ic_float_koulan);
            this.tvBtnOriginalLive.setBackgroundResource(0);
            this.tvBtnGreenLive.setBackgroundResource(0);
            this.tvBtnBlueLive.setBackgroundResource(R.drawable.shape_4eb_r3);
            this.tvBtnNoGreenLive.setBackgroundResource(0);
            return;
        }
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
        if (a2 == 304) {
            this.ivForegroundSwitch.postDelayed(new m(), 100L);
            this.ivForegroundSwitch.setImageResource(R.drawable.ic_float_btn_foreground_show);
            this.tvForegroundSwitch.setTextColor(Color.parseColor("#34C057"));
            this.tvForegroundSwitch.setText("前景显示");
            return;
        }
        if (a2 == 305) {
            this.ivForegroundSwitch.postDelayed(new n(), 100L);
            this.ivForegroundSwitch.setImageResource(R.drawable.ic_float_btn_foreground_hide);
            this.tvForegroundSwitch.setTextColor(Color.parseColor("#E1E0E4"));
            this.tvForegroundSwitch.setText("前景隐藏");
            return;
        }
        if (a2 == 306) {
            for (int i9 = 0; i9 < this.c.size(); i9++) {
                if (this.c.get(i9).getTierName().equals("P")) {
                    this.c.get(i9).setPortraitShow(true);
                    this.d.notifyItemChanged(i9);
                    return;
                }
            }
            return;
        }
        if (a2 == 307) {
            for (int i10 = 0; i10 < this.c.size(); i10++) {
                if (this.c.get(i10).getTierName().equals("P")) {
                    this.c.get(i10).setPortraitShow(false);
                    this.d.notifyItemChanged(i10);
                    return;
                }
            }
            return;
        }
        if (a2 == 506) {
            FloatPendantLayersAdapter floatPendantLayersAdapter = this.d;
            if (floatPendantLayersAdapter != null) {
                floatPendantLayersAdapter.n(0);
                F();
            }
            if (glide.r_.a.p.n.W().V().getDialogType() == 16) {
                glide.r_.a.p.n.W().V().p();
                return;
            }
            return;
        }
        if (a2 == 328) {
            glide.r_.a.n.d.g = false;
            this.tvPendantLockSwitch.setText("挂件锁关");
            this.tvBtnPendantLock.setText("挂件\n未锁");
            this.tvBtnPendantLock.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvBtnPendantLockUn.setBackgroundResource(R.drawable.shape_gj_suo_un);
            this.tvPendantLockSwitch.setTextColor(Color.parseColor("#E1E0E4"));
            this.ivPendantLockSwitch.setImageResource(R.drawable.icon_lock_pendant_relevance_off);
            return;
        }
        if (a2 == 329) {
            glide.r_.a.n.d.g = true;
            this.tvPendantLockSwitch.setText("挂件锁开");
            this.tvPendantLockSwitch.setTextColor(Color.parseColor("#34C057"));
            this.ivPendantLockSwitch.setImageResource(R.drawable.icon_lock_pendant_relevance_on);
            this.tvBtnPendantLock.setText("挂件\n已锁");
            this.tvBtnPendantLock.setTextColor(Color.parseColor("#34C057"));
            this.tvBtnPendantLockUn.setBackgroundResource(0);
            return;
        }
        if (a2 == 335) {
            this.d.p(true);
            return;
        }
        if (a2 == 336) {
            this.d.p(false);
            return;
        }
        if (a2 == 517) {
            glide.w_.a.m.a.b("aaax", "ControllerCmd.DJW_FRAME_SHOW");
            this.C = true;
            FloatPendantLayersAdapter floatPendantLayersAdapter2 = this.d;
            if (floatPendantLayersAdapter2 != null) {
                floatPendantLayersAdapter2.l(true);
                F();
                return;
            }
            return;
        }
        if (a2 == 518) {
            this.C = false;
            glide.w_.a.m.a.b("aaax", "ControllerCmd.DJW_FRAME_HIDE");
            FloatPendantLayersAdapter floatPendantLayersAdapter3 = this.d;
            if (floatPendantLayersAdapter3 != null) {
                floatPendantLayersAdapter3.l(this.C);
                F();
                return;
            }
            return;
        }
        if (a2 == 909) {
            this.p = true;
            return;
        }
        if (a2 != 910) {
            switch (a2) {
                case 112:
                    this.tvBgName.setText("AI 1层-背景:" + this.b.getBgName());
                    this.f174f = 2;
                    int i11 = 0;
                    while (true) {
                        if (i11 < this.c.size()) {
                            if (this.c.get(i11).getTierName().equals("P")) {
                                this.c.get(i11).setGreenLiveStatus(this.f174f);
                                this.d.notifyItemChanged(i11);
                            } else {
                                i11++;
                            }
                        }
                    }
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    return;
                case 113:
                    if (this.b == null) {
                        return;
                    }
                    this.tvBgName.setText("有绿幕 1层-背景:" + this.b.getBgName());
                    this.f174f = 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 < this.c.size()) {
                            if (this.c.get(i12).getTierName().equals("P")) {
                                this.c.get(i12).setGreenLiveStatus(this.f174f);
                                this.d.notifyItemChanged(i12);
                            } else {
                                i12++;
                            }
                        }
                    }
                    this.ivBtnGreenLive.setImageResource(R.drawable.ic_float_koulv);
                    this.ivBtnRxReset.setImageResource(R.drawable.ic_float_koulv);
                    this.ivBtnRxReset.setImageResource(R.drawable.ic_float_koulv);
                    this.tvBtnOriginalLive.setBackgroundResource(0);
                    this.tvBtnGreenLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                case 114:
                    this.tvBgName.setText("真实场景 当前背景:" + this.b.getBgName());
                    this.f174f = 1;
                    int i13 = 0;
                    while (true) {
                        if (i13 < this.c.size()) {
                            if (this.c.get(i13).getTierName().equals("P")) {
                                this.c.get(i13).setGreenLiveStatus(this.f174f);
                                this.d.notifyItemChanged(i13);
                            } else {
                                i13++;
                            }
                        }
                    }
                    this.ivBtnGreenLive.setImageResource(R.drawable.ic_float_btn_livemode_real);
                    this.tvBtnOriginalLive.setBackgroundResource(R.drawable.shape_4eb_r3);
                    this.tvBtnGreenLive.setBackgroundResource(0);
                    this.tvBtnBlueLive.setBackgroundResource(0);
                    this.tvBtnNoGreenLive.setBackgroundResource(0);
                    return;
                default:
                    switch (a2) {
                        case 310:
                            this.ivBtnSearchFloat.setImageResource(R.drawable.icon_locus_anim_stop_all);
                            this.tvBtnSearchFloat.setText("背景暂停");
                            return;
                        case 311:
                            this.ivBtnSearchFloat.setImageResource(R.drawable.icon_locus_anim_play_all);
                            this.tvBtnSearchFloat.setText("背景播放");
                            return;
                        case 312:
                            if (glide.r_.a.p.n.W().V().getDialogType() == 0) {
                                return;
                            }
                            glide.r_.a.p.n.W().V().p();
                            return;
                        default:
                            switch (a2) {
                                case 321:
                                    this.ivBtnBgAutoPlayFloat.setImageResource(R.drawable.ic_float_btn_auto_play);
                                    this.tvBtnBgAutoPlayFloat.setTextColor(Color.parseColor("#34C057"));
                                    this.tvBtnBgAutoPlayFloat.setText("自动播放");
                                    return;
                                case 322:
                                    this.ivBtnBgAutoPlayFloat.setImageResource(R.drawable.ic_float_btn_no_auto_play);
                                    this.tvBtnBgAutoPlayFloat.setTextColor(Color.parseColor("#E1E0E4"));
                                    this.tvBtnBgAutoPlayFloat.setText("手动播放");
                                    return;
                                case 323:
                                    this.ivForegroundSwitch.postDelayed(new o(), 100L);
                                    this.ivBtnForegroundSoundSwitch.setImageResource(R.drawable.ic_float_btn_bg_sound_open);
                                    this.tvBtnForegroundSoundSwitch.setText("前景音开");
                                    this.tvBtnForegroundSoundSwitch.setTextColor(Color.parseColor("#34C057"));
                                    return;
                                case 324:
                                    this.ivForegroundSwitch.postDelayed(new p(), 100L);
                                    this.ivBtnForegroundSoundSwitch.setImageResource(R.drawable.ic_float_btn_bg_sound_close);
                                    this.tvBtnForegroundSoundSwitch.setText("前景音关");
                                    this.tvBtnForegroundSoundSwitch.setTextColor(Color.parseColor("#E1E0E4"));
                                    return;
                                default:
                                    switch (a2) {
                                        case 500:
                                            this.D = 500;
                                            FloatPendantLayersAdapter floatPendantLayersAdapter4 = this.d;
                                            if (floatPendantLayersAdapter4 != null) {
                                                floatPendantLayersAdapter4.n(500);
                                                F();
                                            }
                                            glide.r_.a.p.n.W().V().setDjwMode(this.D);
                                            return;
                                        case 501:
                                            this.D = 501;
                                            FloatPendantLayersAdapter floatPendantLayersAdapter5 = this.d;
                                            if (floatPendantLayersAdapter5 != null) {
                                                floatPendantLayersAdapter5.n(501);
                                                F();
                                            }
                                            glide.r_.a.p.n.W().V().setDjwMode(this.D);
                                            return;
                                        case 502:
                                            this.D = 502;
                                            FloatPendantLayersAdapter floatPendantLayersAdapter6 = this.d;
                                            if (floatPendantLayersAdapter6 != null) {
                                                floatPendantLayersAdapter6.n(502);
                                                F();
                                            }
                                            glide.r_.a.p.n.W().V().setDjwMode(this.D);
                                            return;
                                        default:
                                            switch (a2) {
                                                case 912:
                                                    this.E = 0;
                                                    FloatPendantLayersAdapter floatPendantLayersAdapter7 = this.d;
                                                    if (floatPendantLayersAdapter7 != null) {
                                                        floatPendantLayersAdapter7.m(0);
                                                        F();
                                                    }
                                                    glide.r_.a.p.n.W().V().setDjwKtMode(this.E);
                                                    return;
                                                case 913:
                                                    this.E = 1;
                                                    FloatPendantLayersAdapter floatPendantLayersAdapter8 = this.d;
                                                    if (floatPendantLayersAdapter8 != null) {
                                                        floatPendantLayersAdapter8.m(1);
                                                        F();
                                                    }
                                                    glide.r_.a.p.n.W().V().setDjwKtMode(this.E);
                                                    return;
                                                case 914:
                                                    this.E = 2;
                                                    FloatPendantLayersAdapter floatPendantLayersAdapter9 = this.d;
                                                    if (floatPendantLayersAdapter9 != null) {
                                                        floatPendantLayersAdapter9.m(2);
                                                        F();
                                                    }
                                                    glide.r_.a.p.n.W().V().setDjwKtMode(this.E);
                                                    return;
                                                case 915:
                                                    this.E = 3;
                                                    FloatPendantLayersAdapter floatPendantLayersAdapter10 = this.d;
                                                    if (floatPendantLayersAdapter10 != null) {
                                                        floatPendantLayersAdapter10.m(3);
                                                        F();
                                                    }
                                                    glide.r_.a.p.n.W().V().setDjwKtMode(this.E);
                                                    return;
                                                default:
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        }
        this.p = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.ll_ls_show_tag, R.id.ll_btn_last_theme1, R.id.ll_btn_next_theme1, R.id.ll_btn_last_bg, R.id.ll_btn_next_bg, R.id.tv_btn_change_foreground, R.id.tv_btn_bg_prompt, R.id.tv_btn_bg_auto_play_float1, R.id.tv_btn_show_yqm, R.id.ll_btn_next_theme, R.id.ll_btn_last_theme, R.id.tv_btn_pendant_lock, R.id.tv_btn_pendant_lock_un, R.id.ll_gd_pp, R.id.ll_show_locus_view, R.id.tv_btn_change_bg3, R.id.tv_btn_del_all_pendant, R.id.ll_btn_search_float, R.id.ll_btn_green_live, R.id.ll_btn_bg_auto_play_float, R.id.ll_foreground_switch, R.id.ll_btn_foreground_sound_switch, R.id.ll_pendant_lock_switch, R.id.ll_btn_rx_reset, R.id.ll_btn_rx_switch, R.id.ll_btn_bg_sound_change, R.id.tv_btn_rx_reset, R.id.tv_btn_bg_auto_play_float, R.id.tv_foreground_switch, R.id.tv_btn_foreground_sound_switch, R.id.tv_btn_rx_switch, R.id.ll_btn_goto_position1, R.id.ll_btn_goto_position2, R.id.tv_btn_search_float, R.id.tv_btn_bg_sound_change, R.id.ll_btn_quick_actions, R.id.tv_btn_clean_pendant, R.id.tv_btn_relevance_and_all_pendant_close, R.id.tv_btn_relevance_pendant, R.id.tv_btn_all_pendant, R.id.tv_btn_bg_pause, R.id.ll_hm_db, R.id.ll_btn_use_record, R.id.ll_btn_jp, R.id.tv_btn_original_live, R.id.tv_btn_green_live, R.id.tv_btn_blue_live, R.id.tv_btn_no_green_live, R.id.ll_sc_bh, R.id.tv_refresh_slt})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        int i2 = 0;
        switch (view.getId()) {
            case R.id.ll_btn_bg_auto_play_float /* 2131362990 */:
            case R.id.tv_btn_bg_auto_play_float /* 2131364413 */:
            case R.id.tv_btn_bg_auto_play_float1 /* 2131364414 */:
                H(320);
                return;
            case R.id.ll_btn_bg_sound_change /* 2131362992 */:
            case R.id.tv_btn_bg_sound_change /* 2131364417 */:
                H(110);
                return;
            case R.id.ll_btn_foreground_sound_switch /* 2131363001 */:
            case R.id.tv_btn_foreground_sound_switch /* 2131364458 */:
                H(225);
                return;
            case R.id.ll_btn_goto_position1 /* 2131363007 */:
            case R.id.ll_btn_last_bg /* 2131363017 */:
                glide.r_.a.p.n.W().s0();
                return;
            case R.id.ll_btn_goto_position2 /* 2131363008 */:
            case R.id.ll_btn_next_bg /* 2131363027 */:
                glide.r_.a.p.n.W().u0();
                return;
            case R.id.ll_btn_green_live /* 2131363009 */:
            case R.id.tv_btn_green_live /* 2131364465 */:
                H(113);
                return;
            case R.id.ll_btn_jp /* 2131363012 */:
                glide.r_.a.p.n.W().N0();
                return;
            case R.id.ll_btn_last_theme /* 2131363021 */:
                glide.r_.a.p.n.W().V().E(14);
                return;
            case R.id.ll_btn_last_theme1 /* 2131363022 */:
                glide.r_.a.p.n.W().t0();
                return;
            case R.id.ll_btn_next_theme /* 2131363031 */:
                H(818);
                return;
            case R.id.ll_btn_next_theme1 /* 2131363032 */:
                glide.r_.a.p.n.W().v0();
                return;
            case R.id.ll_btn_quick_actions /* 2131363036 */:
                boolean z2 = !this.o;
                this.o = z2;
                if (z2) {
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
            case R.id.ll_btn_rx_reset /* 2131363042 */:
            case R.id.tv_btn_rx_reset /* 2131364526 */:
                int i3 = this.f174f;
                if (i3 == 0) {
                    H(116);
                    return;
                } else if (i3 == 3) {
                    H(113);
                    return;
                } else {
                    H(113);
                    return;
                }
            case R.id.ll_btn_rx_switch /* 2131363044 */:
            case R.id.tv_btn_rx_switch /* 2131364528 */:
                glide.r_.a.p.n.W().V().E(3);
                return;
            case R.id.ll_btn_search_float /* 2131363050 */:
            case R.id.tv_btn_search_float /* 2131364534 */:
                H(216);
                return;
            case R.id.ll_btn_use_record /* 2131363054 */:
            case R.id.tv_btn_clean_pendant /* 2131364437 */:
                H(617);
                return;
            case R.id.ll_foreground_switch /* 2131363131 */:
            case R.id.tv_foreground_switch /* 2131364793 */:
                H(111);
                return;
            case R.id.ll_gd_pp /* 2131363146 */:
                glide.r_.a.p.n.W().T0();
                return;
            case R.id.ll_hm_db /* 2131363168 */:
            case R.id.tv_btn_bg_pause /* 2131364415 */:
                H(233);
                return;
            case R.id.ll_ls_show_tag /* 2131363226 */:
                if (this.llLsShow.getVisibility() == 0) {
                    this.llLsShow.setVisibility(8);
                    this.ivLsTag.setRotation(360.0f);
                    this.tvLsTag.setText("展开");
                    return;
                }
                this.llLsShow.setVisibility(0);
                this.ivLsTag.setRotation(180.0f);
                this.tvLsTag.setText("收起");
                if (this.H) {
                    return;
                }
                setTemplateData(this.z.getData(), this.F);
                setBgData(this.A.getData(), this.G);
                this.H = true;
                return;
            case R.id.ll_pendant_lock_switch /* 2131363288 */:
            case R.id.tv_btn_pendant_lock /* 2131364498 */:
                try {
                    i2 = Integer.parseInt(glide.w_.a.b.b.e());
                } catch (Exception unused) {
                }
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).B2(i2), new e());
                return;
            case R.id.ll_sc_bh /* 2131363397 */:
                J(glide.r_.a.p.z.c(this.b));
                return;
            case R.id.ll_show_locus_view /* 2131363448 */:
                glide.r_.a.p.n.W().X0();
                return;
            case R.id.tv_btn_all_pendant /* 2131364411 */:
                C(1);
                return;
            case R.id.tv_btn_bg_prompt /* 2131364416 */:
                glide.r_.a.p.n.W().L();
                return;
            case R.id.tv_btn_blue_live /* 2131364423 */:
                H(116);
                return;
            case R.id.tv_btn_change_bg3 /* 2131364426 */:
                glide.r_.a.p.n.W().V0("换场景");
                return;
            case R.id.tv_btn_change_foreground /* 2131364429 */:
                glide.r_.a.p.n.W().N();
                return;
            case R.id.tv_btn_del_all_pendant /* 2131364446 */:
                H(713);
                return;
            case R.id.tv_btn_no_green_live /* 2131364485 */:
                H(112);
                return;
            case R.id.tv_btn_original_live /* 2131364488 */:
                H(114);
                return;
            case R.id.tv_btn_pendant_lock_un /* 2131364499 */:
                if (glide.r_.a.n.d.g) {
                    H(246);
                    return;
                }
                return;
            case R.id.tv_btn_relevance_and_all_pendant_close /* 2131364519 */:
                this.llRelevanceAndAllPendantDialog.setVisibility(8);
                return;
            case R.id.tv_btn_relevance_pendant /* 2131364520 */:
                C(0);
                return;
            case R.id.tv_btn_show_yqm /* 2131364537 */:
                H(348);
                return;
            case R.id.tv_refresh_slt /* 2131365245 */:
                H(923);
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
        B();
    }

    public void setBgBeanData(BgBean bgBean) {
        this.b = bgBean;
        glide.r_.a.p.n.W().V().setDjwKtMode(this.b.getDjwKtMode());
        if (this.b.isProtect()) {
            this.llScBh.setVisibility(0);
            this.tvScBh.setText(glide.r_.a.p.z.e(this.b));
        } else {
            this.llScBh.setVisibility(8);
        }
        this.d.j(bgBean);
        int i2 = this.f174f;
        if (i2 == 0) {
            this.tvBgName.setText("绿幕模式 1层-背景:" + this.b.getBgName());
            return;
        }
        if (i2 == 1) {
            this.tvBgName.setText("实景模式 1层-背景:" + this.b.getBgName());
            return;
        }
        this.tvBgName.setText("无绿幕模式 1层-背景:" + this.b.getBgName());
    }

    public void setBgCurStr(String str) {
        this.tvCurrentBgDesc.setText(str);
    }

    public void setBgData(List<BgBean> list, int i2) {
        this.G = i2;
        if (this.rvZtBg != null) {
            LsShowBgAdapter lsShowBgAdapter = this.A;
            if (lsShowBgAdapter != null) {
                lsShowBgAdapter.setList(list);
            }
            this.rvZtBg.postDelayed(new r(i2), 20L);
        }
    }

    public void setBgNum(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.tvLastBgNum.setText("");
        } else {
            this.tvLastBgNum.setText(str);
        }
        if (TextUtils.isEmpty(str2)) {
            this.tvNextBgNum.setText("");
        } else {
            this.tvNextBgNum.setText(str2);
        }
    }

    public void setCurrentChangeDialogLayersIsTieZhi() {
        this.m = "";
    }

    public void setCutTemplateEntity(TemplateEntity templateEntity) {
        this.q = templateEntity;
        this.d.k(templateEntity);
        this.i.b(templateEntity);
    }

    public void setIsAutoPlayBg(boolean z2) {
        if (z2) {
            this.tvBtnBgSutoPlayFloat1.setTextColor(Color.parseColor("#34C057"));
            this.tvBtnBgSutoPlayFloat1.setText("自动换场景(已打开)");
        } else {
            this.tvBtnBgSutoPlayFloat1.setTextColor(Color.parseColor("#E1E0E4"));
            this.tvBtnBgSutoPlayFloat1.setText("自动换场景(已关闭)");
        }
    }

    public void setIsIos(boolean z2) {
        if (this.llBtnRxSwitch == null) {
            return;
        }
        this.p = z2;
        if (z2) {
            this.tvRefreshSlt.setVisibility(8);
            this.llGdPp.setVisibility(8);
            this.tvBtnBgPause.setVisibility(8);
            this.flBtnBgPrompt.setVisibility(8);
            this.llBtnBgAutoPlayFloat1.setVisibility(0);
            this.llAllTabContainer.setVisibility(8);
            this.llBtnNextTheme.setVisibility(8);
        } else {
            this.tvRefreshSlt.setVisibility(0);
            this.llBtnRxSwitch.setVisibility(0);
            this.llGdPp.setVisibility(0);
            this.flBtnBgPrompt.setVisibility(0);
            this.llBtnBgAutoPlayFloat1.setVisibility(0);
            this.llAllTabContainer.setVisibility(0);
            this.llBtnNextTheme.setVisibility(0);
        }
        FloatPendantLayersAdapter floatPendantLayersAdapter = this.d;
        if (floatPendantLayersAdapter != null) {
            floatPendantLayersAdapter.o(z2);
        }
    }

    public void setIsShowYqm(boolean z2) {
        if (z2) {
            this.tvBtnShowYqm.setTextColor(Color.parseColor("#34C057"));
            this.tvBtnShowYqm.setText("邀请码(显示)");
        } else {
            this.tvBtnShowYqm.setTextColor(Color.parseColor("#E1E0E4"));
            this.tvBtnShowYqm.setText("邀请码(隐藏)");
        }
    }

    public void setKtType(String str) {
        LsShowBgAdapter lsShowBgAdapter = this.A;
        if (lsShowBgAdapter != null) {
            lsShowBgAdapter.h(str);
        }
    }

    public void setPlayOrStop(boolean z2) {
        ImageView imageView = (ImageView) this.A.getViewByPosition(this.G, R.id.iv_play);
        if (imageView != null) {
            imageView.setImageResource(z2 ? R.drawable.ic_float_bg_pause : R.drawable.ic_float_bg_play);
        }
    }

    public void setTemplateData(List<TemplateEntity> list, int i2) {
        this.F = i2;
        if (this.rvZt != null) {
            LsShowThemeAdapter lsShowThemeAdapter = this.z;
            if (lsShowThemeAdapter != null) {
                lsShowThemeAdapter.setList(list);
            }
            this.rvZt.postDelayed(new q(i2), 20L);
        }
    }

    public void setTime(String str) {
        TextView textView = (TextView) this.A.getViewByPosition(this.G, 2131365518);
        if (textView != null) {
            textView.setText(str);
        }
    }
}
