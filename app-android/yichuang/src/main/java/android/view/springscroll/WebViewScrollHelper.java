package android.view.springscroll;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.springscroll.policy.AbsPolicy;
import android.view.springscroll.policy.RusConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WebViewScrollHelper {
    private static final String TAG = "WebViewScrollHelper";
    private AbsPolicy mCurrentPolicy;

    public void init(OplusScrollManager mgr) {
        if (this.mCurrentPolicy == null) {
            RusConfig.Info info = RusConfig.getInfo(mgr);
            this.mCurrentPolicy = AbsPolicy.create(info);
        }
    }

    public void addView(View view) {
        if (this.mCurrentPolicy != null) {
            this.mCurrentPolicy.initContext(view.getContext());
            this.mCurrentPolicy.support(view);
        }
    }

    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        if (this.mCurrentPolicy != null) {
            return this.mCurrentPolicy.onInterceptTouchEvent(viewGroup, ev);
        }
        return false;
    }
}
