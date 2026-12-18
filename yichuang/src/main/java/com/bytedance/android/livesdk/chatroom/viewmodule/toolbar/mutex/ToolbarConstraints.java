package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex;

import android.content.Context;
import android.util.SparseArray;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.d;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarConstraints.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarConstraints;", "", "()V", "slots", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;", "getSlots", "()Ljava/util/List;", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ToolbarConstraints {
    public static final a a = new a(null);
    private static final SparseArray<WeakReference<ToolbarConstraints>> c = new SparseArray<>();

    @SerializedName("slots")
    private final List<ToolbarSlot> b = s.a();

    public List<ToolbarSlot> a() {
        return this.b;
    }

    /* compiled from: ToolbarConstraints.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\tR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarConstraints$Companion;", "", "()V", "parseCache", "Landroid/util/SparseArray;", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarConstraints;", "loadConstraints", "resId", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final ToolbarConstraints a(int i) {
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(ToolbarConstraints.c.get(i), WeakReference.class, "com.byted.broadcast.lite");
            ToolbarConstraints toolbarConstraints = weakReference != null ? (ToolbarConstraints) ZeusTransformUtils.preCheckCast(weakReference.get(), ToolbarConstraints.class, "com.byted.broadcast.lite") : null;
            if (toolbarConstraints != null) {
                return toolbarConstraints;
            }
            try {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "ResUtil.getContext()");
                InputStream openRawResource = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").openRawResource(i);
                l.b(openRawResource, "ResUtil.getContext().res…es.openRawResource(resId)");
                Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(openRawResource, d.b), Reader.class, "com.byted.broadcast.lite");
                ToolbarConstraints toolbarConstraints2 = (ToolbarConstraints) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson((Reader) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Reader.class, "com.byted.broadcast.lite"), ToolbarConstraints.class), ToolbarConstraints.class, "com.byted.broadcast.lite");
                ToolbarConstraints.c.put(i, new WeakReference(toolbarConstraints2));
                l.b(toolbarConstraints2, "constraints");
                return toolbarConstraints2;
            } catch (IOException e) {
                com.bytedance.android.live.core.b_.a.b("ToolbarConstraints", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                return new ToolbarConstraints();
            }
        }
    }
}
