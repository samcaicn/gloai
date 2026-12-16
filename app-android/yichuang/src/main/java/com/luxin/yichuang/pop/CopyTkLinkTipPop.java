package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ZbReservationBean;
import f.w.a.m.b;
import f.w.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CopyTkLinkTipPop extends BasePopupWindow {
    public String k;
    public String l;
    public String m;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_tk_content)
    public TextView tvTkContent;

    @BindView(R.id.tv_tk_link)
    public TextView tvTkLink;

    @BindView(R.id.tv_tk_time)
    public TextView tvTkTime;

    public CopyTkLinkTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_copy_tk_link_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(String str) {
        this.m = str;
    }

    public void f0(ZbReservationBean zbReservationBean) {
        this.tvTkContent.setText(zbReservationBean.getTitle());
        String str = zbReservationBean.getDate() + " " + zbReservationBean.getTimeStart() + "-" + zbReservationBean.getTimeEnd();
        this.tvTkTime.setText(str);
        this.tvTkLink.setText(zbReservationBean.getTingkeUrl());
        this.l = zbReservationBean.getName() + "邀请你参加学习";
        if (!TextUtils.isEmpty(this.m)) {
            this.l += "-" + this.m;
        }
        this.tvTipTitle.setText(this.l);
        this.k = "您的老师邀请你参加学习\n----------------\n培训内容：\n" + zbReservationBean.getTitle() + "\n\n直播时间：\n" + str + "\n\n听课地址：\n" + zbReservationBean.getTingkeUrl() + "\n----------------\n请您现在点击，上面以http开头的蓝色的听课地址【预约直播】\n\n并根据提示关注 【易创相机app轻创业】 公众号，同时拿出手机设置好闹钟提醒，避免错过！";
    }

    @OnClick({2131364299, 2131362658})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362658) {
            f();
            return;
        }
        if (id != 2131364299) {
            return;
        }
        if (!TextUtils.isEmpty(this.l)) {
            this.k = this.k.replace("您的老师邀请你参加学习", this.l);
        }
        c.d(this.k);
        b.e("复制成功！现在去微信发给自己或家人，在微信上听课更方便哦！");
        f();
    }
}
