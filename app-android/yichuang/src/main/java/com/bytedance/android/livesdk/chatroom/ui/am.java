package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Random;

/* compiled from: RoomQuitDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am extends Dialog {
    private Context a;
    private RelativeLayout b;
    private HSImageView c;
    private HSImageView d;
    private HSImageView e;
    private View f;
    private TextView g;
    private TextView h;
    private LinearLayout i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public am(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_live_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.a = r5
            android.content.Context r5 = r4.getContext()
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r0 = com.byted.broadcast.lite.R.layout.ttlive_dialog_room_quit_layout
            java.lang.String r2 = "layout"
            java.lang.String r3 = "ttlive_dialog_room_quit_layout"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r2 = 0
            android.view.View r5 = com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r5, r0, r2, r1)
            r4.f = r5
            r4.setContentView(r5)
            r4.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.am.<init>(android.content.Context):void");
    }

    private void c() {
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.dialog_room_quit_layout, "id", "dialog_room_quit_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        this.i = linearLayout;
        linearLayout.setVisibility(4);
        this.b = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.top_image_container, "id", "top_image_container")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.image_left, "id", "image_left")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.image_middle, "id", "image_middle")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.image_right, "id", "image_right")), HSImageView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.room_quit_button_left, "id", "room_quit_button_left")), TextView.class, "com.byted.broadcast.lite");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(this.f.findViewById(ZeusTransformUtils.mapRes(R.id.room_quit_button_right, "id", "room_quit_button_right")), TextView.class, "com.byted.broadcast.lite");
    }

    public boolean a() {
        if (TextUtils.equals((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ca.getValue(), String.class, "com.byted.broadcast.lite"), "true")) {
            return true;
        }
        com.bytedance.android.livesdk.ao.b.ca.setValue("true");
        return false;
    }

    public void b() {
        int[] a;
        List<String> a2 = com.bytedance.android.livesdk.chatroom.utils.r.a();
        if (a2 != null) {
            if (a2.size() <= 2 || (a = a(0, a2.size() - 1, 3)) == null) {
                return;
            }
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.c, (String) ZeusTransformUtils.preCheckCast(a2.get(a[0]), String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, (String) ZeusTransformUtils.preCheckCast(a2.get(a[1]), String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, (String) ZeusTransformUtils.preCheckCast(a2.get(a[2]), String.class, "com.byted.broadcast.lite"));
        }
        this.i.setVisibility(0);
    }

    public void a(View.OnClickListener onClickListener) {
        this.g.setOnClickListener((View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    public void b(View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        this.h.setOnClickListener(onClickListener2);
        this.b.setOnClickListener(onClickListener2);
    }

    public static int[] a(int i, int i2, int i3) {
        int i4 = (i2 - i) + 1;
        if (i2 < i || i3 > i4 || i2 <= 2) {
            return null;
        }
        int[] iArr = new int[i4];
        for (int i5 = i; i5 < i + i4; i5++) {
            iArr[i5 - i] = i5;
        }
        int[] iArr2 = new int[i3];
        Random random = new Random();
        int i6 = 0;
        while (i6 < i3) {
            int i7 = i4 - 1;
            int abs = Math.abs(random.nextInt() % i4);
            iArr2[i6] = iArr[abs];
            iArr[abs] = iArr[i7];
            i6++;
            i4 = i7;
        }
        return iArr2;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        com.bytedance.android.livesdk.c_.a().b();
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        com.bytedance.android.livesdk.c_.a().c();
    }
}
