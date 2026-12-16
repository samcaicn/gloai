package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.g;
import com.bytedance.android.live.liveinteract.widget.a;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* compiled from: InteractPKTimeDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h extends com.bytedance.android.livesdk.h {

    /* renamed from: a, reason: collision with root package name */
    private a f4939a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f4940b;

    /* renamed from: c, reason: collision with root package name */
    private int f4941c;
    private View d;
    private View e;
    private g.b f;
    private a.b g;
    private boolean h;

    public h() {
        this.f4940b = new int[]{120, 300, 600, 900};
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_TEST_TIME.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.f4940b = new int[]{10, 120, 180, 300, 600, 900};
        }
    }

    public static h a(g.b bVar, int i) {
        h hVar = new h();
        hVar.f = bVar;
        hVar.f4941c = i;
        hVar.h = false;
        return hVar;
    }

    public static h a(a.b bVar, int i) {
        h hVar = new h();
        hVar.g = bVar;
        hVar.f4941c = i;
        hVar.h = true;
        return hVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        for (int i : this.f4940b) {
            arrayList.add(i + "s");
        }
        int i2 = this.f4941c;
        if (i2 < 0 || i2 >= arrayList.size()) {
            this.f4941c = 1;
        }
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_time_choose, "layout", "ttlive_dialog_pk_time_choose"), viewGroup, false, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.widget.a aVar = new com.bytedance.android.live.liveinteract.widget.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.f4939a = aVar;
        aVar.setData(arrayList);
        this.f4939a.setIndicator(true);
        this.f4939a.setIndicatorSize(3);
        this.f4939a.setItemTextSize((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f));
        this.f4939a.setSelectItemTextSize((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f));
        this.f4939a.setItemTextColor(Color.parseColor("#a0404040"));
        this.f4939a.setSelectedItemTextColor(Color.parseColor("#161823"));
        this.f4939a.setBackgroundColor(Color.parseColor("#FFFFFF"));
        this.f4939a.a(this.f4941c, false);
        this.f4939a.setItemSpace(27);
        ((FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.wheelpicker_container, "id", "wheelpicker_container")), FrameLayout.class, "com.byted.broadcast.lite")).addView(this.f4939a);
        return inflate;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_pk_time_choose_dialog, "style", "ttlive_live_pk_time_choose_dialog"));
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$h$goe7pDbYcSS1eTgU9bfVhS-PJpo
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                h.this.a(dialogInterface);
            }
        });
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        b();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a();
    }

    private void a() {
        View view = getView();
        this.d = view.findViewById(ZeusTransformUtils.mapRes(R.id.time_choose_cancel, "id", "time_choose_cancel"));
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.time_choose_confirm, "id", "time_choose_confirm"));
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$h$qh-pi9mLrq3Noa3YJDgC0oJs7fc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                h.this.b(view2);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.-$$Lambda$h$5Tu_xqyB0oIYEeBzEW_jG4m5An0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                h.this.a(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        int currentItemPosition = this.f4939a.getCurrentItemPosition();
        if (currentItemPosition >= 0) {
            int[] iArr = this.f4940b;
            if (currentItemPosition >= iArr.length) {
                return;
            }
            if (this.h) {
                this.g.a(iArr[currentItemPosition], currentItemPosition);
            } else {
                this.f.a(iArr[currentItemPosition], currentItemPosition);
            }
            dismiss();
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    private void b() {
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null || (currentFocus = getDialog().getCurrentFocus()) == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
