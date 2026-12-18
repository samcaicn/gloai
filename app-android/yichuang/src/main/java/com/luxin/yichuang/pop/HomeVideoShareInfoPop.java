package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.ui.act.HomeVideoPlayActivity;
import com.luxin.yichuang.ui.act.HomeVideoPlayActivity2;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.g_.a.e;
import glide.g_.a.n.h.h;
import glide.w_.a.f.f_;
import glide.w_.a.m.g;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeVideoShareInfoPop extends BasePopupWindow {

    @BindView(R.id.fl_skip_video)
    public FrameLayout flSkipVideo;

    @BindView(R.id.iv_anim)
    public ImageView ivAnim;

    @BindView(2131362373)
    public ImageView ivBg;

    @BindView(R.id.iv_video_cover)
    public ImageView ivVideoCover;
    public int k;
    public HomeVideoBean l;
    public boolean m;

    @BindView(R.id.tv_video_title)
    public TextView tvVideoTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<HomeVideoBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            HomeVideoShareInfoPop.this.m = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HomeVideoBean> baseObjectResponse) {
            if (HomeVideoShareInfoPop.this.ivBg == null) {
                return;
            }
            HomeVideoBean data = baseObjectResponse.getData();
            HomeVideoShareInfoPop.this.l = data;
            HomeVideoShareInfoPop.this.m = false;
            g.a(HomeVideoShareInfoPop.this.i());
            if (!TextUtils.isEmpty(data.getCoverTan())) {
                HomeVideoShareInfoPop.this.g0(data.getCoverTan());
                return;
            }
            if (HomeVideoShareInfoPop.this.o()) {
                return;
            }
            HomeVideoShareInfoPop.this.tvVideoTitle.setText(data.getTitle());
            glide.g_.a.b.t(HomeVideoShareInfoPop.this.i()).t(data.getCover()).A0(HomeVideoShareInfoPop.this.ivVideoCover);
            HomeVideoShareInfoPop.this.ivBg.setImageResource(R.drawable.icon_home_video_share_pop);
            HomeVideoShareInfoPop.this.tvVideoTitle.setVisibility(0);
            HomeVideoShareInfoPop.this.ivVideoCover.setVisibility(0);
            HomeVideoShareInfoPop.this.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends h<Bitmap> {
        public b() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            if (HomeVideoShareInfoPop.this.o()) {
                return;
            }
            HomeVideoShareInfoPop.this.ivBg.setImageBitmap(bitmap);
            HomeVideoShareInfoPop.this.tvVideoTitle.setVisibility(8);
            HomeVideoShareInfoPop.this.ivVideoCover.setVisibility(8);
            HomeVideoShareInfoPop.this.a0();
        }
    }

    public HomeVideoShareInfoPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
        glide.g_.a.b.t(i()).k().E0(Integer.valueOf(R.drawable.gif_home_video_click_xx)).A0(this.ivAnim);
        glide.r_.a.p.g.b(this.flSkipVideo);
    }

    public View b() {
        View e = e(R.layout.pop_home_video_share_info);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f() {
        super.f();
        this.m = false;
    }

    public synchronized void g0(String str) {
        if (!TextUtils.isEmpty(str)) {
            e i = glide.g_.a.b.t(i()).i();
            i.G0(str);
            i.x0(new b());
        }
    }

    public void h0(HomeVideoBean homeVideoBean) {
        if (this.m) {
            return;
        }
        this.l = homeVideoBean;
        g0(homeVideoBean.getCoverTan());
    }

    public void i0(String str) {
        try {
            if (TextUtils.isEmpty(str) || !str.contains("#YiChuang#")) {
                return;
            }
            String[] split = str.split("#YiChuang#");
            this.k = Integer.parseInt(split[split.length - 1]);
            LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
            linkPromotionRequest.setId(this.k);
            this.m = true;
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).W0(linkPromotionRequest).f(((BaseActivity) i()).k()), new a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnClick({R.id.iv_skip_video, 2131362658})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362658) {
            f();
            return;
        }
        if (id != 2131362749) {
            return;
        }
        HomeVideoBean homeVideoBean = this.l;
        if (homeVideoBean != null) {
            if (TextUtils.isEmpty(homeVideoBean.getTxt())) {
                HomeVideoPlayActivity.j0(i(), this.l.getTitle(), this.l.getVideo(), this.l.getId());
            } else {
                HomeVideoPlayActivity2.R0(i(), this.l.getTitle(), this.l.getVideo(), this.l.getId(), this.l.getTxt());
            }
        }
        f();
    }
}
