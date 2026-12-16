package com.bytedance.android.live.browser.debug;

import android.net.Uri;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridTypeParam;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: SchemaCheck.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/browser/debug/SchemaCheck;", "", "()V", "commonNameKeyList", "", "", "lynxNameKeyList", "popHybridNameKeyList", "webHybridNameKeyList", "getCheckList", "hybridTypeParam", "Lcom/bytedance/android/live/schema/convert/HybridTypeParam;", "getErrorSchemaKey", "", "originSchema", "isLynx", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SchemaCheck {

    /* renamed from: a, reason: collision with root package name */
    public static final SchemaCheck f2453a = new SchemaCheck();

    /* renamed from: b, reason: collision with root package name */
    private static List<String> f2454b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private static List<String> f2455c = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private static List<String> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private static List<String> e = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    static {
        Field[] declaredFields = BaseHybridParamVo.class.getDeclaredFields();
        l.b(declaredFields, "serializedNameList");
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length) {
                break;
            }
            SerializedName serializedName = (SerializedName) ZeusTransformUtils.preCheckCast(declaredFields[i].getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
            if (serializedName != null) {
                str = serializedName.value();
            }
            f2454b.add(String.valueOf(str));
            i++;
        }
        Field[] declaredFields2 = LynxHybridParamVo.class.getDeclaredFields();
        l.b(declaredFields2, "lynxSerializedNameList");
        for (Field field : declaredFields2) {
            SerializedName serializedName2 = (SerializedName) ZeusTransformUtils.preCheckCast(field.getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
            f2455c.add(String.valueOf(serializedName2 != null ? serializedName2.value() : null));
        }
        Field[] declaredFields3 = PopupHybridParamVo.class.getDeclaredFields();
        l.b(declaredFields3, "popupSerializedNameList");
        for (Field field2 : declaredFields3) {
            SerializedName serializedName3 = (SerializedName) ZeusTransformUtils.preCheckCast(field2.getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
            d.add(String.valueOf(serializedName3 != null ? serializedName3.value() : null));
        }
        Field[] declaredFields4 = PopupHybridParamVo.class.getDeclaredFields();
        l.b(declaredFields4, "webSerializedNameList");
        for (Field field3 : declaredFields4) {
            SerializedName serializedName4 = (SerializedName) ZeusTransformUtils.preCheckCast(field3.getAnnotation(SerializedName.class), SerializedName.class, "com.byted.broadcast.lite");
            e.add(String.valueOf(serializedName4 != null ? serializedName4.value() : null));
        }
    }

    private SchemaCheck() {
    }

    @JvmStatic
    public static final List<String> a(String str, boolean z) {
        HybridType hybridType;
        HybridUiType hybridUiType;
        PopupGraType popupGraType;
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (str != null) {
            Uri parse = Uri.parse(str);
            String queryParameter = parse.getQueryParameter("type");
            String queryParameter2 = parse.getQueryParameter("gravity");
            if (z) {
                hybridType = HybridType.Lynx;
            } else {
                hybridType = HybridType.H5;
            }
            if (l.a(queryParameter, "popup")) {
                hybridUiType = HybridUiType.POPUP;
            } else {
                hybridUiType = HybridUiType.FULLSCREEN;
            }
            if (l.a(queryParameter2, "bottom")) {
                popupGraType = PopupGraType.BOTTOM;
            } else {
                popupGraType = PopupGraType.OTHER;
            }
            HybridTypeParam hybridTypeParam = new HybridTypeParam(hybridType, hybridUiType, popupGraType);
            a.c("checkSchema", "originSchema: " + str);
            l.b(parse, "uri");
            String query = parse.getQuery();
            List b2 = query != null ? n.b((CharSequence) ZeusTransformUtils.preCheckCast(query, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"&"}, false, 0, 6, (Object) null) : null;
            if (b2 != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"), new String[]{"="}, false, 0, 6, (Object) null).get(0), String.class, "com.byted.broadcast.lite");
                    if (!f2453a.a(hybridTypeParam).contains(str2) && (!l.a(str2, "type")) && (!l.a(str2, "gravity"))) {
                        list.add(str2);
                        a.c("checkSchema", "不认识的key: " + str2);
                    }
                }
            }
        }
        return list;
    }

    private final List<String> a(HybridTypeParam hybridTypeParam) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        int i = e.f2456a[hybridTypeParam.getF4268b().ordinal()];
        if (i == 1) {
            list.addAll((Collection) ZeusTransformUtils.preCheckCast(f2454b, Collection.class, "com.byted.broadcast.lite"));
            list.addAll((Collection) ZeusTransformUtils.preCheckCast(d, Collection.class, "com.byted.broadcast.lite"));
            if (hybridTypeParam.getF4267a() == HybridType.Lynx) {
                list.addAll((Collection) ZeusTransformUtils.preCheckCast(f2455c, Collection.class, "com.byted.broadcast.lite"));
            } else {
                list.addAll((Collection) ZeusTransformUtils.preCheckCast(e, Collection.class, "com.byted.broadcast.lite"));
            }
        } else if (i == 2) {
            list.addAll((Collection) ZeusTransformUtils.preCheckCast(f2454b, Collection.class, "com.byted.broadcast.lite"));
            if (hybridTypeParam.getF4267a() == HybridType.Lynx) {
                list.addAll((Collection) ZeusTransformUtils.preCheckCast(f2455c, Collection.class, "com.byted.broadcast.lite"));
            } else {
                list.addAll((Collection) ZeusTransformUtils.preCheckCast(e, Collection.class, "com.byted.broadcast.lite"));
            }
        }
        return list;
    }
}
