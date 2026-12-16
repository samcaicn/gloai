package com.bytedance.android.livesdk.interactivity.comment.input;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.common.keyboard.b;
import com.bytedance.android.live.common.keyboard.c;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.profit.api.Profit;
import com.bytedance.android.live.profit.privilege.IPrivilegeContext;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabList;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ad.d;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.chatroom.ui.KeyboardShadowView;
import com.bytedance.android.livesdk.config.CommentGiftGuideConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.interactivity.api.comment.c.a;
import com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView;
import com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter;
import com.bytedance.android.livesdk.interactivity.comment.input.ScreenChatTabAdapter;
import com.bytedance.android.livesdk.interactivity.comment.input.a;
import com.bytedance.android.livesdk.interactivity.comment.view.BarrageView;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.v;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.ae;
import com.bytedance.android.livesdk.utils.al;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LiveEmojiInputDialogFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends DialogFragment implements b, com.bytedance.android.livesdk.interactivity.api.comment.c.a {
    private EditText A;
    private TextView B;
    private View C;
    private TextView D;
    private View E;
    private KeyboardShadowView F;
    private FrameLayout G;
    private FrameLayout H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private String R;
    private String S;
    private String T;
    private a.b U;
    private a.InterfaceC0149a V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private BarrageView a;
    private EnumC0151a aa;
    private int ab;
    private AudioPresenter ac;
    private boolean ad;
    private String ae;
    private int af;
    private final AudioPresenter.a ag;
    private RecyclerView b;
    private LinearLayout c;
    private ScreenChatTabAdapter d;
    private ScreenChatTabResponse.TabItem e;
    private IPrivilegeContext j;
    private com.bytedance.ies.sdk.widgets.a l;
    private InputFilter m;
    private boolean n;
    private final int o;
    private int p;
    private com.bytedance.android.live.gift.a q;
    private final TextWatcher r;
    private final com.bytedance.android.live.emoji.api.a.a s;
    private MeasureLinearLayout t;
    private View u;
    private ImageView v;
    private ImageView w;
    private ImageView x;
    private AudioPanelView y;
    private ImageView z;
    private boolean f = false;
    private boolean g = false;
    private int h = 0;
    private int i = 0;
    private final CompositeDisposable k = new CompositeDisposable();

    private boolean a(int i, int i2) {
        return i2 >= 0 && i2 < i;
    }

    public a() {
        boolean z = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_COMMENT_SCROLL_INTERACTION.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0;
        this.n = z;
        this.o = z ? ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_COMMENT_WORDS_COUNT_LIMIT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() : 50;
        this.p = 0;
        this.r = new AnonymousClass1();
        this.s = new com.bytedance.android.live.emoji.api.a.a() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.2
            public void a(com.bytedance.android.live.base.model.d.a aVar) {
                int length;
                int length2 = a.this.A.getText().length();
                if (!a.this.I && a.this.n) {
                    length = a.this.p + 1;
                } else {
                    length = length2 + aVar.c().length();
                }
                if (length > (a.this.I ? 15 : a.this.o)) {
                    au.a(a.this.I ? a.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_too_long, "string", "ttlive_live_danmaku_too_long")) : a.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_input_max_counts, "string", "ttlive_input_max_counts"), new Object[]{Integer.valueOf(a.this.o)}), 1);
                } else {
                    if (TextUtils.isEmpty(aVar.c())) {
                        return;
                    }
                    a.this.A.getText().insert(a.this.A.getSelectionStart(), ((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.c(), a.this.ab, false));
                }
            }

            public void a() {
                a.this.A.dispatchKeyEvent(new KeyEvent(0, 67));
            }
        };
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = EnumC0151a.KeyBroad;
        this.ab = an.a(18.0f);
        this.ad = false;
        this.ae = "";
        this.af = 0;
        this.ag = new AudioPresenter.a() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.3
            @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter.a
            public void a(String str, long j) {
                if (a.this.U != null) {
                    a.this.U.a(str, j, false);
                }
                a.this.a();
            }

            @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter.a
            public void a(String str) {
                a.this.ae = str;
                a.this.A.setText(str);
                a.this.A.setSelection(str.length());
                a.this.c(true);
            }

            @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter.a
            public void a() {
                a.this.c(true);
            }

            @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter.a
            public void b() {
                a.this.ad = true;
            }

            @Override // com.bytedance.android.livesdk.interactivity.comment.audio.AudioPresenter.a
            public void c() {
                a.this.ad = false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveEmojiInputDialogFragment.java */
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum EnumC0151a {
        KeyBroad,
        Emoji,
        Close,
        ScreenTab,
        PaymentConfirmDialog,
        AudioPanel;

        public static EnumC0151a valueOf(String str) {
            return (EnumC0151a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0151a.class, str), EnumC0151a.class, "com.byted.broadcast.lite");
        }
    }

    public static a a(com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar, a.InterfaceC0149a interfaceC0149a) {
        a.InterfaceC0149a interfaceC0149a2 = (a.InterfaceC0149a) ZeusTransformUtils.wrapperContextForParams(interfaceC0149a, a.InterfaceC0149a.class, "com.byted.broadcast.lite");
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putBoolean("live.intent.extra.DANMU_OPEN", bVar.a);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", bVar.b);
        bundle.putBoolean("live.intent.extra.USER_BANNED", bVar.c);
        bundle.putString("live.intent.extra.INPUT", bVar.d);
        bundle.putBoolean("live.inter.extra.CAN_DANMU", bVar.e);
        bundle.putBoolean("live.inter.extra.IS_OFFICIAL", bVar.f);
        bundle.putString("live.intent.extra.COMMENT_HINT", bVar.g);
        bundle.putString("live.intent.extra.OFF_ALLOW_GIFT", bVar.h);
        bundle.putBoolean("live.intent.extra.EXTRA_SHOW_VOICE_ENTRY", bVar.i);
        bundle.putBoolean("live.intent.extra.show_audio_panel_immediately", bVar.j);
        aVar.setArguments(bundle);
        aVar.V = interfaceC0149a2;
        return aVar;
    }

    private void c() {
        AudioPanelView audioPanelView = this.y;
        if (audioPanelView == null) {
            return;
        }
        audioPanelView.getLayoutParams().height = Math.max(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_input_dialog_input_container_height, "dimen", "ttlive_input_dialog_input_container_height")), AudioPanelView.a);
        this.A.clearFocus();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEmojiInputDialogFragment.java */
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        AnonymousClass1() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int i;
            int i2;
            al.a a;
            if (a.this.Y) {
                Editable text = a.this.A.getText();
                a.this.R = text == null ? "" : text.toString();
                if (TextUtils.isEmpty(a.this.R)) {
                    a.this.B.setVisibility(0);
                    if (a.this.N) {
                        a.this.v.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_send_untouch, "drawable", "ttlive_icon_send_untouch"));
                    }
                    if (a.this.f()) {
                        UIUtils.setViewVisibility(a.this.x, 0);
                    }
                } else {
                    a.this.B.setVisibility(8);
                    if (a.this.N) {
                        a.this.v.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_send_touched, "drawable", "ttlive_icon_send_touched"));
                    }
                    if (a.this.O) {
                        UIUtils.setViewVisibility(a.this.x, 8);
                    }
                }
                int trimmedLength = TextUtils.getTrimmedLength(a.this.R);
                if (a.this.I || !a.this.n || (a = al.a(text, a.this.o)) == null) {
                    i = 0;
                } else {
                    int i3 = a.a;
                    trimmedLength = a.b;
                    i = i3;
                }
                a.this.p = trimmedLength;
                if (trimmedLength > (a.this.I ? 15 : a.this.o)) {
                    a aVar = a.this;
                    aVar.a(aVar.A, a.this.R.length());
                } else {
                    a aVar2 = a.this;
                    aVar2.a(aVar2.A);
                }
                if (trimmedLength > (a.this.I ? 15 : a.this.o)) {
                    au.a(a.this.I ? a.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_too_long, "string", "ttlive_live_danmaku_too_long")) : a.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_input_max_counts, "string", "ttlive_input_max_counts"), new Object[]{Integer.valueOf(a.this.o)}), 1);
                    int length = a.this.R.length();
                    if (a.this.I || !a.this.n || i == 0) {
                        List parseEmojiIndexList = ((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmojiIndexList(a.this.R);
                        int i4 = a.this.I ? 15 : a.this.o;
                        Iterator it = parseEmojiIndexList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = i4;
                                break;
                            }
                            com.bytedance.android.live.emoji.api.b.a aVar3 = (com.bytedance.android.live.emoji.api.b.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.emoji.api.b.a.class, "com.byted.broadcast.lite");
                            if (aVar3.c() > i4 && i4 >= aVar3.b()) {
                                i2 = aVar3.b();
                                break;
                            }
                        }
                    } else {
                        i2 = Math.min(i, length);
                    }
                    a.this.A.setText(a.this.R.substring(0, i2));
                    try {
                        a.this.A.setSelection(a.this.A.getText().length());
                    } catch (Exception e) {
                        j.b().a(6, e.getStackTrace());
                    }
                }
                if (a.this.q != null) {
                    a.this.q.a(a.this.R);
                    a.this.q.a(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$1$MCDYDjKifa80spNZdT9GW30ZAVY
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.AnonymousClass1.this.a();
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            a.this.a();
            a.this.a("");
        }
    }

    public void a(boolean z, int i) {
        int i2;
        String str;
        int i3;
        String str2;
        if (z) {
            if (this.aa != EnumC0151a.KeyBroad) {
                this.aa = EnumC0151a.KeyBroad;
            }
            this.W = true;
            UIUtils.setViewVisibility(this.x, (f() && TextUtils.isEmpty(this.ae) && TextUtils.isEmpty(this.R)) ? 0 : 8);
            ImageView imageView = this.w;
            if (this.N) {
                i3 = R.drawable.ttlive_ic_input_emoji;
                str2 = "ttlive_ic_input_emoji";
            } else {
                i3 = R.drawable.ttlive_ic_input_emoji_land;
                str2 = "ttlive_ic_input_emoji_land";
            }
            imageView.setImageResource(ZeusTransformUtils.mapRes(i3, "drawable", str2));
            this.G.setVisibility(8);
            if (this.C.getVisibility() == 0) {
                i += this.C.getHeight();
            }
            this.af = i;
            com.bytedance.android.livesdk.ak.a.a().a(new aa(i, true));
            return;
        }
        if (this.aa == EnumC0151a.Emoji) {
            ImageView imageView2 = this.w;
            if (this.N) {
                i2 = R.drawable.ttlive_ic_input_keyboard;
                str = "ttlive_ic_input_keyboard";
            } else {
                i2 = R.drawable.ttlive_ic_input_keyboard_land;
                str = "ttlive_ic_input_keyboard_land";
            }
            imageView2.setImageResource(ZeusTransformUtils.mapRes(i2, "drawable", str));
            e();
        } else if (this.aa == EnumC0151a.ScreenTab) {
            c.a("try show screen tab");
            this.t.setVisibility(0);
            this.G.setVisibility(8);
            int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_emoji_select_panel_height, "dimen", "ttlive_emoji_select_panel_height"));
            if (this.C.getVisibility() == 0) {
                d += this.C.getHeight();
            }
            com.bytedance.android.livesdk.ak.a.a().a(new aa(d, true));
        } else if (this.aa == EnumC0151a.PaymentConfirmDialog) {
            a(EnumC0151a.KeyBroad);
        } else if (this.aa == EnumC0151a.AudioPanel) {
            this.W = false;
            d();
        } else {
            u();
        }
        this.W = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r4 = this;
            com.bytedance.android.livesdk.interactivity.comment.a.a$a r0 = com.bytedance.android.livesdk.interactivity.comment.input.a.EnumC0151a.AudioPanel
            r4.aa = r0
            boolean r0 = r4.W
            if (r0 == 0) goto Lc
            r4.b()
            goto L74
        Lc:
            android.view.View r0 = r4.u
            r1 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r1)
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r0 = r4.y
            r1 = 0
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r1)
            r4.c()
            int r0 = r4.af
            int r1 = com.byted.broadcast.lite.R.dimen.ttlive_input_dialog_input_container_height
            java.lang.String r2 = "dimen"
            java.lang.String r3 = "ttlive_input_dialog_input_container_height"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            int r1 = com.bytedance.android.live.core.utils.an.d(r1)
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r2 = r4.y
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            if (r2 == 0) goto L47
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r2 = r4.y
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            int r2 = r2.height
            if (r2 <= 0) goto L47
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r0 = r4.y
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r0 = r0.height
            goto L55
        L47:
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r2 = r4.y
            int r2 = r2.getHeight()
            if (r2 <= 0) goto L56
            com.bytedance.android.livesdk.interactivity.comment.audio.AudioPanelView r0 = r4.y
            int r0 = r0.getHeight()
        L55:
            int r0 = r0 - r1
        L56:
            android.view.View r1 = r4.C
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L65
            android.view.View r1 = r4.C
            int r1 = r1.getHeight()
            int r0 = r0 + r1
        L65:
            r1 = 1
            r4.P = r1
            com.bytedance.android.livesdk.ak.a r2 = com.bytedance.android.livesdk.ak.a.a()
            com.bytedance.android.livesdk.chatroom.event.aa r3 = new com.bytedance.android.livesdk.chatroom.event.aa
            r3.<init>(r0, r1)
            r2.a(r3)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.a.d():void");
    }

    private void e() {
        c.a("try show emoji");
        this.t.setVisibility(0);
        if (this.G.getVisibility() != 0) {
            c.a("emoji not visible, try init");
            this.G.setVisibility(0);
            a((ViewGroup) this.G);
            n();
        } else {
            c.a("emoji already visible");
        }
        int d = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_emoji_select_panel_height, "dimen", "ttlive_emoji_select_panel_height"));
        if (this.C.getVisibility() == 0) {
            d += this.C.getHeight();
        }
        com.bytedance.android.livesdk.ak.a.a().a(new aa(d, true));
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MeasureLinearLayout measureLinearLayout = this.t;
        if (measureLinearLayout != null) {
            measureLinearLayout.a();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Y = true;
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_emoji_input_dialog, "style", "ttlive_emoji_input_dialog"));
        setCancelable(true);
        this.j = Profit.c();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        this.I = arguments.getBoolean("live.intent.extra.DANMU_OPEN", false);
        this.J = arguments.getBoolean("live.intent.extra.IS_BROADCASTER", false);
        this.K = arguments.getBoolean("live.intent.extra.USER_BANNED", false);
        this.R = arguments.getString("live.intent.extra.INPUT", "");
        this.L = arguments.getBoolean("live.inter.extra.CAN_DANMU", true) && this.j != null;
        this.M = arguments.getBoolean("live.inter.extra.IS_OFFICIAL", false);
        this.S = arguments.getString("live.intent.extra.COMMENT_HINT", "");
        this.T = arguments.getString("live.intent.extra.OFF_ALLOW_GIFT", "");
        this.O = false;
        this.P = arguments.getBoolean("live.intent.extra.audio_panel_shown", false);
        this.Q = arguments.getBoolean("live.intent.extra.show_audio_panel_immediately", false);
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
        this.N = !com.bytedance.android.live.core.utils.al.a(((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation());
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(19);
            window.addFlags(32);
            if ((((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null && ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation() == 0) || (!this.J && !n.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")))) {
                window.addFlags(1024);
            }
            window.clearFlags(2);
        }
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_live_emoji_input_dialog, "layout", "ttlive_fragment_live_emoji_input_dialog"), viewGroup, false, "com.byted.broadcast.lite");
        MeasureLinearLayout measureLinearLayout = (MeasureLinearLayout) ZeusTransformUtils.preCheckCast(inflate, MeasureLinearLayout.class, "com.byted.broadcast.lite");
        this.t = measureLinearLayout;
        KeyboardShadowView keyboardShadowView = (KeyboardShadowView) ZeusTransformUtils.preCheckCast(measureLinearLayout.findViewById(ZeusTransformUtils.mapRes(R.id.view_shadow, "id", "view_shadow")), KeyboardShadowView.class, "com.byted.broadcast.lite");
        this.F = keyboardShadowView;
        keyboardShadowView.setIsPortrait(this.N);
        this.F.setActivity((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
        this.F.setShowStatusBar(this.J && (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getRequestedOrientation() != 0));
        this.u = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.input_container, "id", "input_container"));
        this.w = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.open_emoji_panel, "id", "open_emoji_panel")), ImageView.class, "com.byted.broadcast.lite");
        int i = 8;
        if (this.N && this.O) {
            this.x = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_voice, "id", "switch_voice")), ImageView.class, "com.byted.broadcast.lite");
            this.y = (AudioPanelView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.audio_panel, "id", "audio_panel")), AudioPanelView.class, "com.byted.broadcast.lite");
            if (f()) {
                this.x.setVisibility(0);
            } else {
                this.x.setVisibility(8);
            }
            AudioPresenter audioPresenter = new AudioPresenter(this.l, this.y);
            this.ac = audioPresenter;
            audioPresenter.k();
            this.ac.a(this.ag);
            this.y.setAudioPresenter(this.ac);
            if (this.Q) {
                this.aa = EnumC0151a.AudioPanel;
            }
        }
        this.z = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.open_screen_tab, "id", "open_screen_tab")), ImageView.class, "com.byted.broadcast.lite");
        this.v = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.send_message, "id", "send_message")), ImageView.class, "com.byted.broadcast.lite");
        this.a = (BarrageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.barrage_view, "id", "barrage_view")), BarrageView.class, "com.byted.broadcast.lite");
        if (!this.N) {
            this.c = (LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.screen_tab_container, "id", "screen_tab_container")), LinearLayout.class, "com.byted.broadcast.lite");
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.screen_chat_tab, "id", "screen_chat_tab")), RecyclerView.class, "com.byted.broadcast.lite");
        this.b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0, false));
        this.d = new ScreenChatTabAdapter(new ScreenChatTabAdapter.b() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$MvGz32dsfmR165GFvNQWNTpeys0
            @Override // com.bytedance.android.livesdk.interactivity.comment.input.ScreenChatTabAdapter.b
            public final void curTabItem(ScreenChatTabResponse.TabItem tabItem, int i2) {
                a.this.a(tabItem, i2);
            }
        }, this.N);
        if (this.L) {
            this.g = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fy.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        this.h = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fz.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        IPrivilegeContext iPrivilegeContext = this.j;
        if (iPrivilegeContext != null && iPrivilegeContext.a() != null && !((ScreenChatTabList) ZeusTransformUtils.preCheckCast(this.j.a().a(), ScreenChatTabList.class, "com.byted.broadcast.lite")).a()) {
            this.d.a(this.h);
            this.d.a((ScreenChatTabList) ZeusTransformUtils.preCheckCast(this.j.a().a(), ScreenChatTabList.class, "com.byted.broadcast.lite"));
        }
        this.b.setAdapter(this.d);
        this.b.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.4
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int itemCount = state.getItemCount() - 1;
                if (recyclerView2.getChildAdapterPosition(view) == 0) {
                    rect.left = an.a(a.this.N ? 16.0f : 92.0f);
                } else if (recyclerView2.getChildAdapterPosition(view) == itemCount) {
                    rect.left = an.a(8.0f);
                    rect.right = an.a(16.0f);
                } else {
                    rect.left = an.a(8.0f);
                }
            }
        });
        g();
        this.B = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.edit_text_hint, "id", "edit_text_hint")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.recharge_guide_container, "id", "recharge_guide_container"));
        this.C = findViewById;
        this.E = findViewById.findViewById(ZeusTransformUtils.mapRes(R.id.go_recharge, "id", "go_recharge"));
        this.D = (TextView) ZeusTransformUtils.preCheckCast(this.C.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        UIUtils.setViewVisibility(this.a, this.L ? 0 : 8);
        UIUtils.setViewVisibility(this.N ? this.b : this.c, (this.L && this.I) ? 0 : 8);
        ImageView imageView = this.z;
        if (!this.N && this.L && this.I) {
            i = 0;
        }
        UIUtils.setViewVisibility(imageView, i);
        if (this.N && this.L && this.I) {
            h();
        }
        this.A = a(inflate);
        this.G = (FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.emoji_panel_container, "id", "emoji_panel_container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (!this.L) {
            this.I = false;
        } else {
            b(this.g);
        }
        if (((CommentGiftGuideConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG.getValue(), CommentGiftGuideConfig.class, "com.byted.broadcast.lite")).getA() && e.a(IGiftService.class) != null) {
            com.bytedance.android.live.gift.a commentGiftGuideView = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getCommentGiftGuideView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.q = commentGiftGuideView;
            if (commentGiftGuideView != null) {
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_guide_container, "id", "gift_guide_container")), FrameLayout.class, "com.byted.broadcast.lite");
                this.q.setGuideEnable(!this.I);
                frameLayout.addView(this.q);
            }
        }
        if (getDialog() != null) {
            this.F.enableDispatchTouchEventToActivity(false);
            this.F.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (a.this.ad) {
                        return;
                    }
                    a.this.aa = EnumC0151a.Close;
                    a.this.b();
                    if (a.this.V != null) {
                        a.this.V.a(false);
                        try {
                            a.this.u();
                            a.this.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
        LiveAccessibilityHelper.a(this.v, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_send, "string", "ttlive_a11y_keyboard_send")));
        LiveAccessibilityHelper.a(this.w, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_emoji, "string", "ttlive_a11y_keyboard_emoji")));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        if (!this.N || !this.O || this.I || this.K) {
            return false;
        }
        ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.a.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ScreenChatTabResponse.TabItem tabItem, int i) {
        this.e = tabItem;
        this.h = i;
        com.bytedance.android.livesdk.ao.b.fz.setValue(Integer.valueOf(this.h));
        ScreenChatTabResponse.TabItem tabItem2 = this.e;
        this.f = tabItem2 != null && tabItem2.style > 0;
        this.d.notifyDataSetChanged();
        i();
    }

    private void g() {
        IPrivilegeContext iPrivilegeContext = this.j;
        if (iPrivilegeContext != null) {
            if (this.I) {
                this.i = 2;
                iPrivilegeContext.b();
            }
            this.k.add(this.j.a().b().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$GMWqxU2WphB2tHqNvwxUWe57H_c
                public final void accept(Object obj) {
                    a.this.a((ScreenChatTabList) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ScreenChatTabList screenChatTabList) {
        if (this.L && screenChatTabList != null && !screenChatTabList.a() && screenChatTabList.getIsPrivilegeBarrageAvailable()) {
            this.a.b(false);
            this.f = true;
            int size = screenChatTabList.b().size();
            int i = this.h;
            if (i < 0) {
                if (screenChatTabList.getHasAdminTab() && a(size, screenChatTabList.getAdminTabIndex())) {
                    this.h = screenChatTabList.getAdminTabIndex();
                } else {
                    this.h = 0;
                }
            } else if (i > size) {
                this.h = 0;
            }
            if (a(size, this.h) && ((ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(screenChatTabList.b().get(this.h), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite")).status != 0) {
                Iterator<ScreenChatTabResponse.TabItem> it = screenChatTabList.b().iterator();
                while (it.hasNext()) {
                    ScreenChatTabResponse.TabItem tabItem = (ScreenChatTabResponse.TabItem) ZeusTransformUtils.preCheckCast(it.next(), ScreenChatTabResponse.TabItem.class, "com.byted.broadcast.lite");
                    if (tabItem.status == 0) {
                        this.h = screenChatTabList.b().indexOf(tabItem);
                    }
                }
            }
            this.d.a(this.h);
            this.d.a(screenChatTabList);
            a(this.d.b(this.h), this.h);
            if (!this.N) {
                UIUtils.setViewVisibility(this.z, 0);
                a(this.i);
                return;
            } else {
                UIUtils.setViewVisibility(this.b, 0);
                h();
                return;
            }
        }
        if (this.L && screenChatTabList != null && screenChatTabList.getIsPrivilegeBarrageAvailable()) {
            this.a.b(false);
            if (this.N) {
                UIUtils.setViewVisibility(this.b, 8);
            } else {
                UIUtils.setViewVisibility(this.c, 8);
                UIUtils.setViewVisibility(this.z, 8);
            }
            this.f = false;
            i();
            return;
        }
        b(false);
        if (screenChatTabList != null && !screenChatTabList.getErrorReason().isEmpty()) {
            c(screenChatTabList.getErrorReason());
        }
        this.f = false;
    }

    private void h() {
        Map<String, String> q = q();
        q.put("screen_layout", this.N ? "portrait" : "landscape");
        h.a().a("livesdk_danmu_tab_show", q, new Object[]{s.class, Room.class});
    }

    private EditText a(View view) {
        int i;
        String str;
        this.H = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.emoji_edit_text_container, "id", "emoji_edit_text_container")), FrameLayout.class, "com.byted.broadcast.lite");
        EditText createEmojiEditText = ((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).createEmojiEditText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.ab);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 8388627;
        createEmojiEditText.setLayoutParams(layoutParams);
        createEmojiEditText.setImeOptions(268435460);
        createEmojiEditText.setInputType(1);
        createEmojiEditText.setLineSpacing(an.b(5.0f), createEmojiEditText.getLineSpacingMultiplier());
        if (Build.VERSION.SDK_INT >= 17) {
            createEmojiEditText.setTextAlignment(5);
        }
        if (this.N) {
            i = R.color.ttlive_live_input_text_color;
            str = "ttlive_live_input_text_color";
        } else {
            i = R.color.ttlive_live_input_text_horizontal_color;
            str = "ttlive_live_input_text_horizontal_color";
        }
        createEmojiEditText.setTextColor(an.b(ZeusTransformUtils.mapRes(i, "color", str)));
        createEmojiEditText.setTextSize(an.b(this.N ? 15.0f : 12.0f));
        createEmojiEditText.setBackground(null);
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(createEmojiEditText, Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_edit_text_cursor_drawable, "drawable", "ttlive_edit_text_cursor_drawable")));
        } catch (Exception unused) {
        }
        if (!this.N) {
            createEmojiEditText.setPadding(11, 0, 11, 0);
        }
        this.H.addView(createEmojiEditText);
        return createEmojiEditText;
    }

    private void a(final ViewGroup viewGroup) {
        viewGroup.post(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$d_U3h98s41SWXQfjh_XTTcTcyLg
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(viewGroup);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ViewGroup viewGroup) {
        Context context;
        if (this.Z || (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        com.bytedance.android.live.emoji.api.a aVar = (com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite");
        a.InterfaceC0149a interfaceC0149a = this.V;
        View createEmojiSelectPanel = aVar.createEmojiSelectPanel(context, interfaceC0149a != null ? interfaceC0149a.b() : true, viewGroup.getWidth(), this.s);
        createEmojiSelectPanel.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(createEmojiSelectPanel);
        this.Z = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A.addTextChangedListener(this.r);
        this.A.setOnKeyListener(new View.OnKeyListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$wTFnJs1znBBC7zTVd6SsPMZGbgs
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                boolean a;
                a = a.this.a(view2, i, keyEvent);
                return a;
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$ntw_58WArMas-zaie7GYCQq5p_k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.b(view2);
            }
        };
        this.a.setOnClickListener(onClickListener);
        this.v.setOnClickListener(onClickListener);
        this.w.setOnClickListener(onClickListener);
        this.z.setOnClickListener(onClickListener);
        ImageView imageView = this.x;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        if (this.M) {
            UIUtils.setViewVisibility(this.a, 8);
        }
        i();
        if (!this.K && this.I) {
            this.a.a(false);
        }
        this.C.setVisibility(8);
        if (this.a.getVisibility() == 0) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, int i, KeyEvent keyEvent) {
        if (66 != i || 1 != keyEvent.getAction()) {
            return false;
        }
        this.v.performClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.barrage_view, "id", "barrage_view")) {
            j();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.send_message, "id", "send_message")) {
            r();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.go_recharge, "id", "go_recharge")) {
            HashMap hashMap = new HashMap();
            hashMap.put("discount_type", String.valueOf(1));
            h.a().a("discount_recharge_click", hashMap, new Object[]{Room.class, new s().a("live_detail").c("comment").b("live_function"), new v()});
            t();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.open_emoji_panel, "id", "open_emoji_panel")) {
            m();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.open_screen_tab, "id", "open_screen_tab")) {
            c.a("on screentab click");
            this.i = 1;
            p();
            a(this.i);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.switch_voice, "id", "switch_voice") && s()) {
            if (!d.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), "android.permission.RECORD_AUDIO")) {
                f.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.6
                    @Override // com.bytedance.android.livesdk.ad.b.f
                    public void b(String... strArr) {
                    }

                    @Override // com.bytedance.android.livesdk.ad.b.f
                    public void a(String... strArr) {
                        h.a().a("livesdk_vocal_message_toast_show", new Object[]{Room.class, s.class});
                        a.this.d();
                        h.a().a("livesdk_voice_button_click", new Object[]{Room.class, s.class});
                    }
                }, "android.permission.RECORD_AUDIO");
            } else {
                d();
                h.a().a("livesdk_voice_button_click", new Object[]{Room.class, s.class});
            }
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.X = false;
        AudioPresenter audioPresenter = this.ac;
        if (audioPresenter != null) {
            audioPresenter.l();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.k.clear();
        this.Y = false;
    }

    public void onResume() {
        super.onResume();
        this.t.getKeyBoardObservable().a(this);
        if (this.X && this.aa == EnumC0151a.KeyBroad) {
            this.X = false;
            a(200L, 1, 5);
        } else if (this.aa == EnumC0151a.KeyBroad) {
            this.A.post(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.7
                @Override // java.lang.Runnable
                public void run() {
                    a.this.A.requestFocus();
                }
            });
            this.A.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.8
                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z) {
                    view.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.a.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a.this.isAdded()) {
                                if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                                    ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getWindow().setSoftInputMode(48);
                                }
                                if (a.this.P) {
                                    a.this.d();
                                } else {
                                    ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), a.this.A);
                                }
                            }
                        }
                    }, 100L);
                    a.this.A.setOnFocusChangeListener(null);
                }
            });
        } else if (this.aa == EnumC0151a.AudioPanel) {
            d();
        }
    }

    public void onPause() {
        super.onPause();
        this.t.getKeyBoardObservable().b(this);
    }

    private void a(final long j, final int i, final int i2) {
        EditText editText = this.A;
        if (editText == null || i > i2) {
            return;
        }
        editText.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$PhHQTMACV4epPv5pNqnTI__bdQU
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(j, i, i2);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j, int i, int i2) {
        if (isResumed() && this.W) {
            ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.A);
            a(j, i + 1, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EditText editText, int i) {
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i);
        this.m = lengthFilter;
        editText.setFilters(new InputFilter[]{lengthFilter});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EditText editText) {
        if (this.m != null) {
            editText.setFilters(new InputFilter[0]);
            this.m = null;
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a(Activity activity, String str) {
        show(((FragmentActivity) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), str);
    }

    public void show(FragmentManager fragmentManager, String str) {
        com.bytedance.android.livesdk.c.a().b();
        super.show(fragmentManager, str);
    }

    public void showNow(FragmentManager fragmentManager, String str) {
        com.bytedance.android.livesdk.c.a().b();
        super.showNow(fragmentManager, str);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.c.a().c();
        com.bytedance.android.livesdk.ak.a.a().a(new aa(0, false));
        super.onDismiss(dialogInterface2);
        if (this.U != null) {
            com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar = new com.bytedance.android.livesdk.interactivity.api.comment.c.b();
            bVar.b = this.J;
            bVar.c = this.K;
            bVar.a = this.I;
            bVar.d = this.R;
            bVar.e = this.L;
            bVar.g = this.S;
            this.U.a(bVar);
            this.U = null;
            this.W = false;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.X = this.W;
        bundle.putBoolean("live.intent.extra.audio_panel_shown", this.P);
    }

    public void b() {
        if (this.A == null) {
            return;
        }
        ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.A);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a() {
        b();
        if (this.P) {
            c(false);
        }
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a(a.b bVar) {
        this.U = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.l = aVar;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a(boolean z) {
        if (isAdded()) {
            boolean z2 = this.K;
            if (z2 && z) {
                return;
            }
            if (z2 || z) {
                this.K = z;
                i();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void b(boolean z) {
        if (isAdded() && !this.K) {
            boolean z2 = this.I;
            if (z2 && z) {
                return;
            }
            if (z2 || z) {
                this.I = z;
                if (z) {
                    k();
                } else {
                    l();
                }
                i();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a
    public void a(String str) {
        if (isAdded() && !this.K) {
            this.R = str;
            i();
        }
    }

    private void i() {
        ScreenChatTabResponse.TabItem tabItem;
        if (isAdded()) {
            if (this.K) {
                this.A.setText("");
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_user_text_banned, "string", "ttlive_live_user_text_banned"));
                this.A.setEnabled(false);
                UIUtils.setViewVisibility(this.x, 8);
                return;
            }
            if (f()) {
                UIUtils.setViewVisibility(this.x, 0);
            }
            this.A.setText(this.R);
            if (!TextUtils.isEmpty(this.R)) {
                this.A.setSelection(this.R.length());
            }
            this.A.setTextSize(1, this.N ? 17.0f : 12.0f);
            if (this.I || (!this.N && this.g)) {
                if (this.f && (tabItem = this.e) != null) {
                    this.B.setText(tabItem.commentToast);
                } else {
                    this.B.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_danmu_hint_v2, "string", "ttlive_danmu_hint_v2"), new Object[]{"抖币"}));
                }
            } else if (this.J) {
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_send_hint, "string", "ttlive_broadcast_send_hint"));
            } else if (!TextUtils.isEmpty(this.S)) {
                this.B.setText(this.S);
            } else {
                this.B.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_send_hint, "string", "ttlive_live_send_hint"));
            }
            this.A.setEnabled(true);
        }
    }

    private void j() {
        if (this.K) {
            return;
        }
        if (!TextUtils.isEmpty(this.T)) {
            au.a(this.T);
            return;
        }
        if (this.I) {
            l();
            com.bytedance.android.live.gift.a aVar = this.q;
            if (aVar != null) {
                aVar.setGuideEnable(true);
                return;
            }
            return;
        }
        k();
        com.bytedance.android.live.gift.a aVar2 = this.q;
        if (aVar2 != null) {
            aVar2.setGuideEnable(false);
        }
    }

    private void k() {
        this.I = true;
        this.a.a(true);
        this.a.b(true);
        IPrivilegeContext iPrivilegeContext = this.j;
        if (iPrivilegeContext != null) {
            this.i = 1;
            iPrivilegeContext.b();
        }
        UIUtils.setViewVisibility(this.x, 8);
        this.g = true;
        com.bytedance.android.livesdk.ao.b.fy.setValue(true);
    }

    private void l() {
        this.I = false;
        this.a.e(true);
        this.g = false;
        com.bytedance.android.livesdk.ao.b.fy.setValue(false);
        this.f = false;
        UIUtils.setViewVisibility(this.x, f() ? 0 : 8);
        if (this.N) {
            UIUtils.setViewVisibility(this.b, 8);
        } else {
            UIUtils.setViewVisibility(this.c, 8);
            UIUtils.setViewVisibility(this.z, 8);
            this.i = 1;
            if (this.aa == EnumC0151a.ScreenTab) {
                a(this.i);
            }
        }
        i();
    }

    private void m() {
        if (this.K) {
            return;
        }
        if (this.aa == EnumC0151a.Emoji) {
            this.aa = EnumC0151a.KeyBroad;
            LiveAccessibilityHelper.a(this.w, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_emoji, "string", "ttlive_a11y_keyboard_emoji")));
        } else if (this.aa == EnumC0151a.ScreenTab) {
            this.aa = EnumC0151a.Emoji;
            e();
        } else {
            this.aa = EnumC0151a.Emoji;
            LiveAccessibilityHelper.a(this.w, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_keyboard, "string", "ttlive_a11y_keyboard_keyboard")));
        }
        if (!this.N) {
            UIUtils.setViewVisibility(this.c, 8);
            this.z.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_input_subtract_normal, "drawable", "ttlive_ic_input_subtract_normal"));
        }
        a(this.aa);
        b(this.aa == EnumC0151a.KeyBroad ? "emoji_to_keyboard" : "keyboard_to_emoji");
    }

    private void a(int i) {
        if (this.K) {
            c.a("swift screenTab panel error user banned");
            return;
        }
        int i2 = 8;
        if (this.N || i == 2) {
            UIUtils.setViewVisibility(this.c, 8);
            return;
        }
        if (this.aa == EnumC0151a.ScreenTab) {
            this.aa = EnumC0151a.KeyBroad;
            this.z.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_input_subtract_normal, "drawable", "ttlive_ic_input_subtract_normal"));
            LiveAccessibilityHelper.a(this.w, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_emoji, "string", "ttlive_a11y_keyboard_emoji")));
        } else {
            this.aa = EnumC0151a.ScreenTab;
            this.G.setVisibility(8);
            this.z.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_input_subtract_light, "drawable", "ttlive_ic_input_subtract_light"));
            LiveAccessibilityHelper.a(this.z, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_a11y_keyboard_screenTab, "string", "ttlive_a11y_keyboard_screenTab")));
        }
        LinearLayout linearLayout = this.c;
        if (this.aa == EnumC0151a.ScreenTab && this.g) {
            i2 = 0;
        }
        UIUtils.setViewVisibility(linearLayout, i2);
        if (this.c.getVisibility() == 0) {
            h();
        }
        a(this.aa);
        b(this.aa == EnumC0151a.KeyBroad ? "emoji_to_keyboard" : "keyboard_to_emoji");
    }

    private void b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_pattern", str);
        h.a().a("livesdk_emoji_keyboard_click", hashMap, new Object[]{Room.class, new s()});
    }

    private void n() {
        h.a().a("livesdk_emoji_show", new Object[]{Room.class, new s()});
    }

    private void o() {
        h.a().a("livesdk_danmu_button_show", q(), new Object[]{s.class, Room.class});
    }

    private void c(String str) {
        Map<String, String> q = q();
        q.put("show_reason", str);
        h.a().a("livesdk_danmu_toast_show", q, new Object[]{s.class, Room.class});
    }

    private void p() {
        h.a().a("livesdk_danmu_collection_icon_click", q(), new Object[]{s.class, Room.class});
    }

    private Map<String, String> q() {
        HashMap hashMap = new HashMap();
        com.bytedance.android.live.base.model.user.h a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        int f = a.getUserHonor() != null ? a.getUserHonor().f() : -1;
        hashMap.put("user_id", String.valueOf(a.getId()));
        hashMap.put("privilege_level", String.valueOf(f));
        return hashMap;
    }

    private void a(final EnumC0151a enumC0151a) {
        this.A.post(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$p2RnMhRn-XLvrGzhEVEVmwcWFio
            @Override // java.lang.Runnable
            public final void run() {
                a.this.b(enumC0151a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(EnumC0151a enumC0151a) {
        if (enumC0151a == EnumC0151a.KeyBroad) {
            ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.A);
        } else {
            b();
        }
    }

    private void r() {
        if (e.a(IUserService.class) == null) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_2_1_comment, "string", "ttlive_core_login_dialog_2_1_comment"));
                return;
            } else {
                ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_comment, "string", "ttlive_login_dialog_2_1_live_comment"))).setSource("comment").setFromType(1000).build()).subscribe(new g());
                return;
            }
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.a) || e.a(IHostContext.class) == null) {
            return;
        }
        if (this.I && ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return;
        }
        if (this.U == null || this.A.getText() == null) {
            return;
        }
        String obj = this.A.getText().toString();
        if (e(obj)) {
            if (this.f) {
                if (a(this.A.getText())) {
                    au.a(getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_block_with_emoji_limit, "string", "ttlive_live_danmaku_block_with_emoji_limit"), new Object[]{LiveSettingKeys.LIVE_PRIVILEGE_DANMAKU_EMOJI_LIMIT.getValue()}));
                    return;
                } else {
                    if (d(obj).booleanValue()) {
                        return;
                    }
                    this.U.a(obj, this.I, this.e.style, false, null, null);
                    a();
                    return;
                }
            }
            this.U.a(obj, this.I, 0, !TextUtils.isEmpty(this.ae), null, null);
            a();
        }
    }

    private boolean a(Editable editable) {
        int intValue;
        ImageSpan[] imageSpanArr;
        Editable editable2 = (Editable) ZeusTransformUtils.wrapperContextForParams(editable, Editable.class, "com.byted.broadcast.lite");
        return editable2 != null && (intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PRIVILEGE_DANMAKU_EMOJI_LIMIT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) >= 0 && (imageSpanArr = (ImageSpan[]) editable2.getSpans(0, editable2.length(), ImageSpan.class)) != null && imageSpanArr.length > intValue;
    }

    private Boolean d(final String str) {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fA.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.e.diamondCount > 0) {
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_content, "string", "ttlive_live_danmaku_send_content"), new Object[]{ScreenChatTabResponse.TabItem.getTabStyleName(this.e.style), Integer.valueOf((int) this.e.diamondCount), "抖币"});
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_title, "string", "ttlive_live_danmaku_send_title"));
            String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_confirm, "string", "ttlive_live_danmaku_send_confirm"));
            final PaymentConfirmDialog paymentConfirmDialog = new PaymentConfirmDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            paymentConfirmDialog.a(a2, a, a3);
            paymentConfirmDialog.b().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$46twMRsU7Ht0N6JNtmYTBk5ZdkU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentConfirmDialog.this.dismiss();
                }
            });
            paymentConfirmDialog.c().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.a.-$$Lambda$a$IRiy9Uz06811froAkpIA_GEUlx0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(paymentConfirmDialog, str, view);
                }
            });
            paymentConfirmDialog.show();
            this.aa = EnumC0151a.PaymentConfirmDialog;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PaymentConfirmDialog paymentConfirmDialog, String str, View view) {
        com.bytedance.android.livesdk.ao.b.fA.setValue(Boolean.valueOf(!paymentConfirmDialog.a().isChecked()));
        this.U.a(str, this.I, this.e.style, false, null, null);
        paymentConfirmDialog.dismiss();
        a();
    }

    private boolean s() {
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_2_1_comment, "string", "ttlive_core_login_dialog_2_1_comment"));
                return false;
            }
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_comment, "string", "ttlive_login_dialog_2_1_live_comment"))).setSource("comment_live").setFromType(1000).build()).subscribe(new g());
            return false;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.a)) {
            return true;
        }
        c.a("send click error, user intercepted");
        return false;
    }

    private void t() {
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("recharge").setFromType(1000).build()).subscribe(new g());
        } else {
            if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.a)) {
                return;
            }
            b();
            this.V.a();
        }
    }

    private static boolean e(String str) {
        boolean z = false;
        for (int i = 0; i < str.length() && !(!Character.isWhitespace(str.charAt(i))); i++) {
        }
        return z && str.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.W) {
            this.W = false;
            this.t.setVisibility(4);
            try {
                dismiss();
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        UIUtils.setViewVisibility(this.y, 8);
        this.P = false;
        if (z) {
            UIUtils.setViewVisibility(this.u, 0);
            a(EnumC0151a.KeyBroad);
            this.A.requestFocus();
        }
    }
}
