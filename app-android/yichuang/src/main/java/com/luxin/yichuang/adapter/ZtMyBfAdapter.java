package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.FilePathBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.e;
import glide.w_.a.m.j;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtMyBfAdapter extends BaseRecyclerAdapter<FilePathBean> {
    public boolean a;
    public FilePathBean b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ FilePathBean a;

        public a(FilePathBean filePathBean) {
            this.a = filePathBean;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                Iterator it = ZtMyBfAdapter.this.getData().iterator();
                while (it.hasNext()) {
                    ((FilePathBean) it.next()).setCheck(false);
                }
                this.a.setCheck(z);
                ZtMyBfAdapter.this.b = null;
                if (z) {
                    ZtMyBfAdapter.this.b = this.a;
                }
                ZtMyBfAdapter.this.notifyDataSetChanged();
            }
        }
    }

    public ZtMyBfAdapter(@Nullable List<FilePathBean> list) {
        super(R.layout.item_zt_my_bf, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FilePathBean filePathBean) {
        View view = baseViewHolder.getView(2131365774);
        if (baseViewHolder.getAdapterPosition() == 0) {
            view.setVisibility(0);
        }
        TextView textView = (TextView) baseViewHolder.getView(2131364781);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_file_time_and_size);
        baseViewHolder.getView(R.id.tv_delete).setVisibility(0);
        baseViewHolder.getView(R.id.tv_share).setVisibility(0);
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(2131361977);
        checkBox.setVisibility(8);
        if (this.a) {
            baseViewHolder.getView(R.id.tv_delete).setVisibility(8);
            baseViewHolder.getView(R.id.tv_share).setVisibility(8);
            checkBox.setVisibility(0);
            checkBox.setChecked(filePathBean.isCheck());
            checkBox.setOnCheckedChangeListener(new a(filePathBean));
        }
        String d = j.d(filePathBean.getTime());
        textView2.setText(e.a(filePathBean.getFile().length()) + "   " + d);
        textView.setText(filePathBean.getFilePathName());
    }

    public FilePathBean c() {
        return this.b;
    }

    public void d(boolean z) {
        this.a = z;
    }
}
