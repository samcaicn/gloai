package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.net.requestBean.SetTimeOutBean;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TyTimeSetActivity extends BaseActivity {
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m = -1;

    @BindView(R.id.rb_auto_sq)
    public RadioButton rbAutoSq;

    @BindView(R.id.rb_dao_ru_pt_vip15)
    public RadioButton rbDaoRuPtVip15;

    @BindView(R.id.rb_dao_ru_pt_vip3)
    public RadioButton rbDaoRuPtVip3;

    @BindView(R.id.rb_dao_ru_pt_vip30)
    public RadioButton rbDaoRuPtVip30;

    @BindView(R.id.rb_dao_ru_pt_vip5)
    public RadioButton rbDaoRuPtVip5;

    @BindView(R.id.rb_dao_ru_pt_vip7)
    public RadioButton rbDaoRuPtVip7;

    @BindView(R.id.rb_dao_ru_pt_vip_bx)
    public RadioButton rbDaoRuPtVipBx;

    @BindView(R.id.rb_dao_ru_ty_vip15)
    public RadioButton rbDaoRuTyVip15;

    @BindView(R.id.rb_dao_ru_ty_vip3)
    public RadioButton rbDaoRuTyVip3;

    @BindView(R.id.rb_dao_ru_ty_vip30)
    public RadioButton rbDaoRuTyVip30;

    @BindView(R.id.rb_dao_ru_ty_vip5)
    public RadioButton rbDaoRuTyVip5;

    @BindView(R.id.rb_dao_ru_ty_vip7)
    public RadioButton rbDaoRuTyVip7;

    @BindView(R.id.rb_dao_ru_ty_vip_bx)
    public RadioButton rbDaoRuTyVipBx;

    @BindView(R.id.rb_gn_pt_vip15)
    public RadioButton rbGnPtVip15;

    @BindView(R.id.rb_gn_pt_vip3)
    public RadioButton rbGnPtVip3;

    @BindView(R.id.rb_gn_pt_vip5)
    public RadioButton rbGnPtVip5;

    @BindView(R.id.rb_gn_pt_vip7)
    public RadioButton rbGnPtVip7;

    @BindView(R.id.rb_gn_ty_vip15)
    public RadioButton rbGnTyVip15;

    @BindView(R.id.rb_gn_ty_vip3)
    public RadioButton rbGnTyVip3;

    @BindView(R.id.rb_gn_ty_vip5)
    public RadioButton rbGnTyVip5;

    @BindView(R.id.rb_gn_ty_vip7)
    public RadioButton rbGnTyVip7;

    @BindView(R.id.rb_sc_pt_vip15)
    public RadioButton rbScPtVip15;

    @BindView(R.id.rb_sc_pt_vip3)
    public RadioButton rbScPtVip3;

    @BindView(R.id.rb_sc_pt_vip30)
    public RadioButton rbScPtVip30;

    @BindView(R.id.rb_sc_pt_vip5)
    public RadioButton rbScPtVip5;

    @BindView(R.id.rb_sc_pt_vip7)
    public RadioButton rbScPtVip7;

    @BindView(R.id.rb_sc_pt_vip_bx)
    public RadioButton rbScPtVipBx;

    @BindView(R.id.rb_sc_ty_vip15)
    public RadioButton rbScTyVip15;

    @BindView(R.id.rb_sc_ty_vip3)
    public RadioButton rbScTyVip3;

    @BindView(R.id.rb_sc_ty_vip30)
    public RadioButton rbScTyVip30;

    @BindView(R.id.rb_sc_ty_vip5)
    public RadioButton rbScTyVip5;

    @BindView(R.id.rb_sc_ty_vip7)
    public RadioButton rbScTyVip7;

    @BindView(R.id.rb_sc_ty_vip_bx)
    public RadioButton rbScTyVipBx;

    @BindView(R.id.rb_sd_sq)
    public RadioButton rbSdSq;

    @BindView(R.id.rg_dao_ru_pt_vip1)
    public RadioGroup rgDaoRuPtVip1;

    @BindView(R.id.rg_dao_ru_pt_vip2)
    public RadioGroup rgDaoRuPtVip2;

    @BindView(R.id.rg_dao_ru_ty_vip1)
    public RadioGroup rgDaoRuTyVip1;

    @BindView(R.id.rg_dao_ru_ty_vip2)
    public RadioGroup rgDaoRuTyVip2;

    @BindView(R.id.rg_gn_pt_vip)
    public RadioGroup rgGnPtVip;

    @BindView(R.id.rg_gn_ty_vip)
    public RadioGroup rgGnTyVip;

    @BindView(R.id.rg_sc_pt_vip1)
    public RadioGroup rgScPtVip1;

    @BindView(R.id.rg_sc_pt_vip2)
    public RadioGroup rgScPtVip2;

    @BindView(R.id.rg_sc_ty_vip1)
    public RadioGroup rgScTyVip1;

    @BindView(R.id.rg_sc_ty_vip2)
    public RadioGroup rgScTyVip2;

    @BindView(R.id.rg_sq)
    public RadioGroup rgSq;

    @BindView(R.id.tv_dao_ru_pt_vip_ty_day)
    public TextView tvDaoRuPtVipTyDay;

    @BindView(R.id.tv_dao_ru_ty_vip_ty_day)
    public TextView tvDaoRuTyVipTyDay;

    @BindView(R.id.tv_gn_pt_vip_ty_day)
    public TextView tvGnPtVipTyDay;

    @BindView(R.id.tv_gn_ty_vip_ty_day)
    public TextView tvGnTyVipTyDay;

    @BindView(R.id.tv_sc_pt_vip_ty_day)
    public TextView tvScPtVipTyDay;

    @BindView(R.id.tv_sc_ty_vip_ty_day)
    public TextView tvScTyVipTyDay;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rbGnPtVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnPtVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnPtVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnPtVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
                switch (i) {
                    case R.id.rb_gn_pt_vip15 /* 2131363721 */:
                        TyTimeSetActivity.this.i = 15;
                        TyTimeSetActivity.this.rbGnPtVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_pt_vip3 /* 2131363722 */:
                        TyTimeSetActivity.this.i = 3;
                        TyTimeSetActivity.this.rbGnPtVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_pt_vip5 /* 2131363723 */:
                        TyTimeSetActivity.this.i = 5;
                        TyTimeSetActivity.this.rbGnPtVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_pt_vip7 /* 2131363724 */:
                        TyTimeSetActivity.this.i = 7;
                        TyTimeSetActivity.this.rbGnPtVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvGnPtVipTyDay.setText(TyTimeSetActivity.this.i + "天");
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
                TyTimeSetActivity.this.rbGnTyVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnTyVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnTyVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbGnTyVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
                switch (i) {
                    case R.id.rb_gn_ty_vip15 /* 2131363725 */:
                        TyTimeSetActivity.this.j = 15;
                        TyTimeSetActivity.this.rbGnTyVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_ty_vip3 /* 2131363726 */:
                        TyTimeSetActivity.this.j = 3;
                        TyTimeSetActivity.this.rbGnTyVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_ty_vip5 /* 2131363727 */:
                        TyTimeSetActivity.this.j = 5;
                        TyTimeSetActivity.this.rbGnTyVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_gn_ty_vip7 /* 2131363728 */:
                        TyTimeSetActivity.this.j = 7;
                        TyTimeSetActivity.this.rbGnTyVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvGnTyVipTyDay.setText(TyTimeSetActivity.this.j + "天");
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
                TyTimeSetActivity.this.rbAutoSq.setTextColor(glide.w_.a.m.c.p(2131099808));
                TyTimeSetActivity.this.rbSdSq.setTextColor(glide.w_.a.m.c.p(2131099808));
                if (i == 2131363694) {
                    TyTimeSetActivity.this.m = 0;
                    TyTimeSetActivity.this.rbAutoSq.setTextColor(glide.w_.a.m.c.p(2131099838));
                } else {
                    if (i != 2131363766) {
                        return;
                    }
                    TyTimeSetActivity.this.m = 1;
                    TyTimeSetActivity.this.rbSdSq.setTextColor(glide.w_.a.m.c.p(2131099838));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<String>> {
        public d(TyTimeSetActivity tyTimeSetActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.b.f("设置体验期成功");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TyTimeSetActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "会员权益对比_链接：" + value123);
            if (TextUtils.isEmpty(value123)) {
                return;
            }
            var r4 = TyTimeSetActivity.this;
            r4.l();
            WebViewActivity.d0(r4, "会员权益对比", value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<SetTimeOutBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<SetTimeOutBean> baseObjectResponse) {
            SetTimeOutBean data = baseObjectResponse.getData();
            TyTimeSetActivity.this.g = data.getTimeOutDayPutong();
            TyTimeSetActivity.this.h = data.getTimeOutDayTeyao();
            TyTimeSetActivity.this.i = data.getGongnengOutDayPutong();
            TyTimeSetActivity.this.j = data.getGongnengOutDayTeyao();
            TyTimeSetActivity.this.k = data.getDaoruTimeOutTy();
            TyTimeSetActivity.this.l = data.getDaoruTimeOutPt();
            TyTimeSetActivity.this.m = data.getSwitch1();
            int i = TyTimeSetActivity.this.k;
            if (i == 3) {
                TyTimeSetActivity.this.rgDaoRuTyVip1.check(R.id.rb_dao_ru_ty_vip3);
            } else if (i == 5) {
                TyTimeSetActivity.this.rgDaoRuTyVip1.check(R.id.rb_dao_ru_ty_vip5);
            } else if (i == 7) {
                TyTimeSetActivity.this.rgDaoRuTyVip1.check(R.id.rb_dao_ru_ty_vip7);
            } else if (i == 15) {
                TyTimeSetActivity.this.rgDaoRuTyVip1.check(R.id.rb_dao_ru_ty_vip15);
            } else if (i == 30) {
                TyTimeSetActivity.this.rgDaoRuTyVip2.check(R.id.rb_dao_ru_ty_vip30);
            } else if (i == 10000) {
                TyTimeSetActivity.this.rgDaoRuTyVip2.check(R.id.rb_dao_ru_ty_vip_bx);
            }
            TyTimeSetActivity.this.tvDaoRuTyVipTyDay.setText(TyTimeSetActivity.this.k + "天");
            if (TyTimeSetActivity.this.k == 10000) {
                TyTimeSetActivity.this.tvDaoRuTyVipTyDay.setText("不限时间");
            }
            int i2 = TyTimeSetActivity.this.l;
            if (i2 == 3) {
                TyTimeSetActivity.this.rgDaoRuPtVip1.check(R.id.rb_dao_ru_pt_vip3);
            } else if (i2 == 5) {
                TyTimeSetActivity.this.rgDaoRuPtVip1.check(R.id.rb_dao_ru_pt_vip5);
            } else if (i2 == 7) {
                TyTimeSetActivity.this.rgDaoRuPtVip1.check(R.id.rb_dao_ru_pt_vip7);
            } else if (i2 == 15) {
                TyTimeSetActivity.this.rgDaoRuPtVip1.check(R.id.rb_dao_ru_pt_vip15);
            } else if (i2 == 30) {
                TyTimeSetActivity.this.rgDaoRuPtVip2.check(R.id.rb_dao_ru_pt_vip30);
            } else if (i2 == 10000) {
                TyTimeSetActivity.this.rgDaoRuPtVip2.check(R.id.rb_dao_ru_pt_vip_bx);
            }
            TyTimeSetActivity.this.tvDaoRuPtVipTyDay.setText(TyTimeSetActivity.this.l + "天");
            if (TyTimeSetActivity.this.l == 10000) {
                TyTimeSetActivity.this.tvDaoRuPtVipTyDay.setText("不限时间");
            }
            int i3 = TyTimeSetActivity.this.g;
            if (i3 == 3) {
                TyTimeSetActivity.this.rgScPtVip1.check(R.id.rb_sc_pt_vip3);
            } else if (i3 == 5) {
                TyTimeSetActivity.this.rgScPtVip1.check(R.id.rb_sc_pt_vip5);
            } else if (i3 == 7) {
                TyTimeSetActivity.this.rgScPtVip1.check(R.id.rb_sc_pt_vip7);
            } else if (i3 == 15) {
                TyTimeSetActivity.this.rgScPtVip1.check(R.id.rb_sc_pt_vip15);
            } else if (i3 == 30) {
                TyTimeSetActivity.this.rgScPtVip2.check(R.id.rb_sc_pt_vip30);
            } else if (i3 == 10000) {
                TyTimeSetActivity.this.rgScPtVip2.check(R.id.rb_sc_pt_vip_bx);
            }
            TyTimeSetActivity.this.tvScPtVipTyDay.setText(TyTimeSetActivity.this.g + "天");
            if (TyTimeSetActivity.this.g == 10000) {
                TyTimeSetActivity.this.tvScPtVipTyDay.setText("不限时间");
            }
            int i4 = TyTimeSetActivity.this.h;
            if (i4 == 3) {
                TyTimeSetActivity.this.rgScTyVip1.check(R.id.rb_sc_ty_vip3);
            } else if (i4 == 5) {
                TyTimeSetActivity.this.rgScTyVip1.check(R.id.rb_sc_ty_vip5);
            } else if (i4 == 7) {
                TyTimeSetActivity.this.rgScTyVip1.check(R.id.rb_sc_ty_vip7);
            } else if (i4 == 15) {
                TyTimeSetActivity.this.rgScTyVip1.check(R.id.rb_sc_ty_vip15);
            } else if (i4 == 30) {
                TyTimeSetActivity.this.rgScTyVip2.check(R.id.rb_sc_ty_vip30);
            } else if (i4 == 10000) {
                TyTimeSetActivity.this.rgScTyVip2.check(R.id.rb_sc_ty_vip_bx);
            }
            TyTimeSetActivity.this.tvScTyVipTyDay.setText(TyTimeSetActivity.this.h + "天");
            if (TyTimeSetActivity.this.h == 10000) {
                TyTimeSetActivity.this.tvScTyVipTyDay.setText("不限时间");
            }
            int i5 = TyTimeSetActivity.this.i;
            if (i5 == 3) {
                TyTimeSetActivity.this.rgGnPtVip.check(R.id.rb_gn_pt_vip3);
            } else if (i5 == 5) {
                TyTimeSetActivity.this.rgGnPtVip.check(R.id.rb_gn_pt_vip5);
            } else if (i5 == 7) {
                TyTimeSetActivity.this.rgGnPtVip.check(R.id.rb_gn_pt_vip7);
            } else if (i5 == 15) {
                TyTimeSetActivity.this.rgGnPtVip.check(R.id.rb_gn_pt_vip15);
            }
            TyTimeSetActivity.this.tvGnPtVipTyDay.setText(TyTimeSetActivity.this.i + "天");
            int i6 = TyTimeSetActivity.this.j;
            if (i6 == 3) {
                TyTimeSetActivity.this.rgGnTyVip.check(R.id.rb_gn_ty_vip3);
            } else if (i6 == 5) {
                TyTimeSetActivity.this.rgGnTyVip.check(R.id.rb_gn_ty_vip5);
            } else if (i6 == 7) {
                TyTimeSetActivity.this.rgGnTyVip.check(R.id.rb_gn_ty_vip7);
            } else if (i6 == 15) {
                TyTimeSetActivity.this.rgGnTyVip.check(R.id.rb_gn_ty_vip15);
            }
            TyTimeSetActivity.this.tvGnTyVipTyDay.setText(TyTimeSetActivity.this.j + "天");
            int i7 = TyTimeSetActivity.this.m;
            if (i7 == 0) {
                TyTimeSetActivity.this.rgSq.check(R.id.rb_auto_sq);
            } else {
                if (i7 != 1) {
                    return;
                }
                TyTimeSetActivity.this.rgSq.check(R.id.rb_sd_sq);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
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
                TyTimeSetActivity.this.rgDaoRuTyVip2.check(0);
                TyTimeSetActivity.this.Y();
                switch (i) {
                    case R.id.rb_dao_ru_ty_vip15 /* 2131363706 */:
                        TyTimeSetActivity.this.k = 15;
                        TyTimeSetActivity.this.rbDaoRuTyVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_ty_vip3 /* 2131363707 */:
                        TyTimeSetActivity.this.k = 3;
                        TyTimeSetActivity.this.rbDaoRuTyVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_ty_vip5 /* 2131363709 */:
                        TyTimeSetActivity.this.k = 5;
                        TyTimeSetActivity.this.rbDaoRuTyVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_ty_vip7 /* 2131363710 */:
                        TyTimeSetActivity.this.k = 7;
                        TyTimeSetActivity.this.rbDaoRuTyVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvDaoRuTyVipTyDay.setText(TyTimeSetActivity.this.k + "天");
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
                TyTimeSetActivity.this.rgDaoRuTyVip1.check(0);
                TyTimeSetActivity.this.Y();
                if (i != 2131363708) {
                    if (i != 2131363711) {
                        return;
                    }
                    TyTimeSetActivity.this.k = 10000;
                    TyTimeSetActivity.this.tvDaoRuTyVipTyDay.setText("不限时间");
                    TyTimeSetActivity.this.rbDaoRuPtVipBx.setTextColor(glide.w_.a.m.c.p(2131099838));
                    return;
                }
                TyTimeSetActivity.this.k = 30;
                TyTimeSetActivity.this.rbDaoRuPtVip30.setTextColor(glide.w_.a.m.c.p(2131099838));
                TyTimeSetActivity.this.tvDaoRuTyVipTyDay.setText(TyTimeSetActivity.this.k + "天");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements RadioGroup.OnCheckedChangeListener {
        public i() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgDaoRuPtVip2.check(0);
                TyTimeSetActivity.this.X();
                switch (i) {
                    case R.id.rb_dao_ru_pt_vip15 /* 2131363700 */:
                        TyTimeSetActivity.this.l = 15;
                        TyTimeSetActivity.this.rbDaoRuPtVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_pt_vip3 /* 2131363701 */:
                        TyTimeSetActivity.this.l = 3;
                        TyTimeSetActivity.this.rbDaoRuPtVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_pt_vip5 /* 2131363703 */:
                        TyTimeSetActivity.this.l = 5;
                        TyTimeSetActivity.this.rbDaoRuPtVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_dao_ru_pt_vip7 /* 2131363704 */:
                        TyTimeSetActivity.this.l = 7;
                        TyTimeSetActivity.this.rbDaoRuPtVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvDaoRuPtVipTyDay.setText(TyTimeSetActivity.this.l + "天");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements RadioGroup.OnCheckedChangeListener {
        public j() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgDaoRuPtVip1.check(0);
                TyTimeSetActivity.this.X();
                if (i != 2131363702) {
                    if (i != 2131363705) {
                        return;
                    }
                    TyTimeSetActivity.this.l = 10000;
                    TyTimeSetActivity.this.tvDaoRuPtVipTyDay.setText("不限时间");
                    TyTimeSetActivity.this.rbDaoRuPtVipBx.setTextColor(glide.w_.a.m.c.p(2131099838));
                    return;
                }
                TyTimeSetActivity.this.l = 30;
                TyTimeSetActivity.this.rbDaoRuPtVip30.setTextColor(glide.w_.a.m.c.p(2131099838));
                TyTimeSetActivity.this.tvDaoRuPtVipTyDay.setText(TyTimeSetActivity.this.l + "天");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements RadioGroup.OnCheckedChangeListener {
        public k() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgScPtVip2.check(0);
                TyTimeSetActivity.this.Z();
                switch (i) {
                    case R.id.rb_sc_pt_vip15 /* 2131363754 */:
                        TyTimeSetActivity.this.g = 15;
                        TyTimeSetActivity.this.rbScPtVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_pt_vip3 /* 2131363755 */:
                        TyTimeSetActivity.this.g = 3;
                        TyTimeSetActivity.this.rbScPtVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_pt_vip5 /* 2131363757 */:
                        TyTimeSetActivity.this.g = 5;
                        TyTimeSetActivity.this.rbScPtVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_pt_vip7 /* 2131363758 */:
                        TyTimeSetActivity.this.g = 7;
                        TyTimeSetActivity.this.rbScPtVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvScPtVipTyDay.setText(TyTimeSetActivity.this.g + "天");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements RadioGroup.OnCheckedChangeListener {
        public l() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgScPtVip1.check(0);
                TyTimeSetActivity.this.Z();
                if (i == 2131363756) {
                    TyTimeSetActivity.this.g = 30;
                    TyTimeSetActivity.this.rbScPtVip30.setTextColor(glide.w_.a.m.c.p(2131099838));
                    TyTimeSetActivity.this.tvScPtVipTyDay.setText(TyTimeSetActivity.this.g + "天");
                } else if (i == 2131363759) {
                    TyTimeSetActivity.this.g = 10000;
                    TyTimeSetActivity.this.tvScPtVipTyDay.setText("不限时间");
                    TyTimeSetActivity.this.rbScPtVipBx.setTextColor(glide.w_.a.m.c.p(2131099838));
                }
                glide.w_.a.m.a.b("aaat", "rbScPtVip30.isChecked():" + TyTimeSetActivity.this.rbScPtVip30.isChecked());
                glide.w_.a.m.a.b("aaat", "rbScPtVipBx.isChecked():" + TyTimeSetActivity.this.rbScPtVipBx.isChecked());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements RadioGroup.OnCheckedChangeListener {
        public m() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgScTyVip2.check(0);
                TyTimeSetActivity.this.a0();
                switch (i) {
                    case R.id.rb_sc_ty_vip15 /* 2131363760 */:
                        TyTimeSetActivity.this.h = 15;
                        TyTimeSetActivity.this.rbScTyVip15.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_ty_vip3 /* 2131363761 */:
                        TyTimeSetActivity.this.h = 3;
                        TyTimeSetActivity.this.rbScTyVip3.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_ty_vip5 /* 2131363763 */:
                        TyTimeSetActivity.this.h = 5;
                        TyTimeSetActivity.this.rbScTyVip5.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                    case R.id.rb_sc_ty_vip7 /* 2131363764 */:
                        TyTimeSetActivity.this.h = 7;
                        TyTimeSetActivity.this.rbScTyVip7.setTextColor(glide.w_.a.m.c.p(2131099838));
                        break;
                }
                TyTimeSetActivity.this.tvScTyVipTyDay.setText(TyTimeSetActivity.this.h + "天");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements RadioGroup.OnCheckedChangeListener {
        public n() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            View findViewById = radioGroup.findViewById(i);
            if (findViewById != null && findViewById.isPressed()) {
                TyTimeSetActivity.this.rgScTyVip1.check(0);
                TyTimeSetActivity.this.a0();
                if (i != 2131363762) {
                    if (i != 2131363765) {
                        return;
                    }
                    TyTimeSetActivity.this.h = 10000;
                    TyTimeSetActivity.this.tvScTyVipTyDay.setText("不限时间");
                    TyTimeSetActivity.this.rbScTyVipBx.setTextColor(glide.w_.a.m.c.p(2131099838));
                    return;
                }
                TyTimeSetActivity.this.h = 30;
                TyTimeSetActivity.this.rbScTyVip30.setTextColor(glide.w_.a.m.c.p(2131099838));
                TyTimeSetActivity.this.tvScTyVipTyDay.setText(TyTimeSetActivity.this.h + "天");
            }
        }
    }

    public static void b0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TyTimeSetActivity.class));
    }

    public final void X() {
        this.rbDaoRuPtVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuPtVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuPtVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuPtVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuPtVip30.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuPtVipBx.setTextColor(glide.w_.a.m.c.p(2131099808));
    }

    public final void Y() {
        this.rbDaoRuTyVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuTyVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuTyVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuTyVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuTyVip30.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbDaoRuTyVipBx.setTextColor(glide.w_.a.m.c.p(2131099808));
    }

    public final void Z() {
        this.rbScPtVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScPtVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScPtVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScPtVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScPtVip30.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScPtVipBx.setTextColor(glide.w_.a.m.c.p(2131099808));
    }

    public final void a0() {
        this.rbScTyVip3.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScTyVip5.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScTyVip7.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScTyVip15.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScTyVip30.setTextColor(glide.w_.a.m.c.p(2131099808));
        this.rbScTyVipBx.setTextColor(glide.w_.a.m.c.p(2131099808));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_ty_time_set;
    }

    @OnClick({R.id.tv_ck_vip_qx, 2131364299})
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131364299) {
            if (id != 2131364607) {
                return;
            }
            PtVipBean ptVipBean = new PtVipBean();
            ptVipBean.setKey123("quanyiduibi_yc");
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean), new e());
            return;
        }
        SetTimeOutBean setTimeOutBean = new SetTimeOutBean();
        setTimeOutBean.setTimeOutDayPutong(this.g);
        setTimeOutBean.setTimeOutDayTeyao(this.h);
        setTimeOutBean.setGongnengOutDayPutong(this.i);
        setTimeOutBean.setGongnengOutDayTeyao(this.j);
        setTimeOutBean.setDaoruTimeOutTy(this.k);
        setTimeOutBean.setDaoruTimeOutPt(this.l);
        setTimeOutBean.setSwitch1(this.m);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).w2(setTimeOutBean).f(k()), new d(this));
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).P().f(k()), new f());
        this.rgDaoRuTyVip1.setOnCheckedChangeListener(new g());
        this.rgDaoRuTyVip2.setOnCheckedChangeListener(new h());
        this.rgDaoRuPtVip1.setOnCheckedChangeListener(new i());
        this.rgDaoRuPtVip2.setOnCheckedChangeListener(new j());
        this.rgScPtVip1.setOnCheckedChangeListener(new k());
        this.rgScPtVip2.setOnCheckedChangeListener(new l());
        this.rgScTyVip1.setOnCheckedChangeListener(new m());
        this.rgScTyVip2.setOnCheckedChangeListener(new n());
        this.rgGnPtVip.setOnCheckedChangeListener(new a());
        this.rgGnTyVip.setOnCheckedChangeListener(new b());
        this.rgSq.setOnCheckedChangeListener(new c());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("设置团队成员体验权限");
        this.e.setIvBg(2131099969);
        this.e.f(0);
    }
}
