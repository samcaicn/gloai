package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.GlideException;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LinkPromotionBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.g_.a.j.k.h;
import glide.g_.a.n.d;
import glide.g_.a.n.h.j;
import glide.w_.a.f.f_;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseTipsActivity extends BaseActivity {

    @BindView(R.id.iv_use_tips)
    public ImageView ivUseTips;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<LinkPromotionBean>> {

        /* renamed from: com.luxin.yichuang.ui.act.UseTipsActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0089a implements d<Drawable> {
            public C0089a(a aVar) {
            }

            public boolean a(@Nullable GlideException glideException, Object obj, j<Drawable> jVar, boolean z) {
                return false;
            }

            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean b(Drawable drawable, Object obj, j<Drawable> jVar, DataSource dataSource, boolean z) {
                return false;
            }
        }

        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LinkPromotionBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null || UseTipsActivity.this.isFinishing()) {
                return;
            }
            UseTipsActivity useTipsActivity = UseTipsActivity.this;
            useTipsActivity.l();
            e j = b.w(useTipsActivity).t(baseObjectResponse.getData().getPicUrl()).g(h.a).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).j();
            j.C0(new C0089a(this));
            j.A0(UseTipsActivity.this.ivUseTips);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) UseTipsActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_use_tips;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setKey("tips");
        glide.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).n2(linkPromotionRequest).f(k()), new a());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("使用小技巧");
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
    }
}
