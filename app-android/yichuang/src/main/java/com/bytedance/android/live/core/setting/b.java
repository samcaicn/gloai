package com.bytedance.android.live.core.setting;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.broadcast.IBroadcastCoreService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ABTestHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    public static List<SettingKey> a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || ((IBroadcastCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastCoreService.class), IBroadcastCoreService.class, "com.byted.broadcast.lite")).getLiveEffectAbHelper() == null) {
            return new ArrayList();
        }
        return a((List<SettingKey>) new ArrayList(((IBroadcastCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastCoreService.class), IBroadcastCoreService.class, "com.byted.broadcast.lite")).getLiveEffectAbHelper().a(context2, true)));
    }

    public static List<SettingKey> a(List<SettingKey> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_EFFECT_SDK_CONFIG.getValue(), String.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                hashMap.put(str2, new SettingKey(str2, jSONObject.opt(str2)));
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                SettingKey settingKey = (SettingKey) ZeusTransformUtils.preCheckCast(it.next(), SettingKey.class, "com.byted.broadcast.lite");
                SettingKey settingKey2 = (SettingKey) ZeusTransformUtils.preCheckCast(hashMap.get(settingKey.getName()), SettingKey.class, "com.byted.broadcast.lite");
                if (settingKey2 != null) {
                    arrayList.add(new SettingKey(settingKey2.getName(), settingKey2.getValue(), settingKey.getDescription()));
                } else {
                    arrayList.add(settingKey);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<SettingKey> a(String[] strArr) {
        if (strArr == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                for (Field field : ZeusTransformUtils.forName(str, "com.byted.broadcast.lite").getFields()) {
                    if (Modifier.isStatic(field.getModifiers())) {
                        Object obj = null;
                        try {
                            obj = field.get(null);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                        }
                        SettingKey a2 = a(obj);
                        if (a2 != null && !TextUtils.isEmpty(n.d(a2))) {
                            arrayList.add(a2);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$b$NiqaOJp-Mm6Km2KqyWYOeh_93mk
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                int a3;
                a3 = b.a((SettingKey) obj2, (SettingKey) obj3);
                return a3;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(SettingKey settingKey, SettingKey settingKey2) {
        return n.c(settingKey).compareTo(n.c(settingKey2));
    }

    private static SettingKey a(Object obj) {
        SettingKey settingKey;
        if (ZeusTransformUtils.instanceOf(obj, SettingKey.class)) {
            return (SettingKey) ZeusTransformUtils.preCheckCast(obj, SettingKey.class, "com.byted.broadcast.lite");
        }
        try {
            Class<?> cls = obj.getClass();
            Field declaredField = cls.getDeclaredField("name");
            declaredField.setAccessible(true);
            String str = (String) ZeusTransformUtils.preCheckCast(declaredField.get(obj), String.class, "com.byted.broadcast.lite");
            Field declaredField2 = cls.getDeclaredField("description");
            declaredField2.setAccessible(true);
            String str2 = (String) ZeusTransformUtils.preCheckCast(declaredField2.get(obj), String.class, "com.byted.broadcast.lite");
            Field declaredField3 = cls.getDeclaredField("defaultValue");
            declaredField3.setAccessible(true);
            Object obj2 = declaredField3.get(obj);
            if (obj2 != null) {
                Field declaredField4 = cls.getDeclaredField("option");
                declaredField4.setAccessible(true);
                settingKey = new SettingKey(str, obj2, str2, (String[]) declaredField4.get(obj));
            } else {
                Field declaredField5 = cls.getDeclaredField("type");
                declaredField5.setAccessible(true);
                settingKey = new SettingKey(str, (Class) ZeusTransformUtils.preCheckCast(declaredField5.get(obj), Class.class, "com.byted.broadcast.lite"), str2);
            }
            return settingKey;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
