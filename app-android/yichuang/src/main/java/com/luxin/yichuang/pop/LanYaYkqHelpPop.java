package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.MyVideoView;
import glide.w_.a.m.a;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LanYaYkqHelpPop extends BasePopupWindow {

    @BindView(R.id.iv_and_icon)
    public ImageView ivAndIcon;

    @BindView(R.id.iv_ios_icon)
    public ImageView ivIosIcon;
    public String k;

    @BindView(R.id.ll_and)
    public LinearLayout llAnd;

    @BindView(R.id.ll_ios)
    public LinearLayout llIos;

    @BindView(R.id.myVideoView_and)
    public MyVideoView myVideoViewAnd;

    @BindView(R.id.myVideoView_ios)
    public MyVideoView myVideoViewIos;

    @BindView(R.id.tv_and_text)
    public TextView tvAndText;

    @BindView(R.id.tv_ios_text)
    public TextView tvIosText;

    public LanYaYkqHelpPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        l().setFocusable(false);
        this.myVideoViewAnd.setLooping(true);
        this.myVideoViewAnd.setVideoPath("http://sucai.ycxj.top/upload/1502/1751876409110.mp4");
        a.b("aaxx", "myVideoViewAnd.setVideoPath");
        this.myVideoViewIos.setLooping(true);
        this.myVideoViewIos.setVisibility(8);
    }

    public View b() {
        View e = e(R.layout.pop_lan_ya_ykq_help);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.tv_close_pop, R.id.ll_and, R.id.ll_ios})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131362961) {
            this.myVideoViewAnd.z();
            this.myVideoViewAnd.t();
            this.myVideoViewAnd.setVisibility(0);
            this.myVideoViewIos.x();
            this.myVideoViewIos.setVisibility(8);
            this.llAnd.setBackgroundResource(R.drawable.shape_349efd_r20);
            this.llIos.setBackgroundResource(0);
            this.ivAndIcon.setImageResource(R.drawable.icon_ly_ykq_and_sel);
            this.ivIosIcon.setImageResource(R.drawable.icon_ly_ykq_ios_sel_un);
            this.tvAndText.setTextColor(c.p(2131099969));
            this.tvIosText.setTextColor(Color.parseColor("#272636"));
            return;
        }
        if (id != 2131363177) {
            if (id != 2131364622) {
                return;
            }
            f();
            return;
        }
        this.myVideoViewAnd.x();
        if (TextUtils.isEmpty(this.k)) {
            this.k = "http://sucai.ycxj.top/upload/1502/1751876462635.mp4";
            this.myVideoViewIos.setVideoPath("http://sucai.ycxj.top/upload/1502/1751876462635.mp4");
            this.myVideoViewIos.v();
        } else {
            this.myVideoViewIos.z();
            this.myVideoViewIos.t();
        }
        this.myVideoViewAnd.setVisibility(8);
        this.myVideoViewIos.setVisibility(0);
        this.llAnd.setBackgroundResource(0);
        this.llIos.setBackgroundResource(R.drawable.shape_349efd_r20);
        this.ivAndIcon.setImageResource(R.drawable.icon_ly_ykq_and_sel_un);
        this.ivIosIcon.setImageResource(R.drawable.icon_ly_ykq_ios_sel);
        this.tvAndText.setTextColor(Color.parseColor("#272636"));
        this.tvIosText.setTextColor(c.p(2131099969));
    }
}
