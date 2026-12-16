package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PromotionalMaterialsMainAdapter;
import com.luxin.yichuang.bean.PromotionalMaterialsBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.luxin.yichuang.pop.CopyLinkPop;
import com.luxin.yichuang.view.NoMoreDataView;
import com.luxin.yichuang.view.VideoPlayView3;
import com.scwang.smart.refresh.footer.BallPulseFooter;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.six.common.act.WebViewActivity;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.photos.PhotoBean;
import com.six.common.view.NoDataView;
import f.r.a.p.a0;
import f.w.a.f.h.l;
import f.w.a.f.h.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsActivity extends BaseActivity {

    @BindView(R.id.iv_loading)
    public ImageView ivLoading;
    public boolean j;
    public LinearLayoutManager l;
    public PromotionalMaterialsMainAdapter m;
    public String n;
    public int o;
    public int p;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.smartRefreshLayout)
    public SmartRefreshLayout smartRefreshLayout;

    @BindView(R.id.tv_rh_tg)
    public TextView tvRhTg;

    @BindView(R.id.tv_rh_tx)
    public TextView tvRhTx;

    @BindView(R.id.tv_sq_tg)
    public TextView tvSqTg;

    @BindView(R.id.tv_tg_sy)
    public TextView tvTgSy;
    public int g = 1;
    public int h = 20;
    public boolean i = true;
    public int k = -1;
    public final List<PromotionalMaterialsBean.ListMain.ListSon> q = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w.a.m.a.b("getConfigNew", "奖金制度(tg3_url)_链接：" + value123);
            if (PromotionalMaterialsActivity.this.tvTgSy == null || TextUtils.isEmpty(value123)) {
                return;
            }
            ?? r4 = PromotionalMaterialsActivity.this;
            r4.l();
            WebViewActivity.d0(r4, PromotionalMaterialsActivity.this.tvTgSy.getText().toString(), value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            TextView textView;
            List<PtVipBean> data = baseObjectResponse.getData();
            if (data.size() != 4 || (textView = PromotionalMaterialsActivity.this.tvRhTg) == null) {
                return;
            }
            textView.setText(data.get(0).getValue123());
            PromotionalMaterialsActivity.this.tvSqTg.setText(data.get(1).getValue123());
            PromotionalMaterialsActivity.this.tvTgSy.setText(data.get(2).getValue123());
            PromotionalMaterialsActivity.this.tvRhTx.setText(data.get(3).getValue123());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements f.u.a.a.b.c.e {
        public c() {
        }

        @Override // f.u.a.a.b.c.e
        public void c(f.u.a.a.b.a.f fVar) {
            if (PromotionalMaterialsActivity.this.i) {
                PromotionalMaterialsActivity.this.c0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements f.u.a.a.b.c.g {
        public d() {
        }

        @Override // f.u.a.a.b.c.g
        public void a(@NonNull f.u.a.a.b.a.f fVar) {
            f.w.a.m.a.a("onRefresh");
            PromotionalMaterialsActivity.this.g = 1;
            PromotionalMaterialsActivity.this.m.removeAllFooterView();
            PromotionalMaterialsActivity.this.smartRefreshLayout.z(true);
            PromotionalMaterialsActivity.this.c0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements f.i.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends BaseObserver<BaseObjectResponse<String>> {
            public final /* synthetic */ PromotionalMaterialsBean.ListMain d;

            public a(PromotionalMaterialsBean.ListMain listMain) {
                this.d = listMain;
            }

            @Override // com.six.common.net.base.BaseObserver
            public void a(int i, String str) {
                f.w.a.m.b.f("请求分享链接异常");
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
            @Override // com.six.common.net.base.BaseObserver
            public void d(String str, BaseObjectResponse<String> baseObjectResponse) {
                ?? r0 = PromotionalMaterialsActivity.this;
                r0.l();
                new CopyLinkPop(r0, this.d.getWenan() + "\n\n" + baseObjectResponse.getData()).a0();
            }

            @Override // com.six.common.net.base.BaseObserver
            public void e(String str) {
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b extends f.w.a.g.e {
            public final /* synthetic */ PromotionalMaterialsBean.ListMain a;

            public b(PromotionalMaterialsBean.ListMain listMain) {
                this.a = listMain;
            }

            @Override // f.w.a.g.d
            public void c() {
                PromotionalMaterialsActivity.this.n = this.a.getName();
                PromotionalMaterialsActivity.this.q.clear();
                PromotionalMaterialsActivity.this.o = 0;
                PromotionalMaterialsActivity.this.q.addAll(this.a.getList());
                PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
                promotionalMaterialsActivity.p = promotionalMaterialsActivity.q.size();
                if (PromotionalMaterialsActivity.this.q.size() > 0) {
                    PromotionalMaterialsActivity.this.y(200);
                    PromotionalMaterialsActivity promotionalMaterialsActivity2 = PromotionalMaterialsActivity.this;
                    promotionalMaterialsActivity2.b0((PromotionalMaterialsBean.ListMain.ListSon) promotionalMaterialsActivity2.q.get(0));
                }
            }
        }

        public e() {
        }

        /* JADX WARN: Type inference failed for: r8v7, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            View findViewByPosition;
            PromotionalMaterialsBean.ListMain listMain = (PromotionalMaterialsBean.ListMain) PromotionalMaterialsActivity.this.m.getItem(i);
            switch (view.getId()) {
                case R.id.card_video /* 2131361960 */:
                    ArrayList arrayList = new ArrayList();
                    for (PromotionalMaterialsBean.ListMain.ListSon listSon : listMain.getList()) {
                        PhotoBean photoBean = new PhotoBean(listSon.getUrl());
                        photoBean.b(listSon.getFengmianUrl());
                        arrayList.add(photoBean);
                    }
                    ?? r8 = PromotionalMaterialsActivity.this;
                    r8.l();
                    PromotionalMaterialsPreviewActivity.H(r8, arrayList, 0);
                    return;
                case R.id.tv_copy_content /* 2131364636 */:
                    f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).v().f(PromotionalMaterialsActivity.this.k()), new a(listMain));
                    return;
                case R.id.tv_play_video /* 2131365190 */:
                    listMain.setPlay(!listMain.isPlay());
                    View findViewByPosition2 = PromotionalMaterialsActivity.this.l.findViewByPosition(i);
                    if (findViewByPosition2 != null) {
                        VideoPlayView3 videoPlayView3 = (VideoPlayView3) findViewByPosition2.findViewById(R.id.card_video).getChildAt(0);
                        TextView textView = (TextView) findViewByPosition2.findViewById(R.id.tv_play_video);
                        if (listMain.isPlay() && videoPlayView3 != null) {
                            videoPlayView3.o();
                            textView.setText("暂停视频");
                            PromotionalMaterialsActivity.this.k = i;
                            int findLastVisibleItemPosition = PromotionalMaterialsActivity.this.l.findLastVisibleItemPosition();
                            if (findLastVisibleItemPosition == PromotionalMaterialsActivity.this.m.getItemCount() - 1) {
                                findLastVisibleItemPosition--;
                            }
                            for (int findFirstVisibleItemPosition = PromotionalMaterialsActivity.this.l.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                                PromotionalMaterialsBean.ListMain listMain2 = (PromotionalMaterialsBean.ListMain) PromotionalMaterialsActivity.this.m.getItem(findFirstVisibleItemPosition);
                                if (listMain2.isVideo() && (findViewByPosition = PromotionalMaterialsActivity.this.l.findViewByPosition(findFirstVisibleItemPosition)) != null) {
                                    VideoPlayView3 videoPlayView32 = (VideoPlayView3) findViewByPosition.findViewById(R.id.card_video).getChildAt(0);
                                    TextView textView2 = (TextView) findViewByPosition.findViewById(R.id.tv_play_video);
                                    if (findFirstVisibleItemPosition != PromotionalMaterialsActivity.this.k) {
                                        videoPlayView32.n();
                                        listMain2.setPlay(false);
                                        textView2.setText("播放视频");
                                    }
                                }
                            }
                            return;
                        }
                        videoPlayView3.n();
                        textView.setText("播放视频");
                        PromotionalMaterialsActivity.this.k = -1;
                        return;
                    }
                    return;
                case R.id.tv_save_photo_album /* 2131365288 */:
                    PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
                    promotionalMaterialsActivity.l();
                    new f.w.a.g.c(promotionalMaterialsActivity).b(new b(listMain), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements PromotionalMaterialsMainAdapter.b {
        public f(PromotionalMaterialsActivity promotionalMaterialsActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends BaseObserver<BaseObjectResponse<PromotionalMaterialsBean>> {
        public g() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            f.w.a.m.a.c("onError" + str);
            PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
            if (promotionalMaterialsActivity.ivLoading == null) {
                return;
            }
            promotionalMaterialsActivity.smartRefreshLayout.o();
            PromotionalMaterialsActivity.this.smartRefreshLayout.j();
            PromotionalMaterialsActivity.this.ivLoading.setVisibility(8);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PromotionalMaterialsBean> baseObjectResponse) {
            ImageView imageView = PromotionalMaterialsActivity.this.ivLoading;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            boolean unused = PromotionalMaterialsActivity.this.j;
            PromotionalMaterialsActivity.this.j = true;
            PromotionalMaterialsActivity.this.smartRefreshLayout.o();
            PromotionalMaterialsActivity.this.smartRefreshLayout.j();
            PromotionalMaterialsBean data = baseObjectResponse.getData();
            if (data.isIsFirstPage()) {
                PromotionalMaterialsActivity.this.m.setList(data.getList());
                if (data.getList().size() == 0) {
                    PromotionalMaterialsActivity.this.m.getData().clear();
                    PromotionalMaterialsActivity.this.m.notifyDataSetChanged();
                }
            } else {
                PromotionalMaterialsActivity.this.m.addData(data.getList());
            }
            PromotionalMaterialsActivity.this.i = data.isHasNextPage();
            if (!PromotionalMaterialsActivity.this.i) {
                PromotionalMaterialsActivity.this.smartRefreshLayout.z(false);
                PromotionalMaterialsActivity.this.a0();
            } else {
                PromotionalMaterialsActivity.this.g = data.getNextPage();
            }
            PromotionalMaterialsActivity.this.Z();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends l {
        public final /* synthetic */ PromotionalMaterialsBean.ListMain.ListSon a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public h(PromotionalMaterialsBean.ListMain.ListSon listSon, String str, String str2) {
            this.a = listSon;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        public void onComplete() {
            PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
            if (promotionalMaterialsActivity.recyclerView == null) {
                return;
            }
            PromotionalMaterialsActivity.W(promotionalMaterialsActivity);
            PromotionalMaterialsActivity.this.q.remove(this.a);
            f.w.a.m.e.A(this.b, this.c);
            ?? r0 = PromotionalMaterialsActivity.this;
            r0.l();
            f.w.a.m.e.B(r0, this.c);
            if (PromotionalMaterialsActivity.this.q.size() > 0) {
                PromotionalMaterialsActivity promotionalMaterialsActivity2 = PromotionalMaterialsActivity.this;
                promotionalMaterialsActivity2.b0((PromotionalMaterialsBean.ListMain.ListSon) promotionalMaterialsActivity2.q.get(0));
            } else {
                PromotionalMaterialsActivity.this.o();
                f.w.a.m.b.f("保存相册成功");
            }
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        @Override // f.w.a.f.h.l
        public void onError(Throwable th) {
            super.onError(th);
            f.w.a.m.e.e(this.c);
            PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
            if (promotionalMaterialsActivity.recyclerView == null) {
                return;
            }
            promotionalMaterialsActivity.o();
            f.t.a.f.b("onFail:" + th);
            ?? r3 = PromotionalMaterialsActivity.this;
            r3.l();
            if (a0.a(r3)) {
                return;
            }
            f.w.a.m.b.f("加载失败！请在网络通畅的情况下重试。");
        }

        @Override // f.w.a.f.h.l
        public void onNext(f.w.a.f.h.e eVar) {
            super.onNext(eVar);
            if (PromotionalMaterialsActivity.this.recyclerView == null || eVar.c() <= 0) {
                return;
            }
            String str = "（" + (PromotionalMaterialsActivity.this.o + 1) + "/" + PromotionalMaterialsActivity.this.p + "）";
            PromotionalMaterialsActivity promotionalMaterialsActivity = PromotionalMaterialsActivity.this;
            promotionalMaterialsActivity.C("正在下载素材\n" + ((int) (((eVar.b() * 1.0d) / eVar.c()) * 100.0d)) + "%" + str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public i() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w.a.m.a.b("getConfigNew", "如何推广(tg1_url)_链接：" + value123);
            if (PromotionalMaterialsActivity.this.tvRhTg == null || TextUtils.isEmpty(value123)) {
                return;
            }
            ?? r4 = PromotionalMaterialsActivity.this;
            r4.l();
            WebViewActivity.d0(r4, PromotionalMaterialsActivity.this.tvRhTg.getText().toString(), value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public j() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r4v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.PromotionalMaterialsActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            String value123 = baseObjectResponse.getData().getValue123();
            f.w.a.m.a.b("getConfigNew", "申请推广(tg2_url)_链接：" + value123);
            if (PromotionalMaterialsActivity.this.tvSqTg == null || TextUtils.isEmpty(value123)) {
                return;
            }
            ?? r4 = PromotionalMaterialsActivity.this;
            r4.l();
            WebViewActivity.d0(r4, PromotionalMaterialsActivity.this.tvSqTg.getText().toString(), value123, false);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static /* synthetic */ int W(PromotionalMaterialsActivity promotionalMaterialsActivity) {
        int i2 = promotionalMaterialsActivity.o;
        promotionalMaterialsActivity.o = i2 + 1;
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        if (this.m.getEmptyLayout() == null) {
            l();
            NoDataView noDataView = new NoDataView(this);
            noDataView.setHint("更多推广素材定时更新，敬请期待~");
            noDataView.setMarginTop(50);
            this.m.setEmptyView(noDataView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0() {
        if (this.m.getData().size() <= 0 || this.m.getItemCount() > this.m.getData().size()) {
            return;
        }
        l();
        NoMoreDataView noMoreDataView = new NoMoreDataView(this);
        noMoreDataView.setNoMoreTip("更多推广素材定时更新，敬请期待~");
        this.m.addFooterView(noMoreDataView);
        this.smartRefreshLayout.z(false);
    }

    public final synchronized void b0(PromotionalMaterialsBean.ListMain.ListSon listSon) {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        String[] split = listSon.getUrl().split("\\.");
        if (split.length >= 2) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append(f.w.a.m.c.m());
            sb.append(str2);
            sb.append("易创推广素材");
            sb.append(str2);
            sb.append(listSon.getName());
            sb.append(".");
            sb.append(split[split.length - 1]);
            String sb2 = sb.toString();
            if (f.w.a.m.e.q(sb2)) {
                this.o++;
                this.q.remove(listSon);
                if (this.q.size() > 0) {
                    b0(this.q.get(0));
                } else {
                    o();
                    f.w.a.m.b.f("保存相册成功");
                }
                return;
            }
            String str3 = str + str2 + f.w.a.m.c.m() + str2 + "易创推广素材" + str2 + listSon.getName() + ".tif";
            f.w.a.m.c.e(str3);
            m.j().s(new File(str3));
            m.j().r(listSon.getUrl(), new h(listSon, str3, sb2));
        }
    }

    public final void c0() {
        if (this.m.getData().size() == 0) {
            this.ivLoading.setVisibility(0);
        }
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setPageNum(this.g);
        commonRequest.setPageSize(this.h);
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).c1(commonRequest).f(k()), new g());
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_promotional_materials;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.ll_rh_tg, R.id.ll_sq_tg, R.id.ll_tg_sy, R.id.ll_rh_tx})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_rh_tg /* 2131363376 */:
                PtVipBean ptVipBean = new PtVipBean();
                ptVipBean.setKey123("tg1_url");
                f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean), new i());
                return;
            case R.id.ll_rh_tx /* 2131363377 */:
                l();
                WebViewActivity.d0(this, "推广赚钱中心", "http://go.ycxj.top/yc/h5/index.html#/pages/index/index", true);
                return;
            case R.id.ll_sq_tg /* 2131363459 */:
                PtVipBean ptVipBean2 = new PtVipBean();
                ptVipBean2.setKey123("tg2_url");
                f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean2), new j());
                return;
            case R.id.ll_tg_sy /* 2131363487 */:
                PtVipBean ptVipBean3 = new PtVipBean();
                ptVipBean3.setKey123("tg3_url");
                f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).h1(ptVipBean3), new a());
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        if (this.j) {
            return;
        }
        c0();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("推广中心");
        this.e.a();
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("tuiguang");
        f.w.a.f.f.a(((f.r.a.h.d.a) f.r.a.h.a.a().b(f.r.a.h.d.a.class)).q(ptVipBean).f(k()), new b());
        l();
        BallPulseFooter ballPulseFooter = new BallPulseFooter(this);
        ballPulseFooter.t(f.u.a.a.b.b.b.e);
        ballPulseFooter.s(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.r(getResources().getColor(R.color.bg_DDF0FF));
        ballPulseFooter.setBackgroundResource(R.color.bg_F8FCFF);
        this.smartRefreshLayout.E(ballPulseFooter);
        this.smartRefreshLayout.C(new c());
        SmartRefreshLayout smartRefreshLayout = this.smartRefreshLayout;
        l();
        smartRefreshLayout.G(new MaterialHeader(this));
        this.smartRefreshLayout.D(new d());
        l();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.l = linearLayoutManager;
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.getLayoutManager().setItemPrefetchEnabled(false);
        this.recyclerView.setItemViewCacheSize(0);
        PromotionalMaterialsMainAdapter promotionalMaterialsMainAdapter = new PromotionalMaterialsMainAdapter(new ArrayList());
        this.m = promotionalMaterialsMainAdapter;
        promotionalMaterialsMainAdapter.addChildClickViewIds(new int[]{R.id.card_video, R.id.tv_play_video, R.id.tv_copy_content, R.id.tv_save_photo_album});
        this.m.setOnItemChildClickListener(new e());
        this.m.c(new f(this));
        this.recyclerView.setAdapter(this.m);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
    }
}
