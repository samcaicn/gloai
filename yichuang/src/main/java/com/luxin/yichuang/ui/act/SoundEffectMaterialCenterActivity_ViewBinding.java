package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.TitleBar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectMaterialCenterActivity_ViewBinding implements Unbinder {
    public SoundEffectMaterialCenterActivity a;

    @UiThread
    public SoundEffectMaterialCenterActivity_ViewBinding(SoundEffectMaterialCenterActivity soundEffectMaterialCenterActivity, View view) {
        this.a = soundEffectMaterialCenterActivity;
        soundEffectMaterialCenterActivity.mRecyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.mRecycler_sound_effect_material, "field 'mRecyclerView'", RecyclerView.class);
        soundEffectMaterialCenterActivity.titleBar = (TitleBar) Utils.findRequiredViewAsType(view, 2131364269, "field 'titleBar'", TitleBar.class);
        soundEffectMaterialCenterActivity.etSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.et_search, "field 'etSearch'", EditText.class);
    }

    @CallSuper
    public void unbind() {
        SoundEffectMaterialCenterActivity soundEffectMaterialCenterActivity = this.a;
        if (soundEffectMaterialCenterActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        soundEffectMaterialCenterActivity.mRecyclerView = null;
        soundEffectMaterialCenterActivity.titleBar = null;
        soundEffectMaterialCenterActivity.etSearch = null;
    }
}
