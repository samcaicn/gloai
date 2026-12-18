package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FenShenRxSelAdapter;
import com.luxin.yichuang.adapter.TransitionsAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import glide.r_.a.d.p;
import glide.r_.a.d.w0;
import glide.r_.a.d.y;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TransitionsPortraitPop extends BasePopupWindow {
    public static String I = "";
    public static float J = 1.0f;
    public final i A;
    public final i B;
    public final i C;
    public final i D;
    public final i E;
    public final i F;
    public final i G;
    public ArrayList<i> H;

    @BindView(R.id.iv_alpha_vip_tag)
    public ImageView ivAlphaVipTag;

    @BindView(R.id.iv_delayed_show_vip_tag)
    public ImageView ivDelayedShowVipTag;
    public Context k;
    public TransitionsAdapter l;

    @BindView(R.id.ll_rx_anim_time)
    public LinearLayout llRxAnimTime;
    public List<String> m;
    public String n;
    public long o;
    public h p;
    public BgBean q;
    public ZbSettingConfig r;

    @BindView(R.id.rv_animation)
    public RecyclerView rvAnimation;

    @BindView(R.id.rv_bg_animation)
    public RecyclerView rvBgAnimation;

    @BindView(R.id.rv_fen_shen)
    public RecyclerView rvFenShen;
    public PendantView s;

    @BindView(R.id.sb_alpha)
    public SeekBar sbAlpha;

    @BindView(R.id.sb_bg_time)
    public SeekBar sbBgTime;

    @BindView(R.id.sb_delayed_show_time)
    public SeekBar sbDelayedShowTime;

    @BindView(R.id.sb_time)
    public SeekBar sbTime;
    public FenShenRxSelAdapter t;

    @BindView(R.id.tv_alpha)
    public TextView tvAlpha;

    @BindView(R.id.tv_bg_time)
    public TextView tvBgTime;

    @BindView(R.id.tv_delayed_show_time)
    public TextView tvDelayedShowTime;

    @BindView(2131365518)
    public TextView tvTime;
    public final List<FenShenEntity> u;
    public final i v;
    public final i w;
    public final i x;
    public final i y;
    public final i z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            FenShenEntity fenShenEntity = (FenShenEntity) TransitionsPortraitPop.this.t.getItem(i);
            if (fenShenEntity.getId() == null) {
                if (!TextUtils.isEmpty(TransitionsPortraitPop.this.q.getFenShenJson())) {
                    TransitionsPortraitPop.this.q.setFenShenJson("");
                    s.i().F(TransitionsPortraitPop.this.q);
                    TransitionsPortraitPop.this.t.c(null);
                    TransitionsPortraitPop.this.t.notifyDataSetChanged();
                    q.a.a.c.c().l(new y(12));
                    q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                }
            } else {
                int fenShenType = fenShenEntity.getFenShenType();
                boolean z = false;
                boolean z2 = fenShenType == 7 || fenShenType == 9;
                if (!glide.w_.a.b.b.s()) {
                    if (!glide.w_.a.b.b.o() || (fenShenType != 3 && fenShenType != 4 && fenShenType != 6 && fenShenType != 7)) {
                        z = true;
                    }
                    if (z) {
                        if (z2) {
                            if (!glide.w_.a.b.b.f416f) {
                                glide.r_.a.g.e.d(glide.r_.a.g.e.k0);
                                return;
                            }
                        } else {
                            glide.r_.a.g.e.d(glide.r_.a.g.e.k0);
                            return;
                        }
                    }
                }
                TransitionsPortraitPop.this.q.setFenShenJson(glide.w_.a.m.f.a(fenShenEntity));
                s.i().F(TransitionsPortraitPop.this.q);
                TransitionsPortraitPop.this.t.c(fenShenEntity);
                TransitionsPortraitPop.this.t.notifyDataSetChanged();
                y yVar = new y(11);
                yVar.i(fenShenEntity);
                q.a.a.c.c().l(yVar);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            }
            TransitionsPortraitPop transitionsPortraitPop = TransitionsPortraitPop.this;
            transitionsPortraitPop.q0(transitionsPortraitPop.q);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!TransitionsPortraitPop.this.r.isAllTransitionsDisableOpen()) {
                TransitionsPortraitPop.this.l.a = (String) TransitionsPortraitPop.this.m.get(i);
                if (((String) TransitionsPortraitPop.this.m.get(i)).equals("use_all_transitions")) {
                    TransitionsPortraitPop.this.q.setrXtransitionsSel("no_animation");
                    TransitionsPortraitPop.this.q.setrXtransitionsTime(1000L);
                    q.a.a.c.c().l(new w0(TransitionsPortraitPop.this.l.c, TransitionsPortraitPop.this.q.getrXtransitionsTime(), 0));
                } else {
                    q.a.a.c.c().l(new w0(TransitionsPortraitPop.this.l.a, TransitionsPortraitPop.this.q.getrXtransitionsTime(), 0));
                    TransitionsPortraitPop.this.q.setrXtransitionsSel(TransitionsPortraitPop.this.l.a);
                }
                s.i().F(TransitionsPortraitPop.this.q);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                baseQuickAdapter.notifyDataSetChanged();
                TransitionsPortraitPop transitionsPortraitPop = TransitionsPortraitPop.this;
                transitionsPortraitPop.o0(transitionsPortraitPop.q);
                if (TransitionsPortraitPop.this.s != null) {
                    TransitionsPortraitPop.this.s.P(s.i().A(TransitionsPortraitPop.this.q.getThemeId()));
                    return;
                }
                return;
            }
            glide.w_.a.m.b.f("动画效果已禁用，请打开再使用");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements SeekBar.OnSeekBarChangeListener {
        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            TransitionsPortraitPop.this.tvAlpha.setText(i + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (!glide.w_.a.b.b.w()) {
                TransitionsPortraitPop.this.sbAlpha.setProgress(0);
                glide.r_.a.g.e.d(glide.r_.a.g.e.X);
                return;
            }
            TransitionsPortraitPop.this.q.setRxAlpha(seekBar.getProgress());
            s.i().F(TransitionsPortraitPop.this.q);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
            if (TransitionsPortraitPop.this.s != null) {
                TransitionsPortraitPop.this.s.w(null, TransitionsPortraitPop.this.q.getRxAlphaFloat());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            float f2 = i / 10.0f;
            TransitionsPortraitPop.this.tvBgTime.setText(f2 + "秒");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ FenShenEntity a;

        public e(FenShenEntity fenShenEntity) {
            this.a = fenShenEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < TransitionsPortraitPop.this.u.size(); i++) {
                FenShenEntity fenShenEntity = (FenShenEntity) TransitionsPortraitPop.this.u.get(i);
                if (fenShenEntity.getId() != null && this.a.getId().equals(fenShenEntity.getId()) && this.a.getCreateTime() == fenShenEntity.getCreateTime()) {
                    glide.w_.a.m.a.b("aaae", "i:" + i);
                    TransitionsPortraitPop.this.rvFenShen.scrollToPosition(i);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {
        public f() {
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
            TransitionsPortraitPop.this.tvDelayedShowTime.setText(parseFloat + "秒");
            TransitionsPortraitPop.this.q.setRxDelayShowTime((long) (parseFloat * 1000.0f));
            s.i().F(TransitionsPortraitPop.this.q);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = (String) view.getTag();
            if (TextUtils.isEmpty(str)) {
                glide.w_.a.m.b.f("请输入时长");
                return;
            }
            float parseFloat = Float.parseFloat(str);
            if (parseFloat <= 30.0f) {
                TransitionsPortraitPop.this.l.b = 1000.0f * parseFloat;
                TransitionsPortraitPop.this.l.notifyDataSetChanged();
                TransitionsPortraitPop.this.tvTime.setText(parseFloat + "秒");
                TransitionsPortraitPop.this.q.setrXtransitionsTime(TransitionsPortraitPop.this.l.b, true);
                s.i().F(TransitionsPortraitPop.this.q);
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                return;
            }
            glide.w_.a.m.b.f("最多输入30秒");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends RecyclerView.Adapter<b> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                q.a.a.c.c().l(new w0(((i) TransitionsPortraitPop.this.H.get(this.a)).a, TransitionsPortraitPop.J * 1000.0f * 1000.0f, 1));
                TransitionsPortraitPop.I = ((i) TransitionsPortraitPop.this.H.get(this.a)).a;
                h.this.notifyDataSetChanged();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends RecyclerView.ViewHolder {
            public TextView a;
            public ImageView b;
            public View c;

            public b(@NonNull h hVar, View view) {
                super(view);
                this.a = (TextView) view.findViewById(R.id.tv_green_live_bg_switch);
                this.b = (ImageView) view.findViewById(R.id.iv_green_live_bg_switch);
                this.c = view.findViewById(R.id.v_select);
            }
        }

        public h() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull b bVar, int i) {
            if (((i) TransitionsPortraitPop.this.H.get(i)).c != 0) {
                glide.g_.a.b.v(bVar.b).r(Integer.valueOf(((i) TransitionsPortraitPop.this.H.get(i)).c)).A0(bVar.b);
            } else {
                bVar.b.setImageResource(0);
            }
            bVar.a.setText(((i) TransitionsPortraitPop.this.H.get(i)).b);
            if (TransitionsPortraitPop.I.equals(((i) TransitionsPortraitPop.this.H.get(i)).a)) {
                bVar.c.setVisibility(0);
            } else {
                bVar.c.setVisibility(4);
            }
            bVar.b.setOnClickListener(new a(i));
        }

        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_green_live_bg_switch, viewGroup, false));
        }

        public int getItemCount() {
            return TransitionsPortraitPop.this.H.size();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i {
        public String a;
        public String b;
        public int c;

        public i(TransitionsPortraitPop transitionsPortraitPop, String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }
    }

    public TransitionsPortraitPop(Context context, ZbSettingConfig zbSettingConfig) {
        super(context);
        this.n = "no_animation";
        this.o = 300L;
        this.u = new ArrayList();
        this.v = new i(this, "", "无", 0);
        this.w = new i(this, "bgAnimation_alpha", "逐渐透明", R.drawable.bgswitch_alpha);
        this.x = new i(this, "bgAnimation_alpha_UpDown", "从上到下", R.drawable.bgswitch_alpha_updown);
        this.y = new i(this, "bgAnimation_alpha_DownUp", "从下到上", R.drawable.bgswitch_alpha_downup);
        this.z = new i(this, "bgAnimation_alpha_LeftRight", "从左到右", R.drawable.bgswitch_alpha_leftright);
        this.A = new i(this, "bgAnimation_alpha_RightLeft", "从右到左", R.drawable.bgswitch_alpha_rightleft);
        this.B = new i(this, "bgAnimation_bind_LeftRight", "百叶窗左右", R.drawable.bgswitch_bind_leftright);
        this.C = new i(this, "bgAnimation_bind_RightLeft", "百叶窗右左", R.drawable.bgswitch_bind_rightleft);
        this.D = new i(this, "bgAnimation_1", "缤纷圆形", R.drawable.bgswitch_1);
        this.E = new i(this, "bgAnimation_2", "方框转场", R.drawable.bgswitch_2);
        this.F = new i(this, "bgAnimation_3", "左下液体", R.drawable.bgswitch_3);
        this.G = new i(this, "bgAnimation_4", "右下液体", R.drawable.bgswitch_4);
        this.H = new ArrayList<>();
        this.k = context;
        this.r = zbSettingConfig;
        W(80);
        P(false);
        T(false);
        N(false);
        l().setFocusable(false);
        U(true);
        Q(context.getResources().getColor(2131099961));
        n0();
    }

    public void I() {
        super.I();
    }

    public void a0() {
        super.a0();
        if (!q.a.a.c.c().j(this)) {
            q.a.a.c.c().p(this);
        }
        this.ivDelayedShowVipTag.setVisibility(0);
        this.ivAlphaVipTag.setVisibility(0);
        if (glide.w_.a.b.b.s()) {
            return;
        }
        this.ivDelayedShowVipTag.setVisibility(0);
        if (glide.w_.a.b.b.o()) {
            return;
        }
        this.ivAlphaVipTag.setVisibility(0);
    }

    public View b() {
        View e2 = e(R.layout.pop_transitions_portrait);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
        q.a.a.c.c().r(this);
    }

    public void n0() {
        this.rvFenShen.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        FenShenRxSelAdapter fenShenRxSelAdapter = new FenShenRxSelAdapter(this.u);
        this.t = fenShenRxSelAdapter;
        fenShenRxSelAdapter.setOnItemClickListener(new a());
        this.rvFenShen.setAdapter(this.t);
        this.m = new ArrayList(Arrays.asList("use_all_transitions", "move_and_scale", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"));
        this.rvAnimation.setLayoutManager(new LinearLayoutManager(this.k, 0, false));
        TransitionsAdapter transitionsAdapter = new TransitionsAdapter(this.m, this.k);
        this.l = transitionsAdapter;
        transitionsAdapter.b = this.o;
        transitionsAdapter.a = this.n;
        transitionsAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        this.l.setOnItemChildClickListener(new b());
        this.rvAnimation.setAdapter(this.l);
        this.sbAlpha.setOnSeekBarChangeListener(new c());
        this.sbBgTime.setOnSeekBarChangeListener(new d());
        p0();
        this.p = new h();
        this.rvBgAnimation.setLayoutManager(new LinearLayoutManager(this.k, 0, false));
        this.rvBgAnimation.setAdapter(this.p);
    }

    public final void o0(BgBean bgBean) {
        FenShenEntity fenShenEntity;
        if (bgBean != null) {
            this.u.clear();
            this.u.addAll(glide.r_.a.n.g.g.c().g());
            this.t.c(null);
            if (!TextUtils.equals(bgBean.getFenShenDownloadJson(), bgBean.getFenShenJson()) && !TextUtils.isEmpty(bgBean.getFenShenDownloadJson()) && (fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(bgBean.getFenShenDownloadJson(), FenShenEntity.class)) != null && fenShenEntity.getId() != null && fenShenEntity.getFenShenType() == 8) {
                FenShenEntity i2 = glide.r_.a.n.g.g.c().i(fenShenEntity.getId().longValue());
                if (!(i2 != null && i2.getCreateTime() == fenShenEntity.getCreateTime())) {
                    this.u.add(0, fenShenEntity);
                }
            }
            if (!TextUtils.isEmpty(bgBean.getFenShenJson())) {
                FenShenEntity fenShenEntity2 = (FenShenEntity) glide.w_.a.m.f.c().fromJson(bgBean.getFenShenJson(), FenShenEntity.class);
                if (fenShenEntity2 != null && fenShenEntity2.getId() != null && fenShenEntity2.getFenShenType() == 8) {
                    FenShenEntity i3 = glide.r_.a.n.g.g.c().i(fenShenEntity2.getId().longValue());
                    if (!(i3 != null && i3.getCreateTime() == fenShenEntity2.getCreateTime())) {
                        this.u.add(0, fenShenEntity2);
                    }
                }
                if (fenShenEntity2 != null) {
                    this.t.c(fenShenEntity2);
                }
            }
            FenShenEntity fenShenEntity3 = new FenShenEntity();
            fenShenEntity3.setFenShenName(glide.r_.a.n.g.g.c().d());
            this.u.add(0, fenShenEntity3);
            this.t.notifyDataSetChanged();
            FenShenEntity b2 = this.t.b();
            if (b2 != null && b2.getId() != null) {
                this.tvAlpha.post(new e(b2));
            }
            if (bgBean.getRxAlpha() < 0) {
                this.sbAlpha.setProgress(0);
            } else {
                this.sbAlpha.setProgress(bgBean.getRxAlpha());
            }
            this.tvAlpha.setText(this.sbAlpha.getProgress() + "%");
            float rxDelayShowTime = ((float) bgBean.getRxDelayShowTime()) / 1000.0f;
            this.tvDelayedShowTime.setText(rxDelayShowTime + "秒");
            if (bgBean.getrXtransitionsSel().equals("no_animation")) {
                TransitionsAdapter transitionsAdapter = this.l;
                transitionsAdapter.a = "use_all_transitions";
                transitionsAdapter.b = this.r.getPortraitTransitionsTime();
                this.llRxAnimTime.setVisibility(8);
            } else {
                this.l.a = bgBean.getrXtransitionsSel();
                this.l.b = bgBean.getrXtransitionsTime();
                this.llRxAnimTime.setVisibility(0);
            }
            float f2 = ((float) bgBean.getrXtransitionsTime()) / 1000.0f;
            this.tvTime.setText(f2 + "秒");
            this.l.c = this.r.getSelPortraitTransitions();
            this.l.d = this.r.getPortraitTransitionsTime();
            this.l.notifyDataSetChanged();
            if (!this.l.a.equals("use_all_transitions") || this.l.c.equals("no_animation")) {
                return;
            }
            this.l.c.hashCode();
        }
    }

    @OnClick({R.id.tv_btn_close, R.id.tv_delayed_show_time_set, R.id.tv_anim_time_set, R.id.tv_skip_fen_shen_set})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_anim_time_set /* 2131364344 */:
                LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(i());
                locusSetTimeDialog.h(4);
                locusSetTimeDialog.g(new g());
                locusSetTimeDialog.show();
                float f2 = ((float) this.q.getrXtransitionsTime()) / 1000.0f;
                if (f2 < 1.0f) {
                    locusSetTimeDialog.m(String.valueOf(f2));
                } else {
                    locusSetTimeDialog.m(String.valueOf((int) f2));
                }
                locusSetTimeDialog.n("人像动画速度修改");
                locusSetTimeDialog.i("请输入人像动画速度时长");
                return;
            case R.id.tv_btn_close /* 2131364440 */:
                f();
                return;
            case R.id.tv_delayed_show_time_set /* 2131364691 */:
                if (!glide.w_.a.b.b.x()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.Z);
                    return;
                }
                LocusSetTimeDialog locusSetTimeDialog2 = new LocusSetTimeDialog(i());
                locusSetTimeDialog2.k(false);
                locusSetTimeDialog2.h(3);
                locusSetTimeDialog2.g(new f());
                locusSetTimeDialog2.show();
                float rxDelayShowTime = ((float) this.q.getRxDelayShowTime()) / 1000.0f;
                if (rxDelayShowTime < 1.0f) {
                    locusSetTimeDialog2.m(String.valueOf(rxDelayShowTime));
                } else {
                    locusSetTimeDialog2.m(String.valueOf((int) rxDelayShowTime));
                }
                locusSetTimeDialog2.n("人像延时出现时间修改");
                locusSetTimeDialog2.i("请输入人像延时出现时长");
                return;
            case R.id.tv_skip_fen_shen_set /* 2131365391 */:
                q.a.a.c.c().l(new y(13));
                return;
            default:
                return;
        }
    }

    public void onDismiss() {
        super.onDismiss();
        q.a.a.c.c().l(new w0(3));
    }

    public final void p0() {
        this.H.add(this.v);
        this.H.add(this.w);
        this.H.add(this.x);
        this.H.add(this.y);
        this.H.add(this.z);
        this.H.add(this.A);
        this.H.add(this.B);
        this.H.add(this.C);
        this.H.add(this.D);
        this.H.add(this.E);
        this.H.add(this.F);
        this.H.add(this.G);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void popEditFinish(p pVar) {
        if (pVar.a().equals("pop_edit_finish") || pVar.a().equals("pop_edit_sel_tire")) {
            f();
        }
    }

    public void q0(BgBean bgBean) {
        FenShenEntity fenShenEntity;
        List<FenShenEntity> g2 = glide.r_.a.n.g.g.c().g();
        ArrayList arrayList = new ArrayList();
        if (bgBean != null && !TextUtils.equals(bgBean.getFenShenDownloadJson(), bgBean.getFenShenJson()) && !TextUtils.isEmpty(bgBean.getFenShenDownloadJson()) && (fenShenEntity = (FenShenEntity) glide.w_.a.m.f.c().fromJson(bgBean.getFenShenDownloadJson(), FenShenEntity.class)) != null && fenShenEntity.getId() != null && fenShenEntity.getFenShenType() == 8) {
            FenShenEntity i2 = glide.r_.a.n.g.g.c().i(fenShenEntity.getId().longValue());
            if (!(i2 != null && i2.getCreateTime() == fenShenEntity.getCreateTime())) {
                arrayList.add(0, fenShenEntity);
            }
        }
        if (bgBean != null && !TextUtils.isEmpty(bgBean.getFenShenJson())) {
            FenShenEntity fenShenEntity2 = (FenShenEntity) glide.w_.a.m.f.c().fromJson(bgBean.getFenShenJson(), FenShenEntity.class);
            if (fenShenEntity2.getFenShenType() == 8) {
                FenShenEntity fenShenEntity3 = null;
                Iterator<FenShenEntity> it = g2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    FenShenEntity next = it.next();
                    if (next.getCreateTime() == next.getCreateTime() && next.getId().equals(fenShenEntity2.getId())) {
                        fenShenEntity3 = next;
                        break;
                    }
                }
                if (fenShenEntity3 == null) {
                    arrayList.add(0, fenShenEntity2);
                }
            }
        }
        arrayList.addAll(g2);
        r0('P' + glide.w_.a.m.f.a(arrayList));
    }

    public synchronized void r0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void s0(PendantView pendantView) {
        this.s = pendantView;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void t0(BgBean bgBean, ZbSettingConfig zbSettingConfig) {
        this.r = zbSettingConfig;
        this.q = bgBean;
        TransitionsAdapter transitionsAdapter = this.l;
        if (transitionsAdapter != null) {
            List data = transitionsAdapter.getData();
            if (data.contains("use_locus_anim")) {
                if (bgBean.getLocusAnimBeanList().size() < 2) {
                    data.remove("use_locus_anim");
                    this.l.notifyDataSetChanged();
                }
            } else if (bgBean.getLocusAnimBeanList().size() >= 2) {
                data.add(1, "use_locus_anim");
                this.l.notifyDataSetChanged();
            }
        }
        o0(bgBean);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
