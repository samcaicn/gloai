package android.view.viewextract;

import android.app.Activity;
import android.app.ActivityThread;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowManagerGlobal;
import android.widget.TextView;
import com.android.internal.widget.RecyclerView;
import com.oplus.viewextract.ViewExtractSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RecyclerViewExtractHelper {
    private static final String CLASS_NAME_RECYCLER_VIEW = "androidx.recyclerview.widget.RecyclerView";
    private static final String FIELD_NAME_ITEM_VIEW = "itemView";
    private static final String METHOD_NAME_BIND_VIEW_HOLDER = "bindViewHolder";
    private static final String METHOD_NAME_CREATE_VIEW_HOLDER = "createViewHolder";
    private static final String METHOD_NAME_GET_ADAPTER = "getAdapter";
    private static final String METHOD_NAME_GET_ITEM_COUNT = "getItemCount";
    private static final String METHOD_NAME_GET_ITEM_VIEW_TYPE = "getItemViewType";
    private static final String TAG = "RecyclerViewExtractHelper";

    public static void process(OplusViewExtractManager mgr, Bundle bundle, ActivityThread activityThread, IBinder iBinder) {
        Map<View, List<View>> outMap;
        Activity activity;
        Log.d(TAG, "process...");
        String targetClass = bundle.getString(ViewExtractSDK.Request.SPECIFIC_CLASS, "");
        Map<View, List<View>> outMap2 = new HashMap<>();
        Activity activity2 = activityThread.getActivity(iBinder);
        findRecyclerView(activity2, targetClass, outMap2);
        Log.d(TAG, " outMap = " + outMap2 + "  size = " + outMap2.size());
        if (outMap2.isEmpty()) {
            Bundle resultBundle = new Bundle();
            resultBundle.putBoolean("result", false);
            resultBundle.putString("error", "not match recycler view");
            bundle.putBundle("result", resultBundle);
            mgr.reportViewExtractResult(bundle);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ViewExtractSDK.Response.KEY_START_TIME, SystemClock.uptimeMillis());
            jSONObject.put("activity_name", activity2.getComponentName().flattenToString());
            JSONArray jSONArray = new JSONArray();
            Iterator<Map.Entry<View, List<View>>> it = outMap2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<View, List<View>> entry = it.next();
                View rootView = entry.getKey();
                List<View> viewList = entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                Rect rect = new Rect();
                rootView.getBoundsOnScreen(rect);
                jSONObject2.put(ViewExtractSDK.Response.KEY_RECT, rect.flattenToString());
                JSONArray viewArray = new JSONArray();
                for (View view : viewList) {
                    JSONObject recyclerObj = new JSONObject();
                    String targetClass2 = targetClass;
                    try {
                        outMap = outMap2;
                        try {
                            activity = activity2;
                        } catch (JSONException e) {
                            e = e;
                            Bundle resultBundle2 = new Bundle();
                            resultBundle2.putBoolean("result", false);
                            resultBundle2.putString("error", e.getMessage());
                            bundle.putBundle("result", resultBundle2);
                            mgr.reportViewExtractResult(bundle);
                            return;
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                    try {
                        recyclerObj.put("view_name", view.getClass().getName());
                        Rect recyclerRect = new Rect();
                        view.getBoundsOnScreen(recyclerRect);
                        recyclerObj.put(ViewExtractSDK.Response.KEY_RECT, recyclerRect.flattenToString());
                        analyze(view, recyclerObj);
                        viewArray.put(recyclerObj);
                        targetClass = targetClass2;
                        it = it;
                        activity2 = activity;
                        outMap2 = outMap;
                    } catch (JSONException e3) {
                        e = e3;
                        Bundle resultBundle22 = new Bundle();
                        resultBundle22.putBoolean("result", false);
                        resultBundle22.putString("error", e.getMessage());
                        bundle.putBundle("result", resultBundle22);
                        mgr.reportViewExtractResult(bundle);
                        return;
                    }
                }
                jSONObject2.put(ViewExtractSDK.Response.KEY_VIEWS, viewArray);
                jSONArray.put(jSONObject2);
                targetClass = targetClass;
                it = it;
                activity2 = activity2;
                outMap2 = outMap2;
            }
            jSONObject.put(ViewExtractSDK.Response.KEY_WINDOWS, jSONArray);
            jSONObject.put(ViewExtractSDK.Response.KEY_END_TIME, SystemClock.uptimeMillis());
            Bundle resultBundle3 = new Bundle();
            resultBundle3.putBoolean("result", true);
            resultBundle3.putString("text", jSONObject.toString());
            bundle.putBundle("result", resultBundle3);
            mgr.reportViewExtractResult(bundle);
        } catch (JSONException e4) {
            e = e4;
        }
    }

    private static void findRecyclerView(Activity activity, String targetClass, Map<View, List<View>> outMap) {
        if (activity == null) {
            return;
        }
        ArrayList<ViewRootImpl> viewRoots = WindowManagerGlobal.getInstance().getRootViews(activity.getActivityToken());
        Iterator<ViewRootImpl> it = viewRoots.iterator();
        while (it.hasNext()) {
            ViewRootImpl viewRoot = it.next();
            View rootView = viewRoot.getView();
            List<View> viewList = new ArrayList<>();
            if (rootView != null) {
                findRecyclerViewTraversal(rootView, targetClass, viewList);
            }
            if (!viewList.isEmpty()) {
                outMap.put(rootView, viewList);
            }
        }
    }

    private static void findRecyclerViewTraversal(View view, String targetClass, List<View> viewList) {
        if (isViewVisible(view)) {
            if (isRecyclerView(view, targetClass)) {
                viewList.add(view);
                return;
            }
            if (view instanceof ViewGroup) {
                for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                    View child = ((ViewGroup) view).getChildAt(i);
                    findRecyclerViewTraversal(child, targetClass, viewList);
                }
            }
        }
    }

    private static boolean isViewVisible(View view) {
        return view != null && (view.getVisibility() == 0 || view == view.getRootView()) && view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
    }

    private static boolean isRecyclerView(View view, String targetClass) {
        if ((view instanceof RecyclerView) || TextUtils.equals(view.getClass().getName(), targetClass)) {
            return true;
        }
        for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
            if (TextUtils.equals(cls.getName(), CLASS_NAME_RECYCLER_VIEW)) {
                return true;
            }
        }
        return false;
    }

    private static void analyze(View view, JSONObject recyclerObj) throws JSONException {
        Log.d(TAG, "analyze " + view);
        List<View> itemViewList = new ArrayList<>();
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) view;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter == null) {
                Log.w(TAG, "adapter is null.");
                return;
            }
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                int viewType = adapter.getItemViewType(i);
                RecyclerView.ViewHolder viewHolder = adapter.createViewHolder((ViewGroup) view, viewType);
                adapter.bindViewHolder(viewHolder, i);
                View itemView = viewHolder.itemView;
                itemViewList.add(itemView);
            }
        } else {
            try {
                Object adapter2 = Reflect.on(view).method(METHOD_NAME_GET_ADAPTER, new Class[0]).invoke(new Object[0]);
                Log.d(TAG, " adapter = " + adapter2);
                if (adapter2 == null) {
                    Log.w(TAG, "adapter is null.");
                    return;
                }
                int itemCount2 = ((Integer) Reflect.on(adapter2).method(METHOD_NAME_GET_ITEM_COUNT, new Class[0]).invoke(new Object[0])).intValue();
                Log.d(TAG, " itemCount = " + itemCount2);
                for (int i2 = 0; i2 < itemCount2; i2++) {
                    int viewType2 = ((Integer) Reflect.on(adapter2).method(METHOD_NAME_GET_ITEM_VIEW_TYPE, Integer.TYPE).invoke(Integer.valueOf(i2))).intValue();
                    Object viewHolder2 = Reflect.on(adapter2).method(METHOD_NAME_CREATE_VIEW_HOLDER, ViewGroup.class, Integer.TYPE).invoke(view, Integer.valueOf(viewType2));
                    Reflect.on(adapter2).methodWithParamCount(METHOD_NAME_BIND_VIEW_HOLDER, 2).invoke(viewHolder2, Integer.valueOf(i2));
                    View itemView2 = (View) Reflect.on(viewHolder2).field(FIELD_NAME_ITEM_VIEW).get();
                    itemViewList.add(itemView2);
                }
            } catch (ReflectException e) {
                Log.w(TAG, " analyze exception " + e.getMessage());
            }
        }
        JSONArray childrenArray = new JSONArray();
        for (View itemView3 : itemViewList) {
            analyzeViewTraversal(itemView3, childrenArray);
        }
        recyclerObj.put(ViewExtractSDK.Response.KEY_CHILDREN, childrenArray);
    }

    private static void analyzeViewTraversal(View view, JSONArray jSONArray) throws JSONException {
        JSONObject viewObj = new JSONObject();
        viewObj.put("view_name", view.getClass().getName());
        if (view instanceof TextView) {
            viewObj.put("text", ((TextView) view).getText());
        }
        jSONArray.put(viewObj);
        if (view instanceof ViewGroup) {
            JSONArray childrenArray = new JSONArray();
            for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                View child = ((ViewGroup) view).getChildAt(i);
                analyzeViewTraversal(child, childrenArray);
            }
            viewObj.put(ViewExtractSDK.Response.KEY_CHILDREN, childrenArray);
        }
    }
}
