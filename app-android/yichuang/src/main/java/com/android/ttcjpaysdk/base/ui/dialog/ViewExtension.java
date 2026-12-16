package com.android.ttcjpaysdk.base.ui.dialog;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: DialogExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/ViewExtension;", "", "()V", "Companion", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ViewExtension {
    public static final long DEFAULT_INTERVAL = 500;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean enabled = true;
    private static long interval = 500;
    private static final Runnable ENABLE_AGAIN = (Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.ui.dialog.ViewExtension$Companion$ENABLE_AGAIN$1
        @Override // java.lang.Runnable
        public final void run() {
            ViewExtension.INSTANCE.setEnabled(true);
        }
    }, Runnable.class, "com.byted.broadcast.lite");

    /* compiled from: DialogExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/ViewExtension$Companion;", "", "()V", "DEFAULT_INTERVAL", "", "ENABLE_AGAIN", "Ljava/lang/Runnable;", "getENABLE_AGAIN", "()Ljava/lang/Runnable;", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "interval", "getInterval", "()J", "setInterval", "(J)V", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final boolean getEnabled() {
            return ViewExtension.enabled;
        }

        public final void setEnabled(boolean z) {
            ViewExtension.enabled = z;
        }

        public final long getInterval() {
            return ViewExtension.interval;
        }

        public final void setInterval(long j) {
            ViewExtension.interval = j;
        }

        public final Runnable getENABLE_AGAIN() {
            return ViewExtension.ENABLE_AGAIN;
        }
    }
}
