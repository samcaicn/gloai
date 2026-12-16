package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.TitleBar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocationSoundEffectActivity_ViewBinding implements Unbinder {
    public LocationSoundEffectActivity a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LocationSoundEffectActivity a;

        public a(LocationSoundEffectActivity_ViewBinding locationSoundEffectActivity_ViewBinding, LocationSoundEffectActivity locationSoundEffectActivity) {
            this.a = locationSoundEffectActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public LocationSoundEffectActivity_ViewBinding(LocationSoundEffectActivity locationSoundEffectActivity, View view) {
        this.a = locationSoundEffectActivity;
        locationSoundEffectActivity.mRecycler_location_sound_effect = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.mRecycler_location_sound_effect, "field 'mRecycler_location_sound_effect'", RecyclerView.class);
        locationSoundEffectActivity.mEt_search = (EditText) Utils.findRequiredViewAsType(view, R.id.mEt_search, "field 'mEt_search'", EditText.class);
        locationSoundEffectActivity.titleBar = (TitleBar) Utils.findRequiredViewAsType(view, 2131364269, "field 'titleBar'", TitleBar.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.mTv_finsh, "field 'mTvFinsh' and method 'onClick'");
        locationSoundEffectActivity.mTvFinsh = (TextView) Utils.castView(findRequiredView, R.id.mTv_finsh, "field 'mTvFinsh'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, locationSoundEffectActivity));
        locationSoundEffectActivity.llSearch = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search, "field 'llSearch'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        LocationSoundEffectActivity locationSoundEffectActivity = this.a;
        if (locationSoundEffectActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        locationSoundEffectActivity.mRecycler_location_sound_effect = null;
        locationSoundEffectActivity.mEt_search = null;
        locationSoundEffectActivity.titleBar = null;
        locationSoundEffectActivity.mTvFinsh = null;
        locationSoundEffectActivity.llSearch = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
