package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbCutoutPop extends BasePopupWindow implements SeekBar.OnSeekBarChangeListener {
    public int k;

    @BindView(R.id.kl_adjust)
    public LinearLayout kl_adjust;
    public int l;

    @BindView(R.id.ll_djw_dpi)
    public LinearLayout ll_djw_dpi;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public d r;

    @BindView(R.id.rb_dpi_360p)
    public RadioButton rbDpi360p;

    @BindView(R.id.rb_dpi_540p)
    public RadioButton rbDpi540p;

    @BindView(R.id.rb_dpi_720p)
    public RadioButton rbDpi720p;

    @BindView(R.id.rg_dpi)
    public RadioGroup rgDpi;

    @BindView(R.id.rg_kt_color)
    public RadioGroup rg_kt_color;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rg_kt_sel;

    @BindView(R.id.seek_bar_kt_strength)
    public SeekBar seekBarKtStrength;

    @BindView(R.id.seek_bar_lm_latitude)
    public SeekBar seekBarLmLatitude;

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

    @BindView(2131365531)
    public TextView tvTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                switch (i) {
                    case R.id.rb_dpi_360p /* 2131363714 */:
                        if (ZbCutoutPop.this.r != null) {
                            ZbCutoutPop.this.r.e(1);
                            return;
                        }
                        return;
                    case R.id.rb_dpi_540p /* 2131363715 */:
                        if (ZbCutoutPop.this.r != null) {
                            ZbCutoutPop.this.r.e(2);
                            return;
                        }
                        return;
                    case R.id.rb_dpi_720p /* 2131363716 */:
                        if (ZbCutoutPop.this.r != null) {
                            ZbCutoutPop.this.r.e(3);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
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
                boolean z = true;
                switch (i) {
                    case R.id.rb_lm_kt /* 2131363746 */:
                        ZbCutoutPop.this.l0(true);
                        break;
                    case R.id.rb_lm_kt_no /* 2131363747 */:
                        ZbCutoutPop.this.l0(false);
                    default:
                        z = false;
                        break;
                }
                if (ZbCutoutPop.this.r != null) {
                    ZbCutoutPop.this.r.d(z);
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
                    case R.id.rb_kt_color_blue /* 2131363736 */:
                        ZbCutoutPop.this.q = 1;
                        ZbCutoutPop.this.tvKtQdTz.setText("抠蓝强度调整");
                        ZbCutoutPop.this.tvKtScTz.setText("蓝幕色差调整");
                        ZbCutoutPop.this.tvLmLatitudeTip.setText("如果蓝幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
                        break;
                    case R.id.rb_kt_color_green /* 2131363737 */:
                        ZbCutoutPop.this.q = 0;
                        ZbCutoutPop.this.tvKtQdTz.setText("抠绿强度调整");
                        ZbCutoutPop.this.tvKtScTz.setText("绿幕色差调整");
                        ZbCutoutPop.this.tvLmLatitudeTip.setText("如果绿幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
                        break;
                    case R.id.rb_kt_color_off /* 2131363738 */:
                        ZbCutoutPop.this.q = 3;
                        break;
                    case R.id.rb_kt_color_red /* 2131363739 */:
                        ZbCutoutPop.this.q = 2;
                        ZbCutoutPop.this.tvKtQdTz.setText("抠红强度调整");
                        ZbCutoutPop.this.tvKtScTz.setText("红幕色差调整");
                        ZbCutoutPop.this.tvLmLatitudeTip.setText("如果红幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
                        break;
                }
                if (ZbCutoutPop.this.r != null) {
                    ZbCutoutPop.this.r.c(ZbCutoutPop.this.q);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(int i);

        void b(int i);

        void c(int i);

        void d(boolean z);

        void e(int i);

        void init();
    }

    public ZbCutoutPop(Context context) {
        super(context);
        this.m = 30;
        this.n = 70;
        this.o = 30;
        this.p = 70;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        this.seekBarKtStrength.setOnSeekBarChangeListener(this);
        this.seekBarLmLatitude.setOnSeekBarChangeListener(this);
    }

    public View b() {
        View e = e(R.layout.pop_cutout_setting);
        ButterKnife.bind(this, e);
        return e;
    }

    public void h0() {
        this.rgDpi.setOnCheckedChangeListener(new a());
        this.rg_kt_sel.setOnCheckedChangeListener(new b());
        this.rg_kt_color.setOnCheckedChangeListener(new c());
    }

    public void i0(int i) {
        this.o = i;
        k0(this.q);
    }

    public void j0(int i) {
        this.p = i;
        k0(this.q);
    }

    public void k0(int i) {
        this.q = i;
        this.kl_adjust.setVisibility(0);
        int i2 = this.q;
        if (i2 == 0) {
            this.rg_kt_color.check(R.id.rb_kt_color_green);
            this.tvKtQdTz.setText("抠绿强度调整");
            this.tvKtScTz.setText("绿幕色差调整");
            this.tvLmLatitudeTip.setText("如果绿幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
            this.tvKtStrengthNum.setText(this.k + "");
            this.seekBarKtStrength.setProgress(this.k);
            this.tvLmLatitude.setText(this.l + "");
            this.seekBarLmLatitude.setProgress(this.l + (-20));
            return;
        }
        if (i2 == 1) {
            this.rg_kt_color.check(R.id.rb_kt_color_blue);
            this.tvKtQdTz.setText("抠蓝强度调整");
            this.tvKtScTz.setText("蓝幕色差调整");
            this.tvLmLatitudeTip.setText("如果蓝幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
            this.tvKtStrengthNum.setText(this.m + "");
            this.seekBarKtStrength.setProgress(this.m);
            this.tvLmLatitude.setText(this.n + "");
            this.seekBarLmLatitude.setProgress(this.n + (-20));
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return;
            }
            this.rg_kt_color.check(R.id.rb_kt_color_off);
            this.kl_adjust.setVisibility(8);
            return;
        }
        this.rg_kt_color.check(R.id.rb_kt_color_red);
        this.tvKtQdTz.setText("抠红强度调整");
        this.tvKtScTz.setText("红幕色差调整");
        this.tvLmLatitudeTip.setText("如果红幕颜色偏浅导致抠图效果不好，请尝试降低此参数");
        this.tvKtStrengthNum.setText(this.o + "");
        this.seekBarKtStrength.setProgress(this.o);
        this.tvLmLatitude.setText(this.p + "");
        this.seekBarLmLatitude.setProgress(this.p + (-20));
    }

    public void l0(boolean z) {
    }

    public void m0(int i) {
        this.m = i;
        k0(this.q);
    }

    public void n0(int i) {
        this.n = i;
        k0(this.q);
    }

    public void o0(int i) {
        if (i == 1) {
            this.ll_djw_dpi.setVisibility(0);
        } else {
            this.ll_djw_dpi.setVisibility(8);
        }
    }

    @OnClick({2131362404, R.id.tv_setting_init})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            f();
            return;
        }
        if (id != 2131365355) {
            return;
        }
        this.k = 30;
        this.l = 70;
        this.m = 30;
        this.n = 70;
        this.o = 30;
        this.p = 70;
        k0(this.q);
        d dVar = this.r;
        if (dVar != null) {
            dVar.init();
        }
        d dVar2 = this.r;
        if (dVar2 != null) {
            int i = this.q;
            if (i == 0) {
                dVar2.b(this.l);
            } else if (i == 1) {
                dVar2.b(this.n);
            } else if (i == 2) {
                dVar2.b(this.p);
            }
        }
        d dVar3 = this.r;
        if (dVar3 != null) {
            int i2 = this.q;
            if (i2 == 0) {
                dVar3.a(this.k);
            } else if (i2 == 1) {
                dVar3.a(this.m);
            } else if (i2 == 2) {
                dVar3.a(this.o);
            }
        }
        this.rbDpi540p.setChecked(true);
        d dVar4 = this.r;
        if (dVar4 != null) {
            dVar4.e(2);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            switch (seekBar.getId()) {
                case R.id.seek_bar_kt_strength /* 2131364098 */:
                    int i2 = this.q;
                    if (i2 == 0) {
                        this.k = i;
                    } else if (i2 == 1) {
                        this.m = i;
                    } else if (i2 == 2) {
                        this.o = i;
                    }
                    this.tvKtStrengthNum.setText(i + "");
                    d dVar = this.r;
                    if (dVar != null) {
                        dVar.a(i);
                        return;
                    }
                    return;
                case R.id.seek_bar_lm_latitude /* 2131364099 */:
                    int i3 = this.q;
                    if (i3 == 0) {
                        this.l = i;
                    } else if (i3 == 1) {
                        this.n = i;
                    } else if (i3 == 2) {
                        this.p = i;
                    }
                    this.tvLmLatitude.setText(i + "");
                    d dVar2 = this.r;
                    if (dVar2 != null) {
                        dVar2.b(i);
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

    public void p0(int i) {
        this.tvTitle.setText("多机位画面设置");
        this.ll_djw_dpi.setVisibility(0);
        if (i == 1) {
            this.rbDpi360p.setChecked(true);
        } else if (i == 2) {
            this.rbDpi540p.setChecked(true);
        } else {
            if (i != 3) {
                return;
            }
            this.rbDpi720p.setChecked(true);
        }
    }

    public void q0(d dVar) {
        this.r = dVar;
    }

    public void r0(int i, int i2) {
        this.k = i;
        this.l = i2;
        k0(this.q);
    }
}
