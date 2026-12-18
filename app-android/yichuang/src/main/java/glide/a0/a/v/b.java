package glide.a0.a.v;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.util.MethodUtils;
import glide.a0.a.z.l;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static b d;
    public final Map<String, a> a = new ConcurrentHashMap();
    public final Map<PluginBroadcastReceiver, BroadcastReceiver> b = new ConcurrentHashMap();
    public final Set<Integer> c = new CopyOnWriteArraySet();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a {
        public String a;
        public final Set<PluginBroadcastReceiver> b = new CopyOnWriteArraySet();

        public final void a(Context context, Intent intent) {
            Set<PluginBroadcastReceiver> set = this.b;
            if (set == null || set.size() <= 0) {
                return;
            }
            for (PluginBroadcastReceiver pluginBroadcastReceiver : this.b) {
                if (pluginBroadcastReceiver != null) {
                    try {
                        pluginBroadcastReceiver.onReceive(context, intent);
                    } catch (Throwable th) {
                        ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "plugin-receiver->action:" + (intent != null ? intent.getAction() : "") + "[exception]:", th);
                    }
                }
            }
        }

        public final void b(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                this.b.add(pluginBroadcastReceiver);
            }
        }
    }

    public static Intent a(Context context, com.volcengine.zeus.receiver.a aVar, IntentFilter intentFilter) {
        try {
            return (Intent) MethodUtils.invokeMethod(context, "registerReceiver", aVar, intentFilter, 2);
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "registerReceiverUHigher:target" + l.c(context), th);
            return context.registerReceiver(aVar, intentFilter);
        }
    }

    public static Intent b(Context context, com.volcengine.zeus.receiver.a aVar, IntentFilter intentFilter, String str, Handler handler) {
        try {
            return (Intent) MethodUtils.invokeMethod(context, "registerReceiver", new Object[]{aVar, intentFilter, str, handler, 2}, new Class[]{com.volcengine.zeus.receiver.a.class, IntentFilter.class, String.class, Handler.class, Integer.TYPE});
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "registerReceiverUHigher v2:target" + l.c(context), th);
            return context.registerReceiver(aVar, intentFilter, str, handler);
        }
    }

    public static b c() {
        if (d == null) {
            synchronized (com.volcengine.zeus.service.a.a.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    public final void d(Context context, Intent intent) {
        a value;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        Map<String, a> map = this.a;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, a> entry : this.a.entrySet()) {
            if (action.equals(entry.getKey()) && (value = entry.getValue()) != null) {
                value.a(context, intent);
            }
        }
    }

    public final void e(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return;
        }
        Iterator<String> actionsIterator = intentFilter.actionsIterator();
        while (actionsIterator.hasNext()) {
            String next = actionsIterator.next();
            if (next != null) {
                a aVar = this.a.get(next);
                if (aVar != null) {
                    aVar.b(pluginBroadcastReceiver);
                } else {
                    a aVar2 = new a();
                    aVar2.a = next;
                    aVar2.b(pluginBroadcastReceiver);
                    this.a.put(next, aVar2);
                }
            }
        }
    }
}
