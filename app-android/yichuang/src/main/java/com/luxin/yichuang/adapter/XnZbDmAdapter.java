package com.luxin.yichuang.adapter;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.XnZbInfoBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.q.s;
import glide.w_.a.m.a;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class XnZbDmAdapter extends BaseRecyclerAdapter<XnZbInfoBean> {
    public XnZbDmAdapter(@Nullable List<XnZbInfoBean> list) {
        super(R.layout.item_xn_zb_dm, list);
    }

    public final void a(String str, TextView textView) {
        SpannableString spannableString = new SpannableString(str);
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.icon_xn_zb_zj_tag);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        spannableString.setSpan(new s(drawable), 0, 1, 33);
        textView.setText(spannableString);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, XnZbInfoBean xnZbInfoBean) {
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_zb_hy_info);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hy_msg);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_hy_tag_name);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_reply_msg);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_buy_msg);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_more_msg);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_more_msg);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_wx_share);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dz);
        frameLayout.setVisibility(8);
        textView3.setVisibility(8);
        textView4.setVisibility(8);
        linearLayout.setVisibility(8);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        String userName = xnZbInfoBean.getUserName();
        textView5.setTextColor(c.p(2131099969));
        switch (xnZbInfoBean.getInfoType()) {
            case 0:
                frameLayout.setVisibility(0);
                textView.setText(xnZbInfoBean.getMsgInfo());
                textView2.setText("欢迎大家");
                return;
            case 1:
            case 2:
            case 3:
            case 4:
                linearLayout.setVisibility(0);
                if (xnZbInfoBean.getInfoType() == 1) {
                    textView5.setText(userName + "来了");
                    return;
                }
                if (xnZbInfoBean.getInfoType() == 2) {
                    String str = userName + "给老师点了一个赞";
                    textView5.setTextColor(c.p(2131099832));
                    textView5.setText(str);
                    if (xnZbInfoBean.isMe()) {
                        c(str, userName, 2131099811, textView5);
                    } else {
                        c(str, userName, 2131099969, textView5);
                    }
                    imageView2.setVisibility(0);
                    return;
                }
                if (xnZbInfoBean.getInfoType() == 3) {
                    textView5.setText(userName + "分享了直播间");
                    imageView.setVisibility(0);
                    return;
                }
                if (xnZbInfoBean.getInfoType() == 4) {
                    String str2 = userName + xnZbInfoBean.getMsgInfo();
                    if (xnZbInfoBean.isMe()) {
                        c(str2, userName, 2131099811, textView5);
                        return;
                    } else {
                        textView5.setText(str2);
                        return;
                    }
                }
                return;
            case 5:
                textView3.setVisibility(0);
                a("x " + xnZbInfoBean.getMsgInfo(), textView3);
                return;
            case 6:
                textView4.setVisibility(0);
                textView4.setText(xnZbInfoBean.getUserName2() + " 下单了 " + xnZbInfoBean.getVipInfo());
                return;
            default:
                return;
        }
    }

    public final void c(String str, String str2, int i, TextView textView) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            textView.setText("");
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(str2);
        if (indexOf != -1) {
            spannableString.setSpan(new ForegroundColorSpan(c.p(i)), indexOf, str2.length() + indexOf, 17);
            textView.setText(spannableString);
            return;
        }
        a.b("aaat", "content:" + str);
        a.b("aaat", "changeStr:" + str2);
    }
}
