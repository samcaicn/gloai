package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.SoundEffectBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocationSoundEffectAdapter extends BaseRecyclerAdapter<SoundEffectBean> {
    public d a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ SoundEffectBean a;

        public a(SoundEffectBean soundEffectBean) {
            this.a = soundEffectBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationSoundEffectAdapter.this.a != null) {
                LocationSoundEffectAdapter.this.a.a(LocationSoundEffectAdapter.this.getItemPosition(this.a));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ SoundEffectBean a;

        public b(SoundEffectBean soundEffectBean) {
            this.a = soundEffectBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationSoundEffectAdapter.this.a != null) {
                if (this.a.isSelect()) {
                    LocationSoundEffectAdapter.this.a.b(LocationSoundEffectAdapter.this.getItemPosition(this.a));
                } else {
                    LocationSoundEffectAdapter.this.a.c(LocationSoundEffectAdapter.this.getItemPosition(this.a));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ SoundEffectBean a;

        public c(SoundEffectBean soundEffectBean) {
            this.a = soundEffectBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocationSoundEffectAdapter.this.a != null) {
                if (this.a.isSelect()) {
                    LocationSoundEffectAdapter.this.a.b(LocationSoundEffectAdapter.this.getItemPosition(this.a));
                } else {
                    LocationSoundEffectAdapter.this.a.c(LocationSoundEffectAdapter.this.getItemPosition(this.a));
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public LocationSoundEffectAdapter(@Nullable List<SoundEffectBean> list) {
        super(R.layout.item_location_sound_effect, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(@NonNull BaseViewHolder baseViewHolder, SoundEffectBean soundEffectBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.mIv_play_status);
        TextView textView = (TextView) baseViewHolder.getView(R.id.mTv_file_name);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.mIv_select_sel);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root);
        if (soundEffectBean.isPlay()) {
            imageView.setImageResource(R.drawable.icon_stop_sound_effect);
        } else {
            imageView.setImageResource(R.drawable.icon_play_sound_effect);
        }
        textView.setText(soundEffectBean.getName());
        if (soundEffectBean.isSelect()) {
            imageView2.setImageResource(2131231886);
        } else {
            imageView2.setImageResource(2131231885);
        }
        imageView.setOnClickListener(new a(soundEffectBean));
        relativeLayout.setOnClickListener(new b(soundEffectBean));
        imageView2.setOnClickListener(new c(soundEffectBean));
    }

    public void c(d dVar) {
        this.a = dVar;
    }
}
