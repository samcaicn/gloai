package com.luxin.yichuang.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.SuoLueTuEntity;
import glide.g_.a.n.d;
import glide.g_.a.n.h.j;
import glide.r_.a.n.g.r;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.io.File;
import java.util.List;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LsShowBgAdapter extends BaseQuickAdapter<BgBean, BaseViewHolder> {
    public Context a;
    public String b;
    public int c;
    public final Vector<String> d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d<Bitmap> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ BgBean b;

        public a(boolean z, BgBean bgBean) {
            this.a = z;
            this.b = bgBean;
        }

        public boolean a(@Nullable GlideException glideException, Object obj, j<Bitmap> jVar, boolean z) {
            if (glideException == null || this.a) {
                return false;
            }
            String message = glideException.getMessage();
            if (!TextUtils.isEmpty(message)) {
                message.contains("UnknownHostException");
            }
            if (TextUtils.isEmpty(message) || !message.contains("FileNotFoundException")) {
                return false;
            }
            LsShowBgAdapter.this.g("Z04" + glide.a(this.b));
            return false;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(Bitmap bitmap, Object obj, j<Bitmap> jVar, DataSource dataSource, boolean z) {
            if (!this.a && !LsShowBgAdapter.this.d.contains(this.b.getBgThumbnailUrl())) {
                if (LsShowBgAdapter.this.d.size() >= 800) {
                    LsShowBgAdapter.this.d.remove(0);
                }
                LsShowBgAdapter.this.d.add(this.b.getBgThumbnailUrl());
                LsShowBgAdapter.this.f(this.b.getBgThumbnailUrl(), bitmap);
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ Bitmap b;

        public b(String str, Bitmap bitmap) {
            this.a = str;
            this.b = bitmap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Bitmap bitmap;
            try {
                String str = this.a.split("\\.")[r0.length - 1];
                String absolutePath = LsShowBgAdapter.this.getContext().getExternalFilesDir("slt").getAbsolutePath();
                String q = c.q(this.a);
                String str2 = absolutePath + File.separator + Math.abs(this.a.hashCode()) + "." + str;
                if (r.b().d(this.a) == null && (bitmap = this.b) != null && c.N(bitmap, str2, str)) {
                    SuoLueTuEntity suoLueTuEntity = new SuoLueTuEntity();
                    suoLueTuEntity.setCreateTime(System.currentTimeMillis());
                    suoLueTuEntity.setSltUrl(this.a);
                    suoLueTuEntity.setSltName(q);
                    suoLueTuEntity.setSltPath(str2);
                    r.b().c(suoLueTuEntity);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public LsShowBgAdapter(List<BgBean> list, Context context) {
        super(R.layout.item_ls_show_bg, list);
        this.d = new Vector<>();
        this.a = context;
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365518);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_kt_type);
        boolean z = false;
        if (bgBean.isSel()) {
            this.c = baseViewHolder.getAdapterPosition();
            if (!TextUtils.isEmpty(this.b)) {
                textView2.setText(this.b);
            }
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            baseViewHolder.getView(R.id.iv_sel).setVisibility(0);
            textView2.setVisibility(0);
            baseViewHolder.getView(R.id.tv_current_bg).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
            if (bgBean.getBgType() == 2) {
                baseViewHolder.getView(R.id.fl_play).setVisibility(0);
            } else {
                baseViewHolder.getView(R.id.fl_play).setVisibility(8);
            }
            if (bgBean.getBgType() == 2) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        } else {
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            baseViewHolder.getView(R.id.iv_sel).setVisibility(8);
            baseViewHolder.getView(R.id.fl_play).setVisibility(8);
            textView2.setVisibility(8);
            baseViewHolder.getView(R.id.tv_current_bg).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
            textView.setVisibility(8);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        if (i.d("ykq_sel_cj_cunt", 0) >= 5) {
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
        }
        glide.w_.a.m.a.b("aaat", "bgBean.getBgThumbnailUrl():" + bgBean.getBgThumbnailUrl());
        String bgThumbnailUrl = bgBean.getBgThumbnailUrl();
        if (!TextUtils.isEmpty(bgThumbnailUrl)) {
            SuoLueTuEntity d = r.b().d(bgThumbnailUrl);
            if (d != null) {
                if (e.r(d.getSltPath())) {
                    bgThumbnailUrl = d.getSltPath();
                    z = true;
                } else {
                    r.b().a(d);
                }
            } else {
                this.d.remove(bgBean.getBgThumbnailUrl());
            }
            glide.g_.a.e i = glide.g_.a.b.u(this.a).i();
            i.G0(bgThumbnailUrl);
            glide.g_.a.e i2 = i.Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading);
            i2.C0(new a(z, bgBean));
            i2.A0(imageView);
        } else {
            g("Z04" + glide.a(bgBean));
        }
        baseViewHolder.setText(R.id.tv_bottom_name, bgBean.getBgName());
    }

    public final void f(String str, Bitmap bitmap) {
        new b(str, bitmap).start();
    }

    public final void g(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void h(String str) {
        this.b = str;
        notifyItemChanged(this.c);
    }
}
