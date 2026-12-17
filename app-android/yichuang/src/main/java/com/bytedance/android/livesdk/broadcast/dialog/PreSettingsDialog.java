package com.bytedance.android.livesdk.broadcast.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.CoverPickerActivity;
import com.bytedance.android.livesdk.broadcast.presettings.PreBroadcastEvents;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingModel;
import com.bytedance.android.livesdk.broadcast.presettings.PreSettingsContext;
import com.bytedance.android.livesdk.broadcast.view.BackKeyEditText;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ae;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.x;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: PreSettingsDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001.B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0014J\u0012\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\"H\u0014J\b\u0010(\u001a\u00020\"H\u0014J\u001c\u0010)\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0005H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog;", "Lcom/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog;", "context", "Landroid/content/Context;", "isGame", "", "initTitle", "", "initCover", "bannerSettings", "Lorg/json/JSONObject;", "listener", "Lcom/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog$Listener;", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog$Listener;)V", "coverObservable", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "layoutId", "", "getLayoutId", "()I", "layoutObserver", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mTitle", "preSettingModel", "Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingModel;", "getPreSettingModel", "()Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingModel;", "preSettingModel$delegate", "Lkotlin/Lazy;", "promotePermissionObservable", "clearTitleFocus", "", "close", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPositiveClick", "onStart", "updateCreateInfo", "cover", IHostAction.BUNDLE_TITLE, "updateGameSwitch", "switch", "Listener", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.a.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreSettingsDialog extends BaseGameBroadcastDialog {
    private String b;
    private CompositeDisposable c;
    private final kotlin.g d;
    private final Observer<com.bytedance.android.live.base.model.user.f> e;
    private final Observer<Boolean> f;
    private final ViewTreeObserver.OnGlobalLayoutListener g;
    private final boolean h;
    private final String i;
    private final String j;
    private final JSONObject k;
    private final a l;

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u001e\u0010\t\u001a\u00020\u00032\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000bH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog$Listener;", "", "onClose", "", "onError", "errorCode", "", "errorMsg", "", "onStartBroadcast", "config", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void a(int i, String str);

        void a(Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PreSettingModel i() {
        return (PreSettingModel) ZeusTransformUtils.preCheckCast(this.d.a(), PreSettingModel.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "cover", "Lcom/bytedance/android/live/base/model/user/CoverImageModel;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<com.bytedance.android.live.base.model.user.f> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.base.model.user.f) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.f.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.f fVar) {
            List b;
            String str;
            com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a;
            PreSettingModel preSettingModel;
            MutableLiveData<Boolean> b2;
            PreSettingsContext a2 = PreSettingsContext.b.a();
            if (a2 != null && (a = a2.a()) != null && (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (b2 = preSettingModel.b()) != null) {
                b2.setValue(true);
            }
            PreSettingsDialog.this.a((fVar == null || (b = fVar.b()) == null || (str = (String) ZeusTransformUtils.preCheckCast(b.get(0), String.class, "com.byted.broadcast.lite")) == null) ? null : str.toString(), (String) null);
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function1<Boolean, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            MutableLiveData<Boolean> c;
            if (z) {
                PreBroadcastEvents.a.e();
            }
            PreSettingModel i = PreSettingsDialog.this.i();
            if (i == null || (c = i.c()) == null) {
                return;
            }
            c.postValue(Boolean.valueOf(z));
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        f() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            PreSettingsDialog.this.l.a(i, str);
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\"\u0010\u0002\u001a\u001e\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T, R> implements Function<T, R> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final String a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            ImageModel avatarLarge;
            List urls;
            kotlin.jvm.internal.l.d(bVar, "it");
            User user = (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
            if (user == null || (avatarLarge = user.getAvatarLarge()) == null || (urls = avatarLarge.getUrls()) == null) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<ab> {
        l() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PreSettingsDialog.this.j();
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", IHostAction.BUNDLE_URL, "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m<T> implements Consumer<String> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            if (str != null) {
                PreSettingsDialog.this.a(str, (String) null);
            }
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class u<T> implements Observer<Boolean> {
        u() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, true)) {
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.layout_game, "id", "layout_game")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "layout_game");
                ay.c((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
            } else {
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.layout_game, "id", "layout_game")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout2, "layout_game");
                ay.a((View) ZeusTransformUtils.preCheckCast(linearLayout2, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreSettingsDialog(android.content.Context r3, boolean r4, java.lang.String r5, java.lang.String r6, org.json.JSONObject r7, com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a r8) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.broadcast.a.j$a> r0 = com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.bytedance.android.livesdk.broadcast.a.j$a r8 = (com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.a) r8
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "initTitle"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "initCover"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.d(r8, r0)
            r2.<init>(r3)
            r2.h = r4
            r2.i = r5
            r2.j = r6
            r2.k = r7
            r2.l = r8
            r2.b = r5
            com.bytedance.android.livesdk.broadcast.a.j$t r4 = com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.t.a
            java.lang.Class<kotlin.jvm.functions.Function0> r5 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = kotlin.h.a(r4)
            r2.d = r4
            com.bytedance.android.livesdk.broadcast.a.j$b r4 = new com.bytedance.android.livesdk.broadcast.a.j$b
            r4.<init>()
            java.lang.Class<androidx.lifecycle.Observer> r5 = androidx.lifecycle.Observer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            androidx.lifecycle.Observer r4 = (androidx.lifecycle.Observer) r4
            r2.e = r4
            com.bytedance.android.livesdk.broadcast.a.j$u r4 = new com.bytedance.android.livesdk.broadcast.a.j$u
            r4.<init>()
            java.lang.Class<androidx.lifecycle.Observer> r5 = androidx.lifecycle.Observer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            androidx.lifecycle.Observer r4 = (androidx.lifecycle.Observer) r4
            r2.f = r4
            com.bytedance.android.livesdk.broadcast.a.j$c r4 = new com.bytedance.android.livesdk.broadcast.a.j$c
            r4.<init>(r2, r3)
            java.lang.Class<android.view.ViewTreeObserver$OnGlobalLayoutListener> r3 = android.view.ViewTreeObserver.OnGlobalLayoutListener.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            android.view.ViewTreeObserver$OnGlobalLayoutListener r3 = (android.view.ViewTreeObserver.OnGlobalLayoutListener) r3
            r2.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.dialog.PreSettingsDialog.<init>(android.content.Context, boolean, java.lang.String, java.lang.String, org.json.JSONObject, com.bytedance.android.livesdk.broadcast.a.j$a):void");
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<PreSettingModel> {
        public static final t a = new t();

        t() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreSettingModel invoke() {
            com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a2;
            PreSettingsContext a3 = PreSettingsContext.b.a();
            if (a3 == null || (a2 = a3.a()) == null) {
                return null;
            }
            return (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onGlobalLayout"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ PreSettingsDialog a;
        final /* synthetic */ Context b;

        c(PreSettingsDialog preSettingsDialog, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = preSettingsDialog;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (ae.c(this.b, (BackKeyEditText) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite"))) {
                return;
            }
            this.a.j();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        MutableLiveData<Boolean> d2;
        com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a3;
        PreSettingModel preSettingModel2;
        MutableLiveData<Boolean> b2;
        super.onCreate(savedInstanceState);
        a("抖音开播设置");
        e();
        b("开始直播");
        kotlin.n a4 = com.bytedance.live.datacontext.DataContexts.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a4.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), PreSettingsContext.class);
        ((PreSettingsContext) ZeusTransformUtils.preCheckCast(a4.a(), PreSettingsContext.class, "com.byted.broadcast.lite")).a().b(new PreSettingModel());
        if (this.h) {
            com.bytedance.android.livesdk.broadcast.game.a.a((Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new e(), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(new f(), Function2.class, "com.byted.broadcast.lite"));
        }
        PreSettingsContext a5 = PreSettingsContext.b.a();
        if (a5 != null && (a3 = a5.a()) != null && (preSettingModel2 = (PreSettingModel) ZeusTransformUtils.preCheckCast(a3.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (b2 = preSettingModel2.b()) != null) {
            b2.setValue(false);
        }
        PreSettingsContext a6 = PreSettingsContext.b.a();
        if (a6 == null || (a2 = a6.a()) == null || (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) == null || (d2 = preSettingModel.d()) == null) {
            return;
        }
        d2.setValue(false);
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/broadcast/presettings/PreSettingsContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class d extends kotlin.jvm.internal.j implements Function0<PreSettingsContext> {
        public static final d a = new d();

        d() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(PreSettingsContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PreSettingsContext invoke() {
            return new PreSettingsContext();
        }
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public int b() {
        return ZeusTransformUtils.mapRes(R.layout.pre_settings_view, "layout", "pre_settings_view");
    }

    @Override // android.app.Dialog
    public void onStart() {
        JSONArray optJSONArray;
        super.onStart();
        PreBroadcastEvents.a.a();
        ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_cover, "id", "iv_cover")), HSImageView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_broadcast_preview_default_cover, "drawable", "ttlive_broadcast_preview_default_cover"));
        a(this.j, this.b);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.j, CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
            CompositeDisposable compositeDisposable = this.c;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            CompositeDisposable compositeDisposable2 = new CompositeDisposable();
            this.c = compositeDisposable2;
            com.bytedance.android.live.base.model.user.h a2 = user.a();
            kotlin.jvm.internal.l.b(a2, "user.currentUser");
            compositeDisposable2.add(user.b(a2.getId()).observeOn(AndroidSchedulers.mainThread()).map((Function) ZeusTransformUtils.preCheckCast(g.a, Function.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite")));
        }
        PreSettingModel i2 = i();
        if (i2 != null) {
            i2.a().observeForever(this.e);
            i2.c().observeForever(this.f);
        }
        setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new n(), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        a().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new o(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_cover, "id", "iv_cover")), HSImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new p(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_edit, "id", "iv_edit")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new q(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        String gameName = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameName();
        if (gameName == null) {
            gameName = "";
        }
        kotlin.jvm.internal.l.b(gameName, "ServiceManager.getServic…ss.java).gameName() ?: \"\"");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_game_title, "id", "iv_game_title")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "iv_game_title");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("挂载游戏：" + gameName, CharSequence.class, "com.byted.broadcast.lite"));
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_info, "id", "iv_info")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(r.a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_switch_game, "id", "iv_switch_game")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new s(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        JSONObject jSONObject = this.k;
        if (jSONObject != null && jSONObject.optBoolean("enable_banner_setting")) {
            JSONArray optJSONArray2 = this.k.optJSONArray("banner_infos");
            JSONObject optJSONObject = optJSONArray2 != null ? optJSONArray2.optJSONObject(0) : null;
            String optString = (optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("url_list")) == null) ? null : optJSONArray.optString(0);
            String optString2 = optJSONObject != null ? optJSONObject.optString("open_web_url") : null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || charSequence.length() == 0)) {
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence2 == null || charSequence2.length() == 0)) {
                    ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_banner, "id", "iv_banner")), HSImageView.class, "com.byted.broadcast.lite")).setImageURI(optString);
                    HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_banner, "id", "iv_banner")), HSImageView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(hSImageView, "iv_banner");
                    ay.c((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
                    PreBroadcastEvents.a.h();
                    ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_banner, "id", "iv_banner")), HSImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(optString2), View.OnClickListener.class, "com.byted.broadcast.lite"));
                }
            }
        }
        BackKeyEditText backKeyEditText = (BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(backKeyEditText, "et_title");
        backKeyEditText.setOnFocusChangeListener((View.OnFocusChangeListener) ZeusTransformUtils.preCheckCast(new i(), View.OnFocusChangeListener.class, "com.byted.broadcast.lite"));
        ((BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new j(), TextWatcher.class, "com.byted.broadcast.lite"));
        InputFilter[] inputFilterArr = {(InputFilter) ZeusTransformUtils.preCheckCast(new InputFilter.LengthFilter(13), InputFilter.class, "com.byted.broadcast.lite")};
        BackKeyEditText backKeyEditText2 = (BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(backKeyEditText2, "et_title");
        backKeyEditText2.setFilters(inputFilterArr);
        a().getViewTreeObserver().addOnGlobalLayoutListener(this.g);
        ((BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).setOnEditorActionListener((TextView.OnEditorActionListener) ZeusTransformUtils.preCheckCast(new k(), TextView.OnEditorActionListener.class, "com.byted.broadcast.lite"));
        ((BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).setOnBackKeyListener((Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n implements DialogInterface.OnDismissListener {
        n() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            PreSettingModel i = PreSettingsDialog.this.i();
            if (i != null) {
                i.a().removeObserver(PreSettingsDialog.this.e);
                i.c().removeObserver(PreSettingsDialog.this.f);
            }
            PreSettingsDialog.this.a().getViewTreeObserver().removeOnGlobalLayoutListener(PreSettingsDialog.this.g);
            ((BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).setOnBackKeyListener(null);
            CompositeDisposable compositeDisposable = PreSettingsDialog.this.c;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ae.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreSettingsDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite"));
            PreSettingsDialog.this.j();
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IService a = com.bytedance.android.live.m.e.a(IHostContext.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IHostContext::class.java)");
            Map<String, String> extraParams = ((IHostContext) ZeusTransformUtils.preCheckCast(a, IHostContext.class, "com.byted.broadcast.lite")).getExtraParams();
            if (kotlin.jvm.internal.l.a(extraParams != null ? (String) ZeusTransformUtils.preCheckCast(extraParams.get("enable_cover_setting"), String.class, "com.byted.broadcast.lite") : null, IHostAction.IBeautyValueChangeService.GENDER_MALE)) {
                au.b("当前应用暂不支持修改直播封面");
                return;
            }
            CoverPickerActivity.a aVar = CoverPickerActivity.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreSettingsDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            aVar.a(context, PreSettingsDialog.this.h);
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).requestFocus(66);
            ae.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreSettingsDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r implements View.OnClickListener {
        public static final r a = new r();

        r() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PreBroadcastEvents.a.f();
            au.b("开启后可获得精准流量推荐");
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MutableLiveData<Boolean> e;
            PreSettingModel i = PreSettingsDialog.this.i();
            PreSettingsDialog.this.a(!kotlin.jvm.internal.l.a((i == null || (e = i.e()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(e.getValue(), Boolean.class, "com.byted.broadcast.lite"), true));
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h implements View.OnClickListener {
        final /* synthetic */ String b;

        h(String str) {
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PreBroadcastEvents.a.i();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreSettingsDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            new LiveBroadcastGameWebDialog(context, this.b).show();
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "hasFocus", "", "onFocusChange"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i implements View.OnFocusChangeListener {
        i() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.iv_edit, "id", "iv_edit")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView, "iv_edit");
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.iv_edit, "id", "iv_edit")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView2, "iv_edit");
                imageView2.setVisibility(0);
            }
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/livesdk/broadcast/dialog/PreSettingsDialog$onStart$12", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        j() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(editable), CharSequence.class, "com.byted.broadcast.lite"))) {
                BackKeyEditText backKeyEditText = (BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(backKeyEditText, "et_title");
                backKeyEditText.setHint((CharSequence) ZeusTransformUtils.preCheckCast("输入标题更吸引粉丝", CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                BackKeyEditText backKeyEditText2 = (BackKeyEditText) ZeusTransformUtils.preCheckCast(PreSettingsDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(backKeyEditText2, "et_title");
                backKeyEditText2.setHint((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
            }
            PreSettingsDialog.this.b = String.valueOf(editable);
        }
    }

    /* compiled from: PreSettingsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", v.a, "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "actionId", "", "event", "Landroid/view/KeyEvent;", "onEditorAction"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.a.j$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements TextView.OnEditorActionListener {
        k() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6) {
                return false;
            }
            PreSettingsDialog.this.j();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        a().setFocusable(true);
        a().setFocusableInTouchMode(true);
        a().requestFocus();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void h() {
        super.h();
        PreBroadcastEvents.a.b();
        this.l.a();
    }

    @Override // com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog
    public void f() {
        com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a2;
        PreSettingModel preSettingModel;
        MutableLiveData<Boolean> d2;
        com.bytedance.live.datacontext.IConstantNullable<PreSettingModel> a3;
        PreSettingModel preSettingModel2;
        MutableLiveData<Boolean> e2;
        MutableLiveData<com.bytedance.android.live.base.model.user.f> a4;
        com.bytedance.android.live.base.model.user.f fVar;
        PreSettingModel i2 = i();
        Boolean bool = null;
        String a5 = (i2 == null || (a4 = i2.a()) == null || (fVar = (com.bytedance.android.live.base.model.user.f) ZeusTransformUtils.preCheckCast(a4.getValue(), com.bytedance.android.live.base.model.user.f.class, "com.byted.broadcast.lite")) == null) ? null : fVar.a();
        PreSettingsContext a6 = PreSettingsContext.b.a();
        if (a6 != null && (a3 = a6.a()) != null && (preSettingModel2 = (PreSettingModel) ZeusTransformUtils.preCheckCast(a3.c(), PreSettingModel.class, "com.byted.broadcast.lite")) != null && (e2 = preSettingModel2.e()) != null) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast(e2.getValue(), Boolean.class, "com.byted.broadcast.lite");
        }
        boolean a7 = kotlin.jvm.internal.l.a(bool, true);
        a aVar = this.l;
        kotlin.n[] nVarArr = new kotlin.n[3];
        nVarArr[0] = kotlin.t.a("cover", a5);
        nVarArr[1] = kotlin.t.a(IHostAction.BUNDLE_TITLE, this.b);
        nVarArr[2] = kotlin.t.a("game_status", a7 ? "promoting" : "unpromote");
        aVar.a(ak.a(nVarArr));
        PreSettingsContext a8 = PreSettingsContext.b.a();
        if (a8 == null || (a2 = a8.a()) == null || (preSettingModel = (PreSettingModel) ZeusTransformUtils.preCheckCast(a2.c(), PreSettingModel.class, "com.byted.broadcast.lite")) == null || (d2 = preSettingModel.d()) == null) {
            return;
        }
        d2.setValue(Boolean.valueOf(kotlin.jvm.internal.l.a(this.b, this.i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        int i2;
        String str;
        MutableLiveData<Boolean> e2;
        PreSettingModel i3 = i();
        if (i3 != null && (e2 = i3.e()) != null) {
            e2.setValue(Boolean.valueOf(z));
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_switch_game, "id", "iv_switch_game")), ImageView.class, "com.byted.broadcast.lite");
        if (z) {
            i2 = R.drawable.ic_switch_on;
            str = "ic_switch_on";
        } else {
            i2 = R.drawable.ic_switch_off;
            str = "ic_switch_off";
        }
        imageView.setImageResource(ZeusTransformUtils.mapRes(i2, "drawable", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        if (str != null) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_cover, "id", "iv_cover")), HSImageView.class, "com.byted.broadcast.lite")).setImageURI(str);
        }
        if (str2 != null) {
            ((BackKeyEditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et_title, "id", "et_title")), BackKeyEditText.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }
}
