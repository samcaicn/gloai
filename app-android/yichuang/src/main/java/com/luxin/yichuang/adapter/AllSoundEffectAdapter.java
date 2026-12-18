package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.e;
import glide.r_.a.n.g.q;
import glide.w_.a.m.f;
import glide.w_.a.m.j;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AllSoundEffectAdapter extends BaseRecyclerAdapter<SoundEffectEntity> {
    public int a;
    public boolean b;

    public AllSoundEffectAdapter(@Nullable List<SoundEffectEntity> list) {
        super(R.layout.item_voice_2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NonNull BaseViewHolder baseViewHolder, SoundEffectEntity soundEffectEntity) {
        TextView textView;
        TextView textView2;
        Drawable drawable;
        int i;
        int i2;
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.mTv_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_position);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_play_show);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_yy_gc_have);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_create_time);
        View view = baseViewHolder.getView(2131365774);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_duration);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_yy_gc_have2);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_play_or_stop);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_play_or_stop);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_set);
        View view2 = baseViewHolder.getView(R.id.view_pop_item_show);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_refresh);
        ImageView imageView7 = (ImageView) baseViewHolder.getView(R.id.iv_release);
        String str = "" + (baseViewHolder.getAdapterPosition() + 1);
        if (baseViewHolder.getAdapterPosition() < 9) {
            str = "0" + str;
        }
        textView4.setText(str);
        textView3.setText(soundEffectEntity.getSoundEffectName());
        textView4.setVisibility(8);
        imageView.setVisibility(8);
        if (soundEffectEntity.getSoundEffectDuration() == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(soundEffectEntity.getSoundEffectPath());
                mediaPlayer.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            textView = textView3;
            textView2 = textView4;
            long duration = mediaPlayer.getDuration();
            mediaPlayer.release();
            if (duration < 1000) {
                duration = 1000;
            }
            soundEffectEntity.setSoundEffectDuration(duration);
            q.b().h(soundEffectEntity);
        } else {
            textView = textView3;
            textView2 = textView4;
        }
        textView5.setText(j.h(soundEffectEntity.getCreateTime()));
        textView6.setText(j.m(soundEffectEntity.getSoundEffectDuration()));
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        if (soundEffectEntity.getSoundEffectType() == 1) {
            imageView2.setVisibility(0);
            imageView3.setVisibility(0);
            String soundEffectLyricPath = soundEffectEntity.getSoundEffectLyricPath();
            if (new File(soundEffectLyricPath).exists()) {
                imageView2.setImageResource(R.drawable.icon_yy_gc_have);
                imageView3.setImageResource(R.drawable.icon_yy_gc_have2);
            } else {
                imageView2.setImageResource(R.drawable.icon_yy_gc_no);
                imageView3.setImageResource(R.drawable.icon_yy_gc_no2);
                if (this.a == 0) {
                    imageView3.setImageResource(R.drawable.icon_yy_gc_no3);
                }
            }
            if (this.a == 2) {
                if (TextUtils.isEmpty(soundEffectLyricPath)) {
                    imageView2.setImageResource(R.drawable.icon_yy_gc_no);
                    imageView3.setImageResource(R.drawable.icon_yy_gc_no2);
                } else {
                    imageView2.setImageResource(R.drawable.icon_yy_gc_have);
                    imageView3.setImageResource(R.drawable.icon_yy_gc_have2);
                }
            }
        }
        imageView7.setVisibility(8);
        if (e.a().equals(soundEffectEntity.getId())) {
            relativeLayout.setBackgroundResource(R.drawable.icon_yy_play_bg);
            if (e.a.isPlay()) {
                imageView4.setImageResource(R.drawable.icon_yy_play_play);
                drawable = getContext().getDrawable(R.drawable.icon_sound_effect_item_stop);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                textView7.setText("暂停");
                imageView.setVisibility(0);
                if (this.a == 0) {
                    imageView4.setImageResource(R.drawable.icon_yy_play_play2);
                }
                i2 = 0;
            } else {
                imageView4.setImageResource(R.drawable.icon_yy_play_stop);
                drawable = getContext().getDrawable(R.drawable.icon_sound_effect_item_play);
                i2 = 0;
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                textView7.setText("播放");
                textView2.setVisibility(0);
                if (this.a == 0) {
                    imageView4.setImageResource(R.drawable.icon_yy_play_stop2);
                }
            }
            if (this.a == 2 && soundEffectEntity.getSoundEffectType() == 1) {
                imageView7.setVisibility(i2);
            }
        } else {
            relativeLayout.setBackgroundResource(0);
            imageView4.setImageResource(R.drawable.icon_yy_play_stop);
            drawable = getContext().getDrawable(R.drawable.icon_sound_effect_item_play);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView7.setText("播放");
            textView2.setVisibility(0);
            if (this.a == 0) {
                imageView4.setImageResource(R.drawable.icon_yy_play_stop2);
            }
        }
        textView7.setCompoundDrawables(drawable, null, null, null);
        view2.setVisibility(8);
        if (this.a == 1) {
            imageView5.setVisibility(8);
            i = 0;
            view2.setVisibility(0);
        } else {
            i = 0;
        }
        textView5.setVisibility(8);
        view.setVisibility(8);
        if (this.a == 2) {
            imageView5.setVisibility(8);
            view2.setVisibility(i);
            imageView3.setVisibility(8);
        }
        imageView6.setVisibility(8);
        if (this.b && soundEffectEntity.getSoundEffectType() == 1) {
            imageView6.setVisibility(i);
        }
        if (this.a == 0) {
            textView.setTextColor(Color.parseColor("#00212E"));
        }
    }

    public void b(SoundEffectEntity soundEffectEntity) {
        SoundEffectEntity soundEffectEntity2;
        if (soundEffectEntity != null) {
            soundEffectEntity2 = (SoundEffectEntity) glide.c().fromJson(glide.c().toJson(soundEffectEntity), SoundEffectEntity.class);
            if (e.a().equals(soundEffectEntity2.getId())) {
                soundEffectEntity2.setPlay(e.a.isPlay());
            }
        } else {
            soundEffectEntity2 = null;
        }
        e.a = soundEffectEntity2;
        notifyDataSetChanged();
    }

    public void c(boolean z) {
        this.b = z;
    }

    public void d(int i) {
        this.a = i;
    }
}
