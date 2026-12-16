package com.volcengine.zeus.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.volcengine.zeus.Zeus;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class IntentUtils {
    public static HashMap<Long, WeakReference<Bundle>> a = new HashMap<>();

    public static void a(Intent intent) {
        long longExtra = intent.getLongExtra("zeus_use_memory", 0L);
        if (longExtra != 0) {
            WeakReference<Bundle> remove = a.remove(Long.valueOf(longExtra));
            Bundle bundle = remove != null ? remove.get() : null;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
        }
    }

    public static void b(Intent intent, String str) {
        long longExtra = intent.getLongExtra("zeus_use_memory", 0L);
        if (Zeus.getPlugin(str).mUseMemoryForActivityIntent && longExtra == 0) {
            longExtra = System.currentTimeMillis();
        }
        if (longExtra != 0) {
            Bundle extras = intent.getExtras();
            intent.replaceExtras((Bundle) null);
            a.put(Long.valueOf(longExtra), new WeakReference<>(extras));
            intent.putExtra("zeus_use_memory", longExtra);
        }
    }

    @Keep
    public static void setUseMemory(Intent intent) {
        intent.putExtra("zeus_use_memory", System.currentTimeMillis());
    }
}
