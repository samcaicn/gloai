package android.view;

import android.graphics.Rect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusLongshotViewContent {
    private final OplusLongshotViewContent mParent;
    private final Rect mRect = new Rect();
    private final View mView;

    public OplusLongshotViewContent(View view, Rect rect, OplusLongshotViewContent parent) {
        this.mView = view;
        this.mRect.set(rect);
        this.mParent = parent;
    }

    public String toString() {
        return "{Parent=" + this.mParent + ":" + this.mRect + ":" + this.mView + "}";
    }

    public OplusLongshotViewContent getParent() {
        return this.mParent;
    }

    public View getView() {
        return this.mView;
    }

    public Rect getRect() {
        return this.mRect;
    }
}
