package com.bytedance.android.livesdk.widget;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.GameCategoryInfo;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* compiled from: OpenGameWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001!B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u0019\u001a\u00020\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00172\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\u001f\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0017H\u0002R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/livesdk/widget/OpenGameWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", Api.COL_CAT, "Lcom/bytedance/android/livesdkapi/depend/model/live/GameCategoryInfo;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/GameCategoryInfo;)V", "cannotOpen", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "message", "Landroid/widget/TextView;", "openGameButton", AppConstants.BUNDLE_TITLE, "warningMessage", "canOpenCategory", "", "getLayoutId", "", "launchIfInstalled", "packageName", "onChanged", "", "t", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "tryLaunchApp", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OpenGameWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private final ArrayList<String> b;
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private final GameCategoryInfo g;

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: OpenGameWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/widget/OpenGameWidget$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_open_game_widget, "layout", "ttlive_open_game_widget");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", AppConstants.BUNDLE_TITLE));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.title)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.message, "id", "message"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.message)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.open_game_button, "id", "open_game_button"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.open_game_button)");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.warning_message, "id", "warning_message"));
        kotlin.jvm.internal.l.b(findViewById4, "findViewById(R.id.warning_message)");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        if (a(this.g)) {
            TextView textView = this.c;
            if (textView == null) {
                kotlin.jvm.internal.l.c(AppConstants.BUNDLE_TITLE);
            }
            textView.setTextSize(14.0f);
            TextView textView2 = this.e;
            if (textView2 == null) {
                kotlin.jvm.internal.l.c("openGameButton");
            }
            textView2.setVisibility(0);
            TextView textView3 = this.e;
            if (textView3 == null) {
                kotlin.jvm.internal.l.c("openGameButton");
            }
            Context context = this.context;
            kotlin.jvm.internal.l.b(context, "context");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_open_game, "string", "ttlive_live_record_open_game"), this.g.getTitle()), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TextView textView4 = this.e;
            if (textView4 == null) {
                kotlin.jvm.internal.l.c("openGameButton");
            }
            textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TextView textView5 = this.f;
            if (textView5 == null) {
                kotlin.jvm.internal.l.c("warningMessage");
            }
            textView5.setVisibility(8);
            return;
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            kotlin.jvm.internal.l.c(AppConstants.BUNDLE_TITLE);
        }
        textView6.setTextSize(17.0f);
        TextView textView7 = this.e;
        if (textView7 == null) {
            kotlin.jvm.internal.l.c("openGameButton");
        }
        textView7.setVisibility(8);
        String warningMsg = this.g.getWarningMsg();
        if (warningMsg != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(warningMsg, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                TextView textView8 = this.f;
                if (textView8 == null) {
                    kotlin.jvm.internal.l.c("warningMessage");
                }
                textView8.setVisibility(0);
                TextView textView9 = this.f;
                if (textView9 == null) {
                    kotlin.jvm.internal.l.c("warningMessage");
                }
                textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.g.getWarningMsg(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* compiled from: OpenGameWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OpenGameWidget.this.b();
        }
    }

    private final boolean a(GameCategoryInfo gameCategoryInfo) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(gameCategoryInfo.getTitle(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return false;
        }
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(gameCategoryInfo.getTitle(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (a(this.g.getPackageName())) {
            return;
        }
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        au.a(ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_open_fail_toast, "string", "ttlive_live_record_open_fail_toast"), this.g.getTitle()));
    }

    private final boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            return false;
        }
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        try {
            ZeusTransformUtils.startActivity(this.context, launchIntentForPackage, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return true;
        } catch (ActivityNotFoundException e) {
            com.bytedance.android.live.core.b.a.b("OpenGameWidget", "Exception: " + e.getMessage() + ". Failed to start activity for category = " + this.g.getTitle() + ", whose package name = " + this.g.getPackageName() + ", with intent = " + launchIntentForPackage);
            return false;
        }
    }
}
