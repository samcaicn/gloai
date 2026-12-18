package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddPendantBean;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.d;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.o;
import glide.r_.a.p.d0;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantAdapter extends BaseRecyclerAdapter<AddPendantBean> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a(AddPendantAdapter addPendantAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public AddPendantAdapter(@Nullable List<AddPendantBean> list) {
        super(R.layout.item_add_pendant, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, AddPendantBean addPendantBean) {
        FrameLayout frameLayout;
        TextView textView;
        String str;
        boolean z;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_content);
        TextView textView2 = (TextView) baseViewHolder.getView(2131365057);
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_sel);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_sel_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_yet_add);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_yet_add);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_type);
        String localPath = addPendantBean.getLocalPath();
        textView5.setVisibility(8);
        imageView2.setVisibility(8);
        PendantBean.ListDTO listDTO = addPendantBean.getListDTO();
        if (TextUtils.isEmpty(localPath) && listDTO != null) {
            localPath = listDTO.getCoverUrl();
            String absolutePath = getContext().getExternalFilesDir("pendant").getAbsolutePath();
            String q = c.q(listDTO.getUrl());
            File file = new File(absolutePath + "/" + q);
            if ((!file.exists() || file.length() <= 0) && q.endsWith(".svga")) {
                file = new File((CommonApp.e().getFilesDir().getAbsolutePath() + File.separator + "pendant") + "/" + q);
            }
            if (file.exists() && file.length() > 0) {
                imageView2.setVisibility(0);
                imageView2.setImageResource(R.drawable.icon_downloade_mark);
                if (o.a().d(listDTO.getId()) == null) {
                    PendantNetEntity pendantNetEntity = new PendantNetEntity();
                    pendantNetEntity.setPendantId(listDTO.getId());
                    pendantNetEntity.setPendantName(listDTO.getPendantName());
                    pendantNetEntity.setPendantJson(glide.a(listDTO));
                    o.a().b(pendantNetEntity);
                }
            }
            if (n.c().j(addPendantBean.getListDTO().getId()) != null) {
                imageView2.setImageResource(R.drawable.icon_yet_add);
            }
        }
        imageView3.setVisibility(8);
        if (listDTO != null) {
            imageView3.setVisibility(0);
            imageView3.setImageResource(R.drawable.icon_no_vip_mark);
            textView = textView3;
            if (listDTO.getVip() == 1) {
                imageView3.setImageResource(R.drawable.icon_vip_mark);
            }
            if (b.s()) {
                imageView3.setVisibility(8);
            }
            if (listDTO.getVip() == 5) {
                imageView3.setVisibility(0);
                imageView3.setImageResource(R.drawable.icon_yp_jp);
            }
            if (b.t()) {
                imageView3.setVisibility(8);
            }
            PendantBean.ListDTO listDTO2 = addPendantBean.getListDTO();
            float i = c.i(6.0f);
            float i2 = c.i(4.0f);
            frameLayout = frameLayout2;
            if (listDTO2.getQpType() == 2) {
                textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i2, 0.0f, 0.0f, i).setSolidColor(Color.parseColor("#A358FF")).build());
                textView5.setText("全屏");
                textView5.setVisibility(0);
            } else if (listDTO2.getQlType() == 1) {
                textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i2, 0.0f, 0.0f, i).setSolidColor(Color.parseColor("#2DC73F")).build());
                textView5.setText("抠绿");
                if (listDTO2.getKlType() == 1) {
                    textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i2, 0.0f, 0.0f, i).setSolidColor(Color.parseColor("#349EFD")).build());
                    textView5.setText("抠蓝");
                }
                textView5.setVisibility(0);
            }
            if (listDTO2.isSvga()) {
                textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i2, 0.0f, 0.0f, i).setSolidColor(Color.parseColor("#FD9F34")).build());
                textView5.setText("SVGA");
                textView5.setVisibility(0);
            }
        } else {
            frameLayout = frameLayout2;
            textView = textView3;
            imageView3.setVisibility(8);
            if (addPendantBean.getPendantCustomEntity() != null) {
                float i3 = c.i(6.0f);
                float i4 = c.i(4.0f);
                PendantCustomEntity pendantCustomEntity = addPendantBean.getPendantCustomEntity();
                if (pendantCustomEntity.getIsFullScreen()) {
                    textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i4, 0.0f, 0.0f, i3).setSolidColor(Color.parseColor("#A358FF")).build());
                    textView5.setText("全屏");
                    textView5.setVisibility(0);
                } else if (pendantCustomEntity.getIsPickGreen()) {
                    if (pendantCustomEntity.getKtColorType() == 0) {
                        textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i4, 0.0f, 0.0f, i3).setSolidColor(Color.parseColor("#2DC73F")).build());
                        textView5.setText("抠绿");
                    }
                    if (pendantCustomEntity.getKtColorType() == 1) {
                        textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i4, 0.0f, 0.0f, i3).setSolidColor(Color.parseColor("#349EFD")).build());
                        textView5.setText("抠蓝");
                    }
                    textView5.setVisibility(0);
                }
                if (pendantCustomEntity.isSvga()) {
                    textView5.setBackground(new DrawableCreator.Builder().setCornersRadius(i4, 0.0f, 0.0f, i3).setSolidColor(Color.parseColor("#FD9F34")).build());
                    textView5.setText("SVGA");
                    textView5.setVisibility(0);
                }
            }
        }
        if (!TextUtils.isEmpty(localPath) || addPendantBean.getPendantCustomEntity() == null) {
            str = "";
            z = false;
        } else {
            localPath = addPendantBean.getPendantCustomEntity().getPendantBgPath();
            z = addPendantBean.getPendantCustomEntity().isSvga();
            str = addPendantBean.getPendantCustomEntity().getThumbnailUrl();
        }
        if (!TextUtils.isEmpty(localPath)) {
            if (!z) {
                glide.g_.a.b.u(getContext()).t(localPath).A0(imageView);
            } else if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(R.drawable.icon_svga_cover);
            } else {
                glide.g_.a.b.u(getContext()).t(str).A0(imageView);
            }
        }
        textView2.setText(addPendantBean.getPendantBeanName());
        FrameLayout frameLayout3 = frameLayout;
        frameLayout3.setVisibility(8);
        if (glide.r_.a.n.b.d(addPendantBean)) {
            frameLayout3.setVisibility(0);
            textView.setText(glide.r_.a.n.b.f(addPendantBean));
        }
        textView4.setVisibility(8);
        if ((d.d || d.e) && addPendantBean.getPendantCustomEntity() != null) {
            b(addPendantBean.getPendantCustomEntity(), textView4);
        }
    }

    public final void b(PendantCustomEntity pendantCustomEntity, TextView textView) {
        for (BgBean.RelevancePendantBean relevancePendantBean : glide.r_.a.n.c.i) {
            if (pendantCustomEntity.getId().longValue() == relevancePendantBean.getId()) {
                String str = "已关联到\n第" + d0.a(relevancePendantBean.getTier());
                if (TextUtils.equals("T1", relevancePendantBean.getTier())) {
                    str = "已添加到\n贴纸层";
                }
                textView.setText(str);
                textView.setVisibility(0);
                textView.setOnClickListener(new a(this));
                return;
            }
        }
    }
}
