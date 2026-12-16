package com.bytedance.android.annie.service.bridge;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: JSBridgeService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ#\u0010\u0012\u001a\u00020\r\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u0002H\u0013H\u0016¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/service/bridge/JSBridgeService;", "Lcom/bytedance/android/annie/service/bridge/IJSBridgeService;", "()V", "factoryCollection", "", "Lcom/bytedance/android/annie/api/bridge/BaseJSBridgeMethodFactory;", "getFactoryCollection", "()Ljava/util/Collection;", "mFactoryCollection", "", "mManagerCollection", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "addJSBridgeManager", "", "manager", "registerExternalMethodFactory", "factory", "removeJSBridgeManger", "sendEventToAllJsBridges", "T", NotificationCompat.CATEGORY_EVENT, "", "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "unregisterExternalMethodFactory", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JSBridgeService implements IJSBridgeService {

    /* renamed from: a, reason: collision with root package name */
    public static final JSBridgeService f1694a = new JSBridgeService();

    /* renamed from: b, reason: collision with root package name */
    private static final Collection<JSBridgeManager> f1695b = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArraySet(), Collection.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private static final Collection<BaseJSBridgeMethodFactory> f1696c = (Collection) ZeusTransformUtils.preCheckCast(new CopyOnWriteArraySet(), Collection.class, "com.byted.broadcast.lite");

    private JSBridgeService() {
    }

    public final Collection<BaseJSBridgeMethodFactory> a() {
        return f1696c;
    }

    public final void a(JSBridgeManager jSBridgeManager) {
        l.d(jSBridgeManager, "manager");
        f1695b.add(jSBridgeManager);
    }

    public final void b(JSBridgeManager jSBridgeManager) {
        l.d(jSBridgeManager, "manager");
        f1695b.remove(jSBridgeManager);
    }

    @Override // com.bytedance.android.annie.service.bridge.IJSBridgeService
    public void a(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
        l.d(baseJSBridgeMethodFactory, "factory");
        if (f1696c.add(baseJSBridgeMethodFactory)) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f1695b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((JSBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JSBridgeManager.class, "com.byted.broadcast.lite")).a(baseJSBridgeMethodFactory);
            }
        }
    }

    @Override // com.bytedance.android.annie.service.bridge.IJSBridgeService
    public void b(BaseJSBridgeMethodFactory baseJSBridgeMethodFactory) {
        l.d(baseJSBridgeMethodFactory, "factory");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f1695b, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((JSBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JSBridgeManager.class, "com.byted.broadcast.lite")).b(baseJSBridgeMethodFactory);
        }
        f1696c.remove(baseJSBridgeMethodFactory);
    }

    @Override // com.bytedance.android.annie.service.bridge.IJSBridgeService
    public <T> void a(String str, T t) {
        l.d(str, NotificationCompat.CATEGORY_EVENT);
        Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(f1695b, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((JSBridgeManager) ZeusTransformUtils.preCheckCast(it.next(), JSBridgeManager.class, "com.byted.broadcast.lite")).a(str, (String) t);
        }
    }
}
