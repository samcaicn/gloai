package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.luxin.yichuang.view.VideoPlayView2;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.b;
import glide.r_.a.n.c;
import glide.w_.a.m.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundPreviewActivity extends BaseActivity {

    @BindView(R.id.fl_bottom)
    public FrameLayout flBottom;
    public String g;
    public String h;
    public String i;

    @BindView(R.id.rl_root_view)
    public RelativeLayout rlRootView;

    @BindView(R.id.videoPlayView)
    public VideoPlayView2 videoPlayView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ForegroundPreviewActivity.this.videoPlayView.D(this.a);
            ForegroundPreviewActivity foregroundPreviewActivity = ForegroundPreviewActivity.this;
            foregroundPreviewActivity.videoPlayView.setLlBtnBottomMargin(foregroundPreviewActivity.flBottom.getHeight());
        }
    }

    public static void F(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, (Class<?>) ForegroundPreviewActivity.class);
        intent.putExtra("downloadUrl", str);
        intent.putExtra("savePath", str2);
        intent.putExtra("fileName", str3);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_foreground_preview;
    }

    @OnClick({R.id.tv_use, R.id.rl_root_view})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363886) {
            if (this.e.getVisibility() != 8) {
                this.e.setVisibility(8);
                this.videoPlayView.setLlBtnHideOrShow(8);
                return;
            } else {
                this.e.setVisibility(0);
                if (this.videoPlayView.t()) {
                    this.videoPlayView.setLlBtnHideOrShow(0);
                    return;
                }
                return;
            }
        }
        if (id != 2131365574) {
            return;
        }
        AddBgBean g = c.g(this.g);
        if (g == null) {
            g = c.g(this.h);
        }
        if (g == null) {
            AddBgBean addBgBean = new AddBgBean();
            addBgBean.setAddBgOrQgLocalPath(this.h);
            addBgBean.setBgOrQgName(this.i);
            addBgBean.setAddBgOrQgDownloadPath(this.g);
            if (c.a(addBgBean)) {
                q.a.a.c.c().l(new b());
                finish();
            }
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        this.flBottom.setVisibility(8);
        this.rlRootView.performClick();
        this.videoPlayView.v();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("前景预览");
        this.e.setIvBg(2131099961);
        if (c.b == -1) {
            return;
        }
        String bgPath = c.d.get(c.b).getBgPath();
        if (e.v(bgPath)) {
            m().postDelayed(new a(bgPath), 160L);
        } else {
            this.videoPlayView.setCoverPath(bgPath);
        }
        this.videoPlayView.p(this.h, this.i);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("downloadUrl");
        this.h = intent.getStringExtra("savePath");
        this.i = intent.getStringExtra("fileName");
    }
}
