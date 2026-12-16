package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleInputDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ap extends DialogFragment {
    protected EditText a;
    protected View b;
    private View j;
    private boolean k;
    private final View.OnLayoutChangeListener f = new View.OnLayoutChangeListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.ap.1
        private float b = -1.0f;

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (ap.this.j == null) {
                return;
            }
            if (this.b < 0.0f) {
                this.b = ZeusTransformUtils.getResources(ap.this, "com.byted.broadcast.lite").getDisplayMetrics().heightPixels * 0.75f;
            }
            if (i4 < this.b) {
                if (ap.this.g) {
                    return;
                }
                ap.this.g = true;
                ap.this.j.setVisibility(0);
                ap.this.a(true, i8 - i4);
                return;
            }
            if (ap.this.g) {
                ap.this.g = false;
                ap.this.j.setVisibility(4);
                try {
                    ap.this.dismiss();
                } catch (IllegalStateException unused) {
                }
                ap.this.a(false, 0);
            }
        }
    };
    private boolean g = false;
    private a h = null;
    private boolean i = false;
    protected String c = null;
    protected int d = 0;
    protected boolean e = false;

    /* compiled from: SimpleInputDialogFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(String str);

        void b(String str);
    }

    public boolean a() {
        return true;
    }

    public static ap a(String str, String str2, int i, boolean z, boolean z2) {
        ap apVar = new ap();
        Bundle bundle = new Bundle();
        bundle.putString("live.intent.extra.INPUT", str);
        bundle.putString("live.intent.extra.HINT", str2);
        bundle.putInt("live.intent.extra.MAX_LENGTH", i);
        bundle.putBoolean("live.intent.extra.TOUCH_MODAL", z);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", z2);
        apVar.setArguments(bundle);
        return apVar;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.c = getArguments().getString("live.intent.extra.HINT", null);
            this.d = getArguments().getInt("live.intent.extra.MAX_LENGTH", 0);
            this.e = getArguments().getBoolean("live.intent.extra.TOUCH_MODAL", false);
            this.k = getArguments().getBoolean("live.intent.extra.IS_BROADCASTER", false);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setCanceledOnTouchOutside(false);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
            if (!this.k && !com.bytedance.android.live.core.utils.n.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
                window.addFlags(1024);
            }
            if (!this.e) {
                window.addFlags(32);
                window.clearFlags(2);
            }
        }
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        InputFilter[] inputFilterArr;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_simple_input_dialog, "layout", "ttlive_fragment_simple_input_dialog"), viewGroup, false, "com.byted.broadcast.lite");
        this.j = inflate;
        inflate.addOnLayoutChangeListener(this.f);
        this.a = (EditText) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.decoration_text_input, "id", "decoration_text_input")), EditText.class, "com.byted.broadcast.lite");
        this.b = this.j.findViewById(ZeusTransformUtils.mapRes(R.id.send_decoration_button, "id", "send_decoration_button"));
        KeyboardShadowView keyboardShadowView = (KeyboardShadowView) ZeusTransformUtils.preCheckCast(this.j.findViewById(ZeusTransformUtils.mapRes(R.id.view_shadow, "id", "view_shadow")), KeyboardShadowView.class, "com.byted.broadcast.lite");
        if (a()) {
            keyboardShadowView.setActivity((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        } else {
            keyboardShadowView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.ap.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ap.this.g = false;
                    ap.this.j.setVisibility(4);
                    try {
                        ap.this.dismiss();
                    } catch (IllegalStateException unused) {
                    }
                    ap.this.a(false, 0);
                }
            });
        }
        this.a.setHint(this.c);
        if (this.d > 0) {
            InputFilter[] filters = this.a.getFilters();
            if (filters == null || filters.length == 0) {
                inputFilterArr = new InputFilter[1];
            } else {
                inputFilterArr = new InputFilter[filters.length + 1];
                for (int i = 0; i < filters.length; i++) {
                    inputFilterArr[i] = filters[i];
                }
            }
            inputFilterArr[inputFilterArr.length - 1] = new InputFilter.LengthFilter(this.d);
            this.a.setFilters(inputFilterArr);
        }
        this.j.findViewById(ZeusTransformUtils.mapRes(R.id.decoration_text_input_layout, "id", "decoration_text_input_layout")).getLayoutParams().width = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics().widthPixels;
        return this.j;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            a(getArguments().getString("live.intent.extra.INPUT"));
        }
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$ap$NOTk92woyMWZ9jGEEOlUot264vw
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean a2;
                a2 = ap.this.a(textView, i, keyEvent);
                return a2;
            }
        });
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$ap$bAFF53wodXRyeWv5bwJYw4JgToQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ap.this.a(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        if (!this.b.isEnabled()) {
            return true;
        }
        this.b.performClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (this.h != null) {
            this.h.a(this.a.getText() == null ? "" : this.a.getText().toString().trim());
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.j.removeOnLayoutChangeListener(this.f);
    }

    public void onResume() {
        super.onResume();
        if (this.i) {
            this.i = false;
            a(200L, 1, 5);
        } else {
            this.a.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$ap$jzmi-BJbTegEkr21lCRTVyzubq4
                @Override // java.lang.Runnable
                public final void run() {
                    ap.this.d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        if (!isAdded() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.a.requestFocus();
        com.bytedance.android.livesdk.utils.ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a);
    }

    private void a(final long j, final int i, final int i2) {
        EditText editText = this.a;
        if (editText == null || i > i2) {
            return;
        }
        editText.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.-$$Lambda$ap$7mZFYakcdxkiUTBHhxuDCMD84uY
            @Override // java.lang.Runnable
            public final void run() {
                ap.this.b(j, i, i2);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j, int i, int i2) {
        if (isResumed() && this.g) {
            com.bytedance.android.livesdk.utils.ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a);
            a(j, i + 1, i2);
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite"));
        if (this.h != null) {
            this.h.b(this.a.getText() == null ? "" : this.a.getText().toString().trim());
            this.h = null;
            this.g = false;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.i = this.g;
    }

    public void b() {
        if (this.a == null) {
            return;
        }
        com.bytedance.android.livesdk.utils.ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a);
    }

    public void a(a aVar) {
        this.h = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        if (isAdded() && !TextUtils.isEmpty(str)) {
            this.a.setText(str);
            EditText editText = this.a;
            editText.setSelection(editText.getText().length());
        }
    }

    public void c() {
        if (isAdded()) {
            this.a.setText("");
        }
    }

    public void a(boolean z, int i) {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.aa(i, z));
    }
}
