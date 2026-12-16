package com.bytedance.android.livesdk.pannel;

import android.view.MotionEvent;
import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SheetSlideProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/SheetPullUpProcessor;", "", "disableNestedChildScroll", "", "enablePullUp", "enableToFull", "enableToHalf", "inIgnoreArea", Api.KEY_V1, "Landroid/view/MotionEvent;", "isWebViewReachTop", "panel_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.pannel.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface SheetPullUpProcessor {

    /* compiled from: SheetSlideProcessor.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.pannel.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public static boolean a(SheetPullUpProcessor sheetPullUpProcessor) {
            return true;
        }

        public static boolean a(SheetPullUpProcessor sheetPullUpProcessor, MotionEvent motionEvent) {
            l.d(motionEvent, Api.KEY_V1);
            return false;
        }

        public static boolean b(SheetPullUpProcessor sheetPullUpProcessor) {
            return true;
        }

        public static boolean c(SheetPullUpProcessor sheetPullUpProcessor) {
            return true;
        }

        public static boolean d(SheetPullUpProcessor sheetPullUpProcessor) {
            return false;
        }
    }

    boolean a();

    boolean a(MotionEvent motionEvent);

    boolean b();

    boolean c();

    boolean d();

    boolean e();
}
