package com.bytedance.android.livesdk.widget;

import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CommonBottomDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\nH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "isViewValid", "()Z", "dismiss", "", "getLayoutId", "", "onAttachedToWindow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "show", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.CommonBottomDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class CommonBottomDialog extends g {
    private boolean isViewValid;

    /* compiled from: CommonBottomDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.CommonBottomDialog$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements g.CommonBottomDialog {
        public static final a a = new a();

        a() {
        }

        @Override // com.bytedance.android.livesdk.widget.g.CommonBottomDialog
        public /* synthetic */ boolean a(int i) {
            return g.CommonBottomDialog.CC.$default$a(this, i);
        }

        @Override // com.bytedance.android.livesdk.widget.g.CommonBottomDialog
        public final boolean disableDragDown() {
            return false;
        }
    }

    public abstract int getLayoutId();

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommonBottomDialog(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_common_bottom_dialog_normal
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_common_bottom_dialog_normal"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.CommonBottomDialog.<init>(android.content.Context):void");
    }

    /* renamed from: isViewValid, reason: from getter */
    public final boolean getIsViewValid() {
        return this.isViewValid;
    }

    @Override // com.bytedance.android.livesdk.widget.g
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        setBottomSheetSlideProcessor((g.CommonBottomDialog) ZeusTransformUtils.preCheckCast(a.a, g.CommonBottomDialog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewValid = true;
    }

    @Override // com.bytedance.android.livesdk.widget.g
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewValid = false;
    }

    @Override // com.bytedance.android.livesdk.widget.g
    public void show() {
        super.show();
        com.bytedance.android.livesdk.b_.a().b();
        com.bytedance.android.livesdk.CommonBottomDialog.a().b();
    }

    @Override // com.bytedance.android.livesdk.widget.g
    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.b_.a().CommonBottomDialog();
        com.bytedance.android.livesdk.CommonBottomDialog.a().CommonBottomDialog();
    }
}
