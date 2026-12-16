package com.oplus.screenshot;

import android.graphics.Rect;
import android.os.CancellationSignal;
import android.util.MathUtils;
import android.view.View;
import android.webkit.WebView;
import com.android.internal.view.ScrollCaptureViewHelper;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWebViewCaptureHelper extends OplusScrollCaptureViewHelper<WebView> {
    private static final boolean DEBUG = false;
    private static final String TAG = "OplusWebViewScrollCapture";
    private int mOriginScrollX;
    private int mOriginScrollY;
    private final Rect mRequestWebViewLocal = new Rect();
    private final Rect mWebViewBounds = new Rect();

    public /* bridge */ /* synthetic */ void onScrollRequested(View view, Rect rect, Rect rect2, CancellationSignal cancellationSignal, Consumer consumer) {
        onScrollRequested((WebView) view, rect, rect2, cancellationSignal, (Consumer<ScrollCaptureViewHelper.ScrollResult>) consumer);
    }

    public boolean onAcceptSession(WebView view) {
        return view.isVisibleToUser() && ((float) view.getContentHeight()) * view.getScale() > ((float) view.getHeight());
    }

    public void onPrepareForStart(WebView view, Rect scrollBounds) {
        this.mOriginScrollX = view.getScrollX();
        this.mOriginScrollY = view.getScrollY();
    }

    public void onScrollRequested(WebView view, Rect scrollBounds, Rect requestRect, CancellationSignal cancellationSignal, Consumer<ScrollCaptureViewHelper.ScrollResult> resultConsumer) {
        int scrollDelta = view.getScrollY() - this.mOriginScrollY;
        ScrollCaptureViewHelper.ScrollResult result = new ScrollCaptureViewHelper.ScrollResult();
        result.requestedArea = new Rect(requestRect);
        result.availableArea = new Rect();
        result.scrollDelta = scrollDelta;
        this.mWebViewBounds.set(0, 0, view.getWidth(), view.getHeight());
        if (!view.isVisibleToUser()) {
            resultConsumer.accept(result);
        }
        this.mRequestWebViewLocal.set(requestRect);
        this.mRequestWebViewLocal.offset(0, -scrollDelta);
        int upLimit = Math.min(0, -view.getScrollY());
        int contentHeightPx = (int) (view.getContentHeight() * view.getScale());
        int downLimit = Math.max(0, (contentHeightPx - view.getHeight()) - view.getScrollY());
        int scrollToCenter = this.mRequestWebViewLocal.centerY() - this.mWebViewBounds.centerY();
        int scrollMovement = MathUtils.constrain(scrollToCenter, upLimit, downLimit);
        if (scrollMovement < 0) {
            scrollMovement = 0;
        }
        view.scrollBy(0, scrollMovement);
        int scrollDelta2 = view.getScrollY() - this.mOriginScrollY;
        this.mRequestWebViewLocal.offset(0, -scrollMovement);
        result.scrollDelta = scrollDelta2;
        if (this.mRequestWebViewLocal.intersect(this.mWebViewBounds)) {
            result.availableArea = new Rect(this.mRequestWebViewLocal);
            result.availableArea.offset(0, result.scrollDelta);
        }
        resultConsumer.accept(result);
    }

    public void onPrepareForEnd(WebView view) {
        view.scrollTo(this.mOriginScrollX, this.mOriginScrollY);
    }
}
