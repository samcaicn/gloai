package com.luxin.yichuang.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.n.e;
import glide.r_.a.n.g.s;
import glide.w_.a.b.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateAdapter extends BaseRecyclerAdapter<TemplateEntity> {
    public final int a;
    public List<Integer> b;
    public int c;
    public final List<LiveThemeBean> d;
    public final List<TgScMainBean> e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TemplateAdapter templateAdapter) {
        }
    }

    public TemplateAdapter(@Nullable List<TemplateEntity> list, int i) {
        super(i, list);
        this.b = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.a = i;
    }

    @RequiresApi(api = 23)
    @SuppressLint({"ResourceType"})
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        View view;
        int i;
        int i2;
        View view2 = baseViewHolder.getView(R.id.card_content);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(2131363080);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg0);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg1);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg2);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg3);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageView2);
        arrayList.add(imageView3);
        arrayList.add(imageView4);
        arrayList.add(imageView5);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        imageView4.setVisibility(4);
        imageView5.setVisibility(4);
        View view3 = baseViewHolder.getView(R.id.ll_bg_list);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.td_sc);
        textView3.setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add);
        frameLayout.setVisibility(8);
        linearLayout.setVisibility(8);
        imageView6.setVisibility(8);
        if (templateEntity.getId() == null) {
            if (this.a == 2131558762) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        if (templateEntity.getServiceId() > 100000 && templateEntity.getZtType() != 1 && !b.v() && !b.g) {
            imageView6.setImageResource(R.drawable.icon_td_sc_ty);
            imageView6.setVisibility(0);
        }
        if (templateEntity.getServiceId() == 99999 && !b.s()) {
            imageView6.setImageResource(R.drawable.icon_dao_ru_ty);
            long currentTimeMillis = System.currentTimeMillis() - templateEntity.getCreateTime();
            if (b.r()) {
                if (((float) currentTimeMillis) / 8.64E7f > b.h * 1.0f) {
                    imageView6.setVisibility(0);
                }
            } else if (!b.v()) {
                imageView6.setVisibility(0);
            } else if (((float) currentTimeMillis) / 8.64E7f > b.i * 1.0f) {
                imageView6.setVisibility(0);
            }
        }
        if (this.a == 2131558762) {
            TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_template_edit);
            TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_order_num);
            TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_enter);
            ImageView imageView7 = (ImageView) baseViewHolder.getView(R.id.iv_zt_share);
            textView4.setVisibility(0);
            textView5.setVisibility(8);
            view = view2;
            textView6.setText("使用");
            imageView7.setVisibility(8);
            if (templateEntity.getId().longValue() == -1) {
                textView4.setVisibility(8);
                textView6.setText("下载");
                this.c = 1;
                i2 = 0;
            } else {
                textView5.setVisibility(0);
                textView5.setText(String.valueOf((baseViewHolder.getAdapterPosition() + 1) - this.c));
                if (this.b.size() > 0 && this.b.size() > baseViewHolder.getAdapterPosition()) {
                    textView5.setText(String.valueOf(this.b.get(baseViewHolder.getAdapterPosition())));
                }
                if (templateEntity.getServiceId() == 0) {
                    imageView7.setVisibility(0);
                } else if (TextUtils.equals(templateEntity.getUserId(), b.i())) {
                    imageView7.setVisibility(0);
                }
                if (templateEntity.getServiceId() == 0) {
                    textView3.setText("自定义场景组");
                } else if (templateEntity.getServiceId() == 99999) {
                    textView3.setText("导入的场景组");
                    if (TextUtils.equals(templateEntity.getUserId(), b.i())) {
                        textView3.setText("导入本人的场景组");
                    }
                } else if (templateEntity.getServiceId() <= 100000) {
                    textView3.setText("官方素材");
                } else if (templateEntity.getZtType() == 1) {
                    textView3.setText("投稿素材");
                    Iterator<LiveThemeBean> it = this.d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().getId() == templateEntity.getServiceId()) {
                                textView3.setText("本人-团队素材");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    Iterator<TgScMainBean> it2 = this.e.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next().getId() == templateEntity.getServiceId()) {
                                textView3.setText("本人-投稿素材");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    textView3.setText("团队素材");
                    Iterator<LiveThemeBean> it3 = this.d.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (it3.next().getId() == templateEntity.getServiceId()) {
                                textView3.setText("本人-团队素材");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    Iterator<TgScMainBean> it4 = this.e.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (it4.next().getId() == templateEntity.getServiceId()) {
                            textView3.setText("本人-投稿素材");
                            if (templateEntity.getZtType() != 1) {
                                templateEntity.setZtType(1);
                                s.i().H(templateEntity);
                            }
                        }
                    }
                }
                i2 = 0;
                textView3.setVisibility(0);
            }
            linearLayout.setVisibility(i2);
        } else {
            view = view2;
        }
        List list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setText(list.size() + "个场景");
        if (this.a == 2131558761) {
            baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel_un);
            baseViewHolder.getView(R.id.tv_order).setBackgroundResource(R.drawable.bg_zt_bg_order_sel_un);
            baseViewHolder.getView(R.id.tv_sel).setVisibility(8);
            baseViewHolder.getView(R.id.tv_is_loop).setVisibility(8);
            if (templateEntity.getTemplateIsSel()) {
                baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel);
                baseViewHolder.getView(R.id.tv_order).setBackgroundResource(R.drawable.bg_zt_bg_order_sel);
                baseViewHolder.getView(R.id.tv_sel).setVisibility(0);
            }
            ((TextView) baseViewHolder.getView(R.id.tv_order)).setText((baseViewHolder.getAdapterPosition() + 1) + "");
            if (templateEntity.getTemplateCarouselSwitch()) {
                baseViewHolder.getView(R.id.tv_is_loop).setVisibility(0);
            }
        }
        e i3 = new e().Z(2131099688).i(2131232369);
        if (list.size() <= 1) {
            view3.setVisibility(8);
            if (list.size() > 0) {
                i = 0;
                view.setVisibility(0);
                glide.g_.a.b.u(getContext()).t(((BgBean) list.get(0)).getBgPath()).q0(i3).A0(imageView);
            } else {
                i = 0;
                view.setVisibility(8);
            }
            imageView.setVisibility(i);
            return;
        }
        view3.setVisibility(0);
        imageView.setVisibility(8);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            try {
                if (i4 < list.size()) {
                    glide.g_.a.b.u(getContext()).t(((BgBean) list.get(i4)).getBgPath()).q0(i3).A0((ImageView) arrayList.get(i4));
                    ((ImageView) arrayList.get(i4)).setVisibility(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void b(List<TgScMainBean> list) {
        this.e.clear();
        this.e.addAll(list);
    }

    public void c(List<LiveThemeBean> list) {
        this.d.clear();
        this.d.addAll(list);
    }

    public void d(List<Integer> list) {
        this.b.clear();
        this.b.addAll(list);
    }
}
