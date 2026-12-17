package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.room.d;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: HorizontalImagePicker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/utils/HorizontalImagePicker;", "Lcom/bytedance/android/livesdk/utils/ImagePicker;", "activity", "Landroid/app/Activity;", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "aspectWidth", "", "aspectHeight", "minWidth", "minHeight", "listener", "Lcom/bytedance/android/live/room/IImagePicker$PickListener;", "(Landroid/app/Activity;Landroid/support/v4/app/Fragment;Ljava/lang/String;IIIILcom/bytedance/android/live/room/IImagePicker$PickListener;)V", "getActivity", "()Landroid/app/Activity;", "showChooserDialog", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.HorizontalImagePicker, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HorizontalImagePicker extends ac {
    private final Activity h;

    /* compiled from: HorizontalImagePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "type", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.HorizontalImagePicker$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function1<Integer, kotlin.ab> {
        final /* synthetic */ HorizontalImagePicker a;
        final /* synthetic */ Runnable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HorizontalImagePicker horizontalImagePicker, Runnable runnable) {
            super(1);
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = horizontalImagePicker;
            this.b = runnable2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            return kotlin.ab.a;
        }

        public final void a(int i) {
            if (i == 0) {
                if (this.a.g != null) {
                    this.a.g.a(0);
                }
                com.bytedance.android.live.core.utils.d.a(this.a.a, this.a.c, 40003, this.b);
            } else if (i == 1) {
                if (this.a.g != null) {
                    this.a.g.a(1);
                }
                com.bytedance.android.live.core.utils.d.a(this.a.a, this.a.c, 40004, this.a.d, this.a.d(), this.b);
            } else {
                d.b bVar = this.a.f;
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* renamed from: getActivity, reason: from getter */
    public final Activity getH() {
        return this.h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HorizontalImagePicker(android.app.Activity r12, androidx.fragment.app.Fragment r13, java.lang.String r14, int r15, int r16, int r17, int r18, com.bytedance.android.live.room.d.b r19) {
        /*
            r11 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r12
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            android.app.Activity r0 = (android.app.Activity) r0
            java.lang.Class<com.bytedance.android.live.room.d$b> r2 = com.bytedance.android.live.room.d.b.class
            r3 = r19
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r2, r1)
            r10 = r2
            com.bytedance.android.live.room.d$b r10 = (com.bytedance.android.live.room.d.b) r10
            java.lang.String r2 = "activity"
            kotlin.jvm.internal.l.d(r0, r2)
            java.lang.String r2 = "tag"
            r5 = r14
            kotlin.jvm.internal.l.d(r14, r2)
            java.lang.String r2 = "listener"
            kotlin.jvm.internal.l.d(r10, r2)
            r2 = r11
            r3 = r0
            r4 = r13
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            android.app.Activity r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext2Activity(r0, r1)
            r1 = r11
            r1.h = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.HorizontalImagePicker.<init>(android.app.Activity, androidx.fragment.app.Fragment, java.lang.String, int, int, int, int, com.bytedance.android.live.room.d$b):void");
    }

    @Override // com.bytedance.android.livesdk.utils.ac
    public void c() {
        this.e = String.valueOf(System.currentTimeMillis());
        new ImagePickerTypeDialog((Context) ZeusTransformUtils.preCheckCast(this.h, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(new a(this, (Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).show();
    }

    /* compiled from: HorizontalImagePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.HorizontalImagePicker$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.b bVar = HorizontalImagePicker.this.f;
            if (bVar != null) {
                bVar.a();
            }
        }
    }
}
