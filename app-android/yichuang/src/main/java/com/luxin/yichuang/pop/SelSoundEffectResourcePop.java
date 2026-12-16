package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelSoundEffectResourcePop extends BasePopupWindow {

    @BindView(R.id.fl_sel_material)
    public FrameLayout flSelMaterial;
    public a k;

    @BindView(2131365523)
    public TextView tvTip;

    @BindView(2131365531)
    public TextView tvTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public SelSoundEffectResourcePop(Context context, int i) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099699));
        N(false);
        l().setFocusable(false);
        U(false);
        this.flSelMaterial.setVisibility(8);
        this.tvTitle.setText("选择音乐类型");
        this.tvTip.setText("请提前将想要添加的音乐下载到本地");
        if (i == 1) {
            this.flSelMaterial.setVisibility(0);
            this.tvTitle.setText("添加音效");
            this.tvTip.setText("您可以在遥控器上使用您添加的音效");
        }
    }

    public View b() {
        View e = e(R.layout.pop_sel_sound_effect_resource);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364579, R.id.fl_sel_material, R.id.fl_sel_video, R.id.fl_sel_mp3})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_sel_material /* 2131362252 */:
                a aVar = this.k;
                if (aVar != null) {
                    aVar.a(1);
                    break;
                }
                break;
            case R.id.fl_sel_mp3 /* 2131362253 */:
                a aVar2 = this.k;
                if (aVar2 != null) {
                    aVar2.a(3);
                    break;
                }
                break;
            case R.id.fl_sel_video /* 2131362255 */:
                a aVar3 = this.k;
                if (aVar3 != null) {
                    aVar3.a(2);
                    break;
                }
                break;
            case 2131364579:
                f();
                break;
        }
        f();
    }
}
