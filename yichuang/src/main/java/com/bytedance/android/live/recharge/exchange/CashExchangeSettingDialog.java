package com.bytedance.android.live.recharge.exchange;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.HostSettingCache;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CashExchangeSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/CashExchangeSettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "requestPage", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getRequestPage", "()Ljava/lang/String;", "setRequestPage", "(Ljava/lang/String;)V", "getLayoutId", "", "initListener", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CashExchangeSettingDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private String a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CashExchangeSettingDialog(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "requestPage"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.CashExchangeSettingDialog.<init>(android.content.Context, java.lang.String):void");
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        b();
        c();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_cash_exchange_setting, "layout", "ttlive_layout_cash_exchange_setting");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b() {
        Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_auto_send, "id", "cash_exchange_auto_send")), Switch.class, "com.byted.broadcast.lite");
        l.b(r0, "cash_exchange_auto_send");
        r0.setShowText(false);
        Switch r02 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_authorize, "id", "cash_exchange_authorize")), Switch.class, "com.byted.broadcast.lite");
        l.b(r02, "cash_exchange_authorize");
        r02.setShowText(false);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_authorize_text, "id", "cash_exchange_authorize_text")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "cash_exchange_authorize_text");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_setting_authorize_content, "string", "ttlive_exchange_setting_authorize_content"), new Object[]{d.a(HostSettingKey.LIVE_SAAS_EXCHANGE_HOST_NAME, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_exchange_switch_text_default, "string", "ttlive_exchange_switch_text_default")))}), CharSequence.class, "com.byted.broadcast.lite"));
        LiveCashExchangeLogHelper.a.c(this.a, "exchange_diamond");
        if (LiveRechargeUtils.a.d()) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.setting_auto_send, "id", "setting_auto_send")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "setting_auto_send");
            ay.c((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"));
        }
        if (LiveRechargeUtils.a.e()) {
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.setting_authorize, "id", "setting_authorize")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "setting_authorize");
            ay.c((View) ZeusTransformUtils.preCheckCast(frameLayout2, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c() {
        Switch r0 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_auto_send, "id", "cash_exchange_auto_send")), Switch.class, "com.byted.broadcast.lite");
        l.b(r0, "cash_exchange_auto_send");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dg;
        l.b(cVar, "LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_AUTO");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.CAS…ANGE_GIFT_SEND_AUTO.value");
        r0.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_auto_send, "id", "cash_exchange_auto_send")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new a(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        Switch r02 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_authorize, "id", "cash_exchange_authorize")), Switch.class, "com.byted.broadcast.lite");
        l.b(r02, "cash_exchange_authorize");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.di;
        l.b(cVar2, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
        Boolean value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.INC…E_VISIBLE_AUTHORITY.value");
        r02.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        ((Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange_authorize, "id", "cash_exchange_authorize")), Switch.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(b.a, CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dg;
            l.b(cVar, "LivePluginProperties.CASH_EXCHANGE_GIFT_SEND_AUTO");
            cVar.setValue(Boolean.valueOf(z));
            LiveCashExchangeLogHelper.a.a(CashExchangeSettingDialog.this.getA(), "exchange_diamond", z ? "open" : "close");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeSettingDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements CompoundButton.OnCheckedChangeListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.di;
            l.b(cVar, "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY");
            cVar.setValue(Boolean.valueOf(z));
            LiveCashExchangeLogHelper.a.b("tobsdk_livesdk_revenue_info_switch", null, z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        }
    }
}
