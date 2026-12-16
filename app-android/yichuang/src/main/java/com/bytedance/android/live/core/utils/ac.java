package com.bytedance.android.live.core.utils;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: JsonUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ac {

    /* renamed from: a, reason: collision with root package name */
    private static JsonParser f3602a = new JsonParser();

    public static String a(Object obj) throws JsonParseException {
        if (obj == null) {
            return "";
        }
        try {
            return GsonHelper.get().toJson(obj);
        } catch (Throwable th) {
            throw new JsonParseException(th);
        }
    }

    public static <T> T a(String str, Class<T> cls) throws JsonParseException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, cls);
        } catch (Throwable th) {
            throw new JsonParseException(th);
        }
    }

    public static <T> T a(String str, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        if (str == null) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, type2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
