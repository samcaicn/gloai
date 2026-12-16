package com.android.ttcjpaysdk.base.utils;

import android.os.Looper;
import android.os.MessageQueue;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayDelayLoadUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/base/utils/CJPayDelayLoadUtils;", "", "()V", "runAfterFirstFrame", "", "activity", "Landroid/app/Activity;", "runnable", "Ljava/lang/Runnable;", "fragment", "Landroidx/fragment/app/Fragment;", "runAfterFistFrame", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayDelayLoadUtils {
    public static final CJPayDelayLoadUtils INSTANCE = new CJPayDelayLoadUtils();

    private CJPayDelayLoadUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0027 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0019, B:15:0x001f, B:5:0x0027), top: B:12:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runAfterFirstFrame(android.app.Activity r4, java.lang.Runnable r5) {
        /*
            r3 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.app.Activity r4 = (android.app.Activity) r4
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.l.d(r5, r0)
            if (r4 == 0) goto L24
            android.view.Window r0 = com.volcengine.zeus.transform.ZeusTransformUtils.getWindow(r4, r1)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L24
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> L37
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 == 0) goto L37
            com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils$runAfterFirstFrame$1 r2 = new com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils$runAfterFirstFrame$1     // Catch: java.lang.Throwable -> L37
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L37
            java.lang.Class<java.lang.Runnable> r4 = java.lang.Runnable.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)     // Catch: java.lang.Throwable -> L37
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L37
            r0.post(r4)     // Catch: java.lang.Throwable -> L37
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils.runAfterFirstFrame(android.app.Activity, java.lang.Runnable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0031 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:13:0x0011, B:15:0x0023, B:17:0x0029, B:5:0x0031), top: B:12:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runAfterFirstFrame(final androidx.fragment.app.Fragment r4, java.lang.Runnable r5) {
        /*
            r3 = this;
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            java.lang.String r0 = "runnable"
            kotlin.jvm.internal.l.d(r5, r0)
            if (r4 == 0) goto L2e
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()     // Catch: java.lang.Throwable -> L41
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)     // Catch: java.lang.Throwable -> L41
            java.lang.Class<androidx.fragment.app.FragmentActivity> r2 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)     // Catch: java.lang.Throwable -> L41
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L2e
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L2e
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> L41
            goto L2f
        L2e:
            r0 = 0
        L2f:
            if (r0 == 0) goto L41
            com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils$runAfterFirstFrame$2 r2 = new com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils$runAfterFirstFrame$2     // Catch: java.lang.Throwable -> L41
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.Class<java.lang.Runnable> r4 = java.lang.Runnable.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)     // Catch: java.lang.Throwable -> L41
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L41
            r0.post(r4)     // Catch: java.lang.Throwable -> L41
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils.runAfterFirstFrame(androidx.fragment.app.Fragment, java.lang.Runnable):void");
    }

    public final void runAfterFistFrame(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "runnable");
        Looper.myQueue().addIdleHandler((MessageQueue.IdleHandler) ZeusTransformUtils.preCheckCast(new MessageQueue.IdleHandler(runnable2) { // from class: com.android.ttcjpaysdk.base.utils.CJPayDelayLoadUtils$runAfterFistFrame$1
            final /* synthetic */ Runnable $runnable;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$runnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                this.$runnable.run();
                return false;
            }
        }, MessageQueue.IdleHandler.class, "com.byted.broadcast.lite"));
    }
}
