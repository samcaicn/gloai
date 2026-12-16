package com.oplus.wrapper.app.contentsuggestions;

import android.app.contentsuggestions.SelectionsRequest;
import android.graphics.Point;
import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SelectionsRequest {
    private final android.app.contentsuggestions.SelectionsRequest mSelectionsRequest;

    private SelectionsRequest(android.app.contentsuggestions.SelectionsRequest selectionsRequest) {
        this.mSelectionsRequest = selectionsRequest;
    }

    public int getTaskId() {
        return this.mSelectionsRequest.getTaskId();
    }

    public Point getInterestPoint() {
        return this.mSelectionsRequest.getInterestPoint();
    }

    public Bundle getExtras() {
        return this.mSelectionsRequest.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public android.app.contentsuggestions.SelectionsRequest getSelectionsRequest() {
        return this.mSelectionsRequest;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final SelectionsRequest.Builder mBuilder;

        public Builder(int taskId) {
            this.mBuilder = new SelectionsRequest.Builder(taskId);
        }

        public Builder setExtras(Bundle extras) {
            this.mBuilder.setExtras(extras);
            return this;
        }

        public Builder setInterestPoint(Point interestPoint) {
            this.mBuilder.setInterestPoint(interestPoint);
            return this;
        }

        public SelectionsRequest build() {
            return new SelectionsRequest(this.mBuilder.build());
        }
    }
}
