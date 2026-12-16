package com.bytedance.android.monitorV2.dataprocessor;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: DataProcessorManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001J\u001a\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001H\u0002J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R:\u0010\u0005\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b0\u0006j\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b`\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f`\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/monitorV2/dataprocessor/DataProcessorManager;", "", "()V", "TAG", "", "dataBuffer", "Ljava/util/HashMap;", "Lcom/bytedance/android/monitorV2/dataprocessor/DataProcessorManager$DataType;", "", "Lkotlin/collections/HashMap;", "mainHandler", "Landroid/os/Handler;", "needPreCollect", "", "processorPool", "Lcom/bytedance/android/monitorV2/dataprocessor/IDataProcessor;", "notifyPreCollectTerminated", "", UGCMonitor.TYPE_POST, "dataType", "rawObject", "postInner", "processData", "registerProcessor", "dataProcessor", "unregisterProcessor", "DataType", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DataProcessorManager {
    private final String a = "DataProcessorManager";
    private boolean b = true;
    private final Handler c = new Handler(Looper.getMainLooper());
    private HashMap<a, IDataProcessor> d = new HashMap<>();
    private HashMap<a, List<Object>> e = new HashMap<>();

    /* compiled from: DataProcessorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/monitorV2/dataprocessor/DataProcessorManager$DataType;", "", "(Ljava/lang/String;I)V", "WEB_VIEW", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        WEB_VIEW;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public final void a(a aVar, IDataProcessor iDataProcessor) {
        IDataProcessor iDataProcessor2 = (IDataProcessor) ZeusTransformUtils.wrapperContextForParams(iDataProcessor, IDataProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar, "dataType");
        l.d(iDataProcessor2, "dataProcessor");
        ((Map) ZeusTransformUtils.preCheckCast(this.d, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(aVar, iDataProcessor2);
    }

    /* compiled from: DataProcessorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ a b;
        final /* synthetic */ Object c;

        c(a aVar, Object obj) {
            this.b = aVar;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DataProcessorManager.this.b(this.b, this.c);
        }
    }

    public final void a(a aVar, Object obj) {
        l.d(aVar, "dataType");
        this.c.post((Runnable) ZeusTransformUtils.preCheckCast(new c(aVar, obj), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(a aVar, Object obj) {
        if (obj == null) {
            return;
        }
        if (this.b) {
            List list = (List) ZeusTransformUtils.preCheckCast(this.e.get(aVar), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list != null) {
                list.add(obj);
                return;
            } else {
                ((Map) ZeusTransformUtils.preCheckCast(this.e, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(aVar, s.d(new Object[]{obj}));
                return;
            }
        }
        c(aVar, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(a aVar, Object obj) {
        if (!this.d.containsKey(aVar)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnsupportedOperationException("not found processor"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        IDataProcessor iDataProcessor = this.d.get(aVar);
        if (iDataProcessor == null) {
            l.a();
        }
        ((IDataProcessor) ZeusTransformUtils.preCheckCast(iDataProcessor, IDataProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(obj);
    }

    /* compiled from: DataProcessorManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DataProcessorManager.this.b = false;
            Set entrySet = DataProcessorManager.this.e.entrySet();
            l.b(entrySet, "dataBuffer.entries");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                List list = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list != null) {
                    for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
                        DataProcessorManager dataProcessorManager = DataProcessorManager.this;
                        Object key = entry.getKey();
                        l.b(key, "entry.key");
                        dataProcessorManager.c((a) ZeusTransformUtils.preCheckCast(key, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj);
                    }
                }
            }
            DataProcessorManager.this.e.clear();
        }
    }

    public final void a() {
        this.c.post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
