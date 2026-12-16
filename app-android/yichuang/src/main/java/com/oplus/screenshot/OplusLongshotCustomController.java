package com.oplus.screenshot;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusLongshotCustomController extends OplusLongshotController {
    private final OplusScreenshotManager mScreenshotManager;

    public OplusLongshotCustomController(OplusLongshotViewBase view, String source) {
        super(view, source);
        this.mScreenshotManager = OplusLongshotUtils.getScreenshotManager(view.getContext());
    }

    public void onLongScroll() {
        if (!canLongshot()) {
            OplusLongshotEvent event = new OplusLongshotEvent(this.mViewBase.getClass().getName(), 0, true);
            this.mScreenshotManager.notifyOverScroll(event);
        }
    }

    private boolean canLongshot() {
        OplusLongshotViewBase view = this.mViewBase;
        int offset = view.computeLongScrollOffset();
        int range = view.computeLongScrollRange() - view.computeLongScrollExtent();
        return range != 0 && offset > 0;
    }
}
