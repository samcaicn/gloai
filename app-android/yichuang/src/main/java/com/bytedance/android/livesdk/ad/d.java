package com.bytedance.android.livesdk.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PermissionsHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    private static final Map<String, Integer> a;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put("android.permission.READ_CALENDAR", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_calendar, "string", "ttlive_permissions_calendar")));
        hashMap.put("android.permission.WRITE_CALENDAR", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_calendar, "string", "ttlive_permissions_calendar")));
        hashMap.put("android.permission.CAMERA", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_camera, "string", "ttlive_permissions_camera")));
        hashMap.put("android.permission.ACCESS_COARSE_LOCATION", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_location, "string", "ttlive_permissions_location")));
        hashMap.put("android.permission.ACCESS_FINE_LOCATION", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_location, "string", "ttlive_permissions_location")));
        hashMap.put("android.permission.RECORD_AUDIO", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_record_audio, "string", "ttlive_permissions_record_audio")));
        hashMap.put("android.permission.READ_PHONE_STATE", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_read_phone_status, "string", "ttlive_permissions_read_phone_status")));
        hashMap.put("android.permission.CALL_PHONE", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call, "string", "ttlive_permissions_call")));
        hashMap.put("android.permission.READ_CALL_LOG", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call_log, "string", "ttlive_permissions_call_log")));
        hashMap.put("android.permission.WRITE_CALL_LOG", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call_log, "string", "ttlive_permissions_call_log")));
        hashMap.put("com.android.voicemail.permission.ADD_VOICEMAIL", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call, "string", "ttlive_permissions_call")));
        hashMap.put("android.permission.USE_SIP", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call, "string", "ttlive_permissions_call")));
        hashMap.put("android.permission.PROCESS_OUTGOING_CALLS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_call, "string", "ttlive_permissions_call")));
        hashMap.put("android.permission.BODY_SENSORS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sensors, "string", "ttlive_permissions_sensors")));
        hashMap.put("android.permission.SEND_SMS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sms, "string", "ttlive_permissions_sms")));
        hashMap.put("android.permission.RECEIVE_SMS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sms, "string", "ttlive_permissions_sms")));
        hashMap.put("android.permission.READ_SMS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sms, "string", "ttlive_permissions_sms")));
        hashMap.put("android.permission.RECEIVE_WAP_PUSH", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sms, "string", "ttlive_permissions_sms")));
        hashMap.put("android.permission.RECEIVE_MMS", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_sms, "string", "ttlive_permissions_sms")));
        hashMap.put("android.permission.READ_EXTERNAL_STORAGE", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_external_storage, "string", "ttlive_permissions_external_storage")));
        hashMap.put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_permissions_external_storage, "string", "ttlive_permissions_external_storage")));
    }

    public static String a(Context context, String... strArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Map<String, Integer> map = a;
            if (map.containsKey(str)) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(map.get(str), Integer.class, "com.byted.broadcast.lite");
                if (!arrayList.contains(num)) {
                    arrayList.add(num);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite");
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(context2.getString(num2.intValue()));
        }
        return sb.toString();
    }

    public static String[] a(Activity activity, String... strArr) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!b((Context) activity2, str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean b(Context context, String... strArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (strArr == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 23 && !com.bytedance.android.livesdk.ad.c.e.c().a()) {
            return c.a(context2, strArr);
        }
        return com.bytedance.android.livesdk.ad.a.e.a().a(context2, strArr);
    }

    public static boolean b(Activity activity, String... strArr) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (strArr == null) {
            return false;
        }
        return c.a(activity2, strArr);
    }

    public static boolean a(Activity activity, String[] strArr, int[] iArr) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        if (com.bytedance.android.livesdk.ad.c.e.c().a()) {
            return b((Context) activity2, strArr);
        }
        return true;
    }
}
