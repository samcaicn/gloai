package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.luxin.yichuang.adapter.TdzNameAdapter;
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
import com.luxin.yichuang.ui.act.MaterialThemeActivity;
import com.luxin.yichuang.ui.act.PreviewActivity;
import com.luxin.yichuang.ui.act.TsActivity;
import com.luxin.yichuang.view.MyLL;
import com.luxin.yichuang.view.NoMoreDataView;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.pop.TipPop;
import com.six.common.view.NoDataView;
import glide.r_.a.d.s0;
import glide.r_.a.p.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeYpFragment extends BaseFragment {
    public TdScBuyTdzBean.SellerNameDTO A;
    public LiveThemeAdapter g;
    public boolean h;
    public boolean i;

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;

    @BindView(R.id.iv_tdz_tx)
    public ImageView ivTdzTx;

    @BindView(R.id.iv_top_img_bg)
    public ImageView ivTopImgBg;

    @BindView(R.id.iv_zk_sq)
    public ImageView ivZkSq;
    public boolean j;

    @BindView(R.id.ll_no_data)
    public LinearLayout llNoData;
    public TdzFcAdapter m;

    @BindView(R.id.myLL)
    public MyLL myLL;
    public TdzNameAdapter n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;

    @BindView(R.id.rv_tdz_fc)
    public RecyclerView rvTdzFc;

    @BindView(R.id.rv_tdz_name)
    public RecyclerView rvTdzName;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;
    public TdScBuyPop t;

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
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public String z;
    public int k = 1;
    public final List<LiveThemeBean> l = new ArrayList();
    public List<TdScPackBean> s = new ArrayList();
    public final List<LiveThemeBean> B = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends glide.w_.a.g.e {
        public final /* synthetic */ LiveThemeBean a;

        /* renamed from: com.luxin.yichuang.ui.fragment.ThemeYpFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0125a implements DownloadThemeScenePop.e {

            /* renamed from: com.luxin.yichuang.ui.fragment.ThemeYpFragment$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0126a implements Runnable {
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;

                public RunnableC0126a(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override // java.lang.Runnable
                @RequiresApi(api = 24)
                public void run() {
                    a aVar = a.this;
                    ThemeYpFragment.this.C0(this.a, this.b, aVar.a);
                }
            }

            public C0125a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void a() {
            }

            @Override // com.luxin.yichuang.pop.DownloadThemeScenePop.e
            public void b(String str, String str2) {
                new Thread(new RunnableC0126a(str, str2)).start();
            }
        }

        public a(LiveThemeBean liveThemeBean) {
            this.a = liveThemeBean;
        }

        @Override // glide.w_.a.g.d
        public void c() {
            DownloadThemeScenePop downloadThemeScenePop = new DownloadThemeScenePop(ThemeYpFragment.this.e());
            downloadThemeScenePop.z0(this.a);
            downloadThemeScenePop.y0(new C0125a());
            downloadThemeScenePop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<TdScPackBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdScPackBean>> baseObjectResponse) {
            ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
            if (themeYpFragment.tvTdzFcTitle == null) {
                return;
            }
            themeYpFragment.s.clear();
            ThemeYpFragment.this.s.addAll(baseObjectResponse.getData());
            ThemeYpFragment.this.D0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<TdScBuyTdzBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<List<TdScBuyTdzBean.SellerNameDTO>>> {
            public final /* synthetic */ List d;

            public a(List list) {
                this.d = list;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                ThemeYpFragment.this.x0(this.d);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<List<TdScBuyTdzBean.SellerNameDTO>> baseObjectResponse) {
                this.d.addAll(baseObjectResponse.getData());
                ThemeYpFragment.this.x0(this.d);
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
                ThemeYpFragment.this.x0(this.d);
            }
        }

        public c() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScBuyTdzBean> baseObjectResponse) {
            if (ThemeYpFragment.this.tvTdzInfoSq == null) {
                return;
            }
            TdScBuyTdzBean.UpNameDTO upName = baseObjectResponse.getData().getUpName();
            ArrayList arrayList = new ArrayList();
            if (upName != null) {
                TdScBuyTdzBean.SellerNameDTO sellerNameDTO = new TdScBuyTdzBean.SellerNameDTO();
                sellerNameDTO.setName("直属老师：" + upName.getName());
                sellerNameDTO.setUserId(upName.getUserId());
                sellerNameDTO.setUp(true);
                arrayList.add(sellerNameDTO);
            }
            arrayList.addAll(baseObjectResponse.getData().getSellerName());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).p1().f(ThemeYpFragment.this.b()), new a(arrayList));
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int lineCount;
                ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
                if (themeYpFragment.rvTdzFc != null && (lineCount = themeYpFragment.tvTdzInfoSq.getLineCount()) > 0) {
                    int ellipsisCount = ThemeYpFragment.this.tvTdzInfoSq.getLayout().getEllipsisCount(lineCount - 1);
                    glide.w_.a.m.a.b("aaat", "ellipsisCount:" + ellipsisCount);
                    if (ellipsisCount > 0) {
                        ThemeYpFragment.this.ivZkSq.setVisibility(0);
                    }
                }
            }
        }

        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (ThemeYpFragment.this.rvTdzFc == null) {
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
                    ThemeYpFragment.this.tvTdzFcTitle.setVisibility(0);
                    ThemeYpFragment.this.rvTdzFc.setVisibility(0);
                    ThemeYpFragment.this.m.setList(arrayList2);
                }
            }
            TdzInfoBean data = baseObjectResponse.getData();
            glide.g_.a.b.w(ThemeYpFragment.this.e()).t(data.getTouXiang()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(ThemeYpFragment.this.ivTdzTx);
            if (data.getPayState() > 0) {
                ThemeYpFragment.this.tvYetBuy.setVisibility(0);
            }
            ThemeYpFragment.this.tvTdzName.setText(data.getNickName());
            if (TextUtils.isEmpty(data.getJianjie())) {
                ThemeYpFragment.this.tvTdzInfoSq.setVisibility(8);
                ThemeYpFragment.this.tvTdzInfoZk.setVisibility(8);
            } else {
                ThemeYpFragment.this.tvTdzInfoSq.setText(data.getJianjie());
                ThemeYpFragment.this.tvTdzInfoZk.setText(data.getJianjie());
            }
            ThemeYpFragment.this.c().post(new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends BaseObserver<BaseObjectResponse<List<TdzPayScBean>>> {
        public final /* synthetic */ int d;

        public e(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<TdzPayScBean>> baseObjectResponse) {
            if (ThemeYpFragment.this.rvTdzFc == null) {
                return;
            }
            for (TdzPayScBean tdzPayScBean : baseObjectResponse.getData()) {
                if (tdzPayScBean.getPayType() == 1) {
                    ThemeYpFragment.this.v = true;
                }
                if (tdzPayScBean.getPayType() == 2) {
                    ThemeYpFragment.this.u = true;
                }
                if (tdzPayScBean.getPayType() == 4) {
                    ThemeYpFragment.this.w = true;
                }
            }
            ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
            themeYpFragment.s0(themeYpFragment.p);
            ThemeYpFragment.this.t0();
            ThemeYpFragment.this.ivLoading.setVisibility(0);
            ThemeYpFragment.this.q0(this.d);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            ThemeYpFragment.this.h = true;
            ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
            if (themeYpFragment.ivLoading == null) {
                return;
            }
            themeYpFragment.smartRefreshLayout.o();
            ThemeYpFragment.this.smartRefreshLayout.j();
            ThemeYpFragment.this.ivLoading.setVisibility(8);
            List<LiveThemeBean> data = baseObjectResponse.getData();
            ThemeYpFragment.this.l.clear();
            ThemeYpFragment.this.l.addAll(data);
            ThemeYpFragment.this.tvTdzZtNum.setText("TA分享的团队素材（" + ThemeYpFragment.this.l.size() + "个场景组）");
            ThemeYpFragment.this.y0();
            ThemeYpFragment.this.z0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public final /* synthetic */ TabLayout.Tab a;

        public g(TabLayout.Tab tab) {
            this.a = tab;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ThemeYpFragment.this.tabLayout != null) {
                this.a.select();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements TdScBuyPop.e {
        public h() {
        }

        @Override // com.luxin.yichuang.pop.TdScBuyPop.e
        public void a() {
            ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
            themeYpFragment.w0(themeYpFragment.q);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends TimerTask {
        public final /* synthetic */ n.a.a.a.c a;

        public i(n.a.a.a.c cVar) {
            this.a = cVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int d = this.a.h().d();
            glide.w_.a.m.a.b("aaae", "场景组解压中_进度：" + d);
            ThemeYpFragment.this.n("场景组解压中，当前进度：" + d + "%");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements glide.r_.a.f.b {
        public final /* synthetic */ LiveThemeBean a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements z.f {
            public final /* synthetic */ TemplateEntity a;
            public final /* synthetic */ glide.r_.a.n.a b;

            /* renamed from: com.luxin.yichuang.ui.fragment.ThemeYpFragment$j$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0127a implements Runnable {

                /* renamed from: com.luxin.yichuang.ui.fragment.ThemeYpFragment$j$a$a$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
                public class C0128a implements glide.w_.a.i.b.a {
                    public C0128a() {
                    }

                    @Override // glide.w_.a.i.b.a
                    public void affirm() {
                        MaterialThemeActivity.U0(ThemeYpFragment.this.e(), j.this.a);
                    }

                    @Override // glide.w_.a.i.b.a
                    public void cancel() {
                    }
                }

                public RunnableC0127a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String m = a.this.b.m();
                    if (TextUtils.isEmpty(m)) {
                        glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                        MaterialThemeActivity.U0(ThemeYpFragment.this.e(), j.this.a);
                        return;
                    }
                    TipPop tipPop = new TipPop(ThemeYpFragment.this.e());
                    String str = "此场景组名称本地已存在，将改名为：" + m;
                    int indexOf = str.indexOf(m);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                    tipPop.l0(spannableString);
                    tipPop.g0();
                    tipPop.r0();
                    tipPop.h0("知道了");
                    tipPop.p0(new C0128a());
                    tipPop.a0();
                }
            }

            public a(TemplateEntity templateEntity, glide.r_.a.n.a aVar) {
                this.a = templateEntity;
                this.b = aVar;
            }

            @Override // glide.r_.a.p.z.f
            public void a(HashMap<Object, String> hashMap) {
                glide.r_.a.n.g.s.i().H(this.a);
                ThemeYpFragment.this.c().post(new RunnableC0127a());
            }
        }

        public j(LiveThemeBean liveThemeBean) {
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
    public class k implements MyLL.a {
        public k() {
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void a() {
            int selectedTabPosition;
            glide.w_.a.m.a.b("aaat", "向左滑");
            if (ThemeYpFragment.this.tabLayout.getTabAt(0) != null && (selectedTabPosition = ThemeYpFragment.this.tabLayout.getSelectedTabPosition()) < 4) {
                int i = selectedTabPosition + 1;
                if (ThemeYpFragment.this.tabLayout.getTabAt(i) != null) {
                    ThemeYpFragment.this.tabLayout.getTabAt(i).select();
                }
            }
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void b() {
            int selectedTabPosition;
            if (ThemeYpFragment.this.tabLayout.getTabAt(0) != null && (selectedTabPosition = ThemeYpFragment.this.tabLayout.getSelectedTabPosition()) > 0) {
                int i = selectedTabPosition - 1;
                if (ThemeYpFragment.this.tabLayout.getTabAt(i) != null) {
                    ThemeYpFragment.this.tabLayout.getTabAt(i).select();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements z.f {
        public final /* synthetic */ TemplateEntity a;
        public final /* synthetic */ glide.r_.a.n.a b;
        public final /* synthetic */ LiveThemeBean c;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {

            /* renamed from: com.luxin.yichuang.ui.fragment.ThemeYpFragment$l$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0129a implements glide.w_.a.i.b.a {
                public C0129a() {
                }

                @Override // glide.w_.a.i.b.a
                public void affirm() {
                    MaterialThemeActivity.U0(ThemeYpFragment.this.e(), l.this.c);
                }

                @Override // glide.w_.a.i.b.a
                public void cancel() {
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String m = l.this.b.m();
                if (TextUtils.isEmpty(m)) {
                    glide.w_.a.m.b.f("已将该场景组添加到我的场景组");
                    MaterialThemeActivity.U0(ThemeYpFragment.this.e(), l.this.c);
                    return;
                }
                TipPop tipPop = new TipPop(ThemeYpFragment.this.e());
                String str = "此场景组名称本地已存在，将改名为：" + m;
                int indexOf = str.indexOf(m);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099732));
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(foregroundColorSpan, indexOf, m.length() + indexOf, 17);
                tipPop.l0(spannableString);
                tipPop.g0();
                tipPop.r0();
                tipPop.h0("知道了");
                tipPop.p0(new C0129a());
                tipPop.a0();
            }
        }

        public l(TemplateEntity templateEntity, glide.r_.a.n.a aVar, LiveThemeBean liveThemeBean) {
            this.a = templateEntity;
            this.b = aVar;
            this.c = liveThemeBean;
        }

        @Override // glide.r_.a.p.z.f
        public void a(HashMap<Object, String> hashMap) {
            glide.r_.a.n.g.s.i().H(this.a);
            ThemeYpFragment.this.c().post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.u_.a.a.b.c.e {
        public m(ThemeYpFragment themeYpFragment) {
        }

        @Override // glide.u_.a.a.b.c.e
        public void c(glide.u_.a.a.b.a.f fVar) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.u_.a.a.b.c.g {
        public n(ThemeYpFragment themeYpFragment) {
        }

        @Override // glide.u_.a.a.b.c.g
        public void a(@NonNull glide.u_.a.a.b.a.f fVar) {
            glide.w_.a.m.a.a("onRefresh");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements glide.i_.a.a.a.g.d {
        public o() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (ThemeYpFragment.this.n.b() != i) {
                ThemeYpFragment.this.n.c(i);
                ThemeYpFragment.this.n.notifyDataSetChanged();
                TdScBuyTdzBean.SellerNameDTO sellerNameDTO = (TdScBuyTdzBean.SellerNameDTO) ThemeYpFragment.this.n.getData().get(i);
                ThemeYpFragment.this.p = sellerNameDTO.isUp();
                if (sellerNameDTO.getType() == 1) {
                    ThemeYpFragment.this.p = true;
                }
                ThemeYpFragment.this.A = sellerNameDTO;
                ThemeYpFragment.this.z = sellerNameDTO.getName();
                ThemeYpFragment.this.E0(sellerNameDTO.getUserId());
                ThemeYpFragment.this.w0(sellerNameDTO.getUserId());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements glide.i_.a.a.a.g.d {
        public p() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            PreviewActivity.L(ThemeYpFragment.this.e(), i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q implements glide.i_.a.a.a.g.d {
        public q() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onItemClick(@androidx.annotation.NonNull com.chad.library.adapter.base.BaseQuickAdapter<?, ?> r7, @androidx.annotation.NonNull android.view.View r8, int r9) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.ThemeYpFragment.q.onItemClick(com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends BaseObserver<BaseObjectResponse<Boolean>> {
        public r() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Boolean> baseObjectResponse) {
            ThemeYpFragment themeYpFragment = ThemeYpFragment.this;
            if (themeYpFragment.tvTdzInfoSq == null) {
                return;
            }
            themeYpFragment.x = baseObjectResponse.getData().booleanValue();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s implements TabLayout.OnTabSelectedListener {
        public s() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (ThemeYpFragment.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                int position = tab.getPosition();
                ThemeYpFragment.this.r = position;
                ThemeYpFragment.this.t0();
                ThemeYpFragment.this.k = position + 1;
                ThemeYpFragment.this.y0();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(ThemeYpFragment.this.e(), R.style.TabSel2);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(ThemeYpFragment.this.e(), R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
        public t() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            ThemeYpFragment.this.f();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
            LiveThemeBean data = baseObjectResponse.getData();
            if (!ThemeYpFragment.this.B.contains(data)) {
                ThemeYpFragment.this.B.add(data);
            }
            ThemeYpFragment.this.p0(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static ThemeYpFragment u0() {
        return new ThemeYpFragment();
    }

    public static ThemeYpFragment v0(boolean z) {
        ThemeYpFragment themeYpFragment = new ThemeYpFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShouYeTdScView", z);
        themeYpFragment.k(bundle);
        return themeYpFragment;
    }

    public final void A0(LiveThemeBean liveThemeBean) {
        LiveThemeBean liveThemeBean2;
        Iterator<LiveThemeBean> it = this.B.iterator();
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
        if (liveThemeBean2 != null) {
            p0(liveThemeBean2);
            return;
        }
        m();
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setId(liveThemeBean.getId());
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j(tdzZtRequest).f(b()), new t());
    }

    public final void B0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s2(), new b());
    }

    public final void C0(String str, String str2, LiveThemeBean liveThemeBean) {
        n.a.a.a.c cVar;
        Timer timer;
        if (glide.w_.a.m.e.q(str)) {
            l(200);
            n("场景组解压中，当前进度：0%");
            Timer timer2 = null;
            try {
                cVar = new n.a.a.a.c(str);
                cVar.j("UTF-8");
                timer = new Timer();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                timer.schedule(new i(cVar), 0L, 500L);
                cVar.f(str2);
                timer.cancel();
                if (this.ivLoading == null) {
                    return;
                }
                glide.w_.a.m.b.f("场景组解压完成");
                f();
                glide.w_.a.m.e.e(str);
                if (glide.r_.a.n.g.t.a().d(liveThemeBean.getId()) == null) {
                    ThemeEntity themeEntity = new ThemeEntity();
                    themeEntity.setThemeId(liveThemeBean.getId());
                    themeEntity.setThemeName(liveThemeBean.getName());
                    themeEntity.setThemeBeanJson(glide.w_.a.m.f.a(liveThemeBean));
                    glide.r_.a.n.g.t.a().b(themeEntity);
                }
                if (glide.r_.a.n.g.s.i().e() >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new j(liveThemeBean));
                    return;
                }
                glide.t_.a.f.f("testupdate").d("下载完场景组json为" + liveThemeBean.getThemejson(), new Object[0]);
                glide.r_.a.n.a aVar = new glide.r_.a.n.a();
                TemplateEntity f2 = aVar.f(liveThemeBean, false);
                z.i(f2, new l(f2, aVar, liveThemeBean));
            } catch (Exception e3) {
                e = e3;
                timer2 = timer;
                e.printStackTrace();
                if (this.ivLoading == null) {
                    return;
                }
                if (timer2 != null) {
                    timer2.cancel();
                }
                glide.w_.a.m.b.f("场景组解压失败！");
                f();
                glide.w_.a.m.e.e(str2);
            }
        }
    }

    public final void D0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j1(), new c());
    }

    public final void E0(int i2) {
        this.tvTdzName.setText("---");
        this.tvTdzZtNum.setText("TA分享的团队素材（0个场景组）");
        if (this.o) {
            this.tvTdzInfoZk.setVisibility(0);
            this.tvTdzInfoZk.setText("---");
        } else {
            this.tvTdzInfoSq.setVisibility(0);
            this.tvTdzInfoSq.setText("---");
        }
        this.tvYetBuy.setVisibility(4);
        this.ivZkSq.setVisibility(8);
        this.tvTdzFcTitle.setVisibility(8);
        this.rvTdzFc.setVisibility(8);
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(i2));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new d());
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_them_son_yp;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        if (!this.i) {
            this.llNoData.setVisibility(8);
            if (this.y) {
                this.ivTopImgBg.setVisibility(8);
                this.rvTdzName.setVisibility(8);
            }
            this.myLL.setOnLeftOrRightSlideCallback(new k());
            BallPulseFooter ballPulseFooter = new BallPulseFooter(e());
            ballPulseFooter.t(glide.u_.a.a.b.b.b.e);
            ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
            ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
            ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
            this.smartRefreshLayout.A(false);
            this.smartRefreshLayout.E(ballPulseFooter);
            this.smartRefreshLayout.C(new m(this));
            this.smartRefreshLayout.G(new MaterialHeader(e()));
            this.smartRefreshLayout.D(new n(this));
            this.rvTdzName.setLayoutManager(new LinearLayoutManager(e(), 0, false));
            TdzNameAdapter tdzNameAdapter = new TdzNameAdapter(new ArrayList());
            this.n = tdzNameAdapter;
            tdzNameAdapter.setOnItemClickListener(new o());
            this.rvTdzName.setAdapter(this.n);
            this.rvTdzFc.setLayoutManager(new LinearLayoutManager(e(), 0, false));
            TdzFcAdapter tdzFcAdapter = new TdzFcAdapter(new ArrayList());
            this.m = tdzFcAdapter;
            tdzFcAdapter.setOnItemClickListener(new p());
            this.rvTdzFc.setAdapter(this.m);
            this.rvZt.setLayoutManager(new GridLayoutManager(getContext(), 2));
            LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_up_tdsc, new ArrayList());
            this.g = liveThemeAdapter;
            liveThemeAdapter.setOnItemClickListener(new q());
            this.rvZt.setAdapter(this.g);
        }
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).g2().f(b()), new r());
    }

    @Override // com.six.common.base.BaseFragment
    public boolean i() {
        return true;
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.y = bundle.getBoolean("isShouYeTdScView");
    }

    public final void n0() {
        if (this.g.getEmptyLayout() == null) {
            NoDataView noDataView = new NoDataView(e());
            noDataView.setHint("该老师暂未上传该类型团队素材~");
            noDataView.setIvNoDataImg(R.drawable.img_no_yp_data);
            noDataView.setMarginTop(150);
            this.g.setEmptyView(noDataView);
        }
    }

    public final void o0() {
        if (this.j) {
            return;
        }
        this.j = true;
        NoMoreDataView noMoreDataView = new NoMoreDataView(e());
        noMoreDataView.setNoMoreTip("更多团队素材定期更新，敬请期待~");
        this.g.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        TdScBuyPop tdScBuyPop = this.t;
        if (tdScBuyPop != null) {
            tdScBuyPop.n0(i2, i3, intent);
        }
    }

    @OnClick({R.id.iv_zk_sq, R.id.iv_ts, R.id.tv_by_sc})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362844) {
            TsActivity.F(e());
            return;
        }
        if (id != 2131362914) {
            if (id != 2131364574) {
                return;
            }
            r0();
            this.t.s0(this.s, this.u, this.v, this.w, this.r);
            this.t.a0();
            return;
        }
        if (this.o) {
            this.o = false;
            this.tvTdzInfoSq.setVisibility(0);
            this.tvTdzInfoZk.setVisibility(8);
            this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_zk);
            return;
        }
        this.o = true;
        this.tvTdzInfoSq.setVisibility(8);
        this.tvTdzInfoZk.setVisibility(0);
        this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_sq);
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.a("onDestroy");
        this.h = false;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.w_.a.m.a.a("onDestroyView");
        this.i = true;
        View view = this.f307f;
        if (view == null || view.getParent() == null) {
            return;
        }
        ((ViewGroup) this.f307f.getParent()).removeView(this.f307f);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        glide.w_.a.m.a.b("aaxx", "onResume");
        if (this.y) {
            B0();
        } else {
            if (this.h) {
                return;
            }
            B0();
        }
    }

    public final void p0(LiveThemeBean liveThemeBean) {
        if (!TextUtils.isEmpty(this.z)) {
            liveThemeBean.setUserName(this.z);
        }
        if (glide.r_.a.n.c.t(liveThemeBean)) {
            MaterialThemeActivity.U0(e(), liveThemeBean);
        } else {
            new glide.w_.a.g.c(e()).b(new a(liveThemeBean), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
        }
    }

    public final void q0(int i2) {
        TdzZtRequest tdzZtRequest = new TdzZtRequest();
        tdzZtRequest.setUserId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).H(tdzZtRequest).f(b()), new f());
    }

    public final void r0() {
        if (this.t == null) {
            TdScBuyPop tdScBuyPop = new TdScBuyPop(e());
            this.t = tdScBuyPop;
            tdScBuyPop.q0(this.q);
            this.t.r0(this.tvTdzName.getText().toString());
            this.t.p0(new h());
        }
    }

    public final void s0(boolean z) {
        String str = "298元套餐";
        String str2 = "198元套餐";
        String str3 = "28元套餐";
        for (TdScPackBean tdScPackBean : this.s) {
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
        if (z) {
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
        this.k = 1;
        this.r = 0;
        this.tabLayout.addOnTabSelectedListener(new s());
        TabLayout.Tab tabAt2 = this.tabLayout.getTabAt(0);
        if (tabAt2.getCustomView() == null) {
            tabAt2.setCustomView(R.layout.tab_text_layout);
        }
        ((TextView) tabAt2.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(e(), R.style.TabSel2);
    }

    public final void t0() {
        if (this.p) {
            return;
        }
        this.tvBySc.setVisibility(0);
        int i2 = this.r;
        if (i2 == 0) {
            if (this.u) {
                this.tvBySc.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (this.u || this.v) {
                this.tvBySc.setVisibility(8);
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                this.tvBySc.setVisibility(8);
            }
        } else if (this.u || this.v || this.w) {
            this.tvBySc.setVisibility(8);
        }
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void themeSceneListRefresh(s0 s0Var) {
        LiveThemeAdapter liveThemeAdapter = this.g;
        if (liveThemeAdapter != null) {
            liveThemeAdapter.notifyDataSetChanged();
        }
    }

    public final void w0(int i2) {
        this.q = i2;
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setPayUserId(Integer.parseInt(glide.w_.a.b.b.i()));
        tdScRequest.setSellerUserId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).u(tdScRequest), new e(i2));
    }

    public final void x0(List<TdScBuyTdzBean.SellerNameDTO> list) {
        this.n.setList(list);
        if (list.size() <= 0) {
            this.llNoData.setVisibility(0);
            return;
        }
        TdScBuyTdzBean.SellerNameDTO sellerNameDTO = list.get(0);
        this.p = sellerNameDTO.isUp();
        if (sellerNameDTO.getType() == 1) {
            this.p = true;
        }
        this.A = sellerNameDTO;
        this.z = sellerNameDTO.getName();
        E0(sellerNameDTO.getUserId());
        w0(sellerNameDTO.getUserId());
    }

    public final void y0() {
        ArrayList arrayList = new ArrayList();
        int i2 = this.k;
        if (i2 == 0) {
            arrayList.addAll(this.l);
        } else if (i2 == 1) {
            for (LiveThemeBean liveThemeBean : this.l) {
                if (liveThemeBean.getAuth() == 5) {
                    arrayList.add(liveThemeBean);
                }
            }
        } else if (i2 == 2) {
            for (LiveThemeBean liveThemeBean2 : this.l) {
                if (liveThemeBean2.getAuth() == 3) {
                    arrayList.add(liveThemeBean2);
                }
            }
        } else if (i2 == 3) {
            for (LiveThemeBean liveThemeBean3 : this.l) {
                if (liveThemeBean3.getAuth() == 2) {
                    arrayList.add(liveThemeBean3);
                }
            }
        } else if (i2 == 4) {
            for (LiveThemeBean liveThemeBean4 : this.l) {
                if (liveThemeBean4.getAuth() == 1) {
                    arrayList.add(liveThemeBean4);
                }
            }
        }
        this.g.setList(arrayList);
        n0();
        o0();
    }

    public final synchronized void z0() {
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (LiveThemeBean liveThemeBean : this.l) {
            if (liveThemeBean.getAuth() == 5) {
                z = true;
            }
            if (liveThemeBean.getAuth() == 3) {
                z2 = true;
            }
            if (liveThemeBean.getAuth() == 2) {
                z3 = true;
            }
            liveThemeBean.getAuth();
        }
        TabLayout.Tab tabAt = z ? null : z2 ? this.tabLayout.getTabAt(1) : z3 ? this.tabLayout.getTabAt(2) : this.tabLayout.getTabAt(3);
        StringBuilder sb = new StringBuilder();
        sb.append("setTab:");
        sb.append(tabAt == null);
        glide.w_.a.m.a.b("aaat", sb.toString());
        if (tabAt != null) {
            c().post(new g(tabAt));
        }
    }
}
