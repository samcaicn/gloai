package com.oplus.wrapper.util;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import com.android.internal.util.ScreenshotRequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ScreenshotRequest {
    private final com.android.internal.util.ScreenshotRequest mTarget;

    public ScreenshotRequest(com.android.internal.util.ScreenshotRequest screenshotRequest) {
        this.mTarget = screenshotRequest;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private final ScreenshotRequest.Builder mTarget;

        public Builder(int type, int source) {
            this.mTarget = new ScreenshotRequest.Builder(type, source);
        }

        public Builder setTopComponent(ComponentName topComponent) {
            this.mTarget.setTopComponent(topComponent);
            return this;
        }

        public Builder setTaskId(int taskId) {
            this.mTarget.setTaskId(taskId);
            return this;
        }

        public Builder setUserId(int userId) {
            this.mTarget.setUserId(userId);
            return this;
        }

        public Builder setBitmap(Bitmap bitmap) {
            this.mTarget.setBitmap(bitmap);
            return this;
        }

        public Builder setBoundsOnScreen(Rect bounds) {
            this.mTarget.setBoundsOnScreen(bounds);
            return this;
        }

        public Builder setInsets(Insets insets) {
            this.mTarget.setInsets(insets);
            return this;
        }

        public ScreenshotRequest build() {
            return new ScreenshotRequest(this.mTarget.build());
        }
    }
}
