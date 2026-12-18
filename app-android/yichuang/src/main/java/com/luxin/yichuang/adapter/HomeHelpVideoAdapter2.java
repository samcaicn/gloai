package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.luxin.yichuang.ui.act.MainActivity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import java.util.List;
import java.util.Random;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeHelpVideoAdapter2 extends BaseRecyclerAdapter<HomeVideoBean> {
    public HomeHelpVideoAdapter2(@Nullable List<HomeVideoBean> list) {
        super(R.layout.item_home_video2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, HomeVideoBean homeVideoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_home_video_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_look_cunt);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_video_title);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_video_type);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_gif);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_logo);
        int type = homeVideoBean.getType();
        if (type == 1) {
            textView3.setText("易创老师");
        } else if (type == 2) {
            textView3.setText("易创团队");
        } else if (type != 3) {
            textView3.setText("");
            if (!TextUtils.isEmpty(MainActivity.Y)) {
                textView3.setText(MainActivity.Y);
            }
        } else {
            textView3.setText("易创官方");
        }
        if (TextUtils.isEmpty(MainActivity.X)) {
            imageView3.setImageResource(R.drawable.icon_app_log);
        } else {
            e i = b.u(getContext()).i().Z(R.drawable.icon_app_log).i(R.drawable.icon_app_log);
            i.G0(MainActivity.X);
            i.A0(imageView3);
        }
        textView2.setText(homeVideoBean.getTitle());
        textView.setText((new Random().nextInt(500) + 1000) + "人观看");
        String cover1 = homeVideoBean.getCover1();
        if (TextUtils.isEmpty(cover1)) {
            cover1 = homeVideoBean.getCover();
        }
        b.u(getContext()).t(cover1).i(2131232369).Z(2131232369).A0(imageView);
        b.u(getContext()).k().E0(Integer.valueOf(R.drawable.icon_look_zb_cunt)).A0(imageView2);
    }
}
