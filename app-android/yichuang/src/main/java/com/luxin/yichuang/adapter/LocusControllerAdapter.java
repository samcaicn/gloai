package com.luxin.yichuang.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusControllerAdapter extends BaseRecyclerAdapter<PendantTierBean> implements View.OnTouchListener {
    public Timer a;
    public Timer b;
    public String[] c;
    public String[] d;
    public String[] e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f23f;
    public String[] g;
    public String[] h;
    public String[] i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ PendantTierBean a;

        public a(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            LocusControllerAdapter.this.j("E8-" + i + "-" + this.a.getTierName());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ LocusAnimPendantAdapter a;

        public b(LocusAnimPendantAdapter locusAnimPendantAdapter) {
            this.a = locusAnimPendantAdapter;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (((BgBean.RelevancePendantBean) this.a.getItem(i)).isSel()) {
                return;
            }
            LocusControllerAdapter.this.j("E29-" + ((BgBean.RelevancePendantBean) this.a.getItem(i)).getId());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.i_.a.a.a.g.d {
        public final /* synthetic */ PendantTierBean a;

        public c(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            LocusControllerAdapter.this.j("E8-" + i + "-" + this.a.getTierName());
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
                LocusControllerAdapter.this.k(dVar.a);
            }
        }

        public d(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (LocusControllerAdapter.this.a != null) {
                LocusControllerAdapter.this.a.cancel();
                LocusControllerAdapter.this.a = null;
            }
            LocusControllerAdapter.this.a = new Timer();
            LocusControllerAdapter.this.a.schedule(new a(), 0L, 50L);
        }
    }

    public LocusControllerAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_locus_anim_controller_tier, list);
    }

    public final void e() {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        char c2;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean parseBoolean;
        boolean parseBoolean2;
        boolean z5;
        int parseInt;
        int i2;
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_tier_p);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_p_tier);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_anim_switch_p);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_anim_switch_p);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_anim_switch_p);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_p_show_hide);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_p_show_hide);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_p_show_hide);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_p_add);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_p_sub);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_p_no_locus);
        RecyclerView view = baseViewHolder.getView(R.id.rv_p_locus);
        imageView3.setOnTouchListener(this);
        imageView4.setOnTouchListener(this);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_play_p);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_play_p);
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_tier_pendant);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.ll_tier_back_top);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_layers);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_layers2);
        LinearLayout linearLayout4 = (LinearLayout) baseViewHolder.getView(R.id.ll_tier_pendant_no_use);
        LinearLayout linearLayout5 = (LinearLayout) baseViewHolder.getView(R.id.ll_follow);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_pendant_sound);
        ImageView imageView7 = (ImageView) baseViewHolder.getView(R.id.iv_anim_switch);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_anim_switch);
        LinearLayout linearLayout6 = (LinearLayout) baseViewHolder.getView(R.id.ll_anim_switch);
        LinearLayout linearLayout7 = (LinearLayout) baseViewHolder.getView(R.id.ll_pendant_data);
        RecyclerView view2 = baseViewHolder.getView(R.id.rv_pendant);
        RecyclerView view3 = baseViewHolder.getView(R.id.rv_locus);
        TextView textView9 = (TextView) baseViewHolder.getView(R.id.tv_pendant_no_locus);
        ImageView imageView8 = (ImageView) baseViewHolder.getView(R.id.iv_play_pendant);
        TextView textView10 = (TextView) baseViewHolder.getView(R.id.tv_play_pendant);
        ImageView imageView9 = (ImageView) baseViewHolder.getView(R.id.iv_tier_show_hide);
        TextView textView11 = (TextView) baseViewHolder.getView(R.id.tv_tier_show_hide);
        frameLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        linearLayout4.setVisibility(8);
        if (TextUtils.equals("P", pendantTierBean.getTierName())) {
            textView.setText(d0.a(pendantTierBean.getTierName()) + "\n人像");
            frameLayout.setVisibility(0);
            linearLayout.setBackgroundResource(R.drawable.shape_3a325b_r3);
            imageView.setImageResource(R.drawable.icon_locus_anim_off);
            textView2.setText("已关动画");
            linearLayout2.setBackgroundResource(R.drawable.shape_3a325b_r5);
            textView3.setText("隐藏人像");
            imageView2.setImageResource(R.drawable.icon_yj_close);
            imageView5.setImageResource(R.drawable.icon_locus_anim_play_all);
            textView5.setText("播放");
            this.j = -1;
            String[] strArr = this.c;
            if (strArr != null && strArr.length >= 4) {
                glide.w_.a.m.a.b("aatt", "PTierStates[0]:" + this.c[0]);
                glide.w_.a.m.a.b("aatt", "PTierStates[1]:" + this.c[1]);
                glide.w_.a.m.a.b("aatt", "PTierStates[2]:" + this.c[2]);
                glide.w_.a.m.a.b("aatt", "PTierStates[3]:" + this.c[3]);
                boolean parseBoolean3 = Boolean.parseBoolean(this.c[0]);
                boolean parseBoolean4 = Boolean.parseBoolean(this.c[1]);
                boolean parseBoolean5 = Boolean.parseBoolean(this.c[2]);
                this.j = Integer.parseInt(this.c[3]);
                if (parseBoolean3) {
                    imageView.setImageResource(R.drawable.icon_locus_anim_on);
                    textView2.setText("已开动画");
                    linearLayout.setBackgroundResource(R.drawable.shape_4eb_r3);
                }
                if (parseBoolean4) {
                    linearLayout2.setBackgroundResource(R.drawable.shape_8b54eb_r5);
                    textView3.setText("显示人像");
                    imageView2.setImageResource(R.drawable.icon_yj_open);
                }
                if (parseBoolean5) {
                    imageView5.setImageResource(R.drawable.icon_locus_anim_play_play);
                    textView5.setText("暂停");
                }
            }
            if (pendantTierBean.getLocusAnimBeanList() != null && pendantTierBean.getLocusAnimBeanList().size() > 0) {
                for (int i3 = 0; i3 < pendantTierBean.getLocusAnimBeanList().size(); i3++) {
                    pendantTierBean.getLocusAnimBeanList().get(i3).setSelTag(false);
                    if (i3 == this.j) {
                        pendantTierBean.getLocusAnimBeanList().get(i3).setSelTag(true);
                    }
                }
            }
            textView4.setVisibility(8);
            if (pendantTierBean.getLocusAnimBeanList() != null && pendantTierBean.getLocusAnimBeanList().size() > 0) {
                LocusControllerDataAdapter locusControllerDataAdapter = new LocusControllerDataAdapter(pendantTierBean.getLocusAnimBeanList());
                view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                locusControllerDataAdapter.setOnItemClickListener(new a(pendantTierBean));
                view.setAdapter(locusControllerDataAdapter);
            } else {
                textView4.setVisibility(0);
                textView4.setText("人像层没有飞行轨迹");
            }
            i2 = 0;
        } else {
            if (pendantTierBean.isShowGjLayer()) {
                imageView9.setImageResource(R.drawable.icon_yj_open);
                textView11.setText("图层显示中");
            } else {
                imageView9.setImageResource(R.drawable.icon_yj_close);
                textView11.setText("图层隐藏中");
            }
            textView6.setText(d0.a(pendantTierBean.getTierName()));
            textView7.setText(d0.a(pendantTierBean.getTierName()));
            linearLayout3.setVisibility(8);
            linearLayout7.setVisibility(8);
            linearLayout5.setBackgroundResource(R.drawable.shape_3a325b_r3);
            imageView6.setImageResource(R.drawable.icon_float_soud_off);
            linearLayout6.setBackgroundResource(R.drawable.shape_3a325b_r5);
            imageView7.setImageResource(R.drawable.icon_locus_anim_off);
            textView8.setText("已关动画");
            imageView8.setImageResource(R.drawable.icon_locus_anim_play_all);
            textView10.setText("播放");
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = -1;
            this.o = -1;
            this.p = -1;
            String tierName = pendantTierBean.getTierName();
            tierName.hashCode();
            switch (tierName.hashCode()) {
                case 65:
                    if (tierName.equals("A")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 66:
                    if (tierName.equals("B")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 67:
                    if (tierName.equals("C")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 85:
                    if (tierName.equals("U")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 86:
                    if (tierName.equals("V")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 87:
                    if (tierName.equals("W")) {
                        c2 = 5;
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
                    String[] strArr2 = this.d;
                    if (strArr2 != null && strArr2.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "ATierStates[0]:" + this.d[0]);
                        glide.w_.a.m.a.b("aatt", "ATierStates[1]:" + this.d[1]);
                        glide.w_.a.m.a.b("aatt", "ATierStates[2]:" + this.d[2]);
                        glide.w_.a.m.a.b("aatt", "ATierStates[3]:" + this.d[3]);
                        glide.w_.a.m.a.b("aatt", "ATierStates[3]:" + this.d[4]);
                        boolean parseBoolean6 = Boolean.parseBoolean(this.d[0]);
                        z2 = Boolean.parseBoolean(this.d[1]);
                        parseBoolean = Boolean.parseBoolean(this.d[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.d[3]);
                        z5 = parseBoolean6;
                        parseInt = Integer.parseInt(this.d[4]);
                        this.k = Integer.parseInt(this.d[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                case 1:
                    String[] strArr3 = this.e;
                    if (strArr3 != null && strArr3.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "BTierStates[0]:" + this.e[0]);
                        glide.w_.a.m.a.b("aatt", "BTierStates[1]:" + this.e[1]);
                        glide.w_.a.m.a.b("aatt", "BTierStates[2]:" + this.e[2]);
                        glide.w_.a.m.a.b("aatt", "BTierStates[3]:" + this.e[3]);
                        glide.w_.a.m.a.b("aatt", "BTierStates[3]:" + this.e[4]);
                        boolean parseBoolean7 = Boolean.parseBoolean(this.e[0]);
                        z2 = Boolean.parseBoolean(this.e[1]);
                        parseBoolean = Boolean.parseBoolean(this.e[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.e[3]);
                        z5 = parseBoolean7;
                        parseInt = Integer.parseInt(this.e[4]);
                        this.l = Integer.parseInt(this.e[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                case 2:
                    String[] strArr4 = this.f23f;
                    if (strArr4 != null && strArr4.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "CTierStates[0]:" + this.f23f[0]);
                        glide.w_.a.m.a.b("aatt", "CTierStates[1]:" + this.f23f[1]);
                        glide.w_.a.m.a.b("aatt", "CTierStates[2]:" + this.f23f[2]);
                        glide.w_.a.m.a.b("aatt", "CTierStates[3]:" + this.f23f[3]);
                        glide.w_.a.m.a.b("aatt", "CTierStates[3]:" + this.f23f[4]);
                        boolean parseBoolean8 = Boolean.parseBoolean(this.f23f[0]);
                        z2 = Boolean.parseBoolean(this.f23f[1]);
                        parseBoolean = Boolean.parseBoolean(this.f23f[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.f23f[3]);
                        z5 = parseBoolean8;
                        parseInt = Integer.parseInt(this.f23f[4]);
                        this.m = Integer.parseInt(this.f23f[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                case 3:
                    String[] strArr5 = this.g;
                    if (strArr5 != null && strArr5.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "UTierStates[0]:" + this.g[0]);
                        glide.w_.a.m.a.b("aatt", "UTierStates[1]:" + this.g[1]);
                        glide.w_.a.m.a.b("aatt", "UTierStates[2]:" + this.g[2]);
                        glide.w_.a.m.a.b("aatt", "UTierStates[3]:" + this.g[3]);
                        glide.w_.a.m.a.b("aatt", "UTierStates[3]:" + this.g[4]);
                        boolean parseBoolean9 = Boolean.parseBoolean(this.g[0]);
                        z2 = Boolean.parseBoolean(this.g[1]);
                        parseBoolean = Boolean.parseBoolean(this.g[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.g[3]);
                        z5 = parseBoolean9;
                        parseInt = Integer.parseInt(this.g[4]);
                        this.n = Integer.parseInt(this.g[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                case 4:
                    String[] strArr6 = this.h;
                    if (strArr6 != null && strArr6.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "VTierStates[0]:" + this.h[0]);
                        glide.w_.a.m.a.b("aatt", "VTierStates[1]:" + this.h[1]);
                        glide.w_.a.m.a.b("aatt", "VTierStates[2]:" + this.h[2]);
                        glide.w_.a.m.a.b("aatt", "VTierStates[3]:" + this.h[3]);
                        glide.w_.a.m.a.b("aatt", "VTierStates[3]:" + this.h[4]);
                        boolean parseBoolean10 = Boolean.parseBoolean(this.h[0]);
                        z2 = Boolean.parseBoolean(this.h[1]);
                        parseBoolean = Boolean.parseBoolean(this.h[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.h[3]);
                        z5 = parseBoolean10;
                        parseInt = Integer.parseInt(this.h[4]);
                        this.o = Integer.parseInt(this.h[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                case 5:
                    String[] strArr7 = this.i;
                    if (strArr7 != null && strArr7.length >= 5) {
                        glide.w_.a.m.a.b("aatt", "WTierStates[0]:" + this.i[0]);
                        glide.w_.a.m.a.b("aatt", "WTierStates[1]:" + this.i[1]);
                        glide.w_.a.m.a.b("aatt", "WTierStates[2]:" + this.i[2]);
                        glide.w_.a.m.a.b("aatt", "WTierStates[3]:" + this.i[3]);
                        glide.w_.a.m.a.b("aatt", "WTierStates[3]:" + this.i[4]);
                        boolean parseBoolean11 = Boolean.parseBoolean(this.i[0]);
                        z2 = Boolean.parseBoolean(this.i[1]);
                        parseBoolean = Boolean.parseBoolean(this.i[2]);
                        parseBoolean2 = Boolean.parseBoolean(this.i[3]);
                        z5 = parseBoolean11;
                        parseInt = Integer.parseInt(this.i[4]);
                        this.p = Integer.parseInt(this.i[4]);
                        z = z5;
                        z4 = parseBoolean2;
                        z3 = parseBoolean;
                        i = parseInt;
                        break;
                    }
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
                default:
                    z = false;
                    z2 = false;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    break;
            }
            if (z) {
                linearLayout5.setBackgroundResource(R.drawable.shape_4eb_r3);
            }
            if (z2) {
                imageView6.setImageResource(R.drawable.ic_float_layers_sound_no_bg);
            }
            if (z3) {
                linearLayout6.setBackgroundResource(R.drawable.shape_4eb_r3);
                imageView7.setImageResource(R.drawable.icon_locus_anim_on);
                textView8.setText("已开动画");
            }
            pendantTierBean.setTierFollow(z);
            if (z4) {
                imageView8.setImageResource(R.drawable.icon_locus_anim_play_play);
                textView10.setText("暂停");
            }
            if (pendantTierBean.getLocusAnimBeanList() != null && pendantTierBean.getLocusAnimBeanList().size() > 0) {
                for (int i4 = 0; i4 < pendantTierBean.getLocusAnimBeanList().size(); i4++) {
                    pendantTierBean.getLocusAnimBeanList().get(i4).setSelTag(false);
                    if (i4 == i) {
                        pendantTierBean.getLocusAnimBeanList().get(i4).setSelTag(true);
                    }
                }
            }
            if (pendantTierBean.getRelevancePedantList().size() > 0) {
                frameLayout2.setVisibility(0);
                linearLayout3.setVisibility(0);
                linearLayout7.setVisibility(0);
                view2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                LocusAnimPendantAdapter locusAnimPendantAdapter = new LocusAnimPendantAdapter(pendantTierBean.getRelevancePedantList());
                locusAnimPendantAdapter.c(true);
                locusAnimPendantAdapter.setOnItemClickListener(new b(locusAnimPendantAdapter));
                view2.setAdapter(locusAnimPendantAdapter);
                textView9.setVisibility(8);
                if (pendantTierBean.getShowPendantCustomEntity() != null) {
                    if (pendantTierBean.getLocusAnimBeanList() != null && pendantTierBean.getLocusAnimBeanList().size() > 0) {
                        LocusControllerDataAdapter locusControllerDataAdapter2 = new LocusControllerDataAdapter(pendantTierBean.getLocusAnimBeanList());
                        i2 = 0;
                        view3.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                        locusControllerDataAdapter2.setOnItemClickListener(new c(pendantTierBean));
                        view3.setAdapter(locusControllerDataAdapter2);
                    } else {
                        i2 = 0;
                        textView9.setVisibility(0);
                        textView9.setText("当前挂件没有飞行轨迹");
                    }
                } else {
                    i2 = 0;
                    textView9.setVisibility(0);
                    textView9.setText("请先选择挂件");
                }
            } else {
                i2 = 0;
                linearLayout4.setVisibility(0);
            }
        }
        baseViewHolder.getView(2131365774).setVisibility(i2);
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            baseViewHolder.getView(2131365774).setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public int g(String str) {
        char c2;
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
                return this.k;
            case 1:
                return this.l;
            case 2:
                return this.m;
            case 3:
                return this.j;
            case 4:
                return this.n;
            case 5:
                return this.o;
            case 6:
                return this.p;
            default:
                return -1;
        }
    }

    public boolean h() {
        return (this.q || this.r || this.s || this.t || this.u || this.v || this.w) ? false : true;
    }

    public final void i(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void j(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void k(View view) {
        int id = view.getId();
        if (id == 2131362615) {
            i(210);
        } else {
            if (id != 2131362617) {
                return;
            }
            i(211);
        }
    }

    public void l(String str) {
        glide.w_.a.m.a.b("aatt", "tierState:" + str);
        this.c = new String[0];
        this.d = new String[0];
        this.e = new String[0];
        this.f23f = new String[0];
        this.g = new String[0];
        this.h = new String[0];
        this.i = new String[0];
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("&");
            if (split.length == 1) {
                String[] split2 = split[0].split("_");
                this.c = split2;
                if (split2 != null && split2.length >= 4) {
                    this.q = Boolean.parseBoolean(split2[2]);
                    this.j = Integer.parseInt(this.c[3]);
                }
            } else if (split.length >= 4) {
                this.c = split[0].split("_");
                this.d = split[1].split("_");
                this.e = split[2].split("_");
                this.f23f = split[3].split("_");
                if (split.length >= 5) {
                    this.g = split[4].split("_");
                }
                if (split.length >= 6) {
                    this.h = split[5].split("_");
                }
                if (split.length >= 7) {
                    this.i = split[6].split("_");
                }
                String[] strArr = this.c;
                if (strArr != null && strArr.length >= 4) {
                    this.q = Boolean.parseBoolean(strArr[2]);
                    this.j = Integer.parseInt(this.c[3]);
                }
                String[] strArr2 = this.d;
                if (strArr2 != null && strArr2.length >= 5) {
                    this.r = Boolean.parseBoolean(strArr2[3]);
                    this.k = Integer.parseInt(this.d[4]);
                }
                String[] strArr3 = this.e;
                if (strArr3 != null && strArr3.length >= 4) {
                    this.s = Boolean.parseBoolean(strArr3[3]);
                    this.l = Integer.parseInt(this.e[4]);
                }
                String[] strArr4 = this.f23f;
                if (strArr4 != null && strArr4.length >= 4) {
                    this.t = Boolean.parseBoolean(strArr4[3]);
                    this.m = Integer.parseInt(this.f23f[4]);
                }
                String[] strArr5 = this.g;
                if (strArr5 != null && strArr5.length >= 4) {
                    this.u = Boolean.parseBoolean(strArr5[3]);
                    this.n = Integer.parseInt(this.g[4]);
                }
                String[] strArr6 = this.h;
                if (strArr6 != null && strArr6.length >= 4) {
                    this.v = Boolean.parseBoolean(strArr6[3]);
                    this.o = Integer.parseInt(this.h[4]);
                }
                String[] strArr7 = this.i;
                if (strArr7 != null && strArr7.length >= 4) {
                    this.w = Boolean.parseBoolean(strArr7[3]);
                    this.p = Integer.parseInt(this.i[4]);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            e();
            Timer timer = new Timer();
            this.b = timer;
            timer.schedule(new d(view), 200L);
            k(view);
        } else if (action == 1 || action == 3) {
            e();
        }
        return true;
    }
}
