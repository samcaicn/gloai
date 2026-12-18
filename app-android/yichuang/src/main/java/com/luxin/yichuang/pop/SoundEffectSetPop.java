package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.SoundEffectEntity;
import glide.w_.a.b.b;
import java.io.File;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectSetPop extends BasePopupWindow {
    public a k;
    public int l;

    @BindView(R.id.tv_delete)
    public TextView tvDelete;

    @BindView(R.id.tv_gc)
    public TextView tvGc;

    @BindView(2131365057)
    public TextView tvName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();

        void b();

        void c();

        void delete();
    }

    public SoundEffectSetPop(Context context, int i) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        this.tvGc.setVisibility(8);
        this.tvDelete.setText("移除音效");
        if (i == 0) {
            this.tvGc.setVisibility(0);
            this.tvDelete.setText("移除音乐");
        }
        if (i != 0 || b.x()) {
            return;
        }
        this.tvDelete.setVisibility(8);
    }

    public View b() {
        View e = e(R.layout.pop_sound_effect_set);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    public void f0(SoundEffectEntity soundEffectEntity) {
        Drawable drawable;
        int soundEffectType = soundEffectEntity.getSoundEffectType();
        this.l = soundEffectType;
        if (soundEffectType == 0) {
            this.tvName.setText("音效：" + soundEffectEntity.getSoundEffectName());
            this.tvDelete.setText("移除音效");
        } else if (soundEffectType == 1) {
            this.tvName.setText("音乐：" + soundEffectEntity.getSoundEffectName());
            this.tvDelete.setText("移除音乐");
        }
        if (new File(soundEffectEntity.getSoundEffectLyricPath()).exists()) {
            drawable = i().getDrawable(R.drawable.icon_yy_remove_gc);
            this.tvGc.setText("编辑歌词");
        } else {
            drawable = i().getDrawable(R.drawable.icon_yy_sel_gc);
            this.tvGc.setText("上传歌词");
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.tvGc.setCompoundDrawables(null, drawable, null, null);
    }

    @OnClick({2131364579, R.id.tv_gc, R.id.tv_rename, R.id.tv_change_index, R.id.tv_delete})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_change_index /* 2131364591 */:
                a aVar = this.k;
                if (aVar != null) {
                    aVar.b();
                    break;
                }
                break;
            case R.id.tv_delete /* 2131364693 */:
                a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.delete();
                    break;
                }
                break;
            case R.id.tv_gc /* 2131364824 */:
                a aVar3 = this.k;
                if (aVar3 != null) {
                    aVar3.c();
                    break;
                }
                break;
            case R.id.tv_rename /* 2131365249 */:
                a aVar4 = this.k;
                if (aVar4 != null) {
                    aVar4.a();
                    break;
                }
                break;
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
