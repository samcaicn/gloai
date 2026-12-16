package com.android.ttcjpaysdk.base.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayTestUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/base/utils/CJPayTestUtils;", "", "()V", "checkSetValue", "", "obj", "whiteList", "", "", "logError", "", "field", "Ljava/lang/reflect/Field;", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayTestUtils {
    public static final CJPayTestUtils INSTANCE = new CJPayTestUtils();

    private CJPayTestUtils() {
    }

    public final boolean checkSetValue(Object obj, List<String> whiteList) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(whiteList, List.class, "com.byted.broadcast.lite");
        l.d(obj, "obj");
        l.d(list, "whiteList");
        try {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            new ArrayList();
            l.b(declaredFields, "fields");
            for (Field field : declaredFields) {
                l.b(field, "field");
                if (!list.contains(field.getName())) {
                    Object obj2 = field.get(obj);
                    Class<?> type = field.getType();
                    l.b(type, "type");
                    if (type.isPrimitive()) {
                        String obj3 = obj2.toString();
                        if (l.a(obj3, "0") || l.a(obj3, "false") || l.a(obj3, "0.0")) {
                            logError(obj, field);
                            return false;
                        }
                    } else {
                        if (obj2 == null) {
                            logError(obj, field);
                            return false;
                        }
                        if (String.class.isAssignableFrom(type)) {
                            if (((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                                logError(obj, field);
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    private final void logError(Object obj, Field field) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj.getClass().getSimpleName());
        sb.append(" 中存在变量没有赋值, 变量名是 ");
        sb.append(field.getName());
        sb.append(", 类型是 ");
        Class<?> type = field.getType();
        l.b(type, "field.type");
        sb.append(type.getSimpleName());
        System.out.println((Object) sb.toString());
    }
}
