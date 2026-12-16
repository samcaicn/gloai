package com.android.ttcjpaysdk.base.ui.Utils;

import android.app.Activity;
import android.view.View;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder;
import com.android.ttcjpaysdk.base.ui.data.CJPayButtonInfo;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.n;

/* compiled from: ErrorDialogBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\r\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0007J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¨\u0006\u0016"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder;", "", "()V", "getBuilder", "Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageOne;", "getStageOne", "com/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$getStageOne$1", "()Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$getStageOne$1;", "getStageTwo", "Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl;", "activity", "Landroid/app/Activity;", "buttonInfo", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "errorCode", "", "errorMessage", "ErrorDialogBuilderStageOne", "ErrorDialogBuilderStageTwo", "ErrorDialogBuilderStageTwoImpl", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ErrorDialogBuilder {
    public static final ErrorDialogBuilder INSTANCE = new ErrorDialogBuilder();

    /* compiled from: ErrorDialogBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageOne;", "", "setButtonInfo", "buttonInfo", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "setContext", "Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwo;", "context", "Landroid/app/Activity;", "setErrorInfo", "errorCode", "", "errorMessage", "setHostInfo", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ErrorDialogBuilderStageOne {
        ErrorDialogBuilderStageOne setButtonInfo(CJPayButtonInfo buttonInfo);

        ErrorDialogBuilderStageTwo setContext(Activity context);

        ErrorDialogBuilderStageOne setErrorInfo(String errorCode, String errorMessage);

        ErrorDialogBuilderStageOne setHostInfo(CJPayHostInfo hostInfo);
    }

    /* compiled from: ErrorDialogBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0000H&J\b\u0010\u0003\u001a\u00020\u0000H&J\b\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH&JY\u0010\r\u001a\u00020\u00002J\u0010\u000e\u001a&\u0012\"\b\u0001\u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f0\u00100\u000f\"\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f0\u0010H&¢\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00002\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0014H&J\u001c\u0010\u0015\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\tH&J\b\u0010\u0016\u001a\u00020\u000bH&¨\u0006\u0017"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwo;", "", "enableActionJumpToCustomerService", "enableAllDefaultAction", "get", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "onAction", "action", "", "Lkotlin/Function1;", "Landroid/view/View;", "", "Lcom/android/ttcjpaysdk/base/ui/Utils/onClick;", "onActions", "a", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwo;", "onAllAction", "f", "Lkotlin/Function2;", "setDefaultAction", "show", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ErrorDialogBuilderStageTwo {
        ErrorDialogBuilderStageTwo enableActionJumpToCustomerService();

        ErrorDialogBuilderStageTwo enableAllDefaultAction();

        CJPayCommonDialog get();

        ErrorDialogBuilderStageTwo onAction(int action, Function1<? super View, ab> onAction);

        ErrorDialogBuilderStageTwo onActions(n<Integer, ? extends Function1<? super View, ab>>... nVarArr);

        ErrorDialogBuilderStageTwo onAllAction(Function2<? super Integer, ? super View, ab> f);

        ErrorDialogBuilderStageTwo setDefaultAction(Function1<? super Integer, ab> onAction);

        void show();
    }

    private ErrorDialogBuilder() {
    }

    public final ErrorDialogBuilderStageOne getBuilder() {
        return (ErrorDialogBuilderStageOne) ZeusTransformUtils.preCheckCast(getStageOne(), ErrorDialogBuilderStageOne.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$getStageOne$1] */
    private final ErrorDialogBuilder$getStageOne$1 getStageOne() {
        return new ErrorDialogBuilderStageOne() { // from class: com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$getStageOne$1
            private String errorCode = "";
            private String errorMessage = "";
            private CJPayButtonInfo mButtonInfo;
            private CJPayHostInfo mHostInfo;

            @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageOne
            public /* synthetic */ ErrorDialogBuilder.ErrorDialogBuilderStageTwo setContext(Activity activity) {
                return (ErrorDialogBuilder.ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(setContext((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")), ErrorDialogBuilder.ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
            }

            public final CJPayButtonInfo getMButtonInfo() {
                return this.mButtonInfo;
            }

            public final void setMButtonInfo(CJPayButtonInfo cJPayButtonInfo) {
                this.mButtonInfo = cJPayButtonInfo;
            }

            public final CJPayHostInfo getMHostInfo() {
                return this.mHostInfo;
            }

            public final void setMHostInfo(CJPayHostInfo cJPayHostInfo) {
                this.mHostInfo = cJPayHostInfo;
            }

            public final String getErrorCode() {
                return this.errorCode;
            }

            public final void setErrorCode(String str) {
                l.d(str, "<set-?>");
                this.errorCode = str;
            }

            public final String getErrorMessage() {
                return this.errorMessage;
            }

            public final void setErrorMessage(String str) {
                l.d(str, "<set-?>");
                this.errorMessage = str;
            }

            @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageOne
            public ErrorDialogBuilder.ErrorDialogBuilderStageOne setButtonInfo(CJPayButtonInfo buttonInfo) {
                l.d(buttonInfo, "buttonInfo");
                this.mButtonInfo = buttonInfo;
                return (ErrorDialogBuilder.ErrorDialogBuilderStageOne) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilder.ErrorDialogBuilderStageOne.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageOne
            public ErrorDialogBuilder.ErrorDialogBuilderStageOne setErrorInfo(String errorCode, String errorMessage) {
                l.d(errorCode, "errorCode");
                l.d(errorMessage, "errorMessage");
                this.errorCode = errorCode;
                this.errorMessage = errorMessage;
                return (ErrorDialogBuilder.ErrorDialogBuilderStageOne) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilder.ErrorDialogBuilderStageOne.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageOne
            public ErrorDialogBuilder.ErrorDialogBuilderStageOne setHostInfo(CJPayHostInfo hostInfo) {
                l.d(hostInfo, "hostInfo");
                this.mHostInfo = hostInfo;
                return (ErrorDialogBuilder.ErrorDialogBuilderStageOne) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilder.ErrorDialogBuilderStageOne.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageOne
            public ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl setContext(Activity context) {
                ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl stageTwo;
                Activity activity = (Activity) ZeusTransformUtils.wrapperContextForParams(context, Activity.class, "com.byted.broadcast.lite");
                l.d(activity, "context");
                ErrorDialogBuilder errorDialogBuilder = ErrorDialogBuilder.INSTANCE;
                CJPayButtonInfo cJPayButtonInfo = this.mButtonInfo;
                if (cJPayButtonInfo == null) {
                    cJPayButtonInfo = new CJPayButtonInfo();
                }
                CJPayButtonInfo cJPayButtonInfo2 = cJPayButtonInfo;
                CJPayHostInfo cJPayHostInfo = this.mHostInfo;
                if (cJPayHostInfo == null) {
                    cJPayHostInfo = new CJPayHostInfo();
                }
                stageTwo = errorDialogBuilder.getStageTwo((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), cJPayButtonInfo2, cJPayHostInfo, this.errorCode, this.errorMessage);
                return stageTwo;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ErrorDialogBuilderStageTwoImpl getStageTwo(Activity activity, CJPayButtonInfo buttonInfo, CJPayHostInfo hostInfo, String errorCode, String errorMessage) {
        return new ErrorDialogBuilderStageTwoImpl((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), buttonInfo, hostInfo, errorCode, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ErrorDialogBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\b\u0010%\u001a\u00020!H\u0002J\b\u0010&\u001a\u00020\u0001H\u0016J\b\u0010'\u001a\u00020\u0001H\u0016J\b\u0010(\u001a\u00020!H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u000eH\u0002J(\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u000e2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0016JY\u0010-\u001a\u00020\u00012J\u0010.\u001a&\u0012\"\b\u0001\u0012\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012000/\"\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u001200H\u0016¢\u0006\u0002\u00101J\"\u0010\"\u001a\u00020\u00012\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110#H\u0016J\u001c\u00103\u001a\u00020\u00012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u000fH\u0016J\b\u00104\u001a\u00020\u0011H\u0016R7\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u00120\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl;", "Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwo;", "activity", "Landroid/app/Activity;", "buttonInfo", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "errorCode", "", "errorMessage", "(Landroid/app/Activity;Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;Lcom/android/ttcjpaysdk/base/CJPayHostInfo;Ljava/lang/String;Ljava/lang/String;)V", "actionMap", "", "", "Lkotlin/Function1;", "Landroid/view/View;", "", "Lcom/android/ttcjpaysdk/base/ui/Utils/onClick;", "getActionMap", "()Ljava/util/Map;", "actionMap$delegate", "Lkotlin/Lazy;", "getActivity", "()Landroid/app/Activity;", "getButtonInfo", "()Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "getErrorCode", "()Ljava/lang/String;", "getErrorMessage", "getHostInfo", "()Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "mDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "onAllAction", "Lkotlin/Function2;", "onDefaultAction", "build", "enableActionJumpToCustomerService", "enableAllDefaultAction", "get", "getOnErrorDialogClickListener", "Landroid/view/View$OnClickListener;", "action", "onAction", "onActions", "a", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageTwo;", "f", "setDefaultAction", "show", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ErrorDialogBuilderStageTwoImpl implements ErrorDialogBuilderStageTwo {
        static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(ErrorDialogBuilderStageTwoImpl.class), "actionMap", "getActionMap()Ljava/util/Map;")), h.class, "com.byted.broadcast.lite")};
        private final g actionMap$delegate;
        private final Activity activity;
        private final CJPayButtonInfo buttonInfo;
        private final String errorCode;
        private final String errorMessage;
        private final CJPayHostInfo hostInfo;
        private CJPayCommonDialog mDialog;
        private Function2<? super Integer, ? super View, ab> onAllAction;
        private Function1<? super Integer, ab> onDefaultAction;

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<Integer, Function1<View, ab>> getActionMap() {
            g gVar = this.actionMap$delegate;
            h hVar = $$delegatedProperties[0];
            return (Map) ZeusTransformUtils.preCheckCast(gVar.a(), Map.class, "com.byted.broadcast.lite");
        }

        public ErrorDialogBuilderStageTwoImpl(Activity activity, CJPayButtonInfo cJPayButtonInfo, CJPayHostInfo cJPayHostInfo, String str, String str2) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            l.d(activity2, "activity");
            l.d(cJPayButtonInfo, "buttonInfo");
            l.d(cJPayHostInfo, "hostInfo");
            l.d(str, "errorCode");
            l.d(str2, "errorMessage");
            this.activity = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.buttonInfo = cJPayButtonInfo;
            this.hostInfo = cJPayHostInfo;
            this.errorCode = str;
            this.errorMessage = str2;
            this.actionMap$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$actionMap$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final CJPayButtonInfo getButtonInfo() {
            return this.buttonInfo;
        }

        public final CJPayHostInfo getHostInfo() {
            return this.hostInfo;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo enableAllDefaultAction() {
            enableActionJumpToCustomerService();
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo enableActionJumpToCustomerService() {
            onAction(13, (Function1) ZeusTransformUtils.preCheckCast(new ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$enableActionJumpToCustomerService$1(this), Function1.class, "com.byted.broadcast.lite"));
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo onAction(int action, Function1<? super View, ab> onAction) {
            Function1<View, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onAction, Function1.class, "com.byted.broadcast.lite");
            l.d(function1, "onAction");
            getActionMap().put(Integer.valueOf(action), function1);
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo onAllAction(Function2<? super Integer, ? super View, ab> f) {
            Function2<? super Integer, ? super View, ab> function2 = (Function2) ZeusTransformUtils.wrapperContextForParams(f, Function2.class, "com.byted.broadcast.lite");
            l.d(function2, "f");
            this.onAllAction = function2;
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo setDefaultAction(Function1<? super Integer, ab> onAction) {
            Function1<? super Integer, ab> function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(onAction, Function1.class, "com.byted.broadcast.lite");
            l.d(function1, "onAction");
            this.onDefaultAction = function1;
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }

        private final CJPayCommonDialog build() {
            CJPayDialogBuilder singleBtnListener = CJPayDialogUtils.getDefaultBuilder(this.activity).setLeftBtnListener(getOnErrorDialogClickListener(this.buttonInfo.left_button_action)).setRightBtnListener(getOnErrorDialogClickListener(this.buttonInfo.right_button_action)).setSingleBtnListener(getOnErrorDialogClickListener(this.buttonInfo.action));
            singleBtnListener.setButtonInfo(this.buttonInfo);
            CJPayCommonDialog build = singleBtnListener.build();
            this.mDialog = build;
            l.b(build, "dialog");
            return build;
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public CJPayCommonDialog get() {
            CJPayCommonDialog cJPayCommonDialog = this.mDialog;
            return cJPayCommonDialog != null ? cJPayCommonDialog : build();
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public void show() {
            get().show();
        }

        private final View.OnClickListener getOnErrorDialogClickListener(final int action) {
            return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$getOnErrorDialogClickListener$1
                /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
                
                    r0 = r4.this$0.mDialog;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.view.View r5) {
                    /*
                        r4 = this;
                        int r0 = r2
                        boolean r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogUtil.shouldDialogCloseOnClick(r0)
                        if (r0 == 0) goto L13
                        com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.this
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.access$getMDialog$p(r0)
                        if (r0 == 0) goto L13
                        r0.dismiss()
                    L13:
                        com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.this
                        kotlin.jvm.functions.Function2 r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.access$getOnAllAction$p(r0)
                        java.lang.String r1 = "it"
                        java.lang.String r2 = "com.byted.broadcast.lite"
                        if (r0 == 0) goto L34
                        int r3 = r2
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                        kotlin.jvm.internal.l.b(r5, r1)
                        java.lang.Object r0 = r0.invoke(r3, r5)
                        java.lang.Class<kotlin.ab> r3 = kotlin.ab.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
                        kotlin.ab r0 = (kotlin.ab) r0
                    L34:
                        com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.this
                        java.util.Map r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.access$getActionMap$p(r0)
                        int r3 = r2
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                        boolean r0 = r0.containsKey(r3)
                        if (r0 == 0) goto L70
                        com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.this
                        java.util.Map r0 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.access$getActionMap$p(r0)
                        int r3 = r2
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                        java.lang.Object r0 = r0.get(r3)
                        java.lang.Class<kotlin.jvm.functions.Function1> r3 = kotlin.jvm.functions.Function1.class
                        java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
                        kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                        if (r0 == 0) goto L8a
                        kotlin.jvm.internal.l.b(r5, r1)
                        java.lang.Object r5 = r0.invoke(r5)
                        java.lang.Class<kotlin.ab> r0 = kotlin.ab.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
                        kotlin.ab r5 = (kotlin.ab) r5
                        goto L8a
                    L70:
                        com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl r5 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.this
                        kotlin.jvm.functions.Function1 r5 = com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl.access$getOnDefaultAction$p(r5)
                        if (r5 == 0) goto L8a
                        int r0 = r2
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        java.lang.Object r5 = r5.invoke(r0)
                        java.lang.Class<kotlin.ab> r0 = kotlin.ab.class
                        java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
                        kotlin.ab r5 = (kotlin.ab) r5
                    L8a:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$getOnErrorDialogClickListener$1.onClick(android.view.View):void");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder.ErrorDialogBuilderStageTwo
        public ErrorDialogBuilderStageTwo onActions(n<Integer, ? extends Function1<? super View, ab>>... nVarArr) {
            l.d(nVarArr, "a");
            for (n<Integer, ? extends Function1<? super View, ab>> nVar : nVarArr) {
                onAction(((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).intValue(), (Function1) ZeusTransformUtils.preCheckCast(nVar.d(), Function1.class, "com.byted.broadcast.lite"));
            }
            return (ErrorDialogBuilderStageTwo) ZeusTransformUtils.preCheckCast(this, ErrorDialogBuilderStageTwo.class, "com.byted.broadcast.lite");
        }
    }
}
