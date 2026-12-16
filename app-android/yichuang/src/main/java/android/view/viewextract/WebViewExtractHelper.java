package android.view.viewextract;

import android.app.Activity;
import android.app.ActivityThread;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowManagerGlobal;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.oplus.viewextract.ViewExtractSDK;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WebViewExtractHelper {
    private static final String CLASS_NAME_WEBVIEW_0 = "WebView";
    private static final String CLASS_NAME_WEBVIEW_1 = "Webview";
    private static final String KEY_MAX_BATCH = "max";
    private static final String METHOD_NAME_EVALUATE_JS = "evaluateJavascript";
    private static final String TAG = "WebViewExtractHelper";
    private static Map<Bundle, ArrayList<String>> sBatchMap = new HashMap();

    public static void process(final OplusViewExtractManager mgr, final Bundle bundle, ActivityThread activityThread, IBinder iBinder) {
        Log.d(TAG, "process...");
        String targetClass = bundle.getString(ViewExtractSDK.Request.SPECIFIC_CLASS, "");
        String evaluateJs = bundle.getString(ViewExtractSDK.Request.EVALUATE_JS, "");
        List<View> outList = new ArrayList<>();
        Activity activity = activityThread.getActivity(iBinder);
        findWebView(activity, targetClass, evaluateJs, outList);
        Log.d(TAG, "targetClass = " + targetClass + "; outList = " + outList + "  size = " + outList.size());
        if (outList.isEmpty()) {
            Bundle resultBundle = new Bundle();
            resultBundle.putBoolean("result", false);
            resultBundle.putString("error", "not match webview");
            bundle.putBundle("result", resultBundle);
            mgr.reportViewExtractResult(bundle);
            return;
        }
        int resultType = bundle.getInt(ViewExtractSDK.Request.RESULT_TYPE, 1);
        Log.d(TAG, "resultType = " + resultType + "; evaluateJs = " + evaluateJs);
        if (outList.size() > 1) {
            bundle.putInt(KEY_MAX_BATCH, outList.size());
            sBatchMap.put(bundle, new ArrayList<>());
        }
        for (View targetView : outList) {
            switch (resultType) {
                case 0:
                    getDocumentHTML(targetView, evaluateJs, new Consumer() { // from class: android.view.viewextract.WebViewExtractHelper$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WebViewExtractHelper.reportBatchJsResult(OplusViewExtractManager.this, bundle, (String) obj);
                        }
                    });
                    break;
                case 1:
                    getLeafNodes(targetView, evaluateJs, new Consumer() { // from class: android.view.viewextract.WebViewExtractHelper$$ExternalSyntheticLambda1
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WebViewExtractHelper.reportBatchJsResult(OplusViewExtractManager.this, bundle, (String) obj);
                        }
                    });
                    break;
                case 2:
                    getNodes(targetView, evaluateJs, new Consumer() { // from class: android.view.viewextract.WebViewExtractHelper$$ExternalSyntheticLambda2
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            WebViewExtractHelper.reportBatchJsResult(OplusViewExtractManager.this, bundle, (String) obj);
                        }
                    });
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportBatchJsResult(OplusViewExtractManager mgr, Bundle bundle, String content) {
        ArrayList<String> list = sBatchMap.get(bundle);
        if (list == null) {
            reportJsResult(mgr, bundle, content);
            return;
        }
        int max = bundle.getInt(KEY_MAX_BATCH);
        list.add(content);
        if (list.size() >= max) {
            bundle.remove(KEY_MAX_BATCH);
            sBatchMap.remove(bundle);
            JSONArray jsonArray = new JSONArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String str = it.next();
                jsonArray.put(str);
            }
            reportJsResult(mgr, bundle, jsonArray.toString());
        }
    }

    private static void reportJsResult(OplusViewExtractManager mgr, Bundle bundle, String content) {
        Log.d(TAG, "reportJsResult content.len = " + (content != null ? content.length() : -1) + "; content = " + content);
        Bundle resultBundle = new Bundle();
        if (TextUtils.isEmpty(content)) {
            resultBundle.putBoolean("result", false);
            resultBundle.putString("error", "evaluate js result is null");
        } else {
            resultBundle.putBoolean("result", true);
            ParcelFileDescriptor pfd = (ParcelFileDescriptor) bundle.getParcelable(ViewExtractSDK.Request.PARCEL_FILE_DESCRIPTOR, ParcelFileDescriptor.class);
            FileDescriptor fd = pfd.getFileDescriptor();
            try {
                FileOutputStream fos = new FileOutputStream(fd);
                try {
                    fos.write(content.getBytes(StandardCharsets.UTF_8));
                    fos.close();
                } finally {
                }
            } catch (IOException e) {
            }
        }
        bundle.putBundle("result", resultBundle);
        mgr.reportViewExtractResult(bundle);
    }

    private static void findWebView(Activity activity, String targetClass, String evaluateJsMethod, List<View> outList) {
        if (activity == null) {
            return;
        }
        ArrayList<ViewRootImpl> viewRoots = WindowManagerGlobal.getInstance().getRootViews(activity.getActivityToken());
        Iterator<ViewRootImpl> it = viewRoots.iterator();
        while (it.hasNext()) {
            ViewRootImpl viewRoot = it.next();
            View rootView = viewRoot.getView();
            if (rootView != null) {
                findWebViewTraversal(rootView, targetClass, evaluateJsMethod, outList);
            }
        }
    }

    private static void findWebViewTraversal(View view, String targetClass, String evaluateJsMethod, List<View> outList) {
        if (view.isVisibleToUser()) {
            if (isWebView(view, targetClass, evaluateJsMethod)) {
                outList.add(view);
                return;
            }
            if (view instanceof ViewGroup) {
                for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                    View child = ((ViewGroup) view).getChildAt(i);
                    findWebViewTraversal(child, targetClass, evaluateJsMethod, outList);
                }
            }
        }
    }

    private static boolean isWebView(View view, String targetClass, String evaluateJsMethod) {
        if ((view instanceof WebView) || TextUtils.equals(view.getClass().getName(), targetClass)) {
            return true;
        }
        if (!view.getClass().getSimpleName().contains(CLASS_NAME_WEBVIEW_0) && !view.getClass().getSimpleName().contains(CLASS_NAME_WEBVIEW_1)) {
            return false;
        }
        String evaluateJsMethodStr = TextUtils.isEmpty(evaluateJsMethod) ? METHOD_NAME_EVALUATE_JS : evaluateJsMethod;
        try {
            Reflect.on(view).methodWithParamCount(evaluateJsMethodStr, 2);
            return true;
        } catch (ReflectException e) {
            return false;
        }
    }

    private static void getDocumentHTML(View view, String evaluateJsMethod, Consumer<String> consumer) {
        evaluateJs(view, evaluateJsMethod, "javascript:(function() {  var arrays = new Array();  var index = 0;  arrays[index++] = window.location.href;  arrays[index++] = document.documentElement.outerHTML;  return arrays;})();", consumer);
    }

    private static void getLeafNodes(View view, String evaluateJsMethod, Consumer<String> consumer) {
        evaluateJs(view, evaluateJsMethod, "javascript:(function() {  let allNodes = document.querySelectorAll('*');  let leafNodes = Array.from(allNodes).filter(node => {    if(node.firstElementChild) return false;    let rect = node.getBoundingClientRect();    return (rect.width > 0 && rect.height > 0);  });  let nodes = leafNodes;  var arrays = new Array();  var index = 0;  arrays[index++] = window.location.href;  arrays[index++] = document.body.innerText;  for (let i = 0; i < nodes.length; i++) {      var j = 0;      var array = new Array();      array[j++] = nodes[i].tagName;      array[j++] = nodes[i].textContent;      array[j++] = nodes[i].src;      var rect = nodes[i].getBoundingClientRect();      array[j++] = Number.parseInt(rect.x);      array[j++] = Number.parseInt(rect.y);      array[j++] = Number.parseInt(rect.width);      array[j++] = Number.parseInt(rect.height);      arrays[index++] = array;  }  return arrays;})();", consumer);
    }

    private static void getNodes(View view, String evaluateJsMethod, Consumer<String> consumer) {
        evaluateJs(view, evaluateJsMethod, "javascript:(function() {  let allNodes = document.querySelectorAll('*');  let nodes = allNodes;  var arrays = new Array();  var index = 0;  arrays[index++] = window.location.href;  arrays[index++] = document.body.innerText;  for (let i = 0; i < nodes.length; i++) {      var j = 0;      var array = new Array();      array[j++] = nodes[i].tagName;      array[j++] = nodes[i].textContent;      array[j++] = nodes[i].src;      var rect = nodes[i].getBoundingClientRect();      array[j++] = Number.parseInt(rect.x);      array[j++] = Number.parseInt(rect.y);      array[j++] = Number.parseInt(rect.width);      array[j++] = Number.parseInt(rect.height);      arrays[index++] = array;  }  return arrays;})();", consumer);
    }

    private static void evaluateJs(View view, String evaluateJsMethod, String script, final Consumer<String> consumer) {
        if (view instanceof WebView) {
            ((WebView) view).evaluateJavascript(script, new ValueCallback() { // from class: android.view.viewextract.WebViewExtractHelper$$ExternalSyntheticLambda3
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    WebViewExtractHelper.lambda$evaluateJs$3(consumer, (String) obj);
                }
            });
            return;
        }
        String evaluateJsMethodStr = TextUtils.isEmpty(evaluateJsMethod) ? METHOD_NAME_EVALUATE_JS : evaluateJsMethod;
        Log.d(TAG, "evaluateJs view = " + view + "; evaluateJsMethodStr = " + evaluateJsMethodStr);
        try {
            Method evaluateJavascriptMethod = Reflect.on(view).methodWithParamCount(evaluateJsMethodStr, 2).getMethod();
            Log.d(TAG, "evaluateJavascriptMethod = " + evaluateJavascriptMethod);
            Class<?> valueCallbackClass = evaluateJavascriptMethod.getParameterTypes()[1];
            Reflect.on(view).setMethod(evaluateJavascriptMethod).invoke(script, Proxy.newProxyInstance(view.getClass().getClassLoader(), new Class[]{valueCallbackClass}, new InvocationHandler() { // from class: android.view.viewextract.WebViewExtractHelper$$ExternalSyntheticLambda4
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    return WebViewExtractHelper.lambda$evaluateJs$4(consumer, obj, method, objArr);
                }
            }));
        } catch (ReflectException e) {
            if (consumer != null) {
                consumer.accept("");
            }
            Log.e(TAG, "evaluateJs err " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$evaluateJs$3(Consumer consumer, String value) {
        if (consumer != null) {
            consumer.accept(value);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$evaluateJs$4(Consumer consumer, Object proxy, Method method, Object[] args) throws Throwable {
        String value;
        if (args == null || args.length != 1 || !(args[0] instanceof String)) {
            value = "";
        } else {
            value = (String) args[0];
        }
        if (consumer != null) {
            consumer.accept(value);
            return null;
        }
        return null;
    }
}
