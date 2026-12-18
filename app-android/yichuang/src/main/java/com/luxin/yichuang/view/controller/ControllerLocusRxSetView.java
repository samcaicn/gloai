package com.luxin.yichuang.view.controller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LocusAdapter;
import com.luxin.yichuang.adapter.LocusControllerAdapter;
import com.luxin.yichuang.adapter.LocusTimeSelAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.noober.background.BuildConfig;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerLocusRxSetView extends FrameLayout implements View.OnTouchListener {
    public Timer a;
    public Timer b;
    public final LocusAdapter c;
    public final List<BgBean.locusAnimBean> d;
    public int e;

    @BindView(R.id.edit_pop_time_tc)
    public EditText editPopTime;

    /* renamed from: f, reason: collision with root package name */
    public boolean f215f;

    @BindView(R.id.fl_time_tc)
    public FrameLayout flTime;
    public int g;
    public List<PendantTierBean> h;
    public LocusControllerAdapter i;

    @BindView(R.id.iv_pop_close_tc)
    public ImageView ivPopClose;

    @BindView(R.id.iv_rx_bottom_move_tc)
    public ImageView ivRxBottomMove;

    @BindView(R.id.iv_rx_left_bottom_tc)
    public ImageView ivRxLeftBottom;

    @BindView(R.id.iv_rx_left_move_tc)
    public ImageView ivRxLeftMove;

    @BindView(R.id.iv_rx_left_top_tc)
    public ImageView ivRxLeftTop;

    @BindView(R.id.iv_rx_right_bottom_tc)
    public ImageView ivRxRightBottom;

    @BindView(R.id.iv_rx_right_move_tc)
    public ImageView ivRxRightMove;

    @BindView(R.id.iv_rx_right_top_tc)
    public ImageView ivRxRightTop;

    @BindView(R.id.iv_rx_top_move_tc)
    public ImageView ivRxTopMove;
    public String j;
    public int k;
    public LocusTimeSelAdapter l;

    @BindView(R.id.ll_locus_data_tc)
    public LinearLayout llLocusData;

    @BindView(R.id.ll_pop_tc)
    public LinearLayout llPop;

    @BindView(R.id.recyclerView_tc)
    public RecyclerView recyclerView;

    @BindView(R.id.rv_locus_tc)
    public RecyclerView rvLocus;

    @BindView(R.id.tv_anim_loop_tc)
    public TextView tvAnimLoop;

    @BindView(R.id.tv_layers_in_tc)
    public TextView tvLayersIn;

    @BindView(R.id.tv_layers_zoom_tc)
    public TextView tvLayersZoom;

    @BindView(R.id.tv_pop_affirm_tc)
    public TextView tvPopAffirm;

    @BindView(R.id.tv_pop_cancel_tc)
    public TextView tvPopCancel;

    @BindView(R.id.tv_pop_content_tc)
    public TextView tvPopContent;

    @BindView(R.id.tv_pop_title_tc)
    public TextView tvPopTitle;

    @BindView(R.id.tv_rx_release_tc)
    public TextView tvRxRelease;

    @BindView(R.id.tv_show_locus_tc)
    public TextView tvShowLocus;

    @BindView(R.id.tv_tag_play_tc)
    public TextView tvTagPlay;

    @BindView(R.id.tv_tag_time_tc)
    public TextView tvTagTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements InputFilter {
        public a(ControllerLocusRxSetView controllerLocusRxSetView) {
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
    public class b extends RecyclerView.OnScrollListener {
        public final /* synthetic */ LinearLayoutManager a;

        public b(LinearLayoutManager linearLayoutManager) {
            this.a = linearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            int height;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (height = recyclerView.getHeight()) == 0) {
                return;
            }
            int i2 = height / 2;
            glide.w_.a.m.a.b("aaae", "centerPosition:" + ControllerLocusRxSetView.this.k);
            if (this.a.findViewByPosition(ControllerLocusRxSetView.this.k) != null) {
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
            ControllerLocusRxSetView.this.k = (i4 / 2) + findFirstVisibleItemPosition;
            glide.w_.a.m.a.b("aaac", "centerPosition:" + ControllerLocusRxSetView.this.k);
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
            View findViewByPosition2 = this.a.findViewByPosition(ControllerLocusRxSetView.this.k);
            if (findViewByPosition2 != null) {
                TextView textView3 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_num);
                TextView textView4 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_s);
                textView3.setTextColor(Color.parseColor("#000000"));
                textView4.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerLocusRxSetView.this.tvTagTime.performClick();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerLocusRxSetView.this.tvTagTime.performClick();
            }
        }

        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            switch (view.getId()) {
                case R.id.tv_anim_time /* 2131364342 */:
                    if (ControllerLocusRxSetView.this.g != i) {
                        e0.a(view.getContext(), 90);
                        ControllerLocusRxSetView.this.l("E8-" + i + "-" + ControllerLocusRxSetView.this.j);
                    }
                    ControllerLocusRxSetView.this.tvTagTime.postDelayed(new a(), 200L);
                    return;
                case R.id.tv_anim_time_end /* 2131364343 */:
                    if (ControllerLocusRxSetView.this.g != 0) {
                        e0.a(view.getContext(), 90);
                        ControllerLocusRxSetView.this.l("E8-0-" + ControllerLocusRxSetView.this.j);
                    }
                    ControllerLocusRxSetView.this.tvTagTime.postDelayed(new b(), 200L);
                    return;
                case R.id.tv_start /* 2131365409 */:
                case R.id.tv_tag /* 2131365428 */:
                    e0.a(view.getContext(), 90);
                    ControllerLocusRxSetView.this.l("E8-" + i + "-" + ControllerLocusRxSetView.this.j);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                d dVar = d.this;
                ControllerLocusRxSetView.this.m(dVar.a);
            }
        }

        public d(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControllerLocusRxSetView.this.a != null) {
                ControllerLocusRxSetView.this.a.cancel();
                ControllerLocusRxSetView.this.a = null;
            }
            ControllerLocusRxSetView.this.a = new Timer();
            ControllerLocusRxSetView.this.a.schedule(new a(), 0L, 50L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayoutManager layoutManager = ControllerLocusRxSetView.this.recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerLocusRxSetView.this.recyclerView.smoothScrollToPosition(7);
        }
    }

    public ControllerLocusRxSetView(Context context) {
        this(context, null);
    }

    public final void i() {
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

    public final void j() {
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
        this.l.setList(arrayList);
    }

    public final void k(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void l(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void m(View view) {
        switch (view.getId()) {
            case R.id.iv_rx_bottom_move_tc /* 2131362696 */:
                l("E23");
                return;
            case R.id.iv_rx_left_bottom_tc /* 2131362700 */:
                l("E22");
                return;
            case R.id.iv_rx_left_move_tc /* 2131362702 */:
                l("E20");
                return;
            case R.id.iv_rx_left_top_tc /* 2131362704 */:
                l("E17");
                return;
            case R.id.iv_rx_right_bottom_tc /* 2131362706 */:
                l("E24");
                return;
            case R.id.iv_rx_right_move_tc /* 2131362708 */:
                l("E21");
                return;
            case R.id.iv_rx_right_top_tc /* 2131362710 */:
                l("E19");
                return;
            case R.id.iv_rx_top_move_tc /* 2131362713 */:
                l("E18");
                return;
            case R.id.tv_layers_in_tc /* 2131364966 */:
                l("E26");
                return;
            case R.id.tv_layers_zoom_tc /* 2131364968 */:
                l("E25");
                return;
            default:
                return;
        }
    }

    public final void n(int i, TextView textView) {
        Drawable drawable = getContext().getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, drawable, null, null);
    }

    public final void o(int i, TextView textView) {
        Drawable drawable = getContext().getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    @OnClick({R.id.tv_tag_tc, R.id.tv_tag_copy_tc, R.id.tv_tag_time_tc, R.id.tv_tag_play_tc, R.id.tv_tag_reset_tc, R.id.tv_tag_delete_tc, R.id.tv_rx_release_tc, R.id.tv_show_locus_tc, R.id.tv_anim_loop_tc, R.id.tv_locus_save_tc, R.id.tv_locus_close_tc, R.id.iv_pop_close_tc, R.id.tv_pop_cancel_tc, R.id.tv_pop_affirm_tc})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.iv_pop_close_tc /* 2131362659 */:
                this.llPop.setVisibility(8);
                return;
            case R.id.tv_anim_loop_tc /* 2131364336 */:
                k(248);
                return;
            case R.id.tv_locus_close_tc /* 2131364982 */:
                if (this.f215f) {
                    this.e = R.id.tv_locus_close_tc;
                    this.tvPopTitle.setText("温馨提示");
                    this.tvPopContent.setText("你有新增的轨迹未保存，是否需要保存？");
                    this.tvPopCancel.setText("不保存");
                    this.tvPopAffirm.setText("保存");
                    this.editPopTime.setVisibility(8);
                    this.flTime.setVisibility(8);
                    this.tvPopContent.setVisibility(0);
                    this.ivPopClose.setVisibility(0);
                    this.llPop.setVisibility(0);
                    return;
                }
                setVisibility(8);
                return;
            case R.id.tv_locus_save_tc /* 2131364996 */:
                l("E15-p-0");
                return;
            case R.id.tv_pop_affirm_tc /* 2131365194 */:
                int i = this.e;
                if (i == 2131364982) {
                    this.llPop.setVisibility(8);
                    l("E15-p-0");
                    this.f215f = false;
                    return;
                }
                if (i == 2131365440) {
                    l("E5");
                    this.f215f = true;
                    this.llPop.setVisibility(8);
                    return;
                }
                String obj = this.editPopTime.getText().toString();
                if (TextUtils.isEmpty(obj) && this.l.getItemCount() > this.k) {
                    obj = (String) this.l.getData().get(this.k);
                }
                float parseFloat = Float.parseFloat(obj);
                if (parseFloat > 30.0f) {
                    glide.w_.a.m.b.f("最多输入30秒");
                    return;
                }
                int i2 = this.e;
                if (i2 == 2131365441) {
                    l("E1-" + parseFloat);
                } else if (i2 == 2131365443) {
                    l("E2-" + parseFloat);
                }
                this.f215f = true;
                this.llPop.setVisibility(8);
                return;
            case R.id.tv_pop_cancel_tc /* 2131365196 */:
                if (this.e == 2131364982) {
                    this.llPop.setVisibility(8);
                    setVisibility(8);
                    l("E16");
                    this.f215f = false;
                    return;
                }
                this.llPop.setVisibility(8);
                return;
            case R.id.tv_rx_release_tc /* 2131365271 */:
                l("E27");
                return;
            case R.id.tv_show_locus_tc /* 2131365372 */:
                k(247);
                return;
            case R.id.tv_tag_copy_tc /* 2131365431 */:
                if (this.d.size() == 0) {
                    q.a.a.c.c().l(new j("请先添加标记点后在操作"));
                    return;
                } else if (this.g == -1) {
                    q.a.a.c.c().l(new j("请选中标记点后在操作"));
                    return;
                } else {
                    l("E35");
                    this.f215f = true;
                    return;
                }
            case R.id.tv_tag_delete_tc /* 2131365433 */:
                l("E6");
                this.f215f = true;
                return;
            case R.id.tv_tag_play_tc /* 2131365438 */:
                l("E3-" + this.j);
                return;
            case R.id.tv_tag_reset_tc /* 2131365440 */:
                this.e = R.id.tv_tag_reset_tc;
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
            case R.id.tv_tag_tc /* 2131365441 */:
                if (this.d.size() == 0) {
                    l("E1-0");
                    this.f215f = true;
                    return;
                } else {
                    l("E1-1.0");
                    this.f215f = true;
                    return;
                }
            case R.id.tv_tag_time_tc /* 2131365443 */:
                if (this.d.size() == 0) {
                    q.a.a.c.c().l(new j("请先添加标记点后在操作"));
                    return;
                }
                if (this.g == -1) {
                    q.a.a.c.c().l(new j("请选中标记点后在操作"));
                    return;
                }
                this.e = R.id.tv_tag_time_tc;
                this.tvPopTitle.setText("修改选中轨迹点时长(单位:秒)");
                this.tvPopCancel.setText("取消");
                this.tvPopAffirm.setText("确认");
                this.editPopTime.setVisibility(0);
                this.flTime.setVisibility(0);
                this.ivPopClose.setVisibility(4);
                this.tvPopContent.setVisibility(8);
                this.llPop.setVisibility(0);
                this.recyclerView.post(new e());
                this.recyclerView.postDelayed(new f(), 30L);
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
            p(view, true);
            i();
            Timer timer = new Timer();
            this.b = timer;
            timer.schedule(new d(view), 200L);
            m(view);
        } else if (action == 1 || action == 3) {
            p(view, false);
            i();
            l("E34");
        }
        return true;
    }

    public final void p(View view, boolean z) {
        view.getId();
    }

    public void setLiveCmdEvent(w wVar) {
        Iterator<String> it;
        String str;
        String str2;
        BgBean bgBean;
        String str3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ControllerLocusRxSetView controllerLocusRxSetView = this;
        String c2 = wVar.c();
        int d2 = wVar.d();
        String str4 = ",selPosition:";
        String str5 = "aatt";
        if (d2 == 15 && !TextUtils.isEmpty(c2)) {
            BgBean bgBean2 = (BgBean) glide.w_.a.m.f.c().fromJson(c2, BgBean.class);
            String selTier = bgBean2.getSelTier();
            controllerLocusRxSetView.j = selTier;
            String str6 = "P";
            if (TextUtils.equals("P", selTier)) {
                controllerLocusRxSetView.tvRxRelease.setVisibility(0);
                controllerLocusRxSetView.tvLayersZoom.setText("人像放大");
                controllerLocusRxSetView.tvLayersIn.setText("人像缩小");
            } else {
                controllerLocusRxSetView.tvRxRelease.setVisibility(8);
                controllerLocusRxSetView.tvLayersZoom.setText("挂件放大");
                controllerLocusRxSetView.tvLayersIn.setText("挂件缩小");
            }
            boolean isYanBo = bgBean2.isYanBo();
            String locusBgTier = bgBean2.getLocusBgTier();
            if (!isYanBo) {
                locusBgTier = "P";
            }
            controllerLocusRxSetView.h.clear();
            List<String> d3 = d0.d(locusBgTier);
            glide.w_.a.m.a.b("aaae", "轨迹动画层级tierRelation:" + locusBgTier);
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            Gson c3 = glide.w_.a.m.f.c();
            Iterator<String> it2 = d3.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                PendantTierBean pendantTierBean = new PendantTierBean();
                pendantTierBean.setTierName(next);
                Iterator<BgBean.RelevancePendantBean> it3 = bgBean2.getRelevancePendantBeanList().iterator();
                while (true) {
                    it = it2;
                    str = str5;
                    str2 = str4;
                    bgBean = bgBean2;
                    str3 = str6;
                    if (!it3.hasNext()) {
                        break;
                    }
                    BgBean.RelevancePendantBean next2 = it3.next();
                    if (TextUtils.equals("A", next)) {
                        arrayList3 = arrayList10;
                        if (TextUtils.equals("A", next2.getTier())) {
                            arrayList5.add(next2);
                            if (next2.isSel()) {
                                pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                                arrayList2 = arrayList5;
                                pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                            }
                        }
                        arrayList2 = arrayList5;
                    } else {
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList10;
                    }
                    if (TextUtils.equals("B", next) && TextUtils.equals("B", next2.getTier())) {
                        arrayList6.add(next2);
                        if (next2.isSel()) {
                            pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                            pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                        }
                    }
                    if (TextUtils.equals("C", next) && TextUtils.equals("C", next2.getTier())) {
                        arrayList7.add(next2);
                        if (next2.isSel()) {
                            pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                            pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                        }
                    }
                    if (TextUtils.equals("U", next) && TextUtils.equals("U", next2.getTier())) {
                        arrayList8.add(next2);
                        if (next2.isSel()) {
                            pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                            pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                        }
                    }
                    if (TextUtils.equals("V", next) && TextUtils.equals("V", next2.getTier())) {
                        arrayList9.add(next2);
                        if (next2.isSel()) {
                            pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                            pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                        }
                    }
                    if (TextUtils.equals("W", next) && TextUtils.equals("W", next2.getTier())) {
                        arrayList4 = arrayList3;
                        arrayList4.add(next2);
                        if (next2.isSel()) {
                            pendantTierBean.setLocusAnimBeanList(next2.getLocusAnimBeanList());
                            pendantTierBean.setShowPendantCustomEntity((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(c3.toJson(next2), PendantCustomEntity.class));
                        }
                    } else {
                        arrayList4 = arrayList3;
                    }
                    controllerLocusRxSetView = this;
                    if (TextUtils.equals(controllerLocusRxSetView.j, next)) {
                        TextUtils.equals(controllerLocusRxSetView.j, next2.getTier());
                    }
                    it2 = it;
                    arrayList10 = arrayList4;
                    str5 = str;
                    str4 = str2;
                    bgBean2 = bgBean;
                    str6 = str3;
                    arrayList5 = arrayList2;
                }
                ArrayList arrayList11 = arrayList5;
                ArrayList arrayList12 = arrayList10;
                if (TextUtils.equals(str3, next)) {
                    pendantTierBean.setLocusAnimBeanList(bgBean.getLocusAnimBeanList());
                }
                if (TextUtils.equals("A", next)) {
                    arrayList = arrayList11;
                    pendantTierBean.setRelevancePedantList(arrayList);
                } else {
                    arrayList = arrayList11;
                }
                if (TextUtils.equals("B", next)) {
                    pendantTierBean.setRelevancePedantList(arrayList6);
                }
                if (TextUtils.equals("C", next)) {
                    pendantTierBean.setRelevancePedantList(arrayList7);
                }
                if (TextUtils.equals("U", next)) {
                    pendantTierBean.setRelevancePedantList(arrayList8);
                }
                if (TextUtils.equals("V", next)) {
                    pendantTierBean.setRelevancePedantList(arrayList9);
                }
                if (TextUtils.equals("W", next)) {
                    pendantTierBean.setRelevancePedantList(arrayList12);
                }
                controllerLocusRxSetView.h.add(pendantTierBean);
                it2 = it;
                arrayList10 = arrayList12;
                str5 = str;
                str4 = str2;
                bgBean2 = bgBean;
                arrayList5 = arrayList;
                str6 = str3;
            }
            String str7 = str4;
            String str8 = str5;
            Collections.reverse(controllerLocusRxSetView.h);
            PendantTierBean pendantTierBean2 = null;
            Iterator<PendantTierBean> it4 = controllerLocusRxSetView.h.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                PendantTierBean next3 = it4.next();
                if (TextUtils.equals(controllerLocusRxSetView.j, next3.getTierName())) {
                    pendantTierBean2 = next3;
                    break;
                }
            }
            if (pendantTierBean2 == null) {
                return;
            }
            controllerLocusRxSetView.d.clear();
            if (pendantTierBean2.getLocusAnimBeanList() != null) {
                controllerLocusRxSetView.d.addAll(pendantTierBean2.getLocusAnimBeanList());
            }
            controllerLocusRxSetView.c.notifyDataSetChanged();
            if (controllerLocusRxSetView.d.size() > 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= controllerLocusRxSetView.d.size()) {
                        break;
                    }
                    if (controllerLocusRxSetView.d.get(i2).isSelTag()) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                controllerLocusRxSetView.g = i;
                controllerLocusRxSetView.rvLocus.scrollToPosition(i);
            }
            glide.w_.a.m.a.b(str8, "直播端发送人像轨迹数据到控制器,层级：" + controllerLocusRxSetView.j + str7 + controllerLocusRxSetView.g);
            return;
        }
        if (d2 == 16 && !TextUtils.isEmpty(c2)) {
            controllerLocusRxSetView.i.l(c2);
            int g = controllerLocusRxSetView.i.g(controllerLocusRxSetView.j);
            controllerLocusRxSetView.g = g;
            controllerLocusRxSetView.i.h();
            for (int i3 = 0; i3 < controllerLocusRxSetView.d.size(); i3++) {
                controllerLocusRxSetView.d.get(i3).setSelTag(false);
                if (i3 == g) {
                    controllerLocusRxSetView.g = g;
                    controllerLocusRxSetView.d.get(i3).setSelTag(true);
                }
            }
            controllerLocusRxSetView.c.notifyDataSetChanged();
            controllerLocusRxSetView.rvLocus.scrollToPosition(g);
            glide.w_.a.m.a.b("aatt", "直播端发送轨迹列表状态,层级：" + controllerLocusRxSetView.j + ",selPosition:" + controllerLocusRxSetView.g);
            return;
        }
        switch (wVar.a()) {
            case 335:
                controllerLocusRxSetView.n(R.drawable.icon_locus_anim_play_play, controllerLocusRxSetView.tvTagPlay);
                controllerLocusRxSetView.tvTagPlay.setText("暂停");
                return;
            case 336:
                controllerLocusRxSetView.n(R.drawable.icon_locus_anim_play, controllerLocusRxSetView.tvTagPlay);
                controllerLocusRxSetView.tvTagPlay.setText("播放");
                return;
            case 337:
            case 338:
            default:
                return;
            case 339:
                controllerLocusRxSetView.f215f = false;
                return;
            case 340:
                controllerLocusRxSetView.f215f = true;
                return;
            case 341:
                controllerLocusRxSetView.tvShowLocus.setText("轨迹显示");
                controllerLocusRxSetView.tvShowLocus.setBackgroundResource(R.drawable.shape_349efd_r10);
                controllerLocusRxSetView.o(R.drawable.icon_yj_open, controllerLocusRxSetView.tvShowLocus);
                return;
            case 342:
                controllerLocusRxSetView.tvShowLocus.setText("轨迹隐藏");
                controllerLocusRxSetView.tvShowLocus.setBackgroundResource(R.drawable.shape_353535_r10);
                controllerLocusRxSetView.o(R.drawable.icon_yj_close, controllerLocusRxSetView.tvShowLocus);
                return;
            case 343:
                controllerLocusRxSetView.tvAnimLoop.setBackgroundResource(R.drawable.shape_349efd_r10);
                return;
            case 344:
                controllerLocusRxSetView.tvAnimLoop.setBackgroundResource(R.drawable.shape_353535_r10);
                return;
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ControllerLocusRxSetView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ControllerLocusRxSetView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.h = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_locus_rx_set, (ViewGroup) this, true));
        this.llLocusData.setVisibility(0);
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
        this.editPopTime.setInputType(8194);
        this.editPopTime.setFilters(new InputFilter[]{new a(this)});
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.addOnScrollListener(new b(linearLayoutManager));
        LocusTimeSelAdapter locusTimeSelAdapter = new LocusTimeSelAdapter(new ArrayList());
        this.l = locusTimeSelAdapter;
        this.recyclerView.setAdapter(locusTimeSelAdapter);
        j();
        LocusAdapter locusAdapter = new LocusAdapter(arrayList);
        this.c = locusAdapter;
        locusAdapter.addChildClickViewIds(new int[]{R.id.tv_tag, R.id.tv_start, R.id.tv_anim_time});
        locusAdapter.setOnItemChildClickListener(new c());
        this.rvLocus.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.rvLocus.setAdapter(locusAdapter);
        this.i = new LocusControllerAdapter(this.h);
    }
}
