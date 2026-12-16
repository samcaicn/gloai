package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbPlatformAdapter extends BaseRecyclerAdapter<String> {
    public String a;

    public ZbPlatformAdapter(@Nullable List<String> list) {
        super(R.layout.item_zb_platform, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_root_view);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_platform_icon);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_platform_name);
        linearLayout.setBackgroundResource(R.drawable.shape_zb_platform_sel_un);
        if (TextUtils.equals(this.a, str)) {
            linearLayout.setBackgroundResource(R.drawable.shape_zb_platform_sel);
        }
        textView.setText(str);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 666656:
                if (str.equals("其他")) {
                    c = 0;
                    break;
                }
                break;
            case 786368:
                if (str.equals("快手")) {
                    c = 1;
                    break;
                }
                break;
            case 821277:
                if (str.equals("抖音")) {
                    c = 2;
                    break;
                }
                break;
            case 23672915:
                if (str.equals("小红书")) {
                    c = 3;
                    break;
                }
                break;
            case 35126732:
                if (str.equals("视频号")) {
                    c = 4;
                    break;
                }
                break;
            case 861231038:
                if (str.equals("淘宝直播")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                imageView.setImageResource(R.drawable.icon_zb_more);
                return;
            case 1:
                imageView.setImageResource(R.drawable.icon_zb_ks);
                return;
            case 2:
                imageView.setImageResource(R.drawable.icon_zb_dy);
                return;
            case 3:
                imageView.setImageResource(R.drawable.icon_zb_xhs);
                return;
            case 4:
                imageView.setImageResource(R.drawable.icon_zb_sph);
                return;
            case 5:
                imageView.setImageResource(R.drawable.icon_zb_tb);
                return;
            default:
                return;
        }
    }

    public void b(String str) {
        this.a = str;
    }
}
