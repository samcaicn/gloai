package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.j.k.h;
import glide.w_.a.m.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzFcAdapter extends BaseRecyclerAdapter<TdzInfoBean.FilesDTO> {
    public boolean a;
    public int b;
    public ProgressBar c;
    public TextView d;

    public TdzFcAdapter(@Nullable List<TdzInfoBean.FilesDTO> list) {
        super(R.layout.item_tdz_fc, list);
        this.b = -1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdzInfoBean.FilesDTO filesDTO) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_video_type);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_up_fc);
        TextView textView = (TextView) baseViewHolder.getView(2131365215);
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(2131363684);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_no_show);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_del_up);
        String url = filesDTO.getUrl();
        if (!TextUtils.isEmpty(filesDTO.getUrl())) {
            if (e.v(url)) {
                glide.g_.a.e i = b.u(getContext()).i();
                i.G0(url);
                i.q0(new glide.g_.a.n.e().l(0L).g(h.c).Y(400, 400).Z(2131232369).i(2131232369)).a0(Priority.LOW).A0(imageView);
            } else {
                b.u(getContext()).t(filesDTO.getUrl()).Z(2131232369).i(2131232369).A0(imageView);
            }
        }
        imageView2.setVisibility(8);
        if (filesDTO.getType() == 2) {
            imageView2.setVisibility(0);
        }
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(8);
        imageView3.setVisibility(4);
        if (this.a) {
            if (this.b == baseViewHolder.getAdapterPosition()) {
                linearLayout.setVisibility(0);
                textView.setText("上传中0%");
                this.c = progressBar;
                this.d = textView;
            }
            if (!TextUtils.isEmpty(filesDTO.getReason())) {
                linearLayout2.setVisibility(0);
            }
            if (filesDTO.getBianpaiAuthId() != 0) {
                imageView3.setVisibility(0);
            }
        }
    }

    public void b(boolean z) {
        this.a = z;
    }

    public void c(int i) {
        ProgressBar progressBar = this.c;
        if (progressBar != null) {
            progressBar.setProgress(i);
            TextView textView = this.d;
            if (textView != null) {
                textView.setText("上传中" + i + "%");
            }
        }
    }

    public void setDownloadPosition(int i) {
        this.b = i;
    }
}
