package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import com.luxin.yichuang.R;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoticeView extends ViewFlipper implements View.OnClickListener {
    public Context a;
    public List<String> b;
    public a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i, String str);
    }

    public NoticeView(Context context) {
        super(context);
    }

    public final void a(Context context) {
        this.a = context;
        setFlipInterval(1500);
        setInAnimation(AnimationUtils.loadAnimation(this.a, R.anim.set_notice_in));
        setOutAnimation(AnimationUtils.loadAnimation(this.a, R.anim.set_notice_out));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int intValue = ((Integer) view.getTag()).intValue();
        String str = this.b.get(intValue);
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(intValue, str);
        }
    }

    public void setOnNoticeClickListener(a aVar) {
        this.c = aVar;
    }

    public NoticeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}
