package com.luxin.yichuang.pop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.zb.ZbSettingConfig;
import com.meicam.sdk.NvsStreamingContext;
import com.six.common.pop.TipPop;
import glide.r_.a.d.p;
import glide.r_.a.n.g.s;
import java.io.File;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DjwPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener {
    public boolean k;

    @BindView(R.id.kl_adjust)
    public LinearLayout klAdjust;
    public int l;

    @BindView(R.id.ll_connect_off)
    public LinearLayout llConnectOff;

    @BindView(R.id.ll_djw_yet_connect)
    public LinearLayout llDjwYetConnect;
    public k m;
    public int n;
    public BgBean o;
    public String p;
    public boolean q;
    public int r;

    @BindView(R.id.rg_djw_tier)
    public RadioGroup rgDjwTier;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;
    public int s;

    @BindView(R.id.seek_bar_kt_strength)
    public SeekBar seekBarKtStrength;

    @BindView(R.id.seek_bar_lm_latitude)
    public SeekBar seekBarLmLatitude;

    @BindView(R.id.switch_djw_cut)
    public Switch switchDjwCut;

    @BindView(R.id.switch_djw_frame)
    public Switch switchDjwFrame;

    @BindView(R.id.switch_djw_gl_set)
    public Switch switchDjwGlSet;

    @BindView(R.id.switch_djw_hide)
    public Switch switchDjwHide;

    @BindView(R.id.switch_portrait)
    public Switch switchPortrait;
    public int t;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_camera_open)
    public TextView tvCameraOpen;

    @BindView(R.id.tv_connect2)
    public TextView tvConnect2;

    @BindView(R.id.tv_djw_cut_set)
    public TextView tvDjwCutSet;

    @BindView(R.id.tv_kt_qd_tz)
    public TextView tvKtQdTz;

    @BindView(R.id.tv_kt_sc_tz)
    public TextView tvKtScTz;

    @BindView(R.id.tv_kt_strength_num)
    public TextView tvKtStrengthNum;

    @BindView(R.id.tv_lm_latitude)
    public TextView tvLmLatitude;

    @BindView(R.id.tv_lm_latitude_tip)
    public TextView tvLmLatitudeTip;

    @BindView(R.id.tv_open_gl)
    public TextView tvOpenGl;

    @BindView(R.id.tv_screen_open)
    public TextView tvScreenOpen;

    @BindView(R.id.tv_skip_set_gl)
    public TextView tvSkipSetGl;

    @BindView(2131365531)
    public TextView tvTitle;

    @BindView(R.id.tv_wifi_ssid)
    public TextView tvWifiSsid;
    public int u;
    public int v;
    public int w;
    public int x;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends glide.w_.a.g.e {
        public a() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            DjwPop.this.n0(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (!DjwPop.this.k) {
                    DjwPop djwPop = DjwPop.this;
                    djwPop.switchDjwFrame.setChecked(djwPop.q);
                    glide.w_.a.m.b.f("请先连接多机位");
                } else {
                    DjwPop.this.q = z;
                    glide.r_.a.d.h hVar = new glide.r_.a.d.h(DjwPop.this.o, 3);
                    hVar.d(DjwPop.this.q);
                    q.a.a.c.c().l(hVar);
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
                    case R.id.rb_djw_tier_bottom /* 2131363712 */:
                        DjwPop.this.o.setDjwTier(2);
                        break;
                    case R.id.rb_djw_tier_top /* 2131363713 */:
                        DjwPop.this.o.setDjwTier(1);
                        break;
                }
                q.a.a.c.c().l(new glide.r_.a.d.h(DjwPop.this.o, 4));
                DjwPop djwPop = DjwPop.this;
                djwPop.r0(djwPop.o);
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
                int i2 = 0;
                switch (i) {
                    case R.id.rb_kh /* 2131363730 */:
                        i2 = 2;
                        break;
                    case R.id.rb_klan /* 2131363734 */:
                        i2 = 1;
                        break;
                    case R.id.rb_kt_off /* 2131363743 */:
                        i2 = 3;
                        break;
                }
                if (DjwPop.this.m != null) {
                    DjwPop.this.m.f(i2);
                }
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
                glide.w_.a.m.i.j("djw_is_gl_set", z);
                if (DjwPop.this.m != null) {
                    DjwPop.this.m.c();
                }
                DjwPop.this.A0(z);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TabLayout.OnTabSelectedListener {
        public f() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
            tab.getPosition();
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (DjwPop.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                int position = tab.getPosition();
                glide.w_.a.m.a.b("aaae", "selTabPosition:" + position);
                if (position == 0) {
                    DjwPop.this.llDjwYetConnect.setVisibility(0);
                } else if (position == 1) {
                    DjwPop.this.llDjwYetConnect.setVisibility(8);
                }
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(DjwPop.this.i(), R.style.TabSel1);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(DjwPop.this.i(), R.style.TabSelUn1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements CompoundButton.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (!DjwPop.this.k) {
                    DjwPop.this.switchDjwCut.setChecked(glide.w_.a.m.i.a("djw_is_cut"));
                    glide.w_.a.m.b.f("请先连接多机位后设置");
                    return;
                }
                glide.w_.a.m.i.j("djw_is_cut", z);
                if (z) {
                    DjwPop.this.tvDjwCutSet.setVisibility(0);
                    if (DjwPop.this.m != null) {
                        DjwPop.this.m.e(1);
                        return;
                    }
                    return;
                }
                DjwPop.this.tvDjwCutSet.setVisibility(8);
                if (DjwPop.this.m != null) {
                    DjwPop.this.m.e(0);
                }
                DjwPop djwPop = DjwPop.this;
                djwPop.switchDjwFrame.setChecked(djwPop.q);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements CompoundButton.OnCheckedChangeListener {
        public h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                glide.w_.a.m.a.a("onCheckedChanged:" + z);
                if (DjwPop.this.m != null) {
                    DjwPop.this.m.g(z);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements CompoundButton.OnCheckedChangeListener {
        public i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (z) {
                    DjwPop djwPop = DjwPop.this;
                    djwPop.l = djwPop.n;
                } else {
                    DjwPop.this.l = 1;
                }
                DjwPop.this.q0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public j() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            DjwPop.this.i().startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 201);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface k {
        void a(int i);

        void b(int i);

        void c();

        void d(boolean z);

        void e(int i);

        void f(int i);

        void g(boolean z);

        void h();

        void i(int i);
    }

    public DjwPop(Context context) {
        super(context);
        this.l = 3;
        this.n = 2;
        this.t = 30;
        this.u = 70;
        this.v = 30;
        this.w = 70;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
        this.switchDjwCut.setChecked(glide.w_.a.m.i.a("djw_is_cut"));
        if (this.switchDjwCut.isChecked()) {
            this.tvDjwCutSet.setVisibility(0);
        } else {
            this.tvDjwCutSet.setVisibility(8);
        }
        this.switchDjwFrame.setOnCheckedChangeListener(new b());
        this.rgDjwTier.setOnCheckedChangeListener(new c());
        this.rgKtSel.setOnCheckedChangeListener(new d());
        this.llDjwYetConnect.setVisibility(0);
        this.llConnectOff.setVisibility(8);
        this.tvConnect2.setVisibility(0);
        boolean a2 = glide.w_.a.m.i.a("djw_is_gl_set");
        this.switchDjwGlSet.setChecked(a2);
        A0(a2);
        this.switchDjwGlSet.setOnCheckedChangeListener(new e());
        this.seekBarKtStrength.setOnSeekBarChangeListener(this);
        this.seekBarLmLatitude.setOnSeekBarChangeListener(this);
    }

    public void A0(boolean z) {
        String[] strArr = {"多机位全局设置"};
        if (z) {
            this.tvOpenGl.setVisibility(0);
            this.tvSkipSetGl.setVisibility(0);
        } else {
            this.tvOpenGl.setVisibility(8);
            this.tvSkipSetGl.setVisibility(8);
        }
        this.tabLayout.removeAllTabs();
        for (int i2 = 0; i2 < 1; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setText(strArr[i2]);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new f());
        TabLayout.Tab tabAt2 = this.tabLayout.getTabAt(0);
        if (tabAt2.getCustomView() == null) {
            tabAt2.setCustomView(R.layout.tab_text_layout);
        }
        ((TextView) tabAt2.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(i(), R.style.TabSel1);
    }

    public final void B0() {
        TipPop tipPop = new TipPop(i());
        tipPop.l0("获取wifi名字需要开启手机位置信息，是否跳转手机设置去开启？");
        tipPop.i0("去开启");
        tipPop.p0(new j());
        tipPop.a0();
    }

    public void a0() {
        super.a0();
        n0(false);
    }

    public View b() {
        View e2 = e(R.layout.pop_djw);
        ButterKnife.bind(this, e2);
        this.switchDjwCut.setOnCheckedChangeListener(new g());
        this.switchPortrait.setOnCheckedChangeListener(new h());
        this.switchDjwHide.setOnCheckedChangeListener(new i());
        return e2;
    }

    public void f() {
        glide.w_.a.m.a.b("aaat", "dismiss_saveBg:");
        if (!TextUtils.equals(this.p, glide.w_.a.m.f.a(this.o))) {
            s.i().F(this.o);
            glide.w_.a.m.a.b("aaat", "dismiss_saveBg_ok:");
            q.a.a.c.c().l(new p("sel_pop_bgbean_refresh"));
        }
        super.f();
    }

    public final boolean m0() {
        return ((LocationManager) i().getSystemService(NvsStreamingContext.COMPILE_LOCATION)).isProviderEnabled("gps");
    }

    public void n0(boolean z) {
        WifiInfo connectionInfo = ((WifiManager) i().getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        String ssid = connectionInfo != null ? connectionInfo.getSSID() : "";
        if (TextUtils.isEmpty(ssid) || "<unknown ssid>".equalsIgnoreCase(ssid)) {
            this.tvWifiSsid.setText("WIFI名称：点击刷新获取");
            if (z) {
                glide.w_.a.m.b.f("刷新失败");
                return;
            }
            return;
        }
        String replace = ssid.replace("\"", "");
        String str = "WIFI名称：" + replace;
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(replace);
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099969)), indexOf, replace.length() + indexOf, 17);
        this.tvWifiSsid.setText(spannableString);
        if (z) {
            glide.w_.a.m.b.f("刷新成功");
        }
    }

    public void o0() {
        if (!glide.w_.a.m.e.r(i().getExternalFilesDir("djw_cut").getAbsolutePath() + File.separator + "mask.png")) {
            glide.w_.a.m.i.j("djw_is_cut", false);
        }
        this.switchDjwCut.setChecked(glide.w_.a.m.i.a("djw_is_cut"));
        if (this.switchDjwCut.isChecked()) {
            this.tvDjwCutSet.setVisibility(0);
        } else {
            this.tvDjwCutSet.setVisibility(8);
        }
    }

    @OnClick({R.id.tv_fold, R.id.tv_camera_open, R.id.tv_screen_open, R.id.tv_referrer, R.id.tv_help2, R.id.tv_connect2, R.id.ll_connect_off, R.id.tv_open_gl, R.id.tv_djw_cut_set, R.id.tv_skip_set_gl})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_connect_off /* 2131363073 */:
                k kVar = this.m;
                if (kVar != null) {
                    kVar.d(false);
                    return;
                }
                return;
            case R.id.tv_camera_open /* 2131364576 */:
                this.l = 2;
                this.n = 2;
                q0();
                return;
            case R.id.tv_connect2 /* 2131364628 */:
                k kVar2 = this.m;
                if (kVar2 != null) {
                    kVar2.d(true);
                    return;
                }
                return;
            case R.id.tv_djw_cut_set /* 2131364703 */:
                if (!this.k) {
                    glide.w_.a.m.b.f("请先连接多机位后设置");
                    return;
                }
                k kVar3 = this.m;
                if (kVar3 != null) {
                    kVar3.e(2);
                    return;
                }
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_help2 /* 2131364871 */:
                glide.r_.a.h.c.a(glide.r_.a.h.c.k);
                return;
            case R.id.tv_open_gl /* 2131365099 */:
                glide.w_.a.m.b.f("多机位已经开启关联场景\n这些设置请到“当前场景设置”内调整");
                return;
            case R.id.tv_referrer /* 2131365244 */:
                if (Build.VERSION.SDK_INT < 28) {
                    n0(true);
                    return;
                } else if (m0()) {
                    new glide.w_.a.g.c(i()).b(new a(), "android.permission.ACCESS_FINE_LOCATION");
                    return;
                } else {
                    B0();
                    return;
                }
            case R.id.tv_screen_open /* 2131365305 */:
                this.l = 3;
                this.n = 3;
                q0();
                return;
            case R.id.tv_skip_set_gl /* 2131365398 */:
                k kVar4 = this.m;
                if (kVar4 != null) {
                    kVar4.h();
                }
                f();
                return;
            default:
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        if (z) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_kt_strength /* 2131364098 */:
                    int i3 = this.x;
                    if (i3 == 0) {
                        this.r = i2;
                    } else if (i3 == 1) {
                        this.t = i2;
                    } else if (i3 == 2) {
                        this.v = i2;
                    }
                    this.tvKtStrengthNum.setText(i2 + "");
                    k kVar = this.m;
                    if (kVar != null) {
                        kVar.a(i2);
                        return;
                    }
                    return;
                case R.id.seek_bar_lm_latitude /* 2131364099 */:
                    int i4 = this.x;
                    if (i4 == 0) {
                        this.s = i2;
                    } else if (i4 == 1) {
                        this.u = i2;
                    } else if (i4 == 2) {
                        this.w = i2;
                    }
                    this.tvLmLatitude.setText(i2 + "");
                    k kVar2 = this.m;
                    if (kVar2 != null) {
                        kVar2.b(i2);
                        return;
                    }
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

    public void p0() {
        glide.w_.a.m.a.b("ddd", "refreshDjwModeUidjwType:" + this.l);
        int i2 = this.l;
        if (i2 == 1) {
            this.switchDjwHide.setChecked(false);
            return;
        }
        if (i2 == 2) {
            this.switchDjwHide.setChecked(true);
            this.tvCameraOpen.setBackgroundResource(R.drawable.shape_djw_sel_bg);
            this.tvScreenOpen.setBackgroundResource(0);
        } else {
            if (i2 != 3) {
                return;
            }
            this.switchDjwHide.setChecked(true);
            this.tvCameraOpen.setBackgroundResource(0);
            this.tvScreenOpen.setBackgroundResource(R.drawable.shape_djw_sel_bg);
        }
    }

    public final void q0() {
        k kVar = this.m;
        if (kVar != null) {
            kVar.i(this.l);
        }
    }

    public void r0(BgBean bgBean) {
        this.o = bgBean;
        if (bgBean.getDjwTier() == 0) {
            this.rgDjwTier.clearCheck();
        } else if (bgBean.getDjwTier() == 1) {
            this.rgDjwTier.check(R.id.rb_djw_tier_top);
        } else if (bgBean.getDjwTier() == 2) {
            this.rgDjwTier.check(R.id.rb_djw_tier_bottom);
        }
    }

    public void s0(k kVar) {
        this.m = kVar;
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void t0(boolean z) {
        this.k = z;
        if (!z) {
            this.tvTitle.setTextColor(Color.parseColor("#FFFFFF"));
            this.llConnectOff.setVisibility(8);
            this.tvConnect2.setVisibility(0);
            p0();
            return;
        }
        this.tvTitle.setTextColor(Color.parseColor("#34C057"));
        this.llConnectOff.setVisibility(0);
        this.tvConnect2.setVisibility(8);
        if (o()) {
            f();
        }
    }

    public void u0(int i2) {
        if (i2 == 4) {
            return;
        }
        this.klAdjust.setVisibility(0);
        this.x = i2;
        glide.w_.a.m.a.b("aaxx", "setDjwKtType:" + i2);
        if (i2 == 0) {
            this.rgKtSel.check(R.id.rb_kl);
            this.tvKtQdTz.setText("抠绿强度调整");
            this.tvKtScTz.setText("绿幕色差调整");
            this.tvLmLatitudeTip.setText("如果绿幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
            this.tvKtStrengthNum.setText(this.r + "");
            this.seekBarKtStrength.setProgress(this.r);
            this.tvLmLatitude.setText(this.s + "");
            this.seekBarLmLatitude.setProgress(this.s + (-20));
            return;
        }
        if (i2 == 1) {
            this.rgKtSel.check(R.id.rb_klan);
            this.tvKtQdTz.setText("抠蓝强度调整");
            this.tvKtScTz.setText("蓝幕色差调整");
            this.tvLmLatitudeTip.setText("如果蓝幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
            this.tvKtStrengthNum.setText(this.t + "");
            this.seekBarKtStrength.setProgress(this.t);
            this.tvLmLatitude.setText(this.u + "");
            this.seekBarLmLatitude.setProgress(this.u + (-20));
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return;
            }
            this.rgKtSel.check(R.id.rb_kt_off);
            this.klAdjust.setVisibility(8);
            return;
        }
        this.rgKtSel.check(R.id.rb_kh);
        this.tvKtQdTz.setText("抠红强度调整");
        this.tvKtScTz.setText("红幕色差调整");
        this.tvLmLatitudeTip.setText("如果红幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
        this.tvKtStrengthNum.setText(this.v + "");
        this.seekBarKtStrength.setProgress(this.v);
        this.tvLmLatitude.setText(this.w + "");
        this.seekBarLmLatitude.setProgress(this.w + (-20));
    }

    public void v0(int i2) {
        glide.w_.a.m.a.b("ddd", "setDjwTypedjwType:" + i2);
        this.l = i2;
        p0();
    }

    public void w0(BgBean bgBean) {
        this.p = glide.w_.a.m.f.a(bgBean);
        r0(bgBean);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }

    public void x0(boolean z) {
        this.q = z;
        this.switchDjwFrame.setChecked(z);
        if (this.switchDjwCut.isChecked()) {
            this.switchDjwFrame.setChecked(false);
        }
    }

    public void y0(ZbSettingConfig zbSettingConfig) {
        this.r = zbSettingConfig.getDjwKtStrength();
        this.s = zbSettingConfig.getDjwLmLatitude();
        this.t = zbSettingConfig.getDjwLanMuKtStrength();
        this.u = zbSettingConfig.getDjwLanMuLatitude();
        this.v = zbSettingConfig.getDjwHmStrength();
        this.w = zbSettingConfig.getDjwHmLatitude();
        glide.w_.a.m.a.b("aaxx", "strength:" + this.r);
        glide.w_.a.m.a.b("aaxx", "chromaticAberration:" + this.s);
        glide.w_.a.m.a.b("aaxx", "djwLanMuKtStrength:" + this.t);
        glide.w_.a.m.a.b("aaxx", "djwLanMuLatitude:" + this.u);
        glide.w_.a.m.a.b("aaxx", "djwHmKtStrength:" + this.v);
        glide.w_.a.m.a.b("aaxx", "djwHmLatitude:" + this.w);
        int i2 = this.x;
        if (i2 == 0) {
            this.tvKtStrengthNum.setText(this.r + "");
            this.seekBarKtStrength.setProgress(this.r);
            this.tvLmLatitude.setText(this.s + "");
            this.seekBarLmLatitude.setProgress(this.s + (-20));
            return;
        }
        if (i2 == 1) {
            this.tvKtStrengthNum.setText(this.t + "");
            this.seekBarKtStrength.setProgress(this.t);
            this.tvLmLatitude.setText(this.u + "");
            this.seekBarLmLatitude.setProgress(this.u + (-20));
            return;
        }
        if (i2 != 2) {
            return;
        }
        this.tvKtStrengthNum.setText(this.v + "");
        this.seekBarKtStrength.setProgress(this.v);
        this.tvLmLatitude.setText(this.w + "");
        this.seekBarLmLatitude.setProgress(this.w + (-20));
    }

    public void z0(boolean z) {
        this.switchPortrait.setChecked(z);
    }
}
