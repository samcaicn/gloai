package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.VipTopQy;
import com.luxin.yichuang.view.VideoView4;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipQyTopAdapter extends BaseRecyclerAdapter<VipTopQy> {
    public c a;
    public int b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VideoView4.g {
        public a() {
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void a() {
            if (VipQyTopAdapter.this.a != null) {
                VipQyTopAdapter.this.a.a();
            }
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void onPause() {
        }

        @Override // com.luxin.yichuang.view.VideoView4.g
        public void onPlay() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ VideoView4 a;
        public final /* synthetic */ VipTopQy b;

        public b(VipQyTopAdapter vipQyTopAdapter, VideoView4 videoView4, VipTopQy vipTopQy) {
            this.a = videoView4;
            this.b = vipTopQy;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setVideoPath(this.b.getVideoUrl());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public VipQyTopAdapter(@Nullable List<VipTopQy> list) {
        super(R.layout.item_vip_top_qy, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipTopQy vipTopQy) {
        glide.w_.a.m.a.b("aaa", "holder.getAdapterPosition():" + baseViewHolder.getAdapterPosition());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_video_cover);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_videoPlayView);
        if (e.v(vipTopQy.getVideoUrl())) {
            if (!TextUtils.isEmpty(vipTopQy.getCoverUrl())) {
                glide.g_.a.b.u(getContext()).t(vipTopQy.getCoverUrl()).A0(imageView);
            }
        } else if (!TextUtils.isEmpty(vipTopQy.getVideoUrl())) {
            glide.g_.a.b.u(getContext()).t(vipTopQy.getVideoUrl()).A0(imageView);
        } else if (!TextUtils.isEmpty(vipTopQy.getCoverUrl())) {
            glide.g_.a.b.u(getContext()).t(vipTopQy.getCoverUrl()).A0(imageView);
        }
        if (this.b == baseViewHolder.getAdapterPosition() && e.v(vipTopQy.getVideoUrl())) {
            frameLayout.removeAllViews();
            VideoView4 videoView4 = new VideoView4(getContext());
            videoView4.setVoiceNum(1.0f);
            videoView4.setLooping(false);
            frameLayout.addView(videoView4);
            videoView4.setOnPlayCallback(new a());
            frameLayout.setVisibility(0);
            frameLayout.postDelayed(new b(this, videoView4, vipTopQy), 100L);
        }
    }

    public void c(c cVar) {
        this.a = cVar;
    }

    public void d(int i) {
        this.b = i;
    }
}
