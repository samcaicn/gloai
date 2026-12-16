package cn.teddymobile.free.anteater.rule.trigger.hierarchy;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import cn.teddymobile.free.anteater.logger.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewHierarchyNode {
    private static final String CHILD_INDEX_ARBITRARY = "?";
    private static final String CHILD_INDEX_FIRST = "first";
    private static final String CHILD_INDEX_LAST = "last";
    private static final String CLASS_NAME_ARBITRARY = "?";
    private static final String JSON_FIELD_CHILD_INDEX = "child_index";
    private static final String JSON_FIELD_CLASS_NAME = "class_name";
    private static final String JSON_FIELD_CLASS_NAME_OBFUSCATED = "class_name_obfuscated";
    private static final String TAG = ViewHierarchyNode.class.getSimpleName();
    private final String mChildIndex;
    private final boolean mChildIndexArbitrary;
    private final String mClassName;
    private final boolean mClassNameArbitrary;
    private final boolean mClassNameObfuscated;

    public ViewHierarchyNode(JSONObject nodeObject) throws JSONException {
        this.mClassName = nodeObject.getString(JSON_FIELD_CLASS_NAME);
        this.mChildIndex = nodeObject.getString(JSON_FIELD_CHILD_INDEX);
        this.mClassNameObfuscated = nodeObject.optBoolean(JSON_FIELD_CLASS_NAME_OBFUSCATED, false);
        this.mClassNameArbitrary = this.mClassName.equals("?");
        this.mChildIndexArbitrary = this.mChildIndex.equals("?");
    }

    public String toString() {
        return "ClassName = " + this.mClassName + "\nClassNameObfuscated = " + this.mClassNameObfuscated + "\nChildIndex = " + this.mChildIndex;
    }

    public boolean fitView(View view) {
        boolean result = false;
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ViewGroup parent = (ViewGroup) view.getParent();
            if (this.mClassNameObfuscated || this.mClassNameArbitrary || view.getClass().getName().equals(this.mClassName)) {
                if (this.mChildIndexArbitrary) {
                    result = true;
                } else {
                    Integer indexNumber = null;
                    if (this.mChildIndex.equals(CHILD_INDEX_FIRST)) {
                        indexNumber = 0;
                    } else if (this.mChildIndex.equals(CHILD_INDEX_LAST)) {
                        indexNumber = Integer.valueOf(parent.getChildCount() - 1);
                    } else if (TextUtils.isDigitsOnly(this.mChildIndex)) {
                        indexNumber = Integer.valueOf(Integer.parseInt(this.mChildIndex));
                    } else {
                        Logger.w(TAG, "Unknown child index " + this.mChildIndex);
                    }
                    if (indexNumber != null) {
                        if (indexNumber.intValue() >= 0 && indexNumber.intValue() < parent.getChildCount()) {
                            if (parent.getChildAt(indexNumber.intValue()).equals(view)) {
                                result = true;
                            } else {
                                Logger.w(TAG, "Child is incorrect.");
                                Logger.w(TAG, "Parent = " + parent.getClass().getName());
                                Logger.w(TAG, "Expected = " + view);
                                Logger.w(TAG, "Actual = " + parent.getChildAt(indexNumber.intValue()));
                            }
                        } else {
                            Logger.w(TAG, "Child index is out of bounds.");
                            Logger.w(TAG, "Parent = " + parent.getClass().getName());
                            Logger.w(TAG, "Child = " + view.getClass().getName());
                            Logger.w(TAG, "Index = " + indexNumber + "/" + parent.getChildCount());
                        }
                    }
                }
            } else {
                Logger.w(TAG, "Child class is incorrect.");
                Logger.w(TAG, "Expected = " + this.mClassName + " " + this.mClassNameObfuscated);
                Logger.w(TAG, "Actual = " + view.getClass().getName());
            }
        } else if (view != null) {
            Logger.w(TAG, view.getClass().getName() + " parent is not ViewGroup.");
        } else {
            Logger.w(TAG, "View is null.");
        }
        Logger.i(TAG, getClass().getSimpleName() + " Result = " + result);
        return result;
    }

    public View getView(View view) {
        View result = null;
        if (view instanceof ViewGroup) {
            ViewGroup parent = (ViewGroup) view;
            Integer indexNumber = null;
            if (this.mChildIndex.equals(CHILD_INDEX_FIRST)) {
                indexNumber = 0;
            } else if (this.mChildIndex.equals(CHILD_INDEX_LAST)) {
                indexNumber = Integer.valueOf(parent.getChildCount() - 1);
            } else if (TextUtils.isDigitsOnly(this.mChildIndex)) {
                indexNumber = Integer.valueOf(Integer.parseInt(this.mChildIndex));
            } else {
                Logger.w(TAG, "Unknown child index " + this.mChildIndex);
            }
            if (indexNumber != null) {
                if (indexNumber.intValue() >= 0 && indexNumber.intValue() < parent.getChildCount()) {
                    View child = parent.getChildAt(indexNumber.intValue());
                    if (this.mClassNameObfuscated) {
                        return child;
                    }
                    if (child.getClass().getName().equals(this.mClassName)) {
                        result = child;
                    } else {
                        Integer autoFixIndex = autoFix(parent, this.mClassName);
                        if (autoFixIndex != null) {
                            Logger.w(TAG, "Child class is incorrect.");
                            Logger.w(TAG, "Parent = " + parent.getClass().getName());
                            Logger.w(TAG, "Index = " + this.mChildIndex);
                            Logger.w(TAG, "Expected = " + this.mClassName);
                            Logger.w(TAG, "Actual = " + child.getClass().getName());
                            Logger.w(TAG, "Auto fix index to " + autoFixIndex);
                            result = parent.getChildAt(autoFixIndex.intValue());
                        } else {
                            Logger.w(TAG, "Child class is incorrect.");
                            Logger.w(TAG, "Parent = " + parent.getClass().getName());
                            Logger.w(TAG, "Index = " + this.mChildIndex);
                            Logger.w(TAG, "Expected = " + this.mClassName);
                            Logger.w(TAG, "Actual = " + child.getClass().getName());
                        }
                    }
                } else {
                    Logger.w(TAG, "Child index is out of bounds.");
                    Logger.w(TAG, "Parent = " + parent.getClass().getName());
                    Logger.w(TAG, "Child = " + this.mClassName);
                    Logger.w(TAG, "Index = " + this.mChildIndex + "/" + parent.getChildCount());
                }
            }
        } else if (view != null) {
            Logger.w(TAG, view.getClass().getName() + " parent is not ViewGroup.");
        } else {
            Logger.w(TAG, "View is null.");
        }
        Logger.i(TAG, getClass().getSimpleName() + " Result = " + result);
        return result;
    }

    private Integer autoFix(ViewGroup parent, String className) {
        if (parent != null && className != null) {
            for (int i = 0; i < parent.getChildCount(); i++) {
                View child = parent.getChildAt(i);
                if (child.getClass().getName().equals(className)) {
                    return Integer.valueOf(i);
                }
            }
            return null;
        }
        return null;
    }
}
