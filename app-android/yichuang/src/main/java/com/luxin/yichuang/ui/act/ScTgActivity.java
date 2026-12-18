package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import butterknife.BindView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.TgCjGjMainDetailsBean;
import com.luxin.yichuang.bean.TgCjzMainDetailsBean;
import com.luxin.yichuang.bean.TgGjSelBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.pop.TipPop;
import com.six.common.view.NiceImageView;
import glide.r_.a.d.g0;
import glide.w_.a.f.d_;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.c0;
import o.d0;
import o.h0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgActivity extends BaseActivity {
    public static int C = 105;
    public int A;
    public long B;

    @BindView(R.id.card_sc_root)
    public CardView cardScRoot;

    @BindView(R.id.checkbox_xy)
    public CheckBox checkboxXy;

    @BindView(R.id.edit_sc_ms)
    public EditText editScMs;

    @BindView(R.id.edit_sc_price)
    public EditText editScPrice;

    @BindView(R.id.edit_sc_title)
    public EditText editScTitle;

    @BindView(R.id.fl_click_upload)
    public FrameLayout flClickUpload;

    @BindView(R.id.fl_sel_xg)
    public FrameLayout flSelXg;
    public String g;
    public AddPendantBean h;
    public AddBgBean i;

    @BindView(R.id.iv_delete)
    public ImageView ivDelete;

    @BindView(R.id.iv_sel_gj_type_bk)
    public ImageView ivSelGjTypeBk;

    @BindView(R.id.iv_sel_gj_type_kl)
    public ImageView ivSelGjTypeKl;

    @BindView(R.id.iv_sel_gj_type_klan)
    public ImageView ivSelGjTypeKlan;

    @BindView(R.id.iv_tg_cj_gj)
    public NiceImageView ivTgCjGj;

    @BindView(R.id.iv_tg_cjz1)
    public NiceImageView ivTgCjz1;

    @BindView(R.id.iv_tg_cjz2)
    public NiceImageView ivTgCjz2;

    @BindView(R.id.iv_tg_cjz3)
    public NiceImageView ivTgCjz3;

    @BindView(R.id.iv_tg_cjz4)
    public NiceImageView ivTgCjz4;

    @BindView(R.id.iv_xg_cover)
    public ImageView ivXgCover;
    public String j;
    public String k;

    @BindView(R.id.ll_no_pass)
    public LinearLayout llNoPass;

    @BindView(R.id.ll_open_protect)
    public LinearLayout llOpenProtect;

    @BindView(R.id.ll_sel_gj_kt_type)
    public LinearLayout llSelGjKtType;

    @BindView(R.id.ll_sel_tg_sc)
    public LinearLayout llSelTgSc;
    public String m;
    public BgBean n;
    public TemplateEntity o;
    public int p;
    public int q;
    public int r;

    @BindView(R.id.rl_yet_sel_tg_sc)
    public RelativeLayout rlYetSelTgSc;
    public int s;

    @BindView(R.id.switch_open_protect)
    public Switch switchOpenProtect;
    public double t;

    @BindView(R.id.tv_input_title_cunt)
    public TextView tvInputTitleCunt;

    @BindView(R.id.tv_ios_price)
    public TextView tvIosPrice;

    @BindView(R.id.tv_no_pass_content)
    public TextView tvNoPassContent;

    @BindView(R.id.tv_sc_ms_text_cunt)
    public TextView tvScMsTextCunt;

    @BindView(R.id.tv_sc_title)
    public TextView tvScTitle;

    @BindView(R.id.tv_sel_sc_type)
    public TextView tvSelScType;

    @BindView(R.id.tv_tg)
    public TextView tvTg;

    @BindView(R.id.tv_tg_sc_name)
    public TextView tvTgScName;

    @BindView(R.id.tv_xy)
    public TextView tvXy;
    public TgCjzMainDetailsBean u;
    public TgCjGjMainDetailsBean v;
    public boolean x;
    public String y;
    public boolean z;
    public Map<String, String> l = new HashMap();
    public List<Boolean> w = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a0 implements d.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScTgActivity.this.C("正在上传 请稍后\n（1/1）" + this.a + "%");
            }
        }

        public a0() {
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            ScTgActivity.this.tvTg.post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b0 extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ double d;
        public final /* synthetic */ String e;

        public b0(double d, String str) {
            this.d = d;
            this.e = str;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f("上传效果图失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            ScTgActivity.this.k = baseObjectResponse.getData();
            ScTgActivity.this.l.put(ScTgActivity.this.j, ScTgActivity.this.k);
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData：" + ScTgActivity.this.k);
            ScTgActivity.this.o0(this.d, this.e);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TypeToken<List<BgBean>> {
        public c(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ List d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TemplateEntity f130f;

        public d(List list, List list2, TemplateEntity templateEntity) {
            this.d = list;
            this.e = list2;
            this.f130f = templateEntity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ScTgActivity.this.z = false;
            glide.w_.a.m.b.f("校验失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            if (data.size() > 0) {
                for (String str2 : data) {
                    for (BgBean bgBean : this.d) {
                        if (TextUtils.equals(str2, bgBean.getDownloadUrl())) {
                            bgBean.setDownloadUrl("");
                            this.e.add(bgBean);
                        }
                        List<BgBean.ProductBean> productBeanList = bgBean.getProductBeanList();
                        if (productBeanList != null && productBeanList.size() > 0) {
                            for (BgBean.ProductBean productBean : productBeanList) {
                                if (TextUtils.equals(str2, productBean.getDownloadUrl())) {
                                    productBean.setDownloadUrl("");
                                    this.e.add(productBean);
                                }
                            }
                        }
                        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                        if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                            for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                                if (TextUtils.equals(str2, relevancePendantBean.getDownloadUrl())) {
                                    relevancePendantBean.setDownloadUrl("");
                                    this.e.add(relevancePendantBean);
                                }
                            }
                        }
                    }
                }
            }
            this.f130f.setBgBeanJson(glide.w_.a.m.f.a(this.d));
            if (this.e.size() == 0) {
                ScTgActivity.this.r0(this.e, this.f130f, this.d);
                return;
            }
            ScTgActivity.this.q = this.e.size();
            ScTgActivity.this.s0(this.e, this.f130f, this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ BgBean d;
        public final /* synthetic */ List e;

        public e(BgBean bgBean, List list) {
            this.d = bgBean;
            this.e = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ScTgActivity.this.z = false;
            glide.w_.a.m.b.f("校验失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            if (data.size() > 0) {
                for (String str2 : data) {
                    if (TextUtils.equals(str2, this.d.getDownloadUrl())) {
                        this.d.setDownloadUrl("");
                        this.e.add(this.d);
                    }
                    List<BgBean.ProductBean> productBeanList = this.d.getProductBeanList();
                    if (productBeanList != null && productBeanList.size() > 0) {
                        for (BgBean.ProductBean productBean : productBeanList) {
                            if (TextUtils.equals(str2, productBean.getDownloadUrl())) {
                                productBean.setDownloadUrl("");
                                this.e.add(productBean);
                            }
                        }
                    }
                    List<BgBean.RelevancePendantBean> relevancePendantBeanList = this.d.getRelevancePendantBeanList();
                    if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                        for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                            if (TextUtils.equals(str2, relevancePendantBean.getDownloadUrl())) {
                                relevancePendantBean.setDownloadUrl("");
                                this.e.add(relevancePendantBean);
                            }
                        }
                    }
                }
            }
            if (this.e.size() == 0) {
                ScTgActivity.this.q0(this.e);
                return;
            }
            ScTgActivity.this.q = this.e.size();
            ScTgActivity.this.t0(this.e);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<String>>> {
        public final /* synthetic */ PendantCustomEntity d;
        public final /* synthetic */ List e;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements d.b {

            /* renamed from: com.luxin.yichuang.ui.act.ScTgActivity$f$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0066a implements Runnable {
                public final /* synthetic */ int a;

                public RunnableC0066a(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int size = (ScTgActivity.this.q - glide.this.e.size()) + 1;
                    ScTgActivity.this.C("正在上传 请稍后\n(" + size + "/" + ScTgActivity.this.q + ")" + this.a + "%");
                }
            }

            public a() {
            }

            @Override // glide.w_.a.f.d_.b
            public void onProgress(int i) {
                ScTgActivity.this.tvTg.post(new RunnableC0066a(i));
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends BaseObserver<BaseObjectResponse<String>> {
            public b() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                glide.w_.a.m.b.f("上传挂件文件失败");
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                String data = baseObjectResponse.getData();
                glide.this.d.setDownloadUrl(data);
                f fVar = glide.this;
                ScTgActivity.this.v0(fVar.d);
                glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData：" + data);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public f(PendantCustomEntity pendantCustomEntity, List list) {
            this.d = pendantCustomEntity;
            this.e = list;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ScTgActivity.this.z = false;
            glide.w_.a.m.b.f("校验失败");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<String>> baseObjectResponse) {
            List<String> data = baseObjectResponse.getData();
            if (data.size() > 0) {
                Iterator<String> it = data.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next(), this.d.getDownloadUrl())) {
                        this.d.setDownloadUrl("");
                        this.e.add(this.d);
                    }
                }
            }
            if (this.e.size() == 0) {
                ScTgActivity.this.v0(this.d);
                return;
            }
            ScTgActivity.this.q = this.e.size();
            File file = new File(this.d.getPendantBgPath());
            if (file.exists()) {
                glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
                dVar.l(new a());
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), 2, glide.w_.a.b.b.i()), new b());
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements d.b {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = (ScTgActivity.this.q - g.this.a.size()) + 1;
                ScTgActivity.this.C("正在上传 请稍后\n(" + size + "/" + ScTgActivity.this.q + ")" + this.a + "%");
            }
        }

        public g(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            ScTgActivity.this.tvTg.post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ Object d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TemplateEntity f133f;
        public final /* synthetic */ List g;
        public final /* synthetic */ List h;

        public h(Object obj, List list, TemplateEntity templateEntity, List list2, List list3) {
            this.d = obj;
            this.e = list;
            this.f133f = templateEntity;
            this.g = list2;
            this.h = list3;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                ScTgActivity.this.r0(this.h, this.f133f, this.g);
            } else {
                ScTgActivity.this.s0(this.e, this.f133f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            String data = baseObjectResponse.getData();
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData：" + data);
            Object obj = this.d;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setDownloadUrl(data);
            }
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() != 0) {
                ScTgActivity.this.s0(this.e, this.f133f, this.g);
            } else {
                this.f133f.setBgBeanJson(glide.w_.a.m.f.a(this.g));
                ScTgActivity.this.r0(this.h, this.f133f, this.g);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            this.h.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                ScTgActivity.this.r0(this.h, this.f133f, this.g);
            } else {
                ScTgActivity.this.s0(this.e, this.f133f, this.g);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements d.b {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = (ScTgActivity.this.q - i.this.a.size()) + 1;
                ScTgActivity.this.C("正在上传 请稍后\n(" + size + "/" + ScTgActivity.this.q + ")" + this.a + "%");
            }
        }

        public i(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            ScTgActivity.this.tvTg.post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ Object d;
        public final /* synthetic */ List e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List f134f;

        public j(Object obj, List list, List list2) {
            this.d = obj;
            this.e = list;
            this.f134f = list2;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            this.f134f.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                ScTgActivity.this.q0(this.f134f);
            } else {
                ScTgActivity.this.t0(this.e);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            String data = baseObjectResponse.getData();
            glide.w_.a.m.a.f("testaaa", "走进了onSuccessHaveData：" + data);
            Object obj = this.d;
            if (obj instanceof BgBean) {
                ((BgBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.ProductBean) {
                ((BgBean.ProductBean) obj).setDownloadUrl(data);
            } else if (obj instanceof BgBean.RelevancePendantBean) {
                ((BgBean.RelevancePendantBean) obj).setDownloadUrl(data);
            }
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                ScTgActivity.this.q0(this.f134f);
            } else {
                ScTgActivity.this.t0(this.e);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            this.f134f.add(this.d);
            this.e.remove(this.d);
            glide.w_.a.m.a.f("testaaa", "剩余" + this.e.size());
            if (this.e.size() == 0) {
                ScTgActivity.this.q0(this.f134f);
            } else {
                ScTgActivity.this.t0(this.e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements TextWatcher {
        public k() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.length();
            if (length == 0) {
                ScTgActivity.this.tvInputTitleCunt.setTextColor(Color.parseColor("#9F9F9F"));
            } else {
                ScTgActivity.this.tvInputTitleCunt.setTextColor(glide.w_.a.m.c.p(2131099838));
            }
            ScTgActivity.this.tvInputTitleCunt.setText(String.valueOf(length));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;
        public final /* synthetic */ TemplateEntity b;
        public final /* synthetic */ List c;

        public l(List list, TemplateEntity templateEntity, List list2) {
            this.a = list;
            this.b = templateEntity;
            this.c = list2;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ScTgActivity.this.s0(this.a, this.b, this.c);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            ScTgActivity scTgActivity = ScTgActivity.this;
            scTgActivity.g0(scTgActivity.o);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<String>> {
        public m() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ScTgActivity.this.z = false;
            glide.w_.a.m.a.f("testaaa", "onError=" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            glide.w_.a.m.b.f("投稿成功");
            ScTgActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.w_.a.i.b.a {
        public final /* synthetic */ List a;

        public n(List list) {
            this.a = list;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            ScTgActivity.this.t0(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
            ScTgActivity scTgActivity = ScTgActivity.this;
            scTgActivity.f0(scTgActivity.n);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ TemplateEntity d;

        public o(TemplateEntity templateEntity) {
            this.d = templateEntity;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.f("testaaa", "onError=" + str);
            ScTgActivity.this.z = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            TemplateEntity templateEntity = (TemplateEntity) glide.w_.a.m.f.b(baseObjectResponse.getData(), TemplateEntity.class);
            glide.w_.a.m.a.f("testaaa", "data.getServiceId()=" + templateEntity.getServiceId());
            ScTgActivity.this.w0(templateEntity, this.d);
            glide.w_.a.m.b.f("投稿成功");
            ScTgActivity.this.finish();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends TypeToken<List<BgBean>> {
        public p(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends TypeToken<List<BgBean>> {
        public q(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TypeToken<List<BgBean>> {
        public r(ScTgActivity scTgActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends BaseObserver<BaseObjectResponse<String>> {
        public s() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.f("testaaa", "onError=" + str);
            ScTgActivity.this.z = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            glide.w_.a.m.a.f("testaaa", "onSuccessNoData=" + str);
            glide.w_.a.m.b.f("投稿成功");
            ScTgActivity.this.finish();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t implements InputFilter {
        public t(ScTgActivity scTgActivity) {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            String obj = spanned.toString();
            if (!obj.contains(".")) {
                if (obj.length() > 2) {
                    return "";
                }
                return null;
            }
            int indexOf = i4 - obj.indexOf(".");
            if ((indexOf == 1 && TextUtils.equals("0", charSequence)) || indexOf == 2) {
                return "";
            }
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class u implements TextWatcher {
        public u() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.length();
            if (length == 0) {
                ScTgActivity.this.tvScMsTextCunt.setTextColor(Color.parseColor("#9F9F9F"));
            } else {
                ScTgActivity.this.tvScMsTextCunt.setTextColor(glide.w_.a.m.c.p(2131099838));
            }
            ScTgActivity.this.tvScMsTextCunt.setText(String.valueOf(length));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class v implements TextWatcher {
        public final /* synthetic */ double[] a;

        public v(double[] dArr) {
            this.a = dArr;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() == 0) {
                ScTgActivity.this.tvIosPrice.setText("--");
                return;
            }
            double parseDouble = Double.parseDouble(editable.toString());
            if (parseDouble > 100.0d) {
                ScTgActivity.this.editScPrice.setText(String.valueOf(100));
                return;
            }
            for (double d : this.a) {
                Double valueOf = Double.valueOf(d);
                if (valueOf.doubleValue() >= parseDouble) {
                    ScTgActivity.this.t = valueOf.doubleValue();
                    ScTgActivity.this.tvIosPrice.setText(String.valueOf(valueOf));
                    return;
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
    public class w implements CompoundButton.OnCheckedChangeListener {
        public w() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                ScTgActivity.this.tvTg.setBackgroundResource(2131232580);
            } else {
                ScTgActivity.this.tvTg.setBackgroundResource(R.drawable.sel_login_btn_un);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class x extends BaseObserver<BaseObjectResponse<TgCjzMainDetailsBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TypeToken<List<BgBean>> {
            public a(x xVar) {
            }
        }

        public x() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgCjzMainDetailsBean> baseObjectResponse) {
            ScTgActivity.this.u = baseObjectResponse.getData();
            ScTgActivity scTgActivity = ScTgActivity.this;
            scTgActivity.editScTitle.setText(scTgActivity.u.getName());
            ScTgActivity scTgActivity2 = ScTgActivity.this;
            scTgActivity2.tvTgScName.setText(scTgActivity2.u.getName());
            if (!TextUtils.isEmpty(ScTgActivity.this.u.getTopicJson())) {
                List list = (List) glide.w_.a.m.f.c().fromJson(((TemplateEntity) glide.w_.a.m.f.b(ScTgActivity.this.u.getTopicJson(), TemplateEntity.class)).getBgBeanJson(), new a(this).getType());
                if (list.size() > 0) {
                    ScTgActivity.this.x = ((BgBean) list.get(0)).isProtect();
                    ScTgActivity scTgActivity3 = ScTgActivity.this;
                    scTgActivity3.switchOpenProtect.setChecked(scTgActivity3.x);
                }
            }
            List<TgCjzMainDetailsBean.ListDTO> list2 = ScTgActivity.this.u.getList();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ScTgActivity.this.ivTgCjz1);
            arrayList.add(ScTgActivity.this.ivTgCjz2);
            arrayList.add(ScTgActivity.this.ivTgCjz3);
            arrayList.add(ScTgActivity.this.ivTgCjz4);
            glide.g_.a.n.e i = new glide.g_.a.n.e().Z(2131099969).i(2131232369);
            if (list2.size() > 1) {
                ScTgActivity.this.ivTgCjGj.setVisibility(8);
                ScTgActivity.this.ivTgCjz1.setVisibility(0);
                ScTgActivity.this.ivTgCjz2.setVisibility(0);
                ScTgActivity.this.ivTgCjz3.setVisibility(0);
                ScTgActivity.this.ivTgCjz4.setVisibility(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    try {
                        if (i2 < list2.size()) {
                            ScTgActivity scTgActivity4 = ScTgActivity.this;
                            scTgActivity4.l();
                            glide.g_.a.b.w(scTgActivity4).t(list2.get(i2).getPicUrl()).q0(i).A0((ImageView) arrayList.get(i2));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else if (list2.size() > 0) {
                ScTgActivity.this.ivTgCjGj.setVisibility(0);
                ScTgActivity scTgActivity5 = ScTgActivity.this;
                scTgActivity5.l();
                glide.g_.a.b.w(scTgActivity5).t(list2.get(0).getPicUrl()).q0(i).A0(ScTgActivity.this.ivTgCjGj);
            }
            ScTgActivity.this.llSelTgSc.setVisibility(8);
            ScTgActivity.this.rlYetSelTgSc.setVisibility(0);
            ScTgActivity.this.ivDelete.setVisibility(8);
            ScTgActivity scTgActivity6 = ScTgActivity.this;
            scTgActivity6.editScMs.setText(scTgActivity6.u.getDescribe());
            ScTgActivity.this.editScPrice.setText(ScTgActivity.this.u.getPrice() + "");
            ScTgActivity scTgActivity7 = ScTgActivity.this;
            scTgActivity7.l();
            glide.g_.a.b.w(scTgActivity7).t(ScTgActivity.this.u.getCover()).Z(2131232369).i(2131232369).A0(ScTgActivity.this.ivXgCover);
            ScTgActivity.this.flClickUpload.setVisibility(8);
            ScTgActivity.this.flSelXg.setVisibility(0);
            ScTgActivity scTgActivity8 = ScTgActivity.this;
            scTgActivity8.j = scTgActivity8.u.getYulanVideo();
            ScTgActivity scTgActivity9 = ScTgActivity.this;
            scTgActivity9.k = scTgActivity9.u.getYulanVideo();
            ScTgActivity.this.l.put(ScTgActivity.this.j, ScTgActivity.this.k);
            if (TextUtils.isEmpty(ScTgActivity.this.y)) {
                return;
            }
            ScTgActivity.this.llNoPass.setVisibility(0);
            ScTgActivity scTgActivity10 = ScTgActivity.this;
            scTgActivity10.tvNoPassContent.setText(scTgActivity10.y);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class y extends BaseObserver<BaseObjectResponse<TgCjGjMainDetailsBean>> {
        public y() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TgCjGjMainDetailsBean> baseObjectResponse) {
            ScTgActivity.this.v = baseObjectResponse.getData();
            if (!TextUtils.isEmpty(ScTgActivity.this.v.getBgJson())) {
                BgBean bgBean = (BgBean) glide.w_.a.m.f.c().fromJson(ScTgActivity.this.v.getBgJson(), BgBean.class);
                ScTgActivity.this.x = bgBean.isProtect();
                ScTgActivity scTgActivity = ScTgActivity.this;
                scTgActivity.switchOpenProtect.setChecked(scTgActivity.x);
            }
            ScTgActivity.this.ivTgCjGj.setVisibility(0);
            ScTgActivity.this.ivTgCjz1.setVisibility(8);
            ScTgActivity.this.ivTgCjz2.setVisibility(8);
            ScTgActivity.this.ivTgCjz3.setVisibility(8);
            ScTgActivity.this.ivTgCjz4.setVisibility(8);
            ScTgActivity.this.llSelTgSc.setVisibility(8);
            ScTgActivity.this.rlYetSelTgSc.setVisibility(0);
            ScTgActivity.this.ivDelete.setVisibility(8);
            ScTgActivity scTgActivity2 = ScTgActivity.this;
            scTgActivity2.editScMs.setText(scTgActivity2.v.getDescribe());
            EditText editText = ScTgActivity.this.editScPrice;
            StringBuilder sb = new StringBuilder();
            sb.append(ScTgActivity.this.v.getPrice());
            String str2 = "";
            sb.append("");
            editText.setText(sb.toString());
            String str3 = ScTgActivity.this.g;
            str3.hashCode();
            if (str3.equals("场景")) {
                str2 = ScTgActivity.this.v.getPicUrl();
                ScTgActivity scTgActivity3 = ScTgActivity.this;
                scTgActivity3.editScTitle.setText(scTgActivity3.v.getName());
                ScTgActivity scTgActivity4 = ScTgActivity.this;
                scTgActivity4.tvTgScName.setText(scTgActivity4.v.getName());
            } else if (str3.equals("挂件")) {
                str2 = ScTgActivity.this.v.getUrl();
                ScTgActivity scTgActivity5 = ScTgActivity.this;
                scTgActivity5.editScTitle.setText(scTgActivity5.v.getPendantName());
                ScTgActivity scTgActivity6 = ScTgActivity.this;
                scTgActivity6.tvTgScName.setText(scTgActivity6.v.getPendantName());
            }
            if (ScTgActivity.this.v.isSvga()) {
                ScTgActivity.this.ivTgCjGj.setImageResource(R.drawable.icon_svga_cover);
            } else {
                ScTgActivity scTgActivity7 = ScTgActivity.this;
                scTgActivity7.l();
                glide.g_.a.b.w(scTgActivity7).t(str2).Z(2131232369).i(2131232369).A0(ScTgActivity.this.ivTgCjGj);
            }
            ScTgActivity scTgActivity8 = ScTgActivity.this;
            scTgActivity8.l();
            glide.g_.a.b.w(scTgActivity8).t(ScTgActivity.this.v.getCover()).Z(2131232369).i(2131232369).A0(ScTgActivity.this.ivXgCover);
            ScTgActivity.this.flClickUpload.setVisibility(8);
            ScTgActivity.this.flSelXg.setVisibility(0);
            ScTgActivity scTgActivity9 = ScTgActivity.this;
            scTgActivity9.j = scTgActivity9.v.getYulanVideo();
            ScTgActivity scTgActivity10 = ScTgActivity.this;
            scTgActivity10.k = scTgActivity10.v.getYulanVideo();
            ScTgActivity.this.l.put(ScTgActivity.this.j, ScTgActivity.this.k);
            if (TextUtils.isEmpty(ScTgActivity.this.y)) {
                return;
            }
            ScTgActivity.this.llNoPass.setVisibility(0);
            ScTgActivity scTgActivity11 = ScTgActivity.this;
            scTgActivity11.tvNoPassContent.setText(scTgActivity11.y);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class z extends BaseObserver<BaseObjectResponse<String>> {
        public final /* synthetic */ String d;
        public final /* synthetic */ double e;

        public z(String str, double d) {
            this.d = str;
            this.e = d;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ScTgActivity.this.z = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            g0 g0Var = new g0();
            g0Var.h(this.d);
            g0Var.i(this.e);
            g0Var.l(ScTgActivity.this.k);
            g0Var.g(ScTgActivity.this.s);
            g0Var.k(ScTgActivity.this.r);
            q.a.a.c.c().l(g0Var);
            glide.w_.a.m.b.f("修改投稿素材成功");
            ScTgActivity.this.finish();
        }
    }

    public static void j0(Activity activity, int i2, int i3) {
        Intent intent = new Intent(activity, (Class<?>) ScTgActivity.class);
        intent.putExtra("id", i2);
        intent.putExtra("type", i3);
        activity.startActivityForResult(intent, C);
    }

    public static void k0(Activity activity, int i2, int i3, String str) {
        Intent intent = new Intent(activity, (Class<?>) ScTgActivity.class);
        intent.putExtra("id", i2);
        intent.putExtra("type", i3);
        intent.putExtra("reason", str);
        activity.startActivityForResult(intent, C);
    }

    public final PendantCustomEntity c0(int i2) {
        PendantCustomEntity pendantCustomEntity = new PendantCustomEntity();
        String addBgOrQgLocalPath = this.i.getAddBgOrQgLocalPath();
        pendantCustomEntity.setPendantBgPath(addBgOrQgLocalPath);
        if (glide.w_.a.m.e.v(addBgOrQgLocalPath)) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(addBgOrQgLocalPath);
                mediaPlayer.prepare();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            long duration = mediaPlayer.getDuration();
            pendantCustomEntity.setIsVideo(true);
            pendantCustomEntity.setVideoTime(duration > 0 ? duration : 1L);
        } else {
            pendantCustomEntity.setVideoTime(1L);
            pendantCustomEntity.setIsVideo(false);
            pendantCustomEntity.setIsOpenVoice(false);
        }
        pendantCustomEntity.setPendantName("自定义1");
        if (i2 == 1) {
            pendantCustomEntity.setIsPickGreen(true);
        } else if (i2 == 2) {
            pendantCustomEntity.setIsPickGreen(false);
        } else if (i2 == 3) {
            pendantCustomEntity.setIsPickGreen(true);
            pendantCustomEntity.setKtColorType(1);
        }
        pendantCustomEntity.setIsFullScreen(false);
        pendantCustomEntity.setPlayType(1);
        pendantCustomEntity.setIsAutoPlay(true);
        pendantCustomEntity.setIsOpenVoice(true);
        pendantCustomEntity.setStrength(30);
        pendantCustomEntity.setChromaticAberration(70);
        pendantCustomEntity.setUserId(glide.w_.a.b.b.i());
        pendantCustomEntity.setCreateTime(System.currentTimeMillis());
        return pendantCustomEntity;
    }

    public final boolean d0() {
        if (System.currentTimeMillis() - this.B < 500) {
            return true;
        }
        this.B = System.currentTimeMillis();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(String str) {
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0(str);
        tipPop.g0();
        tipPop.r0();
        tipPop.h0("我知道了");
        tipPop.a0();
    }

    public final void f0(BgBean bgBean) {
        glide.w_.a.m.a.f("testhehe", "走了上传场景");
        glide.t_.a.f.f("testupdate").d("上传的场景json为" + glide.w_.a.m.f.a(bgBean), new Object[0]);
        C("请稍后...");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).T(bgBean).f(k()), new s());
    }

    public final void g0(TemplateEntity templateEntity) {
        glide.w_.a.m.a.f("testhehe", "走了上传场景组");
        glide.t_.a.f.f("testupdate").d("上传的场景组json为" + glide.w_.a.m.f.a(templateEntity), new Object[0]);
        C("请稍后...");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).N(templateEntity).f(k()), new o(templateEntity));
    }

    public void h0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.toLowerCase().endsWith(".svga")) {
            this.llSelGjKtType.setVisibility(8);
            this.ivTgCjGj.setImageResource(R.drawable.icon_svga_cover);
            this.A = 2;
        } else {
            this.llSelGjKtType.setVisibility(0);
            l();
            glide.g_.a.b.w(this).t(str).Z(2131232369).i(2131232369).A0(this.ivTgCjGj);
        }
        this.ivTgCjGj.setVisibility(0);
        this.llSelTgSc.setVisibility(8);
        this.rlYetSelTgSc.setVisibility(0);
    }

    public void i0() {
        this.editScPrice.setInputType(8194);
        this.editScPrice.setFilters(new InputFilter[]{new t(this)});
    }

    public final void l0(double d2, String str, String str2) {
        String yulanVideo;
        String name;
        String describe;
        double price;
        if (TextUtils.equals(this.g, "场景组")) {
            yulanVideo = this.u.getYulanVideo();
            name = this.u.getName();
            describe = this.u.getDescribe();
            price = this.u.getPrice();
        } else {
            yulanVideo = this.v.getYulanVideo();
            name = this.v.getName();
            describe = this.v.getDescribe();
            price = this.v.getPrice();
        }
        if (this.x == this.switchOpenProtect.isChecked() && TextUtils.equals(str, name) && TextUtils.equals(str2, describe) && TextUtils.equals(yulanVideo, this.k) && d2 == price) {
            this.z = false;
            glide.w_.a.m.b.f("未发现修改内容");
            return;
        }
        C("请稍后...");
        glide.w_.a.m.a.b("aaat", "xgPathUpUrl:" + this.k);
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.s);
        tdzZtRequest.setType(this.r);
        tdzZtRequest.setName(str);
        tdzZtRequest.setPrice(d2);
        tdzZtRequest.setYulanVideo(this.k);
        tdzZtRequest.setIosPrice(this.t);
        tdzZtRequest.setDescribe(str2);
        tdzZtRequest.setProtect(this.switchOpenProtect.isChecked());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).R2(tdzZtRequest).f(k()), new z(str, d2));
    }

    public final void m0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.s);
        tdzZtRequest.setType(this.r);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).m0(tdzZtRequest).f(k()), new x());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg;
    }

    public final void n0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(this.s);
        tdzZtRequest.setType(this.r);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).k(tdzZtRequest).f(k()), new y());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0024, code lost:
    
        if (r1.equals("挂件") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o0(double r5, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ScTgActivity.o0(double, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 100) {
            if (i2 != 2 || intent == null || glide.r_.a.n.c.l.size() <= 0) {
                return;
            }
            int i4 = this.p;
            if (i4 == 1) {
                this.j = glide.r_.a.n.c.l.get(0).getAddBgOrQgLocalPath();
                this.flClickUpload.setVisibility(8);
                this.flSelXg.setVisibility(0);
                l();
                glide.g_.a.b.w(this).t(this.j).Z(2131232369).i(2131232369).A0(this.ivXgCover);
                return;
            }
            if (i4 == 0) {
                String addBgOrQgLocalPath = glide.r_.a.n.c.l.get(0).getAddBgOrQgLocalPath();
                this.m = addBgOrQgLocalPath;
                h0(addBgOrQgLocalPath);
                String name = new File(this.m).getName();
                String k2 = glide.w_.a.m.e.k(this.m);
                if (!TextUtils.isEmpty(k2)) {
                    name = name.replace(k2, "");
                }
                if (!TextUtils.isEmpty(name) && name.length() > 16) {
                    name = name.substring(0, 8) + name.substring(name.length() - 8);
                }
                if (TextUtils.isEmpty(name)) {
                    name = "投稿场景素材";
                }
                this.editScTitle.setText(name);
                this.tvTgScName.setText(name);
                return;
            }
            return;
        }
        if (i3 != 200 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("tgGjSelBeanJson");
        if (!TextUtils.isEmpty(stringExtra)) {
            TgGjSelBean tgGjSelBean = (TgGjSelBean) glide.w_.a.m.f.c().fromJson(stringExtra, TgGjSelBean.class);
            this.i = tgGjSelBean.getAddBgBean();
            this.h = tgGjSelBean.getAddPendantBean();
            AddBgBean addBgBean = this.i;
            if (addBgBean != null) {
                String addBgOrQgLocalPath2 = addBgBean.getAddBgOrQgLocalPath();
                h0(addBgOrQgLocalPath2);
                String name2 = new File(addBgOrQgLocalPath2).getName();
                String k3 = glide.w_.a.m.e.k(addBgOrQgLocalPath2);
                if (!TextUtils.isEmpty(k3)) {
                    name2 = name2.replace(k3, "");
                }
                if (!TextUtils.isEmpty(name2) && name2.length() > 16) {
                    name2 = name2.substring(0, 8) + name2.substring(name2.length() - 8);
                }
                if (TextUtils.isEmpty(name2)) {
                    name2 = "投稿挂件素材";
                }
                this.editScTitle.setText(name2);
                this.tvTgScName.setText(name2);
            }
            AddPendantBean addPendantBean = this.h;
            if (addPendantBean != null && addPendantBean.getPendantCustomEntity() != null) {
                PendantCustomEntity pendantCustomEntity = this.h.getPendantCustomEntity();
                h0(pendantCustomEntity.getPendantBgPath());
                this.editScTitle.setText(pendantCustomEntity.getPendantName());
                this.tvTgScName.setText(pendantCustomEntity.getPendantName());
            }
        }
        long longExtra = intent.getLongExtra("cjzId", 0L);
        if (longExtra != 0) {
            TemplateEntity B = glide.r_.a.n.g.s.i().B(Long.valueOf(longExtra));
            this.o = B;
            if (B != null) {
                List<BgBean> list = (List) glide.w_.a.m.f.c().fromJson(this.o.getBgBeanJson(), new a(this).getType());
                ArrayList arrayList = new ArrayList();
                l();
                String absolutePath = getExternalFilesDir("bg_file").getAbsolutePath();
                String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
                for (BgBean bgBean : list) {
                    String bgPath = bgBean.getBgPath();
                    boolean z2 = (bgPath.contains(absolutePath) || !bgPath.contains(absolutePath2) || bgPath.contains("material/jie_ping") || bgPath.contains(glide.w_.a.b.b.i())) ? false : true;
                    Iterator<BgBean.RelevancePendantBean> it = bgBean.getRelevancePendantBeanList().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String pendantBgPath = it.next().getPendantBgPath();
                        if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(glide.w_.a.b.b.i())) {
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                        arrayList.add(bgBean);
                    }
                }
                this.o.setBgBeanJson(glide.w_.a.m.f.a(arrayList));
                this.editScTitle.setText(this.o.getTemplateName());
                this.tvTgScName.setText(this.o.getTemplateName());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.ivTgCjz1);
                arrayList2.add(this.ivTgCjz2);
                arrayList2.add(this.ivTgCjz3);
                arrayList2.add(this.ivTgCjz4);
                glide.g_.a.n.e i5 = new glide.g_.a.n.e().Z(2131099969).i(2131232369);
                List list2 = (List) new Gson().fromJson(this.o.getBgBeanJson(), new b(this).getType());
                if (list2.size() > 1) {
                    this.ivTgCjGj.setVisibility(8);
                    this.ivTgCjz1.setVisibility(0);
                    this.ivTgCjz2.setVisibility(0);
                    this.ivTgCjz3.setVisibility(0);
                    this.ivTgCjz4.setVisibility(0);
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        try {
                            if (i6 < list2.size()) {
                                l();
                                glide.g_.a.b.w(this).t(((BgBean) list2.get(i6)).getBgPath()).q0(i5).A0((ImageView) arrayList2.get(i6));
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                } else {
                    this.ivTgCjGj.setVisibility(0);
                    l();
                    glide.g_.a.b.w(this).t(((BgBean) list2.get(0)).getBgPath()).q0(i5).A0(this.ivTgCjGj);
                }
                this.llSelTgSc.setVisibility(8);
                this.rlYetSelTgSc.setVisibility(0);
            }
        }
        String stringExtra2 = intent.getStringExtra("bgBeanJson");
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        BgBean bgBean2 = (BgBean) glide.w_.a.m.f.c().fromJson(stringExtra2, BgBean.class);
        this.n = bgBean2;
        if (bgBean2 != null) {
            h0(bgBean2.getBgPath());
            this.editScTitle.setText(this.n.getBgName());
            this.tvTgScName.setText(this.n.getBgName());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004e, code lost:
    
        if (r8.equals("场景组") == false) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @butterknife.OnClick({com.luxin.yichuang.R.id.tv_help, com.luxin.yichuang.R.id.ll_sel_tg_sc, com.luxin.yichuang.R.id.iv_delete, com.luxin.yichuang.R.id.fl_click_upload, com.luxin.yichuang.R.id.tv_click_change_xg, com.luxin.yichuang.R.id.tv_tg, com.luxin.yichuang.R.id.ll_sel_gj_type_kl, com.luxin.yichuang.R.id.ll_sel_gj_type_klan, com.luxin.yichuang.R.id.ll_sel_gj_type_bk})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewClicked(android.view.View r8) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.ScTgActivity.onViewClicked(android.view.View):void");
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        i0();
        if (this.s == 0) {
            this.tvTg.setText("投稿");
            return;
        }
        this.llSelGjKtType.setVisibility(8);
        this.tvTg.setText("修改投稿素材");
        String str = this.g;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 718453:
                if (str.equals("场景")) {
                    c2 = 0;
                    break;
                }
                break;
            case 805940:
                if (str.equals("挂件")) {
                    c2 = 1;
                    break;
                }
                break;
            case 22304495:
                if (str.equals("场景组")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                n0();
                return;
            case 2:
                m0();
                return;
            default:
                return;
        }
    }

    public void p0(BgBean bgBean) {
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float x2 = glide.w_.a.m.c.x();
        bgBean.setYunJinDownloadJson(bgBean.getYunJinEntityJson());
        bgBean.setFenShenDownloadJson(bgBean.getFenShenJson());
        if (bgBean.getBgType() == 1) {
            bgBean.setBgType(0);
        }
        bgBean.setScreenWidth(glide.w_.a.m.c.y());
        bgBean.setScreenHeight(x2);
        bgBean.setServiceId(0L);
        bgBean.setUpdGjAutoShow(2);
        if (glide.w_.a.m.e.v(bgBean.getBgPath())) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(bgBean.getBgPath());
                mediaPlayer.prepare();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            bgBean.setTime(mediaPlayer.getDuration());
        }
        bgBean.setProtect(this.switchOpenProtect.isChecked());
        if (TextUtils.isEmpty(bgBean.getDownloadUrl())) {
            arrayList.add(bgBean);
        } else {
            if (bgBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                bgBean.setDownloadUrl(bgBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
            }
            arrayList2.add(bgBean.getDownloadUrl());
        }
        List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
        if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
            for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                relevancePendantBean.setServiceId(0L);
                relevancePendantBean.setScreenWidth(glide.w_.a.m.c.y());
                relevancePendantBean.setScreenHeight(x2);
                if (TextUtils.isEmpty(relevancePendantBean.getDownloadUrl())) {
                    arrayList.add(relevancePendantBean);
                } else {
                    if (relevancePendantBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                        relevancePendantBean.setDownloadUrl(relevancePendantBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                    }
                    arrayList2.add(relevancePendantBean.getDownloadUrl());
                }
            }
        }
        C("请稍后...");
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(arrayList2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new e(bgBean, arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle(this.g + "投稿");
        this.llSelTgSc.setVisibility(0);
        this.rlYetSelTgSc.setVisibility(8);
        this.flClickUpload.setVisibility(0);
        this.flSelXg.setVisibility(8);
        this.tvSelScType.setText("点击选择上传的" + this.g);
        this.llNoPass.setVisibility(8);
        this.switchOpenProtect.setChecked(true);
        if (this.r == 3) {
            this.llOpenProtect.setVisibility(8);
        } else {
            this.llSelGjKtType.setVisibility(8);
        }
        SpannableString spannableString = new SpannableString("我已阅读并同意《易创相机用户投稿服务协议》");
        spannableString.setSpan(new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838)), 7, 21, 17);
        l();
        spannableString.setSpan(new glide.w_.a.k.a(this, "用户投稿服务协议", "http://api.ycxj.top/orther/com/sucaixieyi.html"), 7, 21, 17);
        this.tvXy.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
        this.tvXy.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvXy.setText(spannableString);
        this.tvScTitle.setText(this.g + "标题");
        this.editScTitle.addTextChangedListener(new k());
        this.editScMs.addTextChangedListener(new u());
        this.editScPrice.addTextChangedListener(new v(new double[]{1.0d, 2.0d, 3.0d, 4.0d, 5.0d, 6.0d, 7.0d, 8.0d, 9.0d, 10.0d, 11.0d, 12.0d, 13.0d, 14.0d, 15.0d, 16.0d, 17.0d, 18.0d, 19.0d, 20.0d, 21.0d, 22.0d, 23.0d, 24.0d, 25.0d, 26.0d, 27.0d, 28.0d, 29.0d, 30.0d, 31.0d, 32.0d, 33.0d, 34.0d, 35.0d, 36.0d, 37.0d, 38.0d, 39.0d, 40.0d, 45.0d, 50.0d, 55.0d, 60.0d, 65.0d, 70.0d, 75.0d, 80.0d, 85.0d, 90.0d, 95.0d, 100.0d}));
        this.checkboxXy.setOnCheckedChangeListener(new w());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q0(List<Object> list) {
        if (list.size() <= 0) {
            f0(this.n);
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("有" + list.size() + "张图片上传失败,是否继续重新上传?");
        tipPop.j0("取消");
        tipPop.i0("重试");
        tipPop.p0(new n(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r0(List<Object> list, TemplateEntity templateEntity, List<BgBean> list2) {
        if (list.size() <= 0) {
            g0(this.o);
            return;
        }
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.l0("有" + list.size() + "张图片上传失败,是否继续重新上传?");
        tipPop.j0("取消");
        tipPop.i0("重试");
        tipPop.p0(new l(list, templateEntity, list2));
    }

    public void s0(List<Object> list, TemplateEntity templateEntity, List<BgBean> list2) {
        String str;
        ArrayList arrayList = new ArrayList();
        C("正在上传 请稍后\n（" + ((this.q - list.size()) + 1) + "/" + this.q + "）0%");
        if (list.size() <= 0) {
            r0(arrayList, templateEntity, list2);
            return;
        }
        int i2 = 0;
        Object obj = list.get(0);
        if (obj instanceof BgBean) {
            str = ((BgBean) obj).getBgPath();
        } else if (obj instanceof BgBean.ProductBean) {
            str = ((BgBean.ProductBean) obj).getProductPath();
            i2 = 1;
        } else if (obj instanceof BgBean.RelevancePendantBean) {
            str = ((BgBean.RelevancePendantBean) obj).getPendantBgPath();
            i2 = 2;
        } else {
            str = "";
        }
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new g(list));
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), i2, glide.w_.a.b.b.i()), new h(obj, list, templateEntity, list2, arrayList));
            return;
        }
        if ((obj instanceof BgBean.ProductBean) && str.startsWith("http")) {
            ((BgBean.ProductBean) obj).setDownloadUrl(str);
            list.remove(obj);
            glide.w_.a.m.a.f("testaaa", "剩余" + list.size());
            if (list.size() != 0) {
                s0(list, templateEntity, list2);
            } else {
                templateEntity.setBgBeanJson(glide.w_.a.m.f.a(list2));
                r0(arrayList, templateEntity, list2);
            }
        }
    }

    public void t0(List<Object> list) {
        String str;
        ArrayList arrayList = new ArrayList();
        C("正在上传 请稍后\n（" + ((this.q - list.size()) + 1) + "/" + this.q + "）0%");
        if (list.size() <= 0) {
            q0(arrayList);
            return;
        }
        int i2 = 0;
        Object obj = list.get(0);
        if (obj instanceof BgBean) {
            str = ((BgBean) obj).getBgPath();
        } else if (obj instanceof BgBean.ProductBean) {
            str = ((BgBean.ProductBean) obj).getProductPath();
            i2 = 1;
        } else if (obj instanceof BgBean.RelevancePendantBean) {
            str = ((BgBean.RelevancePendantBean) obj).getPendantBgPath();
            i2 = 2;
        } else {
            str = "";
        }
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new i(list));
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), i2, glide.w_.a.b.b.i()), new j(obj, list, arrayList));
            return;
        }
        if ((obj instanceof BgBean.ProductBean) && str.startsWith("http")) {
            ((BgBean.ProductBean) obj).setDownloadUrl(str);
            list.remove(obj);
            glide.w_.a.m.a.f("testaaa", "剩余" + list.size());
            if (list.size() == 0) {
                q0(arrayList);
            } else {
                t0(list);
            }
        }
    }

    public void u0(PendantCustomEntity pendantCustomEntity) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (TextUtils.isEmpty(pendantCustomEntity.getDownloadUrl())) {
            arrayList.add(pendantCustomEntity);
        } else {
            if (pendantCustomEntity.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                pendantCustomEntity.setDownloadUrl(pendantCustomEntity.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
            }
            arrayList2.add(pendantCustomEntity.getDownloadUrl());
        }
        C("请稍后...");
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(arrayList2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new f(pendantCustomEntity, arrayList));
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        int intExtra = intent.getIntExtra("type", 0);
        this.r = intExtra;
        if (intExtra == 1) {
            this.g = "场景组";
        } else if (intExtra == 2) {
            this.g = "场景";
        } else if (intExtra == 3) {
            this.g = "挂件";
        }
        this.s = intent.getIntExtra("id", 0);
        this.y = intent.getStringExtra("reason");
    }

    public void v0(PendantCustomEntity pendantCustomEntity) {
        if (glide.w_.a.m.e.v(pendantCustomEntity.getPendantBgPath())) {
            long videoTime = pendantCustomEntity.getVideoTime();
            if (videoTime <= 1) {
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(pendantCustomEntity.getPendantBgPath());
                    mediaPlayer.prepare();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                pendantCustomEntity.setTime(mediaPlayer.getDuration());
            } else {
                pendantCustomEntity.setTime(videoTime);
            }
        }
        glide.w_.a.m.a.f("testhehe", "走了上传挂件");
        glide.t_.a.f.f("testupdate").d("上传的挂件json为" + glide.w_.a.m.f.a(pendantCustomEntity), new Object[0]);
        C("请稍后...");
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).l1(pendantCustomEntity).f(k()), new m());
    }

    public TemplateEntity w0(TemplateEntity templateEntity, TemplateEntity templateEntity2) {
        List list = (List) new Gson().fromJson(templateEntity2.getBgBeanJson(), new p(this).getType());
        int i2 = 0;
        for (BgBean bgBean : (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new q(this).getType())) {
            BgBean bgBean2 = (BgBean) list.get(i2);
            bgBean2.setServiceId(bgBean.getServiceId());
            if (this.w.size() > i2) {
                bgBean2.setProtect(this.w.get(i2).booleanValue());
            }
            if (bgBean.getRelevancePendantBeanList().size() != 0) {
                for (int i3 = 0; i3 < bgBean.getRelevancePendantBeanList().size(); i3++) {
                    bgBean2.getRelevancePendantBeanList().get(i3).setServiceId(bgBean.getRelevancePendantBeanList().get(i3).getServiceId());
                }
            }
            i2++;
        }
        TemplateEntity B = glide.r_.a.n.g.s.i().B(templateEntity2.getId());
        List list2 = (List) new Gson().fromJson(B.getBgBeanJson(), new r(this).getType());
        ArrayList arrayList = new ArrayList(list2);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            BgBean bgBean3 = (BgBean) arrayList.get(i4);
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    BgBean bgBean4 = (BgBean) it.next();
                    if (TextUtils.equals(bgBean3.getBgPath(), bgBean4.getBgPath()) && bgBean3.getCreteTime() == bgBean4.getCreteTime() && TextUtils.equals(bgBean3.getBgName(), bgBean4.getBgName())) {
                        list2.remove(i4);
                        list2.add(i4, bgBean4);
                        break;
                    }
                }
            }
        }
        B.setServiceId(templateEntity.getServiceId());
        B.setBgBeanJson(glide.w_.a.m.f.a(list2));
        B.setZtType(1);
        B.setUserId(glide.w_.a.b.b.i());
        glide.r_.a.n.g.s.i().H(B);
        return B;
    }

    public void x0(TemplateEntity templateEntity) {
        List<BgBean> list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new c(this).getType());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float x2 = glide.w_.a.m.c.x();
        if (list.size() > 0) {
            for (BgBean bgBean : list) {
                bgBean.setYunJinDownloadJson(bgBean.getYunJinEntityJson());
                bgBean.setFenShenDownloadJson(bgBean.getFenShenJson());
                this.w.add(Boolean.valueOf(bgBean.isProtect()));
                if (bgBean.getBgType() == 1) {
                    bgBean.setBgType(0);
                }
                bgBean.setScreenWidth(glide.w_.a.m.c.y());
                bgBean.setScreenHeight(x2);
                bgBean.setServiceId(0L);
                bgBean.setProtect(this.switchOpenProtect.isChecked());
                bgBean.setUpdGjAutoShow(2);
                if (TextUtils.isEmpty(bgBean.getDownloadUrl())) {
                    arrayList.add(bgBean);
                } else {
                    if (bgBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                        bgBean.setDownloadUrl(bgBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                    }
                    arrayList2.add(bgBean.getDownloadUrl());
                }
                List<BgBean.RelevancePendantBean> relevancePendantBeanList = bgBean.getRelevancePendantBeanList();
                if (relevancePendantBeanList != null && relevancePendantBeanList.size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : relevancePendantBeanList) {
                        relevancePendantBean.setServiceId(0L);
                        relevancePendantBean.setScreenWidth(glide.w_.a.m.c.y());
                        relevancePendantBean.setScreenHeight(x2);
                        if (TextUtils.isEmpty(relevancePendantBean.getDownloadUrl())) {
                            arrayList.add(relevancePendantBean);
                        } else {
                            if (relevancePendantBean.getDownloadUrl().contains("http://mohevideo.szweiyuchen.com")) {
                                relevancePendantBean.setDownloadUrl(relevancePendantBean.getDownloadUrl().replace("http://mohevideo.szweiyuchen.com", "http://sucai.ycxj.top/upload"));
                            }
                            arrayList2.add(relevancePendantBean.getDownloadUrl());
                        }
                    }
                }
            }
        }
        C("请稍后...");
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setFiles(arrayList2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).b0(tdScRequest), new d(list, arrayList, templateEntity));
    }
}
