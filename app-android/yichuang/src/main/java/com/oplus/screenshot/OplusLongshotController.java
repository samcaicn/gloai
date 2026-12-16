package com.oplus.screenshot;

import android.view.IViewExt;
import android.view.KeyEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusLongshotController implements IOplusLongshotController {
    final String mSource;
    final OplusLongshotViewBase mViewBase;

    public OplusLongshotController(OplusLongshotViewBase view, String source) {
        this.mViewBase = view;
        this.mSource = source;
    }

    @Override // com.oplus.screenshot.IOplusLongshotController
    public boolean findInfo(OplusLongshotViewInfo info) {
        findUnsupported(info);
        return true;
    }

    private void findUnsupported(OplusLongshotViewInfo info) {
        if (this.mViewBase instanceof IViewExt) {
            IViewExt viewExt = this.mViewBase;
            KeyEvent.Callback view = viewExt.getView();
            if (view instanceof OplusLongshotUnsupported) {
                OplusLongshotUnsupported mView = (OplusLongshotUnsupported) view;
                if (mView.isLongshotUnsupported()) {
                    info.setUnsupported();
                }
            }
        }
    }
}
