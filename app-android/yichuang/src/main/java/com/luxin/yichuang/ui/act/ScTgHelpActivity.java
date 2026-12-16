package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView;
import com.six.common.base.BaseActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgHelpActivity extends BaseActivity {

    @BindView(R.id.fl_video_root)
    public FrameLayout flVideoRoot;
    public VideoPlayView g;

    @BindView(R.id.nestedScrollView)
    public NestedScrollView nestedScrollView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements NestedScrollView.OnScrollChangeListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [com.luxin.yichuang.ui.act.ScTgHelpActivity, android.content.Context, com.six.common.base.BaseActivity] */
        public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            if (ScTgHelpActivity.this.g == null && i2 == nestedScrollView.getChildAt(0).getBottom() - nestedScrollView.getHeight()) {
                ScTgHelpActivity scTgHelpActivity = ScTgHelpActivity.this;
                ?? r4 = ScTgHelpActivity.this;
                r4.l();
                scTgHelpActivity.g = new VideoPlayView(r4);
                ScTgHelpActivity scTgHelpActivity2 = ScTgHelpActivity.this;
                scTgHelpActivity2.flVideoRoot.addView(scTgHelpActivity2.g);
                ScTgHelpActivity.this.g.setUiSize();
                ScTgHelpActivity.this.g.setAutoPlay(false);
                ScTgHelpActivity.this.g.t("http://ycxj.kaolamobi.com/yc/course/normal_video.mp4");
                f.w.a.m.a.b("aaat", "滑动到最底部了");
            }
        }
    }

    public static void H(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ScTgHelpActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_sc_tg_help;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("规则说明");
        this.nestedScrollView.setOnScrollChangeListener(new a());
    }
}
