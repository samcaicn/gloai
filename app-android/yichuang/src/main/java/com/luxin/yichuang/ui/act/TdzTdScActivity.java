package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LiveThemeAdapter;
import com.luxin.yichuang.adapter.TdzFcAdapter;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TdScBuyTdzBean;
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.luxin.yichuang.bean.TdzPayScBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.DownloadThemeScenePop;
import com.luxin.yichuang.pop.TdScBuyPop;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.template.db.entity.ThemeEntity;
import com.luxin.yichuang.view.MyLL;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.n.g.s;
import glide.r_.a.n.g.t;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzTdScActivity extends BaseActivity {
    public TdzFcAdapter g;
    public LiveThemeAdapter i;

    @BindView(R.id.iv_tdz_tx)
    public ImageView ivTdzTx;

    @BindView(R.id.iv_zk_sq)
    public ImageView ivZkSq;
    public int k;
    public boolean l;
    public boolean m;

    @BindView(R.id.myLL)
    public MyLL myLL;
    public boolean n;
    public boolean o;
    public int p;
    public TdScBuyPop r;

    @BindView(R.id.rv_tdz_fc)
    public RecyclerView rvTdzFc;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;
    public boolean s;
    public List<TdScBuyTdzBean.SellerNameDTO> t;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_by_sc)
    public TextView tvBySc;

    @BindView(R.id.tv_tdz_fc_title)
    public TextView tvTdzFcTitle;

    @BindView(R.id.tv_tdz_info_sq)
    public TextView tvTdzInfoSq;

    @BindView(R.id.tv_tdz_info_zk)
    public TextView tvTdzInfoZk;

    @BindView(R.id.tv_tdz_name)
    public TextView tvTdzName;

    @BindView(R.id.tv_tdz_zt_num)
    public TextView tvTdzZtNum;

    @BindView(R.id.tv_yet_buy)
    public TextView tvYetBuy;

    @BindView(R.id.tv_zt_num)
    public TextView tvZtNum;
    public TdScBuyTdzBean.SellerNameDTO u;
    public int h = 1;
    public final List<LiveThemeBean> j = new ArrayList();
    public List<TdScPackBean> q = new ArrayList();
    public final List<LiveThemeBean> v = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public a(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            TdzTdScActivity.this.C("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;
            public final /* synthetic */ glide.r_.a.n.a b;

            /* renamed from: com.luxin.yichuang.ui.act.TdzTdScActivity$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0081a implements Runnable {

                /* renamed from: com.luxin.yichuang.ui.act.TdzTdScActivity$b$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0082a implements glide.w_.a.i.b.a {
                    public C0082a() {
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
                    @Override // glide.w_.a.i.b.a
                    public void affirm() {
                        var r0 = TdzTdScActivity.this;
                        r0.l();
                        MaterialThemeActivity.U0(r0, b.this.a);
                    }

                    @Override // glide.w_.a.i.b.a
                    public void cancel() {
                    }
                }

                public RunnableC0081a() {
                }

                /* JADX WARN: Type inference failed for: r0v10, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
                /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
                @Override // java.lang.Runnable
                public void run() {
                    String m = a.this.b.m();
                    if (TextUtils.isEmpty(m)) {
                        glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                        var r0 = TdzTdScActivity.this;
                        r0.l();
                        MaterialThemeActivity.U0(r0, b.this.a);
                        return;
                    }
                    var r2 = TdzTdScActivity.this;
                    r2.l();
                    TipPop tipPop = new TipPop(r2);
                    String str = "此场景组名称本地已存在，将改名为：" + m;
                    int indexOf = str.indexOf(m);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                    tipPop.l0(spannableString);
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("知道了");
                    tipPop.p0(new C0082a());
                    tipPop.a0();
                }
            }

            public a(TemplateEntity templateEntity, glide.r_.a.n.a aVar) {
                this.a = templateEntity;
                this.b = aVar;
            }

            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                s.i().H(this.a);
                TdzTdScActivity.this.m().post(new RunnableC0081a());
            }
        }

        public b(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            glide.t_.a.f.f("testupdate").d("下载完场景组json为" + this.a.getThemejson(), new Object[0]);
            glide.r_.a.n.a aVar = new glide.r_.a.n.a();
            TemplateEntity f2 = aVar.f(this.a, false);
            z.i(f2, new a(f2, aVar));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ glide.r_.a.n.a b;
        public final /* synthetic */ LiveThemeBean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {

            /* renamed from: com.luxin.yichuang.ui.act.TdzTdScActivity$c$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0083a implements glide.w_.a.i.b.a {
                public C0083a() {
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    var r0 = TdzTdScActivity.this;
                    r0.l();
                    MaterialThemeActivity.U0(r0, c.this.c);
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
            /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
            @Override // java.lang.Runnable
            public void run() {
                String m = c.this.b.m();
                if (TextUtils.isEmpty(m)) {
                    glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                    var r0 = TdzTdScActivity.this;
                    r0.l();
                    MaterialThemeActivity.U0(r0, c.this.c);
                    return;
                }
                var r2 = TdzTdScActivity.this;
                r2.l();
                TipPop tipPop = new TipPop(r2);
                String str = "此场景组名称本地已存在，将改名为：" + m;
                int indexOf = str.indexOf(m);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                tipPop.l0(spannableString);
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new C0083a());
                tipPop.a0();
            }
        }

        public c(TemplateEntity templateEntity, glide.r_.a.n.a aVar, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = aVar;
            this.c = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            s.i().H(this.a);
            TdzTdScActivity.this.m().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<List<TdScPackBean>>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<List<TdScBuyTdzBean.SellerNameDTO>>> {
            public a() {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<List<TdScBuyTdzBean.SellerNameDTO>> baseObjectResponse) {
                TdzTdScActivity.this.t = new ArrayList();
                TdzTdScActivity.this.t.addAll(baseObjectResponse.getData());
                if (TextUtils.equals(String.valueOf(TdzTdScActivity.this.k), glide.w_.a.b.b.j().getUpUserId())) {
                    TdzTdScActivity.this.l = true;
                }
                Iterator it = TdzTdScActivity.this.t.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TdScBuyTdzBean.SellerNameDTO sellerNameDTO = (TdScBuyTdzBean.SellerNameDTO) it.next();
                    if (TdzTdScActivity.this.k == sellerNameDTO.getUserId()) {
                        TdzTdScActivity.this.l = true;
                        TdzTdScActivity.this.u = sellerNameDTO;
                        break;
                    }
                }
                if (!TdzTdScActivity.this.l) {
                    TdzTdScActivity.this.v0();
                } else {
                    TdzTdScActivity.this.tvBySc.setVisibility(8);
                    TdzTdScActivity.this.t0();
                }
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdScPackBean>> baseObjectResponse) {
            TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
            if (tdzTdScActivity.tvTdzFcTitle == null) {
                return;
            }
            tdzTdScActivity.q.clear();
            TdzTdScActivity.this.q.addAll(baseObjectResponse.getData());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p1().f(TdzTdScActivity.this.k()), new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int lineCount;
                TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
                if (tdzTdScActivity.rvTdzFc != null && (lineCount = tdzTdScActivity.tvTdzInfoSq.getLineCount()) > 0) {
                    int ellipsisCount = TdzTdScActivity.this.tvTdzInfoSq.getLayout().getEllipsisCount(lineCount - 1);
                    glide.w_.a.m.a.b("aaat", "ellipsisCount:" + ellipsisCount);
                    if (ellipsisCount > 0) {
                        TdzTdScActivity.this.ivZkSq.setVisibility(0);
                    }
                }
            }
        }

        public e() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (TdzTdScActivity.this.rvTdzFc == null) {
                return;
            }
            if (baseObjectResponse.getData().getFiles().size() > 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (TdzInfoBean.FilesDTO filesDTO : baseObjectResponse.getData().getFiles()) {
                    if (TextUtils.isEmpty(filesDTO.getReason())) {
                        arrayList.add(new PhotoBean(filesDTO.getUrl()));
                        arrayList2.add(filesDTO);
                    }
                }
                glide.w_.a.h.b.e(arrayList);
                if (arrayList2.size() > 0) {
                    TdzTdScActivity.this.tvTdzFcTitle.setVisibility(0);
                    TdzTdScActivity.this.rvTdzFc.setVisibility(0);
                    TdzTdScActivity.this.g.setList(arrayList2);
                }
            }
            TdzInfoBean data = baseObjectResponse.getData();
            TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
            tdzTdScActivity.l();
            glide.g_.a.b.w(tdzTdScActivity).t(data.getTouXiang()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(TdzTdScActivity.this.ivTdzTx);
            if (data.getPayState() > 0) {
                TdzTdScActivity.this.tvYetBuy.setVisibility(0);
            }
            TdzTdScActivity.this.tvTdzName.setText(data.getNickName());
            if (TextUtils.isEmpty(data.getJianjie())) {
                TdzTdScActivity.this.tvTdzInfoSq.setVisibility(8);
                TdzTdScActivity.this.tvTdzInfoZk.setVisibility(8);
            } else {
                TdzTdScActivity.this.tvTdzInfoSq.setText(data.getJianjie());
                TdzTdScActivity.this.tvTdzInfoZk.setText(data.getJianjie());
            }
            TdzTdScActivity.this.m().post(new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<TdzPayScBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdzPayScBean>> baseObjectResponse) {
            if (TdzTdScActivity.this.rvTdzFc == null) {
                return;
            }
            for (TdzPayScBean tdzPayScBean : baseObjectResponse.getData()) {
                if (tdzPayScBean.getPayType() == 1) {
                    TdzTdScActivity.this.n = true;
                }
                if (tdzPayScBean.getPayType() == 2) {
                    TdzTdScActivity.this.m = true;
                }
                if (tdzPayScBean.getPayType() == 4) {
                    TdzTdScActivity.this.o = true;
                }
            }
            TdzTdScActivity.this.t0();
            TdzTdScActivity.this.u0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
            if (tdzTdScActivity.rvZt == null) {
                return;
            }
            tdzTdScActivity.o0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            if (TdzTdScActivity.this.rvZt == null) {
                return;
            }
            List<LiveThemeBean> data = baseObjectResponse.getData();
            TdzTdScActivity.this.j.clear();
            TdzTdScActivity.this.j.addAll(data);
            TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
            tdzTdScActivity.tvZtNum.setText(String.valueOf(tdzTdScActivity.j.size()));
            TdzTdScActivity.this.tvTdzZtNum.setText("TA分享的团队素材（" + TdzTdScActivity.this.j.size() + "个场景组）");
            TdzTdScActivity.this.w0();
            TdzTdScActivity.this.rvZt.setVisibility(0);
            TdzTdScActivity.this.x0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements TdScBuyPop.e {
        public h() {
        }

        @Override // com.luxin.yichuang.pop.TdScBuyPop.e
        public void a() {
            TdzTdScActivity.this.v0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements MyLL.a {
        public i() {
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void a() {
            glide.w_.a.m.a.b("aaat", "向左滑");
            int selectedTabPosition = TdzTdScActivity.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition < 4) {
                int i = selectedTabPosition + 1;
                if (TdzTdScActivity.this.tabLayout.getTabAt(i) != null) {
                    TdzTdScActivity.this.tabLayout.getTabAt(i).select();
                }
            }
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void b() {
            int selectedTabPosition = TdzTdScActivity.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition > 0) {
                int i = selectedTabPosition - 1;
                if (TdzTdScActivity.this.tabLayout.getTabAt(i) != null) {
                    TdzTdScActivity.this.tabLayout.getTabAt(i).select();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<Boolean>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Boolean> baseObjectResponse) {
            TdzTdScActivity tdzTdScActivity = TdzTdScActivity.this;
            if (tdzTdScActivity.tvTdzInfoSq == null) {
                return;
            }
            tdzTdScActivity.s = baseObjectResponse.getData().booleanValue();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements TabLayout.OnTabSelectedListener {
        public k() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (TdzTdScActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                int position = tab.getPosition();
                TdzTdScActivity.this.p = position;
                TdzTdScActivity.this.u0();
                TdzTdScActivity.this.h = position + 1;
                TdzTdScActivity.this.w0();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = TdzTdScActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = TdzTdScActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements Runnable {
        public final /* synthetic */ TabLayout.Tab a;

        public l(TabLayout.Tab tab) {
            this.a = tab;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TdzTdScActivity.this.tabLayout != null) {
                this.a.select();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.i_.a.a.a.g.d {
        public m() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.six.common.base.BaseActivity, android.app.Activity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            var r1 = TdzTdScActivity.this;
            r1.l();
            PreviewActivity.L(r1, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.i_.a.a.a.g.b {
        public n() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        /* JADX WARN: Type inference failed for: r7v23, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter r7, @androidx.annotation.NonNull android.view.View r8, int r9) {
            /*
                Method dump skipped, instructions count: 395
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.TdzTdScActivity.n.a(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public o() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            TdzTdScActivity.this.o();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            LiveThemeBean data = baseObjectResponse.getData();
            if (!TdzTdScActivity.this.v.contains(data)) {
                TdzTdScActivity.this.v.add(data);
            }
            TdzTdScActivity.this.p0(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.act.TdzTdScActivity$p$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0084a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0084a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    p pVar = p.this;
                    TdzTdScActivity.this.B0(this.a, this.b, pVar.a);
                }
            }

            public a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                TdzTdScActivity.this.C0();
                new Thread(new RunnableC0084a(str, str2)).start();
            }
        }

        public p(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TdzTdScActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            var r1 = TdzTdScActivity.this;
            r1.l();
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(r1);
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends BaseObserver<BaseObjectResponse<Object>> {
        public q(TdzTdScActivity tdzTdScActivity) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void z0(Context context, int i2) {
        Intent intent = new Intent(context, (Class<?>) TdzTdScActivity.class);
        intent.putExtra("tdzId", i2);
        context.startActivity(intent);
    }

    public final void A0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s2(), new d());
    }

    public final void B0(String str, String str2, LiveThemeBean liveThemeBean) {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(str)) {
            y(200);
            C("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new a(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.tvTdzInfoZk == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                o();
                glide.w_.a.m.e.e(str);
                if (t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    t.a().b(themeEntity);
                }
                if (s.i().e() >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new b(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                glide.r_.a.n.a aVar = new glide.r_.a.n.a();
                TemplateEntity f2 = aVar.f(liveThemeBean, false);
                z.i(f2, new c(f2, aVar, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.tvTdzInfoZk == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                o();
                glide.w_.a.m.e.e(str2);
            }
        }
    }

    public final void C0() {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setPayUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        tdScRequest.setSellerUserId(this.k);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).c0(tdScRequest), new q(this));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_tdz_td_sc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        if (this.i.getEmptyLayout() == null) {
            l();
            NoDataView noDataView = new NoDataView(this);
            noDataView.setHint("该老师暂未上传该类型团队素材~");
            noDataView.setMarginTop(100);
            noDataView.setIvNoDataImg(R.drawable.img_no_yp_data);
            this.i.setEmptyView(noDataView);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        TdScBuyPop tdScBuyPop = this.r;
        if (tdScBuyPop != null) {
            tdScBuyPop.n0(i2, i3, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_ts, R.id.iv_zk_sq, R.id.tv_by_sc})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362844) {
            l();
            TsActivity.F(this);
            return;
        }
        if (id != 2131362914) {
            if (id != 2131364574) {
                return;
            }
            s0();
            this.r.s0(this.q, this.m, this.n, this.o, this.p);
            this.r.a0();
            return;
        }
        if (this.tvTdzInfoSq.getVisibility() == 0) {
            this.tvTdzInfoSq.setVisibility(8);
            this.tvTdzInfoZk.setVisibility(0);
            this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_sq);
        } else if (this.tvTdzInfoSq.getVisibility() == 8) {
            this.tvTdzInfoSq.setVisibility(0);
            this.tvTdzInfoZk.setVisibility(8);
            this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_zk);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        TdScBuyPop tdScBuyPop = this.r;
        if (tdScBuyPop != null) {
            tdScBuyPop.m0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        RecyclerView recyclerView = this.rvTdzFc;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
        TdzFcAdapter tdzFcAdapter = new TdzFcAdapter(new ArrayList());
        this.g = tdzFcAdapter;
        tdzFcAdapter.setOnItemClickListener(new m());
        this.rvTdzFc.setAdapter(this.g);
        RecyclerView recyclerView2 = this.rvZt;
        l();
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_up_tdsc, new ArrayList());
        this.i = liveThemeAdapter;
        liveThemeAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.iv_hide_show, R.id.iv_yp_setting_type});
        this.i.setOnItemChildClickListener(new n());
        this.rvZt.setAdapter(this.i);
        A0();
        r0();
        q0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(LiveThemeBean liveThemeBean) {
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            l();
            MaterialThemeActivity.U0(this, liveThemeBean);
        } else {
            l();
            new glide.w_.a.g.c(this).b(new p(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("团队素材");
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.myLL.setOnLeftOrRightSlideCallback(new i());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).g2().f(k()), new j());
    }

    public final void q0() {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setUserId(this.k);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H(tdzZtRequest).f(k()), new g());
    }

    public final void r0() {
        this.tvTdzName.setText("---");
        this.tvZtNum.setText("0");
        this.tvTdzZtNum.setText("TA分享的团队素材（0个场景组）");
        this.tvTdzInfoSq.setVisibility(0);
        this.tvTdzInfoSq.setText("---");
        this.tvYetBuy.setVisibility(4);
        this.ivZkSq.setVisibility(8);
        this.tvTdzFcTitle.setVisibility(8);
        this.rvTdzFc.setVisibility(8);
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(this.k));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        if (this.r == null) {
            l();
            TdScBuyPop tdScBuyPop = new TdScBuyPop(this);
            this.r = tdScBuyPop;
            tdScBuyPop.q0(this.k);
            this.r.r0(this.tvTdzName.getText().toString());
            this.r.p0(new h());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        String str = "298元套餐";
        String str2 = "198元套餐";
        String str3 = "28元套餐";
        for (TdScPackBean tdScPackBean : this.q) {
            if (tdScPackBean.getId() == 2010) {
                str = tdScPackBean.getName();
            }
            if (tdScPackBean.getId() == 2011) {
                str2 = tdScPackBean.getName();
            }
            tdScPackBean.getId();
            if (tdScPackBean.getId() == 2015) {
                str3 = tdScPackBean.getName();
            }
        }
        String[] strArr = {str, str2, str3, "体验场景组"};
        if (this.l) {
            strArr = new String[]{"金牌会员专属", "高级会员专属", "普通VIP专属", "体验场景组"};
            this.tvBySc.setVisibility(8);
        }
        this.tabLayout.removeAllTabs();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            TabLayout tabLayout = this.tabLayout;
            tabLayout.addTab(tabLayout.newTab());
            TabLayout.Tab tabAt = this.tabLayout.getTabAt(i2);
            if (tabAt != null) {
                tabAt.setText(strArr[i2]);
            }
        }
        this.tabLayout.addOnTabSelectedListener(new k());
        TabLayout.Tab tabAt2 = this.tabLayout.getTabAt(0);
        if (tabAt2.getCustomView() == null) {
            tabAt2.setCustomView(R.layout.tab_text_layout);
        }
        TextView textView = (TextView) tabAt2.getCustomView().findViewById(android.R.id.text1);
        l();
        textView.setTextAppearance(this, R.style.TabSel2);
        x0();
    }

    public final void u0() {
        if (this.l) {
            return;
        }
        this.tvBySc.setVisibility(0);
        int i2 = this.p;
        if (i2 == 0) {
            if (this.m) {
                this.tvBySc.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (this.m || this.n) {
                this.tvBySc.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                this.tvBySc.setVisibility(8);
            }
        } else if (this.m || this.n || this.o) {
            this.tvBySc.setVisibility(8);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.k = intent.getIntExtra("tdzId", 0);
    }

    public final void v0() {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setPayUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        tdScRequest.setSellerUserId(this.k);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).u(tdScRequest), new f());
    }

    public final void w0() {
        ArrayList arrayList = new ArrayList();
        int i2 = this.h;
        if (i2 == 0) {
            arrayList.addAll(this.j);
        } else if (i2 == 1) {
            for (LiveThemeBean liveThemeBean : this.j) {
                if (liveThemeBean.getAuth() == 5) {
                    arrayList.add(liveThemeBean);
                }
            }
        } else if (i2 == 2) {
            for (LiveThemeBean liveThemeBean2 : this.j) {
                if (liveThemeBean2.getAuth() == 3) {
                    arrayList.add(liveThemeBean2);
                }
            }
        } else if (i2 == 3) {
            for (LiveThemeBean liveThemeBean3 : this.j) {
                if (liveThemeBean3.getAuth() == 2) {
                    arrayList.add(liveThemeBean3);
                }
            }
        } else if (i2 == 4) {
            for (LiveThemeBean liveThemeBean4 : this.j) {
                if (liveThemeBean4.getAuth() == 1) {
                    arrayList.add(liveThemeBean4);
                }
            }
        }
        this.i.setList(arrayList);
        o0();
    }

    public final synchronized void x0() {
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (LiveThemeBean liveThemeBean : this.j) {
            if (liveThemeBean.getAuth() == 5) {
                z = true;
            }
            if (liveThemeBean.getAuth() == 3) {
                z2 = true;
            }
            if (liveThemeBean.getAuth() == 2) {
                z3 = true;
            }
            if (liveThemeBean.getAuth() == 1) {
                z4 = true;
            }
        }
        TabLayout.Tab tab = null;
        if (!z) {
            if (z2) {
                tab = this.tabLayout.getTabAt(1);
            } else if (z3) {
                tab = this.tabLayout.getTabAt(2);
            } else if (z4) {
                tab = this.tabLayout.getTabAt(3);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setTab:");
        sb.append(tab == null);
        glide.w_.a.m.a.b("aaat", sb.toString());
        if (tab != null) {
            m().post(new l(tab));
        }
    }

    public final void y0(LiveThemeBean liveThemeBean) {
        LiveThemeBean liveThemeBean2;
        Iterator<LiveThemeBean> it = this.v.iterator();
        while (true) {
            if (!it.hasNext()) {
                liveThemeBean2 = null;
                break;
            } else {
                liveThemeBean2 = it.next();
                if (liveThemeBean.getId() == liveThemeBean2.getId()) {
                    break;
                }
            }
        }
        if (liveThemeBean2 == null) {
            B();
            TdzZtRequest tdzZtRequest = new TdzZtRequest();
            tdzZtRequest.setId(liveThemeBean.getId());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j(tdzZtRequest).f(k()), new o());
            return;
        }
        p0(liveThemeBean2);
    }
}
