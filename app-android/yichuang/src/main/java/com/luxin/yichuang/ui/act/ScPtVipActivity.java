package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ScPtVipJhmAdapter;
import com.luxin.yichuang.adapter.ScPtVipJhmMoreAdapter;
import com.luxin.yichuang.bean.ScPtVipJhmBean;
import com.luxin.yichuang.pop.PtYqmCopyWaPop;
import com.luxin.yichuang.pop.ScPtVipJhmMoreTipPop;
import com.luxin.yichuang.pop.ScPtVipJhmTipPop;
import com.luxin.yichuang.view.MyTabView;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.PhoneLoginRequest;
import com.six.common.pop.TipPop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipActivity extends BaseActivity {

    @BindView(R.id.edit_search)
    public EditText editSearch;

    @BindView(R.id.fl_rv)
    public FrameLayout flRv;
    public int g;
    public ScPtVipJhmAdapter h;
    public ScPtVipJhmMoreAdapter j;

    @BindView(R.id.rv_jhm)
    public RecyclerView rvJhm;

    @BindView(R.id.rv_jhm_more)
    public RecyclerView rvJhmMore;

    @BindView(R.id.tab_no_jh)
    public MyTabView tabNoJh;

    @BindView(R.id.tab_yet_jh)
    public MyTabView tabYetJh;

    @BindView(R.id.tv_sel_more)
    public TextView tvSelMore;

    @BindView(R.id.tv_sel_one)
    public TextView tvSelOne;
    public List<ScPtVipJhmBean> i = new ArrayList();
    public List<ScPtVipJhmBean> k = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {

        /* renamed from: com.luxin.yichuang.ui.act.ScPtVipActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0062a implements glide.w_.a.i.b.a {
            public final /* synthetic */ ScPtVipJhmBean a;
            public final /* synthetic */ int b;

            public C0062a(ScPtVipJhmBean scPtVipJhmBean, int i) {
                this.a = scPtVipJhmBean;
                this.b = i;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                ScPtVipActivity.this.Y(this.a, this.b);
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScPtVipActivity] */
        /* JADX WARN: Type inference failed for: r5v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScPtVipActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ScPtVipJhmBean scPtVipJhmBean = (ScPtVipJhmBean) ScPtVipActivity.this.j.getItem(i);
            switch (view.getId()) {
                case R.id.tv_change_tag /* 2131364596 */:
                    ScPtVipActivity.this.T(scPtVipJhmBean.getCdk(), scPtVipJhmBean.getRemark(), true);
                    return;
                case R.id.tv_copy /* 2131364635 */:
                    glide.w_.a.m.c.b(scPtVipJhmBean.getCdk());
                    return;
                case R.id.tv_jh_info_skip /* 2131364913 */:
                    var r5 = ScPtVipActivity.this;
                    r5.l();
                    ScPtVipMoreInfoActivity.M(r5, scPtVipJhmBean.getCdk(), scPtVipJhmBean.getRemark(), scPtVipJhmBean.getCreateDate());
                    return;
                case R.id.tv_use_or_stop /* 2131365578 */:
                    var r1 = ScPtVipActivity.this;
                    r1.l();
                    TipPop tipPop = new TipPop(r1);
                    if (scPtVipJhmBean.getStatus() == 1) {
                        tipPop.l0("恢复启用后该激活码可继续使用");
                    } else if (scPtVipJhmBean.getStatus() == 0) {
                        tipPop.l0("停用后该激活码变为不可用状态，不会影响之前已激活的用户");
                    }
                    tipPop.p0(new C0062a(scPtVipJhmBean, i));
                    tipPop.a0();
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {

            /* renamed from: com.luxin.yichuang.ui.act.ScPtVipActivity$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0063a implements glide.w_.a.i.b.a {
                public final /* synthetic */ String a;

                public C0063a(String str) {
                    this.a = str;
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    glide.w_.a.m.c.b(this.a);
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                    ScPtVipActivity.this.W(this.a);
                }
            }

            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScPtVipActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                ScPtVipActivity.this.R();
                String data = baseObjectResponse.getData();
                var r0 = ScPtVipActivity.this;
                r0.l();
                ScPtVipJhmTipPop scPtVipJhmTipPop = new ScPtVipJhmTipPop(r0);
                scPtVipJhmTipPop.g0(data);
                scPtVipJhmTipPop.n0();
                scPtVipJhmTipPop.h0(new C0063a(data));
                scPtVipJhmTipPop.a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public b() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
            phoneLoginRequest.setIsYongjiu(0);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).v1(phoneLoginRequest).f(ScPtVipActivity.this.j()), new a());
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements glide.w_.a.i.b.a {
        public final /* synthetic */ ScPtVipJhmMoreTipPop a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public final /* synthetic */ String d;

            public a(String str) {
                this.d = str;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                c.this.a.f();
                c cVar = c.this;
                if (!cVar.c) {
                    Iterator it = ScPtVipActivity.this.i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ScPtVipJhmBean scPtVipJhmBean = (ScPtVipJhmBean) it.next();
                        if (TextUtils.equals(c.this.b, scPtVipJhmBean.getCdk())) {
                            scPtVipJhmBean.setRemark(this.d);
                            ScPtVipActivity.this.U();
                            break;
                        }
                    }
                } else {
                    Iterator it2 = ScPtVipActivity.this.k.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ScPtVipJhmBean scPtVipJhmBean2 = (ScPtVipJhmBean) it2.next();
                        if (TextUtils.equals(c.this.b, scPtVipJhmBean2.getCdk())) {
                            scPtVipJhmBean2.setRemark(this.d);
                            ScPtVipActivity.this.V();
                            break;
                        }
                    }
                }
                glide.w_.a.m.b.f(baseObjectResponse.getData());
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public c(ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop, String str, boolean z) {
            this.a = scPtVipJhmMoreTipPop;
            this.b = str;
            this.c = z;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String h0 = this.a.h0();
            PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
            phoneLoginRequest.setRemark(h0);
            phoneLoginRequest.setCdk(this.b);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).y2(phoneLoginRequest).f(ScPtVipActivity.this.j()), new a(h0));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            ScPtVipActivity.this.S();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.i_.a.a.a.g.b {
        public d() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ScPtVipJhmBean scPtVipJhmBean = (ScPtVipJhmBean) ScPtVipActivity.this.h.getItem(i);
            int id = view.getId();
            if (id == 2131364400) {
                ScPtVipActivity.this.W(scPtVipJhmBean.getCdk());
            } else if (id == 2131364596) {
                ScPtVipActivity.this.T(scPtVipJhmBean.getCdk(), scPtVipJhmBean.getRemark(), false);
            } else {
                if (id != 2131364635) {
                    return;
                }
                glide.w_.a.m.c.b(scPtVipJhmBean.getCdk());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TextWatcher {
        public e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                if (ScPtVipActivity.this.g == 0) {
                    ScPtVipActivity.this.V();
                } else {
                    ScPtVipActivity.this.U();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TextView.OnEditorActionListener {
        public f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            if (TextUtils.isEmpty(ScPtVipActivity.this.editSearch.getText().toString())) {
                glide.w_.a.m.b.f("请输入搜索内容");
                return true;
            }
            if (ScPtVipActivity.this.g == 0) {
                ScPtVipActivity.this.V();
                return true;
            }
            ScPtVipActivity.this.U();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ ScPtVipJhmBean d;
        public final /* synthetic */ int e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f126f;

        public g(ScPtVipJhmBean scPtVipJhmBean, int i, int i2) {
            this.d = scPtVipJhmBean;
            this.e = i;
            this.f126f = i2;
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
            this.d.setStatus(this.e);
            ScPtVipActivity.this.j.notifyItemChanged(this.f126f);
            for (ScPtVipJhmBean scPtVipJhmBean : ScPtVipActivity.this.k) {
                if (TextUtils.equals(scPtVipJhmBean.getCdk(), this.d.getCdk())) {
                    scPtVipJhmBean.setStatus(this.e);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<ScPtVipJhmBean>>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<ScPtVipJhmBean>> baseObjectResponse) {
            ScPtVipActivity.this.i.clear();
            ScPtVipActivity.this.i.addAll(baseObjectResponse.getData());
            ScPtVipActivity.this.U();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<List<ScPtVipJhmBean>>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<ScPtVipJhmBean>> baseObjectResponse) {
            ScPtVipActivity.this.k.clear();
            ScPtVipActivity.this.k.addAll(baseObjectResponse.getData());
            ScPtVipActivity.this.V();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.w_.a.i.b.a {
        public final /* synthetic */ ScPtVipJhmTipPop a;
        public final /* synthetic */ String b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public final /* synthetic */ String d;

            /* renamed from: com.luxin.yichuang.ui.act.ScPtVipActivity$j$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0064a implements glide.w_.a.i.b.a {
                public C0064a() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    j.this.a.f();
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a(String str) {
                this.d = str;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f(str);
            }

            /* JADX WARN: Type inference failed for: r6v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScPtVipActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                j.this.a.f();
                String str2 = "手机号" + this.d + "用户登录将自动升级为普通VIP会员";
                String str3 = this.d;
                SpannableString spannableString = new SpannableString(str2);
                int indexOf = str2.indexOf(str3);
                spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), indexOf, str3.length() + indexOf, 17);
                int indexOf2 = str2.indexOf("用户登录将自动");
                spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099696)), indexOf2, indexOf2 + 7, 17);
                var r6 = ScPtVipActivity.this;
                r6.l();
                TipPop tipPop = new TipPop(r6);
                tipPop.l0(spannableString);
                tipPop.p0(new C0064a());
                tipPop.a0();
                for (ScPtVipJhmBean scPtVipJhmBean : ScPtVipActivity.this.i) {
                    if (TextUtils.equals(scPtVipJhmBean.getCdk(), j.this.b)) {
                        scPtVipJhmBean.setSalesRemark(this.d);
                        ScPtVipActivity.this.U();
                        return;
                    }
                }
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public j(ScPtVipJhmTipPop scPtVipJhmTipPop, String str) {
            this.a = scPtVipJhmTipPop;
            this.b = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            String e0 = this.a.e0();
            if (TextUtils.isEmpty(e0)) {
                glide.w_.a.m.b.f("请输入手机号！");
                return;
            }
            if (e0.length() != 11) {
                glide.w_.a.m.b.f("请输入正确的手机号！");
                return;
            }
            PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
            phoneLoginRequest.setPhone(e0);
            phoneLoginRequest.setCdk(this.b);
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).s0(phoneLoginRequest).f(ScPtVipActivity.this.j()), new a(e0));
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.w_.a.i.b.a {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public final /* synthetic */ ScPtVipJhmMoreTipPop a;

            /* renamed from: com.luxin.yichuang.ui.act.ScPtVipActivity$k$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0065a extends BaseObserver<BaseObjectResponse<String>> {
                public C0065a() {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void a(int i, String str) {
                    glide.w_.a.m.b.f(str);
                }

                @Override // com.six.common.net.base.BaseObserver
                public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                    a.this.a.f();
                    ScPtVipActivity.this.S();
                    glide.w_.a.m.b.f(baseObjectResponse.getData());
                }

                @Override // com.six.common.net.base.BaseObserver
                public void e(String str) {
                }
            }

            public a(ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop) {
                this.a = scPtVipJhmMoreTipPop;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                String h0 = this.a.h0();
                String i0 = this.a.i0();
                PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
                phoneLoginRequest.setRemark(h0);
                phoneLoginRequest.setCdk(i0);
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).b(phoneLoginRequest).f(ScPtVipActivity.this.j()), new C0065a());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public k() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.ScPtVipActivity] */
        @Override // glide.w_.a.i.b.a
        public void affirm() {
            var r1 = ScPtVipActivity.this;
            r1.l();
            ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop = new ScPtVipJhmMoreTipPop(r1);
            scPtVipJhmMoreTipPop.j0(false);
            scPtVipJhmMoreTipPop.n0();
            scPtVipJhmMoreTipPop.l0(new a(scPtVipJhmMoreTipPop));
            scPtVipJhmMoreTipPop.a0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void X(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ScPtVipActivity.class));
    }

    public final void R() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).L2().f(j()), new h());
    }

    public final void S() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).Y().f(j()), new i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str, String str2, boolean z) {
        l();
        ScPtVipJhmMoreTipPop scPtVipJhmMoreTipPop = new ScPtVipJhmMoreTipPop(this);
        scPtVipJhmMoreTipPop.k0(str);
        scPtVipJhmMoreTipPop.j0(false);
        scPtVipJhmMoreTipPop.m0(str2);
        scPtVipJhmMoreTipPop.o0(str, z);
        scPtVipJhmMoreTipPop.n0();
        scPtVipJhmMoreTipPop.l0(new c(scPtVipJhmMoreTipPop, str, z));
        scPtVipJhmMoreTipPop.a0();
    }

    public final void U() {
        String obj = this.editSearch.getText().toString();
        ArrayList arrayList = new ArrayList();
        Iterator<ScPtVipJhmBean> it = this.i.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            ScPtVipJhmBean next = it.next();
            if (TextUtils.isEmpty(obj)) {
                arrayList.add(next);
            } else {
                String userName = next.getUserName();
                String userPhone = next.getUserPhone();
                String cdk = next.getCdk();
                String remark = next.getRemark();
                boolean z2 = !TextUtils.isEmpty(userName) && userName.contains(obj);
                boolean z3 = !TextUtils.isEmpty(userPhone) && userPhone.contains(obj);
                boolean z4 = !TextUtils.isEmpty(cdk) && cdk.contains(obj);
                if (!TextUtils.isEmpty(remark) && remark.contains(obj)) {
                    z = true;
                }
                if (z2 || z3 || z4 || z) {
                    arrayList.add(next);
                }
            }
        }
        if (this.g == 1) {
            if (arrayList.size() == 0) {
                this.flRv.setVisibility(8);
            } else {
                this.flRv.setVisibility(0);
            }
        }
        this.h.setList(arrayList);
    }

    public final void V() {
        String obj = this.editSearch.getText().toString();
        ArrayList arrayList = new ArrayList();
        Iterator<ScPtVipJhmBean> it = this.k.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            ScPtVipJhmBean next = it.next();
            if (TextUtils.isEmpty(obj)) {
                arrayList.add(next);
            } else {
                String userName = next.getUserName();
                String userPhone = next.getUserPhone();
                String cdk = next.getCdk();
                String remark = next.getRemark();
                boolean z2 = !TextUtils.isEmpty(userName) && userName.contains(obj);
                boolean z3 = !TextUtils.isEmpty(userPhone) && userPhone.contains(obj);
                boolean z4 = !TextUtils.isEmpty(cdk) && cdk.contains(obj);
                if (!TextUtils.isEmpty(remark) && remark.contains(obj)) {
                    z = true;
                }
                if (z2 || z3 || z4 || z) {
                    arrayList.add(next);
                }
            }
        }
        if (this.g == 0) {
            if (arrayList.size() == 0) {
                this.flRv.setVisibility(8);
            } else {
                this.flRv.setVisibility(0);
            }
        }
        this.j.setList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W(String str) {
        l();
        ScPtVipJhmTipPop scPtVipJhmTipPop = new ScPtVipJhmTipPop(this);
        scPtVipJhmTipPop.j0("用手机号激活");
        scPtVipJhmTipPop.i0("在下方输入手机号即可为他升级为普通VIP，并自动绑定你为老师");
        scPtVipJhmTipPop.g0(str);
        scPtVipJhmTipPop.k0("激活");
        scPtVipJhmTipPop.l0("取消");
        scPtVipJhmTipPop.m0();
        scPtVipJhmTipPop.f0(false);
        scPtVipJhmTipPop.h0(new j(scPtVipJhmTipPop, str));
        scPtVipJhmTipPop.a0();
    }

    public final void Y(ScPtVipJhmBean scPtVipJhmBean, int i2) {
        PhoneLoginRequest phoneLoginRequest = new PhoneLoginRequest();
        phoneLoginRequest.setCdk(scPtVipJhmBean.getCdk());
        int i3 = (scPtVipJhmBean.getStatus() == 1 || scPtVipJhmBean.getStatus() != 0) ? 0 : 1;
        phoneLoginRequest.setStatus(i3);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).O(phoneLoginRequest).f(j()), new g(scPtVipJhmBean, i3, i2));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_pt_vip;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_skip_sc, R.id.tv_search, R.id.tab_yet_jh, R.id.tab_no_jh, R.id.tv_copy_wa, R.id.tv_skip_sc_more_cunt, R.id.tv_sel_more, R.id.tv_sel_one})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tab_no_jh /* 2131364218 */:
                this.tabYetJh.setSel3(false);
                this.tabNoJh.setSel3(true);
                U();
                return;
            case R.id.tab_yet_jh /* 2131364237 */:
                this.tabYetJh.setSel3(true);
                this.tabNoJh.setSel3(false);
                U();
                return;
            case R.id.tv_copy_wa /* 2131364643 */:
                l();
                new PtYqmCopyWaPop(this).a0();
                return;
            case R.id.tv_search /* 2131365308 */:
                if (this.g == 0) {
                    V();
                    return;
                } else {
                    U();
                    return;
                }
            case R.id.tv_sel_more /* 2131365323 */:
                this.tvSelMore.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tvSelMore.setTextColor(Color.parseColor("#FFFFFF"));
                this.tvSelOne.setBackgroundResource(R.drawable.shape_sel_pt_jhm_one);
                this.tvSelOne.setTextColor(Color.parseColor("#A2A9C8"));
                this.g = 0;
                this.rvJhmMore.setVisibility(0);
                this.rvJhm.setVisibility(8);
                V();
                return;
            case R.id.tv_sel_one /* 2131365325 */:
                this.tvSelMore.setBackgroundResource(R.drawable.shape_sel_pt_jhm_one);
                this.tvSelMore.setTextColor(Color.parseColor("#A2A9C8"));
                this.tvSelOne.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
                this.tvSelOne.setTextColor(Color.parseColor("#FFFFFF"));
                this.g = 1;
                this.rvJhmMore.setVisibility(8);
                this.rvJhm.setVisibility(0);
                U();
                return;
            case R.id.tv_skip_sc /* 2131365396 */:
                l();
                TipPop tipPop = new TipPop(this);
                tipPop.l0("是否生成单次普通VIP激活码？");
                tipPop.i0("生成");
                tipPop.p0(new b());
                tipPop.a0();
                return;
            case R.id.tv_skip_sc_more_cunt /* 2131365397 */:
                l();
                TipPop tipPop2 = new TipPop(this);
                tipPop2.l0("是否定制不限次数激活普通VIP激活码？");
                tipPop2.i0("去定制");
                tipPop2.p0(new k());
                tipPop2.a0();
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("生成普通VIP激活码");
        this.tabNoJh.setSel3(true);
        RecyclerView recyclerView = this.rvJhmMore;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ScPtVipJhmMoreAdapter scPtVipJhmMoreAdapter = new ScPtVipJhmMoreAdapter(new ArrayList());
        this.j = scPtVipJhmMoreAdapter;
        scPtVipJhmMoreAdapter.addChildClickViewIds(new int[]{R.id.tv_copy, R.id.tv_jh_info_skip, R.id.tv_change_tag, R.id.tv_use_or_stop});
        this.j.setOnItemChildClickListener(new a());
        this.rvJhmMore.setAdapter(this.j);
        RecyclerView recyclerView2 = this.rvJhm;
        l();
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        ScPtVipJhmAdapter scPtVipJhmAdapter = new ScPtVipJhmAdapter(new ArrayList());
        this.h = scPtVipJhmAdapter;
        scPtVipJhmAdapter.addChildClickViewIds(new int[]{R.id.tv_copy, R.id.tv_bt_jh, R.id.tv_change_tag});
        this.h.setOnItemChildClickListener(new d());
        this.rvJhm.setAdapter(this.h);
        S();
        R();
        this.editSearch.addTextChangedListener(new e());
        this.editSearch.setOnEditorActionListener(new f());
        this.tvSelMore.setBackgroundResource(R.drawable.shape_sel_pt_jhm_more);
        this.tvSelMore.setTextColor(Color.parseColor("#FFFFFF"));
        this.tvSelOne.setBackgroundResource(R.drawable.shape_sel_pt_jhm_one);
        this.tvSelOne.setTextColor(Color.parseColor("#A2A9C8"));
        this.rvJhmMore.setVisibility(0);
        this.rvJhm.setVisibility(8);
    }
}
