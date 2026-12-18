package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.util.SparseArray;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarComponentCheckManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J2\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014J0\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00140\u001bJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0007J\u0016\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0007J\u000e\u0010&\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eJ\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010(\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000eH\u0002J\u000e\u0010*\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentCheckManager;", "", "()V", "NewToolbarLogTag", "", "checkList", "Landroid/util/SparseArray;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/ToolbarComponentCheckInterface;", "checkPlaceHolderList", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "delayList", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/NewToolbarButtonConstants;", "Ljava/lang/Runnable;", "Lkotlin/collections/HashMap;", "enableDelayRun", "", "checkError", "", "model", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "checkThenLoad", "loadButton", "Lkotlin/Function0;", "stopLoadCallback", "Lkotlin/Function1;", "clear", "clearCheckList", "doubleCheckThenLoad", "logResult", "result", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Ljava/lang/Boolean;)V", "notRegisterWhenEnterRoom", "registerFilterService", "toolbarButton", "service", "registerPlaceHolder", "removeDelayTask", "removeDelayTaskByRemoveMsg", "runDelayTask", "unregisterFilterService", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarComponentCheckManager {
    public static final ToolbarComponentCheckManager a = new ToolbarComponentCheckManager();
    private static final HashSet<Integer> b = new HashSet<>();
    private static final SparseArray<ToolbarComponentCheckInterface> c = new SparseArray<>();
    private static final HashMap<NewToolbarButtonConstants, Runnable> d = new HashMap<>();

    private ToolbarComponentCheckManager() {
    }

    public static final /* synthetic */ void a(ToolbarComponentCheckManager toolbarComponentCheckManager, NewToolbarModel newToolbarModel, Function0 function0, Function1 function1) {
        toolbarComponentCheckManager.b(newToolbarModel, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    public final void a(NewToolbarButtonConstants newToolbarButtonConstants) {
        l.d(newToolbarButtonConstants, "model");
        b.add(Integer.valueOf(newToolbarButtonConstants.getId()));
    }

    public final void a(NewToolbarButtonConstants newToolbarButtonConstants, ToolbarComponentCheckInterface toolbarComponentCheckInterface) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface2 = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(toolbarComponentCheckInterface, ToolbarComponentCheckInterface.class, "com.byted.broadcast.lite");
        l.d(newToolbarButtonConstants, "toolbarButton");
        l.d(toolbarComponentCheckInterface2, "service");
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "register filter - " + newToolbarButtonConstants);
        c.put(newToolbarButtonConstants.getId(), toolbarComponentCheckInterface2);
        b(newToolbarButtonConstants);
    }

    public final void a(int i, ToolbarComponentCheckInterface toolbarComponentCheckInterface) {
        ToolbarComponentCheckInterface toolbarComponentCheckInterface2 = (ToolbarComponentCheckInterface) ZeusTransformUtils.wrapperContextForParams(toolbarComponentCheckInterface, ToolbarComponentCheckInterface.class, "com.byted.broadcast.lite");
        l.d(toolbarComponentCheckInterface2, "service");
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "register filter - " + i);
        if (NewToolbarButtonConstants.Companion.getConstants(i) != null) {
            c.put(i, toolbarComponentCheckInterface2);
            NewToolbarButtonConstants constants = NewToolbarButtonConstants.Companion.getConstants(i);
            if (constants != null) {
                a.b(constants);
            }
        }
    }

    private final void b(NewToolbarButtonConstants newToolbarButtonConstants) {
        Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(d.remove(newToolbarButtonConstants), Runnable.class, "com.byted.broadcast.lite");
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void a(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "model");
        Set<NewToolbarButtonConstants> keySet = d.keySet();
        l.b(keySet, "delayList.keys");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            NewToolbarButtonConstants newToolbarButtonConstants = (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarButtonConstants.class, "com.byted.broadcast.lite");
            if (newToolbarButtonConstants.getId() == newToolbarModel.getB()) {
                d.remove(newToolbarButtonConstants);
                return;
            }
        }
    }

    private final void b(NewToolbarModel newToolbarModel) {
        Set<NewToolbarButtonConstants> keySet = d.keySet();
        l.b(keySet, "delayList.keys");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            NewToolbarButtonConstants newToolbarButtonConstants = (NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarButtonConstants.class, "com.byted.broadcast.lite");
            if (newToolbarButtonConstants.getGroupId() == newToolbarModel.getG()) {
                d.remove(newToolbarButtonConstants);
                return;
            }
        }
    }

    public final void a(NewToolbarModel newToolbarModel, Function0<ab> function0, Function1<? super String, ab> function1) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function1<? super String, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(newToolbarModel, "model");
        l.d(function02, "loadButton");
        l.d(function12, "stopLoadCallback");
        b(newToolbarModel);
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "model.isFromMsg()  " + newToolbarModel.f());
        StringBuilder sb = new StringBuilder();
        sb.append("LIVE_TOOLBAR_FIX_DOUBLE_CHECK_DELAY  ");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_TOOLBAR_FIX_DOUBLE_CHECK_DELAY;
        l.b(settingKey, "LiveConfigSettingKeys.LI…AR_FIX_DOUBLE_CHECK_DELAY");
        sb.append((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", sb.toString());
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "checkPlaceHolderList  " + b.contains(Integer.valueOf(newToolbarModel.getB())));
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "checkList  " + ((ToolbarComponentCheckInterface) ZeusTransformUtils.preCheckCast(c.get(newToolbarModel.getB()), ToolbarComponentCheckInterface.class, "com.byted.broadcast.lite")));
        if (d(newToolbarModel)) {
            c(newToolbarModel);
            NewToolbarButtonConstants constants = NewToolbarButtonConstants.Companion.getConstants(newToolbarModel.getB());
            if (constants != null) {
                ((Map) ZeusTransformUtils.preCheckCast(d, Map.class, "com.byted.broadcast.lite")).put(constants, new a(newToolbarModel, function02, function12));
                com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "put " + constants.getName() + " to delay list");
                return;
            }
            com.bytedance.android.live.core.b_.a.e("NewToolbarLog", newToolbarModel.getB() + " doubleCheck mapping constants error");
            return;
        }
        b(newToolbarModel, function02, function12);
    }

    /* compiled from: ToolbarComponentCheckManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarComponentCheckManager$doubleCheckThenLoad$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ NewToolbarModel a;
        final /* synthetic */ Function0 b;
        final /* synthetic */ Function1 c;

        a(NewToolbarModel newToolbarModel, Function0 function0, Function1 function1) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = newToolbarModel;
            this.b = function02;
            this.c = function12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarComponentCheckManager.a(ToolbarComponentCheckManager.a, this.a, this.b, this.c);
        }
    }

    private final void c(NewToolbarModel newToolbarModel) {
        Set<NewToolbarButtonConstants> keySet = d.keySet();
        l.b(keySet, "delayList.keys");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            if (((NewToolbarButtonConstants) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarButtonConstants.class, "com.byted.broadcast.lite")).getGroupId() == newToolbarModel.getG()) {
                com.bytedance.android.live.core.b_.a.e("NewToolbarLog", "delayList same groupId is error");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean d(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel r4) {
        /*
            r3 = this;
            boolean r0 = r4.f()
            if (r0 == 0) goto L26
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_TOOLBAR_FIX_DOUBLE_CHECK_DELAY
            java.lang.String r1 = "LiveConfigSettingKeys.LI…AR_FIX_DOUBLE_CHECK_DELAY"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "LiveConfigSettingKeys.LI…_DOUBLE_CHECK_DELAY.value"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
        L26:
            java.util.HashSet<java.lang.Integer> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager.b
            int r1 = r4.getB()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L44
            android.util.SparseArray<com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager.c
            int r4 = r4.getB()
            java.lang.Object r4 = r0.get(r4)
            if (r4 != 0) goto L44
            r4 = 1
            goto L45
        L44:
            r4 = 0
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager.d(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d):boolean");
    }

    private final void b(NewToolbarModel newToolbarModel, Function0<ab> function0, Function1<? super String, ab> function1) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("checkThenLoad: ");
        sb.append(newToolbarModel.getB());
        sb.append(' ');
        SparseArray<ToolbarComponentCheckInterface> sparseArray = c;
        sb.append((ToolbarComponentCheckInterface) ZeusTransformUtils.preCheckCast(sparseArray.get(newToolbarModel.getB()), ToolbarComponentCheckInterface.class, "com.byted.broadcast.lite"));
        sb.append(' ');
        com.bytedance.android.live.core.b_.a.e("NewToolbarLog", sb.toString());
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = (ToolbarComponentCheckInterface) ZeusTransformUtils.preCheckCast(sparseArray.get(newToolbarModel.getB()), ToolbarComponentCheckInterface.class, "com.byted.broadcast.lite");
        Boolean valueOf = toolbarComponentCheckInterface != null ? Boolean.valueOf(toolbarComponentCheckInterface.checkThenLoad((ToolbarMatchInterface) ZeusTransformUtils.preCheckCast(newToolbarModel, ToolbarMatchInterface.class, "com.byted.broadcast.lite"), function02, function12)) : null;
        if (true ^ l.a(valueOf, true)) {
            function02.invoke();
        }
        a(newToolbarModel, valueOf);
    }

    private final void a(NewToolbarModel newToolbarModel, Boolean bool) {
        if (l.a(bool, true)) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "component handle! - " + newToolbarModel);
            return;
        }
        if (l.a(bool, false)) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "component don't handle! - " + newToolbarModel);
            return;
        }
        if (bool == null) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "no component filter - " + newToolbarModel);
        }
    }

    public final void a() {
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "CheckManager clear");
        c.clear();
        b.clear();
    }
}
