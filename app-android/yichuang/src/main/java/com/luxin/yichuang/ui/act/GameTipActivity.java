package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.TextView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.GameInfoBean;
import com.six.common.base.BaseActivity;
import glide.r_.a.g.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GameTipActivity extends BaseActivity {
    public int g;

    @BindView(2131365523)
    public TextView tv_tip;

    public static void F(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) GameTipActivity.class);
        intent.putExtra("selGameType", i);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_game_tip;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("玩法说明");
        if (b.b.size() > 0) {
            int i = this.g;
            if (i == 1 || i == 2) {
                for (GameInfoBean gameInfoBean : b.b) {
                    if (TextUtils.equals("chuanyue", gameInfoBean.getName())) {
                        this.tv_tip.setText(gameInfoBean.getFengxian());
                        return;
                    }
                }
                return;
            }
            if (i == 3) {
                for (GameInfoBean gameInfoBean2 : b.b) {
                    if (TextUtils.equals("ceshihaizishengao", gameInfoBean2.getName())) {
                        this.tv_tip.setText(gameInfoBean2.getFengxian());
                        return;
                    }
                }
                return;
            }
            if (i == 4) {
                for (GameInfoBean gameInfoBean3 : b.b) {
                    if (TextUtils.equals("shoujihaogujia", gameInfoBean3.getName())) {
                        this.tv_tip.setText(gameInfoBean3.getFengxian());
                        return;
                    }
                }
                return;
            }
            if (i == 5) {
                for (GameInfoBean gameInfoBean4 : b.b) {
                    if (TextUtils.equals("diyitongjin", gameInfoBean4.getName())) {
                        this.tv_tip.setText(gameInfoBean4.getFengxian());
                        return;
                    }
                }
                return;
            }
            if (i == 6) {
                for (GameInfoBean gameInfoBean5 : b.b) {
                    if (TextUtils.equals("yanchituixiu", gameInfoBean5.getName())) {
                        this.tv_tip.setText(gameInfoBean5.getFengxian());
                        return;
                    }
                }
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getIntExtra("selGameType", 1);
    }
}
