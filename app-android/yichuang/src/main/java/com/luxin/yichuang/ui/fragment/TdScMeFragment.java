package com.luxin.yichuang.ui.fragment;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import com.luxin.yichuang.bean.TdScPackBean;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.luxin.yichuang.net.requestBean.TdScRequest;
import com.luxin.yichuang.net.requestBean.TdzZtRequest;
import com.luxin.yichuang.pop.TdzInfoSetDialog;
import com.luxin.yichuang.pop.YpSetPop;
import com.luxin.yichuang.ui.act.CloudDiskActivity;
import com.luxin.yichuang.ui.act.PhotosActivity;
import com.luxin.yichuang.ui.act.PreviewActivity;
import com.luxin.yichuang.ui.act.YpOpenActivity;
import com.luxin.yichuang.view.MyLL;
import com.six.common.base.BaseFragment;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.pop.TipPop;
import glide.w_.a.f.d_;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.c0;
import o.d0;
import o.h0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScMeFragment extends BaseFragment {

    @BindView(R.id.fl_open_other_type)
    public FrameLayout flOpenOtherType;
    public TdzFcAdapter g;
    public LiveThemeAdapter h;
    public int i;

    @BindView(R.id.iv_tdz_tx)
    public ImageView ivTdzTx;

    @BindView(R.id.iv_zk_sq)
    public ImageView ivZkSq;
    public int k;
    public String l;

    @BindView(R.id.ll_no_data)
    public LinearLayout llNoData;
    public boolean m;

    @BindView(R.id.myLL)
    public MyLL myLL;
    public TdScPackBean n;

    @BindView(R.id.rv_tdz_fc)
    public RecyclerView rvTdzFc;

    @BindView(R.id.rv_zt)
    public RecyclerView rvZt;

    @BindView(R.id.tab_layout)
    public TabLayout tabLayout;

    @BindView(R.id.tv_can_up_zt_num)
    public TextView tvCanUpZtNum;

    @BindView(R.id.tv_can_up_zt_size)
    public TextView tvCanUpZtSize;

    @BindView(R.id.tv_more_type)
    public TextView tvMoreType;

    @BindView(R.id.tv_td_sc_size_surplus)
    public TextView tvTdScSizeSurplus;

    @BindView(R.id.tv_td_sc_time_out)
    public TextView tvTdScTimeOut;

    @BindView(R.id.tv_td_sc_type)
    public TextView tvTdScType;

    @BindView(R.id.tv_tdz_info_no_text_show)
    public TextView tvTdzInfoNoTextShow;

    @BindView(R.id.tv_tdz_info_sq)
    public TextView tvTdzInfoSq;

    @BindView(R.id.tv_tdz_info_zk)
    public TextView tvTdzInfoZk;

    @BindView(R.id.tv_tdz_name)
    public TextView tvTdzName;

    @BindView(R.id.tv_tdz_zt_num)
    public TextView tvTdzZtNum;

    @BindView(R.id.tv_up_num)
    public TextView tvUpNum;

    @BindView(R.id.tv_up_zt_num_surplus)
    public TextView tvUpZtNumSurplus;
    public final List<LiveThemeBean> j = new ArrayList();
    public final List<LiveThemeBean> o = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d.b {

        /* renamed from: com.luxin.yichuang.ui.fragment.TdScMeFragment$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0119a implements Runnable {
            public final /* synthetic */ int a;

            public RunnableC0119a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TdScMeFragment.this.g != null) {
                    TdScMeFragment.this.g.c(this.a);
                }
            }
        }

        public a() {
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            TdScMeFragment.this.c().post(new RunnableC0119a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<String>> {
        public b(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
            String data = baseObjectResponse.getData();
            TdScMeFragment.this.g.setDownloadPosition(-1);
            TdScMeFragment.this.N(data);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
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
            if (TdScMeFragment.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("风采添加成功");
            TdScMeFragment.this.R();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<Object>> {
        public d() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (TdScMeFragment.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("删除成功");
            TdScMeFragment.this.R();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MyLL.a {
        public e() {
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void a() {
            glide.w_.a.m.a.b("aaat", "向左滑");
            int selectedTabPosition = TdScMeFragment.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition < 4) {
                int i = selectedTabPosition + 1;
                if (TdScMeFragment.this.tabLayout.getTabAt(i) != null) {
                    TdScMeFragment.this.tabLayout.getTabAt(i).select();
                }
            }
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void b() {
            int selectedTabPosition = TdScMeFragment.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition > 0) {
                int i = selectedTabPosition - 1;
                if (TdScMeFragment.this.tabLayout.getTabAt(i) != null) {
                    TdScMeFragment.this.tabLayout.getTabAt(i).select();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements TabLayout.OnTabSelectedListener {
        public f() {
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabSelected(TabLayout.Tab tab) {
            if (TdScMeFragment.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                TdScMeFragment.this.i = tab.getPosition();
                TdScMeFragment.this.V();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(TdScMeFragment.this.e(), R.style.TabSel2);
            }
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            ((TextView) tab.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(TdScMeFragment.this.e(), R.style.TabSelUn2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements glide.w_.a.i.b.a {
            public final /* synthetic */ TdzInfoBean.FilesDTO a;

            public a(TdzInfoBean.FilesDTO filesDTO) {
                this.a = filesDTO;
            }

            @Override // glide.w_.a.i.b.a
            public void affirm() {
                TdScMeFragment.this.O(this.a.getId());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public g() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TdzInfoBean.FilesDTO filesDTO = (TdzInfoBean.FilesDTO) TdScMeFragment.this.g.getItem(i);
            int id = view.getId();
            if (id == 2131362171) {
                PreviewActivity.L(TdScMeFragment.this.e(), i);
                return;
            }
            if (id == 2131362427) {
                TipPop tipPop = new TipPop(TdScMeFragment.this.e());
                tipPop.l0("是否确认删除该风采？");
                tipPop.p0(new a(filesDTO));
                tipPop.a0();
                return;
            }
            if (id != 2131365086) {
                return;
            }
            TipPop tipPop2 = new TipPop(TdScMeFragment.this.e());
            tipPop2.g0();
            tipPop2.r0();
            tipPop2.h0("我知道了");
            tipPop2.l0(filesDTO.getReason());
            tipPop2.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements YpSetPop.f {
            public final /* synthetic */ YpSetPop a;
            public final /* synthetic */ LiveThemeBean b;
            public final /* synthetic */ int c;
            public final /* synthetic */ LiveThemeBean d;
            public final /* synthetic */ int e;

            /* renamed from: com.luxin.yichuang.ui.fragment.TdScMeFragment$h$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0120a extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
                public C0120a() {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void a(int i, String str) {
                    glide.w_.a.m.a.c("onError" + str);
                    TdScMeFragment.this.f();
                }

                @Override // com.six.common.net.base.BaseObserver
                public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
                    LiveThemeBean data = baseObjectResponse.getData();
                    if (!TdScMeFragment.this.o.contains(data)) {
                        TdScMeFragment.this.o.add(data);
                    }
                    a.this.a.n0(data);
                }

                @Override // com.six.common.net.base.BaseObserver
                public void e(String str) {
                }
            }

            public a(YpSetPop ypSetPop, LiveThemeBean liveThemeBean, int i, LiveThemeBean liveThemeBean2, int i2) {
                this.a = ypSetPop;
                this.b = liveThemeBean;
                this.c = i;
                this.d = liveThemeBean2;
                this.e = i2;
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void a(int i) {
                this.a.f();
                TdScMeFragment.this.j.remove(this.b);
                TdScMeFragment.this.j.add(i, this.b);
                TdScMeFragment.this.V();
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void b(LiveThemeBean liveThemeBean) {
                LiveThemeBean liveThemeBean2;
                Iterator it = TdScMeFragment.this.o.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        liveThemeBean2 = null;
                        break;
                    } else {
                        liveThemeBean2 = (LiveThemeBean) it.next();
                        if (liveThemeBean.getId() == liveThemeBean2.getId()) {
                            break;
                        }
                    }
                }
                if (liveThemeBean2 != null) {
                    TdScMeFragment.this.o.remove(liveThemeBean2);
                }
                TdScMeFragment.this.o.add(liveThemeBean);
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void c(int i) {
                LiveThemeBean liveThemeBean;
                Iterator it = TdScMeFragment.this.o.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        liveThemeBean = null;
                        break;
                    } else {
                        liveThemeBean = (LiveThemeBean) it.next();
                        if (i == liveThemeBean.getId()) {
                            break;
                        }
                    }
                }
                if (liveThemeBean == null) {
                    TdScMeFragment.this.m();
                    TdzZtRequest tdzZtRequest = new TdzZtRequest();
                    tdzZtRequest.setId(i);
                    glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j(tdzZtRequest).f(TdScMeFragment.this.b()), new C0120a());
                    return;
                }
                this.a.n0(this.d);
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void d(int i) {
                this.a.f();
                if (i == 1) {
                    TdScMeFragment.this.j.remove(this.b);
                    TdScMeFragment.this.V();
                    TdScMeFragment.this.R();
                } else if (i == 2) {
                    TdScMeFragment.this.j.remove(this.b);
                    TdScMeFragment.this.j.add(this.c, this.d);
                    TdScMeFragment.this.h.notifyItemChanged(this.e);
                } else if (i == 3) {
                    TdScMeFragment.this.j.remove(this.b);
                    TdScMeFragment.this.j.add(this.c, this.d);
                    TdScMeFragment.this.h.notifyItemChanged(this.e);
                    TdScMeFragment.this.V();
                }
            }
        }

        public h() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            LiveThemeBean liveThemeBean;
            LiveThemeBean liveThemeBean2 = (LiveThemeBean) TdScMeFragment.this.h.getItem(i);
            Iterator it = TdScMeFragment.this.j.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    liveThemeBean = null;
                    break;
                }
                LiveThemeBean liveThemeBean3 = (LiveThemeBean) it.next();
                if (liveThemeBean3.getId() == liveThemeBean2.getId()) {
                    liveThemeBean = liveThemeBean3;
                    break;
                }
                i2++;
            }
            int id = view.getId();
            if (id == 2131362531) {
                glide.w_.a.m.b.f("请点击【设置】按钮修改展示状态");
                return;
            }
            if (id != 2131362891) {
                return;
            }
            YpSetPop ypSetPop = new YpSetPop(TdScMeFragment.this.e());
            ypSetPop.m0(liveThemeBean2, i, TdScMeFragment.this.j.size());
            ypSetPop.o0(new a(ypSetPop, liveThemeBean, i2, liveThemeBean2, i));
            ypSetPop.p0(TdScMeFragment.this.i);
            ypSetPop.a0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<TdScPackBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdScPackBean> baseObjectResponse) {
            TdScMeFragment tdScMeFragment = TdScMeFragment.this;
            if (tdScMeFragment.tvCanUpZtNum == null) {
                return;
            }
            tdScMeFragment.n = baseObjectResponse.getData();
            TdScMeFragment.this.flOpenOtherType.setVisibility(0);
            TdScMeFragment.this.n.getId();
            TdScMeFragment.this.R();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            TdScMeFragment.this.R();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<TdzInfoBean>> {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int lineCount;
                TdScMeFragment tdScMeFragment = TdScMeFragment.this;
                if (tdScMeFragment.rvTdzFc != null && (lineCount = tdScMeFragment.tvTdzInfoSq.getLineCount()) > 0) {
                    int ellipsisCount = TdScMeFragment.this.tvTdzInfoSq.getLayout().getEllipsisCount(lineCount - 1);
                    glide.w_.a.m.a.b("aaat", "ellipsisCount:" + ellipsisCount);
                    if (ellipsisCount > 0) {
                        TdScMeFragment.this.ivZkSq.setVisibility(0);
                    }
                }
            }
        }

        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<TdzInfoBean> baseObjectResponse) {
            if (TdScMeFragment.this.rvTdzFc == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<TdzInfoBean.FilesDTO> it = baseObjectResponse.getData().getFiles().iterator();
            while (it.hasNext()) {
                arrayList.add(new PhotoBean(it.next().getUrl()));
            }
            glide.w_.a.h.b.e(arrayList);
            TdScMeFragment.this.g.setList(baseObjectResponse.getData().getFiles());
            TdzInfoBean data = baseObjectResponse.getData();
            glide.g_.a.b.w(TdScMeFragment.this.e()).t(data.getTouXiang()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(TdScMeFragment.this.ivTdzTx);
            TdScMeFragment.this.tvTdScSizeSurplus.setText(data.getSize() + "MB");
            TdScMeFragment.this.tvTdScTimeOut.setText(data.getTimeout());
            TdScMeFragment.this.tvTdzName.setText(data.getNickName());
            TdScMeFragment.this.tvTdzZtNum.setText("团队素材（" + data.getCount() + "个场景组）");
            if (TdScMeFragment.this.n != null) {
                TdScMeFragment.this.tvTdScType.setText("已购买：" + TdScMeFragment.this.n.getName());
                TdScMeFragment.this.tvCanUpZtNum.setText(TdScMeFragment.this.n.getNumber() + "个");
                TdScMeFragment.this.tvCanUpZtSize.setText(TdScMeFragment.this.n.getSize() + "MB");
                String str2 = (TdScMeFragment.this.n.getNumber() - data.getCount()) + "";
                TdScMeFragment.this.tvUpZtNumSurplus.setText(str2);
                TdScMeFragment.this.tvUpNum.setText("您当前还可以上传" + str2 + "个场景组");
                if (TdScMeFragment.this.n.getId() >= 2009) {
                    TdScMeFragment.this.tvMoreType.setVisibility(8);
                }
            }
            TdScMeFragment.this.k = data.getId();
            TdScMeFragment.this.l = data.getJianjie();
            if (TextUtils.isEmpty(TdScMeFragment.this.l)) {
                TdScMeFragment.this.tvTdzInfoSq.setVisibility(8);
                TdScMeFragment.this.tvTdzInfoZk.setVisibility(8);
                TdScMeFragment.this.tvTdzInfoNoTextShow.setVisibility(0);
            } else {
                TdScMeFragment.this.tvTdzInfoSq.setText(data.getJianjie());
                TdScMeFragment.this.tvTdzInfoZk.setText(data.getJianjie());
            }
            TdScMeFragment.this.c().post(new a());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<List<LiveThemeBean>>> {
        public k() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError" + str);
            TdScMeFragment tdScMeFragment = TdScMeFragment.this;
            if (tdScMeFragment.rvZt == null) {
                return;
            }
            tdScMeFragment.M();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            if (TdScMeFragment.this.rvZt == null) {
                return;
            }
            List<LiveThemeBean> data = baseObjectResponse.getData();
            TdScMeFragment.this.j.clear();
            TdScMeFragment.this.j.addAll(data);
            TdScMeFragment.this.V();
            TdScMeFragment.this.rvZt.setVisibility(0);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public final /* synthetic */ TdzInfoSetDialog a;

        public l(TdzInfoSetDialog tdzInfoSetDialog) {
            this.a = tdzInfoSetDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String a = this.a.a();
            if (TextUtils.isEmpty(a)) {
                a = "";
            }
            TdScMeFragment.this.P(a, this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ TdzInfoSetDialog d;

        public m(TdzInfoSetDialog tdzInfoSetDialog) {
            this.d = tdzInfoSetDialog;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (TdScMeFragment.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("简介修改成功");
            this.d.dismiss();
            TdScMeFragment.this.R();
        }
    }

    public static TdScMeFragment T() {
        return new TdScMeFragment();
    }

    public final void M() {
    }

    public final void N(String str) {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setBianpaiAuthId(this.k);
        tdScRequest.setUrl(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).L0(tdScRequest), new c());
    }

    public final void O(int i2) {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).T1(tdScRequest), new d());
    }

    public final void P(String str, TdzInfoSetDialog tdzInfoSetDialog) {
        if (TextUtils.equals(str, this.l)) {
            glide.w_.a.m.b.f("简介未改变");
            return;
        }
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(this.k);
        tdScRequest.setJianjie(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s(tdScRequest), new m(tdzInfoSetDialog));
    }

    public final void Q() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).W().f(b()), new k());
    }

    public final void R() {
        this.tvTdScSizeSurplus.setText("---");
        this.tvTdScTimeOut.setText("---");
        this.tvTdzName.setText("---");
        this.tvTdzZtNum.setText("团队素材（0个场景组）");
        this.tvTdzInfoNoTextShow.setVisibility(8);
        if (this.m) {
            this.tvTdzInfoZk.setVisibility(0);
            this.tvTdzInfoZk.setText("---");
        } else {
            this.tvTdzInfoSq.setVisibility(0);
            this.tvTdzInfoSq.setText("---");
        }
        this.ivZkSq.setVisibility(8);
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setUserId(String.valueOf(glide.w_.a.b.b.i()));
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X(tdScRequest), new j());
    }

    public final void S() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t0(), new i());
    }

    public void U() {
        S();
        Q();
    }

    public final void V() {
        ArrayList arrayList = new ArrayList();
        int i2 = this.i;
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
        if (arrayList.size() > 0) {
            this.llNoData.setVisibility(8);
        } else {
            this.llNoData.setVisibility(0);
        }
        this.h.setList(arrayList);
        M();
    }

    public final void W(String str) {
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new a());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), 3, glide.w_.a.b.b.i()), new b(false));
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_td_sc_me;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
        this.rvTdzFc.setLayoutManager(new LinearLayoutManager(e(), 0, false));
        TdzFcAdapter tdzFcAdapter = new TdzFcAdapter(new ArrayList());
        this.g = tdzFcAdapter;
        tdzFcAdapter.addChildClickViewIds(new int[]{R.id.tv_no_show_reason, R.id.iv_del_up, R.id.fl_cover});
        this.g.setOnItemChildClickListener(new g());
        this.g.b(true);
        this.rvTdzFc.setAdapter(this.g);
        this.rvZt.setLayoutManager(new GridLayoutManager(e(), 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_my_tdsc, new ArrayList());
        this.h = liveThemeAdapter;
        liveThemeAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.iv_hide_show, R.id.iv_yp_setting_type});
        this.h.setOnItemChildClickListener(new h());
        this.rvZt.setAdapter(this.h);
        S();
        Q();
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.llNoData.setVisibility(8);
        this.myLL.setOnLeftOrRightSlideCallback(new e());
        String[] strArr = {"全部场景组", "金牌会员专属", "高级会员专属", "普通VIP专属", "体验场景组"};
        for (int i2 = 0; i2 < 5; i2++) {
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
        ((TextView) tabAt2.getCustomView().findViewById(android.R.id.text1)).setTextAppearance(e(), R.style.TabSel2);
    }

    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 2) {
            if (i2 == 5) {
                S();
            }
        } else if (intent != null && glide.r_.a.n.c.l.size() > 0) {
            List data = this.g.getData();
            TdzInfoBean.FilesDTO filesDTO = new TdzInfoBean.FilesDTO();
            filesDTO.setUrl(glide.r_.a.n.c.l.get(0).getAddBgOrQgLocalPath());
            data.add(0, filesDTO);
            this.g.setDownloadPosition(0);
            this.g.notifyDataSetChanged();
            W(filesDTO.getUrl());
        }
    }

    @OnClick({R.id.iv_zk_sq, R.id.iv_edit_info, R.id.tv_more_type, R.id.ll_add_fc, R.id.tv_tdz_info_no_text_show})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_edit_info /* 2131362457 */:
            case R.id.tv_tdz_info_no_text_show /* 2131365458 */:
                TdzInfoSetDialog tdzInfoSetDialog = new TdzInfoSetDialog(e());
                tdzInfoSetDialog.b(new l(tdzInfoSetDialog));
                tdzInfoSetDialog.show();
                tdzInfoSetDialog.c(this.l);
                return;
            case R.id.iv_zk_sq /* 2131362914 */:
                if (this.m) {
                    this.m = false;
                    this.tvTdzInfoSq.setVisibility(0);
                    this.tvTdzInfoZk.setVisibility(8);
                    this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_zk);
                    return;
                }
                this.m = true;
                this.tvTdzInfoSq.setVisibility(8);
                this.tvTdzInfoZk.setVisibility(0);
                this.ivZkSq.setImageResource(R.drawable.icon_tdz_js_sq);
                return;
            case R.id.ll_add_fc /* 2131362943 */:
                if (this.g.getData().size() >= 5) {
                    glide.w_.a.m.b.f("最多只能上传5个");
                    return;
                }
                glide.w_.a.h.c.c(true, false, true);
                glide.w_.a.h.c.b(1, 0);
                glide.w_.a.h.c.h = true;
                PhotosActivity.I(e(), CloudDiskActivity.class.getName());
                return;
            case R.id.tv_more_type /* 2131365051 */:
                YpOpenActivity.W(e());
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
    }
}
