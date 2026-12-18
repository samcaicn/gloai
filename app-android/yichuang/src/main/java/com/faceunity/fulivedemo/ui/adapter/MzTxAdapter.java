package com.faceunity.fulivedemo.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.faceunitytest.R;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.six.meishelibrary.ui.view.RingProgressBar2;
import glide.w_.a.m.e;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MzTxAdapter extends com.six.common.base.BaseRecyclerAdapter<MzTxBean> {
    private int downloadPosition;
    private boolean isTx;
    private RingProgressBar2 ringProgressBar2;
    private String selMzTxName;

    public MzTxAdapter(@Nullable List<MzTxBean> list) {
        super(R.layout.layout_beauty_control_recycler, list);
        this.downloadPosition = -1;
    }

    public int getDownloadPosition() {
        return this.downloadPosition;
    }

    public String getSelMzTxName() {
        return this.selMzTxName;
    }

    public void setDownloadPosition(int i) {
        this.downloadPosition = i;
        notifyDataSetChanged();
    }

    public void setDownloadPosition2(int i) {
        this.downloadPosition = i;
    }

    public void setRingProgress(int i) {
        RingProgressBar2 ringProgressBar2 = this.ringProgressBar2;
        if (ringProgressBar2 != null) {
            ringProgressBar2.setProgress(i);
        }
    }

    public void setSelMzTxName(String str) {
        this.selMzTxName = str;
        notifyDataSetChanged();
    }

    public void setTx(boolean z) {
        this.isTx = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void convert(BaseViewHolder baseViewHolder, MzTxBean mzTxBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.control_recycler_img);
        View view = baseViewHolder.getView(R.id.view_frame);
        TextView textView = (TextView) baseViewHolder.getView(R.id.control_recycler_text);
        RingProgressBar2 view2 = baseViewHolder.getView(R.id.ringProgressBar2);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_no_down);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView.setImageResource(mzTxBean.getIconId());
        textView.setText(mzTxBean.getName());
        textView.setSelected(false);
        view.setVisibility(8);
        view2.setVisibility(8);
        imageView2.setVisibility(8);
        if (TextUtils.equals(this.selMzTxName, mzTxBean.getName())) {
            view.setVisibility(0);
            textView.setSelected(true);
        }
        if (TextUtils.equals("无", mzTxBean.getName()) && TextUtils.isEmpty(this.selMzTxName)) {
            view.setVisibility(0);
            textView.setSelected(true);
        }
        if (!TextUtils.isEmpty(mzTxBean.getDownUrl())) {
            StringBuilder sb = new StringBuilder();
            sb.append(getContext().getExternalFilesDir("ms").getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("avt");
            String sb2 = sb.toString();
            String[] split = mzTxBean.getDownUrl().split("/");
            if (!e.r(sb2 + str + split[split.length - 1])) {
                imageView2.setVisibility(0);
            }
        }
        if (!TextUtils.isEmpty(mzTxBean.getDownUrl())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(getContext().getExternalFilesDir("ms").getAbsolutePath());
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append("avt");
            String sb4 = sb3.toString();
            String[] split2 = mzTxBean.getDownUrl().split("/");
            if (!e.r(sb4 + str2 + split2[split2.length - 1])) {
                imageView2.setVisibility(0);
            }
        }
        if (this.downloadPosition == baseViewHolder.getAdapterPosition()) {
            view2.setVisibility(0);
            this.ringProgressBar2 = view2;
            imageView2.setVisibility(8);
        }
        if (this.isTx) {
            if (TextUtils.equals("花环", mzTxBean.getName())) {
                imageView3.setVisibility(8);
            } else {
                imageView3.setVisibility(0);
                if ("眼镜1_鳌拜_大发辫".contains(mzTxBean.getName())) {
                    imageView3.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                } else {
                    imageView3.setImageResource(R.drawable.icon_vip_mark_zb);
                }
            }
        } else {
            imageView3.setVisibility(8);
            if (!"暗黑眉毛_暗黑睫毛_暗黑眼影_暗黑眼线_烟熏腮红_暗黑口红".contains(mzTxBean.getName())) {
                imageView3.setVisibility(0);
                imageView3.setImageResource(R.drawable.icon_vip_mark_zb);
            }
        }
        if (TextUtils.equals("无", mzTxBean.getName())) {
            imageView3.setVisibility(8);
        }
    }
}
