package WV;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0823cG implements G9 {
    public final AwContents a;
    public final Y6 b;
    public final View c;

    public C0823cG(AwContents awContents, Y6 y6, View view) {
        this.a = awContents;
        this.b = y6;
        this.c = view;
    }

    @Override // WV.G9
    public final int computeHorizontalScrollOffset() {
        return 0;
    }

    @Override // WV.G9
    public final int computeHorizontalScrollRange() {
        return 0;
    }

    @Override // WV.G9
    public final int computeVerticalScrollExtent() {
        return 0;
    }

    @Override // WV.G9
    public final int computeVerticalScrollOffset() {
        return 0;
    }

    @Override // WV.G9
    public final int computeVerticalScrollRange() {
        return 0;
    }

    @Override // WV.G9
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    @Override // WV.G9
    public final AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return null;
    }

    @Override // WV.G9
    public final boolean onCheckIsTextEditor() {
        return false;
    }

    @Override // WV.G9
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return null;
    }

    @Override // WV.G9
    public final boolean onDragEvent(DragEvent dragEvent) {
        return false;
    }

    @Override // WV.G9
    public final void onDraw(Canvas canvas) {
        canvas.drawColor(this.a.m());
    }

    @Override // WV.G9
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // WV.G9
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // WV.G9
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // WV.G9
    public final void onMeasure(int i, int i2) {
        View view = this.c;
        this.b.c(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // WV.G9
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // WV.G9
    public final void c() {
    }

    @Override // WV.G9
    public final void computeScroll() {
    }

    @Override // WV.G9
    public final void e() {
    }

    @Override // WV.G9
    public final void onAttachedToWindow() {
    }

    @Override // WV.G9
    public final void onDetachedFromWindow() {
    }

    @Override // WV.G9
    public final void a(boolean z) {
    }

    @Override // WV.G9
    public final void d(int i) {
    }

    @Override // WV.G9
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // WV.G9
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // WV.G9
    public final void onWindowVisibilityChanged(int i) {
    }

    @Override // WV.G9
    public final void b(int i, int i2) {
    }

    @Override // WV.G9
    public final void f(int i, int i2) {
    }

    @Override // WV.G9
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
    }
}
