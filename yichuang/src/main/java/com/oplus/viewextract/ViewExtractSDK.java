package com.oplus.viewextract;

import android.app.assist.AssistStructure;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.view.autofill.AutofillId;
import android.view.viewextract.ViewExtractProxy;
import android.view.viewextract.ViewExtractUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewExtractSDK {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnExtractBitmapCallback extends OnViewExtractCallback {
        @Override // com.oplus.viewextract.ViewExtractSDK.OnViewExtractCallback
        void onExtractBitmap(int i, boolean z, Bundle bundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnExtractBitmapsCallback extends OnViewExtractCallback {
        @Override // com.oplus.viewextract.ViewExtractSDK.OnViewExtractCallback
        void onExtractBitmaps(ArrayMap<Integer, Boolean> arrayMap, Bundle bundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnExtractViewTreeCallback extends OnViewExtractCallback {
        @Override // com.oplus.viewextract.ViewExtractSDK.OnViewExtractCallback
        void onViewAssistStructureCallBack(AssistStructure assistStructure);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Request {
        public static final String EVALUATE_JS = "evaluate_js";
        public static final String PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";
        public static final String RESULT_TYPE = "resultType";
        public static final int RESULT_TYPE_ALL_NODES = 2;
        public static final int RESULT_TYPE_HTML = 0;
        public static final int RESULT_TYPE_LEAF_NODES = 1;
        public static final String SPECIFIC_CLASS = "specific_class";
        public static final String SPECIFIC_VIEW_TYPE = "specific_type";
        public static final int VIEW_TYPE_RECYCLER = 1;
        public static final int VIEW_TYPE_WEB = 0;

        public static void putSpecificViewType(Bundle bundle, int viewType) {
            if (bundle == null) {
                return;
            }
            bundle.putInt(SPECIFIC_VIEW_TYPE, viewType);
        }

        public static void putSpecificClassName(Bundle bundle, String className) {
            if (bundle == null) {
                return;
            }
            bundle.putString(SPECIFIC_CLASS, className);
        }

        public static void putEvaluateJs(Bundle bundle, String methodName) {
            if (bundle == null) {
                return;
            }
            bundle.putString(EVALUATE_JS, methodName);
        }

        public static void putResultType(Bundle bundle, int resultType) {
            if (bundle == null) {
                return;
            }
            bundle.putInt(RESULT_TYPE, resultType);
        }

        public static void putParcelFileDescriptor(Bundle bundle, Parcelable fileDescriptor) {
            if (bundle == null) {
                return;
            }
            bundle.putParcelable(PARCEL_FILE_DESCRIPTOR, fileDescriptor);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Response {
        public static final String ERROR = "error";
        public static final String KEY_ACTIVITY_NAME = "activity_name";
        public static final String KEY_CHILDREN = "children";
        public static final String KEY_END_TIME = "end_time";
        public static final String KEY_RECT = "rect";
        public static final String KEY_START_TIME = "start_time";
        public static final String KEY_VIEWS = "views";
        public static final String KEY_VIEW_NAME = "view_name";
        public static final String KEY_VIEW_TEXT = "text";
        public static final String KEY_WINDOWS = "windows";
        public static final String RESULT = "result";
        public static final String TEXT = "text";

        public static Bundle getResultBundle(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return bundle.getBundle("result");
        }

        public static boolean getResult(Bundle resultBundle) {
            if (resultBundle == null) {
                return false;
            }
            return resultBundle.getBoolean("result");
        }

        public static String getErrorInfo(Bundle resultBundle) {
            if (resultBundle == null) {
                return null;
            }
            return resultBundle.getString("error");
        }

        public static String getText(Bundle resultBundle) {
            if (resultBundle == null) {
                return null;
            }
            return resultBundle.getString("text");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnViewExtractCallback {
        default void onHandleAssistData(Bundle bundle) {
        }

        default void onError(int error) {
            ViewExtractUtils.e(ViewExtractProxy.Error.toString(error));
        }

        default void onViewAssistStructureCallBack(AssistStructure assistStructure) {
        }

        default void onExtractBitmap(int uniqueId, boolean result, Bundle bundle) {
        }

        default void onExtractBitmaps(ArrayMap<Integer, Boolean> booleanArrayMap, Bundle bundle) {
        }
    }

    public static int getViewUniqueId(AutofillId autofillId) {
        return autofillId.getViewId();
    }

    public static void requestViewExtractTree(OnExtractViewTreeCallback callback, Bundle bundle, String activityName) {
        ViewExtractProxy.requestViewExtractTree(callback, bundle, activityName);
    }

    public static void getBitmapBytViewUniqueId(OnExtractBitmapCallback callback, String activityName, Bundle bundle, int uniqueId, ParcelFileDescriptor parcelFileDescriptor) {
        ViewExtractProxy.getBitmapByViewUid(callback, activityName, bundle, uniqueId, parcelFileDescriptor);
    }

    public static void getBitmapByViewViewUniqueIds(OnExtractBitmapsCallback callback, String activityName, Bundle bundle, ArrayList<Integer> uniqueIds, ArrayList<ParcelFileDescriptor> parcelFileDescriptors) {
        ViewExtractProxy.getBitmapByViewUids(callback, activityName, bundle, uniqueIds, parcelFileDescriptors);
    }

    public static void requestSpecificViewExtract(OnExtractViewTreeCallback callback, Bundle bundle, String activityName) {
        ViewExtractProxy.requestSpecificViewExtract(callback, bundle, activityName);
    }
}
