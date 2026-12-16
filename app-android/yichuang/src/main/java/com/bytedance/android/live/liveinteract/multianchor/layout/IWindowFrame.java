package com.bytedance.android.live.liveinteract.multianchor.layout;

import com.bytedance.android.live.liveinteract.multianchor.ui.f;
import com.bytedance.android.live.liveinteract.multianchor.ui.h;
import com.bytedance.android.live.liveinteract.multianchor.ui.i;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IWindowLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH&J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;", "", "computePkBarLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "computeTitleLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/TitleLayoutParams;", "getWindowList", "", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "getWindowSize", "", "isPortrait", "", "isStatusBarShown", "layoutProgressBar", "", "layoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;", "layoutTitleView", "backgroundResId", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;Ljava/lang/Integer;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IWindowFrame {
    int a();

    void a(ComponentLayoutData componentLayoutData, Integer num);

    void a(ComponentLayoutData componentLayoutData, boolean z);

    h b();

    i c();

    List<f> d();

    boolean e();

    boolean f();
}
