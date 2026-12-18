package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import com.luxin.yichuang.adapter.TransitionsAdapter;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.view.PendantView;
import glide.r_.a.d.p;
import glide.r_.a.d.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierTieZhiSettingPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener {

    @BindView(R.id.fl_kt_type)
    public FrameLayout flKtType;

    @BindView(R.id.fl_loop_type)
    public FrameLayout flLoopType;

    @BindView(R.id.fl_play_type)
    public FrameLayout flPlayType;

    @BindView(R.id.fl_voice_set)
    public FrameLayout flVoiceSet;
    public PendantCustomEntity k;
    public PendantView l;

    @BindView(R.id.ll_gj_anim_time)
    public LinearLayout llGjAnimTime;

    @BindView(R.id.ll_kt_jr)
    public LinearLayout llKtJr;

    @BindView(R.id.ll_kt_strength)
    public LinearLayout llKtStrength;

    @BindView(R.id.ll_lm_latitude)
    public LinearLayout llLmLatitude;

    @BindView(R.id.ll_setting)
    public LinearLayout llSetting;

    @BindView(R.id.ll_video_setting)
    public LinearLayout llVideoSetting;
    public Context m;
    public TransitionsAdapter n;

    @BindView(R.id.rv_pendant_animation)
    public RecyclerView rvPendantAnimation;

    @BindView(R.id.sb_alpha)
    public SeekBar sbAlpha;

    @BindView(R.id.sb_time)
    public SeekBar sbTime;

    @BindView(R.id.seek_bar_kt_strength)
    public SeekBar seekBarKtStrength;

    @BindView(R.id.seek_bar_lm_latitude)
    public SeekBar seekBarLmLatitude;

    @BindView(R.id.seek_bar_pendant_voice)
    public SeekBar seekBarPendantVoice;

    @BindView(R.id.switch_kt_reinforce)
    public Switch switchKtReinforce;

    @BindView(R.id.switch_pendant_voice)
    public Switch switchPendantVoice;

    @BindView(R.id.tv_alpha)
    public TextView tvAlpha;

    @BindView(R.id.tv_delayed_show_time)
    public TextView tvDelayedShowTime;

    @BindView(R.id.tv_effect_hide)
    public TextView tvEffectHide;

    @BindView(R.id.tv_effect_looper)
    public TextView tvEffectLooper;

    @BindView(R.id.tv_effect_stop)
    public TextView tvEffectStop;

    @BindView(R.id.tv_kou_blue)
    public TextView tvKouBlue;

    @BindView(R.id.tv_kou_green)
    public TextView tvKouGreen;

    @BindView(R.id.tv_kou_no)
    public TextView tvKouNo;

    @BindView(R.id.tv_kt_sc_tz)
    public TextView tvKtScTz;

    @BindView(R.id.tv_kt_strength_num)
    public TextView tvKtStrengthNum;

    @BindView(R.id.tv_lm_latitude)
    public TextView tvLmLatitude;

    @BindView(R.id.tv_pendant_voice)
    public TextView tvPendantVoice;

    @BindView(R.id.tv_play_auto)
    public TextView tvPlayAuto;

    @BindView(R.id.tv_play_no_auto)
    public TextView tvPlayNoAuto;

    @BindView(R.id.tv_tier_pendant_info)
    public TextView tvTierPendantInfo;

    @BindView(2131365518)
    public TextView tvTime;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    new KtReinforcePop(TierTieZhiSettingPop.this.i()).a0();
                }
                if (TierTieZhiSettingPop.this.k != null) {
                    TierTieZhiSettingPop.this.k.setMaxYz(z ? 170 : 210);
                    if (TierTieZhiSettingPop.this.l != null) {
                        TierTieZhiSettingPop.this.l.z(TierTieZhiSettingPop.this.k);
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed() && TierTieZhiSettingPop.this.k != null) {
                TierTieZhiSettingPop.this.k.setIsOpenVoice(z);
                if (TierTieZhiSettingPop.this.l != null) {
                    TierTieZhiSettingPop.this.l.D(TierTieZhiSettingPop.this.k);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public c() {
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
            TierTieZhiSettingPop.this.tvTime.setText(parseFloat + "秒");
            TierTieZhiSettingPop.this.n.b = (long) (parseFloat * 1000.0f);
            TierTieZhiSettingPop.this.n.notifyDataSetChanged();
            if (TierTieZhiSettingPop.this.k != null) {
                TierTieZhiSettingPop.this.k.setTransitionsTime(TierTieZhiSettingPop.this.n.b);
                if (TierTieZhiSettingPop.this.l != null) {
                    TierTieZhiSettingPop.this.l.l(TierTieZhiSettingPop.this.l.H(TierTieZhiSettingPop.this.k));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public d() {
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
            TierTieZhiSettingPop.this.tvDelayedShowTime.setText(parseFloat + "秒");
            if (TierTieZhiSettingPop.this.k != null) {
                TierTieZhiSettingPop.this.k.setDelayShowTime(parseFloat * 1000.0f);
                if (TierTieZhiSettingPop.this.l != null) {
                    TierTieZhiSettingPop.this.l.l(TierTieZhiSettingPop.this.l.H(TierTieZhiSettingPop.this.k));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ List a;

        public e(List list) {
            this.a = list;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TierTieZhiSettingPop.this.n.a = (String) this.a.get(i);
            if (TierTieZhiSettingPop.this.k != null) {
                if (((String) this.a.get(i)).equals("use_all_transitions")) {
                    TierTieZhiSettingPop.this.k.setTransitionsTime(1000L);
                    TierTieZhiSettingPop.this.k.setTransitionsSel("no_animation");
                } else {
                    TierTieZhiSettingPop.this.k.setTransitionsSel(TierTieZhiSettingPop.this.n.a);
                    q.a.a.c.c().l(new w0((String) this.a.get(i), TierTieZhiSettingPop.this.sbTime.getProgress() * 100, 2, TierTieZhiSettingPop.this.k.getId().longValue(), TierTieZhiSettingPop.this.k.getTier()));
                }
                q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
                TierTieZhiSettingPop tierTieZhiSettingPop = TierTieZhiSettingPop.this;
                tierTieZhiSettingPop.m0(tierTieZhiSettingPop.k);
            }
            baseQuickAdapter.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements SeekBar.OnSeekBarChangeListener {
        public f() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            float f2 = i / 10.0f;
            TierTieZhiSettingPop.this.tvTime.setText(f2 + "秒");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar.isPressed()) {
                int progress = seekBar.getProgress();
                TierTieZhiSettingPop.this.tvTime.setText((progress / 10.0f) + "秒");
                TierTieZhiSettingPop.this.n.b = (long) (progress * 100);
                TierTieZhiSettingPop.this.n.notifyDataSetChanged();
                if (TierTieZhiSettingPop.this.k != null) {
                    TierTieZhiSettingPop.this.k.setTransitionsTime(TierTieZhiSettingPop.this.n.b);
                    if (TierTieZhiSettingPop.this.l != null) {
                        TierTieZhiSettingPop.this.l.l(TierTieZhiSettingPop.this.l.H(TierTieZhiSettingPop.this.k));
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements SeekBar.OnSeekBarChangeListener {
        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            TierTieZhiSettingPop.this.tvAlpha.setText(i + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (!glide.w_.a.b.b.w()) {
                TierTieZhiSettingPop.this.sbAlpha.setProgress(0);
                glide.r_.a.g.e.d(glide.r_.a.g.e.Y);
                return;
            }
            int progress = seekBar.getProgress();
            if (TierTieZhiSettingPop.this.k != null) {
                TierTieZhiSettingPop.this.k.setAlpha(progress);
                if (TierTieZhiSettingPop.this.l != null) {
                    TierTieZhiSettingPop.this.l.l(TierTieZhiSettingPop.this.l.H(TierTieZhiSettingPop.this.k));
                    TierTieZhiSettingPop.this.l.w(TierTieZhiSettingPop.this.k, 0.0f);
                }
            }
        }
    }

    public TierTieZhiSettingPop(Context context) {
        super(context);
        this.m = context;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.seekBarKtStrength.setOnSeekBarChangeListener(this);
        this.seekBarLmLatitude.setOnSeekBarChangeListener(this);
        this.seekBarPendantVoice.setOnSeekBarChangeListener(this);
        i0();
        this.switchKtReinforce.setOnCheckedChangeListener(new a());
        this.switchPendantVoice.setOnCheckedChangeListener(new b());
    }

    public void a0() {
        if (this.k != null) {
            super.a0();
        }
    }

    public View b() {
        View e2 = e(R.layout.pop_tier_pendant_setting);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public final void i0() {
        ArrayList arrayList = new ArrayList(Arrays.asList("use_all_transitions", "alpha", "small_to_bigger", "big_to_smaller", "left_to_right", "right_to_left", "top_to_bottom", "bottom_to_top"));
        this.rvPendantAnimation.setLayoutManager(new LinearLayoutManager(this.m, 0, false));
        TransitionsAdapter transitionsAdapter = new TransitionsAdapter((List<String>) arrayList, this.m, true);
        this.n = transitionsAdapter;
        transitionsAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        this.n.setOnItemChildClickListener(new e(arrayList));
        this.rvPendantAnimation.setAdapter(this.n);
        this.sbTime.setOnSeekBarChangeListener(new f());
        this.sbAlpha.setOnSeekBarChangeListener(new g());
    }

    public void j0(boolean z) {
        if (z) {
            this.tvPlayAuto.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
            this.tvPlayNoAuto.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
        } else {
            this.tvPlayAuto.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvPlayNoAuto.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
        }
    }

    public void k0(int i) {
        if (i == 1) {
            this.tvEffectLooper.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
            this.tvEffectStop.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvEffectHide.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
        } else if (i == 2) {
            this.tvEffectLooper.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvEffectStop.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
            this.tvEffectHide.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
        } else {
            if (i != 3) {
                return;
            }
            this.tvEffectLooper.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvEffectStop.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvEffectHide.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
        }
    }

    public void l0(int i) {
        if (i == 0) {
            this.tvKouGreen.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
            this.tvKouBlue.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvKouNo.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.llKtJr.setVisibility(0);
            this.tvKtScTz.setText("绿幕色差调整    ");
            return;
        }
        if (i != 1) {
            if (i != 3) {
                return;
            }
            this.tvKouGreen.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvKouBlue.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
            this.tvKouNo.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
            return;
        }
        this.tvKouGreen.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
        this.tvKouBlue.setBackgroundResource(R.drawable.shape_edit_pendant_sz);
        this.tvKouNo.setBackgroundResource(R.drawable.shape_edit_pendant_sz0);
        this.llKtJr.setVisibility(8);
        this.tvKtScTz.setText("蓝幕色差调整    ");
    }

    public final void m0(PendantCustomEntity pendantCustomEntity) {
        this.llVideoSetting.setVisibility(8);
        this.llKtStrength.setVisibility(8);
        this.llLmLatitude.setVisibility(8);
        this.llSetting.setVisibility(0);
        this.flKtType.setVisibility(0);
        if (pendantCustomEntity.getIsVideo()) {
            this.llVideoSetting.setVisibility(0);
            this.flPlayType.setVisibility(0);
            this.flVoiceSet.setVisibility(0);
            k0(pendantCustomEntity.getPlayType());
            j0(pendantCustomEntity.getIsAutoPlay());
            p0(pendantCustomEntity.getIsOpenVoice());
            this.tvPendantVoice.setText(pendantCustomEntity.getVoiceNum() + "");
            this.seekBarPendantVoice.setProgress(pendantCustomEntity.getVoiceNum().intValue());
        }
        if (pendantCustomEntity.isSvga()) {
            this.llVideoSetting.setVisibility(0);
            this.flKtType.setVisibility(8);
            this.flPlayType.setVisibility(8);
            this.flVoiceSet.setVisibility(8);
            k0(pendantCustomEntity.getPlayType());
        }
        if (pendantCustomEntity.getIsPickGreen()) {
            l0(pendantCustomEntity.getKtColorType());
            this.llKtStrength.setVisibility(0);
            this.llLmLatitude.setVisibility(0);
            this.tvKtStrengthNum.setText(pendantCustomEntity.getStrength() + "");
            this.seekBarKtStrength.setProgress(pendantCustomEntity.getStrength());
            this.tvLmLatitude.setText(pendantCustomEntity.getChromaticAberration() + "");
            this.seekBarLmLatitude.setProgress(pendantCustomEntity.getChromaticAberration() + (-20));
            this.switchKtReinforce.setChecked(pendantCustomEntity.getMaxYz() != 210);
        } else {
            l0(3);
            this.llKtStrength.setVisibility(8);
        }
        if (this.k.getTransitionsSel().equals("no_animation")) {
            this.n.a = "use_all_transitions";
            this.llGjAnimTime.setVisibility(8);
        } else {
            this.n.a = this.k.getTransitionsSel();
            this.n.b = this.k.getTransitionsTime();
            this.llGjAnimTime.setVisibility(0);
        }
        this.sbTime.setProgress((int) (this.n.b / 100));
        if (this.k.getAlphaUse() < 0) {
            this.sbAlpha.setProgress(0);
        } else {
            this.sbAlpha.setProgress(this.k.getAlphaUse());
        }
        this.tvAlpha.setText(this.sbAlpha.getProgress() + "%");
        float delayShowTimeUse = (((float) this.k.getDelayShowTimeUse()) / 100.0f) / 10.0f;
        this.tvDelayedShowTime.setText(delayShowTimeUse + "秒");
        this.n.getData().remove("use_locus_anim");
        this.n.notifyDataSetChanged();
        if (!this.n.a.equals("use_all_transitions") || this.n.c.equals("no_animation")) {
            return;
        }
        this.n.c.hashCode();
    }

    public void n0(PendantView pendantView) {
        this.l = pendantView;
    }

    public void o0(PendantCustomEntity pendantCustomEntity) {
        if (pendantCustomEntity == null) {
            return;
        }
        this.k = pendantCustomEntity;
        this.llSetting.setVisibility(8);
        m0(pendantCustomEntity);
    }

    @OnClick({R.id.tv_kou_green, R.id.tv_kou_blue, R.id.tv_anim_time_set, R.id.tv_kou_no, R.id.tv_play_no_auto, R.id.tv_play_auto, R.id.tv_effect_looper, R.id.tv_effect_stop, R.id.tv_effect_hide, R.id.tv_fold, R.id.tv_kt_jq_1, R.id.tv_kt_jq_2, R.id.tv_kt_jq_3, R.id.tv_delayed_show_time_set})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_anim_time_set /* 2131364344 */:
                LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(i());
                locusSetTimeDialog.h(4);
                locusSetTimeDialog.g(new c());
                locusSetTimeDialog.show();
                PendantCustomEntity pendantCustomEntity = this.k;
                if (pendantCustomEntity != null) {
                    float transitionsTime = ((float) pendantCustomEntity.getTransitionsTime()) / 1000.0f;
                    if (transitionsTime < 1.0f) {
                        locusSetTimeDialog.m(String.valueOf(transitionsTime));
                    } else {
                        locusSetTimeDialog.m(String.valueOf((int) transitionsTime));
                    }
                }
                locusSetTimeDialog.n("贴纸动画速度修改");
                locusSetTimeDialog.i("请输入贴纸动画速度时长");
                return;
            case R.id.tv_delayed_show_time_set /* 2131364691 */:
                if (!glide.w_.a.b.b.x()) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.a0);
                    return;
                }
                LocusSetTimeDialog locusSetTimeDialog2 = new LocusSetTimeDialog(i());
                locusSetTimeDialog2.k(false);
                locusSetTimeDialog2.h(3);
                locusSetTimeDialog2.g(new d());
                locusSetTimeDialog2.show();
                PendantCustomEntity pendantCustomEntity2 = this.k;
                if (pendantCustomEntity2 != null) {
                    float delayShowTime = ((float) pendantCustomEntity2.getDelayShowTime()) / 1000.0f;
                    if (delayShowTime < 1.0f) {
                        locusSetTimeDialog2.m(String.valueOf(delayShowTime));
                    } else {
                        locusSetTimeDialog2.m(String.valueOf((int) delayShowTime));
                    }
                }
                locusSetTimeDialog2.n("挂件延时出现时间修改");
                locusSetTimeDialog2.i("请自定义挂件延时出现时长");
                return;
            case R.id.tv_effect_hide /* 2131364769 */:
                PendantCustomEntity pendantCustomEntity3 = this.k;
                if (pendantCustomEntity3 != null) {
                    pendantCustomEntity3.setPlayType(3);
                    k0(3);
                    PendantView pendantView = this.l;
                    if (pendantView != null) {
                        pendantView.B(this.k);
                    }
                    glide.w_.a.m.b.f("已切换为展示完后隐藏，您在下次使用此挂件时会按照当前设置生效");
                    return;
                }
                return;
            case R.id.tv_effect_looper /* 2131364770 */:
                PendantCustomEntity pendantCustomEntity4 = this.k;
                if (pendantCustomEntity4 != null) {
                    pendantCustomEntity4.setPlayType(1);
                    k0(1);
                    PendantView pendantView2 = this.l;
                    if (pendantView2 != null) {
                        pendantView2.B(this.k);
                    }
                    glide.w_.a.m.b.f("已切换为一直展示，您在下次使用此挂件时会按照当前设置生效");
                    return;
                }
                return;
            case R.id.tv_effect_stop /* 2131364771 */:
                PendantCustomEntity pendantCustomEntity5 = this.k;
                if (pendantCustomEntity5 != null) {
                    pendantCustomEntity5.setPlayType(2);
                    k0(2);
                    PendantView pendantView3 = this.l;
                    if (pendantView3 != null) {
                        pendantView3.B(this.k);
                    }
                    glide.w_.a.m.b.f("已切换为展示完后暂停，您在下次使用此挂件时会按照当前设置生效");
                    return;
                }
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_kou_blue /* 2131364942 */:
                PendantCustomEntity pendantCustomEntity6 = this.k;
                if (pendantCustomEntity6 != null) {
                    pendantCustomEntity6.setIsPickGreen(true);
                    this.k.setKtColorType(1);
                    l0(1);
                    PendantView pendantView4 = this.l;
                    if (pendantView4 != null) {
                        pendantView4.y(this.k, 1);
                        return;
                    }
                    return;
                }
                return;
            case R.id.tv_kou_green /* 2131364943 */:
                PendantCustomEntity pendantCustomEntity7 = this.k;
                if (pendantCustomEntity7 != null) {
                    pendantCustomEntity7.setIsPickGreen(true);
                    this.k.setKtColorType(0);
                    l0(0);
                    PendantView pendantView5 = this.l;
                    if (pendantView5 != null) {
                        pendantView5.y(this.k, 0);
                        return;
                    }
                    return;
                }
                return;
            case R.id.tv_kou_no /* 2131364944 */:
                PendantCustomEntity pendantCustomEntity8 = this.k;
                if (pendantCustomEntity8 != null) {
                    pendantCustomEntity8.setIsPickGreen(false);
                    l0(3);
                    PendantView pendantView6 = this.l;
                    if (pendantView6 != null) {
                        pendantView6.y(this.k, 3);
                        return;
                    }
                    return;
                }
                return;
            case R.id.tv_kt_jq_1 /* 2131364951 */:
            case R.id.tv_kt_jq_2 /* 2131364952 */:
            case R.id.tv_kt_jq_3 /* 2131364953 */:
                new KtReinforcePop(i()).a0();
                return;
            case R.id.tv_play_auto /* 2131365182 */:
                PendantCustomEntity pendantCustomEntity9 = this.k;
                if (pendantCustomEntity9 != null) {
                    pendantCustomEntity9.setIsAutoPlay(true);
                    j0(true);
                    PendantView pendantView7 = this.l;
                    if (pendantView7 != null) {
                        pendantView7.A(this.k);
                    }
                    glide.w_.a.m.b.f("已切换为自动播放，您在下次使用此挂件时会按照当前设置生效");
                    return;
                }
                return;
            case R.id.tv_play_no_auto /* 2131365183 */:
                PendantCustomEntity pendantCustomEntity10 = this.k;
                if (pendantCustomEntity10 != null) {
                    pendantCustomEntity10.setIsAutoPlay(false);
                    j0(false);
                    PendantView pendantView8 = this.l;
                    if (pendantView8 != null) {
                        pendantView8.A(this.k);
                    }
                    glide.w_.a.m.b.f("已切换为手动播放，您在下次使用此挂件时会按照当前设置生效");
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar.isPressed()) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_kt_strength /* 2131364098 */:
                    this.tvKtStrengthNum.setText(i + "");
                    PendantCustomEntity pendantCustomEntity = this.k;
                    if (pendantCustomEntity != null) {
                        pendantCustomEntity.setStrength(i);
                        PendantView pendantView = this.l;
                        if (pendantView != null) {
                            pendantView.E(this.k, i);
                            return;
                        }
                        return;
                    }
                    return;
                case R.id.seek_bar_lm_latitude /* 2131364099 */:
                    int i2 = i + 20;
                    this.tvLmLatitude.setText(i2 + "");
                    PendantCustomEntity pendantCustomEntity2 = this.k;
                    if (pendantCustomEntity2 != null) {
                        pendantCustomEntity2.setChromaticAberration(i2);
                        PendantView pendantView2 = this.l;
                        if (pendantView2 != null) {
                            pendantView2.x(this.k, i2);
                            return;
                        }
                        return;
                    }
                    return;
                case R.id.seek_bar_locus_time /* 2131364100 */:
                default:
                    return;
                case R.id.seek_bar_pendant_voice /* 2131364101 */:
                    this.tvPendantVoice.setText(i + "");
                    PendantCustomEntity pendantCustomEntity3 = this.k;
                    if (pendantCustomEntity3 != null) {
                        pendantCustomEntity3.setVoiceNum(i);
                        PendantView pendantView3 = this.l;
                        if (pendantView3 != null) {
                            pendantView3.C(this.k, i);
                            return;
                        }
                        return;
                    }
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

    public void p0(boolean z) {
        this.switchPendantVoice.setChecked(z);
    }
}
