package com.luxin.yichuang.adapter;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.FilePathBean;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import glide.g_.a.b;
import glide.w_.a.m.e;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RecordWorksAdapter extends BaseRecyclerAdapter<FilePathBean> {
    public boolean a;
    public String b;

    public RecordWorksAdapter(@Nullable List<FilePathBean> list) {
        super(R.layout.item_record_works, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FilePathBean filePathBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder.getView(2131364781);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_file_time_and_size);
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(2131361977);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_more);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_work_type);
        b.u(getContext()).q(filePathBean.getFile()).A0(appCompatImageView);
        checkBox.setVisibility(8);
        imageView.setVisibility(8);
        baseViewHolder.getView(R.id.tv_share).setVisibility(8);
        if (this.a) {
            checkBox.setVisibility(0);
            checkBox.setChecked(filePathBean.isCheck());
        } else {
            imageView.setVisibility(0);
            baseViewHolder.getView(R.id.tv_share).setVisibility(0);
        }
        textView2.setText(j.d(filePathBean.getTime()));
        String filePathName = filePathBean.getFilePathName();
        if (TextUtils.isEmpty(this.b)) {
            textView.setText(filePathName);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(filePathName);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getContext().getResources().getColor(2131099814));
            if (TextUtils.equals(this.b, filePathName)) {
                spannableStringBuilder.setSpan(foregroundColorSpan, 0, this.b.length(), 33);
            } else {
                String[] split = filePathName.split(this.b);
                spannableStringBuilder.setSpan(foregroundColorSpan, split[0].length(), this.b.length() + split[0].length(), 33);
            }
            textView.setText(spannableStringBuilder);
        }
        if (e.v(filePathBean.getFilePath())) {
            textView3.setText("视频");
        } else {
            textView3.setText("图片");
        }
    }

    public void b(String str) {
        this.b = str;
    }
}
