package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.graphics.Color;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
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
import com.luxin.yichuang.adapter.ControllerVoiceAdapter2;
import com.luxin.yichuang.adapter.LocusTimeSelAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerSetView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    @BindView(R.id.edit_time)
    public EditText editTime;

    /* renamed from: f, reason: collision with root package name */
    public int f219f;
    public int g;
    public int h;
    public int i;

    @BindView(R.id.iv_bg_loop_tag)
    public ImageView ivBgLoopTag;
    public int j;
    public final ControllerVoiceAdapter2 k;
    public final List<PendantTierBean> l;

    @BindView(R.id.ll_bg_set)
    public LinearLayout llBgSet;

    @BindView(R.id.ll_frames_fillet)
    public LinearLayout llFramesFillet;

    @BindView(R.id.ll_hcj_bsp)
    public LinearLayout llHcjBsp;

    @BindView(R.id.ll_hm_set)
    public LinearLayout llHmSet;

    @BindView(R.id.ll_klan_jr)
    public LinearLayout llKlanJr;

    @BindView(R.id.ll_kt_cj_kg)
    public LinearLayout llKtCjKg;

    @BindView(R.id.ll_kt_strength)
    public LinearLayout llKtStrength;

    @BindView(R.id.ll_lm_latitude)
    public LinearLayout llLmLatitude;

    @BindView(R.id.ll_protect_area_container)
    public LinearLayout llProtectAreaContainer;

    @BindView(R.id.ll_rx_set)
    public LinearLayout llRxSet;

    @BindView(R.id.ll_set_bg_loop_time)
    public LinearLayout llSetBgLoopTime;

    @BindView(R.id.ll_voice_set)
    public LinearLayout llVoiceSet;

    @BindView(R.id.ll_wlm_kt_jq)
    public LinearLayout llWlmKtJq;
    public int m;
    public List<String> n;
    public final LinearLayoutManager o;
    public boolean p;
    public String q;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    @BindView(R.id.rg_camera_front_back)
    public RadioGroup rgCameraFrontBack;

    @BindView(R.id.rg_kt_dpi)
    public RadioGroup rgKtDpi;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;

    @BindView(R.id.rg_zt_loop_mode)
    public RadioGroup rgZtLoopMode;

    @BindView(R.id.rl_tip)
    public RelativeLayout rlTip;

    @BindView(R.id.rv_voice)
    public RecyclerView rvVoice;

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

    @BindView(R.id.tv_kt_qd_tz)
    public TextView tvKtQdTz;

    @BindView(R.id.tv_kt_sc_tz)
    public TextView tvKtScTz;

    @BindView(R.id.tv_kt_strength_num)
    public TextView tvKtStrengthNum;

    @BindView(R.id.tv_lm_latitude)
    public TextView tvLmLatitude;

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

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(R.id.tv_voice_all)
    public TextView tvVoiceAll;

    @BindView(R.id.tv_voice_tip)
    public TextView tvVoiceTip;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<PendantTierBean>> {
        public a(ControllerSetView controllerSetView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements RadioGroup.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_close_kt /* 2131363699 */:
                        ControllerSetView.this.k(114);
                        return;
                    case R.id.rb_intelligence_kt /* 2131363729 */:
                        ControllerSetView.this.k(112);
                        return;
                    case R.id.rb_lanm_kt /* 2131363745 */:
                        ControllerSetView.this.k(116);
                        return;
                    case R.id.rb_lm_kt /* 2131363746 */:
                        ControllerSetView.this.k(113);
                        return;
                    default:
                        return;
                }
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
                    case R.id.rb_kt_dpi1080 /* 2131363740 */:
                        ControllerSetView.this.l("Z0012");
                        return;
                    case R.id.rb_kt_dpi2k /* 2131363741 */:
                        ControllerSetView.this.l("Z0013");
                        return;
                    case R.id.rb_kt_dpi720 /* 2131363742 */:
                        ControllerSetView.this.l("Z0011");
                        return;
                    default:
                        return;
                }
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
                    case R.id.rb_camera_back /* 2131363697 */:
                        ControllerSetView.this.l("Z0015");
                        return;
                    case R.id.rb_camera_front /* 2131363698 */:
                        ControllerSetView.this.l("Z0014");
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements ControllerVoiceAdapter2.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerSetView.this.k(620);
            }
        }

        public e() {
        }

        @Override // com.luxin.yichuang.adapter.ControllerVoiceAdapter2.b
        public void a(boolean z, String str, PendantCustomEntity pendantCustomEntity) {
            if (TextUtils.equals("背景", str)) {
                ControllerSetView.this.k(110);
                return;
            }
            if (TextUtils.equals("音效", str)) {
                return;
            }
            if (TextUtils.equals("前景", str)) {
                ControllerSetView.this.k(225);
                return;
            }
            ControllerSetView.this.l(6 + glide.w_.a.m.f.a(pendantCustomEntity));
            ControllerSetView.this.rvVoice.postDelayed(new a(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerSetView.this.k(618);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ControllerSetView.this.k(619);
            }
        }

        public f() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(view.getContext(), 90);
            String tierName = ((PendantTierBean) ControllerSetView.this.k.getItem(i)).getTierName();
            PendantCustomEntity usePendantCustomEntity = ((PendantTierBean) ControllerSetView.this.k.getItem(i)).getUsePendantCustomEntity();
            int id = view.getId();
            if (id == 2131362879) {
                if (TextUtils.equals("背景", tierName)) {
                    ControllerSetView.this.k(220);
                    return;
                }
                if (TextUtils.equals("音效", tierName)) {
                    ControllerSetView.this.k(230);
                    return;
                }
                if (TextUtils.equals("前景", tierName)) {
                    ControllerSetView.this.k(223);
                    return;
                }
                ControllerSetView.this.l(6 + glide.w_.a.m.f.a(usePendantCustomEntity));
                ControllerSetView.this.rvVoice.postDelayed(new a(), 120L);
                return;
            }
            if (id != 2131362882) {
                return;
            }
            if (TextUtils.equals("背景", tierName)) {
                ControllerSetView.this.k(221);
                return;
            }
            if (TextUtils.equals("音效", tierName)) {
                ControllerSetView.this.k(231);
                return;
            }
            if (TextUtils.equals("前景", tierName)) {
                ControllerSetView.this.k(224);
                return;
            }
            ControllerSetView.this.l(6 + glide.w_.a.m.f.a(usePendantCustomEntity));
            ControllerSetView.this.rvVoice.postDelayed(new b(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends RecyclerView.OnScrollListener {
        public g() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            int height;
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (height = recyclerView.getHeight()) == 0) {
                return;
            }
            int i2 = height / 2;
            glide.w_.a.m.a.b("aaae", "centerPosition:" + ControllerSetView.this.m);
            if (ControllerSetView.this.o.findViewByPosition(ControllerSetView.this.m) != null) {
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
            int findFirstVisibleItemPosition = ControllerSetView.this.o.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = ControllerSetView.this.o.findLastVisibleItemPosition();
            glide.w_.a.m.a.b("aaac", "firstItemPosition:" + findFirstVisibleItemPosition);
            glide.w_.a.m.a.b("aaac", "lastItemPosition:" + findLastVisibleItemPosition);
            int i4 = (findLastVisibleItemPosition - findFirstVisibleItemPosition) + 1;
            glide.w_.a.m.a.b("aaac", "childCount:" + i4);
            ControllerSetView.this.m = (i4 / 2) + findFirstVisibleItemPosition;
            glide.w_.a.m.a.b("aaac", "centerPosition:" + ControllerSetView.this.m);
            for (int i5 = 0; i5 < i4; i5++) {
                View findViewByPosition = ControllerSetView.this.o.findViewByPosition(findFirstVisibleItemPosition + i5);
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
            View findViewByPosition2 = ControllerSetView.this.o.findViewByPosition(ControllerSetView.this.m);
            if (findViewByPosition2 != null) {
                TextView textView3 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_num);
                TextView textView4 = (TextView) findViewByPosition2.findViewById(R.id.tv_time_s);
                textView3.setTextColor(Color.parseColor("#000000"));
                textView4.setTextColor(Color.parseColor("#000000"));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements RadioGroup.OnCheckedChangeListener {
        public h() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_zt_loop_order /* 2131363782 */:
                        ControllerSetView.this.c = 0;
                        return;
                    case R.id.rb_zt_loop_random /* 2131363783 */:
                        ControllerSetView.this.c = 1;
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerSetView.this.recyclerView.scrollBy(0, 0);
            View findViewByPosition = ControllerSetView.this.o.findViewByPosition(ControllerSetView.this.o.findFirstVisibleItemPosition() + 1);
            if (findViewByPosition != null) {
                ControllerSetView.this.recyclerView.scrollBy(0, findViewByPosition.getHeight() * (this.a - 2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements InputFilter {
        public j(ControllerSetView controllerSetView) {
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

    public ControllerSetView(@NonNull Context context) {
        this(context, null);
    }

    public final void h() {
        this.tvSetBg.setBackgroundResource(0);
        this.tvSetRx.setBackgroundResource(0);
        this.tvSetHm.setBackgroundResource(0);
        this.tvSetVoice.setBackgroundResource(0);
        this.llBgSet.setVisibility(8);
        this.llRxSet.setVisibility(8);
        this.llHmSet.setVisibility(8);
        this.llVoiceSet.setVisibility(8);
    }

    public final void i() {
        this.tvBgVagueLevel0.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel1.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel2.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel3.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel4.setBackgroundResource(R.drawable.shape_white30_r5);
        this.tvBgVagueLevel5.setBackgroundResource(R.drawable.shape_white30_r5);
    }

    public final void j() {
        this.llKtStrength.setVisibility(8);
        this.llLmLatitude.setVisibility(8);
        this.llKlanJr.setVisibility(8);
        this.llWlmKtJq.setVisibility(8);
        this.llProtectAreaContainer.setVisibility(4);
        this.tvRxEdgeCropNum.setText(String.valueOf(this.h));
        int i2 = this.i;
        if (i2 == 2 || i2 == 4) {
            this.llKtStrength.setVisibility(0);
            this.llLmLatitude.setVisibility(0);
            if (this.i == 2) {
                this.llKlanJr.setVisibility(0);
                this.tvKtQdTz.setText("绿幕抠图强度调整");
                this.tvKtScTz.setText("绿幕色差调整");
                this.tvKtStrengthNum.setText(String.valueOf(this.d));
                this.tvLmLatitude.setText(String.valueOf(this.e));
                this.llProtectAreaContainer.setVisibility(0);
            } else {
                this.tvKtQdTz.setText("蓝幕抠图强度调整");
                this.tvKtScTz.setText("蓝幕色差调整");
                this.tvKtStrengthNum.setText(String.valueOf(this.f219f));
                this.tvLmLatitude.setText(String.valueOf(this.g));
            }
        } else if (i2 == 3) {
            this.llWlmKtJq.setVisibility(0);
        }
        setIsIos(this.p);
    }

    public final void k(int i2) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i2);
        }
    }

    public final void l(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public final void m() {
        String str;
        String str2;
        int i2 = this.a / 1000;
        if (i2 > 0) {
            str = "/" + i2 + "秒";
        } else {
            str = "/素材时长";
        }
        if (this.b == 0) {
            str2 = "顺序换场景" + str;
        } else {
            str2 = "随机换场景" + str;
        }
        this.tvLoopTypeTime.setText(str2);
    }

    public final void n(int i2) {
        i();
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

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            switch (compoundButton.getId()) {
                case R.id.switch_compare /* 2131364169 */:
                    StringBuilder sb = new StringBuilder();
                    sb.append("Z00");
                    sb.append(z ? "20" : "21");
                    l(sb.toString());
                    return;
                case R.id.switch_frames_fillet /* 2131364178 */:
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Z00");
                    sb2.append(z ? "16" : "17");
                    l(sb2.toString());
                    return;
                case R.id.switch_frames_mirror /* 2131364179 */:
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Z00");
                    sb3.append(z ? "18" : "19");
                    l(sb3.toString());
                    return;
                case R.id.switch_gj_yjz /* 2131364181 */:
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Z00");
                    sb4.append(z ? "47" : "48");
                    l(sb4.toString());
                    return;
                case R.id.switch_kt_cj_kg /* 2131364184 */:
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Z00");
                    sb5.append(z ? "38" : "39");
                    l(sb5.toString());
                    return;
                case R.id.switch_kt_reinforce /* 2131364185 */:
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("Z00");
                    sb6.append(z ? "36" : "37");
                    l(sb6.toString());
                    return;
                case R.id.switch_lso_protect_area /* 2131364186 */:
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("Z00");
                    sb7.append(z ? "40" : "41");
                    l(sb7.toString());
                    return;
                case R.id.switch_rx_show_hide /* 2131364193 */:
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("Z00");
                    sb8.append(z ? "49" : "50");
                    l(sb8.toString());
                    return;
                case R.id.switch_rx_wz_follow /* 2131364194 */:
                    k(z ? 700 : 701);
                    return;
                case R.id.switch_show_16bi9 /* 2131364199 */:
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("Z00");
                    sb9.append(z ? "22" : "23");
                    l(sb9.toString());
                    return;
                case R.id.switch_show_yqm /* 2131364200 */:
                    k(348);
                    return;
                case R.id.switch_theme_auto_play /* 2131364201 */:
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append("Z00");
                    sb10.append(z ? "5" : "6");
                    l(sb10.toString());
                    return;
                case R.id.switch_voice /* 2131364202 */:
                    if (z) {
                        k(349);
                        return;
                    } else {
                        k(350);
                        return;
                    }
                case R.id.switch_voice_change_alarm /* 2131364203 */:
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append("Z00");
                    sb11.append(z ? "44" : "45");
                    l(sb11.toString());
                    return;
                case R.id.switch_wlm_kt_jq /* 2131364204 */:
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append("Z00");
                    sb12.append(z ? "42" : "43");
                    l(sb12.toString());
                    return;
                default:
                    return;
            }
        }
    }

    @OnClick({R.id.tv_set_bg, R.id.tv_set_rx, R.id.tv_set_hm, R.id.tv_set_voice, R.id.iv_init_bg_set, R.id.tv_loop_type_time_set, R.id.tv_bg_vague_level0, R.id.tv_bg_vague_level1, R.id.tv_bg_vague_level2, R.id.tv_bg_vague_level3, R.id.tv_bg_vague_level4, R.id.tv_bg_vague_level5, R.id.iv_zb_setting_frames_init, R.id.iv_kt_qd_sub, R.id.iv_kt_qd_add, R.id.iv_kt_sc_sub, R.id.iv_kt_sc_add, R.id.iv_rx_edge_crop_sub, R.id.iv_rx_edge_crop_add, R.id.iv_init_hm_set, R.id.iv_all_voice_sub, R.id.iv_all_voice_add, R.id.tv_voice_all_help, R.id.iv_sound_effect_sub, R.id.iv_sound_effect_add, R.id.tv_loop_set_cancel, R.id.tv_loop_set_affirm, R.id.tv_tip_affirm})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        switch (view.getId()) {
            case R.id.iv_all_voice_add /* 2131362358 */:
                int i2 = this.j;
                if (i2 == 100) {
                    return;
                }
                if (i2 <= 10) {
                    this.j = i2 + 1;
                } else {
                    this.j = i2 + 10;
                }
                if (this.j > 100) {
                    this.j = 100;
                }
                l('Y' + String.valueOf(this.j));
                return;
            case R.id.iv_all_voice_sub /* 2131362359 */:
                int i3 = this.j;
                if (i3 == 0) {
                    return;
                }
                if (i3 <= 10) {
                    this.j = i3 - 1;
                } else {
                    this.j = i3 - 10;
                }
                if (this.j < 0) {
                    this.j = 0;
                }
                l('Y' + String.valueOf(this.j));
                return;
            case R.id.iv_init_bg_set /* 2131362547 */:
                l("Z001");
                return;
            case R.id.iv_init_hm_set /* 2131362548 */:
                l("Z0010");
                return;
            case R.id.iv_kt_qd_add /* 2131362564 */:
                if (this.i == 2) {
                    this.d += 5;
                    l("Z0031_" + this.d);
                }
                if (this.i == 4) {
                    this.f219f += 5;
                    l("Z0033_" + this.f219f);
                    return;
                }
                return;
            case R.id.iv_kt_qd_sub /* 2131362565 */:
                if (this.i == 2) {
                    this.d -= 5;
                    l("Z0031_" + this.d);
                }
                if (this.i == 4) {
                    this.f219f -= 5;
                    l("Z0033_" + this.f219f);
                    return;
                }
                return;
            case R.id.iv_kt_sc_add /* 2131362566 */:
                if (this.i == 2) {
                    this.e += 5;
                    l("Z0032_" + this.e);
                }
                if (this.i == 4) {
                    this.g += 5;
                    l("Z0034_" + this.g);
                    return;
                }
                return;
            case R.id.iv_kt_sc_sub /* 2131362567 */:
                if (this.i == 2) {
                    this.e -= 5;
                    l("Z0032_" + this.e);
                }
                if (this.i == 4) {
                    this.g -= 5;
                    l("Z0034_" + this.g);
                    return;
                }
                return;
            case R.id.iv_rx_edge_crop_add /* 2131362697 */:
                this.h += 5;
                l("Z0035_" + this.h);
                return;
            case R.id.iv_rx_edge_crop_sub /* 2131362698 */:
                this.h -= 5;
                l("Z0035_" + this.h);
                return;
            case R.id.iv_sound_effect_add /* 2131362752 */:
                k(230);
                return;
            case R.id.iv_sound_effect_sub /* 2131362753 */:
                k(231);
                return;
            case R.id.iv_zb_setting_frames_init /* 2131362908 */:
                l("Z0030");
                return;
            case R.id.tv_bg_vague_level0 /* 2131364385 */:
                l("Z002_0");
                return;
            case R.id.tv_bg_vague_level1 /* 2131364386 */:
                l("Z002_1");
                return;
            case R.id.tv_bg_vague_level2 /* 2131364387 */:
                l("Z002_2");
                return;
            case R.id.tv_bg_vague_level3 /* 2131364388 */:
                l("Z002_3");
                return;
            case R.id.tv_bg_vague_level4 /* 2131364389 */:
                l("Z002_4");
                return;
            case R.id.tv_bg_vague_level5 /* 2131364390 */:
                l("Z002_5");
                return;
            case R.id.tv_loop_set_affirm /* 2131365020 */:
                String obj = this.editTime.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    int size = this.n.size();
                    int i4 = this.m;
                    if (size > i4) {
                        obj = this.n.get(i4);
                    }
                }
                if (TextUtils.isEmpty(obj)) {
                    glide.w_.a.m.b.f("请输入时长");
                    return;
                }
                long parseFloat = TextUtils.equals("按素材时长", obj) ? -1L : Float.parseFloat(obj) * 1000.0f;
                if (this.c != this.b) {
                    l("Z003_" + this.c);
                }
                if (parseFloat != this.a) {
                    l("Z004_" + parseFloat);
                }
                this.llSetBgLoopTime.setVisibility(8);
                return;
            case R.id.tv_loop_set_cancel /* 2131365021 */:
                this.llSetBgLoopTime.setVisibility(8);
                return;
            case R.id.tv_loop_type_time_set /* 2131365025 */:
                if (!glide.w_.a.b.b.a && !glide.w_.a.b.b.f416f) {
                    q.a.a.c.c().l(new glide.r_.a.d.j("需要直播端账号开通超级会员才可使用"));
                    return;
                }
                this.llSetBgLoopTime.setVisibility(0);
                int i5 = this.a;
                if (i5 == 0) {
                    setTimeIndex("按素材时长");
                    return;
                } else {
                    setTimeIndex(String.valueOf(i5 / 1000));
                    return;
                }
            case R.id.tv_set_bg /* 2131365340 */:
                if (this.llSetBgLoopTime.getVisibility() == 0 || this.rlTip.getVisibility() == 0) {
                    return;
                }
                h();
                this.tvSetBg.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llBgSet.setVisibility(0);
                this.q = "背景";
                l("Z0046_" + this.q);
                return;
            case R.id.tv_set_hm /* 2131365344 */:
                if (this.llSetBgLoopTime.getVisibility() == 0 || this.rlTip.getVisibility() == 0) {
                    return;
                }
                h();
                this.tvSetHm.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llHmSet.setVisibility(0);
                this.q = "画面";
                l("Z0046_" + this.q);
                return;
            case R.id.tv_set_rx /* 2131365348 */:
                if (this.llSetBgLoopTime.getVisibility() == 0 || this.rlTip.getVisibility() == 0) {
                    return;
                }
                h();
                this.tvSetRx.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llRxSet.setVisibility(0);
                this.q = "人像";
                l("Z0046_" + this.q);
                return;
            case R.id.tv_set_voice /* 2131365352 */:
                if (this.llSetBgLoopTime.getVisibility() == 0 || this.rlTip.getVisibility() == 0) {
                    return;
                }
                h();
                this.tvSetVoice.setBackgroundResource(R.drawable.shape_djw_sel_bg);
                this.llVoiceSet.setVisibility(0);
                this.q = "声音";
                l("Z0046_" + this.q);
                return;
            case R.id.tv_tip_affirm /* 2131365526 */:
                this.rlTip.setVisibility(8);
                return;
            case R.id.tv_voice_all_help /* 2131365633 */:
                this.tvTipContent.setText("总音量控制的素材 包括 \n1-背景视频素材 \n2-挂件视频素材 \n3-音乐与音效的声音大小\n\n如果总音量设置为50\n则每个素材的音量会自动下降50%\n如果总音量设置为20\n则每个素材的音量自动下降80%\n\n每个素材基于总音量 下调后的音量 ，可以在每个素材上单独设置音量大小");
                this.rlTip.setVisibility(0);
                return;
            default:
                return;
        }
    }

    public void setData(int i2) {
        this.n.clear();
        if (i2 != 0 && i2 != 1 && i2 == 2) {
            this.n.add("");
            this.n.add("");
            this.n.add("按素材时长");
            this.n.add("3");
            this.n.add("4");
            this.n.add("5");
            this.n.add("6");
            this.n.add("7");
            this.n.add("8");
            this.n.add("9");
            this.n.add("10");
            this.n.add("12");
            this.n.add("15");
            this.n.add("20");
            this.n.add("25");
            this.n.add("30");
            this.n.add("");
            this.n.add("");
        }
    }

    public void setInputNum() {
        this.editTime.setInputType(8194);
        this.editTime.setFilters(new InputFilter[]{new j(this)});
    }

    public void setIsIos(boolean z) {
        this.p = z;
        if (z) {
            this.llWlmKtJq.setVisibility(8);
            this.llKlanJr.setVisibility(8);
            this.llKtCjKg.setVisibility(8);
            this.llProtectAreaContainer.setVisibility(8);
            this.llFramesFillet.setVisibility(8);
            this.llHcjBsp.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0477, code lost:
    
        if (r10.equals("背景") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x040f, code lost:
    
        if (r1.equals("6") == false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setLiveCmdEvent(glide.r_.a.d.w r17) {
        /*
            Method dump skipped, instructions count: 1786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.controller.ControllerSetView.setLiveCmdEvent(glide.r_.a.d.w):void");
    }

    public void setTimeIndex(String str) {
        int indexOf = this.n.indexOf(str);
        glide.w_.a.m.a.b("aaat", "time:" + str + ",index:" + indexOf);
        if (indexOf <= 1) {
            return;
        }
        this.recyclerView.post(new i(indexOf));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        this.ivBgLoopTag.setImageResource(R.drawable.icon_menu_s_vip_tag);
        if (glide.w_.a.b.b.a || !glide.w_.a.b.b.f416f) {
            return;
        }
        this.ivBgLoopTag.setImageResource(R.drawable.icon_new_ty_tag);
    }

    public ControllerSetView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerSetView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.d = 50;
        this.e = 60;
        this.f219f = 50;
        this.g = 60;
        this.h = 0;
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.n = new ArrayList();
        this.q = "背景";
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_set, (ViewGroup) this, true));
        this.llSetBgLoopTime.setVisibility(8);
        this.rlTip.setVisibility(8);
        h();
        this.tvSetBg.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        this.llBgSet.setVisibility(0);
        i();
        this.switchThemeAutoPlay.setOnCheckedChangeListener(this);
        this.switchGjYjz.setOnCheckedChangeListener(this);
        this.rgKtSel.setOnCheckedChangeListener(new b());
        this.switchWlmKtJq.setOnCheckedChangeListener(this);
        this.switchRxWzFollow.setOnCheckedChangeListener(this);
        this.switchKtReinforce.setOnCheckedChangeListener(this);
        this.switchRxShowHide.setOnCheckedChangeListener(this);
        this.switchKtCjKg.setOnCheckedChangeListener(this);
        this.switchLSOProtectArea.setOnCheckedChangeListener(this);
        this.switchFramesFillet.setOnCheckedChangeListener(this);
        this.switchFramesMirror.setOnCheckedChangeListener(this);
        this.switchCompare.setOnCheckedChangeListener(this);
        this.switchShow16bi9.setOnCheckedChangeListener(this);
        this.switchShowYqm.setOnCheckedChangeListener(this);
        this.rgKtDpi.setOnCheckedChangeListener(new c());
        this.rgCameraFrontBack.setOnCheckedChangeListener(new d());
        this.switchVoice.setOnCheckedChangeListener(this);
        this.switchVoiceChangeAlarm.setOnCheckedChangeListener(this);
        this.rvVoice.setLayoutManager(new LinearLayoutManager(getContext()));
        this.rvVoice.setItemAnimator((RecyclerView.ItemAnimator) null);
        ControllerVoiceAdapter2 controllerVoiceAdapter2 = new ControllerVoiceAdapter2(arrayList);
        this.k = controllerVoiceAdapter2;
        controllerVoiceAdapter2.e(new e());
        controllerVoiceAdapter2.addChildClickViewIds(new int[]{R.id.iv_voice_add, R.id.iv_voice_sub});
        controllerVoiceAdapter2.setOnItemChildClickListener(new f());
        this.rvVoice.setAdapter(controllerVoiceAdapter2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.o = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.addOnScrollListener(new g());
        setData(2);
        this.recyclerView.setAdapter(new LocusTimeSelAdapter(this.n));
        setInputNum();
        this.rgZtLoopMode.setOnCheckedChangeListener(new h());
    }
}
