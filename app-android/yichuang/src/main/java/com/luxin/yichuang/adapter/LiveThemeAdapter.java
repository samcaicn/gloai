package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.r_.a.d.i0;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeAdapter extends BaseRecyclerAdapter<LiveThemeBean> {
    public int a;
    public int b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ TextView a;

        public a(LiveThemeAdapter liveThemeAdapter, TextView textView) {
            this.a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                i0 i0Var = new i0();
                i0Var.h(s.i().m().get(0));
                c.c().l(i0Var);
            }
        }
    }

    public LiveThemeAdapter(int i, @Nullable List<LiveThemeBean> list) {
        super(i, list);
        this.b = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveThemeBean liveThemeBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_theme_scene_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_scene_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_mark);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_bg_list);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg0);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg1);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg2);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg3);
        imageView3.setVisibility(4);
        imageView4.setVisibility(4);
        imageView5.setVisibility(4);
        imageView6.setVisibility(4);
        try {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
            ((TextView) baseViewHolder.getView(R.id.tv_bg_num)).setText(liveThemeBean.getList().size() + "个场景");
            if (liveThemeBean.getList().size() > 1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(imageView3);
                arrayList.add(imageView4);
                arrayList.add(imageView5);
                arrayList.add(imageView6);
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i < liveThemeBean.getList().size()) {
                        e i2 = b.u(CommonApp.e()).i();
                        i2.G0(liveThemeBean.getList().get(i).getPicUrl());
                        i2.Z(2131099688).i(2131232369).A0((ImageView) arrayList.get(i));
                        ((ImageView) arrayList.get(i)).setVisibility(0);
                    }
                }
                linearLayout.setVisibility(0);
            } else {
                String picUrl = liveThemeBean.getList().size() == 1 ? liveThemeBean.getList().get(0).getPicUrl() : "";
                if (TextUtils.isEmpty(picUrl)) {
                    picUrl = liveThemeBean.getPicUrl();
                }
                b.u(CommonApp.e()).t(picUrl).Z(2131232369).i(2131232369).A0(imageView);
                imageView.setVisibility(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        imageView2.setVisibility(0);
        int vip = liveThemeBean.getVip();
        if (vip == 1) {
            imageView2.setImageResource(R.drawable.icon_vip_mark);
        } else if (vip == 2) {
            imageView2.setImageResource(R.drawable.icon_ty_vip_tag);
        } else if (vip == 3) {
            imageView2.setImageResource(R.drawable.icon_th_vip_tag);
        } else if (vip == 4) {
            imageView2.setImageResource(R.drawable.icon_tg_vip_tag);
        } else if (vip == 5) {
            imageView2.setImageResource(R.drawable.icon_yp_jp);
        } else if (vip == 6) {
            imageView2.setImageResource(R.drawable.icon_pt_vip_tag);
        } else {
            imageView2.setImageResource(R.drawable.icon_no_vip_mark);
        }
        if (glide.w_.a.b.b.s()) {
            if (vip != 5) {
                imageView2.setVisibility(8);
            } else if (glide.w_.a.b.b.t()) {
                imageView2.setVisibility(8);
            }
        }
        int i3 = this.a;
        if (i3 == 1) {
            imageView2.setVisibility(0);
            imageView2.setImageResource(R.drawable.icon_yp_jp);
        } else if (i3 == 2) {
            imageView2.setVisibility(0);
            imageView2.setImageResource(R.drawable.icon_vip_mark);
        }
        textView.setText(liveThemeBean.getName());
        imageView2.setVisibility(0);
        if (this.b == 2131558780) {
            ((TextView) baseViewHolder.getView(R.id.tv_order_num)).setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        }
        int i4 = this.b;
        if (i4 == 2131558780 || i4 == 2131558783 || i4 == 2131558777) {
            ((ImageView) baseViewHolder.getView(R.id.iv_mark2)).setVisibility(8);
            if (liveThemeBean.getAuth() == 1) {
                imageView2.setImageResource(R.drawable.icon_yp_ty);
            } else if (liveThemeBean.getAuth() == 3) {
                imageView2.setImageResource(R.drawable.icon_yp_gj);
            } else if (liveThemeBean.getAuth() == 2) {
                imageView2.setImageResource(R.drawable.icon_pt_vip_tag);
            } else if (liveThemeBean.getAuth() == 5) {
                imageView2.setImageResource(R.drawable.icon_yp_jp);
            }
            int i5 = this.b;
            if (i5 == 2131558783 || i5 == 2131558777) {
                ImageView imageView7 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
                imageView7.setVisibility(8);
                if (liveThemeBean.getAuth() == 1 && liveThemeBean.getId() > 100000 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                    imageView7.setVisibility(0);
                }
            }
            if (this.b == 2131558780) {
                ImageView imageView8 = (ImageView) baseViewHolder.getView(R.id.iv_hide_show);
                if (liveThemeBean.getStatus() == 0) {
                    imageView8.setImageResource(R.drawable.icon_yp_show);
                } else if (liveThemeBean.getStatus() == 1) {
                    imageView8.setImageResource(R.drawable.icon_yp_hide);
                }
            }
        }
        if (this.b != 2131558780) {
            TemplateEntity C = s.i().C(liveThemeBean.getName(), liveThemeBean.getId());
            boolean z = C != null;
            boolean t = glide.r_.a.n.c.t(liveThemeBean);
            TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_yet_download);
            textView2.setVisibility(8);
            if (t) {
                textView2.setVisibility(0);
                if (z) {
                    textView2.setText("已添加");
                } else {
                    textView2.setText("已下载");
                }
            }
            TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_download);
            textView3.setVisibility(0);
            if (t) {
                textView3.setVisibility(8);
            }
            if (C != null && !t) {
                glide.w_.a.m.a.b("ddd", "isAdd && !isDownload 删除数据");
                if (C.getTemplateIsSel()) {
                    if (s.i().e() > 0) {
                        TemplateEntity templateEntity = s.i().m().get(0);
                        templateEntity.setTemplateIsSel(true);
                        s.i().H(templateEntity);
                    } else {
                        new glide.r_.a.n.a().a(true);
                    }
                }
            }
            if (C == null || !C.getTemplateIsSel() || t) {
                return;
            }
            textView.postDelayed(new a(this, textView), 300L);
        }
    }

    public void b(int i) {
        this.a = i;
    }
}
