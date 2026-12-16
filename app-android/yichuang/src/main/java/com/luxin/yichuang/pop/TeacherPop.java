package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TeacherPop extends BasePopupWindow {

    @BindView(R.id.fl_ls_img)
    public FrameLayout flLsImg;

    @BindView(R.id.iv_ls_img)
    public ImageView ivLsImg;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.ll_ls_wxq)
    public LinearLayout llLsWxq;

    @BindView(R.id.tv_content)
    public TextView tvContent;

    public View b() {
        View e = e(R.layout.pop_teacher);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.iv_add_ls, R.id.iv_no_tip, R.id.tv_save_qr_code, R.id.iv_no_tip2, 2131362404})
    public void onClick(View view) {
    }
}
