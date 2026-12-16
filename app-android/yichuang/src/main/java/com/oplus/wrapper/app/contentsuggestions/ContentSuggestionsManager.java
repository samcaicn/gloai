package com.oplus.wrapper.app.contentsuggestions;

import android.app.contentsuggestions.ContentSuggestionsManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ContentSuggestionsManager {
    public static final String EXTRA_BITMAP = getExtraBitmap();
    private final android.app.contentsuggestions.ContentSuggestionsManager mContentSuggestionsManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ClassificationsCallback {
        void onContentClassificationsAvailable(int i, List<ContentClassification> list);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SelectionsCallback {
        void onContentSelectionsAvailable(int i, List<ContentSelection> list);
    }

    public ContentSuggestionsManager(Context context) {
        this.mContentSuggestionsManager = (android.app.contentsuggestions.ContentSuggestionsManager) context.getSystemService("content_suggestions");
    }

    public void provideContextImage(Bitmap bitmap, Bundle imageContextRequestExtras) {
        this.mContentSuggestionsManager.provideContextImage(bitmap, imageContextRequestExtras);
    }

    public void provideContextImage(int taskId, Bundle imageContextRequestExtras) {
        this.mContentSuggestionsManager.provideContextImage(taskId, imageContextRequestExtras);
    }

    public void suggestContentSelections(SelectionsRequest request, Executor callbackExecutor, SelectionsCallback callback) {
        SelectionsCallbackDelegate selectionsCallback = new SelectionsCallbackDelegate(callback);
        this.mContentSuggestionsManager.suggestContentSelections(request.getSelectionsRequest(), callbackExecutor, selectionsCallback);
    }

    public void classifyContentSelections(ClassificationsRequest request, Executor callbackExecutor, ClassificationsCallback callback) {
        ClassificationsCallbackDelegate classificationsCallback = new ClassificationsCallbackDelegate(callback);
        this.mContentSuggestionsManager.classifyContentSelections(request.getClassificationsRequest(), callbackExecutor, classificationsCallback);
    }

    public void notifyInteraction(String requestId, Bundle interaction) {
        this.mContentSuggestionsManager.notifyInteraction(requestId, interaction);
    }

    private static String getExtraBitmap() {
        return "android.contentsuggestions.extra.BITMAP";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class SelectionsCallbackDelegate implements ContentSuggestionsManager.SelectionsCallback {
        private final SelectionsCallback mCallback;

        public SelectionsCallbackDelegate(SelectionsCallback callback) {
            this.mCallback = callback;
        }

        public void onContentSelectionsAvailable(int statusCode, List<android.app.contentsuggestions.ContentSelection> selections) {
            List<ContentSelection> delegateSelections = new ArrayList<>(selections.size());
            for (android.app.contentsuggestions.ContentSelection selection : selections) {
                delegateSelections.add(new ContentSelection(selection));
            }
            this.mCallback.onContentSelectionsAvailable(statusCode, delegateSelections);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class ClassificationsCallbackDelegate implements ContentSuggestionsManager.ClassificationsCallback {
        private final ClassificationsCallback mCallback;

        public ClassificationsCallbackDelegate(ClassificationsCallback callback) {
            this.mCallback = callback;
        }

        public void onContentClassificationsAvailable(int statusCode, List<android.app.contentsuggestions.ContentClassification> classifications) {
            List<ContentClassification> delegateClassifications = new ArrayList<>(classifications.size());
            for (android.app.contentsuggestions.ContentClassification classification : classifications) {
                delegateClassifications.add(new ContentClassification(classification));
            }
            this.mCallback.onContentClassificationsAvailable(statusCode, delegateClassifications);
        }
    }
}
