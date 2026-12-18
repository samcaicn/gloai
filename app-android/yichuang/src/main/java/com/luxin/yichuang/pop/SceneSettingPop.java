package com.luxin.yichuang.pop;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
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
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.YunJinAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.i;
import glide.r_.a.d.p;
import glide.r_.a.d.y;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SceneSettingPop extends BasePopupWindow {

    @BindView(R.id.iv_play_end_vip_tag)
    public ImageView ivPlayEndVipTag;
    public BgBean k;
    public String l;

    @BindView(R.id.ll_bg_voice_num)
    public LinearLayout llBgVoiceNum;
    public final List<YunJinEntity> m;
    public final YunJinAdapter n;
    public int o;

    @BindView(R.id.rb_bg_play_end_loop)
    public RadioButton rbBgPlayEndLoop;

    @BindView(R.id.rb_bg_play_end_stop)
    public RadioButton rbBgPlayEndStop;

    @BindView(R.id.rb_close_kt)
    public RadioButton rbCloseKt;

    @BindView(R.id.rb_djw_tier_bottom)
    public RadioButton rbDjwTierBottom;

    @BindView(R.id.rb_djw_tier_top)
    public RadioButton rbDjwTierTop;

    @BindView(R.id.rb_intelligence_kt)
    public RadioButton rbIntelligenceKt;

    @BindView(R.id.rb_lanm_kt)
    public RadioButton rbLanmKt;

    @BindView(R.id.rb_lm_kt)
    public RadioButton rbLmKt;

    @BindView(R.id.rg_bg_play_end_xg)
    public RadioGroup rgBgPlayEndXg;

    @BindView(R.id.rg_djw_tier)
    public RadioGroup rgDjwTier;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;

    @BindView(R.id.rv_yun_jin)
    public RecyclerView rvYunJin;

    @BindView(R.id.seek_bar_bg_voice_num)
    public SeekBar seekBarBgVoiceNum;

    @BindView(R.id.switch_comparison_mode)
    public Switch switchComparisonMode;

    @BindView(R.id.switch_djw_frame)
    public Switch switchDjwFrame;

    @BindView(R.id.switch_hide_djw)
    public Switch switchHideDjw;

    @BindView(R.id.tv_bg_play_end_help)
    public TextView tvBgPlayEndHelp;

    @BindView(R.id.tv_bg_voice_num)
    public TextView tvBgVoiceNum;

    @BindView(R.id.tv_scene_name)
    public TextView tvSceneName;

    @BindView(R.id.tv_sel_kt_type)
    public TextView tvSelKtType;

    @BindView(R.id.tv_yun_jin_xg)
    public TextView tvYunJinXg;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            YunJinEntity yunJinEntity = (YunJinEntity) SceneSettingPop.this.n.getItem(i);
            if (yunJinEntity.getId() == null) {
                if (TextUtils.equals(v.e().f(), yunJinEntity.getYunJinName())) {
                    y yVar = new y(9);
                    yVar.m(null);
                    q.a.a.c.c().l(yVar);
                    if (SceneSettingPop.this.k != null) {
                        SceneSettingPop.this.k.setYunJinEntityJson("");
                        SceneSettingPop.this.tvYunJinXg.setText("不用运镜");
                        SceneSettingPop.this.tvYunJinXg.setTextColor(glide.w_.a.m.c.p(2131099969));
                        SceneSettingPop.this.n.c(null);
                        SceneSettingPop.this.n.notifyDataSetChanged();
                    }
                }
            } else {
                boolean z = true;
                if (!glide.w_.a.b.b.s() && (!TextUtils.equals(v.e().c(), yunJinEntity.getYunJinName()) || !glide.w_.a.b.b.f416f)) {
                    z = false;
                }
                if (z) {
                    if (SceneSettingPop.this.k != null) {
                        SceneSettingPop.this.k.setYunJinEntityJson(glide.w_.a.m.f.a(yunJinEntity));
                        SceneSettingPop.this.tvYunJinXg.setText(yunJinEntity.getYunJinName());
                        SceneSettingPop.this.tvYunJinXg.setTextColor(glide.w_.a.m.c.p(2131099838));
                        SceneSettingPop.this.n.c(yunJinEntity);
                        SceneSettingPop.this.n.notifyDataSetChanged();
                        y yVar2 = new y(9);
                        yVar2.m(yunJinEntity);
                        q.a.a.c.c().l(yVar2);
                    }
                } else {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.j0);
                    return;
                }
            }
            SceneSettingPop sceneSettingPop = SceneSettingPop.this;
            sceneSettingPop.k0(sceneSettingPop.k);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    SceneSettingPop.this.k.setDjwShowFrame(1);
                } else {
                    SceneSettingPop.this.k.setDjwShowFrame(0);
                }
                q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 3));
                SceneSettingPop sceneSettingPop = SceneSettingPop.this;
                sceneSettingPop.l0(sceneSettingPop.k);
            }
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
                    case R.id.rb_bg_play_end_loop /* 2131363695 */:
                        SceneSettingPop.this.k.setBgPlayEndEffect(0);
                        SceneSettingPop.this.rbBgPlayEndLoop.setTextColor(glide.w_.a.m.c.p(2131099969));
                        SceneSettingPop.this.rbBgPlayEndStop.setTextColor(glide.w_.a.m.c.p(2131099976));
                        q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 7));
                        break;
                    case R.id.rb_bg_play_end_stop /* 2131363696 */:
                        if (glide.w_.a.b.b.s()) {
                            SceneSettingPop.this.k.setBgPlayEndEffect(1);
                            SceneSettingPop.this.rbBgPlayEndLoop.setTextColor(glide.w_.a.m.c.p(2131099976));
                            SceneSettingPop.this.rbBgPlayEndStop.setTextColor(glide.w_.a.m.c.p(2131099969));
                            q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 8));
                            break;
                        } else {
                            SceneSettingPop.this.rgBgPlayEndXg.check(R.id.rb_bg_play_end_loop);
                            glide.r_.a.g.e.f(glide.r_.a.g.e.D);
                            break;
                        }
                }
                SceneSettingPop sceneSettingPop = SceneSettingPop.this;
                sceneSettingPop.l0(sceneSettingPop.k);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements RadioGroup.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_djw_tier_bottom /* 2131363712 */:
                        SceneSettingPop.this.k.setDjwTier(2);
                        SceneSettingPop.this.rbDjwTierTop.setTextColor(glide.w_.a.m.c.p(2131099976));
                        SceneSettingPop.this.rbDjwTierBottom.setTextColor(glide.w_.a.m.c.p(2131099969));
                        break;
                    case R.id.rb_djw_tier_top /* 2131363713 */:
                        SceneSettingPop.this.k.setDjwTier(1);
                        SceneSettingPop.this.rbDjwTierTop.setTextColor(glide.w_.a.m.c.p(2131099969));
                        SceneSettingPop.this.rbDjwTierBottom.setTextColor(glide.w_.a.m.c.p(2131099976));
                        break;
                }
                q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 4));
                SceneSettingPop sceneSettingPop = SceneSettingPop.this;
                sceneSettingPop.l0(sceneSettingPop.k);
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
                    SceneSettingPop.this.k.setComparisonIsOpen(1);
                } else {
                    SceneSettingPop.this.k.setComparisonIsOpen(0);
                }
                q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 5));
                SceneSettingPop sceneSettingPop = SceneSettingPop.this;
                sceneSettingPop.l0(sceneSettingPop.k);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SeekBar.OnSeekBarChangeListener {
        public f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                SceneSettingPop.this.tvBgVoiceNum.setText(i + "");
                SceneSettingPop.this.k.setBgVolume(i);
                q.a.a.c.c().l(new i(SceneSettingPop.this.k, 0));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar.isPressed()) {
                i iVar = new i(SceneSettingPop.this.k, 0);
                iVar.d(true);
                q.a.a.c.c().l(iVar);
                q.a.a.c.c().l("sel_pop_bgbean_refresh");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements RadioGroup.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            RadioButton radioButton = (RadioButton) radioGroup.findViewById(i);
            if (radioButton != null && radioButton.isPressed()) {
                boolean isChecked = radioButton.isChecked();
                SceneSettingPop.this.o = i;
                if (isChecked) {
                    switch (i) {
                        case R.id.rb_close_kt /* 2131363699 */:
                            SceneSettingPop.this.k.setKtMode(1);
                            SceneSettingPop.this.tvSelKtType.setText("实景");
                            break;
                        case R.id.rb_intelligence_kt /* 2131363729 */:
                            SceneSettingPop.this.k.setKtMode(3);
                            if (Build.VERSION.SDK_INT < 26) {
                                SceneSettingPop.this.rgKtSel.check(R.id.rb_lm_kt);
                            }
                            SceneSettingPop.this.tvSelKtType.setText("AI抠像");
                            break;
                        case R.id.rb_lanm_kt /* 2131363745 */:
                            SceneSettingPop.this.k.setKtMode(4);
                            SceneSettingPop.this.tvSelKtType.setText("蓝幕");
                            break;
                        case R.id.rb_lm_kt /* 2131363746 */:
                            SceneSettingPop.this.k.setKtMode(2);
                            SceneSettingPop.this.tvSelKtType.setText("绿幕");
                            break;
                    }
                    q.a.a.c.c().l(new glide.r_.a.d.h(SceneSettingPop.this.k, 1));
                    SceneSettingPop sceneSettingPop = SceneSettingPop.this;
                    sceneSettingPop.rgKtSel.check(sceneSettingPop.k.getZbTypeId());
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public final /* synthetic */ YunJinEntity a;

        public h(YunJinEntity yunJinEntity) {
            this.a = yunJinEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < SceneSettingPop.this.m.size(); i++) {
                YunJinEntity yunJinEntity = (YunJinEntity) SceneSettingPop.this.m.get(i);
                if (yunJinEntity.getId() != null && this.a.getId().equals(yunJinEntity.getId()) && this.a.getCreateTime() == yunJinEntity.getCreateTime()) {
                    glide.w_.a.m.a.b("aaae", "i:" + i);
                    SceneSettingPop.this.rvYunJin.scrollToPosition(i);
                    return;
                }
            }
        }
    }

    public SceneSettingPop(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
        this.rvYunJin.setLayoutManager(new LinearLayoutManager(i(), 0, false));
        YunJinAdapter yunJinAdapter = new YunJinAdapter(arrayList, R.layout.item_yun_jin2);
        this.n = yunJinAdapter;
        yunJinAdapter.setOnItemClickListener(new a());
        this.rvYunJin.setAdapter(yunJinAdapter);
        this.switchDjwFrame.setOnCheckedChangeListener(new b());
        this.rgBgPlayEndXg.setOnCheckedChangeListener(new c());
        this.rgDjwTier.setOnCheckedChangeListener(new d());
        this.switchComparisonMode.setOnCheckedChangeListener(new e());
        this.seekBarBgVoiceNum.setOnSeekBarChangeListener(new f());
        this.rgKtSel.setOnCheckedChangeListener(new g());
        this.ivPlayEndVipTag.setVisibility(0);
        if (glide.w_.a.b.b.s()) {
            return;
        }
        this.ivPlayEndVipTag.setVisibility(0);
    }

    public View b() {
        View e2 = e(R.layout.pop_scene_setting);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        if (!TextUtils.equals(this.l, glide.w_.a.m.f.a(this.k))) {
            s.i().F(this.k);
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
        super.f();
    }

    public void i0(BgBean bgBean) {
        this.l = glide.w_.a.m.f.a(bgBean);
        l0(bgBean);
        this.tvSceneName.setText("当前场景：" + bgBean.getBgName() + "  关联设置");
    }

    public synchronized void j0(String str) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.D(str);
        }
    }

    public void k0(BgBean bgBean) {
        YunJinEntity yunJinEntity;
        this.k = bgBean;
        List<YunJinEntity> i = v.e().i();
        ArrayList arrayList = new ArrayList();
        YunJinEntity yunJinEntity2 = null;
        if (!TextUtils.equals(bgBean.getYunJinEntityJson(), bgBean.getYunJinDownloadJson()) && !TextUtils.isEmpty(bgBean.getYunJinDownloadJson())) {
            YunJinEntity yunJinEntity3 = (YunJinEntity) glide.w_.a.m.f.c().fromJson(bgBean.getYunJinDownloadJson(), YunJinEntity.class);
            if (!(yunJinEntity3.getPx() <= v.e().a)) {
                Iterator<YunJinEntity> it = i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        yunJinEntity = null;
                        break;
                    }
                    yunJinEntity = it.next();
                    if (yunJinEntity.getCreateTime() == yunJinEntity3.getCreateTime() && yunJinEntity3.getId().equals(yunJinEntity.getId())) {
                        break;
                    }
                }
                if (yunJinEntity == null) {
                    arrayList.add(0, yunJinEntity3);
                }
            }
        }
        if (!TextUtils.isEmpty(bgBean.getYunJinEntityJson())) {
            YunJinEntity yunJinEntity4 = (YunJinEntity) glide.w_.a.m.f.c().fromJson(bgBean.getYunJinEntityJson(), YunJinEntity.class);
            if (!(yunJinEntity4.getPx() <= v.e().a)) {
                Iterator<YunJinEntity> it2 = i.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    YunJinEntity next = it2.next();
                    if (next.getCreateTime() == yunJinEntity4.getCreateTime() && yunJinEntity4.getId().equals(next.getId())) {
                        yunJinEntity2 = next;
                        break;
                    }
                }
                if (yunJinEntity2 == null) {
                    arrayList.add(0, yunJinEntity4);
                }
            }
        }
        arrayList.addAll(i);
        j0('N' + glide.w_.a.m.f.a(arrayList));
    }

    public void l0(BgBean bgBean) {
        YunJinEntity yunJinEntity;
        this.k = bgBean;
        this.tvBgVoiceNum.setText(this.k.getBgVolume() + "");
        this.seekBarBgVoiceNum.setProgress(this.k.getBgVolume());
        this.switchDjwFrame.setChecked(bgBean.getDjwShowFrame() == 1);
        if (bgBean.getDjwTier() == 0) {
            this.rgDjwTier.clearCheck();
            this.rbDjwTierTop.setTextColor(glide.w_.a.m.c.p(2131099976));
            this.rbDjwTierBottom.setTextColor(glide.w_.a.m.c.p(2131099976));
        } else if (bgBean.getDjwTier() == 1) {
            this.rgDjwTier.check(R.id.rb_djw_tier_top);
            this.rbDjwTierTop.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.rbDjwTierBottom.setTextColor(glide.w_.a.m.c.p(2131099976));
        } else if (bgBean.getDjwTier() == 2) {
            this.rgDjwTier.check(R.id.rb_djw_tier_bottom);
            this.rbDjwTierTop.setTextColor(glide.w_.a.m.c.p(2131099976));
            this.rbDjwTierBottom.setTextColor(glide.w_.a.m.c.p(2131099969));
        }
        if (this.k.getBgPlayEndEffect() == 0) {
            this.rgBgPlayEndXg.check(R.id.rb_bg_play_end_loop);
            this.rbBgPlayEndLoop.setTextColor(glide.w_.a.m.c.p(2131099969));
            this.rbBgPlayEndStop.setTextColor(glide.w_.a.m.c.p(2131099976));
        } else if (this.k.getBgPlayEndEffect() == 1) {
            this.rgBgPlayEndXg.check(R.id.rb_bg_play_end_stop);
            this.rbBgPlayEndLoop.setTextColor(glide.w_.a.m.c.p(2131099976));
            this.rbBgPlayEndStop.setTextColor(glide.w_.a.m.c.p(2131099969));
        }
        if (this.k.getBgType() == 1) {
            this.llBgVoiceNum.setVisibility(8);
            this.rgBgPlayEndXg.setVisibility(8);
            this.tvBgPlayEndHelp.setVisibility(8);
        } else if (this.k.getBgType() == 2) {
            this.llBgVoiceNum.setVisibility(0);
            this.rgBgPlayEndXg.setVisibility(0);
            this.tvBgPlayEndHelp.setVisibility(0);
        }
        this.switchComparisonMode.setChecked(bgBean.getComparisonIsOpen() == 1);
        this.rgKtSel.check(this.k.getZbTypeId());
        int ktMode = this.k.getKtMode();
        if (ktMode == 1) {
            this.tvSelKtType.setText("实景");
        } else if (ktMode == 2) {
            this.tvSelKtType.setText("绿幕");
        } else if (ktMode == 3) {
            this.tvSelKtType.setText("AI抠像");
        } else if (ktMode == 4) {
            this.tvSelKtType.setText("蓝幕");
        }
        this.m.clear();
        this.m.addAll(v.e().i());
        YunJinEntity yunJinEntity2 = null;
        this.n.c(null);
        this.tvYunJinXg.setText("不用运镜");
        this.tvYunJinXg.setTextColor(glide.w_.a.m.c.p(2131099969));
        if (!TextUtils.equals(this.k.getYunJinEntityJson(), this.k.getYunJinDownloadJson()) && !TextUtils.isEmpty(this.k.getYunJinDownloadJson())) {
            YunJinEntity yunJinEntity3 = (YunJinEntity) glide.w_.a.m.f.c().fromJson(this.k.getYunJinDownloadJson(), YunJinEntity.class);
            if (!(yunJinEntity3.getPx() <= v.e().a)) {
                Iterator<YunJinEntity> it = this.m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        yunJinEntity = null;
                        break;
                    }
                    yunJinEntity = it.next();
                    if (yunJinEntity.getCreateTime() == yunJinEntity3.getCreateTime() && yunJinEntity3.getId().equals(yunJinEntity.getId())) {
                        break;
                    }
                }
                if (yunJinEntity == null) {
                    this.m.add(0, yunJinEntity3);
                }
            }
        }
        if (!TextUtils.isEmpty(this.k.getYunJinEntityJson())) {
            YunJinEntity yunJinEntity4 = (YunJinEntity) glide.w_.a.m.f.c().fromJson(this.k.getYunJinEntityJson(), YunJinEntity.class);
            if (!(yunJinEntity4.getPx() <= v.e().a)) {
                Iterator<YunJinEntity> it2 = this.m.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    YunJinEntity next = it2.next();
                    if (next.getCreateTime() == yunJinEntity4.getCreateTime() && yunJinEntity4.getId().equals(next.getId())) {
                        yunJinEntity2 = next;
                        break;
                    }
                }
                if (yunJinEntity2 == null) {
                    this.m.add(0, yunJinEntity4);
                }
            }
            this.tvYunJinXg.setText(yunJinEntity4.getYunJinName());
            this.tvYunJinXg.setTextColor(glide.w_.a.m.c.p(2131099838));
            this.n.c(yunJinEntity4);
        }
        YunJinEntity yunJinEntity5 = new YunJinEntity();
        yunJinEntity5.setYunJinName(v.e().f());
        this.m.add(0, yunJinEntity5);
        this.n.notifyDataSetChanged();
        YunJinEntity b2 = this.n.b();
        if (b2 == null || b2.getId() == null) {
            return;
        }
        this.tvSceneName.post(new h(b2));
    }

    public void m0(ZbSettingConfig zbSettingConfig) {
        this.rgKtSel.setVisibility(8);
        if (zbSettingConfig == null || !zbSettingConfig.isOpenKtGlCj()) {
            return;
        }
        this.rgKtSel.setVisibility(0);
    }

    @OnClick({R.id.tv_back, R.id.tv_bg_play_end_help, R.id.rb_close_kt, R.id.rb_lm_kt, R.id.rb_lanm_kt, R.id.rb_intelligence_kt})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rb_close_kt /* 2131363699 */:
            case R.id.rb_intelligence_kt /* 2131363729 */:
            case R.id.rb_lanm_kt /* 2131363745 */:
            case R.id.rb_lm_kt /* 2131363746 */:
                if (this.o == view.getId()) {
                    this.o = 0;
                    return;
                }
                break;
        }
        switch (view.getId()) {
            case R.id.rb_close_kt /* 2131363699 */:
                if (this.rbCloseKt.isChecked()) {
                    this.k.setKtMode(0);
                    this.rgKtSel.check(this.k.getZbTypeId());
                    this.tvSelKtType.setText("未设置");
                    return;
                }
                return;
            case R.id.rb_intelligence_kt /* 2131363729 */:
                if (this.rbIntelligenceKt.isChecked()) {
                    this.k.setKtMode(0);
                    this.rgKtSel.check(this.k.getZbTypeId());
                    this.tvSelKtType.setText("未设置");
                    return;
                }
                return;
            case R.id.rb_lanm_kt /* 2131363745 */:
                if (this.rbLanmKt.isChecked()) {
                    this.k.setKtMode(0);
                    this.rgKtSel.check(this.k.getZbTypeId());
                    this.tvSelKtType.setText("未设置");
                    return;
                }
                return;
            case R.id.rb_lm_kt /* 2131363746 */:
                if (this.rbLmKt.isChecked()) {
                    this.k.setKtMode(0);
                    this.rgKtSel.check(this.k.getZbTypeId());
                    this.tvSelKtType.setText("未设置");
                    return;
                }
                return;
            case R.id.tv_back /* 2131364350 */:
                f();
                return;
            case R.id.tv_bg_play_end_help /* 2131364381 */:
                TipPop tipPop = new TipPop(i());
                tipPop.q0("使用说明");
                tipPop.l0("背景素材 一般默认循环播放。“播完停止” 适用于背景的画面不是固定镜头的素材。\n\n抖音上很多7秒左右的移动镜头的精美素材，适合用“播完停止”不会因循环播放导致画面跳动，画面更真实。\n\n如果选择 \"播完停止\"，建议将当前背景声音设置为0，即为关掉背景音，否则声音也突然停止，会有一些奇怪。");
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.a0();
                return;
            default:
                return;
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
