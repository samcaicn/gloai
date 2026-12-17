package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.room.d;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MiniAppImagePicker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016R\u0014\u0010\u0010\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/utils/MiniAppImagePicker;", "Lcom/bytedance/android/livesdk/utils/ImagePicker;", "activity", "Landroid/app/Activity;", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "aspectWidth", "", "aspectHeight", "minWidth", "minHeight", "listener", "Lcom/bytedance/android/live/room/IImagePicker$PickListener;", "(Landroid/app/Activity;Landroid/support/v4/app/Fragment;Ljava/lang/String;IIIILcom/bytedance/android/live/room/IImagePicker$PickListener;)V", "INDEX_USE_MINIAPP_COVER", "getINDEX_USE_MINIAPP_COVER", "()I", "isCanModify", "", "setCanModify", "", "canModify", "showChooserDialog", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.MiniAppImagePicker, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MiniAppImagePicker extends ac {
    private final int h;
    private boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MiniAppImagePicker(android.app.Activity r11, androidx.fragment.app.Fragment r12, java.lang.String r13, int r14, int r15, int r16, int r17, com.bytedance.android.live.room.d.b r18) {
        /*
            r10 = this;
            r9 = r10
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r11
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            r2 = r0
            android.app.Activity r2 = (android.app.Activity) r2
            java.lang.Class<com.bytedance.android.live.room.d$b> r0 = com.bytedance.android.live.room.d.b.class
            r3 = r18
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            r8 = r0
            com.bytedance.android.live.room.d$b r8 = (com.bytedance.android.live.room.d.b) r8
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.d(r2, r0)
            java.lang.String r0 = "fragment"
            r3 = r12
            kotlin.jvm.internal.l.d(r12, r0)
            java.lang.String r0 = "tag"
            r4 = r13
            kotlin.jvm.internal.l.d(r13, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.d(r8, r0)
            r0 = r10
            r1 = r2
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 1
            r9.h = r0
            r9.i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.MiniAppImagePicker.<init>(android.app.Activity, androidx.fragment.app.Fragment, java.lang.String, int, int, int, int, com.bytedance.android.live.room.d$b):void");
    }

    /* renamed from: e, reason: from getter */
    public final int getH() {
        return this.h;
    }

    @Override // com.bytedance.android.livesdk.utils.ac
    public void c() {
        this.e = String.valueOf(System.currentTimeMillis());
        String[] stringArray = this.b.getStringArray(ZeusTransformUtils.mapRes(R.array.ttlive_miniapp_account_avatar_type, "array", "ttlive_miniapp_account_avatar_type"));
        AlertDialog.Builder builder = new AlertDialog.Builder((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        builder.setItems(stringArray, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), DialogInterface.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        builder.setCancelable(false);
        builder.show();
    }

    /* compiled from: MiniAppImagePicker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.MiniAppImagePicker$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            d.b bVar;
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(dialogInterface2, "dialog");
            if (i == 0) {
                if (MiniAppImagePicker.this.i) {
                    com.bytedance.android.live.core.utils.d.a(MiniAppImagePicker.this.a, MiniAppImagePicker.this.c, 40003);
                }
                if (MiniAppImagePicker.this.g != null) {
                    MiniAppImagePicker.this.g.a(0);
                }
                dialogInterface2.dismiss();
                return;
            }
            if (i == MiniAppImagePicker.this.getH()) {
                MiniAppImagePicker.this.f.b();
                dialogInterface2.dismiss();
            } else {
                if (i != 2 || (bVar = MiniAppImagePicker.this.f) == null) {
                    return;
                }
                bVar.a();
            }
        }
    }
}
