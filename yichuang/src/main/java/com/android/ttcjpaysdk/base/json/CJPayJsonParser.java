package com.android.ttcjpaysdk.base.json;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayJsonParser {
    private static final String TAG = "CJPayJsonParser";

    public static <T extends CJPayObject> T fromJson(String str, Class<T> cls) {
        try {
            return (T) fromJson(new JSONObject(str), cls);
        } catch (Exception e) {
            Log.d(TAG, cls.getName() + " Parser error: ", e);
            return (T) createObject(cls);
        }
    }

    public static <T extends CJPayObject> T fromJson(JSONObject jSONObject, Class<T> cls) {
        Field[] fields;
        T t = (T) createObject(cls);
        if (t != null && jSONObject != null && (fields = getFields(cls)) != null && fields.length > 0) {
            for (Field field : fields) {
                if (!Modifier.isFinal(field.getModifiers())) {
                    try {
                        field.setAccessible(true);
                        Class<?> type = field.getType();
                        if (type.isPrimitive()) {
                            Object opt = jSONObject.opt(field.getName());
                            if (isNotNull(opt)) {
                                field.set(t, opt);
                            }
                        } else if (List.class.isAssignableFrom(type)) {
                            ArrayList arrayList = new ArrayList();
                            Class cls2 = (Class) ZeusTransformUtils.preCheckCast(((ParameterizedType) ZeusTransformUtils.preCheckCast(field.getGenericType(), ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments()[0], Class.class, "com.byted.broadcast.lite");
                            JSONArray optJSONArray = jSONObject.optJSONArray(field.getName());
                            if (isNotNull(optJSONArray)) {
                                for (int i = 0; i < optJSONArray.length(); i++) {
                                    JSONArray optJSONArray2 = jSONObject.optJSONArray(field.getName());
                                    if (isNotNull(optJSONArray2)) {
                                        JSONObject optJSONObject = optJSONArray2.optJSONObject(i);
                                        if (isNotNull(optJSONObject)) {
                                            CJPayObject fromJson = fromJson(optJSONObject, (Class<CJPayObject>) cls2);
                                            if (isNotNull(fromJson)) {
                                                ((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite")).add(fromJson);
                                            }
                                        } else {
                                            Object opt2 = optJSONArray2.opt(i);
                                            if (isNotNull(opt2)) {
                                                ((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite")).add(opt2);
                                            }
                                        }
                                    }
                                }
                                field.set(t, arrayList);
                            }
                        } else if (Map.class.isAssignableFrom(type)) {
                            HashMap hashMap = new HashMap();
                            JSONObject optJSONObject2 = jSONObject.optJSONObject(field.getName());
                            if (isNotNull(optJSONObject2)) {
                                Iterator<String> keys = optJSONObject2.keys();
                                while (keys.hasNext()) {
                                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(str, optJSONObject2.optString(str));
                                }
                                field.set(t, hashMap);
                            }
                        } else if (String.class.isAssignableFrom(type)) {
                            Object opt3 = jSONObject.opt(field.getName());
                            if (isNotNull(opt3)) {
                                field.set(t, opt3);
                            }
                        } else if (JSONObject.class.isAssignableFrom(type)) {
                            Object opt4 = jSONObject.opt(field.getName());
                            if (isNotNull(opt4)) {
                                field.set(t, opt4);
                            }
                        } else if (CJPayObject.class.isAssignableFrom(type)) {
                            Object opt5 = jSONObject.opt(field.getName());
                            if (isNotNull(opt5) && ZeusTransformUtils.instanceOf(opt5, JSONObject.class)) {
                                CJPayObject fromJson2 = fromJson((JSONObject) ZeusTransformUtils.preCheckCast(opt5, JSONObject.class, "com.byted.broadcast.lite"), (Class<CJPayObject>) type);
                                if (isNotNull(fromJson2)) {
                                    field.set(t, fromJson2);
                                }
                            } else if (isNotNull(opt5) && ZeusTransformUtils.instanceOf(opt5, String.class)) {
                                CJPayObject fromJson3 = fromJson((String) ZeusTransformUtils.preCheckCast(opt5, String.class, "com.byted.broadcast.lite"), (Class<CJPayObject>) type);
                                if (isNotNull(fromJson3)) {
                                    field.set(t, fromJson3);
                                }
                            }
                        }
                    } catch (Exception e) {
                        if (field != null) {
                            Log.e(TAG, cls.getName() + " Parser error: fieldName = " + field.getName(), e);
                        }
                    }
                }
            }
        }
        return t;
    }

    public static <T extends CJPayObject> JSONObject toJsonObject(T t) {
        CJPayObject cJPayObject = (CJPayObject) ZeusTransformUtils.wrapperContextForParams(t, CJPayObject.class, "com.byted.broadcast.lite");
        if (cJPayObject == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Field[] declaredFields = getDeclaredFields(cJPayObject.getClass());
        if (declaredFields == null || declaredFields.length == 0) {
            return null;
        }
        try {
            for (Field field : declaredFields) {
                field.setAccessible(true);
                if (field.getAnnotation(CJPayIgnore.class) == null) {
                    Class<?> type = field.getType();
                    Object obj = field.get(cJPayObject);
                    String name = field.getName();
                    if (!type.isPrimitive() && !type.equals(String.class)) {
                        if (List.class.isAssignableFrom(type)) {
                            Class cls = (Class) ZeusTransformUtils.preCheckCast(((ParameterizedType) ZeusTransformUtils.preCheckCast(field.getGenericType(), ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments()[0], Class.class, "com.byted.broadcast.lite");
                            if (CJPayObject.class.isAssignableFrom(cls)) {
                                JSONArray jSONArray = new JSONArray();
                                Iterator it = ((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite")).iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(it.next(), CJPayObject.class, "com.byted.broadcast.lite")));
                                }
                                jSONObject.put(name, jSONArray);
                            } else if (cls.isPrimitive() || cls.equals(String.class)) {
                                JSONArray jSONArray2 = new JSONArray();
                                Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite")).iterator();
                                while (it2.hasNext()) {
                                    jSONArray2.put(it2.next());
                                }
                                jSONObject.put(name, jSONArray2);
                            }
                        } else if (Map.class.isAssignableFrom(type)) {
                            Type[] actualTypeArguments = ((ParameterizedType) ZeusTransformUtils.preCheckCast(field.getGenericType(), ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments();
                            if (actualTypeArguments[0].equals(String.class) && actualTypeArguments[1].equals(String.class)) {
                                JSONObject jSONObject2 = new JSONObject();
                                Iterator it3 = ((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
                                    jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                                }
                                if (jSONObject2.keys().hasNext()) {
                                    jSONObject.put(name, jSONObject2);
                                }
                            }
                        } else if (CJPayObject.class.isAssignableFrom(type)) {
                            jSONObject.put(name, toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(obj, CJPayObject.class, "com.byted.broadcast.lite")));
                        } else if (JSONObject.class.isAssignableFrom(type)) {
                            jSONObject.put(name, obj);
                        }
                    }
                    jSONObject.put(name, obj);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean isNotNull(Object obj) {
        return (obj == null || "null".equals(obj.toString())) ? false : true;
    }

    private static <T extends CJPayObject> Field[] getFields(Class<T> cls) {
        try {
            return cls.getFields();
        } catch (Exception e) {
            Log.e(TAG, cls.getName() + " Parser error: ", e);
            return null;
        }
    }

    private static <T extends CJPayObject> Field[] getDeclaredFields(Class<T> cls) {
        try {
            return cls.getDeclaredFields();
        } catch (Exception e) {
            Log.e(TAG, cls.getName() + " Parser error: ", e);
            return null;
        }
    }

    private static <T extends CJPayObject> T createObject(Class<T> cls) {
        try {
            return (T) ZeusTransformUtils.preCheckCast(cls.newInstance(), CJPayObject.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            Log.e(TAG, cls.getName() + " Parser error: ", e);
            return null;
        }
    }
}
