package android.media;

import android.hardware.camera2.params.TonemapCurve;

/* compiled from: WebVttRenderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
class TextTrackRegion {
    static final int SCROLL_VALUE_NONE = 300;
    static final int SCROLL_VALUE_SCROLL_UP = 301;
    String mId = "";
    float mWidth = 100.0f;
    int mLines = 3;
    float mViewportAnchorPointX = TonemapCurve.LEVEL_BLACK;
    float mAnchorPointX = TonemapCurve.LEVEL_BLACK;
    float mViewportAnchorPointY = 100.0f;
    float mAnchorPointY = 100.0f;
    int mScrollValue = 300;

    public String toString() {
        String str;
        StringBuilder append = new StringBuilder(" {id:\"").append(this.mId).append("\", width:").append(this.mWidth).append(", lines:").append(this.mLines).append(", anchorPoint:(").append(this.mAnchorPointX).append(", ").append(this.mAnchorPointY).append("), viewportAnchorPoints:").append(this.mViewportAnchorPointX).append(", ").append(this.mViewportAnchorPointY).append("), scrollValue:");
        if (this.mScrollValue == 300) {
            str = "none";
        } else {
            str = this.mScrollValue == SCROLL_VALUE_SCROLL_UP ? "scroll_up" : "INVALID";
        }
        StringBuilder res = append.append(str).append("}");
        return res.toString();
    }
}
