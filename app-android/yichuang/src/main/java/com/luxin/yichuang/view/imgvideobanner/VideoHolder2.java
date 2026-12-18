package com.luxin.yichuang.view.imgvideobanner;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView2;
import com.luxin.yichuang.view.imgvideobanner.MyVideoView;
import com.luxin.yichuang.zb.ZbSettingConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VideoHolder2 extends BaseViewHolder {
    public LinearLayout a;
    public final MyImgVideoBannerView2.g b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements MyVideoView.e {
        public final /* synthetic */ glide.r_.a.q.u.a a;

        public a(glide.r_.a.q.u.a aVar) {
            this.a = aVar;
        }

        @Override // com.luxin.yichuang.view.imgvideobanner.MyVideoView.e
        public void a() {
            if (VideoHolder2.this.b != null) {
                this.a.f(true);
            }
        }
    }

    public VideoHolder2(@NonNull View view, int i, MyImgVideoBannerView2.g gVar, Context context) {
        super(view, i);
        this.b = gVar;
        this.a = (LinearLayout) view.findViewById(R.id.ll_root_view);
    }

    public void e(glide.r_.a.q.u.a aVar, ZbSettingConfig zbSettingConfig) {
        aVar.f(false);
        String str = aVar.b;
        if (str.contains("http")) {
            str = MyApp.r().j(aVar.b);
        }
        MyVideoView myVideoView = new MyVideoView(this.a.getContext(), zbSettingConfig);
        myVideoView.onDetachedFromWindow();
        myVideoView.setPath(str);
        myVideoView.setPlayCompleteCallBack(new a(aVar));
        this.a.removeAllViews();
        this.a.addView(myVideoView);
        this.b.a(false);
    }

    public void f() {
        this.a.removeAllViews();
    }
}
