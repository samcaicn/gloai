package android.view.viewdrag;

import android.app.OplusUxIconConstants;
import android.content.ClipData;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.telephony.OplusTelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.viewdrag.OplusViewDragManager;
import android.view.viewdrag.OplusViewDragShadowBuilder;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusWebViewDragProcessor extends OplusViewDragProcessor {
    private static final String CLASS_NAME_WEBVIEW_0 = "WebView";
    private static final String CLASS_NAME_WEBVIEW_1 = "Webview";
    private static final String METHOD_NAME_EVALUATE_JS = "evaluateJavascript";
    private static final String TAG = "OplusWebViewDragProcessor";
    private float mScale = 1.0f;
    private static Map<String, Method> sViewNameMap = new HashMap();
    private static ScheduledThreadPoolExecutor sThreadPool = new ScheduledThreadPoolExecutor(1);

    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public boolean isSupport(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        if ((dragConfig.getDragType() & 4) == 0) {
            return false;
        }
        if (view instanceof WebView) {
            return true;
        }
        String className = view.getClass().getName();
        if (sViewNameMap.containsKey(className)) {
            return sViewNameMap.get(className) != null;
        }
        Method method = getWebViewMethod(view, dragConfig);
        sViewNameMap.put(className, method);
        return method != null;
    }

    private Method getWebViewMethod(View view, OplusViewDragManager.BaseDragConfig dragConfig) {
        String targetViews = null;
        String evaluateJs = null;
        if (dragConfig instanceof OplusViewDragManager.ActivityDragConfig) {
            targetViews = ((OplusViewDragManager.ActivityDragConfig) dragConfig).getTargetViews();
            evaluateJs = ((OplusViewDragManager.ActivityDragConfig) dragConfig).getEvaluateJs();
        }
        if (isTargetView(targetViews, view) || view.getClass().getSimpleName().contains(CLASS_NAME_WEBVIEW_0) || view.getClass().getSimpleName().contains(CLASS_NAME_WEBVIEW_1)) {
            try {
                for (Method method : view.getClass().getMethods()) {
                    if (method.getParameterCount() == 2) {
                        if (!TextUtils.isEmpty(evaluateJs) && TextUtils.equals(evaluateJs, method.getName())) {
                            return method;
                        }
                        if (TextUtils.equals(METHOD_NAME_EVALUATE_JS, method.getName())) {
                            return method;
                        }
                    }
                }
                return null;
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    private boolean isTargetView(String targetViews, View view) {
        if (TextUtils.isEmpty(targetViews)) {
            return false;
        }
        try {
            String[] targetViewArray = targetViews.split(",");
            for (String targetView : targetViewArray) {
                if (TextUtils.equals(targetView, view.getClass().getSimpleName()) || TextUtils.equals(targetView, view.getClass().getName())) {
                    return true;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to execute isTargetView, errorMsg = " + e.getMessage());
        }
        return false;
    }

    @Override // android.view.viewdrag.OplusViewDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public void processView(final View view, MotionEvent ev, int bitmapConfig, float bitmapScale, final BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        this.mScale = view.getResources().getDisplayMetrics().density;
        int[] points = new int[2];
        view.getLocationInWindow(points);
        final float scaledTouchX = (ev.getX() - points[0]) / this.mScale;
        final float scaledTouchY = (ev.getY() - points[1]) / this.mScale;
        if (view instanceof WebView) {
            WebView webView = (WebView) view;
            webView.evaluateJavascript(getTouchTargetJsFunction(scaledTouchX, scaledTouchY), new ValueCallback() { // from class: android.view.viewdrag.OplusWebViewDragProcessor$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    OplusWebViewDragProcessor.this.lambda$processView$0(view, dragTask, scaledTouchX, scaledTouchY, (String) obj);
                }
            });
        } else if (sViewNameMap.get(view.getClass().getName()) != null) {
            try {
                Method evaluateJavascriptMethod = sViewNameMap.get(view.getClass().getName());
                if (evaluateJavascriptMethod == null) {
                    Log.w(TAG, "processView evaluateJavascriptMethod is null!");
                } else {
                    Class<?> valueCallbackClass = evaluateJavascriptMethod.getParameterTypes()[1];
                    evaluateJavascriptMethod.invoke(view, getTouchTargetJsFunction(scaledTouchX, scaledTouchY), Proxy.newProxyInstance(view.getClass().getClassLoader(), new Class[]{valueCallbackClass}, new InvocationHandler() { // from class: android.view.viewdrag.OplusWebViewDragProcessor$$ExternalSyntheticLambda1
                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            Object lambda$processView$1;
                            lambda$processView$1 = OplusWebViewDragProcessor.this.lambda$processView$1(view, dragTask, scaledTouchX, scaledTouchY, obj, method, objArr);
                            return lambda$processView$1;
                        }
                    }));
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$processView$1(View view, BiConsumer dragTask, float scaledTouchX, float scaledTouchY, Object proxy, Method method, Object[] args) throws Throwable {
        if (args == null || args.length != 1 || !(args[0] instanceof String)) {
            return null;
        }
        lambda$processView$0(view, dragTask, (String) args[0], scaledTouchX, scaledTouchY);
        return null;
    }

    private String getTouchTargetJsFunction(float scaledTouchX, float scaledTouchY) {
        return "javascript:(function() {  var touchElement = document.elementFromPoint(" + scaledTouchX + ", " + scaledTouchY + ");  var i = 0;  var array = new Array();  array[i++] = touchElement.textContent;  array[i++] = touchElement.outerHTML;  array[i++] = touchElement.src;  var rect = touchElement.getBoundingClientRect();  array[i++] = rect.x;  array[i++] = rect.y;  array[i++] = rect.width;  array[i++] = rect.height;  const compStyles = window.getComputedStyle(touchElement, null);  array[i++] = parseFloat(compStyles.getPropertyValue('font-size'));  array[i++] = parseFloat(compStyles.getPropertyValue('line-height'));  var isInArticle = false;  var parentEle = touchElement.parentElement;  while (parentEle) {    if (parentEle.className === 'article' || parentEle.id === 'js_content' || parentEle.id === 'mc-article'         || parentEle.id === 'article') {      isInArticle = true;      break;    }    parentEle = parentEle.parentElement;  }  array[i++] = isInArticle;  return array;})();";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f1  */
    /* renamed from: handleCallback, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$processView$0(android.view.View r25, java.util.function.BiConsumer<android.content.ClipData, android.view.View.DragShadowBuilder> r26, java.lang.String r27, float r28, float r29) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.viewdrag.OplusWebViewDragProcessor.lambda$processView$0(android.view.View, java.util.function.BiConsumer, java.lang.String, float, float):void");
    }

    private void startDragText(View view, BiConsumer<ClipData, View.DragShadowBuilder> dragTask, String text, int touchX, int touchY, int x, int y, int width, int height, float fontSize, float lineHeight) {
        dragTask.accept(ClipData.newPlainText(OplusTelephonyManager.BUNDLE_CONTENT, text), new OplusViewDragShadowBuilder.Text(view).text(text).fontSize(fontSize).lineHeight(lineHeight).scale(this.mScale).touch(touchX, touchY).layout(x, y, width, height));
    }

    private void startDragImg(final View view, final BiConsumer<ClipData, View.DragShadowBuilder> dragTask, final String src, final int touchX, final int touchY, final int x, final int y, final int width, final int height) {
        sThreadPool.execute(new Runnable() { // from class: android.view.viewdrag.OplusWebViewDragProcessor$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                OplusWebViewDragProcessor.this.lambda$startDragImg$2(view, src, dragTask, touchX, touchY, x, y, width, height);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDragImg$2(View view, String src, BiConsumer dragTask, int touchX, int touchY, int x, int y, int width, int height) {
        InputStream inputStream;
        Context context = view.getContext();
        int imgSrcHash = src.hashCode();
        Uri mediaUri = MediaStore.Files.getContentUri("external");
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + File.separator + "OplusDragAndDrop");
        contentValues.put("_display_name", imgSrcHash + OplusUxIconConstants.IconLoader.PNG_REG);
        contentValues.put("title", "OplusDragAndDrop");
        Uri insertedUri = context.getContentResolver().insert(mediaUri, contentValues);
        Bitmap bitmap = null;
        try {
            try {
                inputStream = new URL(src).openStream();
            } catch (IOException e) {
                e = e;
                throw new RuntimeException(e);
            }
            try {
                try {
                    if (inputStream != null) {
                        try {
                            OutputStream outputStream = context.getContentResolver().openOutputStream(insertedUri);
                            try {
                                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                try {
                                    byte[] buffer = new byte[1024];
                                    while (true) {
                                        int length = inputStream.read(buffer);
                                        if (length == -1) {
                                            break;
                                        } else {
                                            baos.write(buffer, 0, length);
                                        }
                                    }
                                    baos.flush();
                                    outputStream.write(baos.toByteArray());
                                    bitmap = BitmapFactory.decodeStream(new ByteArrayInputStream(baos.toByteArray()));
                                    baos.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                } finally {
                                }
                            } finally {
                            }
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    view.getViewWrapper().setDragBitmapPathToAttachInfo("/sdcard" + File.separator + Environment.DIRECTORY_DOWNLOADS + File.separator + "OplusDragAndDrop" + File.separator + imgSrcHash + OplusUxIconConstants.IconLoader.PNG_REG);
                    dragTask.accept(ClipData.newUri(context.getContentResolver(), "Image", insertedUri), new OplusViewDragShadowBuilder.Image(view).src(bitmap).scale(this.mScale).touch(touchX, touchY).layout(x, y, width, height));
                } catch (Throwable th) {
                    if (inputStream == null) {
                        throw th;
                    }
                    try {
                        inputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException e3) {
                e = e3;
                throw new RuntimeException(e);
            }
        } catch (IOException e4) {
            e = e4;
        }
    }

    private static void log(String tag, String msg) {
        int strlen = msg.length();
        int start = 0;
        int end = 3000;
        for (int i = 0; i < 1000; i++) {
            if (strlen > end) {
                Log.d(tag, msg.substring(start, end));
                start = end;
                end += 3000;
            } else {
                Log.d(tag, msg.substring(start, strlen));
                return;
            }
        }
    }
}
