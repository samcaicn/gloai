package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddressAdapter;
import com.luxin.yichuang.bean.AddressInfoBean;
import com.luxin.yichuang.bean.ProviceBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.net.requestBean.WechatBindRequest;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import glide.r_.a.d.n0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SettingActivity extends BaseActivity {

    @BindView(R.id.edit_detailed_address)
    public EditText editDetailedAddress;

    @BindView(R.id.edit_name)
    public EditText editName;

    @BindView(R.id.edit_phone)
    public EditText editPhone;
    public String g;

    @BindView(R.id.iv_sy_tc_banner)
    public ImageView ivSyTcBanner;

    @BindView(R.id.iv_yc_head)
    public ImageView ivYcHead;
    public AddressAdapter k;
    public AddressInfoBean l;

    @BindView(R.id.ll_add_address_root_view)
    public LinearLayout llAddAddressRootView;

    @BindView(R.id.ll_me_address)
    public LinearLayout llMeAddress;
    public AddressInfoBean m;
    public boolean n;

    @BindView(R.id.rl_td_ty)
    public RelativeLayout rlTdTy;

    @BindView(R.id.rl_zt_bf)
    public RelativeLayout rlZtBf;

    @BindView(R.id.rv_address)
    public RecyclerView rvAddress;

    @BindView(R.id.tv_area)
    public TextView tvArea;

    @BindView(R.id.tv_bind_wx)
    public TextView tvBindWx;

    @BindView(R.id.tv_save_address)
    public TextView tvSaveAddress;

    @BindView(R.id.tv_skip_bind)
    public TextView tvSkipBind;

    @BindView(R.id.tv_wx_name)
    public TextView tvWxName;

    @BindView(R.id.tv_yc_name)
    public TextView tvYcName;
    public List<String> h = new ArrayList();
    public List<List<String>> i = new ArrayList();
    public List<List<List<String>>> j = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.act.SettingActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0074a implements glide.w_.a.i.b.a {
            public C0074a() {
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                SettingActivity settingActivity = SettingActivity.this;
                settingActivity.X(settingActivity.l.getId());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        /* JADX WARN: Type inference failed for: r3v12, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SettingActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            SettingActivity settingActivity = SettingActivity.this;
            settingActivity.l = (AddressInfoBean) settingActivity.k.getItem(i);
            switch (view.getId()) {
                case R.id.iv_check_default /* 2131362397 */:
                    if (SettingActivity.this.l.getStatus() == 1) {
                        SettingActivity settingActivity2 = SettingActivity.this;
                        settingActivity2.e0(settingActivity2.l);
                        return;
                    }
                    return;
                case R.id.ll_address_root /* 2131362953 */:
                    if (SettingActivity.this.n) {
                        Intent intent = new Intent();
                        intent.putExtra("selAddressInfoBeanJson", glide.w_.a.m.f.a(SettingActivity.this.l));
                        if (SettingActivity.this.m != null) {
                            intent.putExtra("defaultAddressInfoBeanJson", glide.w_.a.m.f.a(SettingActivity.this.m));
                        }
                        SettingActivity.this.setResult(124, intent);
                        SettingActivity.this.finish();
                        return;
                    }
                    return;
                case R.id.tv_address_del /* 2131364294 */:
                    var r3 = SettingActivity.this;
                    r3.l();
                    TipPop tipPop = new TipPop(r3);
                    tipPop.l0("是否删除该收获地址？");
                    tipPop.i0("删除");
                    tipPop.p0(new C0074a());
                    tipPop.a0();
                    return;
                case R.id.tv_address_edit /* 2131364295 */:
                    SettingActivity.this.llMeAddress.setVisibility(8);
                    SettingActivity.this.llAddAddressRootView.setVisibility(0);
                    SettingActivity.this.e.setTitle("修改收货地址");
                    SettingActivity.this.tvSaveAddress.setText("修改地址");
                    SettingActivity settingActivity3 = SettingActivity.this;
                    settingActivity3.editName.setText(settingActivity3.l.getName());
                    SettingActivity settingActivity4 = SettingActivity.this;
                    settingActivity4.editPhone.setText(settingActivity4.l.getPhone());
                    SettingActivity settingActivity5 = SettingActivity.this;
                    settingActivity5.tvArea.setText(settingActivity5.l.getPcc());
                    SettingActivity settingActivity6 = SettingActivity.this;
                    settingActivity6.editDetailedAddress.setText(settingActivity6.l.getAddress());
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<Object>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            SettingActivity settingActivity = SettingActivity.this;
            if (settingActivity.tvArea == null) {
                return;
            }
            settingActivity.a0(2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<Object>> {
        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (SettingActivity.this.tvArea == null) {
                return;
            }
            glide.w_.a.m.b.f("地址删除成功");
            SettingActivity.this.a0(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ AddressInfoBean d;

        public d(AddressInfoBean addressInfoBean) {
            this.d = addressInfoBean;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (SettingActivity.this.tvArea == null) {
                return;
            }
            glide.w_.a.m.b.f("设置默认地址成功");
            SettingActivity.this.a0(0);
            SettingActivity.this.m = this.d;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<AddressInfoBean>>> {
        public final /* synthetic */ int d;

        public e(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<AddressInfoBean>> baseObjectResponse) {
            SettingActivity settingActivity = SettingActivity.this;
            if (settingActivity.tvArea == null) {
                return;
            }
            settingActivity.k.setList(baseObjectResponse.getData());
            int i = this.d;
            if (i == 0) {
                return;
            }
            if (i == 1) {
                glide.w_.a.m.b.f("地址添加成功");
            } else if (i == 2) {
                glide.w_.a.m.b.f("地址修改成功");
            }
            SettingActivity.this.llMeAddress.setVisibility(0);
            SettingActivity.this.llAddAddressRootView.setVisibility(8);
            SettingActivity.this.e.setTitle("收货地址");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends TypeToken<List<ProviceBean>> {
        public f(SettingActivity settingActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SettingActivity.this.finish();
            }
        }

        public g() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.w_.a.m.i.j("key_is_agree_protocol", false);
            glide.w_.a.b.b.D();
            SettingActivity.this.m().postDelayed(new a(), 300L);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.f_.a_.d.d {
        public h() {
        }

        public void a(int i, int i2, int i3, View view) {
            String str;
            String str2 = (String) SettingActivity.this.h.get(i);
            String str3 = (String) ((List) SettingActivity.this.i.get(i)).get(i2);
            String str4 = (String) ((List) ((List) SettingActivity.this.j.get(i)).get(i2)).get(i3);
            if (TextUtils.equals(str2, str3)) {
                str = str3 + " " + str4 + " ";
            } else {
                str = str2 + " " + str3 + " " + str4 + " ";
            }
            String replace = str.replace("其他", "");
            SettingActivity.this.tvArea.setText(replace);
            glide.w_.a.m.a.b("aaat", replace);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements View.OnClickListener {
        public final /* synthetic */ InputMarqueeDialog a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<Object>> {
            public final /* synthetic */ String d;

            public a(String str) {
                this.d = str;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                glide.w_.a.m.b.f("修改成功");
                SettingActivity.this.g = this.d;
                SettingActivity settingActivity = SettingActivity.this;
                settingActivity.tvYcName.setText(settingActivity.g);
            }
        }

        public i(InputMarqueeDialog inputMarqueeDialog) {
            this.a = inputMarqueeDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a2 = this.a.a();
            if (TextUtils.isEmpty(a2)) {
                glide.w_.a.m.b.f("昵称不能为空");
                return;
            }
            WechatBindRequest wechatBindRequest = new WechatBindRequest();
            wechatBindRequest.setName(a2);
            wechatBindRequest.setId(Integer.parseInt(glide.w_.a.b.b.i()));
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).z1(wechatBindRequest).f(SettingActivity.this.j()), new a(a2));
            this.a.dismiss();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends glide.w_.a.g.e {
        public j() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.SettingActivity, android.app.Activity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r0 = SettingActivity.this;
            r0.l();
            ZtBfMainActivity.F(r0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;

        public k(SettingActivity settingActivity, String str) {
            this.a = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.w_.a.m.c.b(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SettingActivity.this.finish();
            }
        }

        public l() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.w_.a.b.b.D();
            glide.w_.a.m.b.f("退出成功");
            SettingActivity.this.m().postDelayed(new a(), 300L);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<AddressInfoBean>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<AddressInfoBean> baseObjectResponse) {
            SettingActivity settingActivity = SettingActivity.this;
            if (settingActivity.tvArea == null) {
                return;
            }
            if (!settingActivity.n) {
                SettingActivity.this.a0(1);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("selAddressInfoBeanJson", glide.w_.a.m.f.a(baseObjectResponse.getData()));
            if (SettingActivity.this.m != null) {
                intent.putExtra("defaultAddressInfoBeanJson", glide.w_.a.m.f.a(SettingActivity.this.m));
            }
            SettingActivity.this.setResult(124, intent);
            SettingActivity.this.finish();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void f0(Activity activity, boolean z, int i2) {
        Intent intent = new Intent(activity, (Class<?>) SettingActivity.class);
        intent.putExtra("isSelAddress", z);
        activity.startActivityForResult(intent, i2);
    }

    public static void g0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SettingActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        W();
    }

    public final void V(String str, String str2, String str3, String str4) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setName(str);
        linkPromotionRequest.setPhone(str2);
        linkPromotionRequest.setPcc(str3);
        linkPromotionRequest.setAddress(str4);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).z0(linkPromotionRequest).f(k()), new m());
    }

    public final void W() {
        if (this.llAddAddressRootView.getVisibility() == 0) {
            this.llAddAddressRootView.setVisibility(8);
            this.llMeAddress.setVisibility(0);
            this.e.setTitle("收货地址");
        } else if (this.llMeAddress.getVisibility() != 0) {
            finish();
        } else if (this.n) {
            finish();
        } else {
            this.llMeAddress.setVisibility(8);
            this.e.setTitle("设置");
        }
    }

    public final void X(int i2) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).e0(linkPromotionRequest).f(k()), new c());
    }

    public boolean Y() {
        if (this.l == null) {
            return false;
        }
        return (TextUtils.equals(this.editName.getText().toString(), this.l.getName()) ^ true) || (TextUtils.equals(this.editPhone.getText().toString(), this.l.getPhone()) ^ true) || (TextUtils.equals(this.tvArea.getText().toString(), this.l.getPcc()) ^ true) || (TextUtils.equals(this.editDetailedAddress.getText().toString(), this.l.getAddress()) ^ true);
    }

    public String Z(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return sb.toString();
    }

    public final void a0(int i2) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q0().f(k()), new e(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b0() {
        l();
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.editPhone.getWindowToken(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        for (ProviceBean proviceBean : (List) new Gson().fromJson(Z(this, "province.json"), new f(this).getType())) {
            this.h.add(proviceBean.getName());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ProviceBean.CityBean cityBean : proviceBean.getCity()) {
                arrayList.add(cityBean.getName());
                arrayList2.add(cityBean.getArea());
            }
            this.i.add(arrayList);
            this.j.add(arrayList2);
        }
    }

    public final void d0(String str) {
        l();
        glide.g_.a.e i2 = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i2.G0(str);
        i2.A0(this.ivYcHead);
    }

    public final void e0(AddressInfoBean addressInfoBean) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setId(addressInfoBean.getId());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).g(linkPromotionRequest).f(k()), new d(addressInfoBean));
    }

    public final void h0(int i2, String str, String str2, String str3, String str4) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setId(i2);
        linkPromotionRequest.setName(str);
        linkPromotionRequest.setPhone(str2);
        linkPromotionRequest.setPcc(str3);
        linkPromotionRequest.setAddress(str4);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).Q1(linkPromotionRequest).f(k()), new b());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_setting;
    }

    public void onBackPressed() {
        W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.rl_about_me, R.id.rl_emil, R.id.rl_to_user_agreement, R.id.rl_to_privacy, R.id.rl_set_mm, R.id.tv_login_out, R.id.rl_login_out, R.id.rl_zt_bf, R.id.rl_to_me_info, R.id.rl_to_sdk, R.id.tv_ba, R.id.rl_td_ty, R.id.tv_skip_bind, R.id.tv_skip_change_yc_name, R.id.tv_skip_change_yc_head, R.id.rl_harvest_address, R.id.ll_add_address, R.id.tv_save_address, R.id.tv_area, R.id.iv_sy_tc_banner, R.id.rl_ch_ys})
    public void onClick(View view) {
        if (glide.w_.a.m.c.F().booleanValue()) {
            return;
        }
        switch (view.getId()) {
            case R.id.iv_sy_tc_banner /* 2131362766 */:
                boolean z = !glide.w_.a.m.i.a("close_sy_tc_banner");
                glide.w_.a.m.i.j("close_sy_tc_banner", z);
                q.a.a.c.c().l(new n0());
                if (z) {
                    this.ivSyTcBanner.setImageResource(R.drawable.icon_tc_banner_hide);
                    return;
                } else {
                    this.ivSyTcBanner.setImageResource(R.drawable.icon_tc_banner_show);
                    return;
                }
            case R.id.ll_add_address /* 2131362936 */:
                if (this.k.getItemCount() > 0) {
                    this.editName.setText(((AddressInfoBean) this.k.getItem(0)).getName());
                    this.editPhone.setText(((AddressInfoBean) this.k.getItem(0)).getPhone());
                    this.tvSaveAddress.setText("保存");
                } else {
                    this.editName.setText("");
                    this.editPhone.setText("");
                    this.tvSaveAddress.setText("保存并使用");
                }
                this.tvArea.setText("");
                this.editDetailedAddress.setText("");
                this.llMeAddress.setVisibility(8);
                this.llAddAddressRootView.setVisibility(0);
                this.e.setTitle("新增收货地址");
                return;
            case R.id.rl_about_me /* 2131363839 */:
                l();
                AboutMeActivity.G(this);
                return;
            case R.id.rl_ch_ys /* 2131363852 */:
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.q0("撤回个人信息授权");
                tipPop.l0("关闭个人信息授权后，我们在当前设备上将不再收集您的个人信息，当前账号会自动退出。如需再次使用 app，您需要再次同意隐私协议并重新登录");
                tipPop.i0("确认撤回");
                tipPop.p0(new g());
                tipPop.a0();
                return;
            case R.id.rl_emil /* 2131363862 */:
                l();
                TipPop tipPop2 = new TipPop(this);
                tipPop2.j0("关闭");
                tipPop2.i0("复制邮箱");
                tipPop2.q0("邮箱地址");
                tipPop2.l0("33048051@qq.com");
                tipPop2.p0(new k(this, "33048051@qq.com"));
                tipPop2.a0();
                return;
            case R.id.rl_harvest_address /* 2131363872 */:
                this.llMeAddress.setVisibility(0);
                this.llAddAddressRootView.setVisibility(8);
                this.e.setTitle("收货地址");
                return;
            case R.id.rl_login_out /* 2131363875 */:
            case R.id.tv_login_out /* 2131365004 */:
                l();
                TipPop tipPop3 = new TipPop(this);
                tipPop3.q0("退出登录");
                tipPop3.p0(new l());
                tipPop3.a0();
                return;
            case R.id.rl_set_mm /* 2131363889 */:
                l();
                LoginChangeMmActivity.f0(this, 0);
                return;
            case R.id.rl_td_ty /* 2131363892 */:
                l();
                TyTimeSetActivity.b0(this);
                return;
            case R.id.rl_to_me_info /* 2131363898 */:
                l();
                MeInfoActivity.F(this);
                return;
            case R.id.rl_to_privacy /* 2131363899 */:
                l();
                WebViewActivity.d0(this, "隐私政策", glide.w_.a.f.g_.a.b, true);
                return;
            case R.id.rl_to_sdk /* 2131363900 */:
                l();
                WebViewActivity.d0(this, "第三方SDK列表", "http://api.ycxj.top/appimage/1501/sdk.html", true);
                return;
            case R.id.rl_to_user_agreement /* 2131363901 */:
                l();
                WebViewActivity.d0(this, "用户协议", glide.w_.a.f.g_.a.a, true);
                return;
            case R.id.rl_zt_bf /* 2131363910 */:
                UserBean j2 = glide.w_.a.b.b.j();
                if (j2.getVipType2() != 4 && j2.getVipId() != 138 && j2.getVipId() != 141) {
                    glide.r_.a.g.e.d(glide.r_.a.g.e.f0);
                    return;
                } else {
                    l();
                    new glide.w_.a.g.c(this).b(new j(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                    return;
                }
            case R.id.tv_area /* 2131364347 */:
                b0();
                glide.f_.a_.b_.a aVar = new glide.f_.a_.b_.a(this, new h());
                aVar.h("城市选择");
                aVar.c(-16777216);
                aVar.g(-16777216);
                aVar.b(16);
                aVar.e(2.5f);
                aVar.d(9);
                aVar.f(false);
                glide.f_.a_.f.b a2 = aVar.a();
                a2.z(this.h, this.i, this.j);
                a2.u();
                return;
            case R.id.tv_ba /* 2131364349 */:
                l();
                WebViewActivity.d0(this, "IPC备案号", "https://beian.miit.gov.cn/#/Integrated/index", false);
                return;
            case R.id.tv_save_address /* 2131365281 */:
                String obj = this.editName.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    glide.w_.a.m.b.f("请输入收货人名称");
                    return;
                }
                String obj2 = this.editPhone.getText().toString();
                if (TextUtils.isEmpty(obj2)) {
                    glide.w_.a.m.b.f("请输入收货人手机号码");
                    return;
                }
                if (obj2.length() != 11) {
                    glide.w_.a.m.b.f("请输入正确的手机号！");
                    return;
                }
                String charSequence = this.tvArea.getText().toString();
                if (TextUtils.isEmpty(charSequence)) {
                    glide.w_.a.m.b.f("请选择收货人区域");
                    return;
                }
                String obj3 = this.editDetailedAddress.getText().toString();
                if (TextUtils.isEmpty(charSequence)) {
                    glide.w_.a.m.b.f("请输入收货人详细地址");
                    return;
                }
                if (!TextUtils.equals(this.e.getTitle(), "修改收货地址")) {
                    V(obj, obj2, charSequence, obj3);
                    return;
                } else if (Y()) {
                    h0(this.l.getId(), obj, obj2, charSequence, obj3);
                    return;
                } else {
                    glide.w_.a.m.b.f("地址未发生变化");
                    return;
                }
            case R.id.tv_skip_bind /* 2131365385 */:
                l();
                BindWxValidateActivity.b0(this);
                return;
            case R.id.tv_skip_change_yc_head /* 2131365386 */:
                glide.w_.a.h.c.c(false, false, true);
                glide.w_.a.h.c.b(1, 1);
                glide.w_.a.h.c.h = true;
                l();
                PhotosActivity.I(this, ImgCropActivity.class.getName());
                return;
            case R.id.tv_skip_change_yc_name /* 2131365387 */:
                l();
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(this);
                inputMarqueeDialog.h(new i(inputMarqueeDialog));
                inputMarqueeDialog.show();
                inputMarqueeDialog.s("改名字");
                inputMarqueeDialog.m(this.g);
                inputMarqueeDialog.k("请输入新的易创昵称");
                inputMarqueeDialog.j();
                inputMarqueeDialog.l(14);
                inputMarqueeDialog.e(0);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        UserBean j2 = glide.w_.a.b.b.j();
        if (TextUtils.isEmpty(j2.getOpenid()) || TextUtils.isEmpty(j2.getWechatNike())) {
            this.tvBindWx.setText("未绑定提现微信");
            this.tvWxName.setVisibility(8);
            this.tvSkipBind.setText("点击绑定提现微信");
        } else {
            this.tvBindWx.setText("已绑定提现微信");
            this.tvWxName.setText(j2.getWechatNike());
            this.tvWxName.setVisibility(0);
            this.tvSkipBind.setText("修改提现微信");
        }
        String name = j2.getName();
        this.g = name;
        this.tvYcName.setText(name);
        d0(j2.getHeadImage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        if (glide.w_.a.b.b.m()) {
            this.rlZtBf.setVisibility(8);
        }
        this.rlTdTy.setVisibility(8);
        if (glide.w_.a.b.b.t()) {
            this.rlTdTy.setVisibility(0);
        }
        if (this.n) {
            this.llMeAddress.setVisibility(0);
            this.llAddAddressRootView.setVisibility(8);
            this.e.setTitle("收货地址");
        } else {
            this.e.setTitle("设置");
            this.llMeAddress.setVisibility(8);
            this.llAddAddressRootView.setVisibility(8);
        }
        c0();
        RecyclerView recyclerView = this.rvAddress;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        AddressAdapter addressAdapter = new AddressAdapter(new ArrayList());
        this.k = addressAdapter;
        addressAdapter.addChildClickViewIds(new int[]{R.id.ll_address_root, R.id.iv_check_default, R.id.tv_address_edit, R.id.tv_address_del});
        this.k.setOnItemChildClickListener(new a());
        this.rvAddress.setAdapter(this.k);
        a0(0);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        if (glide.w_.a.m.i.a("close_sy_tc_banner")) {
            this.ivSyTcBanner.setImageResource(R.drawable.icon_tc_banner_hide);
        } else {
            this.ivSyTcBanner.setImageResource(R.drawable.icon_tc_banner_show);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.n = intent.getBooleanExtra("isSelAddress", false);
    }
}
