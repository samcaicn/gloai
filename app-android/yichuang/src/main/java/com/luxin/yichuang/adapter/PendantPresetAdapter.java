package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.PendantNetEntity;
import com.luxin.yichuang.view.RingProgressBar;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.n.e;
import glide.r_.a.n.g.n;
import glide.r_.a.n.g.o;
import glide.r_.a.p.d0;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantPresetAdapter extends BaseRecyclerAdapter<PendantBean.ListDTO> {
    public int a;
    public boolean b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a(PendantPresetAdapter pendantPresetAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public PendantPresetAdapter(@Nullable List<PendantBean.ListDTO> list) {
        super(R.layout.item_pendant_preset, list);
        this.a = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantBean.ListDTO listDTO) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        RingProgressBar ringProgressBar = (RingProgressBar) baseViewHolder.getView(R.id.ringProgressBar);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_yet_add);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_type);
        TextView textView2 = (TextView) baseViewHolder.getView(2131365057);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_yet_add);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_download);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(2131363684);
        ringProgressBar.setVisibility(8);
        imageView3.setVisibility(8);
        progressBar.setVisibility(8);
        imageView2.setVisibility(8);
        textView.setVisibility(8);
        textView3.setVisibility(8);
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
        } else {
            imageView3.setVisibility(0);
        }
        imageView4.setVisibility(0);
        imageView4.setImageResource(R.drawable.icon_no_vip_mark);
        if (listDTO.getVip() == 1) {
            imageView4.setImageResource(R.drawable.icon_vip_mark);
        }
        if (b.s()) {
            imageView4.setVisibility(8);
        }
        if (listDTO.getVip() == 5) {
            imageView4.setVisibility(0);
            imageView4.setImageResource(R.drawable.icon_yp_jp);
        }
        if (b.t()) {
            imageView4.setVisibility(8);
        }
        imageView4.setVisibility(0);
        c(listDTO);
        if (listDTO.isSel()) {
            imageView2.setVisibility(0);
            imageView2.setImageResource(R.drawable.icon_yet_add);
            if (this.b) {
                b(listDTO, textView3);
            }
        }
        float i = c.i(6.0f);
        float i2 = c.i(4.0f);
        if (listDTO.getQpType() == 2) {
            textView.setBackground(new DrawableCreator.Builder().setCornersRadius(0.0f, i2, i, 0.0f).setSolidColor(Color.parseColor("#A358FF")).build());
            textView.setText("全屏");
            textView.setVisibility(0);
        } else if (listDTO.getQlType() == 1) {
            textView.setBackground(new DrawableCreator.Builder().setCornersRadius(0.0f, i2, i, 0.0f).setSolidColor(Color.parseColor("#2DC73F")).build());
            textView.setText("抠绿");
            if (listDTO.getKlType() == 1) {
                textView.setBackground(new DrawableCreator.Builder().setCornersRadius(0.0f, i2, i, 0.0f).setSolidColor(Color.parseColor("#349EFD")).build());
                textView.setText("抠蓝");
            }
            textView.setVisibility(0);
        }
        if (listDTO.isSvga()) {
            textView.setBackground(new DrawableCreator.Builder().setCornersRadius(0.0f, i2, i, 0.0f).setSolidColor(Color.parseColor("#FD9F34")).build());
            textView.setText("SVGA");
            textView.setVisibility(0);
        }
        textView2.setText(listDTO.getPendantName());
        glide.g_.a.b.u(getContext()).t(listDTO.getCoverUrl()).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            progressBar.setVisibility(0);
            imageView3.setVisibility(8);
        }
    }

    public final void b(PendantBean.ListDTO listDTO, TextView textView) {
        PendantCustomEntity j = n.c().j(listDTO.getId());
        if (j != null) {
            for (BgBean.RelevancePendantBean relevancePendantBean : glide.r_.a.n.c.i) {
                if (j.getId().longValue() == relevancePendantBean.getId()) {
                    textView.setText("已关联到\n第" + d0.a(relevancePendantBean.getTier()));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new a(this));
                    return;
                }
            }
        }
    }

    public final void c(PendantBean.ListDTO listDTO) {
        PendantCustomEntity j = n.c().j(listDTO.getId());
        listDTO.setSel(false);
        if (j != null) {
            listDTO.setSel(true);
        }
    }

    public void d(boolean z) {
        this.b = z;
    }
}
