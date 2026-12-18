package glide.d_.b.c;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k {
    public static MessageQueue a;
    public static Field b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f900c;

    public static Message a(Message message) {
        Field field = f900c;
        if (field != null) {
            try {
                return (Message) field.get(message);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
            f900c = declaredField;
            declaredField.setAccessible(true);
            return (Message) f900c.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static Message b(MessageQueue messageQueue) {
        Field field = b;
        if (field != null) {
            try {
                return (Message) field.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
            b = declaredField;
            declaredField.setAccessible(true);
            return (Message) b.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static MessageQueue c() {
        MessageQueue queue;
        if (a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                queue = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                queue = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    a = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            a = queue;
        }
        return a;
    }

    public static JSONArray d(int i, long j) {
        MessageQueue c2 = c();
        JSONArray jSONArray = new JSONArray();
        if (c2 == null) {
            return jSONArray;
        }
        try {
            synchronized (c2) {
                Message b2 = b(c2);
                if (b2 == null) {
                    return jSONArray;
                }
                int i2 = 0;
                int i3 = 0;
                while (b2 != null && i2 < i) {
                    i2++;
                    i3++;
                    JSONObject e2 = e(b2, j);
                    try {
                        e2.put("id", i3);
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(e2);
                    b2 = a(b2);
                }
                return jSONArray;
            }
        } catch (Throwable th) {
            glide.d_.b.d.a().c("NPTH_CATCH", th);
            return jSONArray;
        }
    }

    public static JSONObject e(Message message, long j) {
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
            Object obj = message.obj;
            if (obj != null) {
                jSONObject.put("obj", obj);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
