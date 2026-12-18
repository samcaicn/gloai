package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.SoundEffectBean;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.p.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectMaterialCenterAdapter extends BaseRecyclerAdapter<SoundEffectBean> {
    public c a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ SoundEffectBean a;

        public a(SoundEffectBean soundEffectBean) {
            this.a = soundEffectBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            glide.w_.a.m.a.b("aaxx", "soundEffectBean.getAddPath():" + this.a.getAddPath());
            if (TextUtils.isEmpty(this.a.getAddPath()) || SoundEffectMaterialCenterAdapter.this.a == null) {
                return;
            }
            SoundEffectMaterialCenterAdapter.this.a.a(SoundEffectMaterialCenterAdapter.this.getItemPosition(this.a));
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
            if (this.a.isAdded()) {
                return;
            }
            if (this.a.isDownLoad()) {
                if (SoundEffectMaterialCenterAdapter.this.a != null) {
                    SoundEffectMaterialCenterAdapter.this.a.c(SoundEffectMaterialCenterAdapter.this.getItemPosition(this.a));
                }
            } else if (SoundEffectMaterialCenterAdapter.this.a != null) {
                SoundEffectMaterialCenterAdapter.this.a.b(SoundEffectMaterialCenterAdapter.this.getItemPosition(this.a));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public SoundEffectMaterialCenterAdapter(@Nullable List<SoundEffectBean> list) {
        super(R.layout.item_sound_effect_material, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(@NonNull BaseViewHolder baseViewHolder, SoundEffectBean soundEffectBean) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(R.id.mTv_Sound_effect_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.mTv_download_sound_effect);
        ((TextView) baseViewHolder.getView(R.id.tv_position)).setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        if (soundEffectBean.isAdded()) {
            textView2.setText("已添加");
            relativeLayout.setEnabled(true);
            textView2.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 18.0f)).setSolidColor(Color.parseColor("#F8F8F8")).build());
            textView2.setTextColor(Color.parseColor("#8F8F91"));
        } else if (soundEffectBean.isDownLoad()) {
            textView2.setText("添加");
            relativeLayout.setEnabled(true);
            textView2.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 18.0f)).setSolidColor(Color.parseColor("#23D982")).build());
            textView2.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            textView2.setText("试听");
            relativeLayout.setEnabled(false);
            textView2.setBackground(new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 18.0f)).setSolidColor(Color.parseColor("#349EFD")).build());
            textView2.setTextColor(Color.parseColor("#FFFFFF"));
        }
        textView.setText(soundEffectBean.getName());
        relativeLayout.setOnClickListener(new a(soundEffectBean));
        textView2.setOnClickListener(new b(soundEffectBean));
    }

    public void c(c cVar) {
        this.a = cVar;
    }
}
