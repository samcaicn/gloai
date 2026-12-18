package com.luxin.yichuang.ui.act;

import android.content.Context;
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
import com.luxin.yichuang.view.MyLL;
import com.six.common.base.BaseActivity;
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
public class CloudDiskActivity extends BaseActivity {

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

    @BindView(R.id.ll_time_end_xf)
    public LinearLayout llTimeEndXf;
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

    @BindView(R.id.tv_time_end_xf)
    public TextView tvTimeEndXf;

    @BindView(R.id.tv_up_num)
    public TextView tvUpNum;

    @BindView(R.id.tv_up_zt_num_surplus)
    public TextView tvUpZtNumSurplus;
    public final List<LiveThemeBean> j = new ArrayList();
    public final List<LiveThemeBean> o = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d.b {

        /* renamed from: com.luxin.yichuang.ui.act.CloudDiskActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0035a implements Runnable {
            public final /* synthetic */ int a;

            public RunnableC0035a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (CloudDiskActivity.this.g != null) {
                    CloudDiskActivity.this.g.c(this.a);
                }
            }
        }

        public a() {
        }

        @Override // glide.w_.a.f.d_.b
        public void onProgress(int i) {
            CloudDiskActivity.this.m().post(new RunnableC0035a(i));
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
            CloudDiskActivity.this.g.setDownloadPosition(-1);
            CloudDiskActivity.this.X(data);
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
            if (CloudDiskActivity.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("风采添加成功");
            CloudDiskActivity.this.b0();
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
            if (CloudDiskActivity.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("删除成功");
            CloudDiskActivity.this.b0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements MyLL.a {
        public e() {
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void a() {
            glide.w_.a.m.a.b("aaat", "向左滑");
            int selectedTabPosition = CloudDiskActivity.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition < 4) {
                int i = selectedTabPosition + 1;
                if (CloudDiskActivity.this.tabLayout.getTabAt(i) != null) {
                    CloudDiskActivity.this.tabLayout.getTabAt(i).select();
                }
            }
        }

        @Override // com.luxin.yichuang.view.MyLL.a
        public void b() {
            int selectedTabPosition = CloudDiskActivity.this.tabLayout.getSelectedTabPosition();
            if (selectedTabPosition > 0) {
                int i = selectedTabPosition - 1;
                if (CloudDiskActivity.this.tabLayout.getTabAt(i) != null) {
                    CloudDiskActivity.this.tabLayout.getTabAt(i).select();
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [android.content.Context, com.luxin.yichuang.ui.act.CloudDiskActivity, com.six.common.base.BaseActivity] */
        public void onTabSelected(TabLayout.Tab tab) {
            if (CloudDiskActivity.this.tabLayout.isEnabled()) {
                View customView = tab.getCustomView();
                CloudDiskActivity.this.i = tab.getPosition();
                CloudDiskActivity.this.d0();
                if (customView == null) {
                    tab.setCustomView(R.layout.tab_text_layout);
                }
                TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
                var r0 = CloudDiskActivity.this;
                r0.l();
                textView.setTextAppearance(r0, R.style.TabSel2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.luxin.yichuang.ui.act.CloudDiskActivity, com.six.common.base.BaseActivity] */
        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab.getCustomView() == null) {
                tab.setCustomView(R.layout.tab_text_layout);
            }
            TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
            var r0 = CloudDiskActivity.this;
            r0.l();
            textView.setTextAppearance(r0, R.style.TabSelUn2);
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
                CloudDiskActivity.this.Y(this.a.getId());
            }

            @Override // glide.w_.a.i.b.a
            public void cancel() {
            }
        }

        public g() {
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.luxin.yichuang.ui.act.CloudDiskActivity, com.six.common.base.BaseActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context, com.luxin.yichuang.ui.act.CloudDiskActivity, com.six.common.base.BaseActivity] */
        /* JADX WARN: Type inference failed for: r4v6, types: [android.content.Context, com.luxin.yichuang.ui.act.CloudDiskActivity, com.six.common.base.BaseActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TdzInfoBean.FilesDTO filesDTO = (TdzInfoBean.FilesDTO) CloudDiskActivity.this.g.getItem(i);
            int id = view.getId();
            if (id == 2131362171) {
                var r2 = CloudDiskActivity.this;
                r2.l();
                PreviewActivity.L(r2, i);
                return;
            }
            if (id == 2131362427) {
                var r4 = CloudDiskActivity.this;
                r4.l();
                TipPop tipPop = new TipPop(r4);
                tipPop.l0("是否确认删除该风采？");
                tipPop.p0(new a(filesDTO));
                tipPop.a0();
                return;
            }
            if (id != 2131365086) {
                return;
            }
            var r42 = CloudDiskActivity.this;
            r42.l();
            TipPop tipPop2 = new TipPop(r42);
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

            /* renamed from: com.luxin.yichuang.ui.act.CloudDiskActivity$h$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0036a extends BaseObserver<BaseObjectResponse<LiveThemeBean>> {
                public C0036a() {
                }

                @Override // com.six.common.net.base.BaseObserver
                public void a(int i, String str) {
                    glide.w_.a.m.a.c("onError" + str);
                    CloudDiskActivity.this.o();
                }

                @Override // com.six.common.net.base.BaseObserver
                public void d(String str, BaseObjectResponse<LiveThemeBean> baseObjectResponse) {
                    LiveThemeBean data = baseObjectResponse.getData();
                    if (!CloudDiskActivity.this.o.contains(data)) {
                        CloudDiskActivity.this.o.add(data);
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
                CloudDiskActivity.this.j.remove(this.b);
                CloudDiskActivity.this.j.add(i, this.b);
                CloudDiskActivity.this.d0();
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void b(LiveThemeBean liveThemeBean) {
                LiveThemeBean liveThemeBean2;
                Iterator it = CloudDiskActivity.this.o.iterator();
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
                    CloudDiskActivity.this.o.remove(liveThemeBean2);
                }
                CloudDiskActivity.this.o.add(liveThemeBean);
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void c(int i) {
                LiveThemeBean liveThemeBean;
                Iterator it = CloudDiskActivity.this.o.iterator();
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
                if (liveThemeBean != null) {
                    this.a.n0(liveThemeBean);
                    return;
                }
                CloudDiskActivity.this.B();
                TdzZtRequest tdzZtRequest = new TdzZtRequest();
                tdzZtRequest.setId(i);
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).j(tdzZtRequest).f(CloudDiskActivity.this.k()), new C0036a());
            }

            @Override // com.luxin.yichuang.pop.YpSetPop.f
            public void d(int i) {
                this.a.f();
                if (i == 1) {
                    CloudDiskActivity.this.j.remove(this.b);
                    CloudDiskActivity.this.d0();
                    CloudDiskActivity.this.b0();
                } else if (i == 2) {
                    CloudDiskActivity.this.j.remove(this.b);
                    CloudDiskActivity.this.j.add(this.c, this.d);
                    CloudDiskActivity.this.h.notifyItemChanged(this.e);
                } else if (i == 3) {
                    CloudDiskActivity.this.j.remove(this.b);
                    CloudDiskActivity.this.j.add(this.c, this.d);
                    CloudDiskActivity.this.h.notifyItemChanged(this.e);
                    CloudDiskActivity.this.d0();
                }
            }
        }

        public h() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            LiveThemeBean liveThemeBean;
            LiveThemeBean liveThemeBean2 = (LiveThemeBean) CloudDiskActivity.this.h.getItem(i);
            Iterator it = CloudDiskActivity.this.j.iterator();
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
            CloudDiskActivity cloudDiskActivity = CloudDiskActivity.this;
            cloudDiskActivity.l();
            YpSetPop ypSetPop = new YpSetPop(cloudDiskActivity);
            ypSetPop.m0(liveThemeBean2, i, CloudDiskActivity.this.j.size());
            ypSetPop.o0(new a(ypSetPop, liveThemeBean, i2, liveThemeBean2, i));
            ypSetPop.p0(CloudDiskActivity.this.i);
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
            CloudDiskActivity cloudDiskActivity = CloudDiskActivity.this;
            if (cloudDiskActivity.tvCanUpZtNum == null) {
                return;
            }
            cloudDiskActivity.n = baseObjectResponse.getData();
            CloudDiskActivity.this.flOpenOtherType.setVisibility(0);
            CloudDiskActivity.this.n.getId();
            CloudDiskActivity.this.b0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            CloudDiskActivity.this.b0();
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
                CloudDiskActivity cloudDiskActivity = CloudDiskActivity.this;
                if (cloudDiskActivity.rvTdzFc != null && (lineCount = cloudDiskActivity.tvTdzInfoSq.getLineCount()) > 0) {
                    int ellipsisCount = CloudDiskActivity.this.tvTdzInfoSq.getLayout().getEllipsisCount(lineCount - 1);
                    glide.w_.a.m.a.b("aaat", "ellipsisCount:" + ellipsisCount);
                    if (ellipsisCount > 0) {
                        CloudDiskActivity.this.ivZkSq.setVisibility(0);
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
            if (CloudDiskActivity.this.rvTdzFc == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<TdzInfoBean.FilesDTO> it = baseObjectResponse.getData().getFiles().iterator();
            while (it.hasNext()) {
                arrayList.add(new PhotoBean(it.next().getUrl()));
            }
            glide.w_.a.h.b.e(arrayList);
            CloudDiskActivity.this.g.setList(baseObjectResponse.getData().getFiles());
            TdzInfoBean data = baseObjectResponse.getData();
            CloudDiskActivity cloudDiskActivity = CloudDiskActivity.this;
            cloudDiskActivity.l();
            glide.g_.a.b.w(cloudDiskActivity).t(data.getTouXiang()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(CloudDiskActivity.this.ivTdzTx);
            CloudDiskActivity.this.tvTdScSizeSurplus.setText(data.getSize() + "MB");
            CloudDiskActivity.this.tvTdScTimeOut.setText(data.getTimeout());
            CloudDiskActivity.this.tvTdzName.setText(data.getNickName());
            CloudDiskActivity.this.tvTdzZtNum.setText("团队素材（" + data.getCount() + "个场景组）");
            if (CloudDiskActivity.this.n != null) {
                CloudDiskActivity.this.tvTdScType.setText("已购买：" + CloudDiskActivity.this.n.getName());
                CloudDiskActivity.this.tvCanUpZtNum.setText(CloudDiskActivity.this.n.getNumber() + "个");
                CloudDiskActivity.this.tvCanUpZtSize.setText(CloudDiskActivity.this.n.getSize() + "MB");
                String str2 = (CloudDiskActivity.this.n.getNumber() - data.getCount()) + "";
                CloudDiskActivity.this.tvUpZtNumSurplus.setText(str2);
                CloudDiskActivity.this.tvUpNum.setText("您当前还可以上传" + str2 + "个场景组");
                if (CloudDiskActivity.this.n.getId() >= 2009) {
                    CloudDiskActivity.this.tvMoreType.setVisibility(8);
                }
            }
            CloudDiskActivity.this.k = data.getId();
            CloudDiskActivity.this.l = data.getJianjie();
            if (TextUtils.isEmpty(CloudDiskActivity.this.l)) {
                CloudDiskActivity.this.tvTdzInfoSq.setVisibility(8);
                CloudDiskActivity.this.tvTdzInfoZk.setVisibility(8);
                CloudDiskActivity.this.tvTdzInfoNoTextShow.setVisibility(0);
            } else {
                CloudDiskActivity.this.tvTdzInfoSq.setText(data.getJianjie());
                CloudDiskActivity.this.tvTdzInfoZk.setText(data.getJianjie());
            }
            CloudDiskActivity.this.m().post(new a());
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
            CloudDiskActivity cloudDiskActivity = CloudDiskActivity.this;
            if (cloudDiskActivity.rvZt == null) {
                return;
            }
            cloudDiskActivity.W();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<LiveThemeBean>> baseObjectResponse) {
            if (CloudDiskActivity.this.rvZt == null) {
                return;
            }
            List<LiveThemeBean> data = baseObjectResponse.getData();
            CloudDiskActivity.this.j.clear();
            CloudDiskActivity.this.j.addAll(data);
            CloudDiskActivity.this.d0();
            CloudDiskActivity.this.rvZt.setVisibility(0);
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
            CloudDiskActivity.this.Z(a, this.a);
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
            if (CloudDiskActivity.this.tvTdzInfoSq == null) {
                return;
            }
            glide.w_.a.m.b.f("简介修改成功");
            this.d.dismiss();
            CloudDiskActivity.this.b0();
        }
    }

    public static void e0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) CloudDiskActivity.class));
    }

    public final void W() {
    }

    public final void X(String str) {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setBianpaiAuthId(this.k);
        tdScRequest.setUrl(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).L0(tdScRequest), new c());
    }

    public final void Y(int i2) {
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).T1(tdScRequest), new d());
    }

    public final void Z(String str, TdzInfoSetDialog tdzInfoSetDialog) {
        if (TextUtils.equals(str, this.l)) {
            glide.w_.a.m.b.f("简介未改变");
            return;
        }
        TdScRequest tdScRequest = new TdScRequest();
        tdScRequest.setId(this.k);
        tdScRequest.setJianjie(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).s(tdScRequest), new m(tdzInfoSetDialog));
    }

    public final void a0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).W().f(k()), new k());
    }

    public final void b0() {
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

    public final void c0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).t0(), new i());
    }

    public final void d0() {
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
        W();
    }

    public final void f0(String str) {
        File file = new File(str);
        if (file.exists()) {
            glide.w_.a.f.d dVar = new glide.w_.a.f.d(h0.c(c0.d("multipart/form-data"), file));
            dVar.l(new a());
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.b.a().b(glide.r_.a.h.d.a_.class)).H2(d0.b.c("file", file.getName(), dVar), 3, glide.w_.a.b.b.i()), new b(false));
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_cloud_disk;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 2) {
            if (i2 == 5) {
                c0();
            }
        } else if (intent != null && glide.r_.a.n.c.l.size() > 0) {
            List data = this.g.getData();
            TdzInfoBean.FilesDTO filesDTO = new TdzInfoBean.FilesDTO();
            filesDTO.setUrl(glide.r_.a.n.c.l.get(0).getAddBgOrQgLocalPath());
            data.add(0, filesDTO);
            this.g.setDownloadPosition(0);
            this.g.notifyDataSetChanged();
            f0(filesDTO.getUrl());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.iv_zk_sq, R.id.iv_edit_info, R.id.tv_more_type, R.id.ll_add_fc, R.id.ll_time_end_xf, R.id.tv_tdz_info_no_text_show, R.id.tv_shou_quan})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_edit_info /* 2131362457 */:
            case R.id.tv_tdz_info_no_text_show /* 2131365458 */:
                l();
                TdzInfoSetDialog tdzInfoSetDialog = new TdzInfoSetDialog(this);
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
                l();
                PhotosActivity.I(this, CloudDiskActivity.class.getName());
                return;
            case R.id.ll_time_end_xf /* 2131363495 */:
            case R.id.tv_more_type /* 2131365051 */:
                l();
                YpOpenActivity.W(this);
                return;
            case R.id.tv_shou_quan /* 2131365369 */:
                l();
                MyFragmentActivity.H(this, 6);
                return;
            default:
                return;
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
        tdzFcAdapter.addChildClickViewIds(new int[]{R.id.tv_no_show_reason, R.id.iv_del_up, R.id.fl_cover});
        this.g.setOnItemChildClickListener(new g());
        this.g.b(true);
        this.rvTdzFc.setAdapter(this.g);
        RecyclerView recyclerView2 = this.rvZt;
        l();
        recyclerView2.setLayoutManager(new GridLayoutManager(this, 2));
        LiveThemeAdapter liveThemeAdapter = new LiveThemeAdapter(R.layout.item_theme_scene_my_tdsc, new ArrayList());
        this.h = liveThemeAdapter;
        liveThemeAdapter.addChildClickViewIds(new int[]{R.id.card_content, R.id.iv_hide_show, R.id.iv_yp_setting_type});
        this.h.setOnItemChildClickListener(new h());
        this.rvZt.setAdapter(this.h);
        c0();
        a0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("团队素材管理");
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.llTimeEndXf.setVisibility(8);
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
        TextView textView = (TextView) tabAt2.getCustomView().findViewById(android.R.id.text1);
        l();
        textView.setTextAppearance(this, R.style.TabSel2);
    }
}
