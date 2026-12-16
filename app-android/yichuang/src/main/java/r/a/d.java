package r.a;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import razerdp.basepopup.BasePopupHelper;
import razerdp.library.R;

/* compiled from: PopupBackgroundView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d extends View {
    public BasePopupHelper a;

    public d(Context context) {
        this(context, null);
    }

    public static d a(Context context, BasePopupHelper basePopupHelper) {
        d dVar = new d(context);
        dVar.d(context, basePopupHelper);
        return dVar;
    }

    public void b() {
        this.a = null;
    }

    public void c() {
        Animation loadAnimation;
        BasePopupHelper basePopupHelper = this.a;
        if (basePopupHelper == null || !basePopupHelper.S() || (loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.basepopup_fade_out)) == null) {
            return;
        }
        loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.a.f629i - 200));
        loadAnimation.setFillAfter(true);
        startAnimation(loadAnimation);
    }

    public final void d(Context context, BasePopupHelper basePopupHelper) {
        Animation loadAnimation;
        if (r.c.c.e(basePopupHelper.B())) {
            setVisibility(8);
            return;
        }
        this.a = basePopupHelper;
        setVisibility(0);
        r.c.b.j(this, basePopupHelper.B());
        if (!basePopupHelper.S() || (loadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.basepopup_fade_in)) == null) {
            return;
        }
        loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), basePopupHelper.f628h - 200));
        loadAnimation.setFillAfter(true);
        startAnimation(loadAnimation);
    }

    public void e() {
        BasePopupHelper basePopupHelper = this.a;
        if (basePopupHelper != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                setBackground(basePopupHelper.B());
            } else {
                setBackgroundDrawable(basePopupHelper.B());
            }
        }
    }

    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public d(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
