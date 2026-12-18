package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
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
import com.luxin.yichuang.adapter.ControllerVoiceAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.d.w;
import glide.r_.a.p.d0;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatVoiceView extends FrameLayout {
    public ControllerVoiceAdapter a;
    public final List<PendantTierBean> b;
    public e c;
    public int d;

    @BindView(R.id.ll_ios_hide)
    public LinearLayout llIosHide;

    @BindView(R.id.recycler_View)
    public RecyclerView rvVoice;

    @BindView(R.id.switch_voice)
    public Switch switchVoice;

    @BindView(R.id.tv_all_voice_num)
    public TextView tvAllVoiceNum;

    @BindView(R.id.tv_ios_hide)
    public TextView tvIosHide;

    @BindView(R.id.tv_voice_all)
    public TextView tvVoiceAll;

    @BindView(R.id.view_ios_hide)
    public View viewIosHide;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ControllerVoiceAdapter.b {

        /* renamed from: com.luxin.yichuang.view.controller.FloatVoiceView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0134a implements Runnable {
            public RunnableC0134a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatVoiceView.this.e(620);
            }
        }

        public a() {
        }

        @Override // com.luxin.yichuang.adapter.ControllerVoiceAdapter.b
        public void a(boolean z, String str, PendantCustomEntity pendantCustomEntity) {
            if (TextUtils.equals("背景", str)) {
                FloatVoiceView.this.e(110);
                return;
            }
            if (TextUtils.equals("音效", str)) {
                return;
            }
            if (TextUtils.equals("前景", str)) {
                FloatVoiceView.this.e(225);
                return;
            }
            FloatVoiceView.this.f(6 + glide.a(pendantCustomEntity));
            FloatVoiceView.this.rvVoice.postDelayed(new RunnableC0134a(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatVoiceView.this.e(618);
            }
        }

        /* renamed from: com.luxin.yichuang.view.controller.FloatVoiceView$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0135b implements Runnable {
            public RunnableC0135b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatVoiceView.this.e(619);
            }
        }

        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            String tierName = ((PendantTierBean) FloatVoiceView.this.a.getItem(i)).getTierName();
            PendantCustomEntity usePendantCustomEntity = ((PendantTierBean) FloatVoiceView.this.a.getItem(i)).getUsePendantCustomEntity();
            int id = view.getId();
            if (id == 2131362295) {
                if (TextUtils.equals("背景", tierName)) {
                    FloatVoiceView.this.e(220);
                    return;
                }
                if (TextUtils.equals("音效", tierName)) {
                    FloatVoiceView.this.e(230);
                    return;
                }
                if (TextUtils.equals("前景", tierName)) {
                    FloatVoiceView.this.e(223);
                    return;
                }
                FloatVoiceView.this.f(6 + glide.a(usePendantCustomEntity));
                FloatVoiceView.this.rvVoice.postDelayed(new a(), 120L);
                return;
            }
            if (id != 2131362298) {
                return;
            }
            if (TextUtils.equals("背景", tierName)) {
                FloatVoiceView.this.e(221);
                return;
            }
            if (TextUtils.equals("音效", tierName)) {
                FloatVoiceView.this.e(231);
                return;
            }
            if (TextUtils.equals("前景", tierName)) {
                FloatVoiceView.this.e(224);
                return;
            }
            FloatVoiceView.this.f(6 + glide.a(usePendantCustomEntity));
            FloatVoiceView.this.rvVoice.postDelayed(new RunnableC0135b(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    FloatVoiceView.this.e(349);
                } else {
                    FloatVoiceView.this.e(350);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<PendantTierBean>> {
        public d(FloatVoiceView floatVoiceView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void onClose();
    }

    public FloatVoiceView(@NonNull Context context) {
        this(context, null);
    }

    public final void d() {
        ButterKnife.bind(LayoutInflater.from(getContext()).inflate(R.layout.float_voice_view, (ViewGroup) this, true));
        this.rvVoice.setLayoutManager(new LinearLayoutManager(getContext()));
        this.rvVoice.setItemAnimator((RecyclerView.ItemAnimator) null);
        ControllerVoiceAdapter controllerVoiceAdapter = new ControllerVoiceAdapter(this.b);
        this.a = controllerVoiceAdapter;
        controllerVoiceAdapter.e(new a());
        this.a.addChildClickViewIds(new int[]{R.id.fl_voice_add, R.id.fl_voice_sub});
        this.a.setOnItemChildClickListener(new b());
        this.rvVoice.setAdapter(this.a);
        this.switchVoice.setOnCheckedChangeListener(new c());
    }

    public final void e(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void f(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.tv_close_pmd, R.id.fl_all_voice_add, R.id.fl_all_voice_sub})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        switch (view.getId()) {
            case R.id.fl_all_voice_add /* 2131362142 */:
                int i = this.d;
                if (i == 100) {
                    return;
                }
                if (i <= 10) {
                    this.d = i + 1;
                } else {
                    this.d = i + 10;
                }
                if (this.d > 100) {
                    this.d = 100;
                }
                f('Y' + String.valueOf(this.d));
                return;
            case R.id.fl_all_voice_sub /* 2131362143 */:
                int i2 = this.d;
                if (i2 == 0) {
                    return;
                }
                if (i2 <= 10) {
                    this.d = i2 - 1;
                } else {
                    this.d = i2 - 10;
                }
                if (this.d < 0) {
                    this.d = 0;
                }
                f('Y' + String.valueOf(this.d));
                return;
            case R.id.tv_close_pmd /* 2131364621 */:
                e eVar = this.c;
                if (eVar != null) {
                    eVar.onClose();
                    return;
                }
                return;
            default:
                return;
        }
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
        if (d2 == 8 && !TextUtils.isEmpty(c2)) {
            List<PendantTierBean> list = (List) glide.c().fromJson(c2, new d(this).getType());
            if (list == null || list.size() == 0) {
                return;
            }
            this.b.clear();
            StringBuilder sb = new StringBuilder();
            for (PendantTierBean pendantTierBean : list) {
                if (!TextUtils.equals(pendantTierBean.getTierName(), "P") && (usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity()) != null && usePendantCustomEntity.getIsVideo() && usePendantCustomEntity.isSel()) {
                    this.b.add(pendantTierBean);
                }
                sb.append(pendantTierBean.getTierName());
            }
            if (!n.W().n0()) {
                PendantTierBean pendantTierBean2 = new PendantTierBean();
                pendantTierBean2.setTierName("音效");
                this.b.add(pendantTierBean2);
            }
            PendantTierBean pendantTierBean3 = new PendantTierBean();
            pendantTierBean3.setTierName("背景");
            this.b.add(pendantTierBean3);
            Collections.reverse(this.b);
            sb.reverse();
            d0.a = sb.toString();
            glide.w_.a.m.a.b("aaat", "遥控器TierUtils.selBgTierRelation:" + d0.a);
            this.a.notifyDataSetChanged();
        }
        if (wVar.d() == 18 && !TextUtils.isEmpty(c2)) {
            String[] split = c2.split("_");
            if (split.length >= 2) {
                String str = split[0];
                String str2 = split[1];
                str.hashCode();
                if (str.equals("1")) {
                    this.a.h(str2);
                }
            }
        }
        if (wVar.d() == 30 && !TextUtils.isEmpty(c2)) {
            this.tvAllVoiceNum.setText(c2);
            this.d = Integer.parseInt(c2);
        }
        if (a2 == 222) {
            this.a.f(wVar.b());
            return;
        }
        if (a2 == 226) {
            this.a.d(wVar.b());
            return;
        }
        if (a2 == 302) {
            this.a.c("背景音开");
            return;
        }
        if (a2 == 303) {
            this.a.c("背景音关");
            return;
        }
        if (a2 == 323) {
            this.a.g("前景音开");
            return;
        }
        if (a2 == 324) {
            this.a.g("前景音关");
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

    public void setOnCloseCallback(e eVar) {
        this.c = eVar;
    }

    public FloatVoiceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatVoiceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new ArrayList();
        d();
    }
}
