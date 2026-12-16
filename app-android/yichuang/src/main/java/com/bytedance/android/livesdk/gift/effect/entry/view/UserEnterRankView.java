package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserEnterRankView extends LinearLayout {
    private View a;

    public UserEnterRankView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        this.a = new View(context);
        int a = an.a(16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a, a);
        layoutParams.gravity = 16;
        ImageView imageView = new ImageView(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(an.a(30.0f), an.a(14.0f));
        layoutParams.gravity = 16;
        imageView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        if (com.bytedance.android.live.uikit.c.b.a(context)) {
            addView(imageView, 0, layoutParams2);
            addView(this.a, layoutParams);
        } else {
            addView(this.a, 0, layoutParams);
            addView(imageView, layoutParams2);
        }
    }

    public void setupUI(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
        if (aVar.j() == 0) {
            setVisibility(8);
            return;
        }
        if (aVar.j() == 1) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_user_entry_yesterday_rank_1, "drawable", "ttlive_ic_user_entry_yesterday_rank_1"));
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_day_top1, "string", "ttlive_live_day_top1"));
            return;
        }
        if (aVar.j() == 2) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_user_entry_yesterday_rank_2, "drawable", "ttlive_ic_user_entry_yesterday_rank_2"));
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_day_top2, "string", "ttlive_live_day_top2"));
        } else if (aVar.j() == 3) {
            this.a.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_user_entry_yesterday_rank_3, "drawable", "ttlive_ic_user_entry_yesterday_rank_3"));
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_day_top3, "string", "ttlive_live_day_top3"));
        } else if (aVar.j() == 4) {
            this.a.setVisibility(8);
            textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_day_top10, "string", "ttlive_live_day_top10"));
        } else {
            setVisibility(8);
        }
    }
}
