package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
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
import com.luxin.yichuang.adapter.MarqueeColorAdapter;
import com.luxin.yichuang.adapter.MarqueeTemplateAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PmdPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener, CompoundButton.OnCheckedChangeListener {
    public final Context k;
    public List<MarqueeTemplateBean> l;

    @BindView(R.id.ll_marquee_setting_container)
    public LinearLayout llMarqueeSettingContainer;

    @BindView(R.id.ll_marquee_template_container)
    public LinearLayout llMarqueeTemplateContainer;

    @BindView(R.id.ll_speed)
    public LinearLayout llSpeed;

    @BindView(R.id.ll_zb_setting_marquee)
    public LinearLayout llZbSettingMarquee;
    public MarqueeTemplateBean m;
    public MarqueeTemplateAdapter n;
    public final MarqueeColorAdapter o;
    public final MarqueeColorAdapter p;
    public final List<String> q;
    public TipPop r;

    @BindView(R.id.rg_zm_type)
    public RadioGroup rgZmType;

    @BindView(R.id.rv_bg_color)
    public RecyclerView rvBgColor;

    @BindView(R.id.rv_marquee_template)
    public RecyclerView rvMarqueeTemplate;

    @BindView(R.id.rv_text_color)
    public RecyclerView rvTextColor;
    public ZbSettingConfig s;

    @BindView(R.id.seek_bar_bg_alpha)
    public SeekBar seekBarBgAlpha;

    @BindView(R.id.seek_bar_text_size)
    public SeekBar seekBarTextSize;

    @BindView(R.id.seek_bar_text_speed)
    public SeekBar seekBarTextSpeed;

    @BindView(R.id.switch_bg_alpha)
    public Switch switchBgAlpha;

    @BindView(R.id.switch_marquee)
    public Switch switchMarquee;
    public h t;

    @BindView(R.id.tv_bg_alpha_num)
    public TextView tvBgAlphaNum;

    @BindView(R.id.tv_open_or_close)
    public TextView tvOpenOrClose;

    @BindView(R.id.tv_text_size_num)
    public TextView tvTextSizeNum;

    @BindView(R.id.tv_text_speed_num)
    public TextView tvTextSpeedNum;

    @BindView(R.id.tv_zm_name)
    public TextView tvZmName;
    public int u;
    public String v;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.A()) {
                PmdPop.this.C0();
                return;
            }
            if (PmdPop.this.s.isMarqueeBgAlpha()) {
                glide.w_.a.m.b.f("请先关闭背景透明");
                return;
            }
            PmdPop.this.p.a = i;
            PmdPop.this.p.notifyDataSetChanged();
            PmdPop.this.s.setMarqueeBgColor((String) PmdPop.this.p.getItem(i));
            if (PmdPop.this.m != null) {
                PmdPop.this.m.setMarqueeBgColor((String) PmdPop.this.p.getItem(i));
            }
            PmdPop.this.A0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.d {
        public b() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.A()) {
                PmdPop.this.C0();
                return;
            }
            PmdPop.this.o.a = i;
            PmdPop.this.o.notifyDataSetChanged();
            PmdPop.this.s.setMarqueeTextColor((String) PmdPop.this.o.getItem(i));
            if (PmdPop.this.m != null) {
                PmdPop.this.m.setMarqueeTextColor((String) PmdPop.this.o.getItem(i));
            }
            PmdPop.this.A0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements RadioGroup.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_zm_fixed /* 2131363780 */:
                        PmdPop.this.s.setFixed(true);
                        if (PmdPop.this.m != null) {
                            PmdPop.this.m.setFixed(true);
                        }
                        PmdPop.this.llSpeed.setVisibility(8);
                        break;
                    case R.id.rb_zm_rolling /* 2131363781 */:
                        PmdPop.this.s.setFixed(false);
                        if (PmdPop.this.m != null) {
                            PmdPop.this.m.setFixed(false);
                        }
                        PmdPop.this.llSpeed.setVisibility(0);
                        break;
                }
                PmdPop.this.A0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<MarqueeTemplateBean>> {
        public d(PmdPop pmdPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ int b;

            public a(InputMarqueeDialog inputMarqueeDialog, int i) {
                this.a = inputMarqueeDialog;
                this.b = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TextUtils.isEmpty(this.a.a())) {
                    glide.w_.a.m.b.f("模板名字不能为空");
                    return;
                }
                if (this.a.a().length() > 15) {
                    glide.w_.a.m.b.f("模板名字不能超过15个字");
                    return;
                }
                if (this.a.a().equals(((MarqueeTemplateBean) PmdPop.this.l.get(this.b)).getTemplateName())) {
                    this.a.dismiss();
                    return;
                }
                if (PmdPop.this.s0(this.a.a())) {
                    glide.w_.a.m.b.f("该模板名称已存在");
                    return;
                }
                ((MarqueeTemplateBean) PmdPop.this.l.get(this.b)).setTemplateName(this.a.a());
                PmdPop.this.n.notifyItemChanged(this.b);
                this.a.dismiss();
                glide.w_.a.m.b.f("改名成功");
                PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
                PmdPop.this.A0();
                PmdPop.this.u0();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements glide.w_.a.i.b.a {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                boolean isSel = ((MarqueeTemplateBean) PmdPop.this.l.get(this.a)).isSel();
                PmdPop.this.l.remove(this.a);
                if (isSel) {
                    ((MarqueeTemplateBean) PmdPop.this.l.get(0)).setSel(true);
                    PmdPop pmdPop = PmdPop.this;
                    pmdPop.z0((MarqueeTemplateBean) pmdPop.l.get(0));
                }
                PmdPop.this.n.notifyDataSetChanged();
                glide.w_.a.m.b.f("模板删除成功");
                PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
                PmdPop.this.A0();
                PmdPop.this.u0();
                PmdPop.this.r.f();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                PmdPop.this.r.f();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements glide.w_.a.i.b.a {
            public final /* synthetic */ int a;

            public c(int i) {
                this.a = i;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                boolean isSel = ((MarqueeTemplateBean) PmdPop.this.l.get(this.a)).isSel();
                PmdPop.this.l.remove(this.a);
                if (isSel) {
                    ((MarqueeTemplateBean) PmdPop.this.l.get(0)).setSel(true);
                    PmdPop pmdPop = PmdPop.this;
                    pmdPop.z0((MarqueeTemplateBean) pmdPop.l.get(0));
                }
                PmdPop.this.n.notifyDataSetChanged();
                glide.w_.a.m.b.f("模板删除成功");
                PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
                PmdPop.this.A0();
                PmdPop.this.u0();
                PmdPop.this.r.f();
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
                PmdPop.this.r.f();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class d implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ int b;

            public d(InputMarqueeDialog inputMarqueeDialog, int i) {
                this.a = inputMarqueeDialog;
                this.b = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("内容不能为空");
                    return;
                }
                List<String> marqueeTextList = ((MarqueeTemplateBean) PmdPop.this.l.get(this.b)).getMarqueeTextList();
                marqueeTextList.add(a);
                RecyclerView viewByPosition = PmdPop.this.n.getViewByPosition(this.b, R.id.rv_template);
                viewByPosition.getAdapter().notifyDataSetChanged();
                viewByPosition.smoothScrollToPosition(marqueeTextList.size() - 1);
                glide.w_.a.m.b.f("内容添加成功");
                this.a.dismiss();
                PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
                if (((MarqueeTemplateBean) PmdPop.this.l.get(this.b)).isSel()) {
                    PmdPop.this.A0();
                }
            }
        }

        public e() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.A()) {
                PmdPop.this.C0();
                return;
            }
            switch (view.getId()) {
                case R.id.iv_sel /* 2131362719 */:
                case R.id.tv_template_name /* 2131365464 */:
                    for (int i2 = 0; i2 < PmdPop.this.l.size(); i2++) {
                        if (((MarqueeTemplateBean) PmdPop.this.l.get(i2)).isSel()) {
                            if (i2 == i) {
                                return;
                            } else {
                                ((MarqueeTemplateBean) PmdPop.this.l.get(i2)).setSel(false);
                            }
                        }
                    }
                    ((MarqueeTemplateBean) PmdPop.this.l.get(i)).setSel(true);
                    PmdPop pmdPop = PmdPop.this;
                    pmdPop.z0((MarqueeTemplateBean) pmdPop.l.get(i));
                    PmdPop.this.n.notifyDataSetChanged();
                    PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
                    PmdPop.this.u0();
                    PmdPop.this.A0();
                    return;
                case R.id.tv_btn_add_content /* 2131364408 */:
                    if (((MarqueeTemplateBean) PmdPop.this.l.get(i)).getMarqueeTextList().size() >= 7) {
                        glide.w_.a.m.b.f("一个模板最多添加7条内容");
                        return;
                    }
                    InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(PmdPop.this.k);
                    inputMarqueeDialog.h(new d(inputMarqueeDialog, i));
                    inputMarqueeDialog.show();
                    inputMarqueeDialog.s("添加滚动字幕内容");
                    return;
                case R.id.tv_btn_delete /* 2131364450 */:
                    if (PmdPop.this.l.size() <= 1) {
                        glide.w_.a.m.b.f("请至少保留一个模板");
                        return;
                    }
                    if (PmdPop.this.r == null) {
                        PmdPop.this.r = new TipPop(PmdPop.this.k);
                        PmdPop.this.r.l0("您是否要删除这条滚动字幕模板呢?");
                        PmdPop.this.r.p0(new b(i));
                        PmdPop.this.r.a0();
                        return;
                    }
                    if (PmdPop.this.r.o()) {
                        return;
                    }
                    PmdPop.this.r.l0("您是否要删除这条滚动字幕模板呢?");
                    PmdPop.this.r.p0(new c(i));
                    PmdPop.this.r.a0();
                    return;
                case R.id.tv_btn_marquee_setting /* 2131364480 */:
                    if (glide.w_.a.b.b.A()) {
                        PmdPop.this.B0(true);
                        return;
                    } else {
                        PmdPop.this.C0();
                        return;
                    }
                case R.id.tv_btn_rename /* 2131364521 */:
                    InputMarqueeDialog inputMarqueeDialog2 = new InputMarqueeDialog(PmdPop.this.k);
                    inputMarqueeDialog2.h(new a(inputMarqueeDialog2, i));
                    inputMarqueeDialog2.show();
                    inputMarqueeDialog2.m(((MarqueeTemplateBean) PmdPop.this.l.get(i)).getTemplateName());
                    inputMarqueeDialog2.s("改名字");
                    inputMarqueeDialog2.k("请输入字幕名称");
                    inputMarqueeDialog2.j();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements MarqueeTemplateAdapter.c {
        public f() {
        }

        @Override // com.luxin.yichuang.adapter.MarqueeTemplateAdapter.c
        public void a() {
            PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
            PmdPop.this.A0();
            PmdPop.this.u0();
        }

        @Override // com.luxin.yichuang.adapter.MarqueeTemplateAdapter.c
        public void b() {
            PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
            PmdPop.this.A0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PmdPop pmdPop = PmdPop.this;
            if (pmdPop.llSpeed == null) {
                return;
            }
            if (pmdPop.m != null) {
                PmdPop.this.m.setFixed(PmdPop.this.s.isFixed());
                PmdPop.this.m.setMarqueeTextColor(PmdPop.this.s.getMarqueeTextColor());
                PmdPop.this.m.setMarqueeTextSizeNum(PmdPop.this.s.getMarqueeTextSizeNum());
                PmdPop.this.m.setTextSpeedNum(PmdPop.this.s.getTextSpeedNum());
                PmdPop.this.m.setMarqueeBgAlpha(PmdPop.this.s.isMarqueeBgAlpha());
                PmdPop.this.m.setMarqueeBgColor(PmdPop.this.s.getMarqueeBgColor());
                PmdPop.this.m.setMarqueeBgAlphaNum(PmdPop.this.s.getMarqueeBgAlphaNum());
            }
            PmdPop.this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(PmdPop.this.l), true);
            PmdPop pmdPop2 = PmdPop.this;
            pmdPop2.y0(pmdPop2.s);
            PmdPop.this.A0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void a();

        void b();
    }

    public PmdPop(Context context) {
        super(context);
        this.u = 0;
        this.v = "滚动字幕" + this.u;
        this.k = context;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
        ArrayList arrayList = new ArrayList();
        this.q = arrayList;
        arrayList.add("#36A0FD");
        arrayList.add("#FFFFFF");
        arrayList.add("#6D787C");
        arrayList.add("#000000");
        arrayList.add("#FBE33E");
        arrayList.add("#F73D71");
        arrayList.add("#A385F7");
        arrayList.add("#14FAF3");
        arrayList.add("#FCBB9E");
        arrayList.add("#5CE699");
        arrayList.add("#3575FF");
        arrayList.add("#78E00A");
        arrayList.add("#EDA2E3");
        arrayList.add("#F8F1BB");
        arrayList.add("#FFF37D");
        arrayList.add("#FFB717");
        arrayList.add("#A0682D");
        arrayList.add("#FFD4E5");
        arrayList.add("#FEA0B8");
        arrayList.add("#FF5593");
        arrayList.add("#FC03FF");
        arrayList.add("#FE2373");
        arrayList.add("#851D42");
        arrayList.add("#E3DDFF");
        arrayList.add("#BDBCFE");
        arrayList.add("#8375FF");
        arrayList.add("#3A3090");
        arrayList.add("#AED7F5");
        arrayList.add("#83BBF8");
        arrayList.add("#3C93F2");
        arrayList.add("#0071FE");
        arrayList.add("#0022FF");
        arrayList.add("#B8E5EB");
        arrayList.add("#8AE3EB");
        arrayList.add("#56F1E1");
        arrayList.add("#00C6E1");
        arrayList.add("#00647C");
        arrayList.add("#CEEFE6");
        arrayList.add("#AFF3C2");
        arrayList.add("#5EEEA6");
        arrayList.add("#03E26B");
        arrayList.add("#05FF46");
        arrayList.add("#187E35");
        arrayList.add("#E6E6C0");
        arrayList.add("#BBC73D");
        arrayList.add("#7D9420");
        arrayList.add("#345230");
        arrayList.add("#D5CAC8");
        arrayList.add("#A39A95");
        arrayList.add("#76685D");
        arrayList.add("#594B42");
        arrayList.add("#EFD2CC");
        arrayList.add("#D37971");
        arrayList.add("#A74D59");
        arrayList.add("#F0C195");
        arrayList.add("#DC9875");
        arrayList.add("#BB7D56");
        arrayList.add("#E9D8A4");
        arrayList.add("#EDC65D");
        arrayList.add("#C9AF62");
        arrayList.add("#6FBEC2");
        this.rvBgColor.setLayoutManager(new LinearLayoutManager(context, 0, false));
        MarqueeColorAdapter marqueeColorAdapter = new MarqueeColorAdapter(arrayList);
        this.p = marqueeColorAdapter;
        marqueeColorAdapter.setOnItemClickListener(new a());
        this.rvBgColor.setAdapter(marqueeColorAdapter);
        this.rvTextColor.setLayoutManager(new LinearLayoutManager(context, 0, false));
        MarqueeColorAdapter marqueeColorAdapter2 = new MarqueeColorAdapter(arrayList);
        this.o = marqueeColorAdapter2;
        marqueeColorAdapter2.setOnItemClickListener(new b());
        this.rvTextColor.setAdapter(marqueeColorAdapter2);
        this.switchMarquee.setOnCheckedChangeListener(this);
        this.switchBgAlpha.setOnCheckedChangeListener(this);
        this.seekBarTextSize.setOnSeekBarChangeListener(this);
        this.seekBarTextSpeed.setOnSeekBarChangeListener(this);
        this.seekBarBgAlpha.setOnSeekBarChangeListener(this);
        r0();
        this.rgZmType.setOnCheckedChangeListener(new c());
    }

    public final void A0() {
        h hVar = this.t;
        if (hVar != null) {
            hVar.a();
        }
    }

    public void B0(boolean z) {
        if (z) {
            this.llMarqueeTemplateContainer.setVisibility(8);
            this.llMarqueeSettingContainer.setVisibility(0);
        } else {
            this.llMarqueeTemplateContainer.setVisibility(0);
            this.llMarqueeSettingContainer.setVisibility(8);
        }
    }

    public void C0() {
        glide.r_.a.g.e.l();
    }

    public void D0(String str) {
        for (int i = 0; i < this.l.size(); i++) {
            if (this.l.get(i).getTemplateName().equals(str)) {
                this.l.get(i).setSel(true);
                z0(this.l.get(i));
            } else {
                this.l.get(i).setSel(false);
            }
        }
        this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(this.l), true);
        this.n.notifyDataSetChanged();
        A0();
        u0();
    }

    public View b() {
        View e2 = e(R.layout.pop_pmd);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        List<MarqueeTemplateBean> list;
        super.f();
        ZbSettingConfig zbSettingConfig = this.s;
        if (zbSettingConfig == null || (list = this.l) == null) {
            return;
        }
        zbSettingConfig.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(list), true);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            int id = compoundButton.getId();
            if (id == 2131364167) {
                this.s.setMarqueeBgAlpha(z);
                MarqueeTemplateBean marqueeTemplateBean = this.m;
                if (marqueeTemplateBean != null) {
                    marqueeTemplateBean.setMarqueeBgAlpha(z);
                }
                A0();
                return;
            }
            if (id != 2131364187) {
                return;
            }
            if (glide.w_.a.b.b.A()) {
                this.s.setMarqueeIsOpen(z);
                v0(this.s.isMarqueeIsOpen() ? 252 : 253);
                A0();
            } else {
                this.switchMarquee.setChecked(this.s.isMarqueeIsOpen());
                C0();
            }
            this.tvOpenOrClose.setText("关");
            if (this.s.isMarqueeIsOpen()) {
                this.tvOpenOrClose.setText("开");
            }
        }
    }

    @OnClick({R.id.tv_close, R.id.tv_setting_close, R.id.ll_btn_add_marquee_template, R.id.ll_marquee_init, R.id.tv_help, R.id.tv_init})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_btn_add_marquee_template /* 2131362989 */:
                if (!glide.w_.a.b.b.A()) {
                    C0();
                    return;
                }
                MarqueeTemplateBean marqueeTemplateBean = new MarqueeTemplateBean();
                marqueeTemplateBean.setSel(false);
                this.u = this.l.size();
                q0();
                marqueeTemplateBean.setTemplateName(this.v);
                ArrayList arrayList = new ArrayList();
                arrayList.add("点我修改内容");
                arrayList.add("长按拖动排序");
                marqueeTemplateBean.setMarqueeTextList(arrayList);
                marqueeTemplateBean.setFixed(false);
                marqueeTemplateBean.setMarqueeTextColor(this.s.getMarqueeTextColor());
                marqueeTemplateBean.setMarqueeTextSizeNum(this.s.getMarqueeTextSizeNum());
                marqueeTemplateBean.setTextSpeedNum(this.s.getTextSpeedNum());
                marqueeTemplateBean.setMarqueeBgAlpha(this.s.isMarqueeBgAlpha());
                marqueeTemplateBean.setMarqueeBgColor(this.s.getMarqueeBgColor());
                marqueeTemplateBean.setMarqueeBgAlphaNum(this.s.getMarqueeBgAlphaNum());
                this.l.add(marqueeTemplateBean);
                this.n.notifyDataSetChanged();
                glide.w_.a.m.b.f("模板添加成功!");
                this.rvMarqueeTemplate.smoothScrollToPosition(this.l.size() - 1);
                this.s.setMarqueeTemplateContentJson(glide.w_.a.m.f.a(this.l), true);
                u0();
                return;
            case R.id.ll_marquee_init /* 2131363231 */:
                this.s.initSettingMarquee("");
                this.llSpeed.setVisibility(0);
                this.rgZmType.check(R.id.rb_zm_rolling);
                this.llSpeed.post(new g());
                return;
            case R.id.tv_close /* 2131364615 */:
                f();
                return;
            case R.id.tv_help /* 2131364870 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.g);
                return;
            case R.id.tv_init /* 2131364894 */:
                h hVar = this.t;
                if (hVar != null) {
                    hVar.b();
                    return;
                }
                return;
            case R.id.tv_setting_close /* 2131365354 */:
                B0(false);
                return;
            default:
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.isPressed()) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_bg_alpha /* 2131364094 */:
                    if (this.s.isMarqueeBgAlpha()) {
                        glide.w_.a.m.b.f("请先关闭背景透明");
                        this.seekBarBgAlpha.setProgress(this.s.getMarqueeBgAlphaNum() - 50);
                        return;
                    }
                    if (!glide.w_.a.b.b.A()) {
                        glide.r_.a.g.e.l();
                        this.seekBarBgAlpha.setProgress(this.s.getMarqueeBgAlphaNum() - 50);
                        return;
                    }
                    this.switchBgAlpha.setChecked(false);
                    this.s.setMarqueeBgAlpha(false);
                    int i2 = i + 50;
                    this.tvBgAlphaNum.setText(i2 + "");
                    this.s.setMarqueeBgAlphaNum(i2);
                    MarqueeTemplateBean marqueeTemplateBean = this.m;
                    if (marqueeTemplateBean != null) {
                        marqueeTemplateBean.setMarqueeBgAlphaNum(i2);
                    }
                    A0();
                    return;
                case R.id.seek_bar_text_size /* 2131364104 */:
                    if (!glide.w_.a.b.b.A()) {
                        glide.r_.a.g.e.l();
                        this.seekBarBgAlpha.setProgress(this.s.getMarqueeTextSizeNum() - 14);
                        return;
                    }
                    int i3 = i + 14;
                    this.tvTextSizeNum.setText(i3 + "");
                    this.s.setMarqueeTextSizeNum(i3);
                    MarqueeTemplateBean marqueeTemplateBean2 = this.m;
                    if (marqueeTemplateBean2 != null) {
                        marqueeTemplateBean2.setMarqueeTextSizeNum(i3);
                    }
                    A0();
                    return;
                case R.id.seek_bar_text_speed /* 2131364105 */:
                    if (!glide.w_.a.b.b.A()) {
                        glide.r_.a.g.e.l();
                        this.seekBarBgAlpha.setProgress(this.s.getTextSpeedNum() - 30);
                        return;
                    }
                    int i4 = i + 30;
                    this.tvTextSpeedNum.setText(i4 + "");
                    this.s.setTextSpeedNum(i4);
                    MarqueeTemplateBean marqueeTemplateBean3 = this.m;
                    if (marqueeTemplateBean3 != null) {
                        marqueeTemplateBean3.setTextSpeedNum(i4);
                    }
                    A0();
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public final void q0() {
        String str = "滚动字幕" + this.u;
        this.v = str;
        if (s0(str)) {
            this.u++;
            q0();
        }
    }

    public final void r0() {
        this.l = new ArrayList();
        this.n = new MarqueeTemplateAdapter(this.l, this.k);
        this.rvMarqueeTemplate.setLayoutManager(new LinearLayoutManager(CommonApp.e()));
        this.rvMarqueeTemplate.setItemViewCacheSize(200);
        this.rvMarqueeTemplate.setHasFixedSize(true);
        this.rvMarqueeTemplate.setNestedScrollingEnabled(false);
        this.rvMarqueeTemplate.setAdapter(this.n);
        this.n.addChildClickViewIds(new int[]{R.id.tv_btn_marquee_setting, R.id.tv_btn_rename, R.id.tv_btn_delete, R.id.tv_btn_add_content, R.id.iv_sel, R.id.tv_template_name});
        this.n.setOnItemChildClickListener(new e());
        this.n.b(new f());
    }

    public final boolean s0(String str) {
        Iterator<MarqueeTemplateBean> it = this.l.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getTemplateName())) {
                return true;
            }
        }
        return false;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void t0() {
        List list;
        String marqueeTemplateContentJson = this.s.getMarqueeTemplateContentJson();
        if (TextUtils.isEmpty(marqueeTemplateContentJson) || (list = (List) glide.w_.a.m.f.c().fromJson(marqueeTemplateContentJson, new d(this).getType())) == null || list.size() <= 0) {
            return;
        }
        this.l.clear();
        this.l.addAll(list);
        this.n.notifyDataSetChanged();
        for (MarqueeTemplateBean marqueeTemplateBean : this.l) {
            if (marqueeTemplateBean.getMarqueeTextSizeNum() == -1) {
                marqueeTemplateBean.setFixed(this.s.isFixed());
                marqueeTemplateBean.setMarqueeTextColor(this.s.getMarqueeTextColor());
                marqueeTemplateBean.setMarqueeTextSizeNum(this.s.getMarqueeTextSizeNum());
                marqueeTemplateBean.setTextSpeedNum(this.s.getTextSpeedNum());
                marqueeTemplateBean.setMarqueeBgAlpha(this.s.isMarqueeBgAlpha());
                marqueeTemplateBean.setMarqueeBgColor(this.s.getMarqueeBgColor());
                marqueeTemplateBean.setMarqueeBgAlphaNum(this.s.getMarqueeBgAlphaNum());
            }
            if (marqueeTemplateBean.isSel()) {
                z0(marqueeTemplateBean);
            }
        }
    }

    public void u0() {
        ControllerService s = MyApp.q().s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            w0('t' + this.s.getMarqueeTemplateContentJson());
        }
    }

    public synchronized void v0(int i) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.C(i);
        }
    }

    public synchronized void w0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }

    public void x0(h hVar) {
        this.t = hVar;
    }

    public void y0(ZbSettingConfig zbSettingConfig) {
        this.s = zbSettingConfig;
        this.switchMarquee.setChecked(zbSettingConfig.isMarqueeIsOpen());
        this.tvOpenOrClose.setText("关");
        if (zbSettingConfig.isMarqueeIsOpen()) {
            this.tvOpenOrClose.setText("开");
        }
        this.switchBgAlpha.setChecked(zbSettingConfig.isMarqueeBgAlpha());
        this.tvTextSizeNum.setText(zbSettingConfig.getMarqueeTextSizeNum() + "");
        this.seekBarTextSize.setProgress(zbSettingConfig.getMarqueeTextSizeNum() + (-14));
        this.tvTextSpeedNum.setText(zbSettingConfig.getTextSpeedNum() + "");
        this.seekBarTextSpeed.setProgress(zbSettingConfig.getTextSpeedNum() + (-30));
        this.tvBgAlphaNum.setText(zbSettingConfig.getMarqueeBgAlphaNum() + "");
        this.seekBarBgAlpha.setProgress(zbSettingConfig.getMarqueeBgAlphaNum() + (-50));
        t0();
        for (int i = 0; i < this.q.size(); i++) {
            if (this.q.get(i).equals(zbSettingConfig.getMarqueeTextColor())) {
                this.o.a = i;
            }
        }
        this.o.notifyDataSetChanged();
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            if (this.q.get(i2).equals(zbSettingConfig.getMarqueeBgColor())) {
                this.p.a = i2;
            }
        }
        this.p.notifyDataSetChanged();
    }

    public final void z0(MarqueeTemplateBean marqueeTemplateBean) {
        this.m = marqueeTemplateBean;
        this.tvZmName.setText("名称：" + this.m.getTemplateName());
        this.s.setFixed(marqueeTemplateBean.isFixed());
        this.s.setMarqueeTextColor(marqueeTemplateBean.getMarqueeTextColor());
        this.s.setMarqueeTextSizeNum(marqueeTemplateBean.getMarqueeTextSizeNum());
        this.s.setTextSpeedNum(marqueeTemplateBean.getTextSpeedNum());
        this.s.setMarqueeBgAlpha(marqueeTemplateBean.isMarqueeBgAlpha());
        this.s.setMarqueeBgColor(marqueeTemplateBean.getMarqueeBgColor());
        this.s.setMarqueeBgAlphaNum(marqueeTemplateBean.getMarqueeBgAlphaNum());
        this.llSpeed.setVisibility(0);
        this.rgZmType.check(R.id.rb_zm_rolling);
        if (marqueeTemplateBean.isFixed()) {
            this.rgZmType.check(R.id.rb_zm_fixed);
            this.llSpeed.setVisibility(8);
        }
    }
}
