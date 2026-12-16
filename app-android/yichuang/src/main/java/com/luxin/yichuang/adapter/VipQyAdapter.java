package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.VipQyBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipQyAdapter extends BaseRecyclerAdapter<VipQyBean> {
    public List<VipQyBean> a;
    public boolean b;
    public boolean c;

    public VipQyAdapter(@Nullable List<VipQyBean> list) {
        super(R.layout.item_vip_qy, list);
        this.a = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("自动换场景", Integer.valueOf(R.drawable.icon_vip_qy_11zd_hcj));
        linkedHashMap.put("人像替身", Integer.valueOf(R.drawable.icon_rx_ts_vip_qx));
        linkedHashMap.put("多机位", Integer.valueOf(R.drawable.icon_vip_qy_14djw));
        linkedHashMap.put("虚实对比", Integer.valueOf(R.drawable.icon_vip_qy_15db_ms));
        linkedHashMap.put("场景运镜", Integer.valueOf(R.drawable.icon_vip_qy_16yj));
        linkedHashMap.put("场景提词", Integer.valueOf(R.drawable.icon_vip_qy_17cj_tc));
        linkedHashMap.put("素材分享", Integer.valueOf(R.drawable.icon_vip_qy_cjz_fx));
        linkedHashMap.put("团队素材", Integer.valueOf(R.drawable.icon_vip_qy_18td_sc));
        linkedHashMap.put("氛围音效", Integer.valueOf(R.drawable.icon_vip_qy_21yx));
        linkedHashMap.put("音乐歌词", Integer.valueOf(R.drawable.icon_vip_qy_22yy));
        linkedHashMap.put("专属客服", Integer.valueOf(R.drawable.icon_vip_qy_06kf));
        linkedHashMap.put("飞行轨迹", Integer.valueOf(R.drawable.icon_vip_qy_07gj));
        linkedHashMap.put("素材投稿", Integer.valueOf(R.drawable.icon_vip_qy_sctg));
        linkedHashMap.put("复制场景组", Integer.valueOf(R.drawable.icon_vip_qy_fz_cjz));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            VipQyBean vipQyBean = new VipQyBean();
            vipQyBean.setVipQyName((String) entry.getKey());
            vipQyBean.setVipQyIcon(((Integer) entry.getValue()).intValue());
            this.a.add(vipQyBean);
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipQyBean vipQyBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_vip_qy_icon);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_qy_no);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_pt_vip_no_qy);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_vip_qy_name);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView.setImageResource(vipQyBean.getVipQyIcon());
        textView.setText(vipQyBean.getVipQyName());
        if (this.b) {
            if (this.a.contains(vipQyBean)) {
                imageView2.setVisibility(0);
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        if (this.c) {
            if (TextUtils.equals(vipQyBean.getVipQyName(), "素材分享")) {
                imageView2.setVisibility(0);
                imageView3.setVisibility(0);
            }
            if (TextUtils.equals(vipQyBean.getVipQyName(), "素材投稿")) {
                imageView2.setVisibility(0);
                imageView3.setVisibility(0);
            }
        }
    }

    public void b(boolean z) {
        this.b = z;
        notifyDataSetChanged();
    }

    public void c(boolean z) {
        this.c = z;
        notifyDataSetChanged();
    }
}
