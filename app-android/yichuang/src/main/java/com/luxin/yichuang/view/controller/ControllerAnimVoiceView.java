package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ControllerAnimGlobalEditAdapter;
import com.luxin.yichuang.adapter.ControllerAnimHomeCourseEditAdapter;
import com.luxin.yichuang.adapter.ControllerAnimHomeCourseZbAdapter;
import com.luxin.yichuang.adapter.ControllerVoiceAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.d.w;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerAnimVoiceView extends LinearLayout {
    public final ControllerAnimHomeCourseZbAdapter a;
    public final ControllerAnimHomeCourseEditAdapter b;
    public final ControllerAnimGlobalEditAdapter c;
    public final ControllerVoiceAdapter d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final List<PendantTierBean> f204f;
    public final List<PendantTierBean> g;
    public final List<PendantTierBean> h;
    public int i;

    @BindView(R.id.ll_anim)
    public LinearLayout llAnim;

    @BindView(R.id.ll_ios_hide)
    public LinearLayout llIosHide;

    @BindView(R.id.ll_voice)
    public LinearLayout llVoice;

    @BindView(R.id.rv_mode_edit)
    public RecyclerView rvModeEdit;

    @BindView(R.id.rv_mode_global)
    public RecyclerView rvModeGlobal;

    @BindView(R.id.rv_mode_zb)
    public RecyclerView rvModeZb;

    @BindView(R.id.rv_voice)
    public RecyclerView rvVoice;

    @BindView(R.id.switch_anim)
    public Switch switchAnim;

    @BindView(R.id.switch_voice)
    public Switch switchVoice;

    @BindView(R.id.tv_all_voice_num)
    public TextView tvAllVoiceNum;

    @BindView(R.id.tv_anim_global)
    public TextView tvAnimGlobal;

    @BindView(R.id.tv_anim_home_course)
    public TextView tvAnimHomeCourse;

    @BindView(R.id.tv_change_bg)
    public TextView tvChangeBg;

    @BindView(R.id.tv_ios_hide)
    public TextView tvIosHide;

    @BindView(R.id.tv_mode_edit)
    public TextView tvModeEdit;

    @BindView(R.id.tv_mode_tip)
    public TextView tvModeTip;

    @BindView(R.id.tv_mode_zb)
    public TextView tvModeZb;

    @BindView(R.id.tv_pendant_adjust)
    public TextView tvPendantAdjust;

    @BindView(R.id.tv_voice)
    public TextView tvVoice;

    @BindView(R.id.tv_voice_all)
    public TextView tvVoiceAll;

    @BindView(R.id.view_ios_hide)
    public View viewIosHide;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            switch (view.getId()) {
                case R.id.tv_skip_location /* 2131365393 */:
                    ControllerAnimVoiceView.this.d(214);
                    return;
                case R.id.tv_skip_location_2 /* 2131365394 */:
                    ControllerAnimVoiceView.this.d(314);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ControllerVoiceAdapter.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerAnimVoiceView.this.d(620);
            }
        }

        public b() {
        }

        @Override // com.luxin.yichuang.adapter.ControllerVoiceAdapter.b
        public void a(boolean z, String str, PendantCustomEntity pendantCustomEntity) {
            if (TextUtils.equals("背景", str)) {
                ControllerAnimVoiceView.this.d(110);
                return;
            }
            if (TextUtils.equals("音效", str)) {
                return;
            }
            if (TextUtils.equals("前景", str)) {
                ControllerAnimVoiceView.this.d(225);
                return;
            }
            ControllerAnimVoiceView.this.e(6 + glide.w_.a.m.f.a(pendantCustomEntity));
            ControllerAnimVoiceView.this.rvVoice.postDelayed(new a(), 120L);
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
                ControllerAnimVoiceView.this.d(618);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerAnimVoiceView.this.d(619);
            }
        }

        public c() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            String tierName = ((PendantTierBean) ControllerAnimVoiceView.this.d.getItem(i)).getTierName();
            PendantCustomEntity usePendantCustomEntity = ((PendantTierBean) ControllerAnimVoiceView.this.d.getItem(i)).getUsePendantCustomEntity();
            int id = view.getId();
            if (id == 2131362295) {
                if (TextUtils.equals("背景", tierName)) {
                    ControllerAnimVoiceView.this.d(220);
                    return;
                }
                if (TextUtils.equals("音效", tierName)) {
                    ControllerAnimVoiceView.this.d(230);
                    return;
                }
                if (TextUtils.equals("前景", tierName)) {
                    ControllerAnimVoiceView.this.d(223);
                    return;
                }
                ControllerAnimVoiceView.this.e(6 + glide.w_.a.m.f.a(usePendantCustomEntity));
                ControllerAnimVoiceView.this.rvVoice.postDelayed(new a(), 120L);
                return;
            }
            if (id != 2131362298) {
                return;
            }
            if (TextUtils.equals("背景", tierName)) {
                ControllerAnimVoiceView.this.d(221);
                return;
            }
            if (TextUtils.equals("音效", tierName)) {
                ControllerAnimVoiceView.this.d(231);
                return;
            }
            if (TextUtils.equals("前景", tierName)) {
                ControllerAnimVoiceView.this.d(224);
                return;
            }
            ControllerAnimVoiceView.this.e(6 + glide.w_.a.m.f.a(usePendantCustomEntity));
            ControllerAnimVoiceView.this.rvVoice.postDelayed(new b(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ View a;

        public d(View view) {
            this.a = view;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                e0.a(this.a.getContext(), 90);
                ControllerAnimVoiceView.this.d(238);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements CompoundButton.OnCheckedChangeListener {
        public e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    ControllerAnimVoiceView.this.d(349);
                } else {
                    ControllerAnimVoiceView.this.d(350);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<PendantTierBean>> {
        public f(ControllerAnimVoiceView controllerAnimVoiceView) {
        }
    }

    public ControllerAnimVoiceView(Context context) {
        this(context, null);
    }

    public final void d(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void e(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.tv_anim_home_course, R.id.tv_anim_global, R.id.tv_voice, R.id.tv_mode_zb, R.id.tv_mode_edit, R.id.tv_change_bg, R.id.tv_pendant_adjust, R.id.fl_all_voice_add, R.id.fl_all_voice_sub})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_all_voice_add /* 2131362142 */:
                int i = this.i;
                if (i == 100) {
                    return;
                }
                if (i <= 10) {
                    this.i = i + 1;
                } else {
                    this.i = i + 10;
                }
                if (this.i > 100) {
                    this.i = 100;
                }
                e('Y' + String.valueOf(this.i));
                return;
            case R.id.fl_all_voice_sub /* 2131362143 */:
                int i2 = this.i;
                if (i2 == 0) {
                    return;
                }
                if (i2 <= 10) {
                    this.i = i2 - 1;
                } else {
                    this.i = i2 - 10;
                }
                if (this.i < 0) {
                    this.i = 0;
                }
                e('Y' + String.valueOf(this.i));
                return;
            case R.id.tv_anim_global /* 2131364333 */:
                this.tvModeTip.setText("当前选择了编辑模式，修改动画效果会直接保存生效，适合直播前编辑场景组时使用。");
                this.tvAnimHomeCourse.setBackgroundResource(0);
                this.tvAnimGlobal.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg2);
                this.tvVoice.setBackgroundResource(0);
                this.tvModeZb.setVisibility(8);
                this.tvModeEdit.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.llAnim.setVisibility(0);
                this.llVoice.setVisibility(8);
                this.rvModeZb.setVisibility(8);
                this.rvModeEdit.setVisibility(8);
                this.rvModeGlobal.setVisibility(0);
                return;
            case R.id.tv_anim_home_course /* 2131364334 */:
                this.tvAnimHomeCourse.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg2);
                this.tvAnimGlobal.setBackgroundResource(0);
                this.tvVoice.setBackgroundResource(0);
                this.tvModeZb.setVisibility(0);
                this.llAnim.setVisibility(0);
                this.llVoice.setVisibility(8);
                if (this.e == 2131365045) {
                    this.tvModeZb.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                    this.tvModeEdit.setBackgroundResource(0);
                    this.rvModeZb.setVisibility(0);
                    this.rvModeEdit.setVisibility(8);
                    this.rvModeGlobal.setVisibility(8);
                    this.tvModeTip.setText("当前选择了直播模式，修改动画效果仅临时生效，不会保存，适合直播中临时更换动画使用。");
                }
                if (this.e == 2131365043) {
                    this.tvModeZb.setBackgroundResource(0);
                    this.tvModeEdit.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                    this.rvModeZb.setVisibility(8);
                    this.rvModeEdit.setVisibility(0);
                    this.rvModeGlobal.setVisibility(8);
                    return;
                }
                return;
            case R.id.tv_change_bg /* 2131364584 */:
                n.W().V0("换场景");
                return;
            case R.id.tv_mode_edit /* 2131365043 */:
                if (this.rvModeGlobal.getVisibility() == 0) {
                    return;
                }
                this.tvModeTip.setText("当前选择了编辑模式，修改动画效果会直接保存生效，适合直播前编辑场景组时使用。");
                this.e = R.id.tv_mode_edit;
                this.tvModeZb.setBackgroundResource(0);
                this.tvModeEdit.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.rvModeZb.setVisibility(8);
                this.rvModeEdit.setVisibility(0);
                this.rvModeGlobal.setVisibility(8);
                return;
            case R.id.tv_mode_zb /* 2131365045 */:
                this.tvModeTip.setText("当前选择了直播模式，修改动画效果仅临时生效，不会保存，适合直播中临时更换动画使用。");
                this.e = R.id.tv_mode_zb;
                this.tvModeZb.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
                this.tvModeEdit.setBackgroundResource(0);
                this.rvModeZb.setVisibility(0);
                this.rvModeEdit.setVisibility(8);
                this.rvModeGlobal.setVisibility(8);
                return;
            case R.id.tv_pendant_adjust /* 2131365139 */:
                n.W().V0("场景\n调整");
                return;
            case R.id.tv_voice /* 2131365631 */:
                this.tvAnimHomeCourse.setBackgroundResource(0);
                this.tvAnimGlobal.setBackgroundResource(0);
                this.tvVoice.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg2);
                this.llAnim.setVisibility(8);
                this.llVoice.setVisibility(0);
                return;
            default:
                return;
        }
    }

    public void setBgSaveLocationType(int i) {
        this.a.h(i);
    }

    public void setIsIos(boolean z) {
        this.llIosHide.setVisibility(0);
        this.viewIosHide.setVisibility(0);
        this.tvIosHide.setVisibility(0);
        if (z) {
            this.llIosHide.setVisibility(8);
            this.viewIosHide.setVisibility(8);
            this.tvIosHide.setVisibility(8);
        }
    }

    public void setLiveCmdEvent(w wVar) {
        PendantCustomEntity usePendantCustomEntity;
        String c2 = wVar.c();
        int d2 = wVar.d();
        int a2 = wVar.a();
        if (wVar.d() == 30 && !TextUtils.isEmpty(c2)) {
            this.tvAllVoiceNum.setText(c2);
            this.i = Integer.parseInt(c2);
        }
        if (d2 == 15 && !TextUtils.isEmpty(c2)) {
            BgBean bgBean = (BgBean) glide.w_.a.m.f.c().fromJson(c2, BgBean.class);
            bgBean.getSelTier();
            List<String> d3 = d0.d(bgBean.isYanBo() ? bgBean.getLocusBgTier() : "P");
            ArrayList arrayList = new ArrayList(bgBean.getLocusAnimBeanList());
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (String str : d3) {
                for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                    if (TextUtils.equals("A", str) && TextUtils.equals("A", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList2.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                    if (TextUtils.equals("B", str) && TextUtils.equals("B", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList3.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                    if (TextUtils.equals("C", str) && TextUtils.equals("C", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList4.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                    if (TextUtils.equals("U", str) && TextUtils.equals("U", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList5.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                    if (TextUtils.equals("V", str) && TextUtils.equals("V", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList6.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                    if (TextUtils.equals("W", str) && TextUtils.equals("W", relevancePendantBean.getTier()) && relevancePendantBean.isSel()) {
                        arrayList7.addAll(relevancePendantBean.getLocusAnimBeanList());
                    }
                }
            }
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListP:.size()" + arrayList.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListA:.size()" + arrayList2.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListB:.size()" + arrayList3.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListC:.size()" + arrayList4.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListU:.size()" + arrayList5.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListV:.size()" + arrayList6.size());
            glide.w_.a.m.a.b("aatt", "locusAnimBeanListW:.size()" + arrayList7.size());
            boolean z = arrayList.size() >= 2;
            boolean z2 = arrayList2.size() >= 2;
            boolean z3 = arrayList3.size() >= 2;
            boolean z4 = arrayList4.size() >= 2;
            boolean z5 = z;
            boolean z6 = z2;
            boolean z7 = z3;
            boolean z8 = z4;
            boolean z9 = arrayList5.size() >= 2;
            boolean z10 = arrayList6.size() >= 2;
            boolean z11 = arrayList7.size() >= 2;
            this.a.i(z5, z6, z7, z8, z9, z10, z11);
            this.b.g(z5, z6, z7, z8, z9, z10, z11);
            return;
        }
        if (d2 == 8 && !TextUtils.isEmpty(c2)) {
            List<PendantTierBean> list = (List) glide.w_.a.m.f.c().fromJson(c2, new f(this).getType());
            if (list == null || list.size() == 0) {
                return;
            }
            this.h.clear();
            StringBuilder sb = new StringBuilder();
            for (PendantTierBean pendantTierBean : list) {
                if (!TextUtils.equals(pendantTierBean.getTierName(), "P") && (usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity()) != null && usePendantCustomEntity.getIsVideo() && usePendantCustomEntity.isSel()) {
                    this.h.add(pendantTierBean);
                }
                sb.append(pendantTierBean.getTierName());
            }
            if (!n.W().n0()) {
                PendantTierBean pendantTierBean2 = new PendantTierBean();
                pendantTierBean2.setTierName("音效");
                this.h.add(pendantTierBean2);
            }
            PendantTierBean pendantTierBean3 = new PendantTierBean();
            pendantTierBean3.setTierName("背景");
            this.h.add(pendantTierBean3);
            Collections.reverse(this.h);
            sb.reverse();
            d0.a = sb.toString();
            glide.w_.a.m.a.b("aaat", "遥控器TierUtils.selBgTierRelation:" + d0.a);
            this.d.notifyDataSetChanged();
            this.f204f.clear();
            this.f204f.addAll(list);
            this.a.notifyDataSetChanged();
            this.g.clear();
            this.g.addAll(list);
            this.b.notifyDataSetChanged();
        }
        if (wVar.d() == 18 && !TextUtils.isEmpty(c2)) {
            String[] split = c2.split("_");
            if (split.length >= 2) {
                String str2 = split[0];
                String str3 = split[1];
                str2.hashCode();
                if (str2.equals("1")) {
                    this.d.h(str3);
                }
            }
        }
        if (d2 == 14 && !TextUtils.isEmpty(c2)) {
            String[] split2 = c2.split("-");
            if (split2.length >= 2) {
                String str4 = split2[0];
                String str5 = split2[1];
                glide.w_.a.m.a.b("aaac", "portraitAnimGlobal:" + str4);
                glide.w_.a.m.a.b("aaac", "pendantAnimGlobal:" + str5);
                this.b.e(str4, str5);
                this.c.e(str4, str5);
            }
        }
        if (a2 == 222) {
            this.d.f(wVar.b());
            return;
        }
        if (a2 == 226) {
            this.d.d(wVar.b());
            return;
        }
        if (a2 == 239) {
            glide.w_.a.m.a.b("aaac", "ANIM_SWITCH_ON");
            this.a.g(false);
            this.b.f(false);
            this.c.f(false);
            this.switchAnim.setChecked(false);
            return;
        }
        if (a2 == 240) {
            glide.w_.a.m.a.b("aaac", "ANIM_SWITCH_OFF");
            this.a.g(true);
            this.b.f(true);
            this.c.f(true);
            this.switchAnim.setChecked(true);
            return;
        }
        if (a2 == 302) {
            this.d.c("背景音开");
            return;
        }
        if (a2 == 303) {
            this.d.c("背景音关");
            return;
        }
        if (a2 == 323) {
            this.d.g("前景音开");
            return;
        }
        if (a2 == 324) {
            this.d.g("前景音关");
            return;
        }
        if (a2 != 349) {
            if (a2 != 350) {
                return;
            }
            this.tvVoiceAll.setText("声音总开关【已关】");
            this.switchVoice.setChecked(false);
        } else {
            this.tvVoiceAll.setText("声音总开关【已开】");
            this.switchVoice.setChecked(true);
        }
    }

    public ControllerAnimVoiceView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerAnimVoiceView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.f204f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.g = arrayList2;
        this.h = new ArrayList();
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_controller_anim_voice, (ViewGroup) this, true);
        ButterKnife.bind(this, inflate);
        this.e = R.id.tv_mode_zb;
        this.tvAnimHomeCourse.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg2);
        this.tvAnimGlobal.setBackgroundResource(0);
        this.tvVoice.setBackgroundResource(0);
        this.llAnim.setVisibility(0);
        this.llVoice.setVisibility(8);
        this.tvModeZb.setBackgroundResource(R.drawable.shape_anim_voice_sel_bg);
        this.tvModeEdit.setBackgroundResource(0);
        this.rvModeZb.setVisibility(0);
        this.rvModeEdit.setVisibility(8);
        this.rvModeGlobal.setVisibility(8);
        this.rvModeZb.setLayoutManager(new LinearLayoutManager(getContext()));
        ControllerAnimHomeCourseZbAdapter controllerAnimHomeCourseZbAdapter = new ControllerAnimHomeCourseZbAdapter(arrayList);
        this.a = controllerAnimHomeCourseZbAdapter;
        this.rvModeZb.setAdapter(controllerAnimHomeCourseZbAdapter);
        this.rvModeEdit.setLayoutManager(new LinearLayoutManager(getContext()));
        ControllerAnimHomeCourseEditAdapter controllerAnimHomeCourseEditAdapter = new ControllerAnimHomeCourseEditAdapter(arrayList2);
        this.b = controllerAnimHomeCourseEditAdapter;
        controllerAnimHomeCourseEditAdapter.addChildClickViewIds(new int[]{R.id.tv_skip_location, R.id.tv_skip_location_2});
        controllerAnimHomeCourseEditAdapter.setOnItemChildClickListener(new a());
        this.rvModeEdit.setAdapter(controllerAnimHomeCourseEditAdapter);
        String[] strArr = {"人像全局动画", "挂件全局动画"};
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            PendantTierBean pendantTierBean = new PendantTierBean();
            pendantTierBean.setTierName(strArr[i2]);
            arrayList3.add(pendantTierBean);
        }
        this.rvModeGlobal.setLayoutManager(new LinearLayoutManager(getContext()));
        ControllerAnimGlobalEditAdapter controllerAnimGlobalEditAdapter = new ControllerAnimGlobalEditAdapter(arrayList3);
        this.c = controllerAnimGlobalEditAdapter;
        this.rvModeGlobal.setAdapter(controllerAnimGlobalEditAdapter);
        this.rvVoice.setLayoutManager(new LinearLayoutManager(getContext()));
        this.rvVoice.setItemAnimator((RecyclerView.ItemAnimator) null);
        ControllerVoiceAdapter controllerVoiceAdapter = new ControllerVoiceAdapter(this.h);
        this.d = controllerVoiceAdapter;
        controllerVoiceAdapter.e(new b());
        controllerVoiceAdapter.addChildClickViewIds(new int[]{R.id.fl_voice_add, R.id.fl_voice_sub});
        controllerVoiceAdapter.setOnItemChildClickListener(new c());
        this.rvVoice.setAdapter(controllerVoiceAdapter);
        this.switchAnim.setOnCheckedChangeListener(new d(inflate));
        this.switchVoice.setOnCheckedChangeListener(new e());
    }
}
