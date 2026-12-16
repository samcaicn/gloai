package cn.teddymobile.free.anteater.rule.attribute.reflection;

import android.text.TextUtils;
import cn.teddymobile.free.anteater.logger.Logger;
import cn.teddymobile.free.anteater.rule.attribute.intent.Attribute;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ObjectNode {
    private static final String CLASS_NAME_ARBITRARY = "?";
    private static final String JSON_FIELD_ALIAS = "alias";
    private static final String JSON_FIELD_ATTRIBUTE_LIST = "attribute_list";
    private static final String JSON_FIELD_CAPTURE_PATTERN = "capture_pattern";
    private static final String JSON_FIELD_CLASS_NAME = "class_name";
    private static final String JSON_FIELD_CLASS_NAME_OBFUSCATED = "class_name_obfuscated";
    private static final String JSON_FIELD_FIELD_INDEX = "field_index";
    private static final String JSON_FIELD_FIELD_NAME = "field_name";
    private static final String JSON_FIELD_FIELD_NAME_OBFUSCATED = "field_name_obfuscated";
    private static final String JSON_FIELD_LEAF = "leaf";
    private static final String JSON_FIELD_PARENT_FIELD_COUNT = "parent_field_count";
    private static final String TAG = ObjectNode.class.getSimpleName();
    private static final String TAG_ARRAY_FOREACH = "foreach";
    private static final String TAG_CONTEXT = "context";
    private static final String TAG_MAP = "map";
    private static final String TAG_ON_CLICK_LISTENER = "onClickListener";
    private static final String TAG_SUPER_CLASS = "super";
    private final String mAlias;
    private final List<Attribute> mAttributeList;
    private final String mCapturePattern;
    private final String mClassName;
    private final boolean mClassNameArbitrary;
    private final boolean mClassNameObfuscated;
    private final int mFieldIndex;
    private final String mFieldName;
    private final boolean mFieldNameObfuscated;
    private final List<ObjectNode> mLeafList = new ArrayList();
    private final int mParentFieldCount;

    public ObjectNode(JSONObject nodeObject) throws JSONException {
        this.mFieldName = nodeObject.getString(JSON_FIELD_FIELD_NAME);
        this.mClassName = nodeObject.getString(JSON_FIELD_CLASS_NAME);
        this.mFieldIndex = nodeObject.optInt(JSON_FIELD_FIELD_INDEX, -1);
        this.mParentFieldCount = nodeObject.optInt(JSON_FIELD_PARENT_FIELD_COUNT, -1);
        this.mFieldNameObfuscated = nodeObject.optBoolean(JSON_FIELD_FIELD_NAME_OBFUSCATED, false);
        this.mClassNameObfuscated = nodeObject.optBoolean(JSON_FIELD_CLASS_NAME_OBFUSCATED, false);
        this.mClassNameArbitrary = this.mClassName.equals(CLASS_NAME_ARBITRARY);
        JSONArray leafArray = nodeObject.optJSONArray(JSON_FIELD_LEAF);
        if (leafArray != null) {
            for (int i = 0; i < leafArray.length(); i++) {
                this.mLeafList.add(new ObjectNode(leafArray.getJSONObject(i)));
            }
        }
        this.mAttributeList = new ArrayList();
        JSONArray attributeArray = nodeObject.optJSONArray(JSON_FIELD_ATTRIBUTE_LIST);
        if (attributeArray != null) {
            for (int i2 = 0; i2 < attributeArray.length(); i2++) {
                this.mAttributeList.add(new Attribute(attributeArray.getJSONObject(i2)));
            }
        }
        this.mAlias = nodeObject.optString(JSON_FIELD_ALIAS, null);
        this.mCapturePattern = nodeObject.optString(JSON_FIELD_CAPTURE_PATTERN, null);
    }

    public String toString() {
        return "FieldName = " + this.mFieldName + "\nClassName = " + this.mClassName + "\nFieldIndex = " + this.mFieldIndex + "\nParentFieldCount = " + this.mParentFieldCount + "\nFieldNameObfuscated = " + this.mFieldNameObfuscated + "\nClassNameObfuscated = " + this.mClassNameObfuscated + "\nAlias = " + this.mAlias;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x068a A[Catch: IllegalAccessException | NoSuchFieldException -> 0x0740, TryCatch #6 {IllegalAccessException | NoSuchFieldException -> 0x0740, blocks: (B:166:0x0609, B:168:0x0612, B:170:0x0624, B:172:0x062d, B:184:0x0641, B:185:0x067f, B:189:0x0685, B:191:0x068a, B:193:0x068e, B:195:0x0693, B:196:0x06a8, B:197:0x06eb, B:198:0x0666, B:199:0x066f), top: B:165:0x0609 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06eb A[Catch: IllegalAccessException | NoSuchFieldException -> 0x0740, TRY_LEAVE, TryCatch #6 {IllegalAccessException | NoSuchFieldException -> 0x0740, blocks: (B:166:0x0609, B:168:0x0612, B:170:0x0624, B:172:0x062d, B:184:0x0641, B:185:0x067f, B:189:0x0685, B:191:0x068a, B:193:0x068e, B:195:0x0693, B:196:0x06a8, B:197:0x06eb, B:198:0x0666, B:199:0x066f), top: B:165:0x0609 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0824  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair<java.lang.String, java.lang.Object> extractAttribute(java.lang.Object r22, java.lang.Class<?> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.teddymobile.free.anteater.rule.attribute.reflection.ObjectNode.extractAttribute(java.lang.Object, java.lang.Class):android.util.Pair");
    }

    private boolean isCustomTag(String fieldName) {
        return fieldName != null && fieldName.startsWith("[") && fieldName.endsWith("]");
    }

    private int stringToInt(String string) {
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            Logger.w(TAG, e.getMessage());
            return -1;
        }
    }

    private Object autoFix(Object object, Class<?> clazz, String className) throws IllegalAccessException {
        Field[] allFields = clazz.getDeclaredFields();
        for (Field field : allFields) {
            field.setAccessible(true);
            Object value = field.get(object);
            if (value != null && value.getClass().getName().equals(className)) {
                return value;
            }
        }
        return null;
    }

    private boolean checkObjectNonNull(Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                return !TextUtils.isEmpty((String) obj);
            }
            return true;
        }
        return false;
    }
}
