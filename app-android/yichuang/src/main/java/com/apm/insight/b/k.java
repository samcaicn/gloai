package com.apm.insight.b;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static MessageQueue f584a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f585b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f586c;

    public static Message a(Message message) {
        Field field = f586c;
        if (field != null) {
            try {
                return (Message) ZeusTransformUtils.preCheckCast(field.get(message), Message.class, "com.byted.broadcast.lite");
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = ZeusTransformUtils.forName("android.os.Message", "com.byted.broadcast.lite").getDeclaredField("next");
            f586c = declaredField;
            declaredField.setAccessible(true);
            return (Message) ZeusTransformUtils.preCheckCast(f586c.get(message), Message.class, "com.byted.broadcast.lite");
        } catch (Exception unused2) {
            return null;
        }
    }

    public static Message a(MessageQueue messageQueue) {
        Field field = f585b;
        if (field != null) {
            try {
                return (Message) ZeusTransformUtils.preCheckCast(field.get(messageQueue), Message.class, "com.byted.broadcast.lite");
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = ZeusTransformUtils.forName("android.os.MessageQueue", "com.byted.broadcast.lite").getDeclaredField("mMessages");
            f585b = declaredField;
            declaredField.setAccessible(true);
            return (Message) ZeusTransformUtils.preCheckCast(f585b.get(messageQueue), Message.class, "com.byted.broadcast.lite");
        } catch (Exception unused2) {
            return null;
        }
    }

    public static MessageQueue a() {
        MessageQueue queue;
        if (f584a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                queue = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                queue = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    f584a = (MessageQueue) ZeusTransformUtils.preCheckCast(declaredField.get(mainLooper), MessageQueue.class, "com.byted.broadcast.lite");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            f584a = queue;
        }
        return f584a;
    }

    public static JSONArray a(int i, long j) {
        MessageQueue a2 = a();
        JSONArray jSONArray = new JSONArray();
        if (a2 == null) {
            return jSONArray;
        }
        try {
            synchronized (a2) {
                Message a3 = a(a2);
                if (a3 == null) {
                    return jSONArray;
                }
                int i2 = 0;
                int i3 = 0;
                while (a3 != null && i2 < i) {
                    i2++;
                    i3++;
                    JSONObject a4 = a(a3, j);
                    try {
                        a4.put("id", i3);
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(a4);
                    a3 = a(a3);
                }
                return jSONArray;
            }
        } catch (Throwable th) {
            com.apm.insight.b.a().a("NPTH_CATCH", th);
            return jSONArray;
        }
    }

    private static JSONObject a(Message message, long j) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
