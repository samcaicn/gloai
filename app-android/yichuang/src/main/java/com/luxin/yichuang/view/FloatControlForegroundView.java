package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTouch;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FloatForegroundAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.view.NiceImageView;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatControlForegroundView extends FrameLayout {
    public List<BgBean.ProductBean> a;
    public Context b;
    public int c;
    public FloatForegroundAdapter d;
    public BgBean e;

    /* renamed from: f, reason: collision with root package name */
    public Timer f172f;
    public Timer g;
    public boolean h;

    @BindView(R.id.iv_foreground_sound_add)
    public ImageView ivForegroundSoundAdd;

    @BindView(R.id.iv_foreground_sound_sub)
    public ImageView ivForegroundSoundSub;

    @BindView(R.id.iv_foreground_triangle)
    public ImageView ivForegroundTriangle;

    @BindView(R.id.iv_img)
    public NiceImageView ivImg;

    @BindView(R.id.iv_switch)
    public ImageView ivSwitch;

    @BindView(R.id.ll_btn_bigger)
    public LinearLayout llBtnBigger;

    @BindView(R.id.ll_btn_foreground_search)
    public LinearLayout llBtnForegroundSearch;

    @BindView(R.id.ll_btn_last_foreground)
    public LinearLayout llBtnLastForeground;

    @BindView(R.id.ll_btn_move_bottom)
    public LinearLayout llBtnMoveBottom;

    @BindView(R.id.ll_btn_move_left)
    public LinearLayout llBtnMoveLeft;

    @BindView(R.id.ll_btn_move_right)
    public LinearLayout llBtnMoveRight;

    @BindView(R.id.ll_btn_move_top)
    public LinearLayout llBtnMoveTop;

    @BindView(R.id.ll_btn_next_foreground)
    public LinearLayout llBtnNextForeground;

    @BindView(R.id.ll_btn_smaller)
    public LinearLayout llBtnSmaller;

    @BindView(R.id.ll_btn_switch)
    public LinearLayout llBtnSwitch;

    @BindView(R.id.ll_container)
    public LinearLayout llContainer;

    @BindView(R.id.ll_move_container)
    public LinearLayout llMoveContainer;

    @BindView(R.id.ll_sound_container)
    public LinearLayout llSoundContainer;

    @BindView(R.id.rl_bg_view)
    public RelativeLayout rlBgView;

    @BindView(R.id.rv_foreground)
    public SpeedRecyclerView rvForeground;

    @BindView(R.id.tv_bottom_name)
    public TextView tvBottomName;

    @BindView(R.id.tv_btn_back)
    public TextView tvBtnBack;

    @BindView(R.id.tv_btn_foreground_down)
    public TextView tvBtnForegroundDown;

    @BindView(R.id.tv_btn_foreground_search)
    public TextView tvBtnForegroundSearch;

    @BindView(R.id.tv_btn_foreground_sound_switch)
    public TextView tvBtnForegroundSoundSwitch;

    @BindView(R.id.tv_btn_foreground_switch)
    public TextView tvBtnForegroundSwitch;

    @BindView(R.id.tv_btn_foreground_up)
    public TextView tvBtnForegroundUp;

    @BindView(R.id.tv_btn_quick_actions)
    public TextView tvBtnQuickActions;

    @BindView(R.id.tv_current_foreground_desc)
    public TextView tvCurrentForegroundDesc;

    @BindView(R.id.tv_foreground_sound_percent)
    public TextView tvForegroundSoundPercent;

    @BindView(R.id.tv_switch)
    public TextView tvSwitch;

    @BindView(R.id.v_space)
    public View vSpace;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatControlForegroundView floatControlForegroundView = FloatControlForegroundView.this;
            floatControlForegroundView.rvForeground.smoothScrollToPosition(floatControlForegroundView.c);
            FloatControlForegroundView floatControlForegroundView2 = FloatControlForegroundView.this;
            floatControlForegroundView2.k(floatControlForegroundView2.rvForeground);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;

        public b(XLinearLayoutManager xLinearLayoutManager) {
            this.a = xLinearLayoutManager;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            int findFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
            if (findFirstVisibleItemPosition >= 0 && i == 0 && FloatControlForegroundView.this.c != findFirstVisibleItemPosition) {
                FloatControlForegroundView.this.c = findFirstVisibleItemPosition;
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            FloatControlForegroundView.this.k(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.b {
        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            int id = view.getId();
            if (id == 2131362237) {
                FloatControlForegroundView.this.n(325);
                return;
            }
            if (id != 2131363184) {
                return;
            }
            BgBean.ProductBean productBean = (BgBean.ProductBean) FloatControlForegroundView.this.a.get(i);
            String productPath = productBean.getProductPath();
            long creteTime = productBean.getCreteTime();
            String name = productBean.getName();
            for (int size = FloatControlForegroundView.this.a.size() - 1; size >= 0; size--) {
                if (((BgBean.ProductBean) FloatControlForegroundView.this.a.get(size)).isTemporarySelected() && i != size) {
                    FloatControlForegroundView.this.a.remove(size);
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 >= FloatControlForegroundView.this.a.size()) {
                    break;
                }
                if (TextUtils.equals(((BgBean.ProductBean) FloatControlForegroundView.this.a.get(i2)).getProductPath(), productPath) && ((BgBean.ProductBean) FloatControlForegroundView.this.a.get(i2)).getCreteTime() == creteTime && TextUtils.equals(((BgBean.ProductBean) FloatControlForegroundView.this.a.get(i2)).getName(), name)) {
                    FloatControlForegroundView.this.c = i2;
                    break;
                }
                i2++;
            }
            BgBean.ProductBean productBean2 = (BgBean.ProductBean) FloatControlForegroundView.this.a.get(FloatControlForegroundView.this.c);
            FloatControlForegroundView.this.o('m' + glide.w_.a.m.f.a(productBean2));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<TemplateEntity>> {
        public d(FloatControlForegroundView floatControlForegroundView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = (ImageView) FloatControlForegroundView.this.d.getViewByPosition(FloatControlForegroundView.this.c, R.id.iv_play);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.ic_float_bg_pause);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = (ImageView) FloatControlForegroundView.this.d.getViewByPosition(FloatControlForegroundView.this.c, R.id.iv_play);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.ic_float_bg_play);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                g gVar = g.this;
                FloatControlForegroundView.this.p(gVar.a);
                glide.w_.a.m.a.c("ACTION_DOWN_timer.run");
            }
        }

        public g(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FloatControlForegroundView.this.f172f = new Timer();
            FloatControlForegroundView.this.f172f.schedule(new a(), 0L, 50L);
        }
    }

    public FloatControlForegroundView(@NonNull Context context) {
        super(context);
        this.h = false;
        this.b = context;
        m();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void LiveCmdEvent(w wVar) {
        String c2 = wVar.c();
        if (wVar.d() == 4 && !TextUtils.isEmpty(c2) && !TextUtils.isEmpty(c2)) {
        }
        int a2 = wVar.a();
        if (a2 != 222) {
            if (a2 == 304) {
                this.h = true;
                this.tvBtnForegroundSwitch.setTextColor(Color.parseColor("#34C057"));
                this.tvBtnForegroundSwitch.setText("前景\n隐藏");
                this.tvSwitch.setText("前景显示");
                this.tvSwitch.setTextColor(Color.parseColor("#34C057"));
                this.ivSwitch.setImageResource(R.drawable.ic_float_btn_foreground_show);
                return;
            }
            if (a2 != 305) {
                if (a2 == 323) {
                    this.tvBtnForegroundSoundSwitch.setText("前景\n音量关");
                    this.tvBtnForegroundSoundSwitch.setTextColor(Color.parseColor("#34C057"));
                    return;
                } else if (a2 == 324) {
                    this.tvBtnForegroundSoundSwitch.setText("前景\n音量开");
                    this.tvBtnForegroundSoundSwitch.setTextColor(Color.parseColor("#E1E0E4"));
                    return;
                } else if (a2 == 326) {
                    this.rvForeground.postDelayed(new e(), 200L);
                    return;
                } else {
                    if (a2 != 327) {
                        return;
                    }
                    this.rvForeground.postDelayed(new f(), 200L);
                    return;
                }
            }
            this.h = false;
            this.tvBtnForegroundSwitch.setTextColor(Color.parseColor("#E1E0E4"));
            this.tvBtnForegroundSwitch.setText("前景\n显示");
            this.tvSwitch.setText("前景隐藏");
            this.tvSwitch.setTextColor(Color.parseColor("#E1E0E4"));
            this.ivSwitch.setImageResource(R.drawable.ic_float_btn_foreground_hide);
        }
        if (wVar.b() != null) {
            this.tvForegroundSoundPercent.setText("(" + wVar.b() + "%)");
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void addTemporaryProduct(BgBean.ProductBean productBean) {
        if (productBean == null || !productBean.isTemporarySelected()) {
            return;
        }
        if (this.a.size() > 0) {
            BgBean.ProductBean productBean2 = this.a.get(this.c);
            if (productBean2.getCreteTime() == productBean.getCreteTime() && productBean2.getName().equals(productBean.getName()) && productBean2.getProductPath().equals(productBean.getProductPath()) && TextUtils.equals(productBean2.getForegroundThumbnailUrl(), productBean.getForegroundThumbnailUrl())) {
                return;
            }
            for (int size = this.a.size() - 1; size >= 0; size--) {
                if (this.a.get(size).isTemporarySelected()) {
                    this.a.remove(size);
                }
            }
            boolean z = false;
            for (int i = 0; i < this.a.size(); i++) {
                BgBean.ProductBean productBean3 = this.a.get(i);
                if (productBean3.getCreteTime() == productBean.getCreteTime() && productBean3.getName().equals(productBean.getName()) && productBean3.getProductPath().equals(productBean.getProductPath()) && TextUtils.equals(productBean3.getForegroundThumbnailUrl(), productBean.getForegroundThumbnailUrl())) {
                    productBean3.setSel(true);
                    this.c = i;
                    z = true;
                } else {
                    productBean3.setSel(false);
                }
            }
            if (!z) {
                if (this.c >= this.a.size() && this.a.size() > 0) {
                    this.c--;
                }
                productBean.setSel(true);
                this.a.add(this.c, productBean);
            }
        } else {
            productBean.setSel(true);
            this.a.add(this.c, productBean);
        }
        this.d.notifyDataSetChanged();
    }

    public BgBean getSelectBgBean() {
        return this.e;
    }

    public final void k(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.13999999f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    public final void l() {
        this.a = new ArrayList();
        XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(this.b, 0, false);
        this.rvForeground.setLayoutManager(xLinearLayoutManager);
        new PagerSnapHelper().attachToRecyclerView(this.rvForeground);
        this.rvForeground.addOnScrollListener(new b(xLinearLayoutManager));
        this.d = new FloatForegroundAdapter(this.a, this.b);
        this.d.setEmptyView(View.inflate(this.b, R.layout.layout_foredround_empty_view, null));
        this.rvForeground.setAdapter(this.d);
        this.d.addChildClickViewIds(new int[]{R.id.ll_item_container, R.id.fl_play});
        this.d.setOnItemChildClickListener(new c());
    }

    public final void m() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_control_foreground_view, (ViewGroup) this, true));
        l();
    }

    public final void n(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void o(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.ll_btn_bigger, R.id.ll_btn_smaller, R.id.ll_btn_move_left, R.id.ll_btn_move_top, R.id.ll_btn_move_right, R.id.ll_btn_move_bottom, R.id.ll_btn_foreground_search, R.id.ll_btn_switch, R.id.ll_container, R.id.ll_btn_last_foreground, R.id.ll_btn_next_foreground, R.id.tv_btn_foreground_sound_switch, R.id.iv_foreground_sound_add, R.id.iv_foreground_sound_sub, R.id.tv_btn_foreground_up, R.id.tv_btn_foreground_down, R.id.tv_btn_foreground_search, R.id.tv_btn_foreground_switch, R.id.tv_btn_quick_actions, R.id.tv_btn_back})
    public void onClick(View view) {
        if (view.getId() != 2131364460 && view.getId() != 2131364454 && view.getId() != 2131363078 && view.getId() != 2131362996 && view.getId() != 2131363051 && view.getId() != 2131363024 && view.getId() != 2131363026 && view.getId() != 2131363025 && view.getId() != 2131363023) {
            e0.a(view.getContext(), 90);
        }
        switch (view.getId()) {
            case R.id.iv_foreground_sound_add /* 2131362493 */:
                List<BgBean.ProductBean> list = this.a;
                if (list == null || list.size() == 0 || this.a.get(this.c).getProductType() == 1) {
                    return;
                }
                n(223);
                return;
            case R.id.iv_foreground_sound_sub /* 2131362494 */:
                List<BgBean.ProductBean> list2 = this.a;
                if (list2 == null || list2.size() == 0 || this.a.get(this.c).getProductType() == 1) {
                    return;
                }
                n(224);
                return;
            case R.id.ll_btn_foreground_search /* 2131363000 */:
            case R.id.tv_btn_foreground_search /* 2131364456 */:
                n.W().V().E(6);
                return;
            case R.id.ll_btn_last_foreground /* 2131363020 */:
                List<BgBean.ProductBean> list3 = this.a;
                if (list3 == null || list3.size() < 2) {
                    return;
                }
                if (this.c == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('m');
                    List<BgBean.ProductBean> list4 = this.a;
                    sb.append(glide.w_.a.m.f.a(list4.get(list4.size() - 1)));
                    o(sb.toString());
                    return;
                }
                o('m' + glide.w_.a.m.f.a(this.a.get(this.c - 1)));
                return;
            case R.id.ll_btn_next_foreground /* 2131363030 */:
                List<BgBean.ProductBean> list5 = this.a;
                if (list5 == null || list5.size() < 2) {
                    return;
                }
                if (this.c == this.a.size() - 1) {
                    o('m' + glide.w_.a.m.f.a(this.a.get(0)));
                    return;
                }
                o('m' + glide.w_.a.m.f.a(this.a.get(this.c + 1)));
                return;
            case R.id.ll_btn_switch /* 2131363053 */:
            case R.id.tv_btn_foreground_switch /* 2131364459 */:
                n(111);
                return;
            case R.id.tv_btn_back /* 2131364412 */:
                n.W().F0();
                return;
            case R.id.tv_btn_foreground_sound_switch /* 2131364458 */:
                List<BgBean.ProductBean> list6 = this.a;
                if (list6 == null || list6.size() == 0 || this.a.get(this.c).getProductType() == 1) {
                    return;
                }
                n(225);
                return;
            case R.id.tv_btn_quick_actions /* 2131364512 */:
                n.W().V().E(5);
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    @OnTouch({R.id.tv_btn_foreground_up, R.id.tv_btn_foreground_down, R.id.ll_btn_bigger, R.id.ll_btn_smaller, R.id.ll_btn_move_left, R.id.ll_btn_move_top, R.id.ll_btn_move_right, R.id.ll_btn_move_bottom})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            glide.w_.a.m.a.c("ACTION_DOWN");
            Timer timer = this.f172f;
            if (timer != null) {
                timer.cancel();
                this.f172f = null;
                glide.w_.a.m.a.c("ACTION_DOWN_timer.cancel(),timer = null");
            }
            Timer timer2 = this.g;
            if (timer2 != null) {
                timer2.cancel();
                this.g = null;
            }
            Timer timer3 = new Timer();
            this.g = timer3;
            timer3.schedule(new g(view), 200L);
            p(view);
        } else if (action == 1 || action == 3) {
            Timer timer4 = this.g;
            if (timer4 != null) {
                timer4.cancel();
                this.g = null;
            }
            Timer timer5 = this.f172f;
            if (timer5 != null) {
                timer5.cancel();
                this.f172f = null;
                glide.w_.a.m.a.c("ACTION_UP_timer.cancel(),timer = null");
            }
        }
        return true;
    }

    public final void p(View view) {
        int id = view.getId();
        if (this.h) {
            switch (id) {
                case R.id.ll_btn_bigger /* 2131362996 */:
                    n(244);
                    return;
                case R.id.ll_btn_move_bottom /* 2131363023 */:
                    n(103);
                    return;
                case R.id.ll_btn_move_left /* 2131363024 */:
                    n(242);
                    return;
                case R.id.ll_btn_move_right /* 2131363025 */:
                    n(243);
                    return;
                case R.id.ll_btn_move_top /* 2131363026 */:
                    n(102);
                    return;
                case R.id.ll_btn_smaller /* 2131363051 */:
                    n(245);
                    return;
                case R.id.tv_btn_foreground_down /* 2131364454 */:
                    n(103);
                    return;
                case R.id.tv_btn_foreground_up /* 2131364460 */:
                    n(102);
                    return;
                default:
                    return;
            }
        }
    }

    public void q(boolean z) {
        if (z) {
            this.vSpace.setVisibility(0);
        } else {
            this.vSpace.setVisibility(8);
        }
    }

    public void setSelectBgBean(BgBean bgBean) {
        this.e = bgBean;
        this.tvBottomName.setText(bgBean.getBgName());
        glide.g_.a.b.u(this.b).t(bgBean.getBgThumbnailUrl()).A0(this.ivImg);
        this.a.clear();
        List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
        int i = 0;
        if (productBeanList != null && productBeanList.size() != 0) {
            this.llBtnLastForeground.setVisibility(0);
            this.llBtnNextForeground.setVisibility(0);
            this.llMoveContainer.setVisibility(0);
            this.llSoundContainer.setVisibility(0);
            this.a.addAll(productBeanList);
            while (true) {
                if (i >= productBeanList.size()) {
                    break;
                }
                if (productBeanList.get(i).isSel()) {
                    this.c = i;
                    break;
                }
                i++;
            }
            this.tvCurrentForegroundDesc.setText("共" + productBeanList.size() + "张前景,第" + (this.c + 1) + "张");
            this.d.notifyDataSetChanged();
            this.rvForeground.postDelayed(new a(), 10L);
            return;
        }
        this.c = 0;
        this.tvCurrentForegroundDesc.setText("");
        this.d.notifyDataSetChanged();
        this.llMoveContainer.setVisibility(4);
        this.llBtnLastForeground.setVisibility(4);
        this.llBtnNextForeground.setVisibility(4);
        this.llSoundContainer.setVisibility(4);
    }
}
