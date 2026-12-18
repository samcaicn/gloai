package com.luxin.yichuang.view.controller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FixedPointAdapter;
import com.luxin.yichuang.adapter.LocusAdapter;
import com.luxin.yichuang.adapter.LocusAnimPendantAdapter;
import com.luxin.yichuang.adapter.LocusAnimTierAdapter;
import com.luxin.yichuang.adapter.LocusControllerAdapter;
import com.luxin.yichuang.adapter.LocusTimeSelAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.noober.background.BuildConfig;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerLocusAnimView extends RelativeLayout implements View.OnTouchListener {
    public Timer a;
    public Timer b;
    public final GradientDrawable c;

    @BindView(R.id.controllerLocusAllView)
    public ControllerLocusAllView controllerLocusAllView;

    @BindView(R.id.controllerLocusRxSetView)
    public ControllerLocusRxSetView controllerLocusRxSetView;
    public final GradientDrawable d;
    public ControllerService e;

    @BindView(R.id.edit_pop_time)
    public EditText editPopTime;

    /* renamed from: f, reason: collision with root package name */
    public k f213f;

    @BindView(R.id.fl_time)
    public FrameLayout flTime;
    public final LocusAdapter g;
    public final List<BgBean.locusAnimBean> h;
    public final FixedPointAdapter i;

    @BindView(R.id.iv_anim_on_off)
    public ImageView ivAnimOnOff;

    @BindView(R.id.iv_locus_show_hide)
    public ImageView ivLocusShowHide;

    @BindView(R.id.iv_play_all)
    public ImageView ivPlayAll;

    @BindView(2131362658)
    public ImageView ivPopClose;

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
    public int j;
    public boolean k;
    public int l;

    @BindView(R.id.ll_anim_on_off)
    public LinearLayout llAnimOnOff;

    @BindView(R.id.ll_fixed_point_data)
    public LinearLayout llFixedPointData;

    @BindView(R.id.ll_ios_hide1)
    public LinearLayout llIosHide1;

    @BindView(R.id.ll_ios_hide2)
    public LinearLayout llIosHide2;

    @BindView(R.id.ll_locus_controller)
    public LinearLayout llLocusController;

    @BindView(R.id.ll_locus_data)
    public LinearLayout llLocusData;

    @BindView(R.id.ll_locus_design)
    public LinearLayout llLocusDesign;

    @BindView(R.id.ll_play_all)
    public LinearLayout llPlayAll;

    @BindView(R.id.ll_pop)
    public LinearLayout llPop;

    @BindView(R.id.ll_sc_bh)
    public LinearLayout llScBh;
    public int m;
    public List<PendantTierBean> n;
    public LocusControllerAdapter o;
    public LocusAnimTierAdapter p;
    public LocusAnimPendantAdapter q;
    public final List<BgBean.RelevancePendantBean> r;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.rl_pop_save_tc)
    public RelativeLayout rlPopSaveTc;

    @BindView(R.id.rv_controller_tier)
    public RecyclerView rvControllerTier;

    @BindView(R.id.rv_design_tier)
    public RecyclerView rvDesignTier;

    @BindView(R.id.rv_fixed_point)
    public RecyclerView rvFixedPoint;

    @BindView(R.id.rv_locus)
    public RecyclerView rvLocus;

    @BindView(R.id.rv_pendant)
    public RecyclerView rvPendant;
    public int s;
    public String t;

    @BindView(R.id.tv_anim_loop)
    public TextView tvAnimLoop;

    @BindView(R.id.tv_anim_on_off)
    public TextView tvAnimOnOff;

    @BindView(R.id.tv_fixed_point)
    public TextView tvFixedPoint;

    @BindView(R.id.tv_layers_in)
    public TextView tvLayersIn;

    @BindView(R.id.tv_layers_zoom)
    public TextView tvLayersZoom;

    @BindView(R.id.tv_locus)
    public TextView tvLocus;

    @BindView(R.id.tv_locus_controller)
    public TextView tvLocusController;

    @BindView(R.id.tv_locus_design)
    public TextView tvLocusDesign;

    @BindView(R.id.tv_locus_sel)
    public TextView tvLocusSel;

    @BindView(R.id.tv_locus_show_hide)
    public TextView tvLocusShowHide;

    @BindView(R.id.tv_no_gl_gj)
    public TextView tvNoGlGj;

    @BindView(R.id.tv_no_sel_gj_or_no_data)
    public TextView tvNoSelGjOrNoData;

    @BindView(R.id.tv_play_all)
    public TextView tvPlayAll;

    @BindView(R.id.tv_pop_affirm)
    public TextView tvPopAffirm;

    @BindView(R.id.tv_pop_cancel)
    public TextView tvPopCancel;

    @BindView(R.id.tv_pop_content)
    public TextView tvPopContent;

    @BindView(R.id.tv_pop_title)
    public TextView tvPopTitle;

    @BindView(R.id.tv_rx_release)
    public TextView tvRxRelease;

    @BindView(R.id.tv_sc_bh)
    public TextView tvScBh;

    @BindView(R.id.tv_show_locus)
    public TextView tvShowLocus;

    @BindView(R.id.tv_tag_play)
    public TextView tvTagPlay;

    @BindView(R.id.tv_tag_time)
    public TextView tvTagTime;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_use_to_cj)
    public TextView tvUseToCj;
    public int u;
    public LocusTimeSelAdapter v;
    public String w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerLocusAnimView.this.recyclerView.smoothScrollToPosition(7);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements InputFilter {
        public b(ControllerLocusAnimView controllerLocusAnimView) {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            String obj = spanned.toString();
            if (obj.contains(".")) {
                int indexOf = i4 - obj.indexOf(".");
                if ((indexOf == 1 && TextUtils.equals("0", charSequence)) || indexOf == 2) {
                    return "";
                }
                return null;
            }
            if (obj.length() > 2) {
                return "";
            }
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends RecyclerView.OnScrollListener {
        public final /* synthetic */ LinearLayoutManager a;

        public c(LinearLayoutManager linearLayoutManager) {
            this.a = linearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            int height;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (height = recyclerView.getHeight()) == 0) {
                return;
            }
            int i2 = height / 2;
            glide.w_.a.m.a.b("aaae", "centerPosition:" + ControllerLocusAnimView.this.u);
            if (this.a.findViewByPosition(ControllerLocusAnimView.this.u) != null) {
                float bottom = r0.getBottom() - (r0.getHeight() / 2.0f);
                float f2 = i2;
                int abs = (int) Math.abs(f2 - bottom);
                if (bottom > f2) {
                    recyclerView.scrollBy(0, abs);
                } else {
                    recyclerView.scrollBy(0, -abs);
                }
                glide.w_.a.m.a.b("aaae", "centerY:" + i2);
                glide.w_.a.m.a.b("aaae", "childCenterY:" + bottom);
                glide.w_.a.m.a.b("aaae", "distance:" + abs);
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            int height = recyclerView.getHeight();
            if (height == 0) {
                return;
            }
            int i3 = height / 2;
            int findFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = this.a.findLastVisibleItemPosition();
            glide.w_.a.m.a.b("aaac", "firstItemPosition:" + findFirstVisibleItemPosition);
            glide.w_.a.m.a.b("aaac", "lastItemPosition:" + findLastVisibleItemPosition);
            int i4 = (findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
            glide.w_.a.m.a.b("aaac", "childCount:" + i4);
            ControllerLocusAnimView.this.u = (i4 / 2) + findFirstVisibleItemPosition;
            glide.w_.a.m.a.b("aaac", "centerPosition:" + ControllerLocusAnimView.this.u);
            for (int i5 = 0; i5 < i4; i5++) {
                View findViewByPosition = this.a.findViewByPosition(findFirstVisibleItemPosition + i5);
                if (findViewByPosition != null) {
                    TextView textView = (TextView) findViewByPosition.findViewById(R.id.tv_time_num);
                    TextView textView2 = (TextView) findViewByPosition.findViewById(R.id.tv_time_s);
                    textView.setTextColor(Color.parseColor("#969696"));
                    textView2.setTextColor(Color.parseColor("#969696"));
                    float f2 = i3;
                    float abs = (1.0f - (Math.abs(f2 - (findViewByPosition.getBottom() - (findViewByPosition.getHeight() / 2.0f))) / f2)) + 0.4f;
                    findViewByPosition.setScaleY(abs);
                    findViewByPosition.setScaleX(abs);
                }
            }
            View findViewByPosition2 = this.a.findViewByPosition(ControllerLocusAnimView.this.u);
            if (findViewByPosition2 != null) {
                TextView textView3 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_num);
                TextView textView4 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_s);
                textView3.setTextColor(Color.parseColor("#000000"));
                textView4.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerLocusAnimView.this.tvTagTime.performClick();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerLocusAnimView.this.tvTagTime.performClick();
            }
        }

        public d() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            switch (view.getId()) {
                case R.id.tv_anim_time /* 2131364342 */:
                    if (ControllerLocusAnimView.this.l != i) {
                        e0.a(view.getContext(), 90);
                        ControllerLocusAnimView.this.t("E8-" + i + "-" + ControllerLocusAnimView.this.t);
                    }
                    ControllerLocusAnimView.this.tvTagTime.postDelayed(new a(), 200L);
                    return;
                case R.id.tv_anim_time_end /* 2131364343 */:
                    if (ControllerLocusAnimView.this.l != 0) {
                        e0.a(view.getContext(), 90);
                        ControllerLocusAnimView.this.t("E8-0-" + ControllerLocusAnimView.this.t);
                    }
                    ControllerLocusAnimView.this.tvTagTime.postDelayed(new b(), 200L);
                    return;
                case R.id.tv_start /* 2131365409 */:
                case R.id.tv_tag /* 2131365428 */:
                    e0.a(view.getContext(), 90);
                    ControllerLocusAnimView.this.t("E8-" + i + "-" + ControllerLocusAnimView.this.t);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {
        public e() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            int id = view.getId();
            if (id == 2131362266 || id == 2131362770) {
                e0.a(view.getContext(), 90);
                ControllerLocusAnimView.this.t("E8-" + i + "-" + ControllerLocusAnimView.this.t);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.i_.a.a.a.g.b {
        public f() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            PendantTierBean pendantTierBean = (PendantTierBean) ControllerLocusAnimView.this.o.getItem(i);
            String tierName = pendantTierBean.getTierName();
            e0.a(view.getContext(), 90);
            switch (view.getId()) {
                case R.id.fl_pendant_sound /* 2131362230 */:
                    PendantCustomEntity showPendantCustomEntity = ((PendantTierBean) ControllerLocusAnimView.this.o.getItem(i)).getShowPendantCustomEntity();
                    if (showPendantCustomEntity != null) {
                        ControllerLocusAnimView.this.t("E32-" + showPendantCustomEntity.getId());
                        return;
                    }
                    q.a.a.c.c().l(new glide.r_.a.d.j("请先选择挂件"));
                    return;
                case R.id.iv_pendant_back /* 2131362623 */:
                case R.id.iv_portrait_behind /* 2131362661 */:
                    if (i != 0) {
                        Collections.swap(ControllerLocusAnimView.this.n, i, i - 1);
                        StringBuilder sb = new StringBuilder();
                        for (int size = ControllerLocusAnimView.this.n.size() - 1; size >= 0; size--) {
                            sb.append(((PendantTierBean) ControllerLocusAnimView.this.n.get(size)).getTierName());
                        }
                        ControllerLocusAnimView.this.t('p' + sb.toString());
                        return;
                    }
                    q.a.a.c.c().l(new glide.r_.a.d.j("已经是最顶层了"));
                    return;
                case R.id.iv_pendant_top /* 2131362638 */:
                case R.id.iv_portrait_front /* 2131362663 */:
                    if (i != ControllerLocusAnimView.this.n.size() - 1) {
                        Collections.swap(ControllerLocusAnimView.this.n, i, i + 1);
                        StringBuilder sb2 = new StringBuilder();
                        for (int size2 = ControllerLocusAnimView.this.n.size() - 1; size2 >= 0; size2--) {
                            sb2.append(((PendantTierBean) ControllerLocusAnimView.this.n.get(size2)).getTierName());
                        }
                        ControllerLocusAnimView.this.t('p' + sb2.toString());
                        return;
                    }
                    q.a.a.c.c().l(new glide.r_.a.d.j("已经是最底层了"));
                    return;
                case R.id.ll_anim_switch /* 2131362964 */:
                case R.id.ll_anim_switch_p /* 2131362965 */:
                    ControllerLocusAnimView.this.t("E9-" + tierName);
                    return;
                case R.id.ll_follow /* 2131363124 */:
                    ((PendantTierBean) ControllerLocusAnimView.this.o.getItem(i)).getShowPendantCustomEntity();
                    ControllerLocusAnimView controllerLocusAnimView = ControllerLocusAnimView.this;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append('C');
                    sb3.append(tierName);
                    sb3.append("-");
                    sb3.append(!pendantTierBean.isTierFollow());
                    controllerLocusAnimView.t(sb3.toString());
                    return;
                case R.id.ll_hide_gj /* 2131363164 */:
                    ControllerLocusAnimView.this.t("Z15" + pendantTierBean.getTierName());
                    return;
                case R.id.ll_hide_show_rx /* 2131363166 */:
                case R.id.ll_p_show_hide /* 2131363273 */:
                    ControllerLocusAnimView.this.s(212);
                    return;
                case R.id.ll_last_tag_p /* 2131363206 */:
                case R.id.ll_last_tag_pendant /* 2131363207 */:
                    ControllerLocusAnimView.this.t("E10-" + tierName);
                    return;
                case R.id.ll_next_tag_p /* 2131363253 */:
                case R.id.ll_next_tag_pendant /* 2131363254 */:
                    ControllerLocusAnimView.this.t("E12-" + tierName);
                    return;
                case R.id.ll_play_p /* 2131363313 */:
                case R.id.ll_play_pendant /* 2131363314 */:
                    ControllerLocusAnimView.this.t("E3-" + tierName);
                    return;
                case R.id.ll_tag_init_p /* 2131363471 */:
                case R.id.ll_tag_init_pendant /* 2131363472 */:
                    ControllerLocusAnimView.this.t("E11-" + tierName);
                    return;
                case R.id.tv_p_to_position1 /* 2131365123 */:
                    if (ControllerLocusAnimView.this.s == 1 || ControllerLocusAnimView.this.s == 3) {
                        ControllerLocusAnimView.this.s(214);
                        return;
                    } else {
                        q.a.a.c.c().l(new glide.r_.a.d.j("人像位置1未保存，请先保存位置1"));
                        return;
                    }
                case R.id.tv_p_to_position2 /* 2131365124 */:
                    if (ControllerLocusAnimView.this.s == 3 || ControllerLocusAnimView.this.s == 4) {
                        ControllerLocusAnimView.this.s(314);
                        return;
                    } else {
                        q.a.a.c.c().l(new glide.r_.a.d.j("人像位置2未保存，请先保存位置2"));
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.d {
        public g() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            String tierName = ((PendantTierBean) ControllerLocusAnimView.this.p.getItem(i)).getTierName();
            ControllerLocusAnimView.this.t("E28-" + tierName);
            ControllerLocusAnimView.this.p.d(tierName);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.d {
        public h() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (((BgBean.RelevancePendantBean) ControllerLocusAnimView.this.q.getItem(i)).isSel()) {
                return;
            }
            e0.a(view.getContext(), 90);
            ControllerLocusAnimView.this.t("E29-" + ((BgBean.RelevancePendantBean) ControllerLocusAnimView.this.q.getItem(i)).getId());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                i iVar = i.this;
                ControllerLocusAnimView.this.u(iVar.a);
            }
        }

        public i(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControllerLocusAnimView.this.a != null) {
                ControllerLocusAnimView.this.a.cancel();
                ControllerLocusAnimView.this.a = null;
            }
            ControllerLocusAnimView.this.a = new Timer();
            ControllerLocusAnimView.this.a.schedule(new a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayoutManager layoutManager = ControllerLocusAnimView.this.recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface k {
        void a(int i);

        void b(String str);

        void c(String str);
    }

    public ControllerLocusAnimView(Context context) {
        this(context, null);
    }

    public final void o() {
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

    @OnClick({R.id.tv_locus_controller, R.id.tv_locus_design, R.id.tv_pendant_controller, R.id.tv_replace_bg, R.id.tv_locus_show_hide, R.id.tv_all_play, R.id.ll_last_tag_all, R.id.ll_tag_init_all, R.id.ll_next_tag_all, R.id.tv_rx_release, R.id.tv_locus, R.id.tv_fixed_point, R.id.tv_tag, R.id.tv_tag_copy, R.id.tv_tag_time, R.id.tv_tag_play, R.id.tv_tag_change, R.id.tv_tag_reset, R.id.tv_tag_delete, R.id.tv_tag_insert, R.id.ll_anim_on_off, R.id.ll_last_tag, R.id.ll_tag_init, R.id.ll_next_tag, R.id.tv_locus_close, R.id.tv_locus_save, R.id.tv_locus_sel, 2131362658, R.id.tv_pop_cancel, R.id.tv_pop_affirm, R.id.tv_show_locus, R.id.tv_anim_loop, R.id.tv_pendant_all_follow, R.id.tv_pendant_all_follow_cancel, R.id.tv_pendant_all_hide, R.id.tv_rx_gj_mb, R.id.ll_play_all, R.id.tv_use_to_cj, R.id.tv_no_use_to_cj, R.id.ll_sc_bh})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case 2131362658:
                this.llPop.setVisibility(8);
                return;
            case R.id.ll_anim_on_off /* 2131362963 */:
                t("E9-all");
                return;
            case R.id.ll_last_tag /* 2131363204 */:
                t("E10-" + this.t);
                return;
            case R.id.ll_last_tag_all /* 2131363205 */:
                t("E10-all");
                return;
            case R.id.ll_next_tag /* 2131363251 */:
                t("E12-" + this.t);
                return;
            case R.id.ll_next_tag_all /* 2131363252 */:
                t("E12-all");
                return;
            case R.id.ll_play_all /* 2131363311 */:
            case R.id.tv_all_play /* 2131364311 */:
                t("E3-all");
                return;
            case R.id.ll_sc_bh /* 2131363397 */:
                if (TextUtils.isEmpty(this.w)) {
                    return;
                }
                q.a.a.c.c().l(new glide.r_.a.d.j(this.w));
                return;
            case R.id.ll_tag_init /* 2131363469 */:
                t("E11-" + this.t);
                return;
            case R.id.ll_tag_init_all /* 2131363470 */:
                t("E11-all");
                return;
            case R.id.tv_anim_loop /* 2131364335 */:
                s(248);
                return;
            case R.id.tv_fixed_point /* 2131364785 */:
                t("E14");
                return;
            case R.id.tv_locus /* 2131364979 */:
                t("E13");
                return;
            case R.id.tv_locus_close /* 2131364981 */:
                if (this.k) {
                    this.j = R.id.tv_locus_close;
                    this.tvPopTitle.setText("温馨提示");
                    this.tvPopContent.setText("你有修改轨迹未保存，是否需要保存本次修改？");
                    this.tvPopCancel.setText("不保存");
                    this.tvPopAffirm.setText("保存");
                    this.editPopTime.setVisibility(8);
                    this.flTime.setVisibility(8);
                    this.tvPopContent.setVisibility(0);
                    this.ivPopClose.setVisibility(0);
                    this.llPop.setVisibility(0);
                    return;
                }
                t("E16");
                setVisibility(8);
                k kVar = this.f213f;
                if (kVar != null) {
                    kVar.a(this.m);
                    return;
                }
                return;
            case R.id.tv_locus_controller /* 2131364983 */:
                this.tvLocusController.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.llLocusController.setVisibility(0);
                this.tvLocusDesign.setBackgroundResource(0);
                this.llLocusDesign.setVisibility(8);
                return;
            case R.id.tv_locus_design /* 2131364984 */:
                this.tvLocusController.setBackgroundResource(0);
                this.llLocusController.setVisibility(8);
                this.tvLocusDesign.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.llLocusDesign.setVisibility(0);
                return;
            case R.id.tv_locus_save /* 2131364994 */:
                r(true);
                return;
            case R.id.tv_locus_sel /* 2131364997 */:
                this.controllerLocusAllView.setControllerLocusRxSetView(this.controllerLocusRxSetView);
                this.controllerLocusAllView.setIsSelLocus(true);
                this.controllerLocusAllView.setVisibility(0);
                return;
            case R.id.tv_locus_show_hide /* 2131364998 */:
            case R.id.tv_show_locus /* 2131365371 */:
                s(247);
                return;
            case R.id.tv_no_use_to_cj /* 2131365090 */:
                if (this.controllerLocusRxSetView.getVisibility() == 0) {
                    this.controllerLocusRxSetView.setVisibility(8);
                }
                this.rlPopSaveTc.setVisibility(8);
                return;
            case R.id.tv_pendant_all_follow /* 2131365142 */:
                t("Call-true");
                return;
            case R.id.tv_pendant_all_follow_cancel /* 2131365143 */:
                t("Call-false");
                return;
            case R.id.tv_pendant_all_hide /* 2131365144 */:
                s(617);
                return;
            case R.id.tv_pendant_controller /* 2131365146 */:
                k kVar2 = this.f213f;
                if (kVar2 != null) {
                    kVar2.c("场景\n调整");
                    return;
                }
                return;
            case R.id.tv_pop_affirm /* 2131365193 */:
                int i2 = this.j;
                if (i2 == 2131364981) {
                    t("E15");
                    this.k = false;
                    this.llPop.setVisibility(8);
                    setVisibility(8);
                    k kVar3 = this.f213f;
                    if (kVar3 != null) {
                        kVar3.a(this.m);
                        return;
                    }
                    return;
                }
                if (i2 == 2131365439) {
                    t("E5");
                    this.k = true;
                    this.llPop.setVisibility(8);
                    return;
                }
                String obj = this.editPopTime.getText().toString();
                if (TextUtils.isEmpty(obj) && this.v.getItemCount() > this.u) {
                    obj = (String) this.v.getData().get(this.u);
                }
                float parseFloat = Float.parseFloat(obj);
                if (parseFloat > 30.0f) {
                    glide.w_.a.m.b.f("最多输入30秒");
                    return;
                }
                int i3 = this.j;
                if (i3 == 2131365428) {
                    t("E1-" + parseFloat);
                } else if (i3 == 2131365442) {
                    t("E2-" + parseFloat);
                } else if (i3 == 2131365435) {
                    t("E7-" + parseFloat);
                }
                this.k = true;
                this.llPop.setVisibility(8);
                return;
            case R.id.tv_pop_cancel /* 2131365195 */:
                if (this.j == 2131364981) {
                    t("E16");
                    this.k = false;
                    this.llPop.setVisibility(8);
                    setVisibility(8);
                    k kVar4 = this.f213f;
                    if (kVar4 != null) {
                        kVar4.a(this.m);
                        return;
                    }
                    return;
                }
                this.llPop.setVisibility(8);
                return;
            case R.id.tv_replace_bg /* 2131365250 */:
                k kVar5 = this.f213f;
                if (kVar5 != null) {
                    kVar5.c("换场景");
                    return;
                }
                return;
            case R.id.tv_rx_gj_mb /* 2131365268 */:
                this.controllerLocusAllView.setControllerLocusRxSetView(this.controllerLocusRxSetView);
                this.controllerLocusAllView.setIsSelLocus(false);
                this.controllerLocusAllView.setVisibility(0);
                return;
            case R.id.tv_rx_release /* 2131365270 */:
                t("E27");
                return;
            case R.id.tv_tag /* 2131365428 */:
                if (this.h.size() == 0) {
                    t("E1-0");
                    this.k = true;
                    return;
                } else {
                    t("E1-1.0");
                    this.k = true;
                    return;
                }
            case R.id.tv_tag_change /* 2131365429 */:
                t("E4");
                this.k = true;
                return;
            case R.id.tv_tag_copy /* 2131365430 */:
                if (this.h.size() == 0) {
                    k kVar6 = this.f213f;
                    if (kVar6 != null) {
                        kVar6.b("请先添加标记点后在操作");
                        return;
                    }
                    return;
                }
                if (this.l == -1) {
                    k kVar7 = this.f213f;
                    if (kVar7 != null) {
                        kVar7.b("请选中标记点后在操作");
                        return;
                    }
                    return;
                }
                t("E35");
                this.k = true;
                return;
            case R.id.tv_tag_delete /* 2131365432 */:
                t("E6");
                this.k = true;
                return;
            case R.id.tv_tag_insert /* 2131365435 */:
                if (this.h.size() == 0) {
                    k kVar8 = this.f213f;
                    if (kVar8 != null) {
                        kVar8.b("请先添加标记点后在操作");
                        return;
                    }
                    return;
                }
                int i4 = this.l;
                if (i4 == -1) {
                    k kVar9 = this.f213f;
                    if (kVar9 != null) {
                        kVar9.b("请选中标记点后在操作");
                        return;
                    }
                    return;
                }
                if (i4 == 0) {
                    k kVar10 = this.f213f;
                    if (kVar10 != null) {
                        kVar10.b("首帧没有插入操作");
                        return;
                    }
                    return;
                }
                this.j = R.id.tv_tag_insert;
                this.tvPopTitle.setText("到插入标记点时长(单位:秒)");
                this.tvPopCancel.setText("取消");
                this.tvPopAffirm.setText("确认");
                this.editPopTime.setVisibility(0);
                this.flTime.setVisibility(0);
                this.ivPopClose.setVisibility(4);
                this.tvPopContent.setVisibility(8);
                this.llPop.setVisibility(0);
                return;
            case R.id.tv_tag_play /* 2131365437 */:
                t("E3-" + this.t);
                return;
            case R.id.tv_tag_reset /* 2131365439 */:
                this.j = R.id.tv_tag_reset;
                this.tvPopTitle.setText("温馨提示");
                this.tvPopContent.setText("是否确认清除所有标记点?");
                this.tvPopCancel.setText("取消");
                this.tvPopAffirm.setText("确认");
                this.editPopTime.setVisibility(8);
                this.flTime.setVisibility(8);
                this.tvPopContent.setVisibility(0);
                this.ivPopClose.setVisibility(4);
                this.llPop.setVisibility(0);
                return;
            case R.id.tv_tag_time /* 2131365442 */:
                if (this.h.size() == 0) {
                    k kVar11 = this.f213f;
                    if (kVar11 != null) {
                        kVar11.b("请先添加标记点后在操作");
                        return;
                    }
                    return;
                }
                if (this.l == -1) {
                    k kVar12 = this.f213f;
                    if (kVar12 != null) {
                        kVar12.b("请选中标记点后在操作");
                        return;
                    }
                    return;
                }
                this.j = R.id.tv_tag_time;
                this.tvPopTitle.setText("修改选中轨迹点时长(单位:秒)");
                this.tvPopCancel.setText("取消");
                this.tvPopAffirm.setText("确认");
                this.editPopTime.setVisibility(0);
                this.flTime.setVisibility(0);
                this.ivPopClose.setVisibility(4);
                this.tvPopContent.setVisibility(8);
                this.llPop.setVisibility(0);
                this.recyclerView.post(new j());
                this.recyclerView.postDelayed(new a(), 30L);
                return;
            case R.id.tv_use_to_cj /* 2131365580 */:
                if (this.controllerLocusRxSetView.getVisibility() == 0) {
                    t("E15-p-1");
                    return;
                }
                if (this.controllerLocusAllView.getVisibility() == 0) {
                    t("E37-" + this.controllerLocusAllView.getClickLocusEntityId() + "-1");
                    return;
                }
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
            x(view, true);
            o();
            Timer timer = new Timer();
            this.b = timer;
            timer.schedule(new i(view), 200L);
            u(view);
        } else if (action == 1 || action == 3) {
            x(view, false);
            o();
            t("E34");
        }
        return true;
    }

    public void p(boolean z) {
        if (this.controllerLocusRxSetView.getVisibility() != 0) {
            r(z);
        }
        this.rlPopSaveTc.setVisibility(8);
        this.controllerLocusAllView.setVisibility(8);
        this.controllerLocusRxSetView.setVisibility(8);
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        arrayList.add("");
        arrayList.add("0.1");
        arrayList.add("0.2");
        arrayList.add("0.5");
        arrayList.add(BuildConfig.VERSION_NAME);
        arrayList.add("2.0");
        arrayList.add("3.0");
        arrayList.add("4.0");
        arrayList.add("5.0");
        arrayList.add("10.0");
        arrayList.add("15.0");
        arrayList.add("20.0");
        arrayList.add("25.0");
        arrayList.add("30.0");
        arrayList.add("");
        arrayList.add("");
        this.v.setList(arrayList);
    }

    public void r(boolean z) {
        if (this.k) {
            if (z) {
                t("E15");
            } else {
                t("E33");
            }
            this.k = false;
        }
    }

    public final void s(int i2) {
        ControllerService controllerService = this.e;
        if (controllerService != null) {
            controllerService.E(i2);
        }
    }

    public void setBgSaveLocationType(int i2) {
        this.s = i2;
    }

    public void setGoneViewId(int i2) {
        this.m = i2;
    }

    public void setIsIos(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setLiveCmdEvent(glide.r_.a.d.w r25) {
        /*
            Method dump skipped, instructions count: 2106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.controller.ControllerLocusAnimView.setLiveCmdEvent(glide.r_.a.d.w):void");
    }

    public void setOnNoticeCallback(k kVar) {
        this.f213f = kVar;
    }

    public void setService(ControllerService controllerService) {
        this.e = controllerService;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    public final void t(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void u(View view) {
        switch (view.getId()) {
            case R.id.iv_rx_bottom_move /* 2131362695 */:
                t("E23");
                return;
            case R.id.iv_rx_left_bottom /* 2131362699 */:
                t("E22");
                return;
            case R.id.iv_rx_left_move /* 2131362701 */:
                t("E20");
                return;
            case R.id.iv_rx_left_top /* 2131362703 */:
                t("E17");
                return;
            case R.id.iv_rx_right_bottom /* 2131362705 */:
                t("E24");
                return;
            case R.id.iv_rx_right_move /* 2131362707 */:
                t("E21");
                return;
            case R.id.iv_rx_right_top /* 2131362709 */:
                t("E19");
                return;
            case R.id.iv_rx_top_move /* 2131362712 */:
                t("E18");
                return;
            case R.id.tv_layers_in /* 2131364965 */:
                t("E26");
                return;
            case R.id.tv_layers_zoom /* 2131364967 */:
                t("E25");
                return;
            default:
                return;
        }
    }

    public final void v(int i2, TextView textView) {
        Drawable drawable = getContext().getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public final void w(int i2, TextView textView) {
        Drawable drawable = getContext().getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    public final void x(View view, boolean z) {
        view.getId();
    }

    public ControllerLocusAnimView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ControllerLocusAnimView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        this.n = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.r = arrayList2;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.layout_controller_locus_anim, (ViewGroup) this, true));
        this.tvLocusController.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
        this.llLocusController.setVisibility(0);
        this.tvLocusDesign.setBackgroundResource(0);
        this.llLocusDesign.setVisibility(8);
        this.tvLocus.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
        this.tvFixedPoint.setBackgroundResource(0);
        this.llLocusData.setVisibility(0);
        this.llFixedPointData.setVisibility(8);
        this.ivRxLeftTop.setOnTouchListener(this);
        this.ivRxRightTop.setOnTouchListener(this);
        this.ivRxLeftBottom.setOnTouchListener(this);
        this.ivRxRightBottom.setOnTouchListener(this);
        this.tvLayersZoom.setOnTouchListener(this);
        this.tvLayersIn.setOnTouchListener(this);
        this.ivRxTopMove.setOnTouchListener(this);
        this.ivRxBottomMove.setOnTouchListener(this);
        this.ivRxLeftMove.setOnTouchListener(this);
        this.ivRxRightMove.setOnTouchListener(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.c = gradientDrawable;
        gradientDrawable.setCornerRadius(glide.w_.a.m.c.i(3.0f));
        gradientDrawable.setColor(Color.parseColor("#2D2744"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.d = gradientDrawable2;
        gradientDrawable2.setCornerRadius(glide.w_.a.m.c.i(3.0f));
        gradientDrawable2.setColor(Color.parseColor("#3A325B"));
        this.llScBh.setVisibility(8);
        this.editPopTime.setInputType(8194);
        this.editPopTime.setFilters(new InputFilter[]{new b(this)});
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.addOnScrollListener(new c(linearLayoutManager));
        LocusTimeSelAdapter locusTimeSelAdapter = new LocusTimeSelAdapter(new ArrayList());
        this.v = locusTimeSelAdapter;
        this.recyclerView.setAdapter(locusTimeSelAdapter);
        q();
        LocusAdapter locusAdapter = new LocusAdapter(arrayList);
        this.g = locusAdapter;
        locusAdapter.addChildClickViewIds(new int[]{R.id.tv_tag, R.id.tv_start, R.id.tv_anim_time});
        locusAdapter.setOnItemChildClickListener(new d());
        this.rvLocus.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvLocus.setAdapter(locusAdapter);
        FixedPointAdapter fixedPointAdapter = new FixedPointAdapter(arrayList);
        this.i = fixedPointAdapter;
        fixedPointAdapter.addChildClickViewIds(new int[]{R.id.fl_tag_name, R.id.iv_tag});
        fixedPointAdapter.setOnItemChildClickListener(new e());
        this.rvFixedPoint.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvFixedPoint.setAdapter(fixedPointAdapter);
        this.rvControllerTier.setLayoutManager(new LinearLayoutManager(getContext()));
        LocusControllerAdapter locusControllerAdapter = new LocusControllerAdapter(this.n);
        this.o = locusControllerAdapter;
        locusControllerAdapter.addChildClickViewIds(new int[]{R.id.tv_p_to_position1, R.id.tv_p_to_position2, R.id.iv_portrait_behind, R.id.iv_portrait_front, R.id.ll_anim_switch_p, R.id.ll_p_show_hide, R.id.ll_hide_show_rx, R.id.ll_play_p, R.id.ll_last_tag_p, R.id.ll_tag_init_p, R.id.ll_next_tag_p, R.id.iv_pendant_back, R.id.iv_pendant_top, R.id.ll_follow, R.id.fl_pendant_sound, R.id.ll_anim_switch, R.id.ll_hide_gj, R.id.ll_play_pendant, R.id.ll_last_tag_pendant, R.id.ll_tag_init_pendant, R.id.ll_next_tag_pendant});
        this.o.setOnItemChildClickListener(new f());
        this.rvControllerTier.setAdapter(this.o);
        LocusAnimTierAdapter locusAnimTierAdapter = new LocusAnimTierAdapter(R.layout.item_locus_anim_tier2, new ArrayList());
        this.p = locusAnimTierAdapter;
        locusAnimTierAdapter.setOnItemClickListener(new g());
        this.rvDesignTier.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvDesignTier.setAdapter(this.p);
        LocusAnimPendantAdapter locusAnimPendantAdapter = new LocusAnimPendantAdapter(arrayList2);
        this.q = locusAnimPendantAdapter;
        locusAnimPendantAdapter.c(true);
        this.q.setOnItemClickListener(new h());
        this.rvPendant.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvPendant.setAdapter(this.q);
        this.tvNoSelGjOrNoData.getLayoutParams().width = glide.w_.a.m.c.i(278.0f);
    }
}
