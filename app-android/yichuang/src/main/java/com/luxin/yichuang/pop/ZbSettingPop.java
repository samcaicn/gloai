package com.luxin.yichuang.pop;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.ui.act.LmZbActivity;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.six.common.app.CommonApp;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p;
import glide.r_.a.d.v0;
import org.greenrobot.eventbus.ThreadMode;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbSettingPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener, CompoundButton.OnCheckedChangeListener {

    @BindView(R.id.iv_bg_loop_tag)
    public ImageView ivBgLoopTag;
    public PendantView k;
    public Context l;

    @BindView(R.id.ll_bg_set)
    public LinearLayout llBgSet;

    @BindView(R.id.ll_bg_voice)
    public LinearLayout llBgVoice;

    @BindView(R.id.ll_hm_set)
    public LinearLayout llHmSet;

    @BindView(R.id.ll_klan_jr)
    public LinearLayout llKlanJr;

    @BindView(R.id.ll_kt_strength)
    public LinearLayout llKtStrength;

    @BindView(R.id.ll_lm_latitude)
    public LinearLayout llLmLatitude;

    @BindView(R.id.ll_pendant_sound_container)
    public LinearLayout llPendantSoundContainer;

    @BindView(R.id.ll_protect_area_container)
    public LinearLayout llProtectAreaContainer;

    @BindView(R.id.ll_rx_set)
    public LinearLayout llRxSet;

    @BindView(R.id.ll_sound_effec_volume)
    public LinearLayout llSoundEffecVolume;

    @BindView(R.id.ll_voice_set)
    public LinearLayout llVoiceSet;

    @BindView(R.id.ll_wlm_kt_jq)
    public LinearLayout llWlmKtJq;
    public ZbSettingConfig m;
    public o n;
    public String o;
    public boolean p;

    @BindView(R.id.rg_camera_front_back)
    public RadioGroup rgCameraFrontBack;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;

    @BindView(R.id.s_bg_voice_open)
    public Switch sBgVoiceOpen;

    @BindView(R.id.seek_bar_all_voice)
    public SeekBar seekBarAllVoice;

    @BindView(R.id.seek_bar_bg_voice)
    public SeekBar seekBarBgVoice;

    @BindView(R.id.seek_bar_kt_strength)
    public SeekBar seekBarKtStrength;

    @BindView(R.id.seek_bar_lm_latitude)
    public SeekBar seekBarLmLatitude;

    @BindView(R.id.seek_bar_rx_edge_crop)
    public SeekBar seekBarRxEdgeCrop;

    @BindView(R.id.seek_bar_sound_effec_volume)
    public SeekBar seekBarSoundEffecVolume;

    @BindView(R.id.switch_compare)
    public Switch switchCompare;

    @BindView(R.id.switch_frames_fillet)
    public Switch switchFramesFillet;

    @BindView(R.id.switch_frames_mirror)
    public Switch switchFramesMirror;

    @BindView(R.id.switch_gj_yjz)
    public Switch switchGjYjz;

    @BindView(R.id.switch_kt_cj_kg)
    public Switch switchKtCjKg;

    @BindView(R.id.switch_kt_reinforce)
    public Switch switchKtReinforce;

    @BindView(R.id.switch_lso_protect_area)
    public Switch switchLSOProtectArea;

    @BindView(R.id.switch_rx_show_hide)
    public Switch switchRxShowHide;

    @BindView(R.id.switch_rx_wz_follow)
    public Switch switchRxWzFollow;

    @BindView(R.id.switch_show_16bi9)
    public Switch switchShow16bi9;

    @BindView(R.id.switch_show_yqm)
    public Switch switchShowYqm;

    @BindView(R.id.switch_theme_auto_play)
    public Switch switchThemeAutoPlay;

    @BindView(R.id.switch_voice)
    public Switch switchVoice;

    @BindView(R.id.switch_voice_change_alarm)
    public Switch switchVoiceChangeAlarm;

    @BindView(R.id.switch_wlm_kt_jq)
    public Switch switchWlmKtJq;

    @BindView(R.id.tv_all_voice_num)
    public TextView tvAllVoiceNum;

    @BindView(R.id.tv_bg_img_tip)
    public TextView tvBgImgTip;

    @BindView(R.id.tv_bg_vague_level0)
    public TextView tvBgVagueLevel0;

    @BindView(R.id.tv_bg_vague_level1)
    public TextView tvBgVagueLevel1;

    @BindView(R.id.tv_bg_vague_level2)
    public TextView tvBgVagueLevel2;

    @BindView(R.id.tv_bg_vague_level3)
    public TextView tvBgVagueLevel3;

    @BindView(R.id.tv_bg_vague_level4)
    public TextView tvBgVagueLevel4;

    @BindView(R.id.tv_bg_vague_level5)
    public TextView tvBgVagueLevel5;

    @BindView(R.id.tv_bg_voice_desc)
    public TextView tvBgVoiceDesc;

    @BindView(R.id.tv_bg_voice_num)
    public TextView tvBgVoiceNum;

    @BindView(R.id.tv_edit_protect_area)
    public TextView tvEditProtectArea;

    @BindView(R.id.tv_kt_dpi1080)
    public TextView tvKtDpi1080;

    @BindView(R.id.tv_kt_dpi2k)
    public TextView tvKtDpi2k;

    @BindView(R.id.tv_kt_dpi720)
    public TextView tvKtDpi720;

    @BindView(R.id.tv_kt_qd_tz)
    public TextView tvKtQdTz;

    @BindView(R.id.tv_kt_sc_tz)
    public TextView tvKtScTz;

    @BindView(R.id.tv_kt_strength_num)
    public TextView tvKtStrengthNum;

    @BindView(R.id.tv_kt_strength_tip)
    public TextView tvKtStrengthTip;

    @BindView(R.id.tv_lm_latitude)
    public TextView tvLmLatitude;

    @BindView(R.id.tv_lm_latitude_tip)
    public TextView tvLmLatitudeTip;

    @BindView(R.id.tv_loop_type_time)
    public TextView tvLoopTypeTime;

    @BindView(R.id.tv_rx_edge_crop_num)
    public TextView tvRxEdgeCropNum;

    @BindView(R.id.tv_set_bg)
    public TextView tvSetBg;

    @BindView(R.id.tv_set_hm)
    public TextView tvSetHm;

    @BindView(R.id.tv_set_rx)
    public TextView tvSetRx;

    @BindView(R.id.tv_set_voice)
    public TextView tvSetVoice;

    @BindView(R.id.tv_sound_effec_volume_num)
    public TextView tvSoundEffecVolumeNum;

    @BindView(R.id.tv_theme_auto_play_state)
    public TextView tvThemeAutoPlayState;

    @BindView(R.id.tv_voice_all)
    public TextView tvVoiceAll;

    @BindView(R.id.tv_voice_tip)
    public TextView tvVoiceTip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ SeekBar b;
        public final /* synthetic */ TextView c;

        public a(PendantCustomEntity pendantCustomEntity, SeekBar seekBar, TextView textView) {
            this.a = pendantCustomEntity;
            this.b = seekBar;
            this.c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ZbSettingPop.this.k == null || this.a.getVoiceNum().intValue() >= 100) {
                return;
            }
            PendantCustomEntity pendantCustomEntity = this.a;
            pendantCustomEntity.setVoiceNum(pendantCustomEntity.getVoiceNum().intValue() + 1);
            this.b.setProgress(this.a.getVoiceNum().intValue());
            this.c.setText(this.a.getVoiceNum() + "");
            PendantView pendantView = ZbSettingPop.this.k;
            PendantCustomEntity pendantCustomEntity2 = this.a;
            pendantView.C(pendantCustomEntity2, pendantCustomEntity2.getVoiceNum().intValue());
            ZbSettingPop.this.k.H(this.a);
            ((LmZbActivity) ZbSettingPop.this.l).C5();
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ PendantCustomEntity b;

        public b(TextView textView, PendantCustomEntity pendantCustomEntity) {
            this.a = textView;
            this.b = pendantCustomEntity;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                this.a.setText(i + "");
                this.b.setVoiceNum(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (ZbSettingPop.this.k != null) {
                PendantView pendantView = ZbSettingPop.this.k;
                PendantCustomEntity pendantCustomEntity = this.b;
                pendantView.C(pendantCustomEntity, pendantCustomEntity.getVoiceNum().intValue());
                ZbSettingPop.this.k.H(this.b);
                ((LmZbActivity) ZbSettingPop.this.l).C5();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ Switch b;
        public final /* synthetic */ TextView c;

        public c(PendantCustomEntity pendantCustomEntity, Switch r3, TextView textView) {
            this.a = pendantCustomEntity;
            this.b = r3;
            this.c = textView;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                this.a.setIsOpenVoice(z);
                this.b.setChecked(z);
                if (this.a.getIsOpenVoice()) {
                    this.c.setText(this.a.getPendantName() + "-声音【开】");
                } else {
                    this.c.setText(this.a.getPendantName() + "-声音【关】");
                }
                if (ZbSettingPop.this.k != null) {
                    ZbSettingPop.this.k.D(this.a);
                    ZbSettingPop.this.k.H(this.a);
                    ((LmZbActivity) ZbSettingPop.this.l).C5();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                BgBean O4 = ((LmZbActivity) ZbSettingPop.this.l).O4();
                O4.setBgVoiceOpen(z);
                if (O4.isBgVoiceOpen()) {
                    ZbSettingPop.this.tvBgVoiceDesc.setText("当前背景视频声音【已开】");
                } else {
                    ZbSettingPop.this.tvBgVoiceDesc.setText("当前背景视频声音【已关】");
                }
                if (O4.getRelevancePendantBeanList() == null) {
                    glide.w_.a.m.a.f("testxxx", "背景sBgVoiceOpen当前挂件数量" + O4.getRelevancePendantBeanList());
                } else {
                    glide.w_.a.m.a.f("testxxx", "背景sBgVoiceOpen当前挂件数量" + O4.getRelevancePendantBeanList().size());
                }
                ((LmZbActivity) ZbSettingPop.this.l).K6(O4.getBgVolume(), O4.isBgVoiceOpen());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements SeekBar.OnSeekBarChangeListener {
        public e() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                BgBean O4 = ((LmZbActivity) ZbSettingPop.this.l).O4();
                O4.setBgVolume(i);
                ZbSettingPop.this.tvBgVoiceNum.setText(O4.getBgVolume() + "");
                ((LmZbActivity) ZbSettingPop.this.l).K6(O4.getBgVolume(), O4.isBgVoiceOpen());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements RadioGroup.OnCheckedChangeListener {
        public f() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                ZbSettingPop.this.seekBarKtStrength.setEnabled(true);
                switch (i) {
                    case R.id.rb_close_kt /* 2131363699 */:
                        ZbSettingPop.this.m.setZbType(1);
                        ZbSettingPop.this.seekBarKtStrength.setEnabled(false);
                        break;
                    case R.id.rb_intelligence_kt /* 2131363729 */:
                        ZbSettingPop.this.m.setZbType(3);
                        if (Build.VERSION.SDK_INT < 26) {
                            ZbSettingPop.this.rgKtSel.check(R.id.rb_lm_kt);
                            break;
                        }
                        break;
                    case R.id.rb_lanm_kt /* 2131363745 */:
                        ZbSettingPop.this.m.setZbType(4);
                        break;
                    case R.id.rb_lm_kt /* 2131363746 */:
                        ZbSettingPop.this.m.setZbType(2);
                        break;
                }
                ZbSettingPop.this.u0();
                ZbSettingPop.this.L0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements RadioGroup.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_camera_back /* 2131363697 */:
                        ZbSettingPop.this.m.setIsFrontCamera(false);
                        break;
                    case R.id.rb_camera_front /* 2131363698 */:
                        ZbSettingPop.this.m.setIsFrontCamera(true);
                        break;
                }
                ZbSettingPop.this.L0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements SeekBar.OnSeekBarChangeListener {
        public h() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                ZbSettingPop.this.m.setAllVoiceNum(i);
                ZbSettingPop.this.tvAllVoiceNum.setText(String.valueOf(i));
                q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
                ZbSettingPop.this.w0('Y' + String.valueOf(i));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements glide.w_.a.i.b.a {
        public i() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ZbSettingPop.this.s0();
            ZbSettingPop.this.tvKtDpi720.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            ZbSettingPop.this.m.setDpiType(1);
            ZbSettingPop.this.L0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public j() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ZbSettingPop.this.s0();
            ZbSettingPop.this.tvKtDpi1080.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            ZbSettingPop.this.m.setDpiType(2);
            ZbSettingPop.this.L0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.w_.a.i.b.a {
        public k() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ZbSettingPop.this.s0();
            ZbSettingPop.this.tvKtDpi2k.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            ZbSettingPop.this.m.setDpiType(3);
            ZbSettingPop.this.L0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ int b;

        public l(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String str2;
            String str3 = (String) view.getTag();
            if (TextUtils.isEmpty(str3)) {
                glide.w_.a.m.b.f("请输入时长");
                return;
            }
            long parseFloat = TextUtils.equals("按素材时长", str3) ? -1L : Float.parseFloat(str3) * 1000.0f;
            if (parseFloat == this.a && this.b == ZbSettingPop.this.m.getBgLoopType()) {
                return;
            }
            ZbSettingPop.this.m.setBgLoopTime(parseFloat);
            int bgLoopTime = (int) (ZbSettingPop.this.m.getBgLoopTime() / 1000);
            if (bgLoopTime > 0) {
                str = "/" + bgLoopTime + "秒";
            } else {
                str = "/素材时长";
            }
            if (ZbSettingPop.this.m.getBgLoopType() == 0) {
                str2 = "顺序换场景" + str;
            } else {
                str2 = "随机换场景" + str;
            }
            ZbSettingPop.this.tvLoopTypeTime.setText(str2);
            ZbSettingPop.this.L0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.w_.a.i.b.a {
        public final /* synthetic */ boolean a;

        public m(boolean z) {
            this.a = z;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.w_.a.m.i.j("is_open_voice_alarm", this.a);
            if (ZbSettingPop.this.n != null) {
                ZbSettingPop.this.n.a();
            }
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            ZbSettingPop.this.switchVoiceChangeAlarm.setChecked(false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements View.OnClickListener {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ SeekBar b;
        public final /* synthetic */ TextView c;

        public n(PendantCustomEntity pendantCustomEntity, SeekBar seekBar, TextView textView) {
            this.a = pendantCustomEntity;
            this.b = seekBar;
            this.c = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ZbSettingPop.this.k == null || this.a.getVoiceNum().intValue() <= 0) {
                return;
            }
            this.a.setVoiceNum(r3.getVoiceNum().intValue() - 1);
            this.b.setProgress(this.a.getVoiceNum().intValue());
            this.c.setText(this.a.getVoiceNum() + "");
            PendantView pendantView = ZbSettingPop.this.k;
            PendantCustomEntity pendantCustomEntity = this.a;
            pendantView.C(pendantCustomEntity, pendantCustomEntity.getVoiceNum().intValue());
            ZbSettingPop.this.k.H(this.a);
            ((LmZbActivity) ZbSettingPop.this.l).C5();
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface o {
        void a();

        void b();

        void c();
    }

    public ZbSettingPop(Context context) {
        super(context);
        this.o = "背景";
        this.l = context;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        m0();
        this.tvSetBg.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        this.llBgSet.setVisibility(0);
        if (glide.r_.a.g.f.a()) {
            this.llSoundEffecVolume.setVisibility(8);
        }
        p0();
        this.rgKtSel.setOnCheckedChangeListener(new f());
        this.rgCameraFrontBack.setOnCheckedChangeListener(new g());
    }

    public void A0(boolean z) {
        this.switchFramesMirror.setChecked(z);
    }

    public void B0(PendantView pendantView) {
        this.k = pendantView;
    }

    public void C0(String str) {
        this.o = str;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 645461:
                if (str.equals("人像")) {
                    c2 = 0;
                    break;
                }
                break;
            case 744707:
                if (str.equals("声音")) {
                    c2 = 1;
                    break;
                }
                break;
            case 969095:
                if (str.equals("画面")) {
                    c2 = 2;
                    break;
                }
                break;
            case 1048355:
                if (str.equals("背景")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                m0();
                this.tvSetRx.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llRxSet.setVisibility(0);
                return;
            case 1:
                m0();
                this.tvSetVoice.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llVoiceSet.setVisibility(0);
                return;
            case 2:
                m0();
                this.tvSetHm.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llHmSet.setVisibility(0);
                return;
            case 3:
                m0();
                this.tvSetBg.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llBgSet.setVisibility(0);
                return;
            default:
                return;
        }
    }

    public void D0(boolean z) {
        this.p = z;
    }

    public void E0(boolean z) {
        this.switchGjYjz.setChecked(z);
    }

    public void F0(boolean z) {
        this.switchRxShowHide.setChecked(z);
    }

    public void G0(boolean z) {
        this.switchRxWzFollow.setChecked(z);
    }

    public void H0(boolean z) {
        this.switchVoice.setChecked(z);
        if (glide.w_.a.m.i.a("is_close_voice")) {
            this.tvVoiceAll.setText("声音总开关【已关】");
            this.switchVoice.setChecked(false);
            this.tvVoiceTip.setVisibility(0);
        } else {
            this.tvVoiceAll.setText("声音总开关【已开】");
            this.switchVoice.setChecked(true);
            this.tvVoiceTip.setVisibility(8);
        }
        q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
    }

    public void I() {
        super.I();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    public void I0(boolean z) {
        this.switchWlmKtJq.setChecked(z);
    }

    public void J0(boolean z) {
        this.switchShowYqm.setChecked(z);
    }

    public void K0(ZbSettingConfig zbSettingConfig) {
        String str;
        String str2;
        this.m = zbSettingConfig;
        t0();
        N0(zbSettingConfig.getBgVagueNum());
        this.switchThemeAutoPlay.setChecked(zbSettingConfig.isBgIsOpenBgLoop());
        this.tvThemeAutoPlayState.setText(zbSettingConfig.isBgIsOpenBgLoop() ? "已开启" : "已关闭");
        int bgLoopTime = (int) (zbSettingConfig.getBgLoopTime() / 1000);
        if (bgLoopTime > 0) {
            str = "/" + bgLoopTime + "秒";
        } else {
            str = "/素材时长";
        }
        if (zbSettingConfig.getBgLoopType() == 0) {
            str2 = "顺序换场景" + str;
        } else {
            str2 = "随机换场景" + str;
        }
        this.tvLoopTypeTime.setText(str2);
        this.rgKtSel.check(zbSettingConfig.getZbTypeId());
        u0();
        this.switchWlmKtJq.setChecked(glide.w_.a.m.i.a("is_good_mode"));
        this.switchRxWzFollow.setChecked(zbSettingConfig.isRxWzFollow());
        this.switchRxShowHide.setChecked(zbSettingConfig.isRxShowHide());
        this.switchKtReinforce.setChecked(!zbSettingConfig.isKtReinforce());
        this.switchKtCjKg.setChecked(zbSettingConfig.isOpenKtGlCj());
        this.switchLSOProtectArea.setChecked(zbSettingConfig.isLSOProtectArea());
        this.tvEditProtectArea.setVisibility(zbSettingConfig.isLSOProtectArea() ? 0 : 8);
        if (zbSettingConfig.getZbType() == 2) {
            this.llProtectAreaContainer.setVisibility(0);
        } else {
            this.llProtectAreaContainer.setVisibility(4);
        }
        s0();
        int dpiType = zbSettingConfig.getDpiType();
        if (dpiType == 0) {
            if (glide.w_.a.b.b.s()) {
                this.tvKtDpi2k.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            } else if (glide.w_.a.b.b.w()) {
                this.tvKtDpi1080.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            } else {
                this.tvKtDpi720.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            }
        } else if (glide.w_.a.b.b.s()) {
            if (dpiType == 1) {
                this.tvKtDpi720.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            } else if (dpiType == 2) {
                this.tvKtDpi1080.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            } else if (dpiType == 3) {
                this.tvKtDpi2k.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            }
        } else if (!glide.w_.a.b.b.o()) {
            this.tvKtDpi720.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        } else if (dpiType == 1) {
            this.tvKtDpi720.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        } else if (dpiType == 2 || dpiType == 3) {
            this.tvKtDpi1080.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        }
        if (zbSettingConfig.isFrontCamera()) {
            this.rgCameraFrontBack.check(R.id.rb_camera_front);
        } else {
            this.rgCameraFrontBack.check(R.id.rb_camera_back);
        }
        this.switchFramesFillet.setChecked(zbSettingConfig.isOpenFillet());
        this.switchFramesMirror.setChecked(zbSettingConfig.getMirrorMap().get(zbSettingConfig.getCameraName()).booleanValue());
        this.switchCompare.setChecked(zbSettingConfig.isOpenCompare());
        this.switchShow16bi9.setChecked(zbSettingConfig.isShow16bi9());
        this.switchShowYqm.setChecked(zbSettingConfig.isShowYqm());
        if (glide.w_.a.m.i.a("is_close_voice")) {
            this.tvVoiceAll.setText("声音总开关【已关】");
            this.switchVoice.setChecked(false);
            this.tvVoiceTip.setVisibility(0);
        } else {
            this.tvVoiceAll.setText("声音总开关【已开】");
            this.switchVoice.setChecked(true);
            this.tvVoiceTip.setVisibility(8);
        }
        if (glide.w_.a.m.i.a("is_open_voice_alarm")) {
            this.switchVoiceChangeAlarm.setChecked(true);
        } else {
            this.switchVoiceChangeAlarm.setChecked(false);
        }
        this.switchGjYjz.setChecked(zbSettingConfig.getIsOpenGjYjz() == 1);
        this.tvSoundEffecVolumeNum.setText(zbSettingConfig.getSoundEffectVolume() + "");
        this.seekBarSoundEffecVolume.setProgress(zbSettingConfig.getSoundEffectVolume());
        y0(((LmZbActivity) this.l).O4());
        this.tvAllVoiceNum.setText(String.valueOf(zbSettingConfig.getAllVoiceNum()));
        this.seekBarAllVoice.setProgress(zbSettingConfig.getAllVoiceNum());
    }

    public void L0() {
        o oVar = this.n;
        if (oVar != null) {
            oVar.b();
        }
    }

    public void M0() {
        if (this.m.getZbType() == 2) {
            this.llProtectAreaContainer.setVisibility(0);
        } else {
            this.llProtectAreaContainer.setVisibility(4);
        }
    }

    public final void N0(int i2) {
        t0();
        if (i2 == 0) {
            this.tvBgVagueLevel0.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            return;
        }
        if (i2 == 1) {
            this.tvBgVagueLevel1.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            return;
        }
        if (i2 == 2) {
            this.tvBgVagueLevel2.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            return;
        }
        if (i2 == 3) {
            this.tvBgVagueLevel3.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        } else if (i2 == 4) {
            this.tvBgVagueLevel4.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        } else {
            if (i2 != 5) {
                return;
            }
            this.tvBgVagueLevel5.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        }
    }

    public void O0() {
        glide.r_.a.g.e.l();
    }

    public void a0() {
        super.a0();
        this.ivBgLoopTag.setImageResource(R.drawable.icon_menu_s_vip_tag);
        if (glide.w_.a.b.b.x() || !glide.w_.a.b.b.f416f) {
            return;
        }
        this.ivBgLoopTag.setImageResource(R.drawable.icon_new_ty_tag);
    }

    public View b() {
        View e2 = e(R.layout.pop_zb_setting);
        ButterKnife.bind(this, e2);
        return e2;
    }

    public void f() {
        super.f();
    }

    public void g(boolean z) {
        super.g(z);
        q.a.a.c.c().r(this);
    }

    public void k0() {
        this.switchFramesMirror.setChecked(this.m.getMirrorMap().get(this.m.getCameraName()).booleanValue());
        if (this.m.isFrontCamera()) {
            this.rgCameraFrontBack.check(R.id.rb_camera_front);
            w0("Z0014");
        } else {
            this.rgCameraFrontBack.check(R.id.rb_camera_back);
            w0("Z0015");
        }
    }

    public String l0() {
        return this.o;
    }

    public final void m0() {
        this.tvSetBg.setBackgroundResource(0);
        this.tvSetRx.setBackgroundResource(0);
        this.tvSetHm.setBackgroundResource(0);
        this.tvSetVoice.setBackgroundResource(0);
        this.llBgSet.setVisibility(8);
        this.llRxSet.setVisibility(8);
        this.llHmSet.setVisibility(8);
        this.llVoiceSet.setVisibility(8);
    }

    public void n0() {
        this.m.initBgSet();
        K0(this.m);
        L0();
    }

    public void o0() {
        this.m.initHmSet();
        K0(this.m);
        L0();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            switch (compoundButton.getId()) {
                case R.id.switch_compare /* 2131364169 */:
                    if (glide.w_.a.b.b.x() || glide.w_.a.b.b.o()) {
                        this.m.setOpenCompare(z);
                        L0();
                        return;
                    } else {
                        glide.r_.a.g.e.d(glide.r_.a.g.e.d0);
                        this.switchCompare.setChecked(false);
                        return;
                    }
                case R.id.switch_frames_fillet /* 2131364178 */:
                    this.m.setOpenFillet(z);
                    L0();
                    return;
                case R.id.switch_frames_mirror /* 2131364179 */:
                    ZbSettingConfig zbSettingConfig = this.m;
                    zbSettingConfig.putMirrorMapData(zbSettingConfig.getCameraName(), z);
                    L0();
                    return;
                case R.id.switch_gj_yjz /* 2131364181 */:
                    this.m.setIsOpenGjYjz(z ? 1 : 0);
                    if (z) {
                        TipPop tipPop = new TipPop(i());
                        tipPop.q0("换场景挂件不闪屏");
                        tipPop.l0("1-开启后，切换下一个场景时，可实现不闪屏的 无感丝滑切换。\n\n2-开启后，每个场景中，挂件大小建议不超过30M，数量控制在1~2个以内。\n\n3-此功能对手机性能要求比较高，中低端手机不要开启，否则会卡顿。");
                        tipPop.g0();
                        tipPop.r0();
                        tipPop.h0("我知道了");
                        tipPop.a0();
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Z00");
                    sb.append(z ? "47" : "48");
                    w0(sb.toString());
                    return;
                case R.id.switch_kt_cj_kg /* 2131364184 */:
                    this.m.setOpenKtGlCj(z);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Z00");
                    sb2.append(z ? "38" : "39");
                    w0(sb2.toString());
                    return;
                case R.id.switch_kt_reinforce /* 2131364185 */:
                    this.m.setKtReinforce(!z);
                    L0();
                    if (z) {
                        new KtReinforcePop(i()).a0();
                        return;
                    }
                    return;
                case R.id.switch_lso_protect_area /* 2131364186 */:
                    if (!glide.w_.a.b.b.y()) {
                        this.switchLSOProtectArea.setChecked(false);
                        glide.r_.a.g.e.g();
                        return;
                    } else {
                        this.m.setLSOProtectArea(z);
                        this.m.setEditLSOProtectArea(z);
                        this.tvEditProtectArea.setVisibility(z ? 0 : 8);
                        L0();
                        return;
                    }
                case R.id.switch_rx_show_hide /* 2131364193 */:
                    this.m.setRxShowHide(z);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Z00");
                    sb3.append(z ? "49" : "50");
                    w0(sb3.toString());
                    return;
                case R.id.switch_rx_wz_follow /* 2131364194 */:
                    if (!z) {
                        TipPop tipPop2 = new TipPop(i());
                        tipPop2.q0("人像属性是否与每个场景关联");
                        tipPop2.o0(R.drawable.img_rx_show_hide_hlep);
                        tipPop2.g0();
                        tipPop2.r0();
                        tipPop2.h0("我知道了");
                        tipPop2.a0();
                    }
                    this.m.setRxWzFollow(z);
                    v0(z ? 700 : 701);
                    return;
                case R.id.switch_show_16bi9 /* 2131364199 */:
                    if (this.p) {
                        this.switchShow16bi9.setChecked(!z);
                        glide.w_.a.m.b.f("当前正在推流直播，请先退出推流直播后再切换16:9模式");
                        return;
                    } else {
                        this.m.setShow16bi9(z);
                        L0();
                        return;
                    }
                case R.id.switch_show_yqm /* 2131364200 */:
                    this.m.setShowYqm(z);
                    L0();
                    return;
                case R.id.switch_theme_auto_play /* 2131364201 */:
                    if (glide.w_.a.b.b.x() || glide.w_.a.b.b.f416f) {
                        this.m.setBgIsOpenBgLoop(z);
                        L0();
                        return;
                    } else {
                        this.switchThemeAutoPlay.setChecked(false);
                        glide.r_.a.g.e.b();
                        return;
                    }
                case R.id.switch_voice /* 2131364202 */:
                    glide.w_.a.m.i.j("is_close_voice", !z);
                    if (glide.w_.a.m.i.a("is_close_voice")) {
                        this.tvVoiceAll.setText("声音总开关【已关】");
                        this.switchVoice.setChecked(false);
                        v0(350);
                        this.tvVoiceTip.setVisibility(0);
                    } else {
                        this.tvVoiceAll.setText("声音总开关【已开】");
                        this.switchVoice.setChecked(true);
                        v0(349);
                        this.tvVoiceTip.setVisibility(8);
                    }
                    q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
                    return;
                case R.id.switch_voice_change_alarm /* 2131364203 */:
                    TipPop tipPop3 = new TipPop(i());
                    tipPop3.l0("更改该设置需要退出直播间，重新进入直播间才可以生效，是否确认更改该设置并且退出直播间？");
                    tipPop3.p0(new m(z));
                    tipPop3.a0();
                    return;
                case R.id.switch_wlm_kt_jq /* 2131364204 */:
                    glide.w_.a.m.i.j("is_good_mode", z);
                    if (!z) {
                        w0("Z0043");
                        return;
                    }
                    KtReinforcePop ktReinforcePop = new KtReinforcePop(i());
                    ktReinforcePop.e0();
                    ktReinforcePop.a0();
                    w0("Z0042");
                    return;
                default:
                    return;
            }
        }
    }

    @OnClick({R.id.tv_help, R.id.tv_close, R.id.tv_set_bg, R.id.tv_set_rx, R.id.tv_set_hm, R.id.tv_set_voice, R.id.tv_kt_dpi720, R.id.tv_kt_dpi1080, R.id.tv_kt_dpi2k, R.id.tv_bg_vague_level0, R.id.tv_bg_vague_level1, R.id.tv_bg_vague_level2, R.id.tv_bg_vague_level3, R.id.tv_bg_vague_level4, R.id.tv_bg_vague_level5, R.id.tv_loop_type_time_set, R.id.iv_init_bg_set, R.id.tv_wlm_kt_jq_help, R.id.tv_rx_wz_follow_help, R.id.tv_rx_show_hide_help, R.id.tv_kt_jq_help, R.id.tv_kt_cj_kg_help, R.id.tv_edit_protect_area, R.id.iv_zb_setting_frames_init, R.id.iv_init_hm_set, R.id.tv_voice_all_help, R.id.iv_all_voice_sub, R.id.iv_all_voice_add, R.id.iv_voice_sub, R.id.iv_voice_add, R.id.iv_sound_effect_add, R.id.iv_sound_effect_sub, R.id.tv_gj_yjz_help})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_all_voice_add /* 2131362358 */:
                int allVoiceNum = this.m.getAllVoiceNum();
                if (allVoiceNum == 100) {
                    return;
                }
                int i2 = allVoiceNum <= 10 ? allVoiceNum + 1 : allVoiceNum + 10;
                int i3 = i2 <= 100 ? i2 : 100;
                this.m.setAllVoiceNum(i3);
                this.tvAllVoiceNum.setText(String.valueOf(i3));
                this.seekBarAllVoice.setProgress(i3);
                q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
                w0('Y' + String.valueOf(i3));
                return;
            case R.id.iv_all_voice_sub /* 2131362359 */:
                int allVoiceNum2 = this.m.getAllVoiceNum();
                if (allVoiceNum2 == 0) {
                    return;
                }
                int i4 = allVoiceNum2 <= 10 ? allVoiceNum2 - 1 : allVoiceNum2 - 10;
                int i5 = i4 >= 0 ? i4 : 0;
                this.m.setAllVoiceNum(i5);
                this.tvAllVoiceNum.setText(String.valueOf(i5));
                this.seekBarAllVoice.setProgress(i5);
                q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
                w0('Y' + String.valueOf(i5));
                return;
            case R.id.iv_init_bg_set /* 2131362547 */:
                n0();
                return;
            case R.id.iv_init_hm_set /* 2131362548 */:
                o0();
                return;
            case R.id.iv_sound_effect_add /* 2131362752 */:
                if (this.m.getSoundEffectVolume() < 100) {
                    ZbSettingConfig zbSettingConfig = this.m;
                    zbSettingConfig.setSoundEffectVolume(zbSettingConfig.getSoundEffectVolume() + 1);
                    this.tvSoundEffecVolumeNum.setText(this.m.getSoundEffectVolume() + "");
                    this.seekBarSoundEffecVolume.setProgress(this.m.getSoundEffectVolume());
                    L0();
                    return;
                }
                return;
            case R.id.iv_sound_effect_sub /* 2131362753 */:
                if (this.m.getSoundEffectVolume() > 0) {
                    ZbSettingConfig zbSettingConfig2 = this.m;
                    zbSettingConfig2.setSoundEffectVolume(zbSettingConfig2.getSoundEffectVolume() - 1);
                    this.tvSoundEffecVolumeNum.setText(this.m.getSoundEffectVolume() + "");
                    this.seekBarSoundEffecVolume.setProgress(this.m.getSoundEffectVolume());
                    L0();
                    return;
                }
                return;
            case R.id.iv_voice_add /* 2131362879 */:
                BgBean O4 = ((LmZbActivity) this.l).O4();
                if (O4 == null || O4.getBgVolume() >= 100) {
                    return;
                }
                O4.setBgVolume(O4.getBgVolume() + 1);
                this.tvBgVoiceNum.setText(O4.getBgVolume() + "");
                this.seekBarBgVoice.setProgress(O4.getBgVolume());
                ((LmZbActivity) this.l).K6(O4.getBgVolume(), O4.isBgVoiceOpen());
                return;
            case R.id.iv_voice_sub /* 2131362882 */:
                BgBean O42 = ((LmZbActivity) this.l).O4();
                if (O42 == null || O42.getBgVolume() <= 0) {
                    return;
                }
                O42.setBgVolume(O42.getBgVolume() - 1);
                this.tvBgVoiceNum.setText(O42.getBgVolume() + "");
                this.seekBarBgVoice.setProgress(O42.getBgVolume());
                ((LmZbActivity) this.l).K6(O42.getBgVolume(), O42.isBgVoiceOpen());
                return;
            case R.id.iv_zb_setting_frames_init /* 2131362908 */:
                r0();
                return;
            case R.id.tv_bg_vague_level0 /* 2131364385 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(0);
                this.m.setBgVagueNum(0);
                L0();
                return;
            case R.id.tv_bg_vague_level1 /* 2131364386 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(1);
                this.m.setBgVagueNum(1);
                L0();
                return;
            case R.id.tv_bg_vague_level2 /* 2131364387 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(2);
                this.m.setBgVagueNum(2);
                L0();
                return;
            case R.id.tv_bg_vague_level3 /* 2131364388 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(3);
                this.m.setBgVagueNum(3);
                L0();
                return;
            case R.id.tv_bg_vague_level4 /* 2131364389 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(4);
                this.m.setBgVagueNum(4);
                L0();
                return;
            case R.id.tv_bg_vague_level5 /* 2131364390 */:
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.J);
                    return;
                }
                N0(5);
                this.m.setBgVagueNum(5);
                L0();
                return;
            case R.id.tv_close /* 2131364615 */:
                f();
                return;
            case R.id.tv_edit_protect_area /* 2131364763 */:
                this.m.setEditLSOProtectArea(true);
                L0();
                return;
            case R.id.tv_gj_yjz_help /* 2131364841 */:
                TipPop tipPop = new TipPop(i());
                tipPop.q0("换场景挂件不闪屏");
                tipPop.l0("1-开启后，切换下一个场景时，可实现不闪屏的 无感丝滑切换。\n\n2-开启后，每个场景中，挂件大小建议不超过30M，数量控制在1~2个以内。\n\n3-此功能对手机性能要求比较高，中低端手机不要开启，否则会卡顿。");
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("我知道了");
                tipPop.a0();
                return;
            case R.id.tv_help /* 2131364870 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.l);
                return;
            case R.id.tv_kt_cj_kg_help /* 2131364947 */:
                KtReinforcePop ktReinforcePop = new KtReinforcePop(i());
                ktReinforcePop.f0("这是 每个场景是否独立设置默认抠图模式的开关。一般建议关闭！\n\n打开此开关 表示每个场景可单独设置 默认的抠图模式为 绿幕或蓝幕或实景或AI抠像其中一种类型。每个场景的独立设置入口：背景层-选定背景素材-》设置\n\n一般用于 编排好的主题内不同场景需要使用不同的默认抠图模式的情况，比如 前一个场景默认用抠绿，下一个场景用默认抠蓝。\n\n以下情况需要打开这个开关：\n当主播想不看遥控手机画面， 希望用遥控的手机音量键  或 5键的蓝牙遥控去切换 编排的场景，且不同场景有不同抠图模式需要时 才需要打开这个开关。");
                ktReinforcePop.a0();
                return;
            case R.id.tv_kt_dpi1080 /* 2131364948 */:
                if (this.p) {
                    glide.w_.a.m.b.f("当前正在推流直播，请先退出推流直播后再切换清晰度");
                    return;
                }
                if (!glide.w_.a.b.b.w()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.K);
                    return;
                }
                TipPop tipPop2 = new TipPop(i());
                tipPop2.l0("切换画面清晰度 将退出此页，刷新生效");
                tipPop2.i0("切换");
                tipPop2.p0(new j());
                tipPop2.a0();
                return;
            case R.id.tv_kt_dpi2k /* 2131364949 */:
                if (this.p) {
                    glide.w_.a.m.b.f("当前正在推流直播，请先退出推流直播后再切换清晰度");
                    return;
                }
                if (!glide.w_.a.b.b.s()) {
                    glide.r_.a.g.e.f(glide.r_.a.g.e.K);
                    return;
                }
                TipPop tipPop3 = new TipPop(i());
                tipPop3.l0("切换画面清晰度 将退出此页，刷新生效");
                tipPop3.i0("切换");
                tipPop3.p0(new k());
                tipPop3.a0();
                return;
            case R.id.tv_kt_dpi720 /* 2131364950 */:
                if (this.p) {
                    glide.w_.a.m.b.f("当前正在推流直播，请先退出推流直播后再切换清晰度");
                    return;
                }
                TipPop tipPop4 = new TipPop(i());
                tipPop4.l0("切换画面清晰度 将退出此页，刷新生效");
                tipPop4.i0("切换");
                tipPop4.p0(new i());
                tipPop4.a0();
                return;
            case R.id.tv_kt_jq_help /* 2131364954 */:
                new KtReinforcePop(i()).a0();
                return;
            case R.id.tv_loop_type_time_set /* 2131365025 */:
                if (!glide.w_.a.b.b.x() && !glide.w_.a.b.b.f416f) {
                    glide.r_.a.g.e.b();
                    return;
                }
                int bgLoopType = this.m.getBgLoopType();
                long bgLoopTime = this.m.getBgLoopTime();
                LocusSetTimeDialog locusSetTimeDialog = new LocusSetTimeDialog(i());
                locusSetTimeDialog.h(2);
                locusSetTimeDialog.g(new l(bgLoopTime, bgLoopType));
                locusSetTimeDialog.show();
                long bgLoopTime2 = this.m.getBgLoopTime();
                if (bgLoopTime2 == 0) {
                    locusSetTimeDialog.m("按素材时长");
                } else {
                    locusSetTimeDialog.m(String.valueOf(bgLoopTime2 / 1000));
                }
                locusSetTimeDialog.o(this.m);
                locusSetTimeDialog.n("自动换场景设置");
                locusSetTimeDialog.i("请输入场景组自动换场景时长");
                return;
            case R.id.tv_rx_wz_follow_help /* 2131365277 */:
                TipPop tipPop5 = new TipPop(i());
                tipPop5.q0("人像属性是否与每个场景关联");
                tipPop5.o0(R.drawable.img_rx_show_hide_hlep);
                tipPop5.g0();
                tipPop5.r0();
                tipPop5.h0("我知道了");
                tipPop5.a0();
                return;
            case R.id.tv_set_bg /* 2131365340 */:
                m0();
                this.tvSetBg.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llBgSet.setVisibility(0);
                this.o = "背景";
                return;
            case R.id.tv_set_hm /* 2131365344 */:
                m0();
                this.tvSetHm.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llHmSet.setVisibility(0);
                this.o = "画面";
                return;
            case R.id.tv_set_rx /* 2131365348 */:
                m0();
                this.tvSetRx.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llRxSet.setVisibility(0);
                this.o = "人像";
                return;
            case R.id.tv_set_voice /* 2131365352 */:
                m0();
                this.tvSetVoice.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llVoiceSet.setVisibility(0);
                this.o = "声音";
                return;
            case R.id.tv_voice_all_help /* 2131365633 */:
                TipPop tipPop6 = new TipPop(i());
                tipPop6.q0("总音量控制说明");
                tipPop6.l0("总音量控制的素材 包括 \n1-背景视频素材 \n2-挂件视频素材 \n3-音乐与音效的声音大小\n\n如果总音量设置为50\n则每个素材的音量会自动下降50%\n如果总音量设置为20\n则每个素材的音量自动下降80%\n\n每个素材基于总音量 下调后的音量 ，可以在每个素材上单独设置音量大小\n\n如何用遥控器操作？\n在遥控手机上 【设置】的页面 可以找到");
                tipPop6.g0();
                tipPop6.r0();
                tipPop6.h0("我知道了");
                tipPop6.a0();
                return;
            case R.id.tv_wlm_kt_jq_help /* 2131365646 */:
                KtReinforcePop ktReinforcePop2 = new KtReinforcePop(i());
                ktReinforcePop2.e0();
                ktReinforcePop2.a0();
                return;
            default:
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        if (seekBar.isPressed()) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_kt_strength /* 2131364098 */:
                    this.tvKtStrengthNum.setText(i2 + "");
                    int zsZbType = this.m.getZsZbType();
                    if (zsZbType == 2) {
                        this.m.setKtStrength(i2);
                    } else if (zsZbType == 4) {
                        this.m.setKtLanMuStrength(i2);
                    }
                    L0();
                    return;
                case R.id.seek_bar_lm_latitude /* 2131364099 */:
                    int i3 = i2 + 20;
                    this.tvLmLatitude.setText(i3 + "");
                    int zsZbType2 = this.m.getZsZbType();
                    if (zsZbType2 == 2) {
                        this.m.setLmLatitude(i3);
                    } else if (zsZbType2 == 4) {
                        this.m.setLanMuLatitude(i3);
                    }
                    L0();
                    return;
                case R.id.seek_bar_locus_time /* 2131364100 */:
                case R.id.seek_bar_pendant_voice /* 2131364101 */:
                default:
                    return;
                case R.id.seek_bar_rx_edge_crop /* 2131364102 */:
                    this.tvRxEdgeCropNum.setText(i2 + "");
                    this.m.setRxEdgeCropNum(i2);
                    L0();
                    return;
                case R.id.seek_bar_sound_effec_volume /* 2131364103 */:
                    this.tvSoundEffecVolumeNum.setText(i2 + "");
                    this.m.setSoundEffectVolume(i2);
                    L0();
                    return;
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        seekBar.getId();
    }

    public final void p0() {
        this.switchThemeAutoPlay.setOnCheckedChangeListener(this);
        this.switchWlmKtJq.setOnCheckedChangeListener(this);
        this.switchRxWzFollow.setOnCheckedChangeListener(this);
        this.switchRxShowHide.setOnCheckedChangeListener(this);
        this.switchShow16bi9.setOnCheckedChangeListener(this);
        this.switchLSOProtectArea.setOnCheckedChangeListener(this);
        this.switchKtCjKg.setOnCheckedChangeListener(this);
        this.switchShowYqm.setOnCheckedChangeListener(this);
        this.switchCompare.setOnCheckedChangeListener(this);
        this.seekBarKtStrength.setOnSeekBarChangeListener(this);
        this.seekBarLmLatitude.setOnSeekBarChangeListener(this);
        this.seekBarRxEdgeCrop.setOnSeekBarChangeListener(this);
        this.switchKtReinforce.setOnCheckedChangeListener(this);
        this.switchFramesFillet.setOnCheckedChangeListener(this);
        this.switchVoice.setOnCheckedChangeListener(this);
        this.switchVoiceChangeAlarm.setOnCheckedChangeListener(this);
        this.switchGjYjz.setOnCheckedChangeListener(this);
        this.switchFramesMirror.setOnCheckedChangeListener(this);
        this.seekBarSoundEffecVolume.setOnSeekBarChangeListener(this);
        this.seekBarAllVoice.setOnSeekBarChangeListener(new h());
    }

    public final void q0() {
        this.llPendantSoundContainer.removeAllViews();
        for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.g()) {
            if (pendantCustomEntity.getIsVideo()) {
                View inflate = View.inflate(i(), R.layout.layout_pendant_voice_setting, null);
                TextView textView = (TextView) inflate.findViewById(R.id.tv_pendant_name);
                TextView textView2 = (TextView) inflate.findViewById(R.id.tv_pendant_voice);
                Switch r5 = (Switch) inflate.findViewById(R.id.s_pendant_voice_open);
                SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.sb_pendant);
                inflate.findViewById(R.id.fl_btn_sub).setOnClickListener(new n(pendantCustomEntity, seekBar, textView2));
                inflate.findViewById(R.id.fl_btn_add).setOnClickListener(new a(pendantCustomEntity, seekBar, textView2));
                if (pendantCustomEntity.getIsOpenVoice()) {
                    textView.setText("挂件：" + pendantCustomEntity.getPendantName() + "-声音【已开】");
                } else {
                    textView.setText("挂件：" + pendantCustomEntity.getPendantName() + "-声音【已关】");
                }
                textView2.setText(pendantCustomEntity.getVoiceNum() + "");
                seekBar.setProgress(pendantCustomEntity.getVoiceNum().intValue());
                seekBar.setOnSeekBarChangeListener(new b(textView2, pendantCustomEntity));
                r5.setChecked(pendantCustomEntity.getIsOpenVoice());
                r5.setOnCheckedChangeListener(new c(pendantCustomEntity, r5, textView));
                this.llPendantSoundContainer.addView(inflate);
            }
        }
    }

    public void r0() {
        glide.w_.a.m.i.j("is_good_mode", false);
        this.m.initRxSet();
        o oVar = this.n;
        if (oVar != null) {
            oVar.c();
        }
        K0(this.m);
        L0();
    }

    public final void s0() {
        this.tvKtDpi720.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvKtDpi1080.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvKtDpi2k.setBackgroundResource(R.drawable.shape_white30_r5);
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public final void t0() {
        this.tvBgVagueLevel0.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel1.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel2.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel3.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel4.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel5.setBackgroundResource(R.drawable.shape_white30_r5);
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void tierPendantChangeEvent(v0 v0Var) {
        if (v0Var.a() == 0) {
            q0();
        }
    }

    public final void u0() {
        this.llKtStrength.setVisibility(8);
        this.llLmLatitude.setVisibility(8);
        this.tvKtStrengthTip.setVisibility(8);
        this.tvLmLatitudeTip.setVisibility(8);
        this.llKlanJr.setVisibility(8);
        this.llWlmKtJq.setVisibility(8);
        int zbType = this.m.getZbType();
        this.tvRxEdgeCropNum.setText(this.m.getRxEdgeCropNum() + "");
        this.seekBarRxEdgeCrop.setProgress(this.m.getRxEdgeCropNum());
        if (zbType != 2 && zbType != 4) {
            if (zbType == 3) {
                this.llWlmKtJq.setVisibility(0);
                return;
            }
            return;
        }
        this.llKtStrength.setVisibility(0);
        this.llLmLatitude.setVisibility(0);
        this.tvKtStrengthTip.setVisibility(0);
        this.tvLmLatitudeTip.setVisibility(0);
        if (zbType != 2) {
            this.tvKtQdTz.setText("蓝幕抠图强度调整");
            this.tvKtScTz.setText("蓝幕色差调整");
            this.tvLmLatitudeTip.setText("如果抠图效果不好，可能是蓝幕颜色偏浅就调小或偏深就调大");
            this.tvKtStrengthNum.setText(this.m.getKtLanMuStrength() + "");
            this.seekBarKtStrength.setProgress(this.m.getKtLanMuStrength());
            this.tvLmLatitude.setText(this.m.getLanMuLatitude() + "");
            this.seekBarLmLatitude.setProgress(this.m.getLanMuLatitude() + (-20));
            return;
        }
        this.llKlanJr.setVisibility(0);
        this.tvKtQdTz.setText("绿幕抠图强度调整");
        this.tvKtScTz.setText("绿幕色差调整");
        this.tvLmLatitudeTip.setText("如果抠图效果不好，可能是绿幕颜色偏浅就调小或偏深就调大");
        this.tvKtStrengthNum.setText(this.m.getKtStrength() + "");
        this.seekBarKtStrength.setProgress(this.m.getKtStrength());
        this.tvLmLatitude.setText(this.m.getLmLatitude() + "");
        this.seekBarLmLatitude.setProgress(this.m.getLmLatitude() + (-20));
    }

    public synchronized void v0(int i2) {
        ControllerService s = ((MyApp) CommonApp.e()).s();
        if (s != null && s.v() == 1 && s.x() == 3) {
            s.C(i2);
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

    public void x0(int i2) {
        this.m.setAllVoiceNum(i2);
        this.tvAllVoiceNum.setText(String.valueOf(i2));
        this.seekBarAllVoice.setProgress(i2);
        q.a.a.c.c().l(new glide.r_.a.d.i(null, 2));
        w0('Y' + String.valueOf(i2));
    }

    public void y0(BgBean bgBean) {
        if (bgBean == null) {
            return;
        }
        if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
            this.llBgVoice.setVisibility(0);
            this.tvBgImgTip.setVisibility(8);
        } else {
            this.llBgVoice.setVisibility(8);
            this.tvBgImgTip.setVisibility(0);
        }
        if (bgBean.isBgVoiceOpen()) {
            this.tvBgVoiceDesc.setText("当前背景视频声音【已开】");
        } else {
            this.tvBgVoiceDesc.setText("当前背景视频声音【已关】");
        }
        this.sBgVoiceOpen.setChecked(bgBean.isBgVoiceOpen());
        this.tvBgVoiceNum.setText(bgBean.getBgVolume() + "");
        this.seekBarBgVoice.setProgress(bgBean.getBgVolume());
        this.sBgVoiceOpen.setOnCheckedChangeListener(new d());
        this.seekBarBgVoice.setOnSeekBarChangeListener(new e());
        q0();
    }

    public void z0(o oVar) {
        this.n = oVar;
    }
}
