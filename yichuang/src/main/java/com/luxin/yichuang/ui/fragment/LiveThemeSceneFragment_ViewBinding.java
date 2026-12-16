package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeSceneFragment_ViewBinding implements Unbinder {
    public LiveThemeSceneFragment a;

    @UiThread
    public LiveThemeSceneFragment_ViewBinding(LiveThemeSceneFragment liveThemeSceneFragment, View view) {
        this.a = liveThemeSceneFragment;
        liveThemeSceneFragment.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        liveThemeSceneFragment.recyclerViewSearch = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view_search, "field 'recyclerViewSearch'", RecyclerView.class);
        liveThemeSceneFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recyclerView, "field 'recyclerView'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        LiveThemeSceneFragment liveThemeSceneFragment = this.a;
        if (liveThemeSceneFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        liveThemeSceneFragment.editSearch = null;
        liveThemeSceneFragment.recyclerViewSearch = null;
        liveThemeSceneFragment.recyclerView = null;
    }
}
