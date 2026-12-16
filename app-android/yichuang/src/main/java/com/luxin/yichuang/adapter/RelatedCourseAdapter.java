package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.CourseStudyBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RelatedCourseAdapter extends BaseRecyclerAdapter<CourseStudyBean.CourseBean> {
    public RelatedCourseAdapter(@Nullable List<CourseStudyBean.CourseBean> list) {
        super(R.layout.item_related_course, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, CourseStudyBean.CourseBean courseBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        textView.setText(courseBean.getTitle());
        textView.getPaint().setFlags(8);
    }
}
