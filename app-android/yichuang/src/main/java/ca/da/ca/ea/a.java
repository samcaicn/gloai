package ca.da.ca.ea;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbstractEventFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public HashSet<String> f328a;

    /* renamed from: b, reason: collision with root package name */
    public HashMap<String, HashSet<String>> f329b;

    public a(HashSet<String> hashSet, HashMap<String, HashSet<String>> hashMap) {
        this.f328a = hashSet;
        this.f329b = hashMap;
    }

    public abstract boolean a(String str);

    public final boolean a(String str, String str2) {
        HashMap<String, HashSet<String>> hashMap;
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HashSet<String> hashSet2 = this.f328a;
        if (hashSet2 != null && hashSet2.size() > 0) {
            if (a(str)) {
                return false;
            }
            if (TextUtils.isEmpty(str2)) {
                return true;
            }
            JSONObject jSONObject = null;
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException unused) {
            }
            if (jSONObject != null && (hashMap = this.f329b) != null && hashMap.size() > 0 && this.f329b.containsKey(str) && (hashSet = (HashSet) ZeusTransformUtils.preCheckCast(this.f329b.get(str), HashSet.class, "com.byted.broadcast.lite")) != null && hashSet.size() > 0) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    if (a(hashSet, (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite"))) {
                        try {
                            keys.remove();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        }
        return true;
    }

    public abstract boolean a(HashSet<String> hashSet, String str);
}
