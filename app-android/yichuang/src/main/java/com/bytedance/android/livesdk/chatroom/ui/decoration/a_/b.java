package com.bytedance.android.livesdk.chatroom.ui.decoration.a_;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.livesdk.chatroom.event.aq;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.decoration.a_.a;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomDecorationListDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends Dialog implements a.b {
    private RecyclerView a;
    private a b;
    private boolean c;
    private RoomDecorationList d;

    public b(Context context, int i, RoomDecorationList roomDecorationList) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i);
        this.d = roomDecorationList;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_decoration_list_vcd_legacy, "layout", "ttlive_dialog_room_decoration_list_vcd_legacy"));
        Window window = getWindow();
        if (window != null) {
            if (an.e()) {
                window.setLayout(-1, -2);
                window.setGravity(80);
            } else {
                window.setLayout(an.a(392.0f), -1);
                window.setGravity(5);
                if (Build.BRAND.toLowerCase().equals("xiaomi") && n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container"));
                    ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(findViewById.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = an.a(40.0f);
                    findViewById.requestLayout();
                }
            }
        }
        a();
    }

    private void a() {
        this.a = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.decorate_list, "id", "decorate_list")), RecyclerView.class, "com.byted.broadcast.lite");
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.c = true;
        b();
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        this.c = false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.b.a.a.b
    public void a(RoomDecoration roomDecoration) {
        dismiss();
        com.bytedance.android.livesdk.ak.a.a().a(new aq(roomDecoration));
    }

    private void b() {
        RoomDecorationList roomDecorationList = this.d;
        if (roomDecorationList == null) {
            a(new Throwable("mRoomDecorationList is null "));
        } else {
            a(roomDecorationList);
        }
    }

    private void a(RoomDecorationList roomDecorationList) {
        if (this.c) {
            if (this.b == null) {
                this.b = new a(roomDecorationList, this);
                SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3, 1, false);
                sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.b.1
                    public int getSpanSize(int i) {
                        int itemViewType = b.this.b.getItemViewType(i);
                        return (itemViewType == 1 || itemViewType == 2) ? 3 : 1;
                    }
                });
                this.a.setLayoutManager(sSGridLayoutManager);
                this.a.setAdapter(this.b);
            }
            this.b.a(roomDecorationList);
        }
    }

    private void a(Throwable th) {
        Logger.d("RoomDecorationListDialog", "exception " + th.toString());
        if (this.c) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
